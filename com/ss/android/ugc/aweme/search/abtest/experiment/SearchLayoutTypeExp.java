package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("use_layout_type_exp")
/* loaded from: classes.dex */
public final class SearchLayoutTypeExp {
    public static final SearchLayoutTypeExp INSTANCE = new SearchLayoutTypeExp();
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    public final boolean isOpen() {
        return LIZIZ;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((SearchLayoutTypeExp$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchLayoutTypeExp$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "use_layout_type_exp", 31744, 1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.SearchLayoutTypeExp$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    SearchLayoutTypeExp searchLayoutTypeExp = SearchLayoutTypeExp.INSTANCE;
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
