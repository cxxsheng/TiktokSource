package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_anchor_truncate_disable")
/* loaded from: classes.dex */
public final class SearchAnchorTruncateDisableSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAnchorTruncateDisableSetting$disable$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.settings.SearchAnchorTruncateDisableSetting$disable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = SettingsManager.getInstance().getIntValue("search_anchor_truncate_disable", 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.SearchAnchorTruncateDisableSetting$disable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchAnchorTruncateDisableSetting.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
