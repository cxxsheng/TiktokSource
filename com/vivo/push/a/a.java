package com.vivo.push.a;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.vivo.push.d;
import com.vivo.push.f.b;
import com.vivo.push.i;
import com.vivo.push.util.aa;
import com.vivo.push.util.t;
import com.vivo.push.util.z;
import com.vivo.push.v;
import java.util.List;

/* loaded from: classes43.dex */
public final class a {
    public static void a(Context context, Intent intent) {
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                return;
            } catch (Exception e) {
                t.a("CommandBridge", "start service error", e);
                intent.setComponent(null);
                context.sendBroadcast(intent);
                return;
            }
        }
        t.d("CommandBridge", "enter startService context is null");
        throw new Exception("context is null");
    }

    public static void a(Context context, String str, v vVar) {
        String str2;
        String str3;
        boolean zC = vVar.c();
        if (zC) {
            str2 = "com.vivo.vms.upstageservice";
        } else {
            str2 = "com.vivo.vms.aidlservice";
        }
        i iVarA = i.a(context, str2);
        boolean zA = iVarA.a();
        if (TextUtils.isEmpty(vVar.a())) {
            vVar.a(context.getPackageName());
        }
        if (zA && !"com.vivo.pushservice".equals(context.getPackageName())) {
            d dVar = new d(vVar.a(), str, new Bundle());
            vVar.a(dVar);
            if (iVarA.a(dVar.b())) {
                return;
            }
            t.b("CommandBridge", "send command error by aidl");
            t.c(context, "send command error by aidl");
        }
        Intent intent = new Intent("com.vivo.pushservice.action.METHOD");
        intent.setPackage(str);
        if (zC) {
            str3 = "com.vivo.push.sdk.service.UpstageService";
        } else {
            str3 = "com.vivo.push.sdk.service.PushService";
        }
        intent.setClassName(str, str3);
        vVar.a(intent);
        try {
            a(context, intent);
        } catch (Exception e) {
            t.a("CommandBridge", "CommandBridge startService exception: ", e);
        }
    }

    public static void a(Context context, v vVar, String str) {
        String str2;
        String str3;
        try {
            boolean zD = z.d(context, str);
            if (zD) {
                str2 = "com.vivo.pushservice.action.RECEIVE";
            } else {
                str2 = "com.vivo.pushclient.action.RECEIVE";
            }
            if (!TextUtils.isEmpty(str)) {
                if (zD || a(context, str2, str)) {
                    if (TextUtils.isEmpty(vVar.a())) {
                        vVar.a(context.getPackageName());
                    }
                    Intent intent = new Intent();
                    intent.setFlags(1048576);
                    if (!TextUtils.isEmpty(str2)) {
                        intent.setAction(str2);
                    }
                    intent.setPackage(str);
                    if (!zD) {
                        str3 = "com.vivo.push.sdk.service.CommandClientService";
                    } else {
                        str3 = "com.vivo.push.sdk.service.CommandService";
                    }
                    intent.setClassName(str, str3);
                    vVar.b(intent);
                    intent.putExtra("command_type", "reflect_receiver");
                    intent.putExtra("security_avoid_pull_rsa", b.a().a(context).a("com.vivo.pushservice"));
                    intent.putExtra("security_avoid_rsa_public_key", aa.a(b.a().a(context).a()));
                    a(context, intent);
                    return;
                }
                return;
            }
            t.c(context, "消息接受者包名为空！");
            throw new Exception("消息接受者包名为空！");
        } catch (Exception e) {
            t.a("CommandBridge", "CommandBridge sendCommandToClient exception", e);
        }
    }

    public static boolean a(Context context, String str, String str2) {
        Intent intent = new Intent(str);
        intent.setPackage(str2);
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
            if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
                return true;
            }
            t.b("CommandBridge", O.C("action check error：action>>", str, ";pkgname>>", str2));
            return false;
        } catch (Exception unused) {
            t.b("CommandBridge", "queryBroadcastReceivers error");
            return false;
        }
    }
}
