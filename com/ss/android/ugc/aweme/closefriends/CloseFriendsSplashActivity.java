package com.ss.android.ugc.aweme.closefriends;

import X.C1024200ceN;
import X.C1119820f8b;
import X.C1119880f8h;
import X.C1119940f8n;
import X.C1149180ftx;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1406180maT;
import X.C2319041FjH;
import X.C8284035j;
import android.app.Application;
import android.content.Intent;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICommentService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes19.dex */
public final class CloseFriendsSplashActivity extends AppCompatActivity {
    public static final /* synthetic */ KProperty<Object>[] l;
    public String b;
    public String c;
    public Long d;
    public String e;
    public String f;
    public String g;
    public long h;
    public final TransmitHandler j;
    public final CompositeDisposable k;
    public final long a = CloseFriendsDataCompactService.INSTANCE.LJ().LIZLLL();
    public final C1024200ceN i = new C1024200ceN(14, "app_last_boot_start_time", (String) null, false);

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.k.clear();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CloseFriendsSplashActivity.class, "lastBootTime", "getLastBootTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        l = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (C8284035j.LIZ()) {
            QmiHandler.removeCallbacksAndMessages2(this.j, "CloseFriendsSplashActivity-timeout");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public CloseFriendsSplashActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CloseFriendsSplashActivity_<init>_handler");
        this.j = transmitHandler;
        this.k = new CompositeDisposable();
    }

    public final void X3() {
        if (MomentService.INSTANCE.LJFF() && Intrinsics.areEqual(this.b, "feed") && StringExtKt.isNotNullOrEmpty(this.e)) {
            C1406180maT.LIZIZ.LJFF(this, C1149180ftx.LIZ(new ALambdaS913S0100000_29(this, 117)));
        } else {
            C2319041FjH.LIZIZ.LJFF(this, new MomentPageEnterParamsBuilder(new ALambdaS913S0100000_29(this, 116)), 335544320, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (C8284035j.LIZ()) {
            finish();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.clo35", "com_ss_android_ugc_aweme_closefriends_CloseFriendsSplashActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.clo35", "com_ss_android_ugc_aweme_closefriends_CloseFriendsSplashActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3(String str) {
        Intent intentBuildIntent = SmartRouter.buildRoute(this, "aweme://main").buildIntent();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterMain() from ");
        sb.append(str);
        sb.append(", intent=");
        sb.append(intentBuildIntent);
        C1119880f8h.LIZ("CloseFriendsSplashActivity", StringBuilderCache.release(sb), null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentBuildIntent);
    }

    public final boolean Y3(boolean z) {
        ICommentService iCommentServiceCommentService;
        if (!Intrinsics.areEqual(this.f, "widget")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle from ");
            sb.append(this.f);
            C1119880f8h.LIZ("CloseFriendsSplashActivity", StringBuilderCache.release(sb), null);
            return false;
        }
        C1119820f8b c1119820f8b = C1119820f8b.LIZ;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        c1119820f8b.getClass();
        C1119820f8b.LIZIZ(application);
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleFromWidget isTeenModeON = on ,intent=");
            sb2.append((Object) null);
            C1119880f8h.LIZ("CloseFriendsSplashActivity", StringBuilderCache.release(sb2), null);
            DmtToast.makeNeutralToast(getApplicationContext(), R.string.__res_0x7f1114b6).show();
            if (z) {
                SmartRouter.buildRoute(this, "//teen_mode_only/main").open();
            }
            return true;
        }
        if (!C1119940f8n.LIZ()) {
            SmartRouter.buildRoute(this, "aweme://studio/create?shoot_way=diary_shoot&enter_method=diary_shoot&enter_from=close_friends&initial_tab=photo").open();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleFromWidget enableCloseFriendsWidget false intent=");
            sb3.append((Object) null);
            C1119880f8h.LIZ("CloseFriendsSplashActivity", StringBuilderCache.release(sb3), null);
            return true;
        }
        if (!AccountProxyService.get().userService().isLogin()) {
            Intent intentBuildIntent = SmartRouter.buildRoute(this, "aweme://main").buildIntent();
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentBuildIntent);
            AccountProxyService.showLogin(this, "close_friends_moment_widget", "close_friends_moment_widget");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("handleFromWidget isLogin false intent=");
            sb4.append(intentBuildIntent);
            C1119880f8h.LIZ("CloseFriendsSplashActivity", StringBuilderCache.release(sb4), null);
            return true;
        }
        if (MomentService.INSTANCE.LJIIIIZZ() && FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            DmtToast.makeNeutralToast(this, C2319041FjH.LIZIZ.LIZ(this, AccountProxyService.userService().getCurUser().isBusinessAccount())).show();
            W3("bAccountDemotionEnable");
            C1119880f8h.LIZ("CloseFriendsSplashActivity", "handleFromWidget bAccountDemotionEnable true", null);
            return true;
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null || (iCommentServiceCommentService = orNull.commentService()) == null || !iCommentServiceCommentService.isRecording()) {
            return false;
        }
        DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f112da0)).show();
        C1119880f8h.LIZ("CloseFriendsSplashActivity", "handleFromWidget IExternalService isRecording true", null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0165  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.CloseFriendsSplashActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloseFriendsSplashActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
