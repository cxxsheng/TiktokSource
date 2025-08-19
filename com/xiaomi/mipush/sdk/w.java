package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.ad;
import com.xiaomi.push.am;
import com.xiaomi.push.ba;
import com.xiaomi.push.ge;
import com.xiaomi.push.gj;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.hd;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.y;
import java.security.NoSuchAlgorithmException;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class w {
    public static String c(List<String> list) throws NoSuchAlgorithmException {
        String strA = ba.a(d(list));
        if (!TextUtils.isEmpty(strA) && strA.length() > 4) {
            return strA.substring(0, 4).toLowerCase();
        }
        return "";
    }

    public static void a(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        long j = sharedPreferences.getLong("last_sync_info", -1L);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long jA = ah.a(context).a(gj.SyncInfoFrequency.a(), 1209600);
        if (j == -1) {
            sharedPreferences.edit().putLong("last_sync_info", jCurrentTimeMillis).commit();
        } else {
            if (Math.abs(jCurrentTimeMillis - j) <= jA) {
                return;
            }
            a(context, true);
            sharedPreferences.edit().putLong("last_sync_info", jCurrentTimeMillis).commit();
        }
    }

    public static String d(List<String> list) {
        String strRelease = "";
        if (y.a(list)) {
            return "";
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, Collator.getInstance(Locale.CHINA));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!TextUtils.isEmpty(strRelease)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public static void a(final Context context, final boolean z) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.w.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException {
                com.xiaomi.channel.commonutils.logger.b.m1119a("do sync info");
                hd hdVar = new hd(aj.a(), false);
                b bVarM1147a = b.m1147a(context);
                hdVar.c(go.SyncInfo.f630a);
                hdVar.b(bVarM1147a.m1148a());
                hdVar.d(context.getPackageName());
                HashMap map = new HashMap();
                hdVar.f769a = map;
                Context context2 = context;
                com.xiaomi.push.k.a(map, Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m1527a(context2, context2.getPackageName()));
                Map<String, String> map2 = hdVar.f769a;
                Context context3 = context;
                com.xiaomi.push.k.a(map2, Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context3, context3.getPackageName())));
                com.xiaomi.push.k.a(hdVar.f769a, "push_sdk_vn", BuildConfig.VERSION_NAME);
                com.xiaomi.push.k.a(hdVar.f769a, "push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));
                com.xiaomi.push.k.a(hdVar.f769a, "token", bVarM1147a.b());
                if (!com.xiaomi.push.j.m1708d()) {
                    String strA = ba.a(com.xiaomi.push.i.c(context));
                    String strE = com.xiaomi.push.i.e(context);
                    if (!TextUtils.isEmpty(strE)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strA);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(strE);
                        strA = StringBuilderCache.release(sb);
                    }
                    if (!TextUtils.isEmpty(strA)) {
                        com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_IMEI_MD5, strA);
                    }
                }
                am.a(context).a(hdVar.f769a);
                com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_REG_ID, bVarM1147a.m1155c());
                com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_REG_SECRET, bVarM1147a.d());
                com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_ACCEPT_TIME, MiPushClient.getAcceptTime(context).replace(Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                if (z) {
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_ALIASES_MD5, w.c(MiPushClient.getAllAlias(context)));
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_TOPICS_MD5, w.c(MiPushClient.getAllTopic(context)));
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_ACCOUNTS_MD5, w.c(MiPushClient.getAllUserAccount(context)));
                } else {
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_ALIASES, w.d(MiPushClient.getAllAlias(context)));
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_TOPICS, w.d(MiPushClient.getAllTopic(context)));
                    com.xiaomi.push.k.a(hdVar.f769a, Constants.EXTRA_KEY_ACCOUNTS, w.d(MiPushClient.getAllUserAccount(context)));
                }
                u.a(context).a((u) hdVar, ge.Notification, false, (gr) null);
            }
        });
    }

    public static void a(Context context, hd hdVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("need to update local info with: ");
        sb.append(hdVar.m1620a());
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        String str = hdVar.m1620a().get(Constants.EXTRA_KEY_ACCEPT_TIME);
        if (str != null) {
            MiPushClient.removeAcceptTime(context);
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit.length == 2) {
                MiPushClient.addAcceptTime(context, strArrSplit[0], strArrSplit[1]);
                if ("00:00".equals(strArrSplit[0]) && "00:00".equals(strArrSplit[1])) {
                    b.m1147a(context).a(true);
                } else {
                    b.m1147a(context).a(false);
                }
            }
        }
        String str2 = hdVar.m1620a().get(Constants.EXTRA_KEY_ALIASES);
        if (str2 != null) {
            MiPushClient.removeAllAliases(context);
            if (!"".equals(str2)) {
                String[] strArrSplit2 = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                for (String str3 : strArrSplit2) {
                    MiPushClient.addAlias(context, str3);
                }
            }
        }
        String str4 = hdVar.m1620a().get(Constants.EXTRA_KEY_TOPICS);
        if (str4 != null) {
            MiPushClient.removeAllTopics(context);
            if (!"".equals(str4)) {
                String[] strArrSplit3 = str4.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                for (String str5 : strArrSplit3) {
                    MiPushClient.addTopic(context, str5);
                }
            }
        }
        String str6 = hdVar.m1620a().get(Constants.EXTRA_KEY_ACCOUNTS);
        if (str6 != null) {
            MiPushClient.removeAllAccounts(context);
            if (!"".equals(str6)) {
                for (String str7 : str6.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    MiPushClient.addAccount(context, str7);
                }
            }
        }
    }
}
