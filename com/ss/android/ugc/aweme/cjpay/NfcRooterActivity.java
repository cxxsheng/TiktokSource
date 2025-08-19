package com.ss.android.ugc.aweme.cjpay;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1314760kD1;
import X.C19521811Jd;
import X.C19522111Jg;
import Y.ADListenerS437S0200000_39;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.common.api.IMainAbility;
import com.bytedance.ttcjpaysdk.code.common.api.ResultCallback;
import com.bytedance.ttcjpaysdk.code.common.nfc.CJCodeNfcService;
import com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcLaunchData;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cjpay.NfcRooterActivity;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.nfc.NFCEventHelper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class NfcRooterActivity extends AppCompatActivity implements INfcRootAbility {
    public boolean e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 469));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(372));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(371));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(370));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 468));
    public final ActivityStack.OnAppBackGroundListener g = new ActivityStack.OnAppBackGroundListener() { // from class: X.11JX
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            this.a.X3("onAppForeground");
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            this.a.X3("onAppBackground");
            C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
        }
    };

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility
    public final Activity getActivity() {
        return this;
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility
    public final void finishRootPage() {
        W3();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility
    public final NfcLaunchData getLaunchData() {
        return ((C19521811Jd) this.f.getValue()).LIZLLL;
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility
    public final ViewGroup getRootView() {
        return (ViewGroup) this.a.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X3("onBackPressed");
        W3();
    }

    @Override // com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility
    public final void setTranslucent() {
        X3("setTranslucent");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0gT6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C490510J5i.LIZJ(this.a, Boolean.TRUE);
            }
        });
    }

    public final void W3() {
        X3("goToMainPageAndFinishSelf");
        if (!AppMonitor.INSTANCE.isAppHot()) {
            X3("cold launch, go to main page");
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.11If
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((IMainAbility) this.a.c.getValue()).goToMainPage(this.a);
                    CJPayKotlinExtensionsKt.finishSafely(this.a);
                }
            });
        } else {
            CJPayKotlinExtensionsKt.finishSafely(this);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        X3("finish");
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
        SplashAdServices.getSplashServiceV2().LJIIL();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        X3("onDestroy");
        SplashAdServices.getSplashServiceV2().LJIIL();
        ActivityStack.removeAppBackGroundListener(this.g);
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        X3("onPause");
        if (!Intrinsics.areEqual(DeviceRegisterManager.getDeviceId(), "")) {
            TeaAgent.onPause(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        X3("onResume");
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(true);
        if (!Intrinsics.areEqual(DeviceRegisterManager.getDeviceId(), "")) {
            TeaAgent.onResume(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStop() {
        /*
            r10 = this;
            super.onStop()
            java.lang.String r0 = "onStop"
            r10.X3(r0)
            boolean r0 = com.ss.android.ugc.aweme.utils.ActivityStack.isAppBackGround()
            r4 = 0
            if (r0 != 0) goto L7e
            android.app.Activity[] r8 = com.ss.android.ugc.aweme.utils.ActivityStack.getActivityStack()
            java.lang.String r0 = "getActivityStack(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            int r7 = r8.length
            r6 = 1
            r5 = 0
            r3 = 1
        L1c:
            if (r5 >= r7) goto L69
            r9 = r8[r5]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isClearStack activity="
            r1.append(r0)
            java.lang.String r0 = r9.getLocalClassName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.X3(r0)
            java.lang.String r1 = r9.getLocalClassName()
            java.lang.String r0 = r10.getLocalClassName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L66
            java.lang.String r1 = r9.getLocalClassName()
            java.lang.String r2 = "getLocalClassName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "teen"
            boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r6)
            if (r0 != 0) goto L66
            java.lang.String r1 = r9.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r0 = "SplashActivity"
            boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r6)
            if (r0 != 0) goto L66
            r3 = 0
        L66:
            int r5 = r5 + 1
            goto L1c
        L69:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isClearStack isClearStack="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.X3(r0)
            if (r3 == 0) goto L83
        L7e:
            X.0kD1 r0 = X.C1314760kD1.LIZIZ
            r0.setBlockTimeLockPageShow(r4)
        L83:
            android.content.Context r0 = com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer.getContext()
            java.lang.String r4 = "c.s.a.u.aw.cjp.NfcRooterActivity"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Throwable"
            if (r0 == 0) goto La5
            android.view.Window r0 = r10.getWindow()     // Catch: java.lang.Throwable -> L9f
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Throwable -> L9f
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()     // Catch: java.lang.Throwable -> L9f
            r0.dispatchOnPreDraw()     // Catch: java.lang.Throwable -> L9f
            goto La5
        L9f:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_cjpay_NfcRooterActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
        La5:
            android.view.Window r0 = r10.getWindow()     // Catch: java.lang.Throwable -> Lb5
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)     // Catch: java.lang.Throwable -> Lb5
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()     // Catch: java.lang.Throwable -> Lb5
            r0.dispatchOnPreDraw()     // Catch: java.lang.Throwable -> Lb5
            return
        Lb5:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_cjpay_NfcRooterActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.NfcRooterActivity.onStop():void");
    }

    public final void X3(String str) {
        CJHelper.LIZJ().i("NfcRooterActivity", str);
    }

    public final void Z3(final Intent intent) {
        X3("startHandleNfc");
        if (((ICJApiService) this.d.getValue()).isCJPluginReady()) {
            a4(intent);
            return;
        }
        X3("ensure js plugin ready");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ((ICJApiService) this.d.getValue()).LIZJ("nfc_rooter_start_handle_nfc", new CJCallback<PluginState>() { // from class: X.11Gt
            @Override // com.bytedance.caijing.sdk.infra.base.core.support.CJCallback
            public final void onResult(CJResult<PluginState> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                NfcRooterActivity nfcRooterActivity = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ensureCJPluginReady: cost=");
                sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb.append(", result=");
                sb.append(result);
                nfcRooterActivity.X3(StringBuilderCache.release(sb));
                if (atomicBoolean.getAndSet(true)) {
                    this.LIZ.Y3(new C19522111Jg("-100000", "callback has executed"));
                    return;
                }
                if (result.isSuccess() && !this.LIZ.isDestroyed()) {
                    this.LIZ.X3("ensureCJPluginReady: success, startHandleNfcIfEnable");
                    this.LIZ.a4(intent);
                } else {
                    this.LIZ.W3();
                    this.LIZ.Y3(new C19522111Jg("-100001", "CJ plugin not ready"));
                }
            }
        }, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) throws IOException {
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onNewIntent(intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNewIntent: intent=");
        sb.append(intent);
        X3(StringBuilderCache.release(sb));
        setIntent(intent);
        C19521811Jd c19521811Jd = (C19521811Jd) this.f.getValue();
        c19521811Jd.getClass();
        C19521811Jd.LIZ("onNewIntent");
        c19521811Jd.LJ = true;
        c19521811Jd.LIZJ(true);
        c19521811Jd.LIZIZ();
        Z3(intent);
    }

    public final void Y3(C19522111Jg rooterError) {
        C19521811Jd c19521811Jd = (C19521811Jd) this.f.getValue();
        c19521811Jd.getClass();
        Intrinsics.checkNotNullParameter(rooterError, "rooterError");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportRouteResult: ");
        sb.append(rooterError);
        CJHelper.LIZJ().e("NfcRooterProxy", StringBuilderCache.release(sb));
        NFCEventHelper nFCEventHelper = c19521811Jd.LIZJ;
        nFCEventHelper.getClass();
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "result_code", rooterError.LIZ);
        KtSafeMethodExtensionKt.safePut(jSONObject, "err_msg", rooterError.LIZIZ);
        nFCEventHelper.LIZ("n_rd_route_result", jSONObject);
    }

    public final void a4(Intent intent) {
        if (((CJCodeNfcService) this.b.getValue()).getConfigAbility().needFinishRootActivity()) {
            Y3(new C19522111Jg("-100002", "finish rooter activity directly"));
            W3();
            return;
        }
        if (intent != null && ((CJCodeNfcService) this.b.getValue()).getHandler().canHandle(getLaunchData())) {
            X3("start handle nfc");
            X3("startHandle");
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 470);
            final ALambdaS870S0100000_39 aLambdaS870S0100000_392 = new ALambdaS870S0100000_39(this, 471);
            if (this.e) {
                X3("nfc is pre handling");
                return;
            }
            this.e = true;
            ResultCallback resultCallback = new ResultCallback() { // from class: X.11Gh
                @Override // com.bytedance.ttcjpaysdk.code.common.api.ResultCallback
                public final void onSuccess() {
                    this.LIZ.e = false;
                    aLambdaS870S0100000_39.invoke();
                }

                @Override // com.bytedance.ttcjpaysdk.code.common.api.ResultCallback
                public final void onFail(String errCode, String errMsg) {
                    Intrinsics.checkNotNullParameter(errCode, "errCode");
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    this.LIZ.e = false;
                    aLambdaS870S0100000_392.invoke();
                }
            };
            CJCodeCommon cJCodeCommon = CJCodeCommon.INSTANCE;
            if (cJCodeCommon.isUserAgreePrivacyPolicy()) {
                X3("handlePrivacyPolicy: has agreed privacy");
                resultCallback.onSuccess();
                return;
            } else {
                X3("handlePrivacyPolicy: show privacy dialog");
                cJCodeCommon.hostShowPrivacyPolicyDialog(this, new ADListenerS437S0200000_39(this, resultCallback, 1));
                return;
            }
        }
        Y3(new C19522111Jg("-100003", "nfc service can't handle"));
        W3();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws IOException {
        boolean z;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: intent=");
        sb.append(getIntent());
        X3(StringBuilderCache.release(sb));
        if ((getIntent().getFlags() & 1048576) != 0) {
            X3("finish root page by opened from recent task");
            finishRootPage();
            return;
        }
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkIfReCreate: isRecreated=");
        sb2.append(z);
        X3(StringBuilderCache.release(sb2));
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(true);
        C19521811Jd c19521811Jd = (C19521811Jd) this.f.getValue();
        c19521811Jd.getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onCreate: isRecreated=");
        sb3.append(z);
        C19521811Jd.LIZ(StringBuilderCache.release(sb3));
        if (!z) {
            c19521811Jd.LIZJ(false);
            c19521811Jd.LIZIZ();
        }
        SplashAdServices.getSplashServiceV2().LJIJJLI();
        ActivityStack.addAppBackGroundListener(this.g);
        addContentView((View) this.a.getValue(), new ViewGroup.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), OpenOptimizeTakePhotoMaxH.OPTION_H);
        if (!z) {
            Z3(getIntent());
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.11Ja
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.X3("start finish root page when recreate after delay");
                    if (!((C19521811Jd) this.a.f.getValue()).LJ) {
                        this.a.finishRootPage();
                    }
                }
            });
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
}
