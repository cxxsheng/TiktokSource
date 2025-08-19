package com.ss.android.ugc.aweme.discover.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_new_masked_search_enable")
/* loaded from: classes.dex */
public final class SearchNewMaskedSearchEnableExperment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchNewMaskedSearchEnableExperment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.discover.settings.SearchNewMaskedSearchEnableExperment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "search_new_masked_search_enable", 31744, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.set1.SearchNewMaskedSearchEnableExperment$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchNewMaskedSearchEnableExperment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
