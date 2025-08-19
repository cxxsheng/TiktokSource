package com.bytedance.gamecp.cloudgame_impl.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EWE;
import X.C846970X4i;
import X.C847030X4o;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CloudGameHostMiddleActivity extends FragmentActivity {
    public static final /* synthetic */ int b = 0;
    public final String a;

    public CloudGameHostMiddleActivity() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameHostMiddleActivity ");
        sb.append(hashCode());
        this.a = StringBuilderCache.release(sb);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CloudGameHostMiddleActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CloudGameHostMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.act.CloudGameHostMiddleActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CloudGameHostMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        C1EWE.LIZIZ(4, this.a, "onNewIntent");
        setIntent(intent);
        W3(intent);
        super.onNewIntent(intent);
    }

    public final void W3(Intent intent) {
        String stringExtra;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleJump ");
        Bundle extras = null;
        if (intent != null) {
            extras = intent.getExtras();
        }
        sb.append(extras);
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        if (intent != null && (stringExtra = intent.getStringExtra("jump_tag")) != null && stringExtra.hashCode() == 1755997806 && stringExtra.equals("jump_tag_goto_Host")) {
            View viewFindViewById = findViewById(R.id.wg4);
            if (viewFindViewById == null) {
                C1EWE.LIZIZ(4, "CloudGameHostMiddleActivity", " handleJump rootView == null");
            } else {
                viewFindViewById.setVisibility(8);
            }
            UtilityKotlinExtentionsKt.LJI(16L, false, false, new ALambdaS851S0100000_20(this, 65));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            if (z) {
                C846970X4i.LIZ(getWindow());
                C846970X4i.LIZIZ(getWindow());
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        if (!z) {
            return;
        }
        C846970X4i.LIZ(getWindow());
        C846970X4i.LIZIZ(getWindow());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = CloudGameHostMiddleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C1EWE.LIZIZ(4, this.a, "onCreate");
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d137a);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -1);
        getWindow().setDimAmount(0.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        C846970X4i.LIZ(getWindow());
        C846970X4i.LIZIZ(getWindow());
        View viewFindViewById = findViewById(R.id.wg4);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1059));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        W3(getIntent());
    }

    public static final class Companion {
        public static void LIZ(Context ctx, Function0 block) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(block, "block");
            C1EWE.LIZIZ(4, "CloudGameHostMiddleActivity", "startGameActivity goHost");
            LIZIZ(ctx, CloudGameHostMiddleActivity.class, AFLambdaS378S0000000_20.get$arr$(29));
            block.invoke();
        }

        public static void LIZIZ(Context context, Class cls, Function1 function1) {
            Activity activity;
            C1EWE.LIZIZ(4, "CloudGameHostMiddleActivity", "startGameActivity startActivity");
            Intent intent = new Intent(context, (Class<?>) cls);
            if (function1 != null) {
                function1.invoke(intent);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                activity.overridePendingTransition(0, 0);
            }
        }

        public static void LIZJ(Context ctx, String gameId, GameOrientation gameOrientation, boolean z) {
            Class cls;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startGameActivity gameId ");
            sb.append(gameId);
            C1EWE.LIZIZ(4, "CloudGameHostMiddleActivity", StringBuilderCache.release(sb));
            if (gameOrientation != null && C847030X4o.LIZ[gameOrientation.ordinal()] == 1) {
                if (z) {
                    cls = MainStackPortraitCloudGameActivity.class;
                } else {
                    cls = PortraitCloudGameActivity.class;
                }
            } else if (z) {
                cls = MainStackCloudGameActivity.class;
            } else {
                cls = CloudGameActivity.class;
            }
            LIZIZ(ctx, cls, new ALambdaS102S1200000_20(ctx, gameId, gameOrientation, 0));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloudGameHostMiddleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
