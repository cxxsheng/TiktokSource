package com.ss.android.ugc.aweme.plugin.xground.ground.ui;

import X.C1261510ip8;
import X.C1261570ipE;
import X.RunnableC1299640jod;
import Y.ACListenerS552S0100000_28;
import android.app.Dialog;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes22.dex */
public final class CloudGameOutProxyActivity extends AppCompatActivity {
    public CompositeDisposable a;
    public boolean b = true;
    public final TransmitHandler c;
    public final RunnableC1299640jod d;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0jod] */
    public CloudGameOutProxyActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CloudGameOutProxyActivity_<init>_uiHandler");
        this.c = transmitHandler;
        this.d = new Runnable() { // from class: X.0jod
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isFinishing()) {
                    this.a.finish();
                }
            }
        };
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ALog.i("OutProxyActivity", "onDestroy");
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ALog.i("OutProxyActivity", "onPause");
        QmiHandler.removeCallbacks2(this.c, this.d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, ");
        sb.append(this.b);
        ALog.i("OutProxyActivity", StringBuilderCache.release(sb));
        if (!this.b) {
            finish();
        }
        this.b = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.gro4.ui.clo15", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_CloudGameOutProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.plu.xg.gro4.ui.clo15", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_CloudGameOutProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3(String str) {
        W3("cl_g_enter_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", str)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showErrTip: reason:");
        sb.append(str);
        sb.append(", isFinishing:");
        sb.append(isFinishing());
        ALog.e("OutProxyActivity", StringBuilderCache.release(sb));
        if (isFinishing()) {
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(this);
        builder.setTitle("启动出现异常");
        builder.setMessage("请检查网络和请求情况");
        builder.setPositiveButton("退出游戏", new ACListenerS552S0100000_28(this, 13));
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCancelable(false);
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameOutProxyActivity.onCreate(android.os.Bundle):void");
    }

    public final void W3(String str, Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cl_g_enter_fail", linkedHashMap, "com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameOutProxyActivity", "com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameOutProxyActivity", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CloudGameOutProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
