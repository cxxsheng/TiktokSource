package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_mannor_components_enter_clear_handle")
/* loaded from: classes.dex */
public final class MannorComponentsEnterClearHandleAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MannorComponentsEnterClearHandleAB$handle$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.experiment.MannorComponentsEnterClearHandleAB$handle$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "enable_mannor_components_enter_clear_handle", 31744, false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.MannorComponentsEnterClearHandleAB$handle$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
