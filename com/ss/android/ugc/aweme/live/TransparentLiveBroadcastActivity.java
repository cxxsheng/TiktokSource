package com.ss.android.ugc.aweme.live;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C707760Ril;
import X.RunnableC1301090jqy;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes22.dex */
public class TransparentLiveBroadcastActivity extends LiveBroadcastActivity {
    public final TransmitHandler i;
    public final RunnableC1301090jqy j;

    @Override // com.ss.android.ugc.aweme.live.LiveBroadcastActivity, X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0jqy] */
    public TransparentLiveBroadcastActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TransparentLiveBroadcastActivity_<init>_handler");
        this.i = transmitHandler;
        this.j = new Runnable() { // from class: X.0jqy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C707760Ril.LIZ(this.a);
                TransparentLiveBroadcastActivity transparentLiveBroadcastActivity = this.a;
                if (transparentLiveBroadcastActivity.getWindow() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(transparentLiveBroadcastActivity.getWindow()).setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                }
                ALogger.i("LiveBroadcastFunctionBridge", "final recover:convertActivityFromTranslucent");
            }
        };
    }

    @Override // X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.live.LiveBroadcastActivity, X.ActivityC1302960jtz, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.TransparentLiveBroadcastActivity", "com_ss_android_ugc_aweme_live_TransparentLiveBroadcastActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.TransparentLiveBroadcastActivity", "com_ss_android_ugc_aweme_live_TransparentLiveBroadcastActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.LiveBroadcastActivity
    public final void X3() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            String string = extras.getString("extra_start_live_mode_intent", "");
            if ((extras.getBoolean("extra_start_live_with_new_stream_reuse", false) && string.equals(LiveMode.VIDEO.name())) || (LiveOuterService.LLLLLLIL() != null && ((Boolean) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_broadcast_single_page_from_shoot_enable", Boolean.FALSE)).booleanValue() && extras.getBoolean("direct_enter_activity", false))) {
                C707760Ril.LIZIZ(this);
                if (getWindow() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(0);
                }
                ALogger.i("LiveBroadcastFunctionBridge", "convertActivityToTranslucent");
                this.i.postDelayed(this.j, 6000L);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
