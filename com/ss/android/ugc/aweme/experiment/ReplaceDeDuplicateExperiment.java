package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("deduplication_after_replace_items")
/* loaded from: classes.dex */
public final class ReplaceDeDuplicateExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ReplaceDeDuplicateExperiment$deDuplicate$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.ReplaceDeDuplicateExperiment$deDuplicate$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("deduplication_after_replace_items", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ReplaceDeDuplicateExperiment$deDuplicate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = ReplaceDeDuplicateExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
