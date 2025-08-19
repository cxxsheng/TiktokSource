package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1316870kGQ;
import X.C1316900kGT;
import X.C1316930kGW;
import X.C410560FwZ;
import X.C855730Xaq;
import X.InterfaceC19821612aB;
import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compliance.api.trigger.AntiAddictionTimeManagerDialogTrigger;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictDialogUsePizzaAb;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialogmanager.NewDayTimeManagerDialogRegistry;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Calendar;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS118S0201000_28;
import kotlin.jvm.internal.ALambdaS21S1201000_28;
import kotlin.jvm.internal.ALambdaS4S1301000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FastTimeManagerRemindHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(248));
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static boolean LJII() {
        C1316900kGT c1316900kGTLJIJ;
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ == null || (c1316900kGTLJIJ = iCommonFeedServiceLJJJ.LJIJ()) == null || c1316900kGTLJIJ.LIZ || c1316900kGTLJIJ.LIZIZ || !c1316900kGTLJIJ.LIZJ || !Intrinsics.areEqual(c1316900kGTLJIJ.LIZLLL, "homepage_hot")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LJFF() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof IMainActivity) && (currentActivity instanceof LifecycleOwner) && !currentActivity.isFinishing()) {
            Bundle bundle = new Bundle();
            bundle.putInt("TIME_MANAGER_DIALOG_TAG", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            if (LIZIZ.compareAndSet(false, true)) {
                if (((Boolean) AddictDialogUsePizzaAb.LIZ.getValue()).booleanValue()) {
                    PopViewManager.LJIIJ(new NewDayTimeManagerDialogRegistry());
                } else {
                    PopViewManager.LJIIJ(new InterfaceC19821612aB() { // from class: X.11EE
                        @Override // X.InterfaceC19821612aB
                        public final String getId() {
                            return "antiAddictionDayTimeManagerDialogRegistry";
                        }

                        @Override // X.InterfaceC19821612aB
                        public final int getPriority() {
                            return Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final C11EK getBarrierCondition() {
                            return Avoid.INSTANCE;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC19823412aT getCondition() {
                            return C11ED.LIZJ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final Trigger getTrigger() {
                            return AntiAddictionTimeManagerDialogTrigger.LIZ;
                        }

                        @Override // X.InterfaceC19821612aB
                        public final AbstractC856610XcG getTask() {
                            return new C1322250kP6();
                        }
                    });
                }
            }
            C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, currentActivity, (LifecycleOwner) currentActivity);
            LifecycleOwner lifecycleOwner = c112jLIZ.LIZIZ;
            AntiAddictionTimeManagerDialogTrigger antiAddictionTimeManagerDialogTrigger = AntiAddictionTimeManagerDialogTrigger.LIZ;
            antiAddictionTimeManagerDialogTrigger.getClass();
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(antiAddictionTimeManagerDialogTrigger)}, new ALambdaS859S0100000_28(bundle, 138));
            PopViewManager.LJIIJJI(c112jLIZ, antiAddictionTimeManagerDialogTrigger);
        }
    }

    @JvmStatic
    public static final boolean LIZIZ(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(11);
        if (i == 5) {
            if (calendar.get(12) == 0) {
                return true;
            }
            return false;
        }
        if (i >= 22 || i < 5) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(int r21) {
        /*
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform.LIZ
            r0.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            r6 = 1
            r3 = 2
            r1 = r21
            if (r1 == r6) goto Lde
            if (r1 == r3) goto Lc2
            r0 = 3
            if (r1 == r0) goto La6
            r0 = 10
            if (r1 != r0) goto Lfa
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.a
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.i
            X.0kHb r0 = r0.LIZLLL
            r0.LIZ()
            X.0kHh r0 = r0.LJJIIZI
            if (r0 == 0) goto Lfa
            X.0UUx r0 = r0.LIZ()
            if (r0 == 0) goto Lfa
            X.0UUw r1 = r0.LIZ()
        L32:
            if (r1 == 0) goto Lfa
            boolean r0 = r1.LIZJ()
            if (r0 != 0) goto Lfa
            java.lang.Integer r0 = r1.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r7 = r0.intValue()
            java.lang.Integer r0 = r1.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.intValue()
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            java.util.Date r0 = new java.util.Date
            r0.<init>(r4)
            r1.setTime(r0)
            java.util.Calendar r8 = java.util.Calendar.getInstance()
            r8.clear()
            int r9 = r1.get(r6)
            int r10 = r1.get(r3)
            r0 = 5
            int r11 = r1.get(r0)
            int r12 = r7 / 100
            int r13 = r7 % 100
            r14 = 0
            r8.set(r9, r10, r11, r12, r13, r14)
            java.util.Calendar r15 = java.util.Calendar.getInstance()
            r15.clear()
            int r16 = r1.get(r6)
            int r17 = r1.get(r3)
            int r18 = r1.get(r0)
            int r19 = r2 / 100
            int r20 = r2 % 100
            r21 = r14
            r15.set(r16, r17, r18, r19, r20, r21)
            boolean r0 = r1.after(r8)
            if (r0 == 0) goto La4
            boolean r0 = r1.before(r15)
            if (r0 == 0) goto La4
            r0 = 1
        La1:
            r0 = r0 ^ 1
            return r0
        La4:
            r0 = 0
            goto La1
        La6:
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.a
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.i
            X.0kHb r0 = r0.LIZLLL
            r0.LIZ()
            X.0kHh r0 = r0.LJJIIZI
            if (r0 == 0) goto Lfa
            X.0UUx r0 = r0.LIZ()
            if (r0 == 0) goto Lfa
            X.0UUw r1 = r0.LIZIZ()
            goto L32
        Lc2:
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.a
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.i
            X.0kHb r0 = r0.LIZLLL
            r0.LIZ()
            X.0kHh r0 = r0.LJJIIZI
            if (r0 == 0) goto Lfa
            X.0UUx r0 = r0.LIZ()
            if (r0 == 0) goto Lfa
            X.0UUw r1 = r0.LIZJ()
            goto L32
        Lde:
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.a
            r0.getClass()
            com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager r0 = com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent.i
            X.0kHb r0 = r0.LIZLLL
            r0.LIZ()
            X.0kHh r0 = r0.LJJIIZI
            if (r0 == 0) goto Lfa
            X.0UUx r0 = r0.LIZ()
            if (r0 == 0) goto Lfa
            X.0UUw r1 = r0.LIZLLL()
            goto L32
        Lfa:
            boolean r0 = LIZIZ(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.util.FastTimeManagerRemindHelper.LIZJ(int):boolean");
    }

    @JvmStatic
    public static final void LIZ(Context context, boolean z) {
        String str;
        if (z) {
            str = "睡觉提醒设置未成功";
        } else {
            str = "休息提醒设置未成功";
        }
        LJI(context, str);
    }

    @JvmStatic
    public static final void LJI(final Context context, final String str) {
        if (context == null) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.07lc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(context, str).show();
                }
            });
        } else {
            DmtToast.makeNeutralToast(context, str).show();
        }
    }

    public static void LIZLLL(int i, Context context, String str, Function0 function0) {
        Observable<BaseResponse> observableObserveOn = C410560FwZ.LIZ.setUserTimeManager("remind_to_rest", i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS21S1201000_28(i, (int) context, (Context) str, (String) function0, (Function0<Unit>) 0), 25), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(context, 64), 25));
    }

    @JvmStatic
    public static final Disposable LJ(int i, Context context, String successText, Function0 function0) {
        Intrinsics.checkNotNullParameter(successText, "successText");
        User curUser = AccountProxyService.userService().getCurUser();
        if (AccountProxyService.userService().isLogin() && curUser != null) {
            int i2 = (i / 100) + 8;
            if (i2 > 24) {
                i2 -= 24;
            } else if (i2 == 24) {
                i2 = 0;
            }
            int i3 = (i * 10000) + (i2 * 100) + (i % 100);
            Observable<BaseResponse> observableObserveOn = C410560FwZ.LIZ.setUserTimeManager("remind_to_sleep_time", i3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            return observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS4S1301000_28(i3, (int) curUser, (User) context, (Context) successText, (String) function0, (Function0<Unit>) 0), 25), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(context, 65), 25));
        }
        ALog.i("FastTimeManagerHelper", "设置用户睡觉提醒失败，未登录");
        LIZ(context, true);
        return null;
    }

    @JvmStatic
    public static final void LJIIIIZZ(int i, Context context, String successText, Function0 function0) {
        Intrinsics.checkNotNullParameter(successText, "successText");
        User curUser = AccountProxyService.userService().getCurUser();
        if (AccountProxyService.userService().isLogin() && curUser != null) {
            C1316870kGQ c1316870kGQ = new C1316870kGQ(C1316930kGW.LJII(curUser));
            if (C855730Xaq.LIZJ.LIZ(1, c1316870kGQ.LIZJ) != 1) {
                Observable<BaseResponse> observableObserveOn = C410560FwZ.LIZ.setUserTimeManager("addict_remind_state", 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS4S1301000_28(i, (int) successText, (String) context, (Context) c1316870kGQ, (C1316870kGQ) function0, (Function0<Unit>) 1), 25), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(context, 66), 25));
                return;
            }
            LIZLLL(i, context, successText, new ALambdaS118S0201000_28(c1316870kGQ, i, function0, 1));
            return;
        }
        ALog.i("FastTimeManagerHelper", "设置用户休息提醒失败，未登录");
        LIZ(context, false);
    }
}
