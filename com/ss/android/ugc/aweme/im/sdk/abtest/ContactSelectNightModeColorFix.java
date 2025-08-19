package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("contact_select_night_mode_color_fix")
/* loaded from: classes.dex */
public final class ContactSelectNightModeColorFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ContactSelectNightModeColorFix$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectNightModeColorFix$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "contact_select_night_mode_color_fix", 31744, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ContactSelectNightModeColorFix$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                booleanValue = false;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
