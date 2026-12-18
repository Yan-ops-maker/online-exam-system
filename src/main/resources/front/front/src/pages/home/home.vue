<template>
	<div class="home-preview">



		<!-- 关于我们 -->
		<div id="about" class="animate__animated">
			<div class="about_item">
				<div class="about_title_box">
					<div class="about_title">{{aboutUsDetail.title}}</div>
					<div class="about_subtitle">{{aboutUsDetail.subtitle}}</div>
				</div>
				<div class="about_img">
					<img :src="baseUrl + aboutUsDetail.picture1">
					<img :src="baseUrl + aboutUsDetail.picture2">
					<img :src="baseUrl + aboutUsDetail.picture3">
				</div>
				<div class="about_content ql-snow ql-editor" v-html="aboutUsDetail.content"></div>
				<div class="about_idea1" />
				<div class="about_idea2" />
				<div class="about_idea3" />
				<div class="about_idea4" />
				<div class="about_more" @click="toDetail('aboutusDetail',aboutUsDetail)">
					<span>更多</span>
					<span class="icon iconfont icon-gengduo1"></span>
				</div>
			</div>
		</div>
		<!-- 关于我们 -->

		<!-- 系统简介 -->
		<div id="system" class="animate__animated">
			<div class="system_item">
				<div class="system_title_box">
					<div class="system_title">{{systemIntroductionDetail.title}}</div>
					<div class="system_subtitle">{{systemIntroductionDetail.subtitle}}</div>
				</div>
				<div class="system_img">
					<img :src="baseUrl + systemIntroductionDetail.picture1">
					<img :src="baseUrl + systemIntroductionDetail.picture2">
					<img :src="baseUrl + systemIntroductionDetail.picture3">
				</div>
				<div class="system_content ql-snow ql-editor" v-html="systemIntroductionDetail.content"></div>
				<div class="system_idea1" />
				<div class="system_idea2" />
				<div class="system_idea3" />
				<div class="system_idea4" />
				<div class="system_more" @click="toDetail('systemintroDetail',systemIntroductionDetail)">
					<span>更多</span>
					<span class="icon iconfont icon-gengduo1"></span>
				</div>
			</div>
		</div>
		<!-- 系统简介 -->
		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">公告栏</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<!-- 样式十 -->
			<div v-if="newsList.length" class="list list10 index-pv1">
				<div v-if="newsList.length>0" @click="toDetail('newsDetail', newsList[0])" class="list-item1 animation-box">
					<img :src="baseUrl + newsList[0].picture" alt="">
					<div class="name line1">{{newsList[0].title}}</div>
					<div class="desc line2">{{newsList[0].introduction}}</div>
					<div class="time_item">
						<span class="icon iconfont icon-shijian21"></span>
						<span class="label">发布时间：</span>
						<span class="text">{{newsList[0].addtime}}</span>
					</div>
					<div class="publisher_item">
						<span class="icon iconfont icon-geren16"></span>
						<span class="label">发布人：</span>
						<span class="text">{{newsList[0].name}}</span>
					</div>
					<div class="like_item">
						<span class="icon iconfont icon-zan10"></span>
						<span class="label">点赞数：</span>
						<span class="text">{{newsList[0].thumbsupnum}}</span>
					</div>
					<div class="collect_item">
						<span class="icon iconfont icon-shoucang10"></span>
						<span class="label">收藏量：</span>
						<span class="text">{{newsList[0].storeupnum}}</span>
					</div>
					<div class="view_item">
						<span class="icon iconfont icon-chakan9"></span>
						<span class="label">点击量：</span>
						<span class="text">{{newsList[0].clicknum}}</span>
					</div>
					<div class="new10-list-item-identification">新闻动态</div>
				</div>
				<div class="right_box" v-if="newsList.length>1">
					<div v-for="(item,index) in newsList" v-if="index<4 && index>0" :key="index" @click="toDetail('newsDetail', item)" class="list-item2 animation-box">
						<div class="name line1">{{ item.title }}</div>
						<div class="desc line2">{{ item.introduction }}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{item.addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{item.name}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{item.thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{item.storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan9"></span>
							<span class="label">点击量：</span>
							<span class="text">{{item.clicknum}}</span>
						</div>
						<div class="new10-list-item-identification">新闻动态</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
		<!-- 新闻资讯 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				aboutUsDetail: {},
				systemIntroductionDetail: {},
				newsList: [],





			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getNewsList();
			this.getAboutUs();
			this.getSystemIntroduction();
			this.getList();
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},


			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_newsnews',css:'animate__'},
				]
			
				for (let i in arr) {
					let doc = document.getElementById(arr[i].id)
					if (doc) {
						let top = doc.offsetTop
						let win_top = window.innerHeight + window.pageYOffset
						// console.log(top,win_top)
						if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
							// console.log(doc)
							doc.classList.add(arr[i].css)
						}
					}
				}
			},
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getAboutUs() {
				this.$http.get('aboutus/detail/1', {}).then(res => {
					if(res.data.code == 0) {
						this.aboutUsDetail = res.data.data;
					}
				})
			},
			getSystemIntroduction() {
				this.$http.get('systemintro/detail/1', {}).then(res => {
					if(res.data.code == 0) {
						this.systemIntroductionDetail = res.data.data;
					}
				})
			},
			getNewsList() {
				let data = {
					page: 1,
					limit: 4,
					sort: 'addtime',
					order: 'desc'
				}
				this.$http.get('news/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.newsList = res.data.data.list;
					
					}
				});
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
			
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		padding: 0;
		margin: 0 auto;
		flex-direction: column;
		max-width: 1300px;
		display: flex;
		width: 100%;
		#about {
			padding: 30px 0;
			margin: 0;
			overflow: hidden;
			background: none;
			width: 100%;
			position: relative;
			order: 3;
			height: auto;
			.about_item {
				padding: 0;
				display: flex;
				width: 100%;
				position: relative;
				flex-wrap: wrap;
				.about_title_box {
					padding: 0 0 0 30px;
					margin: 0 0 20px 0;
					color: #fff;
					background: url(http://codegen.caihongy.cn/20250214/555fe47ac645441b9a9b0f549fd8c99c.png) no-repeat left center;
					width: 100%;
					line-height: 70px;
					text-align: left;
					.about_title {
						color: inherit;
						font-weight: 600;
						width: 100%;
						font-size: 22px;
					}
					.about_subtitle {
						margin: 0 0 10px;
						color: #999;
						display: none;
						width: 100%;
						font-size: 20px;
						line-height: 1.5;
						text-align: center;
					}
				}
				.about_img {
					border: none;
					padding: 0;
					grid-template-columns: 1fr 1fr;
					grid-template-rows: 1fr 1fr;
					display: grid;
					gap: 20px;
					width: 560px;
					height: 400px;
					img:nth-child(1) {
						grid-row: 1 / 2;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 270px;
						grid-column: 1 / 2;
						height: 190px;
					}
					img:nth-child(2) {
						grid-row: 1 / 3;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 100%;
						grid-column: 2 / 3;
						height: 400px;
					}
					img:nth-child(3) {
						grid-row: 2 / 3;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 100%;
						grid-column: 1 / 2;
						height: 190px;
					}
				}
				.about_content {
					padding: 50px;
					margin: 0 0 0 30px;
					color: #fff;
					display: flex;
					letter-spacing: 1px;
					font-size: 16px;
					overflow: hidden;
					background: #80BE1B;
					flex: auto;
					width: 0;
					justify-content: flex-start;
					align-items: flex-start;
					height: auto;
				}
				.about_idea1 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.about_idea2 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.about_idea3 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.about_idea4 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.about_more {
					border: 0;
					cursor: pointer;
					margin: 0;
					top: 0;
					background: #fff;
					display: none;
					width: 80px;
					line-height: 32px;
					position: absolute;
					right: 0;
					text-align: center;
					span:nth-child(1) {
						color: #0E667D;
						font-size: 12px;
					}
					span:nth-child(2) {
						color: #0E667D;
						font-size: 12px;
					}
				}
				.about_more:hover {
					opacity: 0.9;
				}
			}
		}
		#system {
			padding: 30px 0;
			margin: 0;
			overflow: hidden;
			background: none;
			width: 100%;
			position: relative;
			order: 7;
			height: auto;
			.system_item {
				padding: 0;
				display: flex;
				width: 100%;
				position: relative;
				flex-wrap: wrap;
				.system_title_box {
					padding: 0 0 0 30px;
					margin: 0 0 20px 0;
					color: #fff;
					background: url(http://codegen.caihongy.cn/20250214/555fe47ac645441b9a9b0f549fd8c99c.png) no-repeat left center;
					width: 100%;
					line-height: 70px;
					text-align: left;
					.system_title {
						color: inherit;
						font-weight: 600;
						width: 100%;
						font-size: 22px;
					}
					.system_subtitle {
						margin: 0 0 10px;
						color: #999;
						display: none;
						width: 100%;
						font-size: 20px;
						line-height: 1.5;
						text-align: center;
					}
				}
				.system_img {
					border: none;
					padding: 0;
					grid-template-columns: 1fr 1fr;
					grid-template-rows: 1fr 1fr;
					display: grid;
					gap: 20px;
					width: 560px;
					height: 400px;
					img:nth-child(1) {
						grid-row: 1 / 2;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 270px;
						grid-column: 1 / 2;
						height: 190px;
					}
					img:nth-child(2) {
						grid-row: 1 / 3;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 100%;
						grid-column: 2 / 3;
						height: 400px;
					}
					img:nth-child(3) {
						grid-row: 2 / 3;
						border-radius: 10px;
						margin: 0;
						object-fit: cover;
						display: block;
						width: 100%;
						grid-column: 1 / 2;
						height: 190px;
					}
				}
				.system_content {
					padding: 50px;
					margin: 0 0 0 30px;
					color: #fff;
					display: flex;
					letter-spacing: 1px;
					font-size: 16px;
					overflow: hidden;
					background: #80BE1B;
					flex: auto;
					width: 0;
					justify-content: flex-start;
					align-items: flex-start;
					height: auto;
				}
				.system_idea1 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.system_idea2 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.system_idea3 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.system_idea4 {
					background: url(http://codegen.caihongy.cn/20201114/7856ba26477849ea828f481fa2773a95.jpg) 0% 0% / cover no-repeat;
					display: none;
					width: 285px;
					height: 100px;
				}
				.system_more {
					border: 0;
					cursor: pointer;
					margin: 0;
					top: 0;
					background: #fff;
					display: none;
					width: 80px;
					line-height: 32px;
					position: absolute;
					right: 0;
					text-align: center;
					span:nth-child(1) {
						color: #0E667D;
						font-size: 12px;
					}
					span:nth-child(2) {
						color: #0E667D;
						font-size: 12px;
					}
				}
				.system_more:hover {
					opacity: 0.9;
				}
			}
		}
		.news {
			padding: 0;
			margin: 0;
			overflow: hidden;
			background: none;
			width: 100%;
			position: relative;
			order: 2;
			height: auto;
			.news_title_box {
				padding: 0 0 0 30px;
				margin: 0;
				color: #fff;
				background: url(http://codegen.caihongy.cn/20250214/cbf3a0b667b74b1bb1f498b9ddee8d30.png) no-repeat left center;
				font-weight: 600;
				letter-spacing: 1px;
				width: 100%;
				font-size: 24px;
				line-height: 70px;
				text-align: left;
				.news_title {
					color: inherit;
					font-weight: 600;
					font-size: 24px;
				}
				.news_subhead {
					margin: 0 0 10px;
					color: #999;
					display: none;
					width: 100%;
					font-size: 20px;
					line-height: 1.5;
					text-align: center;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 10px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1.1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list10 {
				padding: 0;
				margin: 30px 0 0;
				background: none;
				display: flex;
				width: 100%;
				height: auto;
				.list-item1 {
					border-radius: 10px;
					margin: 0 40px 0 0;
					overflow: hidden;
					background: #343434;
					flex: auto;
					width: 0;
					position: relative;
					height: auto;
					img {
						object-fit: cover;
						display: block;
						width: 100%;
						height: 300px;
					}
					.name {
						padding: 0 10px;
						color: #fff;
						font-size: 16px;
						line-height: 24px;
					}
					.desc {
						padding: 0 10px;
						max-height: 72px;
						overflow: hidden;
						color: #FFFFFF;
						font-size: 14px;
						line-height: 24px;
					}
					.time_item {
						padding: 0 10px;
						color: #5BD6A7;
						.icon {
							margin: 0 2px 0 0;
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.publisher_item {
						padding: 0 10px;
						color: #46B535;
						display: inline-block;
						.icon {
							margin: 0 2px 0 0;
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.like_item {
						padding: 0 10px;
						color: #46B535;
						display: inline-block;
						.icon {
							margin: 0 2px 0 0;
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.collect_item {
						padding: 0 10px;
						color: #46B535;
						display: inline-block;
						.icon {
							margin: 0 2px 0 0;
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.view_item {
						padding: 0 10px;
						color: #46B535;
						display: inline-block;
						.icon {
							margin: 0 2px 0 0;
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.label {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
						.text {
							color: inherit;
							font-size: 12px;
							line-height: 1.5;
						}
					}
					.new10-list-item-identification {
						cursor: pointer;
						padding: 0 10px;
						margin: 0 10px 10px;
						color: #999;
						background: #fff;
						display: inline-block;
						font-size: 12px;
						line-height: 24px;
					}
				}
				.right_box {
					border-radius: 10px;
					padding: 10px;
					margin: 0;
					overflow: hidden;
					flex-direction: column;
					background: #fff;
					display: flex;
					width: 540px;
					justify-content: space-between;
					position: relative;
					height: auto;
					.list-item2 {
						padding: 0 0 10px 0 ;
						background: none;
						width: 100%;
						border-color: #86BE7D;
						border-width: 0 0 2px 0;
						position: relative;
						border-style: solid;
						height: auto;
						.name {
							padding: 0;
							color: #000;
							font-size: 16px;
							line-height: 24px;
						}
						.desc {
							padding: 0;
							max-height: 72px;
							overflow: hidden;
							color: #666;
							font-size: 14px;
							line-height: 24px;
						}
						.time_item {
							padding: 0;
							color: #5BD6A7;
							.icon {
								margin: 0 2px 0 0;
								color: inherit;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: inherit;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: inherit;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.publisher_item {
							padding: 0 10px 0 0;
							display: inline-block;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.like_item {
							padding: 0 10px 0 0;
							display: inline-block;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.collect_item {
							padding: 0 10px 0 0;
							display: inline-block;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.view_item {
							padding: 0 10px 0 0;
							display: inline-block;
							.icon {
								margin: 0 2px 0 0;
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.label {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #666;
								font-size: 12px;
								line-height: 1.5;
							}
						}
						.new10-list-item-identification {
							padding: 0 10px;
							color: #999;
							background: #343434;
							display: inline-block;
							font-size: 12px;
							line-height: 24px;
						}
					}
				}
			}
			.moreBtn {
				border: 0;
				cursor: pointer;
				margin: 0;
				color: #fff;
				display: block;
				line-height: 70px;
				right: 0;
				top: 0;
				background: #80BE1B;
				width: 150px;
				position: absolute;
				text-align: center;
				height: 70px;
				.text {
					color: inherit;
					font-size: 12px;
				}
				.icon {
					color: inherit;
					font-size: 12px;
				}
			}
		}
	}
</style>
