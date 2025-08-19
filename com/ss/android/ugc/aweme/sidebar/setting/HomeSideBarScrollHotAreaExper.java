package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("home_sidebar_scroll_hot_area")
/* loaded from: classes.dex */
public final class HomeSideBarScrollHotAreaExper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarScrollHotAreaExper$hotWidth$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Float] */
        /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Float] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            Lazy lazy = HomeSideBarScrollHotAreaExperV2.LIZ;
            float fFloatValue = ((Number) HomeSideBarScrollHotAreaExperV2.LIZ.getValue()).floatValue();
            if (fFloatValue < 0.0f) {
                try {
                    fFloatValue = ABManager.getInstance().getFloatValue(true, "home_sidebar_scroll_hot_area", 31744, -1.0f);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarScrollHotAreaExper$hotWidth$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = HomeSideBarScrollHotAreaExper.LIZ;
                    fFloatValue = -1.0f;
                }
            }
            Lazy lazy3 = HomeSideBarScrollHotAreaExper.LIZ;
            if (fFloatValue <= -1.0f) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = Float.valueOf(0.0f);
                callScope.setHasMatched(true);
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Float.valueOf(48.0f);
                }
                fFloatValue = ((Number) callScope.getCallResult().value).floatValue();
            }
            return Float.valueOf(fFloatValue);
        }
    });

    public static float LIZ() {
        return ((Number) LIZ.getValue()).floatValue();
    }
}
