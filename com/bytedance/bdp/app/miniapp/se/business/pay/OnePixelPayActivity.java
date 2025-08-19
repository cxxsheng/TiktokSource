package com.bytedance.bdp.app.miniapp.se.business.pay;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.pay.BdpPayService;
import com.bytedance.bdp.serviceapi.hostimpl.pay.ClientPayListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OnePixelPayActivity extends Activity {
    public boolean a;
    public AsyncIpcHandler b;
    public String c = "";

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("OnePixelPayActivity", "onResume");
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(false);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.bu.pay1.OnePixelPayActivity", "com_bytedance_bdp_app_miniapp_se_business_pay_OnePixelPayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.bu.pay1.OnePixelPayActivity", "com_bytedance_bdp_app_miniapp_se_business_pay_OnePixelPayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.bu.pay1.OnePixelPayActivity", "INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_business_pay_OnePixelPayActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        getWindow().setGravity(8388659);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        getWindow().setAttributes(attributes);
        this.a = getIntent().getBooleanExtra("is_ali_pay", false);
        String stringExtra2 = getIntent().getStringExtra(Constants.APP_ID);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.c = stringExtra2;
        this.b = ProcessIpcUtil.generateAsyncIpcHandlerFromIntent(getIntent());
        if (this.a && (stringExtra = getIntent().getStringExtra("ali_pay_params")) != null) {
            ((BdpPayService) BdpManager.getInst().getService(BdpPayService.class)).doAliPay(this, stringExtra, new ClientPayListener() { // from class: X.0HUH
                @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.ClientPayListener
                public final void onCancel() {
                    this.LIZ.LIZ("result_type_cancel", null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.ClientPayListener
                public final void onSuccess() {
                    this.LIZ.LIZ("result_type_success", null);
                }

                @Override // com.bytedance.bdp.serviceapi.hostimpl.pay.ClientPayListener
                public final void onFailed(String info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    this.LIZ.LIZ("result_type_failed", info);
                }
            }, this.c);
        }
    }

    public final void LIZ(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("result_type", str);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("error_msg", str2);
        }
        AsyncIpcHandler asyncIpcHandler = this.b;
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle, true);
        }
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OnePixelPayActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
