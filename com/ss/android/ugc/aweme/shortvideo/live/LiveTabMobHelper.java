package com.ss.android.ugc.aweme.shortvideo.live;

import X.C683960QlT;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS23S2000000_16;
import kotlin.jvm.internal.ALambdaS4S3000000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LiveTabMobHelper {
    public static boolean LIZ;
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static long LIZLLL;

    public static void LIZIZ() {
        String str;
        if (!LIZ && (str = LIZIZ) != null && str.length() != 0) {
            CreativeMonitorExperiment.LJII("livesdk_live_take_entrance_not_show", AFLambdaS371S0000000_16.get$arr$(208));
        }
    }

    public static void LIZJ(String str) {
        CreativeMonitorExperiment.LJII("livesdk_live_take_entrance_unselected", new ALambdaS67S1000000_16(str, 10));
    }

    public static void LIZ(String str, String str2) {
        CreativeMonitorExperiment.LJII("livesdk_live_take_entrance_click", new ALambdaS23S2000000_16(str, str2, 3));
    }

    public static void LJ(String str, String str2, String tabNames) {
        Intrinsics.checkNotNullParameter(tabNames, "tabNames");
        CreativeMonitorExperiment.LJII("shoot_page_tab_show", new ALambdaS4S3000000_16(str, str2, tabNames, 1));
    }

    public static void LJFF(String str, String str2, String reason) {
        String str3;
        Intrinsics.checkNotNullParameter(reason, "reason");
        LIZ = false;
        LIZIZ = reason;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        LIZJ = str3;
        CreativeMonitorExperiment.LJII("livesdk_no_live_tab_reason", new ALambdaS4S3000000_16(str, str2, reason, 2));
    }

    public static void LJI(String str, String str2, String tabNames) {
        Intrinsics.checkNotNullParameter(tabNames, "tabNames");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("shoot_way", str);
            jSONObject.put("creation_id", str2);
            jSONObject.put("tab_list", tabNames);
            TerminalMonitor.monitorStatusRate("ttlive_record_page_tab_show", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.l.liv99", "morecs", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv99", "morecs", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZLLL(final long j, final String str, final String str2, final String str3) {
        CreativeMonitorExperiment.LJII("livesdk_live_take_entrance_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper$mobRecordLiveTabShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("shoot_way", str);
                creativeMobEvent.appendParam("creation_id", str2);
                long j2 = j;
                long j3 = C683960QlT.LIZIZ;
                if (j3 <= 0) {
                    j3 = LiveTabMobHelper.LIZLLL;
                }
                creativeMobEvent.appendParam("duration", j2 - j3);
                creativeMobEvent.appendParam("enter_from", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
