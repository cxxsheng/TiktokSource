package com.ss.android.ugc.aweme.live;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.view.KeyEvent;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.multiprocess.LiveMultiProcessService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class LiveMultiProcessMiddleActivity extends AppCompatActivity {
    public static WeakReference<LiveMultiProcessMiddleActivity> h;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public long e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy((LiveMultiProcessMiddleActivity$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.live.LiveMultiProcessMiddleActivity$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveMultiProcessMiddleActivity$mainHandler$2_invoke");
            return transmitHandler;
        }
    });
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 123));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        this.b = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.LiveMultiProcessMiddleActivity", "com_ss_android_ugc_aweme_live_LiveMultiProcessMiddleActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.LiveMultiProcessMiddleActivity", "com_ss_android_ugc_aweme_live_LiveMultiProcessMiddleActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ImageView imageView;
        String name = LiveMultiProcessMiddleActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (bundle != null) {
            finish();
            return;
        }
        if (!getIntent().getBooleanExtra("key_live_is_multi_process", false)) {
            return;
        }
        this.e = System.currentTimeMillis();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d21e0);
        this.c = getIntent().getBooleanExtra("multi_process_extra_is_has_bg_bitmap", false);
        this.d = getIntent().getBooleanExtra("multi_process_extra_is_has_data", false);
        if (getIntent().getBooleanExtra("multi_process_extra_is_local_test", false)) {
            findViewById(R.id.o80).setVisibility(0);
        }
        if (!this.c && (imageView = (ImageView) findViewById(R.id.o8z)) != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0801ed);
        }
        this.a = getIntent().getIntExtra("multi_process_extra_scene", -1);
        ((LiveDoubleColorBallAnimationView) findViewById(R.id.pw5)).startAnimate();
        getWindow().setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        h = new WeakReference<>(this);
        Intent intent = new Intent(this, (Class<?>) LiveMultiProcessService.class);
        ServiceConnection serviceConnection = (ServiceConnection) this.g.getValue();
        if (serviceConnection != null) {
            CallbackContextCarrier.captureAndSet(serviceConnection);
        }
        if (!HeliosOptimize.shouldSkip(101401, this)) {
            Object[] objArr = {intent, serviceConnection, 1};
            if (!HeliosOptimize.shouldSkip(101401, this, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                extraInfo.setHashTokenValue(177112181);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(101401, "com/ss/android/ugc/aweme/live/LiveMultiProcessMiddleActivity", "bindService", this, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    return;
                }
            }
        }
        bindService(intent, serviceConnection, 1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveMultiProcessMiddleActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
