package com.bytedance.liko.memoryexplorer.upload;

import com.alibaba.fastjson.JSON;
import com.bytedance.liko.memoryexplorer.MemoryConfig;
import com.bytedance.liko.memoryexplorer.report.model.ExplorerAnalysisResult;
import com.bytedance.liko.memoryexplorer.report.model.UploadData;
import com.bytedance.liko.memoryexplorer.report.model.UploadHeader;
import com.bytedance.liko.memoryexplorer.report.model.UploadModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes21.dex */
public class AnalysisUploader {
    public static UploadHeader assembleHeader(MemoryConfig memoryConfig) {
        UploadHeader uploadHeader = new UploadHeader();
        uploadHeader.aid = memoryConfig.aid;
        uploadHeader.channel = memoryConfig.channel;
        uploadHeader.device_id = memoryConfig.device_id;
        uploadHeader.app_version = memoryConfig.app_version;
        String str = memoryConfig.update_versioncode;
        uploadHeader.update_version_code = str;
        uploadHeader.current_update_version_code = str;
        uploadHeader.os_version = memoryConfig.os_version;
        uploadHeader.os_api = memoryConfig.os_api;
        uploadHeader.device_model = memoryConfig.device_model;
        uploadHeader.device_brand = memoryConfig.device_brand;
        uploadHeader.device_manufacturer = memoryConfig.device_manufacturer;
        uploadHeader.process_name = memoryConfig.packageName;
        uploadHeader.version_name = memoryConfig.versionName;
        uploadHeader.version_code = memoryConfig.versioncode;
        uploadHeader.region = memoryConfig.region;
        uploadHeader.release_build = memoryConfig.release_build;
        return uploadHeader;
    }

    public static void uploadAnalysis(MemoryConfig memoryConfig, ExplorerAnalysisResult explorerAnalysisResult) {
        System.out.println("start uploadAnalysis");
        uploadToSlardar(explorerAnalysisResult, memoryConfig);
    }

    public static List<UploadData> assembleData(ExplorerAnalysisResult explorerAnalysisResult, MemoryConfig memoryConfig) {
        ArrayList arrayList = new ArrayList(1);
        UploadData uploadData = new UploadData();
        uploadData.memory_object = explorerAnalysisResult;
        arrayList.add(uploadData);
        return arrayList;
    }

    public static UploadModel assembleUploadModel(ExplorerAnalysisResult explorerAnalysisResult, MemoryConfig memoryConfig) {
        UploadHeader uploadHeaderAssembleHeader = assembleHeader(memoryConfig);
        List<UploadData> listAssembleData = assembleData(explorerAnalysisResult, memoryConfig);
        UploadModel uploadModel = new UploadModel();
        uploadModel.data = listAssembleData;
        uploadModel.header = uploadHeaderAssembleHeader;
        return uploadModel;
    }

    public static void uploadToSlardar(ExplorerAnalysisResult explorerAnalysisResult, MemoryConfig memoryConfig) {
        UploadModel uploadModelAssembleUploadModel = assembleUploadModel(explorerAnalysisResult, memoryConfig);
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(JSON.toJSONString(uploadModelAssembleUploadModel));
        sb.append("\n");
        printStream.println(StringBuilderCache.release(sb));
        if (!memoryConfig.uploadToSlardar) {
            return;
        }
        MediaType mediaType = MediaType.parse("application/json; charset=utf8");
        OkHttpClient okHttpClient = new OkHttpClient();
        RequestBody requestBodyCreate = RequestBody.create(mediaType, JSON.toJSONString(uploadModelAssembleUploadModel));
        Request.Builder builder = new Request.Builder();
        builder.url(memoryConfig.SERVERURL);
        builder.post(requestBodyCreate);
        okHttpClient.newCall(builder.build()).enqueue(new Callback() { // from class: com.bytedance.liko.memoryexplorer.upload.AnalysisUploader.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                System.out.println(iOException.toString());
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                System.out.println(response.toString());
                response.close();
            }
        });
    }
}
