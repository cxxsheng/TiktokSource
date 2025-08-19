package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("fix_ai_and_brand_pendant_overlap")
/* loaded from: classes.dex */
public final class SearchFixAIAndBrandPendantOverlapSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchFixAIAndBrandPendantOverlapSetting$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.settings.SearchFixAIAndBrandPendantOverlapSetting$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("fix_ai_and_brand_pendant_overlap", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.set1.SearchFixAIAndBrandPendantOverlapSetting$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchFixAIAndBrandPendantOverlapSetting.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
