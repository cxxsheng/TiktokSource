package com.ss.android.ugc.aweme.teen.detailfeed.viewmodel;

import X.C1304650jwi;
import Y.AConsumerS100S0100000_13;
import com.ss.android.ugc.aweme.teen.detailfeed.api.TeenDetailApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TeenDetailFeedViewModel extends C1304650jwi {
    public static final /* synthetic */ int u = 0;

    public final void Yk1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        TeenDetailApi.TeenDetailRetrofitApi teenDetailRetrofitApi = TeenDetailApi.LIZ;
        TeenDetailApi.LIZ.getAwemeList(aid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 650), 101), new AConsumerS100S0100000_13((Function1) new ALambdaS893S0100000_9(this, 684), 101));
    }
}
