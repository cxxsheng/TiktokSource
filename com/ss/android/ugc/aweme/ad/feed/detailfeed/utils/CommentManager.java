package com.ss.android.ugc.aweme.ad.feed.detailfeed.utils;

import X.C2325908xC;
import Y.AConsumerS92S0100000_4;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.CommentApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;

/* loaded from: classes45.dex */
public final class CommentManager {
    public static C2325908xC LIZ;
    public static int LIZIZ;

    public static void LIZ() {
        C2325908xC c2325908xC;
        String strLIZ;
        if (LIZIZ == 1 && (c2325908xC = LIZ) != null && c2325908xC.LIZIZ()) {
            CommentApi.RealApi realApi = CommentApi.LIZ;
            C2325908xC c2325908xC2 = LIZ;
            if (c2325908xC2 != null) {
                strLIZ = c2325908xC2.LIZ();
            } else {
                strLIZ = null;
            }
            CommentApi.LIZ.getCommentDetail(strLIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(164), 8), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(165), 8));
        }
    }
}
