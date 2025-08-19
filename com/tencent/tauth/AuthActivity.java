package com.tencent.tauth;

import X.C0IFT;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C467600IFf;
import X.C467720IFr;
import X.C467730IFs;
import X.C467840IGd;
import X.InterfaceC467750IFu;
import X.InterfaceC467770IFw;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tencent.connect.common.AssistActivity;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AuthActivity extends Activity {
    public static int b;
    public final Map<String, InterfaceC467750IFu> a = new HashMap();

    @Override // android.app.Activity
    public final void finish() {
        try {
            super.finish();
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.AuthActivity", "activity finish exception: ", e);
        }
    }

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
            } catch (Throwable unused) {
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused2) {
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Uri data;
        ExportedComposeEntry.onExportedActivityInlet(this);
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException unused) {
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (getIntent() == null) {
            C0IFT.LJIIIIZZ("openSDK_LOG.AuthActivity", "-->onCreate, getIntent() return null");
            finish();
            return;
        }
        try {
            data = getIntent().getData();
        } catch (Exception e) {
            C0IFT.LIZLLL("openSDK_LOG.AuthActivity", "onCreate exception: ", e);
            data = null;
        }
        C0IFT.LJII("openSDK_LOG.AuthActivity", "-->onCreate, uri: " + data);
        ((HashMap) this.a).put("action_common_channel", new InterfaceC467750IFu() { // from class: X.0IFt
            @Override // X.InterfaceC467750IFu
            public final void LIZ(Activity activity, Bundle bundle2) {
                C0IFT.LJFF("openSDK_LOG.AuthActivity", "-->handleActionUri--common channel. ");
                Intent intent = new Intent(activity, (Class<?>) AssistActivity.class);
                intent.putExtras(bundle2);
                intent.putExtra("key_request_code", 10114);
                intent.setFlags(603979776);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent);
                this.LIZ.finish();
            }
        });
        try {
            LIZ(data);
        } catch (Exception e2) {
            C0IFT.LIZLLL("openSDK_LOG.AuthActivity", "onCreate exception: ", e2);
            finish();
        }
    }

    public final void LIZ(Uri uri) {
        String str;
        C0IFT.LJFF("openSDK_LOG.AuthActivity", "-->handleActionUri--start");
        if (uri != null && uri.toString() != null) {
            String string = "";
            if (!uri.toString().equals("")) {
                String string2 = uri.toString();
                Bundle bundleLIZIZ = C467600IFf.LIZIZ(string2.substring(string2.indexOf("#") + 1));
                if (bundleLIZIZ == null) {
                    C0IFT.LJIIIIZZ("openSDK_LOG.AuthActivity", "-->handleActionUri, bundle is null");
                    finish();
                    return;
                }
                String string3 = bundleLIZIZ.getString("action");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("-->handleActionUri, action: ");
                sb.append(string3);
                C0IFT.LJFF("openSDK_LOG.AuthActivity", StringBuilderCache.release(sb));
                if (string3 == null) {
                    finish();
                    return;
                }
                if (!string3.equals("shareToQQ") && !string3.equals("shareToQzone") && !string3.equals("sendToMyComputer") && !string3.equals("shareToTroopBar")) {
                    if (string3.equals("addToQQFavorites")) {
                        Intent intent = getIntent();
                        intent.putExtras(bundleLIZIZ);
                        intent.putExtra("key_action", "action_share");
                        InterfaceC467770IFw interfaceC467770IFwLIZIZ = C467720IFr.LIZ().LIZIZ(string3);
                        if (interfaceC467770IFwLIZIZ != null) {
                            C467720IFr.LIZ().getClass();
                            C0IFT.LJFF("openSDK_LOG.UIListenerManager", "handleDataToListener");
                            String stringExtra = intent.getStringExtra("key_action");
                            if ("action_login".equals(stringExtra)) {
                                int intExtra = intent.getIntExtra("key_error_code", 0);
                                if (intExtra == 0) {
                                    String stringExtra2 = intent.getStringExtra("key_response");
                                    if (stringExtra2 != null) {
                                        try {
                                            interfaceC467770IFwLIZIZ.onComplete(C467600IFf.LJIJI(stringExtra2));
                                        } catch (JSONException e) {
                                            interfaceC467770IFwLIZIZ.LIZIZ(new C467840IGd(-4, "服务器返回数据格式有误!", stringExtra2));
                                            C0IFT.LIZLLL("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, json error", e);
                                        }
                                    } else {
                                        C0IFT.LIZIZ("openSDK_LOG.UIListenerManager", "OpenUi, onActivityResult, onComplete");
                                        interfaceC467770IFwLIZIZ.onComplete(new JSONObject());
                                    }
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("OpenUi, onActivityResult, onError = ");
                                    sb2.append(intExtra);
                                    sb2.append("");
                                    C0IFT.LIZJ("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb2));
                                    interfaceC467770IFwLIZIZ.LIZIZ(new C467840IGd(intExtra, intent.getStringExtra("key_error_msg"), intent.getStringExtra("key_error_detail")));
                                }
                            } else if ("action_share".equals(stringExtra)) {
                                String stringExtra3 = intent.getStringExtra("result");
                                String stringExtra4 = intent.getStringExtra("response");
                                if ("cancel".equals(stringExtra3)) {
                                    interfaceC467770IFwLIZIZ.onCancel();
                                } else if ("error".equals(stringExtra3)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(stringExtra4);
                                    sb3.append("");
                                    interfaceC467770IFwLIZIZ.LIZIZ(new C467840IGd(-6, "unknown error", StringBuilderCache.release(sb3)));
                                } else if ("complete".equals(stringExtra3)) {
                                    try {
                                        if (stringExtra4 == null) {
                                            str = "{\"ret\": 0}";
                                        } else {
                                            str = stringExtra4;
                                        }
                                        interfaceC467770IFwLIZIZ.onComplete(new JSONObject(str));
                                    } catch (JSONException e2) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(stringExtra4);
                                        sb4.append("");
                                        interfaceC467770IFwLIZIZ.LIZIZ(new C467840IGd(-4, "json error", StringBuilderCache.release(sb4)));
                                    }
                                }
                            }
                        }
                        finish();
                        return;
                    }
                    if (string3.equals("sharePrize")) {
                        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(getPackageManager(), getPackageName());
                        try {
                            string = JSONObjectProtectorUtils.getString(C467600IFf.LJIJI(bundleLIZIZ.getString("response")), "activityid");
                        } catch (Exception e3) {
                            C0IFT.LIZLLL("openSDK_LOG.AuthActivity", "sharePrize parseJson has exception.", e3);
                        }
                        if (!TextUtils.isEmpty(string)) {
                            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtra("sharePrize", true);
                            Bundle bundle = new Bundle();
                            bundle.putString("activityid", string);
                            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtras(bundle);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                        finish();
                        return;
                    }
                    if (string3.equals("sdkSetAvatar")) {
                        boolean booleanExtra = getIntent().getBooleanExtra("stay_back_stack", false);
                        Intent intent2 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent2.putExtra("key_request_code", 10108);
                        intent2.putExtra("stay_back_stack", booleanExtra);
                        intent2.putExtras(bundleLIZIZ);
                        intent2.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent2);
                        finish();
                        return;
                    }
                    if ("sdkSetDynamicAvatar".equals(string3)) {
                        boolean booleanExtra2 = getIntent().getBooleanExtra("stay_back_stack", false);
                        Intent intent3 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent3.putExtra("key_request_code", 10110);
                        intent3.putExtra("stay_back_stack", booleanExtra2);
                        intent3.putExtras(bundleLIZIZ);
                        intent3.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent3);
                        finish();
                        return;
                    }
                    if (string3.equals("sdkSetEmotion")) {
                        boolean booleanExtra3 = getIntent().getBooleanExtra("stay_back_stack", false);
                        Intent intent4 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent4.putExtra("key_request_code", 10109);
                        intent4.putExtra("stay_back_stack", booleanExtra3);
                        intent4.putExtras(bundleLIZIZ);
                        intent4.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent4);
                        finish();
                        return;
                    }
                    if (string3.equals("bindGroup")) {
                        C0IFT.LJFF("openSDK_LOG.AuthActivity", "-->handleActionUri--bind group callback.");
                        boolean booleanExtra4 = getIntent().getBooleanExtra("stay_back_stack", false);
                        Intent intent5 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent5.putExtra("key_request_code", 10112);
                        intent5.putExtra("stay_back_stack", booleanExtra4);
                        intent5.putExtras(bundleLIZIZ);
                        intent5.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent5);
                        finish();
                        return;
                    }
                    if (string3.equals("joinGroup")) {
                        C0IFT.LJFF("openSDK_LOG.AuthActivity", "-->handleActionUri--join group callback. ");
                        boolean booleanExtra5 = getIntent().getBooleanExtra("stay_back_stack", false);
                        Intent intent6 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent6.putExtra("key_request_code", 10111);
                        intent6.putExtra("stay_back_stack", booleanExtra5);
                        intent6.putExtras(bundleLIZIZ);
                        intent6.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent6);
                        finish();
                        return;
                    }
                    if ("guildOpen".equals(string3)) {
                        Intent intent7 = new Intent(this, (Class<?>) AssistActivity.class);
                        intent7.putExtras(bundleLIZIZ);
                        intent7.putExtra("key_request_code", 10113);
                        intent7.setFlags(603979776);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent7);
                        finish();
                        return;
                    }
                    InterfaceC467750IFu interfaceC467750IFu = (InterfaceC467750IFu) ((HashMap) this.a).get(string3);
                    if (interfaceC467750IFu != null) {
                        interfaceC467750IFu.LIZ(this, bundleLIZIZ);
                        return;
                    } else {
                        finish();
                        return;
                    }
                }
                if (string3.equals("shareToQzone") && C467730IFs.LJ(this, "com.tencent.mobileqq") != null && C467730IFs.LJIIIIZZ(this, "5.2.0") < 0) {
                    int i = b + 1;
                    b = i;
                    if (i == 2) {
                        b = 0;
                        finish();
                        return;
                    }
                }
                C0IFT.LJFF("openSDK_LOG.AuthActivity", "-->handleActionUri, most share action, start assistactivity");
                Intent intent8 = new Intent(this, (Class<?>) AssistActivity.class);
                intent8.putExtras(bundleLIZIZ);
                intent8.setFlags(603979776);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this, intent8);
                finish();
                return;
            }
        }
        C0IFT.LJIIIIZZ("openSDK_LOG.AuthActivity", "-->handleActionUri, uri invalid");
        finish();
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
