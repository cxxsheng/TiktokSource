package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("lpp_report_entrance_display")
/* loaded from: classes.dex */
public final class LongPressPanelReportExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LongPressPanelReportExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelReportExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "lpp_report_entrance_display", 31744, false));
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(((Boolean) LIZ.getValue()).booleanValue());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
