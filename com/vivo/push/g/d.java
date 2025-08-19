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
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;

/* loaded from: classes43.dex */
public final class d extends aa {
    public CallbackRunnable _d_p;

    public static String com_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2119386067);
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

    public d(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        Intent intent;
        String strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName;
        com.vivo.push.b.p pVar = (com.vivo.push.b.p) vVar;
        if (pVar == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current onNotifyArrivedCommand is null");
            return;
        }
        InsideNotificationItem insideNotificationItemF = pVar.f();
        if (insideNotificationItemF == null) {
            com.vivo.push.util.t.d("NotifyInnerClientTask", "current notification item is null");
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
            com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip type[" + uPSNotificationMessageA.getSkipType() + "]");
            com.vivo.push.util.t.d("NotifyInnerClientTask", "notification is clicked by skip content[" + uPSNotificationMessageA.getSkipContent() + "]");
            try {
                if (uPSNotificationMessageA.getSkipType() == 2) {
                    String skipContent = uPSNotificationMessageA.getSkipContent();
                    if (!TextUtils.isEmpty(skipContent)) {
                        String lowerCase = skipContent.toLowerCase();
                        if (lowerCase.startsWith("http://") || lowerCase.startsWith("https://")) {
                            intent = new Intent("android.intent.action.VIEW", Uri.parse(skipContent));
                            intent.setFlags(268435456);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    intent = new Intent(pVar.g());
                    if (!TextUtils.isEmpty(pVar.h()) && !TextUtils.isEmpty(pVar.i())) {
                        intent.setComponent(new ComponentName(pVar.h(), pVar.i()));
                    }
                    if (intent.getComponent() == null) {
                        strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName = null;
                    } else {
                        strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName = com_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName(intent.getComponent());
                    }
                    if (!TextUtils.isEmpty(strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName) && !this.a.getPackageName().equals(strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName)) {
                        com.vivo.push.util.t.a("NotifyInnerClientTask", "inner activity component error : local pkgName is " + this.a.getPackageName() + "; but remote pkgName is " + strCom_vivo_push_g_d_2119386067_android_content_ComponentName_getPackageName);
                        return;
                    }
                    if (pVar.j() != null) {
                        intent.setData(pVar.j());
                    }
                    intent.setSelector(null);
                    intent.setPackage(this.a.getPackageName());
                    intent.addFlags(335544320);
                    ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(this.a.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                    if (activityInfoResolveActivityInfo != null && !activityInfoResolveActivityInfo.exported) {
                        com.vivo.push.util.t.d("NotifyInnerClientTask", "activity is not exported : " + activityInfoResolveActivityInfo.toString());
                    }
                }
                intent.putExtras(pVar.k());
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
                return;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        com.vivo.push.util.t.a("NotifyInnerClientTask", "notify is " + uPSNotificationMessageA + " ; isMatch is " + zEquals);
    }
}
