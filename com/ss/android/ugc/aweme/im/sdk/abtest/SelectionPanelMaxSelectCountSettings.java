package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("vertical_selection_panel_max_select_count")
/* loaded from: classes.dex */
public final class SelectionPanelMaxSelectCountSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SelectionPanelMaxSelectCountSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 25;
            try {
                intValue = SettingsManager.getInstance().getIntValue("vertical_selection_panel_max_select_count", 25);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.SelectionPanelMaxSelectCountSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SelectionPanelMaxSelectCountSettings.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
