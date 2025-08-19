package com.ss.android.ugc.aweme.socialrelation.read.biz.friend;

import X.AnonymousClass1137;
import X.C19391710n2;
import X.C381850ErM;
import X.C381870ErO;
import X.C381950ErW;
import X.C382340Es9;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.socialrelation.relation.friend.SRFriendListSortBy;
import io.reactivex.Observable;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS19S0010000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SRFriendListApiRepo {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(C381850ErM param, C381950ErW netApiParams, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(netApiParams, "netApiParams");
        if (param.LIZJ == SRFriendListSortBy.AFFINITY) {
            i = 1;
        } else {
            i = 0;
        }
        Observable observableDoOnNext = C19391710n2.LIZIZ.LJJIIZI().LIZJ(false, new AnonymousClass1137(10, 0, Integer.valueOf(netApiParams.LIZ), netApiParams.LIZIZ, 0, 0, i, false, true, Integer.valueOf(netApiParams.LIZJ), 0)).doOnNext(new AConsumerS96S0100000_8(new ALambdaS19S0010000_8(z, 0), 30));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    public static Observable LIZIZ(C381870ErO param, C382340Es9 netApiParams, boolean z) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(netApiParams, "netApiParams");
        netApiParams.getClass();
        Observable observableDoOnError = C19391710n2.LIZIZ.LJJIIZI().LIZJ(true, new AnonymousClass1137(10, 0, 35, null, 0, 0, 1, false, true, 0, 0)).doOnNext(new AConsumerS96S0100000_8(new ALambdaS19S0010000_8(z, 1), 30)).doOnError(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(301), 30));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
