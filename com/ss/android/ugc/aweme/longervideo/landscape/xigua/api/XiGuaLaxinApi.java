package com.ss.android.ugc.aweme.longervideo.landscape.xigua.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;

/* loaded from: classes.dex */
public interface XiGuaLaxinApi {
    @GET
    Call<Void> laxin(@Url String str);
}
