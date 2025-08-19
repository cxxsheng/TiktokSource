package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_xmoji_enable_exp")
/* loaded from: classes.dex */
public final class EmojiXEmojiEnableExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EmojiXEmojiEnableExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiEnableExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "im_xmoji_enable_exp", 31744, 2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.ex.EmojiXEmojiEnableExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                intValue = 0;
            }
            return Integer.valueOf(intValue);
        }
    });
}
