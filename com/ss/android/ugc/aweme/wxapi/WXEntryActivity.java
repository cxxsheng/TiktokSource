package com.ss.android.ugc.aweme.wxapi;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC811130Vl6;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.aweme.account.wxauth.WXAuth;
import com.aweme.account.wxauth.service.IWXMiniPayService;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.WXMiniPayServiceDefaultImpl;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.IWXAPIEventHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class WXEntryActivity extends Activity implements IWXAPIEventHandler {
    public static InterfaceC811130Vl6 a;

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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wxa.wxe", "com_ss_android_ugc_aweme_wxapi_WXEntryActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wxa.wxe", "com_ss_android_ugc_aweme_wxapi_WXEntryActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    public final void onReq(BaseReq baseReq) {
        IWXMiniPayService iWXMiniPayServiceLIZJ;
        IWXMiniPayService iWXMiniPayServiceLIZJ2;
        if (baseReq.getType() == 4) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWXMiniPayService.class, false);
            if (serviceFromMap != null) {
                iWXMiniPayServiceLIZJ = (IWXMiniPayService) serviceFromMap;
            } else {
                iWXMiniPayServiceLIZJ = WXMiniPayServiceDefaultImpl.LIZJ();
            }
            if (iWXMiniPayServiceLIZJ.LIZIZ()) {
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IWXMiniPayService.class, false);
                if (serviceFromMap2 != null) {
                    iWXMiniPayServiceLIZJ2 = (IWXMiniPayService) serviceFromMap2;
                } else {
                    iWXMiniPayServiceLIZJ2 = WXMiniPayServiceDefaultImpl.LIZJ();
                }
                iWXMiniPayServiceLIZJ2.LIZ();
                AccountLog.LIZJ("WxEntryActivity", "from independent sign");
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wxa.wxe", "INVOKESPECIAL_com_ss_android_ugc_aweme_wxapi_WXEntryActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        WXAuth.LJFF.getClass();
        IWXAPI value = WXAuth.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        value.handleIntent(getIntent(), this);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[Catch: Exception -> 0x008d, TRY_ENTER, TryCatch #0 {Exception -> 0x008d, blocks: (B:21:0x0049, B:25:0x005c, B:27:0x0076, B:29:0x007c, B:26:0x0062, B:30:0x0083, B:32:0x0087), top: B:52:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062 A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:21:0x0049, B:25:0x005c, B:27:0x0076, B:29:0x007c, B:26:0x0062, B:30:0x0083, B:32:0x0087), top: B:52:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:21:0x0049, B:25:0x005c, B:27:0x0076, B:29:0x007c, B:26:0x0062, B:30:0x0083, B:32:0x0087), top: B:52:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087 A[Catch: Exception -> 0x008d, TRY_LEAVE, TryCatch #0 {Exception -> 0x008d, blocks: (B:21:0x0049, B:25:0x005c, B:27:0x0076, B:29:0x007c, B:26:0x0062, B:30:0x0083, B:32:0x0087), top: B:52:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    @Override // com.tencent.mm.opensdk.openapi.IWXAPIEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResp(com.tencent.mm.opensdk.modelbase.BaseResp r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wxapi.WXEntryActivity.onResp(com.tencent.mm.opensdk.modelbase.BaseResp):void");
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
