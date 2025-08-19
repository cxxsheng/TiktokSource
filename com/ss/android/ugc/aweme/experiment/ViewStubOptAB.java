package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("view_stub_opt")
/* loaded from: classes.dex */
public final class ViewStubOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ViewStubOptAB$enable$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.ViewStubOptAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "view_stub_opt", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.ViewStubOptAB$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = ViewStubOptAB.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
