package com.ss.android.ugc.aweme.base.redpacket.api;

import X.C1139710feg;
import X.C1919100zvl;
import X.C21379518es;
import X.C21380118ey;
import X.C802602y5;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes40.dex */
public interface IRedPacketRequestApi {
    @POST("/aweme/ug/lite/luckyapi/v:version/awemelite/incentive_redpacket/rp_detail/")
    Observable<C1139710feg<C21379518es>> getRedPacketDetailApi(@Body RequestBody requestBody);

    @POST("/aweme/ug/lite/luckyapi/v:version/awemelite/incentive_redpacket/rp_open/")
    Observable<C1139710feg<C1919100zvl>> getRedPacketOpenApi(@Body RequestBody requestBody);

    @POST("/aweme/ug/lite/luckyapi/v:version/awemelite/incentive_redpacket/rp_status/")
    Observable<C1139710feg<C21380118ey>> getRedPacketStatusApi(@Body RequestBody requestBody);

    @POST("/aweme/ug/lite/luckyapi/v:version/awemelite/incentive_redpacket/assistant_push/")
    Observable<C1139710feg<C802602y5>> postRedPacketAssistantPush();
}
