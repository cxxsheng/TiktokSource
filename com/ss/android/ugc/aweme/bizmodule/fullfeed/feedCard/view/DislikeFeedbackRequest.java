package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view;

import Y.AConsumerS97S0100000_9;
import android.content.Context;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DislikeFeedbackRequest {
    public final NotInterestingCommonFeedApi LIZ = (NotInterestingCommonFeedApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(NotInterestingCommonFeedApi.class);

    public final void LIZ(Context context, LongPressDialogConfig config, String poiId, int i, String toastDes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(toastDes, "toastDes");
        Aweme awemeLIZLLL = config.LIZLLL();
        if (awemeLIZLLL != null) {
            NotInterestingCommonFeedApi notInterestingCommonFeedApi = this.LIZ;
            String aid = awemeLIZLLL.getAid();
            if (aid == null) {
                aid = "";
            }
            notInterestingCommonFeedApi.disLikeAweme(aid, poiId, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS91S1200000_9(config, context, toastDes, 1), 10), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(context, 109), 10));
        }
    }
}
