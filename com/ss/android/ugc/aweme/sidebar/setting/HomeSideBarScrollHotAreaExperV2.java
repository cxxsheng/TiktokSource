package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("home_sidebar_android_scroll_hot_area")
/* loaded from: classes.dex */
public final class HomeSideBarScrollHotAreaExperV2 {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Float>() { // from class: com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarScrollHotAreaExperV2$hotWidth$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float floatValue = -1.0f;
            try {
                floatValue = ABManager.getInstance().getFloatValue(true, "home_sidebar_android_scroll_hot_area", 31744, -1.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.set.HomeSideBarScrollHotAreaExperV2$hotWidth$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeSideBarScrollHotAreaExperV2.LIZ;
            }
            return Float.valueOf(floatValue);
        }
    });
}
