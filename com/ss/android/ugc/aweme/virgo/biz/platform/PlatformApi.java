package com.ss.android.ugc.aweme.virgo.biz.platform;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface PlatformApi {
    @GET
    Observable<String> getOptiDataConfig(@Url String str);
}
