package com.ss.android.ugc.aweme.bigcard.api;

import X.C0G0B;
import X.C0G0O;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RecUserBigCardApiKt {
    public static final void LIZIZ(int i) {
        C0G0B.LIZ(((RecUserBigCardApi) C0G0O.LIZIZ.create(RecUserBigCardApi.class)).reportRate(i)).doOnError(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(72), 6)).subscribe();
    }

    public static final void LIZ(int i, String businessId, String cardId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        try {
            C0G0B.LIZ(((RecUserBigCardApi) C0G0O.LIZIZ.create(RecUserBigCardApi.class)).reportFeedback(cardId, 1, businessId, i)).doOnError(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(71), 6)).subscribe();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.api.RecUserBigCardApiKt", "reportRecUserBigCardFeedback", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
    }
}
