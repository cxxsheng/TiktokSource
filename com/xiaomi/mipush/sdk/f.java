package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.ad;
import com.xiaomi.push.at;
import com.xiaomi.push.av;
import com.xiaomi.push.az;
import com.xiaomi.push.ha;
import com.xiaomi.push.r;
import com.xiaomi.push.service.ah;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f {
    /* renamed from: a, reason: collision with other method in class */
    public static void m1169a(Context context, d dVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iA = a(context, dVar, str);
        if (iA != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ASSEMBLE_PUSH : send token upload, check:");
            sb.append(iA);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            a(context, str);
            v vVarM1173a = g.m1173a(dVar);
            if (vVarM1173a == null) {
                return;
            }
            u.a(context).a((String) null, vVarM1173a, dVar, "upload");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : do not need to send token");
    }

    public static boolean a(ha haVar, d dVar) {
        if (haVar == null || haVar.m1604a() == null || haVar.m1604a().m1571a() == null) {
            return false;
        }
        return (dVar == d.ASSEMBLE_PUSH_FCM ? "FCM" : "").equalsIgnoreCase(haVar.m1604a().m1571a().get("assemble_push_type"));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1167a(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        String strA = a(d.ASSEMBLE_PUSH_HUAWEI);
        String strA2 = a(d.ASSEMBLE_PUSH_FCM);
        if (TextUtils.isEmpty(sharedPreferences.getString(strA, "")) || !TextUtils.isEmpty(sharedPreferences.getString(strA2, ""))) {
            return;
        }
        u.a(context).a(2, strA);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1168a(Context context, d dVar) {
        String strA = a(dVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.xiaomi.push.o.a(KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit().putString(strA, ""));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1171a(Context context, d dVar) {
        if (g.m1174a(dVar) != null) {
            return ah.a(context).a(g.m1174a(dVar).a(), true);
        }
        return false;
    }

    public static void a(String str, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error code = ");
        sb.append(i);
        MiTinyDataClient.upload("hms_push_error", str, 1L, StringBuilderCache.release(sb));
    }

    public static synchronized void a(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.putString("syncingToken", str);
        editorEdit.apply();
    }

    public static synchronized String a(Context context, d dVar, boolean z) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        if (z) {
            String string = sharedPreferences.getString("syncingToken", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String strA = a(dVar);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        return sharedPreferences.getString(strA, "");
    }

    public static void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("pushMsg")) {
            return;
        }
        intent.putExtra(PushMessageHelper.KEY_MESSAGE, a(extras.getString("pushMsg")));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static HashMap<String, String> m1166a(Context context, d dVar) {
        HashMap<String, String> map = new HashMap<>();
        int i = AnonymousClass2.a[dVar.ordinal()];
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        String string = null;
        if (i == 1) {
            try {
                applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
            int i2 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null ? applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getInt(Constants.HUAWEI_HMS_CLIENT_APPID) : -1;
            r.a aVar = new r.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR);
            aVar.a(Constants.PHONE_BRAND, q.HUAWEI.name());
            aVar.a("token", a(context, dVar, true));
            aVar.a(Constants.PACKAGE_NAME, context.getPackageName());
            aVar.a(Constants.APP_ID, Integer.valueOf(i2));
            string = aVar.toString();
        } else if (i == 2) {
            r.a aVar2 = new r.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR);
            aVar2.a(Constants.PHONE_BRAND, q.FCM.name());
            aVar2.a("token", a(context, dVar, false));
            aVar2.a(Constants.PACKAGE_NAME, context.getPackageName());
            int iA = a();
            if (iA != 0) {
                aVar2.a("version", Integer.valueOf(iA));
            } else {
                aVar2.a("version", Integer.valueOf(BuildConfig.VERSION_CODE));
            }
            string = aVar2.toString();
        } else if (i == 3) {
            r.a aVar3 = new r.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR);
            aVar3.a(Constants.PHONE_BRAND, q.OPPO.name());
            aVar3.a("token", a(context, dVar, true));
            aVar3.a(Constants.PACKAGE_NAME, context.getPackageName());
            string = aVar3.toString();
        } else if (i == 4) {
            r.a aVar4 = new r.a(Constants.COLON_SEPARATOR, Constants.WAVE_SEPARATOR);
            aVar4.a(Constants.PHONE_BRAND, q.VIVO.name());
            aVar4.a("token", a(context, dVar, true));
            aVar4.a(Constants.PACKAGE_NAME, context.getPackageName());
            int iA2 = a();
            if (iA2 != 0) {
                aVar4.a("version", Integer.valueOf(iA2));
            }
            string = aVar4.toString();
        }
        map.put(Constants.ASSEMBLE_PUSH_REG_INFO, string);
        return map;
    }

    public static int a() {
        Integer num = (Integer) av.a("com.xiaomi.assemble.control.AssembleConstants", "ASSEMBLE_VERSION_CODE");
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: com.xiaomi.mipush.sdk.f$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.ASSEMBLE_PUSH_HUAWEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FCM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.ASSEMBLE_PUSH_COS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.ASSEMBLE_PUSH_FTOS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void b(Context context) {
        e.a(context).register();
    }

    public static void c(Context context) {
        e.a(context).unregister();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1170a(Context context) {
        if (context == null) {
            return false;
        }
        return at.m1225a(context);
    }

    public static String b(d dVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a(dVar));
        sb.append("_version");
        return StringBuilderCache.release(sb);
    }

    public static String c(d dVar) {
        int i = AnonymousClass2.a[dVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "ftos_push_error";
                }
                return "cos_push_error";
            }
            return "fcm_push_error";
        }
        return "hms_push_error";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1172a(d dVar) {
        if (dVar != d.ASSEMBLE_PUSH_FTOS && dVar != d.ASSEMBLE_PUSH_FCM) {
            return false;
        }
        return true;
    }

    public static String a(d dVar) {
        int i = AnonymousClass2.a[dVar.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "ftos_push_token";
                }
                return "cos_push_token";
            }
            return "fcm_push_token_v2";
        }
        return "hms_push_token";
    }

    public static PushMessageReceiver a(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    if (activityInfo != null && activityInfo.packageName.equals(context.getPackageName())) {
                        return (PushMessageReceiver) com.xiaomi.push.q.a(context, resolveInfo.activityInfo.name).newInstance();
                    }
                }
            }
            return null;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            return null;
        }
    }

    public static MiPushMessage a(String str) {
        MiPushMessage miPushMessage = new MiPushMessage();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(MiPushMessage.KEY_MESSAGE_ID)) {
                    miPushMessage.setMessageId(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_MESSAGE_ID));
                }
                if (jSONObject.has(MiPushMessage.KEY_DESC)) {
                    miPushMessage.setDescription(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_DESC));
                }
                if (jSONObject.has(MiPushMessage.KEY_TITLE)) {
                    miPushMessage.setTitle(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_TITLE));
                }
                if (jSONObject.has(MiPushMessage.KEY_CONTENT)) {
                    miPushMessage.setContent(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_CONTENT));
                }
                if (jSONObject.has(MiPushMessage.KEY_PASS_THROUGH)) {
                    miPushMessage.setPassThrough(JSONObjectProtectorUtils.getInt(jSONObject, MiPushMessage.KEY_PASS_THROUGH));
                }
                if (jSONObject.has(MiPushMessage.KEY_NOTIFY_TYPE)) {
                    miPushMessage.setNotifyType(JSONObjectProtectorUtils.getInt(jSONObject, MiPushMessage.KEY_NOTIFY_TYPE));
                }
                if (jSONObject.has(MiPushMessage.KEY_MESSAGE_TYPE)) {
                    miPushMessage.setMessageType(JSONObjectProtectorUtils.getInt(jSONObject, MiPushMessage.KEY_MESSAGE_TYPE));
                }
                if (jSONObject.has(MiPushMessage.KEY_ALIAS)) {
                    miPushMessage.setAlias(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_ALIAS));
                }
                if (jSONObject.has(MiPushMessage.KEY_TOPIC)) {
                    miPushMessage.setTopic(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_TOPIC));
                }
                if (jSONObject.has(MiPushMessage.KEY_USER_ACCOUNT)) {
                    miPushMessage.setUserAccount(JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_USER_ACCOUNT));
                }
                if (jSONObject.has(MiPushMessage.KEY_NOTIFY_ID)) {
                    miPushMessage.setNotifyId(JSONObjectProtectorUtils.getInt(jSONObject, MiPushMessage.KEY_NOTIFY_ID));
                }
                if (jSONObject.has("category")) {
                    miPushMessage.setCategory(JSONObjectProtectorUtils.getString(jSONObject, "category"));
                }
                if (jSONObject.has(MiPushMessage.KEY_NOTIFIED)) {
                    miPushMessage.setNotified(JSONObjectProtectorUtils.getBoolean(jSONObject, MiPushMessage.KEY_NOTIFIED));
                }
                if (jSONObject.has(MiPushMessage.KEY_EXTRA)) {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, MiPushMessage.KEY_EXTRA);
                    Iterator<String> itKeys = jSONObject2.keys();
                    HashMap map = new HashMap();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, JSONObjectProtectorUtils.getString(jSONObject2, next));
                        }
                    }
                    if (map.size() > 0) {
                        miPushMessage.setExtra(map);
                        return miPushMessage;
                    }
                }
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d(e.toString());
            }
        }
        return miPushMessage;
    }

    public static String a(Context context, d dVar) {
        return a(context, dVar, false);
    }

    public static void b(final Context context, final d dVar, final String str) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.f.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String strSubstring;
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split(Constants.WAVE_SEPARATOR);
                    int length = strArrSplit.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            String str2 = strArrSplit[i];
                            if (!TextUtils.isEmpty(str2) && str2.startsWith("token:")) {
                                strSubstring = str2.substring(str2.indexOf(Constants.COLON_SEPARATOR) + 1);
                                break;
                            }
                            i++;
                        } else {
                            strSubstring = "";
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive correct token");
                        f.d(context, dVar, strSubstring);
                        f.m1167a(context);
                        return;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : receive incorrect token");
                }
            }
        });
    }

    public static byte[] a(Context context, ha haVar, d dVar) {
        if (a(haVar, dVar)) {
            return az.m1236a(a(context, dVar));
        }
        return null;
    }

    public static synchronized void d(Context context, d dVar, String str) {
        String strA = a(dVar);
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.putString(strA, str).putString("last_check_token", b.m1147a(context).m1155c());
        if (m1172a(dVar)) {
            editorEdit.putInt(b(dVar), a());
        }
        editorEdit.putString("syncingToken", "");
        com.xiaomi.push.o.a(editorEdit);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ASSEMBLE_PUSH : update sp file success!  ");
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    public static int a(Context context, d dVar, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        String strA = a(dVar);
        String string = sharedPreferences.getString(strA, "");
        String strM1155c = b.m1147a(context).m1155c();
        String string2 = sharedPreferences.getString("last_check_token", "");
        if (TextUtils.isEmpty(strA)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
            return 0;
        }
        if (TextUtils.isEmpty(string)) {
            return 1;
        }
        if (!string.equals(str)) {
            return 2;
        }
        if (!TextUtils.equals(strM1155c, string2)) {
            return 3;
        }
        if (m1172a(dVar)) {
            if (a() != sharedPreferences.getInt(b(dVar), 0)) {
                return 4;
            }
        }
        return 0;
    }
}
