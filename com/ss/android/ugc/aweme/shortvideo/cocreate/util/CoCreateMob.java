package com.ss.android.ugc.aweme.shortvideo.cocreate.util;

import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS8S3100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreateMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CoCreateMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        CreativeMonitorExperiment.LJII("click_add_co_publish_author", new ALambdaS893S0100000_9(param, 487));
    }

    public static void LIZIZ(CoCreateMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        CreativeMonitorExperiment.LJII("limit_add_co_publish_toast_show", new ALambdaS893S0100000_9(param, 488));
    }

    public static void LJ(CoCreateMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        CreativeMonitorExperiment.LJII("click_co_publish_setting", new ALambdaS893S0100000_9(param, 489));
    }

    public static void LJIIJJI(CoCreateMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        CreativeMonitorExperiment.LJII("co_add_ban_bf_xt", new ALambdaS893S0100000_9(param, 490));
    }

    public static void LIZJ(CoCreateMobParam param, String clickArea) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("cancel_co_publish_setting", new ALambdaS135S1100000_9(param, clickArea, 27));
    }

    public static void LIZLLL(CoCreateMobParam param, String uid) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(uid, "uid");
        CreativeMonitorExperiment.LJII("delete_co_publish_author", new ALambdaS135S1100000_9(param, uid, 28));
    }

    public static void LJFF(CoCreateMobParam param, String clickArea) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("co_publish_first_notice_confirm", new ALambdaS135S1100000_9(param, clickArea, 29));
    }

    public static void LJIIIIZZ(CoCreateMobParam param, String uid) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(uid, "uid");
        CreativeMonitorExperiment.LJII("click_co_publish_status_setting", new ALambdaS135S1100000_9(param, uid, 30));
    }

    public static void LJIIJ(CoCreateMobParam param, List coList) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(coList, "coList");
        CreativeMonitorExperiment.LJII("save_co_publish_setting", new ALambdaS482S0200000_9(param, (CoCreateMobParam) coList, (List<CoCreatorModel>) 92));
    }

    public static void LJIIL(CoCreateMobParam param, String uid) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(uid, "uid");
        CreativeMonitorExperiment.LJII("add_co_publish_author", new ALambdaS135S1100000_9(param, uid, 31));
    }

    public static void LJI(String isSuccess, String str, CoCreateMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        CreativeMonitorExperiment.LJII("get_co_setting_result", new ALambdaS33S2100000_9(isSuccess, str, param, 15));
    }

    public static void LJII(CoCreateMobParam coCreateMobParam, String isSuccess, String isLoadMore, String str) {
        Intrinsics.checkNotNullParameter(isSuccess, "isSuccess");
        Intrinsics.checkNotNullParameter(isLoadMore, "isLoadMore");
        CreativeMonitorExperiment.LJII("post_co_cocreator_search_result", new ALambdaS8S3100000_9(isSuccess, isLoadMore, str, coCreateMobParam, 3));
    }

    public static void LJIIIZ(CoCreateMobParam param, String uid, String from, String to) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        CreativeMonitorExperiment.LJII("select_co_publish_status_setting", new ALambdaS8S3100000_9(param, uid, from, to, 4));
    }
}
