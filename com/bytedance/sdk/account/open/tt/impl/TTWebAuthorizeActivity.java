package com.bytedance.sdk.account.open.tt.impl;

import X.AbstractActivityC817640Vvb;
import X.C0VKN;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C697802hB;
import X.C810990Vks;
import X.C811000Vkt;
import X.C811010Vku;
import X.InterfaceC811030Vkw;
import Y.ACListenerS40S0100000_2;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes13.dex */
public class TTWebAuthorizeActivity extends AbstractActivityC817640Vvb {
    public C811000Vkt l;

    @Override // X.AbstractActivityC817640Vvb
    public final void LIZLLL() {
    }

    @Override // X.AbstractActivityC817640Vvb
    public final void LJ() {
    }

    @Override // X.AbstractActivityC817640Vvb
    public final void LJI() {
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // X.AbstractActivityC817640Vvb, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.AbstractActivityC817640Vvb
    public final boolean LJIIIZ() {
        try {
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) getApplicationContext().getSystemService("connectivity"));
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null) {
                return false;
            }
            if (!networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ope1.tt.im.net4", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // X.AbstractActivityC817640Vvb, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.ope1.tt.im.TTWebAuthorizeActivity", "com_bytedance_sdk_account_open_tt_impl_TTWebAuthorizeActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.ac.ope1.tt.im.TTWebAuthorizeActivity", "com_bytedance_sdk_account_open_tt_impl_TTWebAuthorizeActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractActivityC817640Vvb
    public final View LJII(ViewGroup viewGroup) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.tt_open_loading_view, viewGroup, false);
    }

    @Override // X.AbstractActivityC817640Vvb, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        this.l = C697802hB.LIZ(this);
        super.onCreate(bundle);
    }

    @Override // X.AbstractActivityC817640Vvb
    public final View LJFF(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.tt_open_header_view, viewGroup, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 1171));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractActivityC817640Vvb
    public final boolean LJIIIIZZ(Intent intent, InterfaceC811030Vkw interfaceC811030Vkw) {
        return this.l.LIZ(intent, interfaceC811030Vkw);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.AbstractActivityC817640Vvb
    public final void LJIIJJI(C0VKN c0vkn, C810990Vks c810990Vks) {
        String strLIZ;
        C811010Vku c811010Vku = (C811010Vku) this.l.LIZ;
        if (c811010Vku.LIZ != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("_bytedance_params_error_code", c810990Vks.LIZ);
            bundle.putString("_bytedance_params_error_msg", c810990Vks.LIZIZ);
            bundle.putInt("_bytedance_params_type", 2);
            bundle.putBundle("_bytedance_params_extra", c810990Vks.LIZJ);
            bundle.putString("_bytedance_params_authcode", c810990Vks.LIZLLL);
            bundle.putString("_bytedance_params_state", c810990Vks.LJ);
            bundle.putString("_bytedance_params_granted_permission", c810990Vks.LJFF);
            String packageName = c811010Vku.LIZ.getPackageName();
            if (TextUtils.isEmpty(c0vkn.LIZLLL)) {
                strLIZ = C811010Vku.LIZ(packageName, "bdopen.BdEntryActivity");
            } else {
                strLIZ = c0vkn.LIZLLL;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(packageName, strLIZ));
            intent.putExtras(bundle);
            if (c811010Vku.LIZ instanceof Application) {
                intent.addFlags(268435456);
            }
            intent.addFlags(32768);
            intent.addFlags(67108864);
            intent.addFlags(536870912);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c811010Vku.LIZ, intent);
            } catch (Exception unused) {
            }
        }
    }
}
