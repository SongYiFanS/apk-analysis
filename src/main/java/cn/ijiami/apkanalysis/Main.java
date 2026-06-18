package cn.ijiami.apkanalysis;

import cn.ijiami.apkanalysis.entity.ParserResult;
import com.alibaba.fastjson.JSON;

import java.io.File;

/**
 * @author SongYiFan
 * @create 2024-12-27
 */
public class Main {

    public static void main(String[] args) {

       ParserResult result = ApkAnalysis.analyze("D:\\automation\\医废监管在线.apk");
        System.out.println(JSON.toJSONString(result));

    }

}
