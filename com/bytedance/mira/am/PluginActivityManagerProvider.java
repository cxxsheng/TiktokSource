package com.bytedance.mira.am;

import X.BinderC457410Hpw;
import X.C457380Hpt;
import X.C457390Hpu;
import X.C457400Hpv;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.BinderProvider;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public class PluginActivityManagerProvider extends BinderProvider {
    public Handler mHandler;
    public final TreeMap<String, C457400Hpv> mSpareProcesses = new TreeMap<>();
    public final TreeMap<String, C457400Hpv> mBusyProcesses = new TreeMap<>();
    public final C457390Hpu mProcessMap = new C457390Hpu();
    public final Object mWaitLock = new Object();
    public AtomicBoolean mInited = new AtomicBoolean(false);

    @Override // com.bytedance.mira.core.BinderProvider
    public IBinder onBind() {
        return new BinderC457410Hpw(this);
    }

    @Override // com.bytedance.mira.core.BinderProvider, android.content.ContentProvider
    public boolean onCreate() {
        if (Mira.LIZ == null) {
            Mira.LIZ = getContext();
        }
        C457380Hpt.LIZ.execute(new Runnable() { // from class: X.0Hps
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.init();
            }
        });
        MiraLogger.LIZ("mira/init", "PluginActivityManagerProvider onCreate");
        return super.onCreate();
    }

    public void waitFor() {
        if (!this.mInited.get()) {
            synchronized (this.mWaitLock) {
                try {
                    this.mWaitLock.wait();
                } catch (InterruptedException e) {
                    MiraLogger.LIZIZ("mira/pam", "PluginActivityManagerProvider waitFor failed.", e);
                }
            }
        }
    }

    public PluginActivityManagerProvider() {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0H8m
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i;
                try {
                    StackCarrier.replay(message);
                    int i2 = message.what;
                    if ((i2 >>> 24) == 1 && (i = i2 & (-16777217)) > 0) {
                        try {
                            if (!Build.BRAND.toLowerCase().equals("oppo")) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(i);
                            }
                        } catch (Exception unused) {
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "PluginActivityManagerProvider_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public void init() {
        Intent intent = new Intent();
        intent.setAction("com.intent.action.ACTION_STUB_PLUGIN");
        intent.addCategory("com.intent.category.PLUGIN_DEFAULT");
        intent.setPackage(getContext().getPackageName());
        List<ResolveInfo> listQueryIntentActivities = getContext().getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo.name.matches("\\bcom.bytedance.mira.stub.p[0-9].Stub\\S+Activity[0-9]*\\b")) {
                    C457400Hpv c457400Hpv = this.mSpareProcesses.get(activityInfo.processName);
                    if (c457400Hpv == null) {
                        c457400Hpv = new C457400Hpv(activityInfo.processName);
                        this.mSpareProcesses.put(activityInfo.processName, c457400Hpv);
                    }
                    if (!c457400Hpv.LJII.containsKey(activityInfo.name)) {
                        c457400Hpv.LJII.put(activityInfo.name, activityInfo);
                    }
                }
            }
        }
        List<ResolveInfo> listQueryIntentServices = getContext().getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
            while (it2.hasNext()) {
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo.name.matches("\\bcom.bytedance.mira.stub.p[0-9]+.StubService[0-9]+\\b")) {
                    C457400Hpv c457400Hpv2 = this.mSpareProcesses.get(serviceInfo.processName);
                    if (c457400Hpv2 == null) {
                        c457400Hpv2 = new C457400Hpv(serviceInfo.processName);
                        this.mSpareProcesses.put(serviceInfo.processName, c457400Hpv2);
                    }
                    if (!c457400Hpv2.LJIIIIZZ.containsKey(serviceInfo.name)) {
                        c457400Hpv2.LJIIIIZZ.put(serviceInfo.name, serviceInfo);
                    }
                }
            }
        }
        try {
            ProviderInfo[] providerInfoArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(getContext().getPackageManager(), getContext().getPackageName(), 8).providers;
            if (providerInfoArr != null && providerInfoArr.length > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getContext().getPackageName());
                sb.append(".stub.[_a-zA-Z0-9]+.STUB_AUTHORITY");
                String strRelease = StringBuilderCache.release(sb);
                for (ProviderInfo providerInfo : providerInfoArr) {
                    String str = providerInfo.authority;
                    if ((str != null && str.matches(strRelease)) || (providerInfo.descriptionRes != 0 && TextUtils.equals(getContext().getString(providerInfo.descriptionRes), "com.bytedance.mira.stub.StubContentProvider"))) {
                        C457400Hpv c457400Hpv3 = this.mSpareProcesses.get(providerInfo.processName);
                        if (c457400Hpv3 == null) {
                            c457400Hpv3 = new C457400Hpv(providerInfo.processName);
                            this.mSpareProcesses.put(providerInfo.processName, c457400Hpv3);
                        }
                        if (!c457400Hpv3.LJIIJ.containsKey(providerInfo.name)) {
                            c457400Hpv3.LJIIJ.put(providerInfo.name, providerInfo);
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            MiraLogger.LIZIZ("mira/init", "PluginActivityManagerProvider init StubProvider failed.", e);
        }
        this.mInited.set(true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PluginActivityManagerProvider init, mSpareProcesses : ");
        sb2.append(this.mSpareProcesses.size());
        MiraLogger.LIZ("mira/init", StringBuilderCache.release(sb2));
        synchronized (this.mWaitLock) {
            this.mWaitLock.notifyAll();
        }
    }
}
