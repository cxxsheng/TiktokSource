package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("tablive_xtabservice_live_init_unbind_douyin")
/* loaded from: classes.dex */
public final class TabLiveDataLiveInitUnbindOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TabLiveDataLiveInitUnbindOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("tablive_xtabservice_live_init_unbind_douyin", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ab.TabLiveDataLiveInitUnbindOpt$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
