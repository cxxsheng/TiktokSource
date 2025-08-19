package com.vivo.push.g;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.util.NotifyAdapterUtil;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public final class e extends aa {
    public CallbackRunnable _d_p;

    public static String com_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2119386068);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public e(com.vivo.push.v vVar) {
        super(vVar);
    }

    private void a(UPSNotificationMessage uPSNotificationMessage) {
        com.vivo.push.t.c(new g(this, uPSNotificationMessage));
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) throws URISyntaxException {
        Intent uri;
        String str;
        String strCom_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        InsideNotificationItem insideNotificationItemF = pVar.f();
        if (insideNotificationItemF == null) {
            com.vivo.push.util.t.d("NotifyOpenClientTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage uPSNotificationMessageA = com.vivo.push.util.u.a(insideNotificationItemF);
        boolean zEquals = this.a.getPackageName().equals(pVar.d());
        if (zEquals) {
            NotifyAdapterUtil.cancelNotify(this.a);
            com.vivo.push.b.x xVar = new com.vivo.push.b.x(1030L);
            HashMap<String, String> map = new HashMap<>();
            map.put("type", "2");
            map.put("messageID", String.valueOf(pVar.e()));
            map.put("platform", this.a.getPackageName());
            String strA = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(strA)) {
                map.put("remoteAppId", strA);
            }
            xVar.a(map);
            com.vivo.push.m.a().a(xVar);
            com.vivo.push.util.t.d("NotifyOpenClientTask", "notification is clicked by skip type[" + uPSNotificationMessageA.getSkipType() + "]");
            int skipType = uPSNotificationMessageA.getSkipType();
            if (skipType != 1) {
                if (skipType != 2) {
                    if (skipType != 3) {
                        if (skipType != 4) {
                            com.vivo.push.util.t.a("NotifyOpenClientTask", "illegitmacy skip type error : " + uPSNotificationMessageA.getSkipType());
                            return;
                        }
                        String skipContent = uPSNotificationMessageA.getSkipContent();
                        try {
                            uri = Intent.parseUri(skipContent, 1);
                            str = uri.getPackage();
                        } catch (Exception e) {
                            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : ".concat(String.valueOf(skipContent)), e);
                        }
                        if (!TextUtils.isEmpty(str) && !this.a.getPackageName().equals(str)) {
                            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + uri.getPackage());
                            return;
                        }
                        if (uri.getComponent() == null) {
                            strCom_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName = null;
                        } else {
                            strCom_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName = com_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName(uri.getComponent());
                        }
                        if (!TextUtils.isEmpty(strCom_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName) && !this.a.getPackageName().equals(strCom_vivo_push_g_e_2119386068_android_content_ComponentName_getPackageName)) {
                            com.vivo.push.util.t.a("NotifyOpenClientTask", "open activity component error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + uri.getPackage());
                            return;
                        }
                        uri.setSelector(null);
                        uri.setPackage(this.a.getPackageName());
                        uri.addFlags(335544320);
                        b(uri, uPSNotificationMessageA.getParams());
                        ActivityInfo activityInfoResolveActivityInfo = uri.resolveActivityInfo(this.a.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                        if (activityInfoResolveActivityInfo != null && !activityInfoResolveActivityInfo.exported) {
                            com.vivo.push.util.t.a("NotifyOpenClientTask", "activity is not exported : " + activityInfoResolveActivityInfo.toString());
                            return;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, uri);
                            a(uPSNotificationMessageA);
                            return;
                        }
                    }
                    a(uPSNotificationMessageA);
                    return;
                }
                String skipContent2 = uPSNotificationMessageA.getSkipContent();
                if (!skipContent2.startsWith("http://") && !skipContent2.startsWith("https://")) {
                    com.vivo.push.util.t.a("NotifyOpenClientTask", "url not legal");
                } else {
                    Uri uri2 = Uri.parse(skipContent2);
                    Intent intent = new Intent("android.intent.action.VIEW", uri2);
                    intent.setFlags(268435456);
                    b(intent, uPSNotificationMessageA.getParams());
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
                    } catch (Exception unused) {
                        com.vivo.push.util.t.a("NotifyOpenClientTask", "startActivity error : ".concat(String.valueOf(uri2)));
                    }
                }
                a(uPSNotificationMessageA);
                return;
            }
            ThreadMethodProxy.start(new TransmitThread(new f(this, this.a, uPSNotificationMessageA.getParams())));
            a(uPSNotificationMessageA);
            return;
        }
        com.vivo.push.util.t.a("NotifyOpenClientTask", "notify is " + uPSNotificationMessageA + " ; isMatch is " + zEquals);
    }

    public static /* synthetic */ Intent a(Intent intent, Map map) {
        b(intent, map);
        return intent;
    }

    public static Intent b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }
}
