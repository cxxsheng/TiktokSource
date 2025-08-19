package com.ss.android.ugc.aweme.punished;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import defpackage.CreativePunishedResponse;
import io.reactivex.Observable;

/* loaded from: classes9.dex */
public final class CreativePunishedRequestApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface AlertApi {
        @GET("/aweme/v3/light/account/disposal/status/")
        Observable<CreativePunishedResponse> getUserPublishStatus(@Query("source") String str);
    }
}
