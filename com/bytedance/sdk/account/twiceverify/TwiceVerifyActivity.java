package com.bytedance.sdk.account.twiceverify;

import X.C0VP7;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C543870LEo;
import X.C803570VXk;
import X.C803580VXl;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;

/* loaded from: classes13.dex */
public class TwiceVerifyActivity extends Activity {
    public boolean a;
    public int b;

    public final void LIZ() {
        if (this.a) {
            return;
        }
        this.a = true;
        C803570VXk.LIZJ().LIZLLL(this.b);
        finish();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("is_start", false)) {
            C803580VXl.LIZ("TwiceVerifyActivity", "onResume，is_start = true");
            intent.removeExtra("is_start");
        } else {
            C803580VXl.LIZ("TwiceVerifyActivity", "onResume，is_start = false");
            LIZ();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.TwiceVerifyActivity", "com_bytedance_sdk_account_twiceverify_TwiceVerifyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.ac.twi1.TwiceVerifyActivity", "com_bytedance_sdk_account_twiceverify_TwiceVerifyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.twi1.TwiceVerifyActivity", "INVOKESPECIAL_com_bytedance_sdk_account_twiceverify_TwiceVerifyActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        Intent intent = getIntent();
        if (intent != null) {
            boolean zOpen = false;
            if (intent.getBooleanExtra("is_start", false)) {
                C803580VXl.LIZ("TwiceVerifyActivity", "onCreate，is_start = true");
                String stringExtra = intent.getStringExtra("schema");
                String stringExtra2 = intent.getStringExtra("url");
                intent.getStringExtra("data");
                this.b = intent.getIntExtra("afid", 0);
                try {
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        stringExtra2 = Uri.parse(stringExtra2).buildUpon().appendQueryParameter("afid", String.valueOf(this.b)).build().toString();
                    }
                    Uri uriBuild = Uri.parse(stringExtra).buildUpon().appendQueryParameter("url", stringExtra2).build();
                    if (C0VP7.LIZ.LIZJ(stringExtra, stringExtra2)) {
                        C803580VXl.LIZIZ("TwiceVerifyActivity", "openWebPage use externalDepend");
                        zOpen = true;
                    } else {
                        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0VXn
                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onClose(IBulletUIComponent iBulletUIComponent) {
                                C803580VXl.LIZ("TwiceVerifyActivity", "IBulletUILifecycleListener onClose called");
                                this.a.LIZ();
                            }
                        });
                        C803580VXl.LIZIZ("TwiceVerifyActivity", "openWebPage use bullet");
                        zOpen = BulletSdk.INSTANCE.open(this, uriBuild, routerOpenConfig, "");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.TwiceVerifyActivity", "openWebPage", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("openWebPage crash: ");
                    sb.append(Log.getStackTraceString(th));
                    C803580VXl.LIZ("TwiceVerifyActivity", StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("openWebPage success: ");
                sb2.append(zOpen);
                C803580VXl.LIZ("TwiceVerifyActivity", StringBuilderCache.release(sb2));
                if (!zOpen) {
                    LIZ();
                    return;
                }
                return;
            }
        }
        C803580VXl.LIZ("TwiceVerifyActivity", "onCreate，is_start = false");
        LIZ();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void LIZIZ(Context context, String str, String str2, int i, String str3) {
        Intent intent = new Intent(context, (Class<?>) TwiceVerifyActivity.class);
        intent.putExtra("is_start", true);
        intent.putExtra("schema", str);
        intent.putExtra("url", str2);
        intent.putExtra("data", str3);
        intent.putExtra("afid", i);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
