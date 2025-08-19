package com.ss.android.ugc.aweme.main.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("ma_tabmanager_instance_cache")
/* loaded from: classes.dex */
public final class MATabManagerInstanceSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.main.settings.MATabManagerInstanceSetting$mEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("ma_tabmanager_instance_cache", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.set1.MATabManagerInstanceSetting$mEnable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = MATabManagerInstanceSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
