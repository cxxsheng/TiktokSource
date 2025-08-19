package com.ss.android.ugc.aweme.im.abtest;

import X.C01N7;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_pet_ai_acb_at_enable")
/* loaded from: classes.dex */
public final class IMPetAIAcbATSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMPetAIAcbATSetting$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMPetAIAcbATSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Boolean boolValueOf;
            boolean zBooleanValue = true;
            try {
                boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_pet_ai_acb_at_enable", 31744, true));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMPetAIAcbATSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                Lazy lazy = IMPetAIAcbATSetting.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });

    public static boolean LIZ() {
        if (C01N7.LIZ && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
