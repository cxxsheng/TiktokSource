package com.bytedance.bmf_mods_lite.downloader.custom;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.mime.TypedInput;

/* loaded from: classes32.dex */
public interface IDownloadRequester {
    @GET("/")
    Call<TypedInput> downloadFile();
}
