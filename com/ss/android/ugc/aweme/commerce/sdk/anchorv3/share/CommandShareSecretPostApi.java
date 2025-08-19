package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share;

import X.C410500FwT;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface CommandShareSecretPostApi {
    @POST("/social/getCommandShareSecretSchema")
    Observable<Object> getCommandShareSecretSchema(@Body C410500FwT c410500FwT);
}
