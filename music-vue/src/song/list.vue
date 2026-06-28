<template>
    <div>
      <p>
            <!-- v-model="name"绑定了变量name -->
            <el-input v-model="name" placeholder="请输入关键字" clearable style="width: 300px;"></el-input>
            <el-button type="success" @click="query">查询</el-button>
            <el-button type="primary" @click="handleAdd">新增</el-button>
        </p>
        <!-- dom 数据 绑定了数据源tableData -->
        <el-table :data="tableData" style="width: 100%">

            <el-table-column prop="id" label="编号" width="180">
            </el-table-column>
            <el-table-column prop="name" label="歌曲" width="180">
            </el-table-column>
            <el-table-column prop="singerId" label="歌手" width="180">
            </el-table-column>
            <el-table-column prop="pic" label="封面" width="180">
              <template slot-scope="scope">
                   <img :src="getImageUrl(scope.row.pic)" style="width: 80px;height: 80px">
                </template>
            </el-table-column>
            <el-table-column prop="introduction" label="介绍">
            </el-table-column>

            <el-table-column prop="createtime" label="发布时间">
            </el-table-column>
            <el-table-column label="操作">
                <template slot-scope="scope">
                    <el-button size="mini" @click="handleEdit(scope.$index, scope.row)">编辑</el-button>
                    <el-popconfirm title="这是一段内容确定删除吗？" @confirm="handleDelete(scope.$index, scope.row)">
                        <el-button size="mini" slot="reference" type="danger">删除</el-button>
                    </el-popconfirm>
                </template>
            </el-table-column>

        </el-table>
        <!-- 分页 -->
        <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
        :current-page="pageNum"
            :page-sizes="[4, 10, 20, 50]"
            :page-size="size" layout="total, sizes, prev, pager, next, jumper"
            :total="total">
        </el-pagination>
        <!-- 对话框 -->
        <el-dialog title="提示" :visible.sync="dialogVisible" width="30%" :before-close="handleClose">
            <!--  :model="form" 绑定了某个对象 -->
            <el-form ref="form" :model="form" label-width="80px">
              <el-form-item label="封面图片">
                    <!-- 上传组件 -->
                    <el-upload class="avatar-uploader" action="http://localhost:8085/music/file/music/img/upload"
                        :show-file-list="false" :on-success="handleAvatarSuccess" :before-upload="beforeAvatarUpload">
                        <img v-if="imageUrl" :src="imageUrl" class="avatar">
                        <i v-else class="el-icon-plus avatar-uploader-icon"></i>
                    </el-upload>
                </el-form-item>
                <el-form-item label="歌曲文件">
              <el-upload class="upload-demo" action="http://localhost:8085/music/file/music/upload"
                :on-success="handleSongSuccess" :before-upload="beforeSongUpload" :on-exceed="handleExceed"
                :on-remove="handleRemove" multiple :limit="1" :file-list="fileList">
                <el-button size="small" type="primary">点击上传</el-button>
                <div slot="tip" class="el-upload__tip">只能上传MP3文件</div>
            </el-upload>
                </el-form-item>
                <el-form-item label="歌曲名称">
                    <el-input v-model="form.name"></el-input>
                </el-form-item>

                <el-form-item label="歌手">
                    <el-select v-model="form.singerId" filterable placeholder="请选择歌手" style="width: 100%">
    <el-option
      v-for="item in singer_list"
      :key="item.id"
      :label="item.name"
      :value="item.value">
    </el-option>
  </el-select>
                </el-form-item>
                <el-form-item label="介绍">
                    <el-input v-model="form.introduction"></el-input>
                </el-form-item>
                <el-form-item label="歌词">
                    <el-input v-model="form.lyric"></el-input>
                </el-form-item>

            </el-form>
            <span slot="footer" class="dialog-footer">
                <el-button @click="dialogVisible = false">取 消</el-button>
                <el-button type="primary" @click="submit">确 定</el-button>
            </span>
        </el-dialog>
    </div>
</template>
<!-- js 中有对象数据 -->
<script>
import request from '../utils/request';
export default {
    //vue对象中的数据==data
    data() {
        return {
            tableData: [],
            dialogVisible: false,
            name: '',
            pageNum: 1,
            size: 4,
            total: 0,
            imageUrl: '',
            form: {
                id: '',
                name: '',
                singerId: '',
                introduction: '',
                lyric: '',
                pic: '',
                url: '/index',
            },
            imageUrl: '',
            name: '',
            pageNum: 1,
            size: 4,
            total: 0,
            singer_list: [],
            fileList: [],
        }
    },
    //生命周期：vue创建成功后触发的函数
    created: function () {
        //发起查询
        request.get("/consumer/list").then((res) => {
            this.tableData = res.list;
        });
    },

    created: function (){

      this.query();

      request.get("/singer/listAll").then((res) => {
                this.singer_list = res.list;
            });
    },
    //定义函数集
    methods: {
       handleRemove(file, fileList) {
        console.log(file, fileList);
      },
      handleExceed(files, fileList) {
        this.$message.warning(`当前限制选择 3 个文件，本次选择了 ${files.length} 个文件，共选择了 ${files.length + fileList.length} 个文件`);
      },

      handleSongSuccess(res, file) {

            //给avator赋值
            this.form.url = res.path;

        },
        beforeSongUpload(file) {
          console.log("file.type="+file.type);
            const ismp3 = (file.type === 'audio/mpeg');
            if (!ismp3) {
                this.$message.error('上传文件只能是 mp3 格式!');
            }

            return ismp3;
        },


      getImageUrl(path) {
            return "http://localhost:8085"+path;
        },

      handleAvatarSuccess(res, file) {
            this.fileList = res;
            //this.form.url = res.url
            console.log("res[0].name="+res.url);

        },
        beforeAvatarUpload(file) {
            const isJPG = (file.type === 'image/jpeg') || (file.type === 'image/png');
            const isLt10M = file.size / 1024 / 1024 < 10;
            if (!isJPG) {
                this.$message.error('上传头像图片只能是 JPG\png 格式!');
            }
            if (!isLt10M) {
                this.$message.error('上传头像图片大小不能超过 10MB!');
            }
            return isJPG && isLt10M;
        },

      //记录条数的变化
        handleSizeChange(val) {
            console.log(`每页 ${val} 条`);
            //变更查询条数
            this.size = val;
            //查询数据
            this.query();
        },
        //页码的变化
        handleCurrentChange(val) {
            console.log(`当前页: ${val}`);
            //变更当前页码
            this.pageNum = val;
            //查询数据
            this.query();
        },

      handleAdd(){
        //显示对话框
            this.dialogVisible = true;
            //清空form中的数据
            this.form = {
                id: '',
                name: '',
                singerId: '',
                introduction: '',
                lyric: '',
                pic: '',
                url: '/index',
            }
            this.imageUrl = '';
      },
      query() {
            request.get("/song/list", {
                params: {
                    name: this.name,
                    pageNum: this.pageNum,
                    size: this.size,
                }
            }).then((res) => {
              console.log('res=' + res.list);

                this.tableData = res.list;
                this.total = res.total;
            });
        },
        // 点击编辑
        handleEdit(index, row) {
            console.log(index, row);
            this.imageUrl = '';
            //显示对话框
            this.dialogVisible = true;
            //将row赋值到form
            this.form.id = row.id;
            this.form.name = row.name;
            this.form.singerId = row.singerId;
            this.form.introduction = row.introduction;
            this.form.lyric = row.lyric;
            this.form.pic = row.pic;
            this.form.url = row.url;

        },

        submit() {
            //发起查询
            request.post("/song/update", this.form).then((res) => {
                if (res.success == true) {
                    this.$message({
                        message: '操作成功',
                        type: 'success'
                    });
                    //关闭对话框
                    this.dialogVisible = false;
                    //重新查询数据
                    this.query();
                } else {
                    this.$message.error('操作失败');
                }
            });
        },
        handleDelete(index, row) {
            request.get("/consumer/delete?id="+row.id).then((res) => {
                if (res.success == true) {
                    this.$message({
                        message: '删除成功',
                        type: 'success'
                    });
                    //关闭对话框

                    //重新查询数据
                    this.query();
                } else {
                    this.$message.error('删除错误！');
                }
            });
        },
        handleClose(done) {
            this.$confirm('确认关闭？')
                .then(_ => {
                    done();
                })
                .catch(_ => { });
        }
    },
}
</script>

<style>
.avatar-uploader .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
}
.avatar-uploader .el-upload:hover {
    border-color: #409EFF;
}
.avatar-uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 178px;
    height: 178px;
    line-height: 178px;
    text-align: center;
}
.avatar {
    width: 178px;
    height: 178px;
    display: block;
}</style>
