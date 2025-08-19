package com.ss.android.ugc.aweme.live.api;

import X.C03WQ;
import X.C0T82;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes16.dex */
public interface IFeedReportUplinkApi {
    @UplinkService(10008)
    @POST
    Observable<Unit> reportBrowse(@Body C03WQ c03wq, @Header("live_preview_room_first_browse") boolean z);

    @UplinkService(10007)
    @POST
    Observable<Unit> reportExposure(@Body C0T82 c0t82);
}
