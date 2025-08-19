package com.ss.android.ugc.flow.impl.router;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes53.dex */
public final class FlowDeepLinkActivity extends Activity {
    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.flo.im.ro.FlowDeepLinkActivity", "com_ss_android_ugc_flow_impl_router_FlowDeepLinkActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.flo.im.ro.FlowDeepLinkActivity", "com_ss_android_ugc_flow_impl_router_FlowDeepLinkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.flo.im.ro.FlowDeepLinkActivity", "INVOKESPECIAL_com_ss_android_ugc_flow_impl_router_FlowDeepLinkActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Intent intent = getIntent();
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra("flow_url");
        } else {
            stringExtra = null;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent2, "flow_extra");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parse intent, url=");
        sb.append(stringExtra);
        sb.append(", extra=");
        sb.append(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
        ALog.i("_FlowDeepLink_", StringBuilderCache.release(sb));
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getBoolean("is_from_push")) {
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.putString("argPreviousPage", "outer_push");
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.putString("enter_method", "outer_push");
        }
        new FlowRouteAction().open(this, stringExtra, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FlowDeepLinkActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
