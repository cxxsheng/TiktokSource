package com.bytedance.ies.seclink.impl.v2;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;

/* loaded from: classes2.dex */
public interface SeclinkVerifyApiV2 {
    @FormUrlEncoded
    @POST
    Call<String> verifyV2(@Url String str, @Field("lang") String str2, @Field("aid") String str3, @Field(Scene.SCENE_SERVICE) String str4, @Field("target") String str5);
}
