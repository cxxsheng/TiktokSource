package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.e;
import com.taobao.accs.net.k;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class ServiceImpl extends b {
    public Context b;
    public long c;
    public String d;

    @Override // com.taobao.accs.internal.b, com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.taobao.accs.internal.b, com.taobao.accs.base.IBaseService
    public void onCreate() {
        super.onCreate();
        a();
    }

    @Override // com.taobao.accs.internal.b, com.taobao.accs.base.IBaseService
    public void onDestroy() {
        super.onDestroy();
        ALog.e("ServiceImpl", "Service onDestroy", new Object[0]);
        this.b = null;
        d();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
    }

    private void c() {
        ConcurrentHashMap<String, com.taobao.accs.net.a> concurrentHashMap = b.a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            Iterator<Map.Entry<String, com.taobao.accs.net.a>> it = b.a.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().b();
            }
        }
    }

    private void d() {
        ConcurrentHashMap<String, com.taobao.accs.net.a> concurrentHashMap = b.a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            Iterator<Map.Entry<String, com.taobao.accs.net.a>> it = b.a.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().d();
            }
        }
    }

    private synchronized void b() {
        ConcurrentHashMap<String, com.taobao.accs.net.a> concurrentHashMap = b.a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            for (Map.Entry<String, com.taobao.accs.net.a> entry : b.a.entrySet()) {
                com.taobao.accs.net.a value = entry.getValue();
                if (value == null) {
                    ALog.e("ServiceImpl", "tryConnect connection null", new Object[0]);
                    return;
                }
                ALog.i("ServiceImpl", "tryConnect", "appkey", value.i(), "configTag", entry.getKey());
                if (TextUtils.isEmpty(value.i.getAppSecret())) {
                    ALog.e("ServiceImpl", "tryConnect secret is null", new Object[0]);
                } else {
                    value.a();
                }
            }
            return;
        }
        ALog.w("ServiceImpl", "tryConnect no connections", new Object[0]);
    }

    private void a() {
        ALog.d("ServiceImpl", "init start", new Object[0]);
        GlobalClientInfo.getInstance(this.b);
        com.taobao.accs.client.a.b.incrementAndGet();
        this.c = System.currentTimeMillis();
        this.d = UtilityImpl.e(this.b);
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i("ServiceImpl", "init", "sdkVersion", 221, "procStart", Integer.valueOf(com.taobao.accs.client.a.b.intValue()));
        }
    }

    public ServiceImpl(Service service) {
        super(service);
        this.d = "unknown";
        this.b = service.getApplicationContext();
    }

    @Override // com.taobao.accs.internal.b
    public int a(Intent intent) {
        String action;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i("ServiceImpl", "onHostStartCommand", "intent", intent);
        }
        try {
            if (ALog.isPrintLog(ALog.Level.D)) {
                if (intent != null) {
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        for (String str : extras.keySet()) {
                            ALog.d("ServiceImpl", "onHostStartCommand", "key", str, " value", extras.get(str));
                        }
                    }
                    action = intent.getAction();
                }
                action = null;
            } else if (intent == null) {
                action = null;
            } else {
                action = intent.getAction();
            }
        } finally {
            try {
                return 2;
            } finally {
            }
        }
        if (TextUtils.isEmpty(action)) {
            b();
            a(false, false);
            return 2;
        }
        a(intent, action);
        return 2;
    }

    private void b(Intent intent) throws JSONException {
        Message.ReqType reqType;
        Message messageBuildRequest;
        int intExtra = intent.getIntExtra(MiPushCommandMessage.KEY_COMMAND, -1);
        ALog.i("ServiceImpl", "handleCommand", MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(intExtra));
        String stringExtra = intent.getStringExtra("packageName");
        String stringExtra2 = intent.getStringExtra("serviceId");
        String stringExtra3 = intent.getStringExtra("appKey");
        String stringExtra4 = intent.getStringExtra("configTag");
        String stringExtra5 = intent.getStringExtra("ttid");
        if (intExtra == 201) {
            a(Message.BuildPing(true, 0), true);
        } else if (intExtra <= 0) {
            return;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            com.taobao.accs.net.a aVarA = b.a(this.b, stringExtra4, true);
            if (aVarA != null) {
                aVarA.a();
                if (intExtra == 1) {
                    if (!stringExtra.equals(this.b.getPackageName())) {
                        ALog.e("ServiceImpl", "handleCommand bindapp pkg error", new Object[0]);
                        return;
                    }
                    stringExtra = stringExtra;
                    messageBuildRequest = Message.buildBindApp(this.b, stringExtra4, stringExtra3, intent.getStringExtra("app_sercet"), stringExtra, stringExtra5, intent.getStringExtra("appVersion"));
                    aVarA.a = stringExtra5;
                    UtilityImpl.b(this.b, stringExtra3);
                    if (aVarA.j().c(stringExtra) && !intent.getBooleanExtra("fouce_bind", false)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(stringExtra);
                        sb.append(" isAppBinded");
                        ALog.i("ServiceImpl", StringBuilderCache.release(sb), new Object[0]);
                        aVarA.b(messageBuildRequest, CameraPositionSearchWaitTime.DEFAULT);
                        return;
                    }
                } else {
                    URL url = null;
                    if (intExtra == 2) {
                        ALog.e("ServiceImpl", "onHostStartCommand COMMAND_UNBIND_APP", new Object[0]);
                        if (aVarA.j().d(stringExtra)) {
                            Message messageBuildUnbindApp = Message.buildUnbindApp(aVarA.g(), stringExtra);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(stringExtra);
                            sb2.append(" isAppUnbinded");
                            ALog.i("ServiceImpl", StringBuilderCache.release(sb2), new Object[0]);
                            aVarA.b(messageBuildUnbindApp, CameraPositionSearchWaitTime.DEFAULT);
                            return;
                        }
                    } else if (intExtra == 100) {
                        byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                        String stringExtra6 = intent.getStringExtra("dataId");
                        String stringExtra7 = intent.getStringExtra("target");
                        String stringExtra8 = intent.getStringExtra("businessId");
                        String stringExtra9 = intent.getStringExtra("extTag");
                        try {
                            reqType = (Message.ReqType) intent.getSerializableExtra("send_type");
                        } catch (Exception unused) {
                            reqType = null;
                        }
                        if (byteArrayExtra != null) {
                            try {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("https://");
                                sb3.append(aVarA.g());
                                url = new URL(StringBuilderCache.release(sb3));
                            } catch (MalformedURLException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(stringExtra2, byteArrayExtra, stringExtra6, stringExtra7, url, stringExtra8);
                            accsRequest.setTag(stringExtra9);
                            if (reqType == null) {
                                messageBuildRequest = Message.buildSendData(aVarA.g(), stringExtra4, aVarA.i.getStoreId(), this.b, stringExtra, accsRequest, false);
                            } else if (reqType == Message.ReqType.REQ) {
                                messageBuildRequest = Message.buildRequest(this.b, aVarA.g(), stringExtra4, aVarA.i.getStoreId(), stringExtra, "2|", accsRequest, false);
                            }
                        }
                    } else if (intExtra == 106) {
                        intent.setAction("com.taobao.accs.intent.action.RECEIVE");
                        intent.putExtra(MiPushCommandMessage.KEY_COMMAND, -1);
                        e.a().b(this.b, intent);
                        return;
                    }
                    ALog.e("ServiceImpl", "message is null", new Object[0]);
                    aVarA.b(Message.buildParameterError(stringExtra, intExtra), -2);
                    return;
                }
                if (messageBuildRequest != null) {
                    ALog.d("ServiceImpl", "try send message", new Object[0]);
                    aVarA.b(messageBuildRequest, true);
                    return;
                }
                ALog.e("ServiceImpl", "message is null", new Object[0]);
                aVarA.b(Message.buildParameterError(stringExtra, intExtra), -2);
                return;
            }
            ALog.e("ServiceImpl", "no connection", "configTag", stringExtra4, MiPushCommandMessage.KEY_COMMAND, Integer.valueOf(intExtra));
        }
    }

    private void a(Message message, boolean z) {
        ConcurrentHashMap<String, com.taobao.accs.net.a> concurrentHashMap = b.a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            Iterator<Map.Entry<String, com.taobao.accs.net.a>> it = b.a.entrySet().iterator();
            while (it.hasNext()) {
                com.taobao.accs.net.a value = it.next().getValue();
                if (value instanceof k) {
                    value.a(true, false);
                } else {
                    value.b(message, z);
                }
            }
        }
    }

    private void a(boolean z, boolean z2) {
        ConcurrentHashMap<String, com.taobao.accs.net.a> concurrentHashMap = b.a;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            Iterator<Map.Entry<String, com.taobao.accs.net.a>> it = b.a.entrySet().iterator();
            while (it.hasNext()) {
                com.taobao.accs.net.a value = it.next().getValue();
                value.a(z, z2);
                ALog.i("ServiceImpl", "ping connection", "appkey", value.i());
            }
        }
    }

    private void a(Intent intent, String str) {
        ALog.d("ServiceImpl", "handleAction", "action", str);
        try {
            if (!TextUtils.isEmpty(str) && "org.agoo.android.intent.action.PING_V4".equals(str)) {
                String stringExtra = intent.getStringExtra("source");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("source");
                sb.append(stringExtra);
                ALog.i("ServiceImpl", "org.agoo.android.intent.action.PING_V4,start channel by brothers", "serviceStart", Integer.valueOf(com.taobao.accs.client.a.b.intValue()), StringBuilderCache.release(sb));
            }
            b();
            if (TextUtils.equals(str, "android.net.conn.CONNECTIVITY_CHANGE")) {
                String strE = UtilityImpl.e(this.b);
                boolean zF = UtilityImpl.f(this.b);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("network change:");
                sb2.append(this.d);
                sb2.append(" to ");
                sb2.append(strE);
                ALog.i("ServiceImpl", StringBuilderCache.release(sb2), new Object[0]);
                if (zF) {
                    this.d = strE;
                    c();
                    a(true, false);
                }
                if (strE.equals("unknown")) {
                    c();
                    this.d = strE;
                }
            }
            if (TextUtils.equals(str, "android.intent.action.USER_PRESENT")) {
                ALog.d("ServiceImpl", "action android.intent.action.USER_PRESENT", new Object[0]);
                a(true, false);
            } else if (str.equals("com.taobao.accs.intent.action.COMMAND")) {
                b(intent);
            }
        } catch (Throwable th) {
            ALog.e("ServiceImpl", "handleAction", th, new Object[0]);
        }
    }
}
