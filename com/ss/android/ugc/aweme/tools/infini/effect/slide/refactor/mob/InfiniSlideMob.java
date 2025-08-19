package com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.mob;

import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS0S5100100_9;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS63S0201000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InfiniSlideMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String str) {
        AVPerformanceMonitor.LJIILJJIL("tool_edit_slideslip_scroll", str, AFLambdaS362S0000000_9.get$arr$(535), 4);
    }

    public static void LJ(String str) {
        AVPerformanceMonitor.LJIJI("tool_edit_slideslip_scroll", str, AFLambdaS362S0000000_9.get$arr$(536), 4);
    }

    public static void LIZJ(CreationData creationData, String propId) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(propId, "propId");
        CreativeMonitorExperiment.LJII("fail_prop_show", new ALambdaS135S1100000_9(creationData, propId, 68));
    }

    public static void LIZIZ(CreationData creationData, SlideGenericTemplateModel slideGenericTemplateModel, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("mv_template_play_finish", new ALambdaS63S0201000_9(creationData, slideGenericTemplateModel, i, 12));
    }

    public static void LIZ(CreationData creationData, String isSuccess, long j, String propId, String isUnusable, String isDefaultProp, String errMsg) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(propId, "propId");
        Intrinsics.checkNotNullParameter(isUnusable, "isUnusable");
        Intrinsics.checkNotNullParameter(isDefaultProp, "isDefaultProp");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        CreativeMonitorExperiment.LJII("performance_fetch_insert_effect", new ALambdaS0S5100100_9(creationData, propId, j, isSuccess, isUnusable, isDefaultProp, errMsg, 1));
        ToolsLogBusiness.EditPrePublish editPrePublish = ToolsLogBusiness.EditPrePublish.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniSlideSlipBottomStickerComponent:mobFetchInsertData] isSuccess: ");
        sb.append(isSuccess);
        sb.append(", shootWay: ");
        sb.append(creationData.getEditReportModel().getShootWay());
        sb.append(", propId: ");
        sb.append(propId);
        StringBuilderCache.release(sb);
        C1G59.LJ(editPrePublish);
    }
}
