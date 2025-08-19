package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("set_edittext_when_keyword_id_null")
/* loaded from: classes.dex */
public final class DefaultSearchKeywordProviderExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((DefaultSearchKeywordProviderExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.components.absettings.DefaultSearchKeywordProviderExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "set_edittext_when_keyword_id_null", 31744, 1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.abs1.DefaultSearchKeywordProviderExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = DefaultSearchKeywordProviderExperiment.LIZ;
                    intValue = 0;
                }
                return Integer.valueOf(intValue);
            }
        });
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        boolean z = true;
        if (iIntValue != 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
