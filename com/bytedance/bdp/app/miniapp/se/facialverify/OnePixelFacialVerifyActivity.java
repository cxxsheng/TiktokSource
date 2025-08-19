package com.bytedance.bdp.app.miniapp.se.facialverify;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.facialverify.BdpFacialVerifyService;
import com.bytedance.bdp.serviceapi.hostimpl.facialverify.FaceLiveCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class OnePixelFacialVerifyActivity extends Activity {
    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).setIsCanShowShareFlow(true);
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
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
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.facialverify.OnePixelFacialVerifyActivity", "com_bytedance_bdp_app_miniapp_se_facialverify_OnePixelFacialVerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.ap.m.se.facialverify.OnePixelFacialVerifyActivity", "com_bytedance_bdp_app_miniapp_se_facialverify_OnePixelFacialVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.facialverify.OnePixelFacialVerifyActivity", "INVOKESPECIAL_com_bytedance_bdp_app_miniapp_se_facialverify_OnePixelFacialVerifyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Window window = getWindow();
        window.setGravity(8388659);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
        Serializable serializableExtra = getIntent().getSerializableExtra("dataMap");
        if (!(serializableExtra instanceof HashMap)) {
            BdpLogger.e("OnePixelFacialVerifyActivity", "dataMap is null or invalid");
            LIZ(9999, "internal error", "", "");
            finish();
        } else {
            HashMap<String, String> map = (HashMap) serializableExtra;
            BdpFacialVerifyService bdpFacialVerifyService = (BdpFacialVerifyService) BdpManager.getInst().getService(BdpFacialVerifyService.class);
            if (bdpFacialVerifyService == null) {
                return;
            }
            bdpFacialVerifyService.startFaceLive(this, map, new FaceLiveCallback() { // from class: X.0HTn
                @Override // com.bytedance.bdp.serviceapi.hostimpl.facialverify.FaceLiveCallback
                public final void onResult(int i, String str, String str2, String str3) {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FaceLive result: errorCode = ");
                        sb.append(i);
                        sb.append(" errMsg = ");
                        sb.append(str);
                        sb.append(" reqOrderNumber = ");
                        sb.append(str2);
                        sb.append(" certSdkVersion = ");
                        sb.append(str3);
                        BdpLogger.d("OnePixelFacialVerifyActivity", StringBuilderCache.release(sb));
                    }
                    this.LIZ.LIZ(i, str, str2, str3);
                    this.LIZ.finish();
                }
            });
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void LIZ(int i, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.putExtra("req_order_no", str2);
        intent.putExtra("verify_sdk_version", str3);
        intent.putExtra("err_code", i);
        intent.putExtra("err_msg", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify_sdk_version = ");
        sb.append(str3);
        sb.append(", err_code = ");
        sb.append(i);
        sb.append(", err_msg = ");
        sb.append(str);
        BdpLogger.i("OnePixelFacialVerifyActivity", StringBuilderCache.release(sb));
        setResult(-1, intent);
    }
}
