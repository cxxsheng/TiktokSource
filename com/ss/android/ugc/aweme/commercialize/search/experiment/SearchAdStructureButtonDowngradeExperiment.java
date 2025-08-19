package com.ss.android.ugc.aweme.commercialize.search.experiment;

import X.C402001aZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.AdConfigCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_ad_structure_button_downgrade")
/* loaded from: classes.dex */
public final class SearchAdStructureButtonDowngradeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAdStructureButtonDowngradeExperiment$enabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdStructureButtonDowngradeExperiment$enabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zBooleanValue = true;
            try {
                Lazy lazy = AdConfigCenter.LIZ;
                zBooleanValue = ((Boolean) C402001aZ.LIZ(Boolean.valueOf(((Boolean) AdConfigCenter.LIZIZ.getValue()).booleanValue()), Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "search_ad_structure_button_downgrade", 31744, true)), "search_ad_structure_button_downgrade")).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.ex.SearchAdStructureButtonDowngradeExperiment$enabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = SearchAdStructureButtonDowngradeExperiment.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
