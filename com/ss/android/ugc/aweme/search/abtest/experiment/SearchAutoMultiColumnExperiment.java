package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_pad_search_multiple_style")
/* loaded from: classes.dex */
public final class SearchAutoMultiColumnExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchAutoMultiColumnExperiment$isOpen$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment$isOpen$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (!ABManager.getInstance().getBooleanValue(true, "enable_pad_search_multiple_style", 31744, false)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
