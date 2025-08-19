package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.clientreport.manager.ClientReportClient;
import com.xiaomi.mipush.sdk.MiTinyDataClient;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.ad;
import com.xiaomi.push.am;
import com.xiaomi.push.at;
import com.xiaomi.push.ba;
import com.xiaomi.push.cw;
import com.xiaomi.push.df;
import com.xiaomi.push.dg;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.dr;
import com.xiaomi.push.ec;
import com.xiaomi.push.ge;
import com.xiaomi.push.gi;
import com.xiaomi.push.gj;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.gs;
import com.xiaomi.push.gy;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import com.xiaomi.push.hi;
import com.xiaomi.push.hk;
import com.xiaomi.push.hm;
import com.xiaomi.push.service.ah;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.receivers.NetworkStatusReceiver;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes3.dex */
public abstract class MiPushClient {
    public static final String COMMAND_REGISTER = "register";
    public static final String COMMAND_SET_ACCEPT_TIME = "accept-time";
    public static final String COMMAND_SET_ACCOUNT = "set-account";
    public static final String COMMAND_SET_ALIAS = "set-alias";
    public static final String COMMAND_SUBSCRIBE_TOPIC = "subscribe-topic";
    public static final String COMMAND_UNREGISTER = "unregister";
    public static final String COMMAND_UNSET_ACCOUNT = "unset-account";
    public static final String COMMAND_UNSET_ALIAS = "unset-alias";
    public static final String COMMAND_UNSUBSCRIBE_TOPIC = "unsubscibe-topic";
    public static final String PREF_EXTRA = "mipush_extra";
    public static Context sContext;
    public static long sCurMsgId = System.currentTimeMillis();

    public interface ICallbackResult<R> {
        void onResult(R r);
    }

    public interface UPSRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public interface UPSTurnCallBack extends ICallbackResult<CodeResult> {
    }

    public interface UPSUnRegisterCallBack extends ICallbackResult<TokenResult> {
    }

    public static void syncAssembleCOSPushToken(Context context) {
    }

    public static void syncAssembleFTOSPushToken(Context context) {
    }

    public static void syncAssemblePushToken(Context context) {
    }

    public static class CodeResult {
        public long resultCode = -1;

        public long getResultCode() {
            return this.resultCode;
        }

        public void setResultCode(long j) {
            this.resultCode = j;
        }
    }

    public static abstract class MiPushClientCallback {
        public String category;

        public void onCommandResult(String str, long j, String str2, List<String> list) {
        }

        public void onInitializeResult(long j, String str, String str2) {
        }

        public void onReceiveMessage(MiPushMessage miPushMessage) {
        }

        public void onReceiveMessage(String str, String str2, String str3, boolean z) {
        }

        public void onSubscribeResult(long j, String str, String str2) {
        }

        public void onUnsubscribeResult(long j, String str, String str2) {
        }

        public String getCategory() {
            return this.category;
        }

        public void setCategory(String str) {
            this.category = str;
        }
    }

    public static class TokenResult {
        public long resultCode = -1;
        public String token;

        public long getResultCode() {
            return this.resultCode;
        }

        public String getToken() {
            return this.token;
        }

        public void setResultCode(long j) {
            this.resultCode = j;
        }

        public void setToken(String str) {
            this.token = str;
        }
    }

    public static boolean getDefaultSwitch() {
        return com.xiaomi.push.j.m1706b();
    }

    public static void updateImeiOrOaid() {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!com.xiaomi.push.j.m1708d()) {
                    if (com.xiaomi.push.i.c(MiPushClient.sContext) != null || am.a(MiPushClient.sContext).mo1211a()) {
                        hd hdVar = new hd();
                        hdVar.b(b.m1147a(MiPushClient.sContext).m1148a());
                        hdVar.c(go.ClientInfoUpdate.f630a);
                        hdVar.a(aj.a());
                        hdVar.a(new HashMap());
                        String strC = com.xiaomi.push.i.c(MiPushClient.sContext);
                        String strRelease = "";
                        if (!TextUtils.isEmpty(strC)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("");
                            sb.append(ba.a(strC));
                            strRelease = StringBuilderCache.release(sb);
                        }
                        String strE = com.xiaomi.push.i.e(MiPushClient.sContext);
                        if (!TextUtils.isEmpty(strRelease) && !TextUtils.isEmpty(strE)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb2.append(strE);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        if (!TextUtils.isEmpty(strRelease)) {
                            hdVar.m1620a().put(Constants.EXTRA_KEY_IMEI_MD5, strRelease);
                        }
                        am.a(MiPushClient.sContext).a(hdVar.m1620a());
                        int iA = com.xiaomi.push.i.a();
                        if (iA >= 0) {
                            hdVar.m1620a().put("space_id", Integer.toString(iA));
                        }
                        u.a(MiPushClient.sContext).a((u) hdVar, ge.Notification, false, (gr) null);
                    }
                }
            }
        }));
    }

    public static void scheduleOcVersionCheckJob() {
        ad.a(sContext).a(new o(sContext), ah.a(sContext).a(gj.OcVersionCheckFrequency.a(), 86400), 5);
    }

    public static void registerCrashHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
    }

    public static void clearLocalNotificationType(Context context) {
        u.a(context).f();
    }

    public static void removeWindow(Context context) {
        u.a(context).m1199e();
    }

    public static void disablePush(Context context) {
        u.a(context).a(true);
    }

    public static void enablePush(Context context) {
        u.a(context).a(false);
    }

    public static String getAcceptTime(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getString(Constants.EXTRA_KEY_ACCEPT_TIME, "00:00-23:59");
    }

    public static boolean getOpenFCMPush(Context context) {
        checkNotNull(context, "context");
        return e.a(context).b(d.ASSEMBLE_PUSH_FCM);
    }

    public static boolean getOpenHmsPush(Context context) {
        checkNotNull(context, "context");
        return e.a(context).b(d.ASSEMBLE_PUSH_HUAWEI);
    }

    public static boolean getOpenOPPOPush(Context context) {
        checkNotNull(context, "context");
        return e.a(context).b(d.ASSEMBLE_PUSH_COS);
    }

    public static boolean getOpenVIVOPush(Context context) {
        return e.a(context).b(d.ASSEMBLE_PUSH_FTOS);
    }

    public static boolean shouldUseMIUIPush(Context context) {
        return u.a(context).m1193a();
    }

    public static void syncAssembleFCMPushToken(Context context) {
        u.a(context).a((String) null, v.UPLOAD_FCM_TOKEN, d.ASSEMBLE_PUSH_FCM, "");
    }

    public static void addPullNotificationTime(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.putLong("last_pull_notification", System.currentTimeMillis());
        com.xiaomi.push.o.a(editorEdit);
    }

    public static void addRegRequestTime(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.putLong("last_reg_request", System.currentTimeMillis());
        com.xiaomi.push.o.a(editorEdit);
    }

    public static void clearExtras(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }

    public static void clearNotification(Context context) {
        u.a(context).a(-1);
    }

    public static String getAppRegion(Context context) {
        if (b.m1147a(context).m1156c()) {
            return b.m1147a(context).f();
        }
        return null;
    }

    public static String getRegId(Context context) {
        if (b.m1147a(context).m1156c()) {
            return b.m1147a(context).m1155c();
        }
        return null;
    }

    public static synchronized void removeAcceptTime(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        com.xiaomi.push.o.a(editorEdit);
    }

    public static synchronized void removeAllAccounts(Context context) {
        Iterator<String> it = getAllUserAccount(context).iterator();
        while (it.hasNext()) {
            removeAccount(context, it.next());
        }
    }

    public static synchronized void removeAllAliases(Context context) {
        Iterator<String> it = getAllAlias(context).iterator();
        while (it.hasNext()) {
            removeAlias(context, it.next());
        }
    }

    public static synchronized void removeAllTopics(Context context) {
        Iterator<String> it = getAllTopic(context).iterator();
        while (it.hasNext()) {
            removeTopic(context, it.next());
        }
    }

    public static boolean shouldSendRegRequest(Context context) {
        if (Math.abs(System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getLong("last_reg_request", -1L)) <= 5000) {
            return false;
        }
        return true;
    }

    public static List<String> getAllAlias(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("alias_")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllTopic(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("topic_") && !str.contains("**ALL**")) {
                arrayList.add(str.substring(6));
            }
        }
        return arrayList;
    }

    public static List<String> getAllUserAccount(Context context) {
        ArrayList arrayList = new ArrayList();
        for (String str : KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getAll().keySet()) {
            if (str.startsWith("account_")) {
                arrayList.add(str.substring(8));
            }
        }
        return arrayList;
    }

    public static void initEventPerfLogic(final Context context) {
        dr.a(new dr.a() { // from class: com.xiaomi.mipush.sdk.MiPushClient.5
            @Override // com.xiaomi.push.dr.a
            public void uploader(Context context2, gi giVar) {
                MiTinyDataClient.upload(context2, giVar);
            }
        });
        Config configA = dr.a(context);
        com.xiaomi.clientreport.manager.a.a(context).a(BuildConfig.VERSION_NAME);
        ClientReportClient.init(context, configA, new dp(context), new dq(context));
        a.a(context);
        k.a(context, configA);
        ah.a(context).a(new ah.a(100, "perf event job update") { // from class: com.xiaomi.mipush.sdk.MiPushClient.6
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.service.ah.a
            public void onCallback() {
                dr.m1432a(context);
            }
        });
    }

    public static void registerNetworkReceiver(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            com.xiaomi.push.l.a(context.getApplicationContext(), new NetworkStatusReceiver(null), intentFilter, 2);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dynamic register network status receiver failed:");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
        at.m1220a(sContext);
    }

    public static void scheduleDataCollectionJobs(Context context) {
        if (ah.a(sContext).a(gj.DataCollectionSwitch.a(), getDefaultSwitch())) {
            df.a().a(new i(context));
            ad.a(sContext).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    dg.a(MiPushClient.sContext);
                }
            }, 10);
        }
    }

    public static boolean shouldPullNotification(Context context) {
        if (Math.abs(System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getLong("last_pull_notification", -1L)) <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return false;
        }
        return true;
    }

    public static void unregisterPush(Context context) {
        f.c(context);
        ah.a(context).a();
        if (!b.m1147a(context).m1154b()) {
            return;
        }
        hk hkVar = new hk();
        hkVar.a(aj.a());
        hkVar.b(b.m1147a(context).m1148a());
        hkVar.c(b.m1147a(context).m1155c());
        hkVar.e(b.m1147a(context).b());
        hkVar.d(context.getPackageName());
        u.a(context).a(hkVar);
        PushMessageHandler.a();
        PushMessageHandler.b();
        b.m1147a(context).m1153b();
        clearLocalNotificationType(context);
        clearNotification(context);
        clearExtras(context);
    }

    public static void clearExtrasForInitialize(Context context) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        for (String str : getAllAlias(context)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alias_");
            sb.append(str);
            editorEdit.remove(StringBuilderCache.release(sb));
        }
        for (String str2 : getAllUserAccount(context)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("account_");
            sb2.append(str2);
            editorEdit.remove(StringBuilderCache.release(sb2));
        }
        for (String str3 : getAllTopic(context)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("topic_");
            sb3.append(str3);
            editorEdit.remove(StringBuilderCache.release(sb3));
        }
        editorEdit.remove(Constants.EXTRA_KEY_ACCEPT_TIME);
        editorEdit.commit();
    }

    public static void operateSyncAction(Context context) {
        if ("syncing".equals(p.a(sContext).a(v.DISABLE_PUSH))) {
            disablePush(sContext);
        }
        if ("syncing".equals(p.a(sContext).a(v.ENABLE_PUSH))) {
            enablePush(sContext);
        }
        p pVarA = p.a(sContext);
        v vVar = v.UPLOAD_HUAWEI_TOKEN;
        if ("syncing".equals(pVarA.a(vVar))) {
            u.a(sContext).a((String) null, vVar, d.ASSEMBLE_PUSH_HUAWEI, "init");
        }
        if ("syncing".equals(p.a(sContext).a(v.UPLOAD_FCM_TOKEN))) {
            syncAssembleFCMPushToken(sContext);
        }
        p pVarA2 = p.a(sContext);
        v vVar2 = v.UPLOAD_COS_TOKEN;
        if ("syncing".equals(pVarA2.a(vVar2))) {
            u.a(sContext).a((String) null, vVar2, d.ASSEMBLE_PUSH_COS, "init");
        }
        p pVarA3 = p.a(sContext);
        v vVar3 = v.UPLOAD_FTOS_TOKEN;
        if ("syncing".equals(pVarA3.a(vVar3))) {
            u.a(context).a((String) null, vVar3, d.ASSEMBLE_PUSH_FTOS, "init");
        }
    }

    public static void clearNotification(Context context, int i) {
        u.a(context).a(i);
    }

    public static void reportMessageClicked(Context context, String str) {
        reportMessageClicked(context, str, null, null);
    }

    public static void setLocalNotificationType(Context context, int i) {
        u.a(context).b(i);
    }

    public static void awakeApps(final Context context, final String[] strArr) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
                try {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str) && (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 4)) != null) {
                            MiPushClient.awakePushServiceByPackageInfo(context, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                        }
                    }
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.a(th);
                }
            }
        });
    }

    public static void pausePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 0, 0, str);
    }

    public static void resumePush(Context context, String str) {
        setAcceptTime(context, 0, 0, 23, 59, str);
    }

    public static long accountSetTime(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_");
        sb.append(str);
        return sharedPreferences.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static long aliasSetTime(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alias_");
        sb.append(str);
        return sharedPreferences.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static void checkNotNull(Object obj, String str) {
        if (obj != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append(str);
        sb.append(" is not nullable");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static long topicSubscribedTime(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topic_");
        sb.append(str);
        return sharedPreferences.getLong(StringBuilderCache.release(sb), -1L);
    }

    public static void turnOffPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        disablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void turnOnPush(Context context, UPSTurnCallBack uPSTurnCallBack) {
        enablePush(context);
        if (uPSTurnCallBack != null) {
            CodeResult codeResult = new CodeResult();
            codeResult.setResultCode(0L);
            codeResult.getResultCode();
            uPSTurnCallBack.onResult(codeResult);
        }
    }

    public static void unRegisterToken(Context context, UPSUnRegisterCallBack uPSUnRegisterCallBack) {
        unregisterPush(context);
        if (uPSUnRegisterCallBack != null) {
            TokenResult tokenResult = new TokenResult();
            tokenResult.setToken(null);
            tokenResult.getToken();
            tokenResult.setResultCode(0L);
            tokenResult.getResultCode();
            uPSUnRegisterCallBack.onResult(tokenResult);
        }
    }

    public static synchronized void addAccount(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_");
        sb.append(str);
        editorEdit.putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).commit();
    }

    public static synchronized void addAlias(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alias_");
        sb.append(str);
        editorEdit.putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).commit();
    }

    public static synchronized void addTopic(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topic_");
        sb.append(str);
        editorEdit.putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).commit();
    }

    public static synchronized void removeAccount(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("account_");
        sb.append(str);
        editorEdit.remove(StringBuilderCache.release(sb)).commit();
    }

    public static synchronized void removeAlias(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alias_");
        sb.append(str);
        editorEdit.remove(StringBuilderCache.release(sb)).commit();
    }

    public static synchronized void removeTopic(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topic_");
        sb.append(str);
        editorEdit.remove(StringBuilderCache.release(sb)).commit();
    }

    public static void awakePushServiceByPackageInfo(Context context, PackageInfo packageInfo) {
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.exported && serviceInfo.enabled && "com.xiaomi.mipush.sdk.PushMessageHandler".equals(serviceInfo.name) && !context.getPackageName().equals(serviceInfo.packageName)) {
                    try {
                        Thread.sleep(((long) ((Math.random() * 2.0d) + 1.0d)) * 1000);
                        Intent intent = new Intent();
                        intent.setClassName(serviceInfo.packageName, serviceInfo.name);
                        intent.setAction("com.xiaomi.mipush.sdk.WAKEUP");
                        intent.putExtra("waker_pkgname", context.getPackageName());
                        PushMessageHandler.a(context, intent);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
            }
        }
    }

    public static void reportAppRunInBackground(Context context, boolean z) {
        go goVar;
        if (!b.m1147a(context).m1154b()) {
            return;
        }
        if (z) {
            goVar = go.APP_SLEEP;
        } else {
            goVar = go.APP_WAKEUP;
        }
        hd hdVar = new hd();
        hdVar.b(b.m1147a(context).m1148a());
        hdVar.c(goVar.f630a);
        hdVar.d(context.getPackageName());
        hdVar.a(aj.a());
        hdVar.a(false);
        u.a(context).a((u) hdVar, ge.Notification, false, (gr) null, false);
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        gr grVar = new gr();
        grVar.a(miPushMessage.getMessageId());
        grVar.b(miPushMessage.getTopic());
        grVar.d(miPushMessage.getDescription());
        grVar.c(miPushMessage.getTitle());
        grVar.c(miPushMessage.getNotifyId());
        grVar.a(miPushMessage.getNotifyType());
        grVar.b(miPushMessage.getPassThrough());
        grVar.a(miPushMessage.getExtra());
        reportMessageClicked(context, miPushMessage.getMessageId(), grVar, null);
    }

    public static void reInitialize(Context context, gs gsVar) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("re-register reason: ");
        sb.append(gsVar);
        com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
        String strA = ba.a(6);
        String strM1148a = b.m1147a(context).m1148a();
        String strB = b.m1147a(context).b();
        b.m1147a(context).m1149a();
        clearExtrasForInitialize(context);
        clearNotification(context);
        b.m1147a(context).a(Constants.a());
        b.m1147a(context).a(strM1148a, strB, strA);
        he heVar = new he();
        heVar.a(aj.b());
        heVar.b(strM1148a);
        heVar.e(strB);
        heVar.f(strA);
        heVar.d(context.getPackageName());
        heVar.c(com.xiaomi.push.g.m1527a(context, context.getPackageName()));
        heVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        heVar.h(BuildConfig.VERSION_NAME);
        heVar.a(BuildConfig.VERSION_CODE);
        heVar.a(gsVar);
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            heVar.c(iA);
        }
        u.a(context).a(heVar, false);
    }

    public static void unsetAlias(Context context, String str, String str2) {
        setCommand(context, ec.COMMAND_UNSET_ALIAS.f457a, str, str2);
    }

    public static void unsetUserAccount(Context context, String str, String str2) {
        setCommand(context, ec.COMMAND_UNSET_ACCOUNT.f457a, str, str2);
    }

    public static void clearNotification(Context context, String str, String str2) {
        u.a(context).a(str, str2);
    }

    public static void registerPush(Context context, String str, String str2) {
        registerPush(context, str, str2, new PushConfiguration());
    }

    public static void setAlias(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setCommand(context, ec.COMMAND_SET_ALIAS.f457a, str, str2);
        }
    }

    public static void setUserAccount(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            setCommand(context, ec.COMMAND_SET_ACCOUNT.f457a, str, str2);
        }
    }

    public static boolean acceptTimeSet(Context context, String str, String str2) {
        String acceptTime = getAcceptTime(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str2);
        return TextUtils.equals(acceptTime, StringBuilderCache.release(sb));
    }

    public static synchronized void addAcceptTime(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str2);
        editorEdit.putString(Constants.EXTRA_KEY_ACCEPT_TIME, StringBuilderCache.release(sb));
        com.xiaomi.push.o.a(editorEdit);
    }

    public static void unsubscribe(Context context, String str, String str2) {
        if (!b.m1147a(context).m1154b()) {
            return;
        }
        if (topicSubscribedTime(context, str) < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Don't cancel subscribe for ");
            sb.append(ba.a(str, 3));
            sb.append(" is unsubscribed");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        hm hmVar = new hm();
        String strA = aj.a();
        hmVar.a(strA);
        hmVar.b(b.m1147a(context).m1148a());
        hmVar.c(str);
        hmVar.d(context.getPackageName());
        hmVar.e(str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cmd:");
        sb2.append(ec.COMMAND_UNSUBSCRIBE_TOPIC);
        sb2.append(", ");
        sb2.append(strA);
        com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb2));
        u.a(context).a((u) hmVar, ge.UnSubscription, (gr) null);
    }

    public static void subscribe(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(b.m1147a(context).m1148a()) && !TextUtils.isEmpty(str)) {
            if (Math.abs(System.currentTimeMillis() - topicSubscribedTime(context, str)) > 86400000) {
                hi hiVar = new hi();
                String strA = aj.a();
                hiVar.a(strA);
                hiVar.b(b.m1147a(context).m1148a());
                hiVar.c(str);
                hiVar.d(context.getPackageName());
                hiVar.e(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cmd:");
                sb.append(ec.COMMAND_SUBSCRIBE_TOPIC);
                sb.append(", ");
                sb.append(strA);
                com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
                u.a(context).a((u) hiVar, ge.Subscription, (gr) null);
                return;
            }
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str2, 0L, null, str);
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ec.COMMAND_SUBSCRIBE_TOPIC.f457a, arrayList, 0L, null, null, null));
        }
    }

    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback) {
        initialize(context, str, str2, miPushClientCallback, null, null);
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        registerPush(context, str, str2, new PushConfiguration(), str3, null);
    }

    public static void registerPush(Context context, String str, String str2, PushConfiguration pushConfiguration) {
        registerPush(context, str, str2, pushConfiguration, null, null);
    }

    public static void reportMessageClicked(Context context, String str, gr grVar, String str2) {
        hd hdVar = new hd();
        if (TextUtils.isEmpty(str2)) {
            if (b.m1147a(context).m1154b()) {
                hdVar.b(b.m1147a(context).m1148a());
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
                return;
            }
        } else {
            hdVar.b(str2);
        }
        hdVar.c("bar:click");
        hdVar.a(str);
        hdVar.a(false);
        u.a(context).a((u) hdVar, ge.Notification, false, grVar);
    }

    public static void setCommand(Context context, String str, ArrayList<String> arrayList, String str2) {
        if (TextUtils.isEmpty(b.m1147a(context).m1148a())) {
            return;
        }
        gy gyVar = new gy();
        String strA = aj.a();
        gyVar.a(strA);
        gyVar.b(b.m1147a(context).m1148a());
        gyVar.c(str);
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            gyVar.m1595a(it.next());
        }
        gyVar.e(str2);
        gyVar.d(context.getPackageName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cmd:");
        sb.append(str);
        sb.append(", ");
        sb.append(strA);
        com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
        u.a(context).a((u) gyVar, ge.Command, (gr) null);
    }

    public static void setCommand(Context context, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
        }
        ec ecVar = ec.COMMAND_SET_ALIAS;
        if (ecVar.f457a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - aliasSetTime(context, str2)) < 86400000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
                return;
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ecVar.f457a, arrayList, 0L, null, str3, null));
                return;
            }
        }
        if (ec.COMMAND_UNSET_ALIAS.f457a.equalsIgnoreCase(str) && aliasSetTime(context, str2) < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Don't cancel alias for ");
            sb.append(ba.a(arrayList.toString(), 3));
            sb.append(" is unseted");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        ec ecVar2 = ec.COMMAND_SET_ACCOUNT;
        if (ecVar2.f457a.equalsIgnoreCase(str) && Math.abs(System.currentTimeMillis() - accountSetTime(context, str2)) < 3600000) {
            if (1 == PushMessageHelper.getPushMode(context)) {
                PushMessageHandler.a(context, str3, str, 0L, null, arrayList);
                return;
            } else {
                PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ecVar2.f457a, arrayList, 0L, null, str3, null));
                return;
            }
        }
        if (ec.COMMAND_UNSET_ACCOUNT.f457a.equalsIgnoreCase(str) && accountSetTime(context, str2) < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Don't cancel account for ");
            sb2.append(ba.a(arrayList.toString(), 3));
            sb2.append(" is unseted");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            return;
        }
        setCommand(context, str, (ArrayList<String>) arrayList, str3);
    }

    public static void registerToken(Context context, String str, String str2, String str3, UPSRegisterCallBack uPSRegisterCallBack) {
        registerPush(context, str, str2, new PushConfiguration(), null, uPSRegisterCallBack);
    }

    public static void reportIgnoreRegMessageClicked(Context context, String str, gr grVar, String str2, String str3) {
        hd hdVar = new hd();
        if (TextUtils.isEmpty(str3)) {
            com.xiaomi.channel.commonutils.logger.b.d("do not report clicked message");
            return;
        }
        hdVar.b(str3);
        hdVar.c("bar:click");
        hdVar.a(str);
        hdVar.a(false);
        u.a(context).a(hdVar, ge.Notification, false, true, grVar, true, str2, str3);
    }

    public static void registerPush(Context context, final String str, final String str2, PushConfiguration pushConfiguration, final String str3, final ICallbackResult iCallbackResult) {
        checkNotNull(context, "context");
        checkNotNull(str, "appID");
        checkNotNull(str2, "appToken");
        Context applicationContext = context.getApplicationContext();
        sContext = applicationContext;
        if (applicationContext == null) {
            sContext = context;
        }
        Context context2 = sContext;
        com.xiaomi.push.q.a(context2);
        if (!NetworkStatusReceiver.a()) {
            registerNetworkReceiver(sContext);
        }
        e.a(sContext).a(pushConfiguration);
        ad.a(context2).a(new Runnable() { // from class: com.xiaomi.mipush.sdk.MiPushClient.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MiPushClient.initialize(MiPushClient.sContext, str, str2, null, str3, iCallbackResult);
            }
        });
    }

    public static void setAcceptTime(Context context, int i, int i2, int i3, int i4, String str) {
        if (i >= 0 && i < 24 && i3 >= 0 && i3 < 24 && i2 >= 0 && i2 < 60 && i4 >= 0 && i4 < 60) {
            long rawOffset = ((TimeZone.getTimeZone("GMT+08").getRawOffset() - TimeZone.getDefault().getRawOffset()) / 1000) / 60;
            long j = ((((i * 60) + i2) + rawOffset) + 1440) % 1440;
            long j2 = ((((i3 * 60) + i4) + rawOffset) + 1440) % 1440;
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
            arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i), Integer.valueOf(i2)));
            arrayList2.add(String.format("%1$02d:%2$02d", Integer.valueOf(i3), Integer.valueOf(i4)));
            if (acceptTimeSet(context, (String) arrayList.get(0), (String) arrayList.get(1))) {
                if (1 == PushMessageHelper.getPushMode(context)) {
                    PushMessageHandler.a(context, str, ec.COMMAND_SET_ACCEPT_TIME.f457a, 0L, null, arrayList2);
                    return;
                } else {
                    PushMessageHelper.sendCommandMessageBroadcast(context, PushMessageHelper.generateCommandMessage(ec.COMMAND_SET_ACCEPT_TIME.f457a, arrayList2, 0L, null, null, null));
                    return;
                }
            }
            setCommand(context, ec.COMMAND_SET_ACCEPT_TIME.f457a, (ArrayList<String>) arrayList, str);
            return;
        }
        throw new IllegalArgumentException("the input parameter is not valid.");
    }

    public static void initialize(Context context, String str, String str2, MiPushClientCallback miPushClientCallback, String str3, ICallbackResult iCallbackResult) {
        boolean z;
        try {
            com.xiaomi.channel.commonutils.logger.b.a(context.getApplicationContext());
            com.xiaomi.channel.commonutils.logger.b.e("sdk_version = 5_9_6-C");
            am.a(context).a();
            cw.a(context);
            if (miPushClientCallback != null) {
                PushMessageHandler.a(miPushClientCallback);
            }
            if (iCallbackResult != null) {
                PushMessageHandler.a(iCallbackResult);
            }
            if (com.xiaomi.push.q.m1715a(sContext)) {
                m.a(sContext);
            }
            if (b.m1147a(sContext).a() == Constants.a()) {
                z = false;
                if (!shouldSendRegRequest(sContext)) {
                    u.a(sContext).m1190a();
                    com.xiaomi.channel.commonutils.logger.b.m1119a("Could not send  register message within 5s repeatly .");
                    return;
                }
            } else {
                z = true;
            }
            if (z || !b.m1147a(sContext).a(str, str2) || b.m1147a(sContext).m1159f()) {
                String strA = ba.a(6);
                b.m1147a(sContext).m1149a();
                b.m1147a(sContext).a(Constants.a());
                b.m1147a(sContext).a(str, str2, strA);
                MiTinyDataClient.a.a().b(MiTinyDataClient.PENDING_REASON_APPID);
                clearExtras(sContext);
                clearNotification(context);
                he heVar = new he();
                heVar.a(aj.b());
                heVar.b(str);
                heVar.e(str2);
                heVar.d(sContext.getPackageName());
                heVar.f(strA);
                Context context2 = sContext;
                heVar.c(com.xiaomi.push.g.m1527a(context2, context2.getPackageName()));
                Context context3 = sContext;
                heVar.b(com.xiaomi.push.g.a(context3, context3.getPackageName()));
                heVar.h(BuildConfig.VERSION_NAME);
                heVar.a(BuildConfig.VERSION_CODE);
                heVar.a(gs.Init);
                if (!TextUtils.isEmpty(str3)) {
                    heVar.g(str3);
                }
                if (!com.xiaomi.push.j.m1708d()) {
                    String strD = com.xiaomi.push.i.d(sContext);
                    if (!TextUtils.isEmpty(strD)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(ba.a(strD));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(com.xiaomi.push.i.f(sContext));
                        heVar.i(StringBuilderCache.release(sb));
                    }
                }
                int iA = com.xiaomi.push.i.a();
                if (iA >= 0) {
                    heVar.c(iA);
                }
                u.a(sContext).a(heVar, z);
                KevaSpAopHook.getSharedPreferences(sContext, "mipush_extra", 4).getBoolean("mipush_registed", true);
            } else {
                if (1 == PushMessageHelper.getPushMode(sContext)) {
                    checkNotNull(miPushClientCallback, "callback");
                    miPushClientCallback.onInitializeResult(0L, null, b.m1147a(sContext).m1155c());
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b.m1147a(sContext).m1155c());
                    PushMessageHelper.sendCommandMessageBroadcast(sContext, PushMessageHelper.generateCommandMessage(ec.COMMAND_REGISTER.f457a, arrayList, 0L, null, null, null));
                }
                u.a(sContext).m1190a();
                if (b.m1147a(sContext).m1151a()) {
                    hd hdVar = new hd();
                    hdVar.b(b.m1147a(sContext).m1148a());
                    hdVar.c(go.ClientInfoUpdate.f630a);
                    hdVar.a(aj.a());
                    HashMap map = new HashMap();
                    hdVar.f769a = map;
                    Context context4 = sContext;
                    map.put(Constants.EXTRA_KEY_APP_VERSION, com.xiaomi.push.g.m1527a(context4, context4.getPackageName()));
                    Map<String, String> map2 = hdVar.f769a;
                    Context context5 = sContext;
                    map2.put(Constants.EXTRA_KEY_APP_VERSION_CODE, Integer.toString(com.xiaomi.push.g.a(context5, context5.getPackageName())));
                    hdVar.f769a.put("push_sdk_vn", BuildConfig.VERSION_NAME);
                    hdVar.f769a.put("push_sdk_vc", Integer.toString(BuildConfig.VERSION_CODE));
                    String strE = b.m1147a(sContext).e();
                    if (!TextUtils.isEmpty(strE)) {
                        hdVar.f769a.put("deviceid", strE);
                    }
                    u.a(sContext).a((u) hdVar, ge.Notification, false, (gr) null);
                    u.a(sContext).m1191a(sContext);
                }
                if (!com.xiaomi.push.k.m1710a(sContext, "update_devId", false)) {
                    updateImeiOrOaid();
                    com.xiaomi.push.k.a(sContext, "update_devId", true);
                }
                if (shouldUseMIUIPush(sContext) && shouldPullNotification(sContext)) {
                    hd hdVar2 = new hd();
                    hdVar2.b(b.m1147a(sContext).m1148a());
                    hdVar2.c(go.PullOfflineMessage.f630a);
                    hdVar2.a(aj.a());
                    hdVar2.a(false);
                    u.a(sContext).a((u) hdVar2, ge.Notification, false, (gr) null, false);
                    addPullNotificationTime(sContext);
                }
            }
            addRegRequestTime(sContext);
            scheduleOcVersionCheckJob();
            scheduleDataCollectionJobs(sContext);
            initEventPerfLogic(sContext);
            w.a(sContext);
            if (!sContext.getPackageName().equals("com.xiaomi.xmsf")) {
                if (Logger.getUserLogger() != null) {
                    Logger.setLogger(sContext, Logger.getUserLogger());
                }
                com.xiaomi.channel.commonutils.logger.b.a(2);
            }
            operateSyncAction(context);
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
        }
    }
}
