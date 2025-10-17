const infoBox = document.getElementById("infoBox");

async function btnClick() //async告知浏览器本函数中有使用await的异步操作
{
	let telNum = document.getElementById("phonebox").value;  //let用于定义局部变量
	let strBody = "appKey=aF9e1bc07361428386F291C41a3D3401&num="+telNum; //定义http请求体
	
	var response = await fetch('http://route.showapi.com/6-1', {  // await 说明fetch是个异步函数，response不会立刻生成
		method:'post',
		headers:{'Content-Type':'application/x-www-form-urlencoded'}, //告诉服务器body内容的类型
		body: strBody});
	
	var data = await response.json(); //respinse对象用返回的数据建立一个json对象，即data
	infoBox.innerHTML = data.showapi_res_body.prov+" "+data.showapi_res_body.city +
	"<br />"+data.showapi_res_body.name+"用户";	
}
