package com.ss.android.ugc.aweme.account.reminddialog;

import X.AbstractC19824012aZ;
import X.C01AN;
import X.C05ZF;
import X.C0VMG;
import X.C112J;
import X.C3250017t;
import X.C350901Hs;
import X.C549160LYx;
import X.C803060VVl;
import Y.ACListenerS546S0100000_19;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PassportRemindFeedDialogTask extends AbstractC19824012aZ<Dialog> implements DialogInterface.OnClickListener {
    public static boolean k;
    public final String e = "passport_feed_remind";
    public final String f = "last_remind_time";
    public final long g = 3600000;
    public final String h = "PassportRemindDialog";
    public final Lazy i = LazyKt__LazyJVMKt.lazy((PassportRemindFeedDialogTask$API$2) new Function0<PassportUserNoticeApi>() { // from class: com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask$API$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PassportUserNoticeApi invoke() {
            return (PassportUserNoticeApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PassportUserNoticeApi.class);
        }
    });
    public volatile C803060VVl j;

    static {
        new Object() { // from class: X.0VVo
        };
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!k && C3250017t.LIZ() && AccountProxyService.userService().isLogin()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        C803060VVl c803060VVl;
        String strLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C3250017t.LIZ() || this.j == null || (c803060VVl = this.j) == null || !c803060VVl.LIZLLL()) {
            return false;
        }
        C803060VVl c803060VVl2 = this.j;
        String strLJFF2 = null;
        if (c803060VVl2 != null) {
            strLJFF = c803060VVl2.LJFF();
        } else {
            strLJFF = null;
        }
        if (Intrinsics.areEqual(strLJFF, "has_no_login_type_mno_unbind")) {
            return false;
        }
        C803060VVl c803060VVl3 = this.j;
        if (c803060VVl3 != null) {
            strLJFF2 = c803060VVl3.LJFF();
        }
        if (Intrinsics.areEqual(strLJFF2, "has_no_login_type_default")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Context activity = context.LIZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Keva.getRepo(this.e).storeLong(this.f, System.currentTimeMillis());
        C803060VVl c803060VVl = this.j;
        if (c803060VVl != null) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", "homepage_hot");
            String str2 = "default";
            if (Intrinsics.areEqual(c803060VVl.LJ(), "default")) {
                str = "left_right";
            } else {
                str = "up_down_3_button";
            }
            eventMapBuilder.appendParam("layout", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask", "show", "(Landroid/app/Activity;)Landroid/app/Dialog;", "0");
            C05ZF c05zf = new C05ZF();
            String strLJI = c803060VVl.LJI();
            String str3 = "";
            if (strLJI == null) {
                strLJI = "";
            }
            c05zf.LIZ = strLJI;
            String strLIZJ = c803060VVl.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            c05zf.LIZIZ = strLIZJ;
            String strLJ = c803060VVl.LJ();
            if (strLJ != null) {
                str2 = strLJ;
            }
            c05zf.LJ = str2;
            String strLIZ = c803060VVl.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            c05zf.LIZJ = strLIZ;
            String strLIZIZ = c803060VVl.LIZIZ();
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
            c05zf.LIZLLL = str3;
            c05zf.LJFF = this;
            c05zf.LJII = new ACListenerS546S0100000_19(this, 28);
            Dialog dialogLIZ = c05zf.LIZ(activity);
            if (dialogLIZ != null) {
                dialogLIZ.setCanceledOnTouchOutside(false);
            }
            k = true;
            return dialogLIZ;
        }
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (AccountProxyService.userService().isLogin() && C3250017t.LIZ() && !C01AN.LIZ && (C350901Hs.LIZ().LIZJ() == 2 || (C350901Hs.LIZ().LIZJ() == 1 && C350901Hs.LIZ().LIZ() * this.g < System.currentTimeMillis() - Keva.getRepo(this.e).getLong(this.f, 0L)))) {
            Intrinsics.checkNotNull(((PassportUserNoticeApi) this.i.getValue()).safeInfoUserNotice("0").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 384), 102), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 385), 102)));
        } else {
            C549160LYx.LIZ(this, false);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String strLJ;
        String str;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "homepage_hot");
        C803060VVl c803060VVl = this.j;
        if (c803060VVl != null) {
            strLJ = c803060VVl.LJ();
        } else {
            strLJ = null;
        }
        if (Intrinsics.areEqual(strLJ, "default")) {
            str = "left_right";
        } else {
            str = "up_down_3_button";
        }
        eventMapBuilder.appendParam("layout", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("bind_notify_confirm", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask", "com.ss.android.ugc.aweme.account.reminddialog.PassportRemindFeedDialogTask", "onClick", "(Landroid/content/DialogInterface;I)V", "0");
        if (!AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            ((C0VMG) AccountProxyService.bindService()).LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), "", new Bundle(), null);
        }
    }
}
