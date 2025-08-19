package com.ss.android.ugc.aweme.account.reminddialog;

import X.AbstractC19824012aZ;
import X.C0VMG;
import X.C0X1W;
import X.C112J;
import X.C803060VVl;
import X.C803080VVn;
import Y.ACListenerS546S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.utils.RemindBindPhoneDialog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RemindBindPhoneDialogTask extends AbstractC19824012aZ<Dialog> implements DialogInterface.OnClickListener, IAccountService.OnLoginAndLogoutResult {
    public static boolean h;
    public RemindBindPhoneDialog e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(318));
    public volatile C803060VVl g;

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return true;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        C803060VVl c803060VVl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.g == null || (c803060VVl = this.g) == null || !c803060VVl.LIZLLL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!h && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.LIZ;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        Keva repo = Keva.getRepo("passport_remind_bind_phone");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_remind_time_");
        sb.append(curUserId);
        repo.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis() / 1000);
        C803060VVl c803060VVl = this.g;
        if (c803060VVl != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("popup_type", c803060VVl.LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_bind_popup_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask", "showBindPhoneDialog", "(Landroid/app/Activity;)Landroid/app/Dialog;", "0");
            C803080VVn c803080VVn = new C803080VVn();
            String strLJI = c803060VVl.LJI();
            String str = "";
            if (strLJI == null) {
                strLJI = "";
            }
            c803080VVn.LIZ = strLJI;
            String strLIZJ = c803060VVl.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            c803080VVn.LIZIZ = strLIZJ;
            String strLIZIZ = c803060VVl.LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            c803080VVn.LIZJ = str;
            c803080VVn.LIZLLL = this;
            c803080VVn.LJ = new ACListenerS546S0100000_19(c803060VVl, 29);
            Intrinsics.checkNotNullParameter(context2, "context");
            RemindBindPhoneDialog remindBindPhoneDialog = new RemindBindPhoneDialog(context2, c803080VVn.LIZ, c803080VVn.LIZIZ, c803080VVn.LIZJ, c803080VVn.LIZLLL, c803080VVn.LJ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(remindBindPhoneDialog, null);
            C0X1W.LIZJ(remindBindPhoneDialog);
            this.e = remindBindPhoneDialog;
            h = true;
        }
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b2  */
    @Override // X.InterfaceC549150LYw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runAsyncTask(X.C112J r12) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r10 = r0.isLogin()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r2 = r0.getCurUserId()
            java.lang.String r0 = "getCurUserId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.01Hw r0 = X.C351201Hv.LIZ()
            int r0 = r0.LIZJ()
            r5 = 0
            r4 = 1
            if (r0 != r4) goto Lb2
            boolean r0 = X.C01AN.LIZ
            if (r0 != 0) goto Lb2
            X.01Hw r0 = X.C351201Hv.LIZ()
            long r8 = r0.LIZ()
            r0 = 3600(0xe10, double:1.7786E-320)
            long r8 = r8 * r0
            long r6 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r6 = r6 / r0
            java.lang.String r0 = "passport_remind_bind_phone"
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "last_remind_time_"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            long r0 = r3.getLong(r2, r0)
            long r6 = r6 - r0
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lb2
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isPhoneBinded()
            if (r0 != 0) goto Lb2
        L6c:
            if (r10 == 0) goto Lb4
            if (r4 == 0) goto Lb4
            kotlin.Lazy r0 = r11.f
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.account.reminddialog.PassportUserNoticeApi r1 = (com.ss.android.ugc.aweme.account.reminddialog.PassportUserNoticeApi) r1
            java.lang.String r0 = "0"
            io.reactivex.Single r1 = r1.safeInfoUserNotice(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Single r4 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS903S0100000_19 r1 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 386(0x182, float:5.41E-43)
            r1.<init>(r11, r0)
            Y.AConsumerS106S0100000_19 r3 = new Y.AConsumerS106S0100000_19
            r0 = 103(0x67, float:1.44E-43)
            r3.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS903S0100000_19 r2 = new kotlin.jvm.internal.ALambdaS903S0100000_19
            r0 = 387(0x183, float:5.42E-43)
            r2.<init>(r11, r0)
            Y.AConsumerS106S0100000_19 r1 = new Y.AConsumerS106S0100000_19
            r0 = 103(0x67, float:1.44E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return
        Lb2:
            r4 = 0
            goto L6c
        Lb4:
            X.C549160LYx.LIZ(r11, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask.runAsyncTask(X.112J):void");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String strLJFF;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        C803060VVl c803060VVl = this.g;
        if (c803060VVl != null) {
            strLJFF = c803060VVl.LJFF();
        } else {
            strLJFF = null;
        }
        eventMapBuilder.appendParam("popup_type", strLJFF);
        eventMapBuilder.appendParam("click_type", "mobile_bind");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_bind_popup_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.RemindBindPhoneDialogTask", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        if (AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        } else {
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), "mobile_bind_popup", new Bundle(), this);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
    public final void onResult(int i, int i2, Object obj) {
        RemindBindPhoneDialog remindBindPhoneDialog;
        if (i == 7 && i2 == 1 && (remindBindPhoneDialog = this.e) != null) {
            remindBindPhoneDialog.dismiss();
        }
    }
}
