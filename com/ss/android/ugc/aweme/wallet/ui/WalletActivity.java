package com.ss.android.ugc.aweme.wallet.ui;

import X.C028V;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1302600jtP;
import X.C1483450ob6;
import X.C1F5J;
import X.C21634119eq;
import X.C793650Uy0;
import X.InterfaceC1302630jtS;
import X.InterfaceC1302640jtT;
import X.InterfaceC19788512Ns;
import X.InterfaceC307850BvI;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes22.dex */
public class WalletActivity extends C0XE4 implements InterfaceC307850BvI {
    public InterfaceC1302640jtT a;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d01a3;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wal.ui.WalletActivity", "com_ss_android_ugc_aweme_wallet_ui_WalletActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wal.ui.WalletActivity", "com_ss_android_ugc_aweme_wallet_ui_WalletActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        boolean z;
        InterfaceC1302630jtS interfaceC1302630jtSCreateRedirectProcessor;
        final C1302600jtP c1302600jtP = new C1302600jtP(this);
        String str = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("wallet_main_page_lynx_url", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read lynxWalletPageUrl from setting url: ");
        sb.append(str);
        ALog.i("WalletActivity", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_wallet_abnormal", new C793650Uy0().LIZ, "com.ss.android.ugc.aweme.wallet.ui.WalletActivity", "com.ss.android.ugc.aweme.wallet.ui.WalletActivity", "reportWalletUrlAbnormal", "()V", "0");
            ALog.i("WalletActivity", "start redirect url");
            C1F5J c1f5jLIZIZ = C1483450ob6.LIZIZ("sslocal://webcast_redirect?entry=wallet_home&enter_from=navigation_panel");
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (c1f5jLIZIZ != null && iBaseBrowserService != null && (interfaceC1302630jtSCreateRedirectProcessor = iBaseBrowserService.createRedirectProcessor()) != null) {
                interfaceC1302630jtSCreateRedirectProcessor.LIZ(c1f5jLIZIZ, new InterfaceC19788512Ns() { // from class: X.0jtR
                    @Override // X.InterfaceC19788512Ns
                    public final void onSuccess(String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("redirect success, finalSchema: ");
                        sb2.append(str2);
                        ALog.i("WalletActivity", StringBuilderCache.release(sb2));
                        ((C1302600jtP) c1302600jtP).LIZ(str2);
                    }

                    @Override // X.InterfaceC19788512Ns
                    public final void onFail(int i, String str2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("redirect fail, code: ");
                        sb2.append(i);
                        sb2.append(", msg: ");
                        sb2.append(str2);
                        sb2.append(", finalSchema: ");
                        sb2.append("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwallet_index_douyin%2Fpages%2Fmain%2Ftemplate.js%3F&hide_nav_bar=1&support_exchange_theme=1&trans_status_bar=1&wallet_version=31");
                        ALog.e("WalletActivity", StringBuilderCache.release(sb2));
                        ((C1302600jtP) c1302600jtP).LIZ("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwallet_index_douyin%2Fpages%2Fmain%2Ftemplate.js%3F&hide_nav_bar=1&support_exchange_theme=1&trans_status_bar=1&wallet_version=31");
                    }
                });
                return;
            }
            ALog.e("WalletActivity", "redirect url result fail, finalSchema: sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwallet_index_douyin%2Fpages%2Fmain%2Ftemplate.js%3F&hide_nav_bar=1&support_exchange_theme=1&trans_status_bar=1&wallet_version=31");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("webcastRedirectInfo isNull=");
            boolean z2 = false;
            if (c1f5jLIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            sb2.append(", browserService isNull=");
            if (iBaseBrowserService == null) {
                z2 = true;
            }
            sb2.append(z2);
            ALog.e("WalletActivity", StringBuilderCache.release(sb2));
            c1302600jtP.LIZ("sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwallet_index_douyin%2Fpages%2Fmain%2Ftemplate.js%3F&hide_nav_bar=1&support_exchange_theme=1&trans_status_bar=1&wallet_version=31");
            return;
        }
        Uri data = getIntent().getData();
        if (data == null) {
            c1302600jtP.LIZ(str);
            return;
        }
        String queryParameter = data.getQueryParameter("wallet_enter_from");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = "unknown";
        }
        HashMap map = new HashMap();
        map.put("wallet_enter_from", queryParameter);
        map.put("enter_from", queryParameter);
        String queryParameter2 = data.getQueryParameter("user_mode");
        if (!TextUtils.isEmpty(queryParameter2)) {
            map.put("user_mode", queryParameter2);
        }
        String queryParameter3 = data.getQueryParameter("sub_title_extra");
        if (!TextUtils.isEmpty(queryParameter3)) {
            map.put("sub_title_extra", queryParameter3);
        }
        String queryParameter4 = data.getQueryParameter("show_page");
        if (!TextUtils.isEmpty(queryParameter4)) {
            map.put("show_page", queryParameter4);
        }
        c1302600jtP.LIZ(C028V.LIZ(str, map));
    }

    @Override // X.InterfaceC307850BvI
    public final void setOnLiveActivityResultListener(InterfaceC1302640jtT interfaceC1302640jtT) {
        this.a = interfaceC1302640jtT;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Intent intent2 = getIntent();
        if (intent2 != null && intent.getData() != null) {
            intent2.setData(intent.getData());
        }
        X3();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            CrashlyticsWrapper.log(6, "WalletActivity", "livesdk not Initialized!!!");
            if (bundle != null) {
                C21634119eq.LIZ(bundle);
            }
        }
        super.onCreate(bundle);
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            CrashlyticsWrapper.log(6, "WalletActivity", "livesdk not Initialized!!! ");
            super.finish();
        } else {
            X3();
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        InterfaceC1302640jtT interfaceC1302640jtT = this.a;
        if (interfaceC1302640jtT != null) {
            interfaceC1302640jtT.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }
}
