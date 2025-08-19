package com.ss.android.ugc.aweme.goldbooster.calendar;

import X.InterfaceC1146120fp1;
import X.RunnableC436420GxB;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CalendarReminderManagerProxyNew {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ;

    public CalendarReminderManagerProxyNew(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ALog.i("CalendarReminderManagerProxyNew", "init");
        TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
        timonCalendarManager.init(ctx);
        timonCalendarManager.registerRequestPermissionInvoker(new ALambdaS909S0100000_25(this, 93));
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(272));
    }

    public static void LIZIZ(final int i, final InterfaceC1146120fp1 interfaceC1146120fp1) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CalendarReminderManagerProxyNew_postMainThreadCallback");
        transmitHandler.post(new Runnable() { // from class: X.0fp0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1146120fp1 interfaceC1146120fp12 = interfaceC1146120fp1;
                if (interfaceC1146120fp12 != null) {
                    interfaceC1146120fp12.onResult(i);
                }
            }
        });
    }

    public static void LIZ(boolean z, ResultCode resultCode, InterfaceC1146120fp1 interfaceC1146120fp1) {
        if (z) {
            LIZIZ(1, interfaceC1146120fp1);
        } else if (resultCode == ResultCode.NoPermission) {
            LIZIZ(3, interfaceC1146120fp1);
        } else {
            LIZIZ(2, interfaceC1146120fp1);
        }
    }

    public final void LIZJ(final Activity activity, final String str, final String str2, final int i, final int i2, final int i3, final int i4, final int i5, final InterfaceC1146120fp1 interfaceC1146120fp1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RunnableC436420GxB.LIZ(new Runnable(activity, str, str2, i, i2, i3, i4, i5, interfaceC1146120fp1) { // from class: X.0fov
            public CallbackRunnable _d_p;
            public final /* synthetic */ Activity b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;
            public final /* synthetic */ int h;
            public final /* synthetic */ InterfaceC1146120fp1 i;

            {
                this.c = str2;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = i5;
                this.i = interfaceC1146120fp1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ((InterfaceC1146050fou) this.a.LIZ.getValue()).LIZJ(this.b, this.c, this.d, this.e, this.f, this.g, this.h, new C1146080fox(this.a, this.i));
            }
        });
    }

    public final void LIZLLL(final Activity activity, final String str, final String str2, final String str3, final long j, final int i, final int i2, final int i3, final InterfaceC1146120fp1 interfaceC1146120fp1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RunnableC436420GxB.LIZ(new Runnable(activity, str, str2, str3, j, i, i2, i3, interfaceC1146120fp1) { // from class: X.0fow
            public CallbackRunnable _d_p;
            public final /* synthetic */ Activity b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ long e;
            public final /* synthetic */ int f;
            public final /* synthetic */ int g;
            public final /* synthetic */ int h;
            public final /* synthetic */ InterfaceC1146120fp1 i;

            {
                this.d = str3;
                this.e = j;
                this.f = i;
                this.g = i2;
                this.h = i3;
                this.i = interfaceC1146120fp1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ((InterfaceC1146050fou) this.a.LIZ.getValue()).LIZ(this.b, this.c, this.d, this.e, this.f, this.g, this.h, new C1146090foy(this.a, this.i));
            }
        });
    }
}
