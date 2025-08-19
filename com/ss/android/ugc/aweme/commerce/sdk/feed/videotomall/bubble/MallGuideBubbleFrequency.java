package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble;

import X.C1027390cjW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallGuideBubbleFrequency {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(512));

    public static Keva LIZ() {
        return (Keva) LIZJ.getValue();
    }

    static {
        LIZ = 3;
        LIZIZ = 2592000;
        Object obj = "";
        try {
            try {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_commerce_bubble_limit_config", String.class, "", Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                obj = obj2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getMALL_GUIDE_BUBBLE_LIMIT_CONFIG", "java/lang/Exception", ProfileManager.VERSION);
            }
            JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL((String) obj);
            int iOptInt = jSONObjectLIZLLL.optInt("count", 3);
            LIZ = iOptInt;
            int iOptInt2 = jSONObjectLIZLLL.optInt("day", 30) * 24 * 60 * 60;
            LIZIZ = iOptInt2;
            ALog.i("MallGuideBubbleFrequency", "maximum_number_of_consecutive_non_display: " + iOptInt + ", wait_for_second: " + iOptInt2);
            Result.m1866constructorimpl(jSONObjectLIZLLL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.vid16.bub.MallGuideBubbleFrequency", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
