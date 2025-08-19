package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UgSettingExKt {
    public static final boolean sameActivity(UgAwemeActivitySetting ugAwemeActivitySetting, UgAwemeActivitySetting ugAwemeActivitySetting2) {
        boolean zAreEqual = false;
        if (ugAwemeActivitySetting2 == null || ugAwemeActivitySetting == null) {
            return false;
        }
        try {
            zAreEqual = Intrinsics.areEqual(ugAwemeActivitySetting.getActivityId(), ugAwemeActivitySetting2.getActivityId());
            return zAreEqual;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.glo.con1.set1.poj.ugs2", "samac", "java/lang/Exception", ProfileManager.VERSION);
            return zAreEqual;
        }
    }
}
