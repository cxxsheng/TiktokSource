package com.tencent.connect.common;

import X.C0H65;
import X.C0IFT;
import X.C0IGB;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C444320HNr;
import X.C459570HtQ;
import X.C459660HtZ;
import X.C459670Hta;
import X.C467600IFf;
import X.C467720IFr;
import X.C467840IGd;
import X.HandlerC444340HNt;
import X.InterfaceC467770IFw;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AssistActivity extends Activity {
    public boolean a;
    public boolean b;
    public String c;
    public C444320HNr d;
    public boolean e;
    public final HandlerC444340HNt f;

    public AssistActivity() {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0HNt
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 0 && !this.r.isFinishing()) {
                        C0IFT.LJIIIIZZ("openSDK_LOG.AssistActivity", "-->finish by timeout");
                        this.r.finish();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "AssistActivity_<init>_b");
        this.f = (HandlerC444340HNt) transmitHandler;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "-->onDestroy");
        super.onDestroy();
        C444320HNr c444320HNr = this.d;
        if (c444320HNr != null) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this, c444320HNr);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "-->onPause");
        QmiHandler.removeMessages2(this.f, 0);
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "-->onStart");
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "-->onResume");
        super.onResume();
        Intent intent = getIntent();
        if (!intent.getBooleanExtra("is_login", false)) {
            if (!intent.getBooleanExtra("is_qq_mobile_share", false) && this.a && !isFinishing()) {
                finish();
            }
            if (this.b) {
                sendMessage(obtainMessage(0));
            } else {
                this.b = true;
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "-->onStop");
        super.onStop();
        try {
            int intExtra = getIntent().getIntExtra("key_request_orientation", -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRequestedOrientation= ");
            sb.append(intExtra);
            C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb));
            if (intExtra != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, intExtra);
            }
        } catch (Throwable th) {
            C0IFT.LIZLLL("openSDK_LOG.AssistActivity", "reset requestedOrientation catch exception", th);
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "--onSaveInstanceState--");
        bundle.putBoolean("RESTART_FLAG", true);
        bundle.putBoolean("RESUME_FLAG", this.b);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 26) {
            if (C459570HtQ.LIZ(this)) {
                C0IFT.LJFF("ActivityFixUtils", "avoid calling setRequestedOrientation when Oreo.");
                return;
            }
        } else if (i2 != 26) {
            if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && (getClass().getSimpleName().equals("LivePlayActivity") || getClass().getSimpleName().equals("LivePlayActivityV2"))) {
                OrientationLancet.mOrientation = i;
            }
            super.setRequestedOrientation(i);
            return;
        }
        super.setRequestedOrientation(i);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "--onNewIntent");
        super.onNewIntent(intent);
        if (intent != null) {
            intent.setFlags(intent.getFlags() & (-196));
        }
        int intExtra = intent.getIntExtra("key_request_code", -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--onNewIntent callbackRequestCode= ");
        sb.append(intExtra);
        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb));
        if (intExtra == 10108) {
            intent.putExtra("key_action", "action_request_avatar");
            if (intent.getBooleanExtra("stay_back_stack", false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (!isFinishing()) {
                finish();
                return;
            }
            return;
        }
        if (intExtra == 10109) {
            intent.putExtra("key_action", "action_request_set_emotion");
            if (intent.getBooleanExtra("stay_back_stack", false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10110) {
            intent.putExtra("key_action", "action_request_dynamic_avatar");
            if (intent.getBooleanExtra("stay_back_stack", false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10111) {
            intent.putExtra("key_action", "joinGroup");
            if (intent.getBooleanExtra("stay_back_stack", false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10112) {
            intent.putExtra("key_action", "bindGroup");
            if (intent.getBooleanExtra("stay_back_stack", false)) {
                moveTaskToBack(true);
            }
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            finish();
            return;
        }
        if (intExtra == 10113) {
            intent.putExtra("key_action", intent.getStringExtra("action"));
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            C0IFT.LJFF("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
            finish();
            return;
        }
        if (intExtra != 10114) {
            intent.putExtra("key_action", "action_share");
            setResult(-1, intent);
            if (isFinishing()) {
                return;
            }
            C0IFT.LJFF("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
            finish();
            return;
        }
        intent.putExtra("key_action", intent.getStringExtra("action"));
        setResult(-1, intent);
        if (isFinishing()) {
            return;
        }
        C0IFT.LJFF("openSDK_LOG.AssistActivity", "--onNewIntent--activity not finished, finish now");
        finish();
    }

    /* JADX WARN: Type inference failed for: r0v66, types: [X.0HNr] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        int intExtra;
        String stringExtra;
        String str;
        boolean z;
        boolean z2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 67108864);
        boolean z3 = true;
        requestWindowFeature(1);
        if (Build.VERSION.SDK_INT == 26 && C459570HtQ.LIZ(this)) {
            try {
                Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
                declaredField.setAccessible(true);
                ((ActivityInfo) declaredField.get(this)).screenOrientation = -1;
                declaredField.setAccessible(false);
                z2 = true;
            } catch (Throwable th) {
                C0IFT.LIZLLL("ActivityFixUtils", "fixOrientation exception", th);
                z2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate fixOrientation when Oreo, result = ");
            sb.append(z2);
            C0IFT.LJFF("ActivityFixUtils", StringBuilderCache.release(sb));
        }
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException unused) {
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (C0H65.LIZ(this)) {
            String callingPackage = getCallingPackage();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("--onCreate-- callPack: ");
            sb2.append(callingPackage);
            C0IFT.LIZJ("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb2));
            finish();
            return;
        }
        this.e = getIntent().getBooleanExtra(C459670Hta.LIZJ, false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("--onCreate-- mRestoreLandscape=");
        sb3.append(this.e);
        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb3));
        if (getIntent() == null) {
            C0IFT.LIZJ("openSDK_LOG.AssistActivity", "-->onCreate--getIntent() returns null");
            finish();
        }
        Intent intent = (Intent) getIntent().getParcelableExtra("openSDK_LOG.AssistActivity.ExtraIntent");
        if (intent == null) {
            intExtra = 0;
        } else {
            intExtra = intent.getIntExtra("key_request_code", 0);
        }
        String str2 = "";
        if (intent == null) {
            stringExtra = "";
        } else {
            stringExtra = intent.getStringExtra("appid");
        }
        this.c = stringExtra;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "h5_share_data");
        if (bundle != null) {
            this.a = bundle.getBoolean("RESTART_FLAG");
            this.b = bundle.getBoolean("RESUME_FLAG", false);
        }
        if (!this.a) {
            if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
                PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("key_extra_pending_intent");
                if (intent != null && pendingIntent != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("--onCreate--activityIntent not null, will start activity, reqcode = ");
                    sb4.append(intExtra);
                    C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb4));
                    try {
                        String queryParameter = intent.getData().getQueryParameter("share_id");
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("com.tencent.tauth.opensdk.SHARE_SUCCESS_AND_STAY_QQ_");
                        sb5.append(queryParameter);
                        IntentFilter intentFilter = new IntentFilter(StringBuilderCache.release(sb5));
                        if (this.d == null) {
                            this.d = new BroadcastReceiver() { // from class: X.0HNr
                                public AsyncContext _async_context;

                                @Override // android.content.BroadcastReceiver
                                public final void onReceive(Context context, Intent intent2) {
                                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                    try {
                                        LIZ(intent2);
                                    } finally {
                                        CallbackContextCarrier.restore(zReplay);
                                    }
                                }

                                public final void LIZ(Intent intent2) {
                                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent2);
                                    LocationManagerLancet.dealWithLocationEnableChanged(intent2);
                                    if (!AppMonitor.INSTANCE.isAppBackground() && intent2 != null && !JatoBoostLancet.ignoreActionList.contains(intent2.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                        PlayerJatoHelper.onReceiverReceive();
                                    }
                                    String str3 = "#";
                                    Intent intent3 = new Intent();
                                    String stringExtra2 = intent2.getStringExtra("key_action");
                                    if (stringExtra2 != null && !stringExtra2.isEmpty()) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("QQStayReceiver action: ");
                                        sb6.append(stringExtra2);
                                        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb6));
                                        intent3.putExtra("key_action", stringExtra2);
                                    } else {
                                        intent3.putExtra("key_action", "action_share");
                                    }
                                    try {
                                        Uri uri = (Uri) intent2.getParcelableExtra("uriData");
                                        String string = uri.toString();
                                        if (!string.contains("#")) {
                                            str3 = "?";
                                        }
                                        for (String str4 : string.substring(string.indexOf(str3) + 1).split("&")) {
                                            String[] strArrSplit = str4.split("=");
                                            intent3.putExtra(strArrSplit[0], strArrSplit[1]);
                                        }
                                        intent3.setData(uri);
                                    } catch (Exception e) {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("QQStayReceiver parse uri error : ");
                                        sb7.append(e.getMessage());
                                        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb7));
                                        intent3.putExtra("result", "error");
                                        intent3.putExtra("response", "parse error.");
                                    }
                                    this.LIZ.setResult(-1, intent3);
                                }
                            };
                        }
                        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this, this.d, intentFilter);
                    } catch (Exception e) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("registerReceiver exception : ");
                        sb6.append(e.getMessage());
                        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb6));
                    }
                    try {
                        IntentSender intentSender = pendingIntent.getIntentSender();
                        if (intent.getBooleanExtra("for_result", true)) {
                            startIntentSenderForResult(intentSender, intExtra, null, 0, 0, 0);
                        } else {
                            startIntentSender(intentSender, null, 0, 0, 0);
                        }
                        LIZ(intent, true);
                        return;
                    } catch (ActivityNotFoundException e2) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("--onCreate--startActivity exception, ActivityNotFoundException : ");
                        sb7.append(e2);
                        C0IFT.LIZJ("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb7));
                        InterfaceC467770IFw interfaceC467770IFwLIZJ = C467720IFr.LIZ().LIZJ(intExtra);
                        if (interfaceC467770IFwLIZJ != null) {
                            interfaceC467770IFwLIZJ.LIZIZ(new C467840IGd(-20, "手Q版本过低，请下载安装最新版手Q", ""));
                        }
                        LIZ(intent, false);
                        return;
                    } catch (Exception e3) {
                        try {
                            String message = e3.getMessage();
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("--onCreate--startActivity exception: ");
                            sb8.append(message);
                            C0IFT.LIZJ("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb8));
                            return;
                        } finally {
                            C0IFT.LIZJ("openSDK_LOG.AssistActivity", "--onCreate--startActException");
                            finish();
                        }
                    }
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("--onCreate--activityIntent or pendingIntent is null. activityIntent is null? ");
                if (intent == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb9.append(z);
                sb9.append(", pendingIntent is null? ");
                if (pendingIntent != null) {
                    z3 = false;
                }
                sb9.append(z3);
                C0IFT.LIZJ("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb9));
                finish();
                return;
            }
            C0IFT.LJIIIIZZ("openSDK_LOG.AssistActivity", "--onCreate--h5 bundle not null, will open browser");
            String string = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("viaShareType");
            String string2 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("callbackAction");
            String string3 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("url");
            String string4 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("openId");
            String string5 = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("appId");
            if ("shareToQQ".equals(string2)) {
                str = "ANDROIDQQ.SHARETOQQ.XX";
                str2 = "10";
            } else if (!"shareToQzone".equals(string2)) {
                str = "";
            } else {
                str = "ANDROIDQQ.SHARETOQZ.XX";
                str2 = "11";
            }
            if (!C467600IFf.LJIIIZ(this, string3)) {
                InterfaceC467770IFw interfaceC467770IFwLIZIZ = C467720IFr.LIZ().LIZIZ(string2);
                if (interfaceC467770IFwLIZIZ != null) {
                    interfaceC467770IFwLIZIZ.LIZIZ(new C467840IGd(-6, "打开浏览器失败!", null));
                }
                C459660HtZ.LIZ().getClass();
                C459660HtZ.LIZLLL(string4, string5, str, str2, ProfileManager.VERSION, string);
                finish();
            } else {
                C459660HtZ.LIZ().getClass();
                C459660HtZ.LIZLLL(string4, string5, str, str2, "0", string);
            }
            getIntent().removeExtra("shareH5");
            return;
        }
        C0IFT.LIZIZ("openSDK_LOG.AssistActivity", "is restart");
    }

    public final void LIZ(Intent intent, boolean z) {
        String str;
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, C459670Hta.LIZLLL);
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
            if (z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.putString("result", str);
            C0IGB.LIZ().LIZLLL(bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra, this.c, intent.getBooleanExtra(C459670Hta.LJ, false));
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

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--onActivityResult--requestCode: ");
        sb.append(i);
        sb.append(" | resultCode: ");
        sb.append(i2);
        sb.append("data = null ? ");
        if (intent == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0IFT.LJFF("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb));
        super.onActivityResult(i, i2, intent);
        if (i != 0) {
            if (C0H65.LIZ(this)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityResult callPack: ");
                sb2.append(getCallingPackage());
                C0IFT.LIZJ("openSDK_LOG.AssistActivity", StringBuilderCache.release(sb2));
            } else {
                if (intent != null) {
                    intent.putExtra("key_action", "action_login");
                }
                if (intent == null) {
                    C0IFT.LJIIIIZZ("openSDK_LOG.AssistActivity", "--setResultData--intent is null, setResult ACTIVITY_CANCEL");
                    setResult(0);
                    if (i == 11101) {
                        C459660HtZ c459660HtZLIZ = C459660HtZ.LIZ();
                        String str = this.c;
                        c459660HtZLIZ.getClass();
                        C459660HtZ.LIZIZ("", str, "2");
                    }
                } else {
                    try {
                        String stringExtra = intent.getStringExtra("key_response");
                        C0IFT.LIZIZ("openSDK_LOG.AssistActivity", "--setResultDataForLogin-- ");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            JSONObject jSONObject = new JSONObject(stringExtra);
                            String strOptString = jSONObject.optString("openid");
                            String strOptString2 = jSONObject.optString("access_token");
                            String strOptString3 = jSONObject.optString("proxy_code");
                            long jOptLong = jSONObject.optLong("proxy_expires_in");
                            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                C0IFT.LJFF("openSDK_LOG.AssistActivity", "--setResultData--openid and token not empty, setResult ACTIVITY_OK");
                                setResult(-1, intent);
                                C459660HtZ c459660HtZLIZ2 = C459660HtZ.LIZ();
                                String str2 = this.c;
                                c459660HtZLIZ2.getClass();
                                C459660HtZ.LIZIZ(strOptString, str2, "0");
                            } else if (!TextUtils.isEmpty(strOptString3) && jOptLong != 0) {
                                C0IFT.LJFF("openSDK_LOG.AssistActivity", "--setResultData--proxy_code and proxy_expires_in are valid");
                                setResult(-1, intent);
                            } else {
                                C0IFT.LJIIIIZZ("openSDK_LOG.AssistActivity", "--setResultData--openid or token is empty, setResult ACTIVITY_CANCEL");
                                setResult(0, intent);
                                C459660HtZ c459660HtZLIZ3 = C459660HtZ.LIZ();
                                String str3 = this.c;
                                c459660HtZLIZ3.getClass();
                                C459660HtZ.LIZIZ("", str3, ProfileManager.VERSION);
                            }
                        } else {
                            C0IFT.LJIIIIZZ("openSDK_LOG.AssistActivity", "--setResultData--response is empty, setResult ACTIVITY_OK");
                            setResult(-1, intent);
                        }
                    } catch (Exception e) {
                        C0IFT.LIZJ("openSDK_LOG.AssistActivity", "--setResultData--parse response failed");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (!this.e) {
                    C0IFT.LJFF("openSDK_LOG.AssistActivity", "onActivityResult finish immediate");
                    finish();
                } else {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "AssistActivity_com_tencent_connect_common_AssistActivity__onActivityResult$___twin___");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0HNs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0IFT.LJFF("openSDK_LOG.AssistActivity", "onActivityResult finish delay");
                            this.a.finish();
                        }
                    }, 200L);
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
