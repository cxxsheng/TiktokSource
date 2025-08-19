package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_recover_acb_setting")
/* loaded from: classes.dex */
public final class AbTestRecoverAcbSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AbTestRecoverAcbSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.AbTestRecoverAcbSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_recover_acb_setting", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.AbTestRecoverAcbSetting$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AbTestRecoverAcbSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
