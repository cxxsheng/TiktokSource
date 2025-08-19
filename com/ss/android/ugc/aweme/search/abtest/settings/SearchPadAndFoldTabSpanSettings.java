package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_pad_and_fold_tab_span_settings")
/* loaded from: classes.dex */
public final class SearchPadAndFoldTabSpanSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchPadAndFoldTabSpanSettings$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchPadAndFoldTabSpanSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 24;
            try {
                intValue = SettingsManager.getInstance().getIntValue("search_pad_and_fold_tab_span_settings", 24);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.set1.SearchPadAndFoldTabSpanSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Integer.valueOf(intValue);
        }
    });
}
