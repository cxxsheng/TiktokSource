package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.IBaseService;
import com.taobao.accs.net.u;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.umeng.message.PushAgent;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class b implements IBaseService {
    public static ConcurrentHashMap<String, com.taobao.accs.net.a> a = new ConcurrentHashMap<>(2);
    public Context b;

    public abstract int a(Intent intent);

    @Override // com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onDestroy() {
        ALog.e("ElectionServiceImpl", "Service onDestroy", new Object[0]);
        this.b = null;
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onCreate() {
        ALog.i("ElectionServiceImpl", "onCreate,", "sdkVersion", 221);
    }

    public b(Service service) {
        this.b = service.getApplicationContext();
    }

    private void b(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("appKey");
            String stringExtra3 = intent.getStringExtra("ttid");
            String stringExtra4 = intent.getStringExtra("app_sercet");
            String stringExtra5 = intent.getStringExtra("configTag");
            ALog.i("ElectionServiceImpl", "handleStartCommand", "configTag", stringExtra5, "appkey", stringExtra2, "appSecret", stringExtra4, "ttid", stringExtra3, "pkg", stringExtra);
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2) && stringExtra.equals(this.b.getPackageName())) {
                com.taobao.accs.net.a aVarA = a(this.b, stringExtra5, false);
                if (aVarA != null) {
                    aVarA.a = stringExtra3;
                } else {
                    ALog.e("ElectionServiceImpl", "handleStartCommand start action, no connection", "configTag", stringExtra5);
                }
                UtilityImpl.b(this.b, stringExtra2);
            }
        } catch (Throwable th) {
            ALog.e("ElectionServiceImpl", "handleStartCommand", th, new Object[0]);
        }
    }

    @Override // com.taobao.accs.base.IBaseService
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        ALog.i("ElectionServiceImpl", "onStartCommand begin", "action", action);
        if (TextUtils.equals(action, "com.taobao.accs.intent.action.START_SERVICE")) {
            b(intent);
        }
        return a(intent);
    }

    public static com.taobao.accs.net.a a(Context context, String str, boolean z) {
        com.taobao.accs.net.a uVar = null;
        try {
        } catch (Throwable th) {
            ALog.e("ElectionServiceImpl", "getConnection", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.w("ElectionServiceImpl", "getConnection configTag null or env invalid", "conns.size", Integer.valueOf(a.size()));
            if (a.size() <= 0) {
                return null;
            }
            return a.elements().nextElement();
        }
        ALog.i("ElectionServiceImpl", "getConnection", "configTag", str, "start", Boolean.valueOf(z));
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        if (configByTag == null) {
            try {
                PushAgent pushAgent = PushAgent.getInstance(context);
                pushAgent.register(pushAgent.getRegisterCallback());
                configByTag = AccsClientConfig.getConfigByTag(str);
            } catch (Throwable unused) {
            }
            if (configByTag != null) {
            }
            ALog.e("ElectionServiceImpl", "getConnection channel disabled!", "configTag", str);
            return null;
        }
        if (!configByTag.getDisableChannel()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("|");
            sb.append(0);
            String strRelease = StringBuilderCache.release(sb);
            synchronized (b.class) {
                try {
                    com.taobao.accs.net.a aVar = a.get(strRelease);
                    if (aVar == null) {
                        try {
                            uVar = new u(context, 0, str);
                            a.put(strRelease, uVar);
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        uVar = aVar;
                    }
                    if (z) {
                        uVar.a();
                        return uVar;
                    }
                    return uVar;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        }
        ALog.e("ElectionServiceImpl", "getConnection channel disabled!", "configTag", str);
        return null;
    }
}
