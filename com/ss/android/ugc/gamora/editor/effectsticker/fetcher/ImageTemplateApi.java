package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.C2306281F9b;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface ImageTemplateApi {
    @POST("templates/panel")
    Observable<C2306281F9b> getTemplatePanel(@Body JsonObject jsonObject, @Query("template_channel") String str);
}
