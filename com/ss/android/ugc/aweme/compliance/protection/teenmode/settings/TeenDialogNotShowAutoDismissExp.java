package com.ss.android.ugc.aweme.compliance.protection.teenmode.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_teen_alert_auto_close")
/* loaded from: classes.dex */
public final class TeenDialogNotShowAutoDismissExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TeenDialogNotShowAutoDismissExp$isOpen$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowAutoDismissExp$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "enable_teen_alert_auto_close", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.set1.TeenDialogNotShowAutoDismissExp$isOpen$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = TeenDialogNotShowAutoDismissExp.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
