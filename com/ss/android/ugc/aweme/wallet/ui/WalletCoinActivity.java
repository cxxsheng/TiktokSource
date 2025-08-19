package com.ss.android.ugc.aweme.wallet.ui;

import X.C028V;
import X.C0XE4;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C21634119eq;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes23.dex */
public class WalletCoinActivity extends C0XE4 {
    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d01a5;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wal.ui.WalletCoinActivity", "com_ss_android_ugc_aweme_wallet_ui_WalletCoinActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wal.ui.WalletCoinActivity", "com_ss_android_ugc_aweme_wallet_ui_WalletCoinActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strLIZ;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            CrashlyticsWrapper.log(6, "WalletCoinActivity", "livesdk not Initialized!!!");
            if (bundle != null) {
                C21634119eq.LIZ(bundle);
            }
        }
        super.onCreate(bundle);
        if (!LiveOuterService.LLLLLLIL().isLiveAvailable()) {
            CrashlyticsWrapper.log(6, "WalletCoinActivity", "livesdk not Initialized!!! ");
            super.finish();
            return;
        }
        ALog.i("WalletCoinActivity", "onCreate");
        if (!((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("wallet_open_lynx_recharge_second_page", Boolean.FALSE)).booleanValue()) {
            strLIZ = "";
        } else {
            strLIZ = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("wallet_recharge_second_page", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Fmono%2Flynx%2Fwebcast_native_lynx_wallet_douyin%2Fpages%2Frecharge%2Fwallet%2Fdiamond%2Ftemplate.js&hide_nav_bar=1&support_exchange_theme=1");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLynxUrl: ");
            sb.append(strLIZ);
            ALog.i("WalletCoinActivity", StringBuilderCache.release(sb));
            Uri data = getIntent().getData();
            if (data != null) {
                HashMap map = new HashMap();
                String queryParameter = data.getQueryParameter("enter_from");
                if (!TextUtils.isEmpty(queryParameter)) {
                    map.put("enter_from", queryParameter);
                }
                String queryParameter2 = data.getQueryParameter("biz_channel_scene");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    map.put("biz_channel_scene", queryParameter2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("add some params to schema，enter_from: ");
                sb2.append(queryParameter);
                ALog.i("WalletCoinActivity", StringBuilderCache.release(sb2));
                strLIZ = C028V.LIZ(strLIZ, map);
            }
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            SmartRouter.buildRoute(this, strLIZ).open();
        }
        finish();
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
