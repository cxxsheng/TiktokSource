package com.ss.android.ugc.aweme.easyToHard;

import X.C410450FwO;
import X.C412370FzU;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class AdDoneOneMoreApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RealApi.class);

    public interface RealApi {
        @POST("/luckycat/aweme/v1/task/done/excitation_ad/one_more")
        Observable<C410450FwO> completeExcitationAdOneMore(@Body C412370FzU c412370FzU);

        @POST("/api/incentive/easy_hard/excitation_ad/one_more/done")
        Observable<C410450FwO> completeWatchAdTaskOneMore(@Body C412370FzU c412370FzU);
    }
}
