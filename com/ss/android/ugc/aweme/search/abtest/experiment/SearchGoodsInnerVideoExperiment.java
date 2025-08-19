package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_goods_inner_enable")
/* loaded from: classes.dex */
public final class SearchGoodsInnerVideoExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchGoodsInnerVideoExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchGoodsInnerVideoExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (ABManager.getInstance().getBooleanValue(true, "search_goods_inner_enable", 31744, false)) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.ex.SearchGoodsInnerVideoExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
