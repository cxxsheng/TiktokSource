package com.bytedance.sdk.open.ixigua;

import X.AbstractActivityC817670Vve;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C811080Vl1;
import X.InterfaceC811120Vl5;
import Y.ACListenerS40S0100000_2;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import kotlin.TypeCastException;

/* loaded from: classes13.dex */
public final class XgWebAuthorizeActivity extends AbstractActivityC817670Vve {

    /* renamed from: m, reason: collision with root package name */
    public final String f8112m = "open-api.ixigua.com";
    public final String n = "/oauth/connect/";
    public final String o = "open-api.ixigua.com";
    public final C811080Vl1 p = new C811080Vl1(this);

    @Override // X.AbstractActivityC817670Vve
    public final String LIZ() {
        return this.n;
    }

    @Override // X.AbstractActivityC817670Vve
    public final String LIZIZ() {
        return this.o;
    }

    @Override // X.AbstractActivityC817670Vve
    public final String LIZLLL() {
        return this.f8112m;
    }

    @Override // X.AbstractActivityC817670Vve, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC817670Vve
    public final boolean LJFF() {
        this.p.getClass();
        try {
            Object systemService = getSystemService("connectivity");
            if (systemService != null) {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                    return false;
                }
                return true;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ope1.ixigua.XgAuthApi", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractActivityC817670Vve, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ope1.ixigua.XgWebAuthorizeActivity", "com_bytedance_sdk_open_ixigua_XgWebAuthorizeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.ope1.ixigua.XgWebAuthorizeActivity", "com_bytedance_sdk_open_ixigua_XgWebAuthorizeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC817670Vve
    public final View LIZJ(ViewGroup viewGroup) throws Throwable {
        if (viewGroup != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.layout_web_auth_title, viewGroup, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_back), new ACListenerS40S0100000_2(this, 1172));
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), XgWebAuthorizeActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractActivityC817670Vve
    public final void LJII(SendAuth$Request sendAuth$Request, SendAuth$Response sendAuth$Response) {
        String str;
        String packageName;
        C811080Vl1 c811080Vl1 = this.p;
        c811080Vl1.getClass();
        if (sendAuth$Response.checkArgs()) {
            Bundle bundle = new Bundle();
            sendAuth$Response.toBundle(bundle);
            if (sendAuth$Request == null || (str = sendAuth$Request.callerLocalEntry) == null) {
                str = "com.bytedance.sdk.open.ixigua.XgAuthCallActivity";
            }
            Intent intent = new Intent();
            if (sendAuth$Request == null || (packageName = sendAuth$Request.callerPackage) == null) {
                packageName = c811080Vl1.LIZIZ.getPackageName();
            }
            intent.setComponent(new ComponentName(packageName, str));
            intent.putExtras(bundle);
            if (c811080Vl1.LIZIZ instanceof Application) {
                intent.addFlags(268435456);
            }
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c811080Vl1.LIZIZ, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ope1.ixigua.XgAuthApi", "sendInnerResponse", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractActivityC817670Vve
    public final boolean LJ(Intent intent, InterfaceC811120Vl5 interfaceC811120Vl5) {
        int i;
        C811080Vl1 c811080Vl1 = this.p;
        c811080Vl1.getClass();
        if (interfaceC811120Vl5 == null || intent == null || intent.getExtras() == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            i = extras.getInt("_bytedance_params_type");
        } else {
            i = -1;
        }
        c811080Vl1.LIZ.getClass();
        if (extras == null) {
            return false;
        }
        if (i == 1) {
            SendAuth$Request sendAuth$Request = new SendAuth$Request(extras);
            if (!sendAuth$Request.checkArgs()) {
                return false;
            }
            String str = sendAuth$Request.scope;
            if (str != null) {
                sendAuth$Request.scope = str.replace(" ", "");
            }
            String str2 = sendAuth$Request.optionalScope1;
            if (str2 != null) {
                sendAuth$Request.optionalScope1 = str2.replace(" ", "");
            }
            String str3 = sendAuth$Request.optionalScope0;
            if (str3 != null) {
                sendAuth$Request.optionalScope0 = str3.replace(" ", "");
            }
            AbstractActivityC817670Vve abstractActivityC817670Vve = (AbstractActivityC817670Vve) interfaceC811120Vl5;
            abstractActivityC817670Vve.b = sendAuth$Request;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(abstractActivityC817670Vve.LIZIZ());
            sb.append("/passport/open/authorize/callback/");
            sendAuth$Request.redirectUri = StringBuilderCache.release(sb);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(abstractActivityC817670Vve, abstractActivityC817670Vve.b.wapRequestedOrientation);
        } else if (i != 2 || !new SendAuth$Response(extras).checkArgs()) {
            return false;
        }
        return true;
    }
}
