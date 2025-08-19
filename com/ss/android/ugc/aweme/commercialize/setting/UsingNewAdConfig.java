package com.ss.android.ugc.aweme.commercialize.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("use_new_ad_config")
/* loaded from: classes.dex */
public final class UsingNewAdConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UsingNewAdConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.setting.UsingNewAdConfig$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "use_new_ad_config", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.set.UsingNewAdConfig$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = UsingNewAdConfig.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
