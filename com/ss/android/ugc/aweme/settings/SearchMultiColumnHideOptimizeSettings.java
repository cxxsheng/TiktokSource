package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_multi_column_hide_optimize_settings")
/* loaded from: classes.dex */
public final class SearchMultiColumnHideOptimizeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMultiColumnHideOptimizeSettings$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.SearchMultiColumnHideOptimizeSettings$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("search_multi_column_hide_optimize_settings", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.SearchMultiColumnHideOptimizeSettings$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchMultiColumnHideOptimizeSettings.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
