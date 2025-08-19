package com.ss.android.ugc.aweme.experiment;

import X.C2319031FjG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("lucky_dog_init_lock")
/* loaded from: classes.dex */
public final class LuckyDogInitLockOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.LuckyDogInitLockOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                if (!C2319031FjG.LJ()) {
                    booleanValue = ABManager.getInstance().getBooleanValue(true, "lucky_dog_init_lock", 31744, false);
                } else {
                    booleanValue = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.LuckyDogInitLockOpt$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
