package com.ss.android.ugc.aweme.shortvideo.experiment;

import X.C0TKW;
import X.C0TYL;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_limit_hashtag_level")
/* loaded from: classes11.dex */
public final class HashTagCountLimitLevelExperiment {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "publish_limit_hashtag_level", 31744, 0);
    }

    public static boolean LIZJ() {
        if (LIZ() == 1 && C0TKW.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZ() == 1 && C0TYL.LIZ > C0TKW.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (LIZ() == 2 && C0TKW.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static void LJ(String event, EditReportModel editReportModel, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        CreativeMonitorExperiment.LJII(event, new ALambdaS135S1100000_9(editReportModel, str, 38));
    }

    public static void LJFF(Context context, EditReportModel editReportModel, String str) {
        String string;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f1186f2, Integer.valueOf(C0TKW.LIZ()));
        } else {
            string = null;
        }
        CreativeStyleToastFactory.LIZLLL(context, string, CreativeStyleToastFactory.ToastScene.PUBLISH);
        LJ("tag_toast_show", editReportModel, str);
    }
}
