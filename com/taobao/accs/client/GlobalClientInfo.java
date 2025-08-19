package com.taobao.accs.client;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.utl.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class GlobalClientInfo {
    public static volatile GlobalClientInfo a;
    public static Context b;
    public static final Map<String, String> f;
    public IAgooAppReceiver c;
    public ConnectivityManager d;
    public PackageInfo e;
    public final Map<String, AccsDataListener> g = new ConcurrentHashMap();

    public IAgooAppReceiver getAppReceiver() {
        return this.c;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f = concurrentHashMap;
        concurrentHashMap.put("agooSend", "org.android.agoo.accs.AgooService");
        concurrentHashMap.put("agooAck", "org.android.agoo.accs.AgooService");
        concurrentHashMap.put("agooTokenReport", "org.android.agoo.accs.AgooService");
    }

    public ConnectivityManager getConnectivityManager() {
        if (this.d == null) {
            this.d = (ConnectivityManager) getContext().getSystemService("connectivity");
        }
        return this.d;
    }

    public PackageInfo getPackageInfo() {
        try {
            if (this.e == null) {
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(getContext().getPackageManager(), getContext().getPackageName(), 0);
            }
        } catch (Throwable th) {
            ALog.e("GlobalClientInfo", "getPackageInfo", th, new Object[0]);
        }
        return this.e;
    }

    public static Context getContext() {
        Context context = b;
        if (context != null) {
            return context;
        }
        synchronized (GlobalClientInfo.class) {
            Context context2 = b;
            if (context2 != null) {
                return context2;
            }
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("currentActivityThread", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
                Context context3 = (Context) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getMethod("getApplication", new Class[0]), objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                if (context3 != null) {
                    b = context3.getApplicationContext();
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            return b;
        }
    }

    public void setAppReceiver(IAgooAppReceiver iAgooAppReceiver) {
        if (iAgooAppReceiver != null) {
            this.c = iAgooAppReceiver;
        }
    }

    public static void setContext(Context context) {
        if (b == null && context != null) {
            b = context.getApplicationContext();
        }
    }

    public AccsDataListener getListener(String str) {
        return this.g.get(str);
    }

    public String getService(String str) {
        return f.get(str);
    }

    public static GlobalClientInfo getInstance(Context context) {
        if (a == null) {
            synchronized (GlobalClientInfo.class) {
                if (a == null) {
                    a = new GlobalClientInfo();
                    setContext(context);
                }
            }
        }
        return a;
    }

    public void registerListener(String str, AccsDataListener accsDataListener) {
        if (!TextUtils.isEmpty(str) && accsDataListener != null) {
            this.g.put(str, accsDataListener);
        }
    }
}
