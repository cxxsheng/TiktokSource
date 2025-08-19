package com.minigame.merge.miniapp.about;

import X.C0JE5;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.JavascriptInterface;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LocaleManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class AboutActivity extends C0JE5 {
    @Override // X.C0JE5
    public final void W3() {
        if (this.g != null && this.k != null) {
            final BdpAppContext bdpAppContext = this.g;
            this.k.addJavascriptInterface(new Object(this, bdpAppContext) { // from class: X.0J94
                public final Activity LIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "mActivity");
                    Intrinsics.checkNotNullParameter(bdpAppContext, "mBdpAppContext");
                    this.LIZ = this;
                }

                @JavascriptInterface
                public final String invoke(String event, String param, int i) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(param, "param");
                    int iHashCode = event.hashCode();
                    if (iHashCode != -1209250120) {
                        if (iHashCode != -1184963420) {
                            if (iHashCode == -45886082 && event.equals("openBrowser") && !TextUtils.isEmpty(param)) {
                                try {
                                    String strOptString = new JSONObject(param).optString("url");
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, new Intent("android.intent.action.VIEW", Uri.parse(strOptString)));
                                        return "";
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.mi.me.m.abo.abo4", "opbro2", "org/json/JSONException", ProfileManager.VERSION);
                                    BdpLogger.e("AboutWebViewJsBridge", "AboutWebViewJsBridge invoke openUrl", e);
                                    return "";
                                }
                            }
                        } else if (event.equals("closeAboutPage")) {
                            this.LIZ.finish();
                            return "";
                        }
                    } else if (event.equals("decodeData")) {
                        try {
                            param = new JSONObject(param).optString("data");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.mi.me.m.abo.abo4", "decd", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("AboutWebViewJsBridge", "decodeData data json format error");
                        }
                        Application hostApplication = HostAppInfoUtil.getHostApplication();
                        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
                        TTCode code = TTCodeHolder.getCode(hostApplication);
                        String strAESDecrypt = SafetyUtil.AESDecrypt(code.i, code.v, param);
                        if (strAESDecrypt == null) {
                            return "";
                        }
                        return strAESDecrypt;
                    }
                    return "";
                }
            }, "ttJSCore");
        }
    }

    @Override // X.C0JE5
    public final void X3() {
        ((TextView) findViewById(R.id.awv)).setText(getString(R.string.__res_0x7f1158f7));
        LocaleManager.getInst().registerLangChangeListener(this);
    }

    @Override // X.AbstractActivityC494880JMd, com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
    public final void onLanguageChange() {
        ((TextView) findViewById(R.id.awv)).setText(getString(R.string.__res_0x7f1158f7));
    }

    @Override // X.C0JE5, X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JE5, X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.abo.abo2", "com_minigame_merge_miniapp_about_AboutActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.abo.abo2", "com_minigame_merge_miniapp_about_AboutActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JE5
    public final String Y3() {
        Uri.Builder builderBuildUpon = Uri.parse("https://minigame.zijieapi.com/micro_game_info/about").buildUpon();
        HashMap map = new HashMap();
        map.put("aid", HostAppInfoUtil.getInstance().getAppId());
        BdpAppContext bdpAppContext = this.g;
        if (bdpAppContext != null) {
            map.put("appid", bdpAppContext.getAppInfo().getAppId());
        }
        map.put("ttcode", TTCodeHolder.getCode(HostAppInfoUtil.getHostApplication()).code);
        map.put("device_id", HostAppInfoUtil.getInstance().getDeviceId());
        map.put(Constants.EXTRA_KEY_APP_VERSION, BdpAppInfoUtil.getInstance().getVersionName());
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderBuildUpon.toString();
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
