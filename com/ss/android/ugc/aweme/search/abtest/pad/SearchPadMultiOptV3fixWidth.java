package com.ss.android.ugc.aweme.search.abtest.pad;

import X.C01ZO;
import X.C1211300hW9;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;

@ABKey("search_pad_multi_opt_v3_fix_width")
/* loaded from: classes.dex */
public final class SearchPadMultiOptV3fixWidth {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchPadMultiOptV3fixWidth$modelListObj$2) new Function0<List<? extends Object>>() { // from class: com.ss.android.ugc.aweme.search.abtest.pad.SearchPadMultiOptV3fixWidth$modelListObj$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Object> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = C01ZO.LIZ(new JSONArray(ABManager.getInstance().getStringValue(true, "search_pad_multi_opt_v3_fix_width", 31744, "[V2303A]")));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ab.pad1.SearchPadMultiOptV3fixWidth$modelListObj$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = listEmptyList;
            }
            return (List) objCreateFailure;
        }
    });

    public static boolean LIZ() {
        if (((List) LIZ.getValue()).contains(Build.MODEL) && C1211300hW9.LIZLLL() && SearchAutoMultiColumnExperiment.LIZ()) {
            return true;
        }
        return false;
    }
}
