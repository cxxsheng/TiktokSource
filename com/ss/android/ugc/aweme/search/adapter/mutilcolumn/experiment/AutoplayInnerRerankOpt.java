package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("autoplay_inner_rerank_opt")
/* loaded from: classes.dex */
public final class AutoplayInnerRerankOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AutoplayInnerRerankOpt$switch$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoplayInnerRerankOpt$switch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                int intValue = ABManager.getInstance().getIntValue(true, "autoplay_inner_rerank_opt", 31744, 1);
                Lazy lazy = AutoplayInnerRerankOpt.LIZ;
                if (intValue == 1) {
                    z = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ada.mutilcolumn.ex.AutoplayInnerRerankOpt$switch$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
