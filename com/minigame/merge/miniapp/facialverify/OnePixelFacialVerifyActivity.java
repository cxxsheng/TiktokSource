package com.minigame.merge.miniapp.facialverify;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.facialverify.BdpFacialVerifyService;
import com.byted.mgl.merge.service.api.facialverify.FaceLiveCallback;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tt.miniapphost.AppBrandLogger;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class OnePixelFacialVerifyActivity extends Activity {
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
                CatcherTrace.reportThrowable(th, "c.mi.me.m.facialverify.OnePixelFacialVerifyActivity", "com_minigame_merge_miniapp_facialverify_OnePixelFacialVerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.facialverify.OnePixelFacialVerifyActivity", "com_minigame_merge_miniapp_facialverify_OnePixelFacialVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.facialverify.OnePixelFacialVerifyActivity", "INVOKESPECIAL_com_minigame_merge_miniapp_facialverify_OnePixelFacialVerifyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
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
        final Intent intent = getIntent();
        Serializable serializableExtra = intent.getSerializableExtra("dataMap");
        if (!(serializableExtra instanceof HashMap)) {
            AppBrandLogger.e("OnePixelFacialVerifyActivity", "dataMap is null or invalid");
            LIZ(9999, -1, "internal error", "", "");
            finish();
        } else {
            HashMap<String, String> map = (HashMap) serializableExtra;
            BdpFacialVerifyService bdpFacialVerifyService = (BdpFacialVerifyService) BdpManager.getInst().getService(BdpFacialVerifyService.class);
            if (bdpFacialVerifyService == null) {
                return;
            }
            bdpFacialVerifyService.startFaceLive(this, map, new FaceLiveCallback() { // from class: X.0HTo
                @Override // com.byted.mgl.merge.service.api.facialverify.FaceLiveCallback
                public final void onResult(int i, String str, String str2, String str3) {
                    int i2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FaceLive result: errorCode = ");
                    sb.append(i);
                    sb.append(" errMsg = ");
                    sb.append(str);
                    sb.append(" reqOrderNumber = ");
                    sb.append(str2);
                    sb.append(" certSdkVersion = ");
                    sb.append(str3);
                    AppBrandLogger.d("OnePixelFacialVerifyActivity", StringBuilderCache.release(sb));
                    if (i != 1101 && i != 2001 && i != 4001) {
                        if (i > 0) {
                            i2 = -1001;
                        } else {
                            i2 = i;
                        }
                    } else {
                        i2 = -1003;
                    }
                    this.LIZIZ.LIZ(i2, i, str, str2, str3);
                    C491450J8y.LJI(this.LIZIZ, intent.getStringExtra("mp_id"));
                    this.LIZIZ.finish();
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

    public final void LIZ(int i, int i2, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.putExtra("req_order_no", str2);
        intent.putExtra("verify_sdk_version", str3);
        intent.putExtra("origin_err_code", i2);
        intent.putExtra("err_code", i);
        intent.putExtra("err_msg", str);
        setResult(-1, intent);
    }
}
