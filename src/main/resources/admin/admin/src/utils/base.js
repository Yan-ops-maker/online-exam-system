const base = {
    get() {
        return {
            url : "http://localhost:8080/springboot7qtf21x8/",
            name: "springboot7qtf21x8",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springboot7qtf21x8/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "基于Web的《C语言程序设计》在线考试平台的设计与开发"
        } 
    }
}
export default base
