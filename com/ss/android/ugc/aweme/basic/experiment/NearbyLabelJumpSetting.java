package com.ss.android.ugc.aweme.basic.experiment;

import X.C391901Xm;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("nearby_jump_label_interval_settings")
/* loaded from: classes.dex */
public final class NearbyLabelJumpSetting {

    @Group(isDefault = true)
    public static final C391901Xm LIZ = new C391901Xm(7, 3, 15, 6, 15, 20, 30, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((NearbyLabelJumpSetting$config$2) new Function0<C391901Xm>() { // from class: com.ss.android.ugc.aweme.basic.experiment.NearbyLabelJumpSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C391901Xm invoke() {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C391901Xm c391901Xm = NearbyLabelJumpSetting.LIZ;
            C391901Xm c391901Xm2 = (C391901Xm) settingsManager.getValueSafely("nearby_jump_label_interval_settings", C391901Xm.class, c391901Xm);
            if (c391901Xm2 == null) {
                C391901Xm c391901Xm3 = NearbyLabelJumpSetting.LIZ;
                return c391901Xm;
            }
            return c391901Xm2;
        }
    });
}
