package com.bytedance.android.livesdk.verify;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface HotsoonVerifyApi {
    @FormUrlEncoded
    @POST("https://hotsoon.snssdk.com/hotsoon/user/realname_reset/")
    Observable<C941030aUE<Void>> unbindOldWithdrawAccount(@Field("set_uniq_realname") String str);
}
