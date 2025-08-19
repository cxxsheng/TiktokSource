package com.ss.android.ugc.aweme.goldbooster.unlogin;

import X.C1133730fV2;
import X.C1139710feg;
import X.C2045107t0;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface UnLoginPendantData {
    @POST("/aweme/ug/lite/luckyapi/v1/awemelite/redpacket/unlogin_report/")
    Observable<C1139710feg<C1133730fV2>> requestUnLoginPendantData(@Body C2045107t0 c2045107t0);
}
