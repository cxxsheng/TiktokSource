package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("hp_track_black_list")
/* loaded from: classes.dex */
public final class HpTrackBlackList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HpTrackBlackList$mBlackList$2) new Function0<Map<String, ? extends Boolean>>() { // from class: com.ss.android.ugc.aweme.experiment.HpTrackBlackList$mBlackList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Boolean> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Lazy lazy = HpTrackBlackList.LIZ;
                return (Map) settingsManager.getValueSafely("hp_track_black_list", Map.class, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.HpTrackBlackList$mBlackList$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy2 = HpTrackBlackList.LIZ;
                return null;
            }
        }
    });
}
