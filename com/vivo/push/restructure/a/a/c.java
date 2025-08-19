package com.vivo.push.restructure.a.a;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.vivo.push.util.aa;
import com.vivo.push.util.ag;
import com.vivo.push.util.t;
import com.vivo.push.util.z;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes43.dex */
public final class c extends a<com.vivo.push.restructure.a.a> {
    public static final List<Integer> b = Arrays.asList(3);

    @Override // com.vivo.push.restructure.a.a.a
    public final /* bridge */ /* synthetic */ int a(com.vivo.push.restructure.a.a aVar) {
        return a2(aVar);
    }

    public static boolean a(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("security_avoid_pull");
            if (!TextUtils.isEmpty(stringExtra)) {
                try {
                    String strA = com.vivo.push.util.a.a(com.vivo.push.restructure.a.a().b()).a(stringExtra);
                    if (!"com.vivo.pushservice".equals(strA)) {
                        t.a("CheckNode", "!decrypt.equals, so decrypt == ".concat(String.valueOf(strA)));
                        return false;
                    }
                    return true;
                } catch (Exception e) {
                    t.a("CheckNode", O.C("checkIntentIsSecurity Exception: ", e.getMessage()));
                    return false;
                }
            }
            t.a("CheckNode", "checkIntentIsSecurityTextUtils.isEmpty");
            return true;
        } catch (Exception unused) {
            t.a("CheckNode", "getStringExtra error");
            return true;
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public static int a2(com.vivo.push.restructure.a.a aVar) {
        try {
        } catch (Exception e) {
            t.a("CheckNode", e);
        }
        if (!com.vivo.push.restructure.a.a().e().l().isAgreePrivacyStatement()) {
            t.d("CheckNode", " checkNeedReportByPrivacyStatement is false  ");
            return 2809;
        }
        Intent intentB = aVar.b();
        String strB = com.vivo.push.sdk.a.a().b();
        if (TextUtils.isEmpty(strB) || !strB.contains("CommandService") || (intentB != null && a(intentB) && a(intentB, aVar))) {
            Context contextB = com.vivo.push.restructure.a.a().b();
            String packageName = contextB.getPackageName();
            String stringExtra = intentB.getStringExtra("command_type");
            if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("reflect_receiver")) {
                int intExtra = intentB.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
                if (intExtra < 0) {
                    intExtra = intentB.getIntExtra("method", -1);
                }
                if (b.contains(Integer.valueOf(intExtra)) && z.c(contextB, packageName) && !z.b(contextB)) {
                    t.a("CheckNode", "METHOD_ON_MESSAGE is not support");
                    return 2803;
                }
                String action = intentB.getAction();
                if (TextUtils.isEmpty(com.vivo.push.restructure.a.a().e().a(contextB, action))) {
                    t.d("CheckNode", O.C(" reflectReceiver error: receiver for: ", action, " not found, package: ", packageName));
                    intentB.setPackage(packageName);
                    contextB.sendBroadcast(intentB);
                    return 2802;
                }
                return 0;
            }
            t.a("CheckNode", "commandTypeStr is not satisfy == ".concat(String.valueOf(stringExtra)));
            return 2801;
        }
        t.a("CheckNode", " !checkIntentIsSecurity(intent)");
        return 2801;
    }

    public c(com.vivo.push.restructure.a.a aVar, i iVar) {
        super("CheckNode", aVar, iVar);
    }

    public static boolean a(Intent intent, com.vivo.push.restructure.a.a aVar) {
        boolean z;
        boolean zK;
        try {
            Context contextB = com.vivo.push.restructure.a.a().b();
            String strB = ag.b(contextB, "com.vivo.pushservice");
            t.d("CheckNode", " 配置的验签参数 = ".concat(String.valueOf(strB)));
            if (!TextUtils.equals(strB, ProfileManager.VERSION)) {
                return true;
            }
            String stringExtra = intent.getStringExtra("security_avoid_pull_rsa");
            String stringExtra2 = intent.getStringExtra("security_avoid_rsa_public_key");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                if (com.vivo.push.f.b.a().a(contextB).a("com.vivo.pushservice".getBytes("UTF-8"), aa.a(stringExtra2), Base64.decode(stringExtra, 2))) {
                    t.d("CheckNode", " RSA验签通过  ");
                    return true;
                }
                StringBuilder sb = new StringBuilder(" 验签参数传入错误 securityContent = ");
                sb.append(stringExtra);
                sb.append(" publickKey= ");
                sb.append(stringExtra2);
                sb.append(" receivedMsg isempty? ");
                if (aVar == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append(" receivedMsg isClickMsg? ");
                if (aVar == null) {
                    zK = false;
                } else {
                    zK = aVar.k();
                }
                sb.append(zK);
                t.c("CheckNode", sb.toString());
                if (aVar != null && aVar.k() && (TextUtils.equals(stringExtra, "com.vivo.pushservice") || TextUtils.equals(stringExtra2, "com.vivo.pushservice"))) {
                    return true;
                }
                t.d("CheckNode", " RSA验签 不通过  ");
                return false;
            }
            t.a("CheckNode", "!decrypt.equals, so securityContent == " + stringExtra + " or publickKey isempty ");
            return false;
        } catch (Exception e) {
            t.a("CheckNode", "checkIntentIsSecurity Exception: " + e.getMessage());
            return true;
        }
    }
}
