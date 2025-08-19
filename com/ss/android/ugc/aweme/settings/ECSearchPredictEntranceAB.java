package com.ss.android.ugc.aweme.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("predict_ec_search_entrance")
/* loaded from: classes.dex */
public final class ECSearchPredictEntranceAB {
    static {
        new ECSearchPredictEntranceAB();
    }

    @JvmStatic
    public static final boolean isEntranceEnable(String entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        try {
            if (new JSONObject(ABManager.getInstance().getStringValue(true, "predict_ec_search_entrance", 31744, "{ \"search_button\": 1, \"click_more_general_list\": 1, \"recom_search\": 1, \"search_history\": 1, \"search_sug\": 1, \"normal_search\": 1}")).optInt(entrance, 0) == 1) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.ecs77", "isentena", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
