package com.ss.android.ugc.aweme.experiment;

import X.C02FQ;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_first_play_opt")
/* loaded from: classes.dex */
public final class FeedFirstPlayOpt {

    @Group(isDefault = true, value = "线上对照")
    public static final C02FQ[] LIZ = new C02FQ[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FeedFirstPlayOpt$value$2) new Function0<C02FQ[]>() { // from class: com.ss.android.ugc.aweme.experiment.FeedFirstPlayOpt$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C02FQ[] invoke() {
            ABManager aBManager = ABManager.getInstance();
            C02FQ[] c02fqArr = FeedFirstPlayOpt.LIZ;
            C02FQ[] c02fqArr2 = (C02FQ[]) aBManager.getValueSafely(true, "feed_first_play_opt", 31744, C02FQ[].class, c02fqArr);
            if (c02fqArr2 == null) {
                C02FQ[] c02fqArr3 = FeedFirstPlayOpt.LIZ;
                return c02fqArr;
            }
            return c02fqArr2;
        }
    });

    public static int LIZ(String str) {
        if (str == null) {
            return 0;
        }
        for (C02FQ c02fq : (C02FQ[]) LIZIZ.getValue()) {
            if (Intrinsics.areEqual(c02fq.LIZ(), str)) {
                return c02fq.LIZIZ();
            }
        }
        return 0;
    }
}
