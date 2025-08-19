package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_digg_notify_setting")
/* loaded from: classes.dex */
public final class ImDiggNotifySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImDiggNotifySetting$isOn$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImDiggNotifySetting$isOn$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            try {
                if (SettingsManager.getInstance().getIntValue("im_digg_notify_setting", 1) != 1) {
                    z = false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ImDiggNotifySetting$isOn$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
