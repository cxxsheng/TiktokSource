package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_group_task_follow_mob_setting")
/* loaded from: classes.dex */
public final class ImGroupTaskSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImGroupTaskSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.ImGroupTaskSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (SettingsManager.getInstance().getIntValue("im_group_task_follow_mob_setting", 1) == 1) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImGroupTaskSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
