package com.ss.android.ugc.aweme.share_fission.feed.activity;

import X.C1035503uY;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2209211BRs;
import X.C2209221BRt;
import X.C2209371BSi;
import X.C2209381BSj;
import X.C992003nX;
import X.C992203nZ;
import X.C992703ne;
import X.InterfaceC1969107gk;
import X.InterfaceC2209461BSr;
import X.RunnableC972903kS;
import Y.AObserverS255S0100000_25;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.ShareFissionFeedRootUIModule;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import java.util.List;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes19.dex */
public final class ShareFissionFeedActivity extends AmeSSActivity implements InterfaceC2209461BSr, InterfaceC1969107gk {
    public final QUIManager a = new QUIManager();
    public final C1035503uY b = new IAccountService.ILoginOrLogoutListener() { // from class: X.03uY
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "ShareFissionFeedActivity";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            QLiveData<Boolean> qLiveData;
            C992703ne c992703ne = ShareFissionFeedVM.s;
            ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(this.a);
            if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.f12340m) != null) {
                qLiveData.setValue(Boolean.valueOf(AccountProxyService.userService().isLogin()));
            }
        }
    };

    @Override // X.InterfaceC2209461BSr
    public final boolean Da(Bundle args, String to) {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(args, "args");
        return true;
    }

    @Override // X.InterfaceC2209461BSr
    public final boolean V6(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return true;
    }

    @Override // X.InterfaceC2209461BSr
    public final String zg() {
        return null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        QLiveData<String> qLiveData;
        ALog.i("ShareFissionFeedActivity", "onBackPressed");
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(this);
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.j) != null) {
            qLiveData.setValue("back_pressed");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        super.onDestroy();
        this.a.unbind(ShareFissionFeedRootUIModule.class);
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
        iAccountServiceLIZLLL.removeLoginOrLogoutListener(this.b);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(this);
        if (shareFissionFeedVMLIZ != null && shareFissionFeedVMLIZ.n) {
            shareFissionFeedVMLIZ.n = false;
            shareFissionFeedVMLIZ.al1(null);
            if (shareFissionFeedVMLIZ.h == 1) {
                shareFissionFeedVMLIZ.Zk1();
            }
            RunnableC972903kS runnableC972903kS = shareFissionFeedVMLIZ.q;
            if (runnableC972903kS != null) {
                runnableC972903kS.run();
            }
            shareFissionFeedVMLIZ.q = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha7.f.act.sha48", "com_ss_android_ugc_aweme_share_fission_feed_activity_ShareFissionFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sha7.f.act.sha48", "com_ss_android_ugc_aweme_share_fission_feed_activity_ShareFissionFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ALog.i("ShareFissionFeedActivity", "onNewIntent");
        X3(intent, new ALambdaS909S0100000_25(this, 182));
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        QLiveData<String> qLiveData;
        String name = ShareFissionFeedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        X3(getIntent(), null);
        ALog.i("ShareFissionFeedActivity", "onCreate");
        super.onCreate(bundle);
        NavigationBarUtil.setNavigationBarColor(this, ViewCompat.MEASURED_STATE_MASK, (Boolean) null);
        this.a.init(new ShareFissionFeedRootUIModule(), this);
        this.a.bind(ShareFissionFeedRootUIModule.class, new C992003nX(this));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, this.a.rootView());
        ViewUtils.LJIIL(this);
        C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(this);
        C2209381BSj c2209381BSj = c2209221BRtLIZ.g;
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LJ("page_root", this);
        c2209381BSj.LIZIZ(0, "page_root", "page_feed", true, true);
        C2209371BSi.LJ(c2209221BRtLIZ.f, "page_root", 0);
        C992703ne c992703ne = ShareFissionFeedVM.s;
        ShareFissionFeedVM shareFissionFeedVMLIZ = C992203nZ.LIZ(this);
        if (shareFissionFeedVMLIZ != null && (qLiveData = shareFissionFeedVMLIZ.i) != null) {
            qLiveData.observe(this, new AObserverS255S0100000_25(this, 5), false);
        }
        if (!AccountProxyService.userService().isLogin()) {
            IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(iAccountServiceLIZLLL, "getService(...)");
            iAccountServiceLIZLLL.addLoginOrLogoutListener(this.b);
            AccountProxyService.showLogin(this, "", "share_fission_inner_feed", new Bundle(), new AccountProxyService.OnLoginCallback() { // from class: X.0fhl
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShareFissionFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[Catch: all -> 0x00ee, TryCatch #1 {all -> 0x00ee, blocks: (B:7:0x001a, B:9:0x0020, B:11:0x002e, B:19:0x003e, B:21:0x0046, B:22:0x004d, B:31:0x00b1, B:36:0x00bf, B:37:0x00cf, B:29:0x008c, B:38:0x00d2, B:43:0x00df, B:44:0x00e3, B:45:0x00e5, B:47:0x00ea, B:6:0x0014, B:25:0x007c, B:27:0x0082), top: B:56:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea A[Catch: all -> 0x00ee, TryCatch #1 {all -> 0x00ee, blocks: (B:7:0x001a, B:9:0x0020, B:11:0x002e, B:19:0x003e, B:21:0x0046, B:22:0x004d, B:31:0x00b1, B:36:0x00bf, B:37:0x00cf, B:29:0x008c, B:38:0x00d2, B:43:0x00df, B:44:0x00e3, B:45:0x00e5, B:47:0x00ea, B:6:0x0014, B:25:0x007c, B:27:0x0082), top: B:56:0x0014, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3(android.content.Intent r17, kotlin.jvm.functions.Function1<? super X.C1141550fhe, kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share_fission.feed.activity.ShareFissionFeedActivity.X3(android.content.Intent, kotlin.jvm.functions.Function1):void");
    }
}
