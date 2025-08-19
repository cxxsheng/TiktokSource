package com.bytedance.ies.ugc.aweme.learning.page.fullscreen;

import X.C03B7;
import X.C1068800doJ;
import X.InterfaceC1992507kW;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public /* synthetic */ class LearningFeedParams$appendVVHNodeParam$1 extends AdaptedFunctionReference implements Function2<String, String, Unit> {
    public LearningFeedParams$appendVVHNodeParam$1(Object obj) {
        super(2, obj, C1068800doJ.class, "appendParam", "appendParam(Lcom/bytedance/ies/ugc/aweme/track/chain/TrackParams;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/metrics/BaseMetricsEvent$ParamRule;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C1068800doJ.LIZ((C03B7) this.receiver, p0, str, InterfaceC1992507kW.LIZ);
    }
}
