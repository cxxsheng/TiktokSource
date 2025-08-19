package com.ss.android.ugc.aweme.playlet.tab.ug;

import X.C412300FzN;
import X.C966410b9A;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes40.dex */
public interface PlayletWidgetUgTaskApi {
    public static final C412300FzN LIZ = C412300FzN.LIZ;

    @POST("/aweme/ug/common/luckyapi/v1/common/playlet_widget/desktop_reward/")
    Observable<PlayletWidgetUgTaskResponse> desktopReward();

    @POST("/aweme/ug/common/luckyapi/v1/common/playlet_widget/float_tips/")
    Observable<PlayletFloatTipsResponse> floatTips(@Body C966410b9A c966410b9A);

    @POST("/aweme/ug/common/luckyapi/v1/common/playlet_widget/install_reward/")
    Observable<PlayletWidgetUgTaskResponse> installReward();
}
