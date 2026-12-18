export default {
	baseUrl: 'http://localhost:8080/springboot7qtf21x8/',
	name: '/springboot7qtf21x8',
	indexNav: [
		{
			name: '在线考试',
			url: '/index/examPaper'
		}, 
		{
			name: '公告栏',
			url: '/index/news'
		},
	],
	cateList: [
		{
			name: '公告栏',
			refTable: 'newstype',
			refColumn: 'typename',
		},
	]
}
