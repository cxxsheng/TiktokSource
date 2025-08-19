package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_multi_column_no_diff_delete")
/* loaded from: classes.dex */
public final class SearchMultiColumnNoDiffDelete {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchMultiColumnNoDiffDelete$close$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnNoDiffDelete$close$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            try {
                if (ABManager.getInstance().getIntValue(true, "search_multi_column_no_diff_delete", 31744, 0) != 0) {
                    z = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.SearchMultiColumnNoDiffDelete$close$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
