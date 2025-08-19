package com.ss.android.ugc.aweme.tools.evaluation;

import X.C753160TZn;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.videoquality.evaluation.model.VQEvaluationModel;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class VQEvaluationUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static VQEvaluationModel LIZ(RouteIntent routeIntent) {
        try {
            return (VQEvaluationModel) CukaieManifest.LJ().fromJson(routeIntent.getExtra().getStringExtra("video_quality_evaluation_model"), VQEvaluationModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.eva2.vqe", "geva1mod", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(Context context, RouteIntent routeIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        new ALambdaS537S0200000_12(context, routeIntent, 85);
        C753160TZn.LIZ();
    }
}
