package com.ss.android.ugc.aweme.dylite_assistant.net;

import X.C963500b4T;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes17.dex */
public interface IDyliteAssistantApi {
    @GET
    Observable<C963500b4T> doGet(@Url String str, @Header("Pitaya-Feature") String str2);
}
