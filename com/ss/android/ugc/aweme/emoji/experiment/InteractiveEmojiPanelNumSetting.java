package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_interactive_panel_num_config")
/* loaded from: classes.dex */
public final class InteractiveEmojiPanelNumSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((InteractiveEmojiPanelNumSetting$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.emoji.experiment.InteractiveEmojiPanelNumSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 12;
            try {
                intValue = SettingsManager.getInstance().getIntValue("im_interactive_panel_num_config", 12);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.ex.InteractiveEmojiPanelNumSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = InteractiveEmojiPanelNumSetting.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
