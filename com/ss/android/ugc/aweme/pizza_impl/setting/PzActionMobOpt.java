package com.ss.android.ugc.aweme.pizza_impl.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("pizza_enable_mob_component_action")
/* loaded from: classes.dex */
public final class PzActionMobOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pizza_impl.setting.PzActionMobOpt$enableMob$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "pizza_enable_mob_component_action", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.set.PzActionMobOpt$enableMob$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = PzActionMobOpt.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
