package com.ss.android.ugc.aweme.pizza_impl.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("pizza_req_api_disable")
/* loaded from: classes.dex */
public final class PizzaRemoteApiDisable {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.pizza_impl.setting.PizzaRemoteApiDisable$mDisable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("pizza_req_api_disable", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.set.PizzaRemoteApiDisable$mDisable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = PizzaRemoteApiDisable.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
