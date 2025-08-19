package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C0WJ2;
import X.C1144960fn9;
import X.InterfaceC1145030fnG;
import X.InterfaceC1146120fp1;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.goldbooster.calendar.CalendarReminderManagerProxyNew;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.popup.CalendarData;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ReserveActionParams;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ReserveActionExecutor implements InterfaceC1145030fnG {
    public final Context LIZ;
    public final PopupAction LIZIZ;
    public final Lazy LIZJ;

    public ReserveActionExecutor(Context context, PopupAction action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = context;
        this.LIZIZ = action;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(296));
    }

    @Override // X.InterfaceC1145030fnG
    public final void LIZ(final Function1<? super String, Unit> onSuccess, final Function1<? super String, Unit> onFailed) {
        CalendarData calendarData;
        Object objCreateFailure;
        long j;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (this.LIZIZ.getType() == 1 && (this.LIZIZ.getParams() instanceof ReserveActionParams)) {
            C1144960fn9 params = this.LIZIZ.getParams();
            Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.ReserveActionParams");
            final ReserveActionParams reserveActionParams = (ReserveActionParams) params;
            List<CalendarData> calendar = reserveActionParams.getCalendar();
            int i3 = 0;
            if (calendar != null && (calendarData = calendar.get(0)) != null) {
                try {
                    String remindStartTime = calendarData.getRemindStartTime();
                    if (remindStartTime != null) {
                        j = Long.parseLong(remindStartTime);
                    } else {
                        j = 0;
                    }
                    String remindCount = calendarData.getRemindCount();
                    if (remindCount != null) {
                        i = Integer.parseInt(remindCount);
                    } else {
                        i = 0;
                    }
                    String remindAlarmTime = calendarData.getRemindAlarmTime();
                    if (remindAlarmTime != null) {
                        i2 = Integer.parseInt(remindAlarmTime);
                    } else {
                        i2 = 0;
                    }
                    String durationMinutes = calendarData.getDurationMinutes();
                    if (durationMinutes != null) {
                        i3 = Integer.parseInt(durationMinutes);
                    }
                    final CalendarReminderManagerProxyNew calendarReminderManagerProxyNew = new CalendarReminderManagerProxyNew(this.LIZ);
                    Context context = this.LIZ;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    calendarReminderManagerProxyNew.LIZLLL((Activity) context, null, calendarData.getRemindTitle(), calendarData.getRemindTitle(), j, i3, i, i2, new InterfaceC1146120fp1() { // from class: X.0fnJ
                        /* JADX WARN: Removed duplicated region for block: B:29:0x00cf  */
                        /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
                        /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
                        /* JADX WARN: Removed duplicated region for block: B:43:0x00fa A[PHI: r6 r7 r12
                          0x00fa: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:41:0x00f7, B:28:0x00cd] A[DONT_GENERATE, DONT_INLINE]
                          0x00fa: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v6 java.lang.String) binds: [B:41:0x00f7, B:28:0x00cd] A[DONT_GENERATE, DONT_INLINE]
                          0x00fa: PHI (r12v1 int) = (r12v0 int), (r12v5 int) binds: [B:41:0x00f7, B:28:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:46:0x00fe A[PHI: r6 r7 r11 r12
                          0x00fe: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v5 java.lang.String) binds: [B:44:0x00fb, B:31:0x00d7] A[DONT_GENERATE, DONT_INLINE]
                          0x00fe: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v5 java.lang.String) binds: [B:44:0x00fb, B:31:0x00d7] A[DONT_GENERATE, DONT_INLINE]
                          0x00fe: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:44:0x00fb, B:31:0x00d7] A[DONT_GENERATE, DONT_INLINE]
                          0x00fe: PHI (r12v2 int) = (r12v1 int), (r12v4 int) binds: [B:44:0x00fb, B:31:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.InterfaceC1146120fp1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onResult(int r15) throws java.lang.NumberFormatException {
                            /*
                                Method dump skipped, instructions count: 259
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1145060fnJ.onResult(int):void");
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.po.act.res45", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    onFailed.invoke(this.LIZIZ.getFailAction());
                    C0WJ2 currentDialogInfo = ((IGoldBoosterDialog) this.LIZJ.getValue()).getCurrentDialogInfo();
                    if (currentDialogInfo != null) {
                        IGoldBoosterDialog iGoldBoosterDialogLIZ = GoldBoosterDialogDowngradeImpl.LIZ();
                        String strValueOf = String.valueOf(this.LIZIZ.getType());
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "Throwable";
                        }
                        iGoldBoosterDialogLIZ.mobClickFailureEvent(strValueOf, null, message, currentDialogInfo);
                    }
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }
}
