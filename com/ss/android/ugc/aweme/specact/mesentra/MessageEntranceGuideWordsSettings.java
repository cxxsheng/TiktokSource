package com.ss.android.ugc.aweme.specact.mesentra;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ug_notice_optimize_guide_words")
/* loaded from: classes.dex */
public final class MessageEntranceGuideWordsSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MessageEntranceGuideWordsSettings$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceGuideWordsSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = "";
            try {
                stringValue = SettingsManager.getInstance().getStringValue("ug_notice_optimize_guide_words", "");
                return stringValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.MessageEntranceGuideWordsSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = MessageEntranceGuideWordsSettings.LIZ;
                return stringValue;
            }
        }
    });
}
