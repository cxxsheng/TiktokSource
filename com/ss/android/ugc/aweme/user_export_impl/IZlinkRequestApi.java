package com.ss.android.ugc.aweme.user_export_impl;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;

/* loaded from: classes32.dex */
public interface IZlinkRequestApi {
    @GET
    Call<TypedInput> requestZlink(@Url String str);
}
