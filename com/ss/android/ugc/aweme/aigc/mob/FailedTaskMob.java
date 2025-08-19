package com.ss.android.ugc.aweme.aigc.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FailedTaskMob {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(final String taskId, final String reason) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        CreativeMonitorExperiment.LJII("open_failed_task_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob$mobOpenFailedTaskErrorReason$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("task_id", taskId);
                creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, reason);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(final String enterFrom, final String str, final String aigcType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        CreativeMonitorExperiment.LJII("aigc_failed_task_expire_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob$mobAigcFailedTaskExpireShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("prop_id", str2);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final int i, final String enterFrom, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("cannot_view_page_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob$mobTaskInvalidActivityShown$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("enter_from", enterFrom);
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("prop_id", str3);
                creativeMobEvent.appendParam("aigc_type", str2);
                creativeMobEvent.appendParam("is_create_role", i);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(final String str, final String enterFrom, final String str2, final String aigcType, final String errorCode) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        CreativeMonitorExperiment.LJII("aigc_task_fail_retry_click", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob$mobAigcTaskFailRetryClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Object objCreateFailure;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("toast_content", str3);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("prop_id", str4);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                try {
                    objCreateFailure = Integer.valueOf(Integer.parseInt(errorCode));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.mob.FailedTaskMob$mobAigcTaskFailRetryClick$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = -1;
                }
                creativeMobEvent.appendParam("error_code", ((Number) objCreateFailure).intValue());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final String str, final String str2, final int i, final String str3, final boolean z, final String aigcType, final String errorCode) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        CreativeMonitorExperiment.LJII("aigc_task_fail_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.FailedTaskMob$mobAigcTaskFailShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Object objCreateFailure;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str4 = str;
                String str5 = "";
                if (str4 == null) {
                    str4 = "";
                }
                creativeMobEvent.appendParam("toast_content", str4);
                String str6 = str2;
                if (str6 == null) {
                    str6 = "";
                }
                creativeMobEvent.appendParam("enter_from", str6);
                String str7 = str3;
                if (str7 != null) {
                    str5 = str7;
                }
                creativeMobEvent.appendParam("prop_id", str5);
                creativeMobEvent.appendParam("aigc_type", aigcType);
                try {
                    objCreateFailure = Integer.valueOf(Integer.parseInt(errorCode));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.mob.FailedTaskMob$mobAigcTaskFailShow$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = -1;
                }
                creativeMobEvent.appendParam("error_code", ((Number) objCreateFailure).intValue());
                creativeMobEvent.appendParam("is_create_role", i);
                creativeMobEvent.appendParam("is_retry_button_show", z ? 1 : 0);
                return Unit.INSTANCE;
            }
        });
    }
}
