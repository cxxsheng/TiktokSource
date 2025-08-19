package com.ss.android.ugc.aweme.feed.helper;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class FeedAdaptionAB {
    public static final FeedAdaptionAB LIZ = new FeedAdaptionAB();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedAdaptionAB$isOpenAdaptionThree$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.helper.FeedAdaptionAB$isOpenAdaptionThree$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.TRUE;
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        if (QPerformanceOptAB.LIZ()) {
            LIZ.getClass();
            return ((Boolean) LIZIZ.getValue()).booleanValue();
        }
        return ABManager.getInstance().getBooleanValue(true, "is_open_feed_adaption_three", 31744, false);
    }
}
