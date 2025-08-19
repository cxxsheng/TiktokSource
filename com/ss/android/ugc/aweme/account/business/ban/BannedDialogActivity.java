package com.ss.android.ugc.aweme.account.business.ban;

import X.C0VMC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C805550Vc6;
import X.C805560Vc7;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.ban.BannedApi;
import com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity;
import com.ss.android.ugc.aweme.account.business.ban.BannedToastModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class BannedDialogActivity extends AmeSSActivity {
    public static final long j = TimeUnit.SECONDS.toMillis(2);
    public static long k;
    public static final /* synthetic */ int l = 0;
    public String a;
    public String b;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public BannedToastModel i;
    public Integer c = -1;
    public boolean h = true;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0VMC.LIZIZ(false);
        C0VMC.LIZJ = false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.h) {
            Z3();
        }
        this.h = true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final void Z3() {
        if (isFinishing()) {
            return;
        }
        finish();
        overridePendingTransition(0, 0);
        if (AccountProxyService.userService().isLogin()) {
            if (TextUtils.isEmpty(this.b) || TextUtils.equals(this.b, AccountProxyService.userService().getCurSecUserId())) {
                AccountProxyService.loginService().logout("user_banned", "user_banned");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.ban.BannedDialogActivity", "com_ss_android_ugc_aweme_account_business_ban_BannedDialogActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.ban.BannedDialogActivity", "com_ss_android_ugc_aweme_account_business_ban_BannedDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        int i;
        C805550Vc6 c805550Vc6;
        C805550Vc6 c805550Vc62;
        C805550Vc6 c805550Vc63;
        C805560Vc7 c805560Vc7;
        BannedToastModel bannedToastModel = this.i;
        String str = null;
        if (bannedToastModel != null && (c805550Vc63 = bannedToastModel.a) != null && (c805560Vc7 = c805550Vc63.LIZLLL) != null) {
            str = c805560Vc7.LIZIZ;
        }
        if (bannedToastModel != null && (c805550Vc62 = bannedToastModel.a) != null) {
            i = c805550Vc62.LIZJ;
        } else {
            i = 0;
        }
        a4("ban_click_appeal");
        BannedToastModel bannedToastModel2 = this.i;
        if (bannedToastModel2 != null && (c805550Vc6 = bannedToastModel2.a) != null && c805550Vc6.LIZLLL != null) {
            if (!TextUtils.isEmpty(str)) {
                if (i > 0) {
                    Intent intent = new Intent();
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    if (!TextUtils.isEmpty(this.a)) {
                        builderBuildUpon.appendQueryParameter("verify_ticket", this.a);
                    }
                    intent.setData(builderBuildUpon.build());
                    intent.putExtra("bdx_act_request_code", 17);
                    AppBaseUtils.LIZJ(this, intent);
                } else {
                    FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZJ();
                }
                this.h = false;
            }
        } else {
            FeedbackServiceProxy.INSTANCE.getFeedbackService().LIZJ();
            this.h = false;
        }
        if (this.h) {
            Z3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y3() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.account.business.ban.BannedToastModel r1 = r5.i
            r4 = 0
            if (r1 == 0) goto L8a
            X.0Vc6 r0 = r1.a
            if (r0 == 0) goto Lf
            X.0Vc7 r0 = r0.LJ
            if (r0 == 0) goto Lf
            java.lang.String r4 = r0.LIZIZ
        Lf:
            r2 = 0
            if (r1 == 0) goto L88
            X.0Vc6 r0 = r1.a
            if (r0 == 0) goto L88
            int r1 = r0.LIZJ
        L18:
            if (r4 == 0) goto L8a
            int r0 = r4.length()
            if (r0 == 0) goto L8a
            java.lang.String r0 = "ban_click_appeal"
            r5.a4(r0)
            if (r1 <= 0) goto L7e
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            android.net.Uri r0 = android.net.Uri.parse(r4)
            android.net.Uri$Builder r4 = r0.buildUpon()
            java.lang.String r0 = r5.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L76
            java.lang.String r0 = r5.b
            if (r0 == 0) goto L68
            int r0 = r0.length()
            if (r0 == 0) goto L68
            java.lang.String r1 = "sec_uid"
            java.lang.String r0 = r5.b
            r4.appendQueryParameter(r1, r0)
        L4d:
            android.net.Uri r0 = r4.build()
            r3.setData(r0)
            java.lang.String r1 = "bdx_act_request_code"
            r0 = 17
            r3.putExtra(r1, r0)
            com.ss.android.newmedia.data.AppBaseUtils.LIZJ(r5, r3)
        L5e:
            r5.h = r2
        L60:
            boolean r0 = r5.h
            if (r0 == 0) goto L67
            r5.Z3()
        L67:
            return
        L68:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r1 = r0.getLastUid()
            java.lang.String r0 = "uid"
            r4.appendQueryParameter(r0, r1)
            goto L4d
        L76:
            java.lang.String r1 = "verify_ticket"
            java.lang.String r0 = r5.a
            r4.appendQueryParameter(r1, r0)
            goto L4d
        L7e:
            com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy r0 = com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy.INSTANCE
            com.ss.android.ugc.aweme.feedback.IFeedbackService r0 = r0.getFeedbackService()
            r0.LJFF()
            goto L5e
        L88:
            r1 = 0
            goto L18
        L8a:
            java.lang.String r0 = "ban_click_cancel"
            r5.a4(r0)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity.Y3():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c4() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity.c4():void");
    }

    public final void a4(String str) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("dou_balance_show", 0);
        eventMapBuilder.appendParam("enter_type", this.d);
        eventMapBuilder.appendParam("enter_method", this.e);
        eventMapBuilder.appendParam("error_code", this.c);
        eventMapBuilder.appendParam("platform", this.f);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity", "com.ss.android.ugc.aweme.account.business.ban.BannedDialogActivity", "mobBanClicker", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        ListenableFuture<BannedToastModel> bannedToastInfo;
        Integer num;
        Integer num2;
        String name = BannedDialogActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0379);
        StatusBarUtils.setTransparentSystemUI(this);
        C0VMC.LIZIZ(true);
        C0VMC.LIZJ = true;
        if (getIntent().hasExtra("verify_ticket")) {
            this.a = getIntent().getStringExtra("verify_ticket");
        }
        if (getIntent().hasExtra("sec_uid")) {
            this.b = getIntent().getStringExtra("sec_uid");
        }
        if (getIntent().hasExtra("banned_code")) {
            this.c = Integer.valueOf(getIntent().getIntExtra("banned_code", -1));
        }
        if (getIntent().hasExtra("enter_type")) {
            this.d = getIntent().getStringExtra("enter_type");
        }
        if (getIntent().hasExtra("enter_method")) {
            this.e = getIntent().getStringExtra("enter_method");
        }
        if (getIntent().hasExtra("platfrom")) {
            this.f = getIntent().getStringExtra("platfrom");
        }
        if (Intrinsics.areEqual(this.d, "push") && (((num = this.c) != null && num.intValue() == 1093) || ((num2 = this.c) != null && num2.intValue() == 201))) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        String str = this.b;
        if (str != null && str.length() != 0) {
            bannedToastInfo = ((BannedApi.RealApi) BannedApi.LIZ.create(BannedApi.RealApi.class)).getBannedToastInfoBySecUid(this.b, 0, this.g);
        } else {
            bannedToastInfo = ((BannedApi.RealApi) BannedApi.LIZ.create(BannedApi.RealApi.class)).getBannedToastInfo(AccountProxyService.userService().getLastUid(), 0, this.g);
        }
        Futures.addCallback(bannedToastInfo, new FutureCallback<BannedToastModel>() { // from class: X.0Vc4
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(t2);
                BannedDialogActivity bannedDialogActivity = this.LIZ;
                bannedDialogActivity.i = null;
                bannedDialogActivity.a4("login_failure_ban");
                this.LIZ.c4();
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(BannedToastModel bannedToastModel) {
                BannedDialogActivity bannedDialogActivity = this.LIZ;
                bannedDialogActivity.i = bannedToastModel;
                bannedDialogActivity.a4("login_failure_ban");
                this.LIZ.c4();
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), BannedDialogActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("BannedDialogActivity");
        }
        if (i != 16 && i != 17) {
            super.onActivityResult(i, i2, intent);
        } else {
            this.h = true;
            Z3();
        }
        SceneContextTracker.pop(zPush);
    }
}
