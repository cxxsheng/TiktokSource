package com.xiaomi.push.service;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dx;
import com.xiaomi.push.fk;
import com.xiaomi.push.fl;
import com.xiaomi.push.fm;
import com.xiaomi.push.fp;
import com.xiaomi.push.fw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* loaded from: classes3.dex */
public class ServiceClient {
    public static long a;

    /* renamed from: a, reason: collision with other field name */
    public static ServiceClient f958a;

    /* renamed from: a, reason: collision with other field name */
    public static String f959a;
    public static String b;

    /* renamed from: a, reason: collision with other field name */
    public Context f961a;

    /* renamed from: a, reason: collision with other field name */
    public Messenger f962a;

    /* renamed from: a, reason: collision with other field name */
    public boolean f964a;

    /* renamed from: b, reason: collision with other field name */
    public Messenger f965b;

    /* renamed from: a, reason: collision with other field name */
    public final BroadcastReceiver f960a = new BroadcastReceiver() { // from class: com.xiaomi.push.service.ServiceClient.1
        public AsyncContext _async_context;

        public void com_xiaomi_push_service_ServiceClient$1_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_xiaomi_push_service_ServiceClient$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_xiaomi_push_service_ServiceClient$1_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_xiaomi_push_service_ServiceClient$1__onReceive$___twin___(Context context, Intent intent) {
            com.xiaomi.push.at.m1224a();
        }

        public static void com_xiaomi_push_service_ServiceClient$1_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_xiaomi_push_service_ServiceClient$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass1, context, intent);
        }

        public static void com_xiaomi_push_service_ServiceClient$1_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass1 anonymousClass1, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass1.com_xiaomi_push_service_ServiceClient$1__onReceive$___twin___(context, intent);
        }
    };

    /* renamed from: a, reason: collision with other field name */
    public List<Message> f963a = new ArrayList();

    /* renamed from: b, reason: collision with other field name */
    public boolean f966b = false;

    public static String getSession() {
        return f959a;
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f964a;
    }

    private void a(Context context) {
        try {
            com.xiaomi.push.at.m1220a(context);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add network status listener failed:");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1721a() {
        if (com.xiaomi.push.w.f1140a) {
            return false;
        }
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f961a.getPackageManager(), "com.xiaomi.xmsf", 4);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                return false;
            }
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m1717a() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.f961a.getPackageManager(), "com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    private Intent a() {
        if (isMiuiPushServiceEnabled()) {
            Intent intent = new Intent();
            intent.setPackage("com.xiaomi.xmsf");
            intent.setClassName("com.xiaomi.xmsf", m1717a());
            intent.putExtra(an.F, this.f961a.getPackageName());
            m1719a();
            return intent;
        }
        Intent intent2 = new Intent(this.f961a, (Class<?>) XMPushService.class);
        intent2.putExtra(an.F, this.f961a.getPackageName());
        b();
        return intent2;
    }

    public void checkAlive() {
        Intent intentA = a();
        intentA.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(intentA);
    }

    public boolean closeChannel() {
        Intent intentA = a();
        intentA.setAction(an.i);
        return startServiceSafely(intentA);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fw.a(5));
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        b = StringBuilderCache.release(sb);
        a = 0L;
    }

    private void b() {
        this.f961a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f961a, (Class<?>) XMPushService.class), 1, 1);
    }

    /* renamed from: a, reason: collision with other method in class */
    private void m1719a() {
        this.f961a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f961a, (Class<?>) XMPushService.class), 2, 1);
    }

    public static void setSession(String str) {
        f959a = str;
    }

    public void setMessenger(Messenger messenger) {
        this.f962a = messenger;
    }

    public static ServiceClient getInstance(Context context) {
        if (f958a == null) {
            f958a = new ServiceClient(context);
        }
        return f958a;
    }

    public boolean closeChannel(String str) {
        Intent intentA = a();
        intentA.setAction(an.i);
        intentA.putExtra(an.v, str);
        return startServiceSafely(intentA);
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (!com.xiaomi.push.j.m1702a() && Build.VERSION.SDK_INT >= 26) {
                m1720a(intent);
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.f961a, intent);
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    public ServiceClient(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f961a = applicationContext;
        com.xiaomi.push.q.a(applicationContext);
        a(this.f961a);
        if (m1721a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f964a = true;
        }
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public boolean sendIQ(fl flVar) {
        if (!com.xiaomi.push.at.m1225a(this.f961a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = flVar.a();
        if (bundleA == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SEND:");
        sb.append(flVar.mo1505a());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        intentA.setAction(an.f);
        intentA.putExtra(an.f14250J, f959a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public boolean sendPresence(fp fpVar) {
        if (!com.xiaomi.push.at.m1225a(this.f961a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = fpVar.a();
        if (bundleA == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SEND:");
        sb.append(fpVar.mo1505a());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        intentA.setAction(an.h);
        intentA.putExtra(an.f14250J, f959a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    private String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    private Map<String, String> a(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return map;
    }

    /* renamed from: a, reason: collision with other method in class */
    private synchronized void m1720a(Intent intent) {
        if (this.f966b) {
            Message messageA = a(intent);
            if (this.f963a.size() >= 50) {
                this.f963a.remove(0);
            }
            this.f963a.add(messageA);
            return;
        }
        if (this.f965b == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.f961a, intent, new ServiceConnection() { // from class: com.xiaomi.push.service.ServiceClient.2
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_xiaomi_push_service_ServiceClient$2_fork_by_transmit_onServiceConnected(componentName, iBinder);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                    ServiceClient.this.f965b = null;
                    ServiceClient.this.f966b = false;
                }

                public void com_xiaomi_push_service_ServiceClient$2_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    synchronized (ServiceClient.this) {
                        ServiceClient.this.f965b = new Messenger(iBinder);
                        ServiceClient.this.f966b = false;
                        Iterator it = ServiceClient.this.f963a.iterator();
                        while (it.hasNext()) {
                            try {
                                AsyncStackHandler.send(ServiceClient.this.f965b, (Message) it.next());
                            } catch (RemoteException e) {
                                com.xiaomi.channel.commonutils.logger.b.a(e);
                            }
                        }
                        ServiceClient.this.f963a.clear();
                    }
                }
            }, 1);
            this.f966b = true;
            this.f963a.clear();
            this.f963a.add(a(intent));
        } else {
            try {
                AsyncStackHandler.send(this.f965b, a(intent));
            } catch (RemoteException unused) {
                this.f965b = null;
                this.f966b = false;
            }
        }
    }

    public boolean closeChannel(String str, String str2) {
        Intent intentA = a();
        intentA.setAction(an.i);
        intentA.putExtra(an.v, str);
        intentA.putExtra(an.s, str2);
        return startServiceSafely(intentA);
    }

    public boolean batchSendMessage(fm[] fmVarArr, boolean z) {
        if (!com.xiaomi.push.at.m1225a(this.f961a)) {
            return false;
        }
        Intent intentA = a();
        int length = fmVarArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i = 0; i < fmVarArr.length; i++) {
            String strA = dx.a();
            if (!TextUtils.isEmpty(strA)) {
                fk fkVar = new fk("pf", null, null, null);
                fk fkVar2 = new fk("sent", null, null, null);
                fkVar2.m1503a(strA);
                fkVar.a(fkVar2);
                fmVarArr[i].a(fkVar);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SEND:");
            sb.append(fmVarArr[i].mo1505a());
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            bundleArr[i] = fmVarArr[i].a();
        }
        if (length <= 0) {
            return false;
        }
        intentA.setAction(an.g);
        intentA.putExtra(an.f14250J, f959a);
        intentA.putExtra("ext_packets", bundleArr);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(fm fmVar, boolean z) {
        if (!com.xiaomi.push.at.m1225a(this.f961a)) {
            return false;
        }
        Intent intentA = a();
        String strA = dx.a();
        if (!TextUtils.isEmpty(strA)) {
            fk fkVar = new fk("pf", null, null, null);
            fk fkVar2 = new fk("sent", null, null, null);
            fkVar2.m1503a(strA);
            fkVar.a(fkVar2);
            fmVar.a(fkVar);
        }
        Bundle bundleA = fmVar.a();
        if (bundleA == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SEND:");
        sb.append(fmVar.mo1505a());
        com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
        intentA.setAction(an.e);
        intentA.putExtra(an.f14250J, f959a);
        intentA.putExtra("ext_packet", bundleA);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, a(list), a(list2));
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(an.l);
        if (map != null) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intentA.putExtra(an.D, strA);
            }
        }
        if (map2 != null) {
            String strA2 = a(map2);
            if (!TextUtils.isEmpty(strA2)) {
                intentA.putExtra(an.E, strA2);
            }
        }
        intentA.putExtra(an.v, str);
        startServiceSafely(intentA);
    }

    public boolean notifyMessage(Bundle bundle, String str, String str2) {
        if (bundle != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intentA = a();
            intentA.setAction(an.o);
            intentA.putExtras(bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify: chid=");
            sb.append(str2);
            sb.append(" bundle:");
            sb.append(bundle);
            com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb));
            return startServiceSafely(intentA);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("Failed to notify message: bundle|userId|chid may be empty");
        return false;
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String strSubstring;
        String strSubstring2;
        if (com.xiaomi.push.at.m1225a(this.f961a) && bArr != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Intent intentA = a();
            intentA.setAction(an.e);
            intentA.putExtra(an.f14250J, f959a);
            intentA.putExtra("ext_raw_packet", bArr);
            int iIndexOf = str.indexOf("@");
            String strSubstring3 = null;
            if (iIndexOf != -1) {
                strSubstring = str.substring(0, iIndexOf);
            } else {
                strSubstring = null;
            }
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf != -1) {
                strSubstring3 = str.substring(iIndexOf + 1, iLastIndexOf);
                strSubstring2 = str.substring(iLastIndexOf + 1);
            } else {
                strSubstring2 = null;
            }
            intentA.putExtra(an.s, strSubstring);
            intentA.putExtra(an.f14253t, strSubstring3);
            intentA.putExtra(an.u, strSubstring2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(b);
            long j = a;
            a = 1 + j;
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            intentA.putExtra("ext_pkt_id", strRelease);
            intentA.putExtra("ext_chid", str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SEND: chid=");
            sb2.append(str2);
            sb2.append(", packetId=");
            sb2.append(strRelease);
            com.xiaomi.channel.commonutils.logger.b.e(StringBuilderCache.release(sb2));
            return startServiceSafely(intentA);
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
        return false;
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(an.j);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        return startServiceSafely(intentA);
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, a(list), a(list2), z);
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(an.k);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent intentA = a();
        intentA.setAction(an.d);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
        return 0;
    }

    private void a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(an.s, str);
        intent.putExtra(an.v, str2);
        intent.putExtra(an.z, str3);
        intent.putExtra(an.B, str5);
        intent.putExtra(an.A, str4);
        intent.putExtra(an.C, z);
        intent.putExtra(an.f14250J, f959a);
        intent.putExtra(an.N, this.f962a);
        if (map != null && map.size() > 0) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intent.putExtra(an.D, strA);
            }
        }
        if (map2 != null && map2.size() > 0) {
            String strA2 = a(map2);
            if (!TextUtils.isEmpty(strA2)) {
                intent.putExtra(an.E, strA2);
            }
        }
    }
}
