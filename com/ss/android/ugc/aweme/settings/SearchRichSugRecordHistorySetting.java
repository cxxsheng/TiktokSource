package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_richsug_record_history")
/* loaded from: classes.dex */
public final class SearchRichSugRecordHistorySetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchRichSugRecordHistorySetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.settings.SearchRichSugRecordHistorySetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("search_richsug_record_history", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.SearchRichSugRecordHistorySetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchRichSugRecordHistorySetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
