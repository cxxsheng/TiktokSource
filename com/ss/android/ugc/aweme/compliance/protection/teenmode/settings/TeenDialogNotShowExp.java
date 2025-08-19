package com.ss.android.ugc.aweme.compliance.protection.teenmode.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("teen_dialog_never_show")
/* loaded from: classes.dex */
public final class TeenDialogNotShowExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TeenDialogNotShowExp$isOpen$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.settings.TeenDialogNotShowExp$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "teen_dialog_never_show", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.set1.TeenDialogNotShowExp$isOpen$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = TeenDialogNotShowExp.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }
}
