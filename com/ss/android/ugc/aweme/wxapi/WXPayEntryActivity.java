package com.ss.android.ugc.aweme.wxapi;

import X.C1261510ip8;
import X.C1261570ipE;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.wxpay.CJWXPayEntryActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInWXPayService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.pay.PayService;
import com.ss.android.ugc.aweme.pay.service.IPayService;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;

/* loaded from: classes35.dex */
public class WXPayEntryActivity extends CJWXPayEntryActivity {
    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!((PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class)).isFromCJPay() && MiniAppManager.inst().getPayResultListener() != null) {
            MiniAppManager.inst().getPayResultListener().onGamePayResult();
            finish();
        }
    }

    @Override // com.android.ttcjpaysdk.base.wxpay.CJWXPayEntryActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wxa.WXPayEntryActivity", "com_ss_android_ugc_aweme_wxapi_WXPayEntryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wxa.WXPayEntryActivity", "com_ss_android_ugc_aweme_wxapi_WXPayEntryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.android.ttcjpaysdk.base.wxpay.CJWXPayEntryActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
    }

    @Override // com.android.ttcjpaysdk.base.wxpay.CJWXPayEntryActivity
    public final void LIZ(Intent intent) {
        IPayService iPayServiceLIZJ;
        if (((PlugInWXPayService) CJServiceManager.INSTANCE.getService(PlugInWXPayService.class)).isFromCJPay()) {
            super.LIZ(intent);
            return;
        }
        IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
        if (iWalletServiceCreateIWalletServicebyMonsterPlugin != null) {
            iWalletServiceCreateIWalletServicebyMonsterPlugin.onWxIntent(this, getIntent());
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPayService.class, false);
        if (serviceFromMap != null) {
            iPayServiceLIZJ = (IPayService) serviceFromMap;
        } else {
            iPayServiceLIZJ = PayService.LIZJ();
        }
        if (iPayServiceLIZJ != null) {
            iPayServiceLIZJ.onWxIntent(this, getIntent());
        }
        if (MiniAppManager.inst().getPayResultListener() != null) {
            return;
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
