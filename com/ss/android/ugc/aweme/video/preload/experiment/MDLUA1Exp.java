package com.ss.android.ugc.aweme.video.preload.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("dataloader_key_string_set_custom_ua_1")
/* loaded from: classes.dex */
public final class MDLUA1Exp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MDLUA1Exp$expValue$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.MDLUA1Exp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue;
            try {
                stringValue = ABManager.getInstance().getStringValue(true, "dataloader_key_string_set_custom_ua_1", 31744, "aweme");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.MDLUA1Exp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                stringValue = null;
            }
            if (stringValue == null) {
                Lazy lazy = MDLUA1Exp.LIZ;
                return "aweme";
            }
            return stringValue;
        }
    });
}
