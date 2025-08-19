package com.ss.android.ugc.aweme.utils;

import X.C3169014q;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0011000_9;
import kotlin.jvm.internal.ALambdaS0S1011000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CreativeSecurityMonitorUtils {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static final /* synthetic */ int LIZLLL = 0;

    public static void LIZIZ(final boolean z) {
        final String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        CreativeMonitorExperiment.LJII("av_extra_permission_checker", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils$monitorMediaFilePermissionInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("is_read", Boolean.valueOf(z));
                creativeMobEvent.appendParam("stack", stackTraceString);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final int i, final String str) {
        CreativeMonitorExperiment.LJII("av_extra_use_location", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils$monitorLocationInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, i);
                creativeMobEvent.appendParam("use_location_switch", Boolean.valueOf(C3169014q.LIZ()));
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("call_method", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(int i, boolean z) {
        try {
            SettingsManager.getInstance().getBooleanValue("enable_query_media_read_count_opt", true);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.cre58", "moqalbsce", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (System.currentTimeMillis() - LIZIZ < 2000) {
            return;
        }
        CreativeMonitorExperiment.LJII("av_extra_media_query", new ALambdaS0S0011000_9(i, z, 2));
        LIZIZ = System.currentTimeMillis();
    }

    public static void LIZJ(final int i, final String str, final String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        CreativeMonitorExperiment.LJII("av_extra_use_permission", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils$monitorPermissionInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, i);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("call_method", str2);
                creativeMobEvent.appendParam("permission_name", permission);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(int i, String str, boolean z) {
        if (System.currentTimeMillis() - LIZJ < 4000) {
            return;
        }
        CreativeMonitorExperiment.LJII("av_extra_media_meta", new ALambdaS0S1011000_9(str, z, i, 0));
        LIZJ = System.currentTimeMillis();
    }
}
