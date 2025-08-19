package com.ss.android.ugc.aweme.permission.description.experiments;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("permission_description_text_refactor_enable")
/* loaded from: classes.dex */
public final class PermissionTextCodeRefactor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PermissionTextCodeRefactor$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.permission.description.experiments.PermissionTextCodeRefactor$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("permission_description_text_refactor_enable", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.per.description.exp4.PermissionTextCodeRefactor$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
