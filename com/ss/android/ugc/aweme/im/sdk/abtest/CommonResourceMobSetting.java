package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_ttdownload_report_mob_setting")
/* loaded from: classes.dex */
public final class CommonResourceMobSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommonResourceMobSetting$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.CommonResourceMobSetting$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("im_ttdownload_report_mob_setting", false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.CommonResourceMobSetting$isOpen$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
