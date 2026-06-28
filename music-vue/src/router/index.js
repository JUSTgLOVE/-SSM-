import Vue from 'vue'
import Router from 'vue-router'
import Layout from '@/components/Layout'
import consumer_list from '@/consumer/list'
import singer_list from '@/singer/list'
import song_list from '@/song/list'



Vue.use(Router)

export default new Router({
  routes: [
    {
      path: '/',
      name: 'Layout',
      component: Layout,
      children: [
        {
          path: '/consumer_list',
          name: 'consumer_list',
          component: consumer_list
        },
        {
          path: '/singer_list',
          name: 'singer_list',
          component: singer_list
        },
        {
          path: '/song_list',
          name: 'song_list',
          component: song_list
        }
      ]
    },

  ]
})
