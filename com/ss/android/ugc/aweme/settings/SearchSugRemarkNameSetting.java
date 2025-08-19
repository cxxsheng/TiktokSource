package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_sug_remark_name")
/* loaded from: classes.dex */
public final class SearchSugRemarkNameSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchSugRemarkNameSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.SearchSugRemarkNameSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("search_sug_remark_name", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.SearchSugRemarkNameSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchSugRemarkNameSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
