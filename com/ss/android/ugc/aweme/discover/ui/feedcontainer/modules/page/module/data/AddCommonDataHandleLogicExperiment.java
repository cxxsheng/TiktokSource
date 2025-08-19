package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("add_common_data_handle_logic")
/* loaded from: classes.dex */
public final class AddCommonDataHandleLogicExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((AddCommonDataHandleLogicExperiment$config$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.AddCommonDataHandleLogicExperiment$config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "add_common_data_handle_logic", 31744, 1);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.dat.AddCommonDataHandleLogicExperiment$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    Lazy lazy2 = AddCommonDataHandleLogicExperiment.LIZ;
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
