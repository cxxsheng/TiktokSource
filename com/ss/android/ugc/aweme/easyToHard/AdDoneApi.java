package com.ss.android.ugc.aweme.easyToHard;

import X.C410440FwN;
import X.C410550FwY;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class AdDoneApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @POST("/luckycat/aweme/v1/task/done/excitation_ad_incentive_bargain_treasure")
        Observable<C410440FwN> completeExcitationAdTreasureBox(@Body C410550FwY c410550FwY);

        @POST("/api/incentive/easy_hard/excitation_ad/done")
        Observable<C410440FwN> completeWatchAdTask(@Body C410550FwY c410550FwY);
    }
}
