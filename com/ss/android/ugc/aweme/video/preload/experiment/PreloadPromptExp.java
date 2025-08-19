package com.ss.android.ugc.aweme.video.preload.experiment;

import X.C01F1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("preload_prompt_config")
/* loaded from: classes.dex */
public final class PreloadPromptExp {

    @Group(isDefault = true, value = "开启")
    public static final C01F1 LIZ = new C01F1(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((PreloadPromptExp$expValue$2) new Function0<C01F1>() { // from class: com.ss.android.ugc.aweme.video.preload.experiment.PreloadPromptExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01F1 invoke() {
            C01F1 c01f1;
            try {
                c01f1 = (C01F1) ABManager.getInstance().getValueSafely(true, "preload_prompt_config", 31744, C01F1.class, PreloadPromptExp.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.pre1.ex.PreloadPromptExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (c01f1 == null) {
                return new C01F1(false, false, false);
            }
            return c01f1;
        }
    });
}
