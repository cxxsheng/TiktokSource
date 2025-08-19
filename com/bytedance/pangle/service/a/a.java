package com.bytedance.pangle.service.a;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.e;
import com.bytedance.pangle.h;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.PluginManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a extends e.a {
    public static volatile a b;
    public final Handler a;
    public final HashMap<ComponentName, IBinder> c = new HashMap<>();
    public final HashMap<ComponentName, b> d = new HashMap<>();
    public final C0119a<Intent> e = new C0119a<>();
    public final HashMap<ComponentName, com.bytedance.pangle.service.a> f = new HashMap<>();
    public final HashSet<ComponentName> g = new HashSet<>();
    public final HashSet<ComponentName> h = new HashSet<>();

    @Override // com.bytedance.pangle.e.a, android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    public static a b() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public a() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "a_<init>_a");
        this.a = transmitHandler;
    }

    /* renamed from: com.bytedance.pangle.service.a.a$a, reason: collision with other inner class name */
    public class C0119a<T> extends HashMap<h, T> {
        public C0119a() {
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            if (super.containsKey(obj)) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            Iterator<h> it = keySet().iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (it.next().a() == ((h) obj).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final T remove(Object obj) {
            h next;
            T t2 = (T) super.remove(obj);
            if (t2 != null) {
                return t2;
            }
            Iterator<h> it = keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    try {
                    } catch (RemoteException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (next.a() == ((h) obj).a()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            return (T) super.remove(next);
        }
    }

    public class b extends HashSet<h> {
        public b() {
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            if (super.contains(obj)) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            Iterator<h> it = iterator();
            while (it.hasNext()) {
                try {
                } catch (RemoteException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (it.next().a() == ((h) obj).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            h hVar;
            if (super.remove(obj)) {
                return true;
            }
            Iterator it = iterator();
            while (true) {
                if (it.hasNext()) {
                    hVar = (h) it.next();
                    try {
                    } catch (RemoteException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (hVar.a() == ((h) obj).a()) {
                        break;
                    }
                } else {
                    hVar = null;
                    break;
                }
            }
            return super.remove(hVar);
        }
    }

    private void c(ComponentName componentName) {
        com.bytedance.pangle.service.a aVarRemove = this.f.remove(componentName);
        this.h.remove(componentName);
        this.c.remove(componentName);
        this.g.remove(componentName);
        if (aVarRemove != null) {
            aVarRemove.onDestroy();
        }
    }

    public final synchronized boolean a(ComponentName componentName) {
        if (this.f.containsKey(componentName)) {
            this.h.add(componentName);
            return b(componentName);
        }
        return false;
    }

    @Override // com.bytedance.pangle.e
    public final void a(final h hVar) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            b(hVar);
        } else {
            this.a.post(new Runnable() { // from class: com.bytedance.pangle.service.a.a.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a.this.b(hVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b(h hVar) {
        for (ComponentName componentName : this.d.keySet()) {
            b bVar = this.d.get(componentName);
            if (bVar.contains(hVar)) {
                bVar.remove(hVar);
                Intent intentRemove = this.e.remove(hVar);
                if (bVar.size() == 0) {
                    this.d.remove(componentName);
                    com.bytedance.pangle.service.a aVar = this.f.get(componentName);
                    if (aVar != null) {
                        aVar.onUnbind(intentRemove);
                    }
                }
                b(componentName);
                return;
            }
        }
    }

    private boolean b(ComponentName componentName) {
        if (!this.g.contains(componentName)) {
            if (this.d.get(componentName) == null) {
                c(componentName);
                return true;
            }
            return false;
        }
        if (this.h.contains(componentName) && !this.d.containsKey(componentName)) {
            c(componentName);
            return true;
        }
        return false;
    }

    public static com.bytedance.pangle.service.a d(Intent intent, String str) {
        com.bytedance.pangle.service.a aVarE = e(intent, str);
        if (aVarE != null) {
            aVarE.onCreate();
        }
        return aVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ComponentName c(Intent intent, String str) {
        ComponentName component = intent.getComponent();
        if (!this.f.containsKey(component)) {
            com.bytedance.pangle.service.a aVarD = d(intent, str);
            if (aVarD == null) {
                return component;
            }
            this.f.put(component, aVarD);
            this.g.add(component);
        }
        com.bytedance.pangle.service.a aVar = this.f.get(component);
        if (aVar != null) {
            aVar.onStartCommand(intent, 0, 0);
        }
        return component;
    }

    @Override // com.bytedance.pangle.e
    public final boolean b(final Intent intent, String str) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            b().a(intent.getComponent());
            return true;
        }
        this.a.post(new Runnable() { // from class: com.bytedance.pangle.service.a.a.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a.b().a(intent.getComponent());
            }
        });
        return true;
    }

    public static com.bytedance.pangle.service.a e(Intent intent, String str) {
        boolean zLoadPlugin;
        ComponentName component = intent.getComponent();
        Plugin plugin = PluginManager.getInstance().getPlugin(str);
        try {
            zLoadPlugin = Zeus.loadPlugin(str);
        } catch (Exception e) {
            e = e;
            zLoadPlugin = false;
        }
        try {
            com.bytedance.pangle.service.a aVar = (com.bytedance.pangle.service.a) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(plugin.mClassLoader, component.getClassName()).newInstance();
            aVar.attach(plugin);
            return aVar;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.pan24.se.a.a", "e", "java/lang/Exception", ProfileManager.VERSION);
            ZeusLogger.errReport("Zeus/service_pangle", "newServiceInstance failed! loadPlugin = ".concat(String.valueOf(zLoadPlugin)), e);
            throw new RuntimeException(e);
        }
    }

    @Override // com.bytedance.pangle.e
    public final ComponentName a(final Intent intent, final String str) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return c(intent, str);
        }
        this.a.post(new Runnable() { // from class: com.bytedance.pangle.service.a.a.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a.this.c(intent, str);
            }
        });
        return intent.getComponent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean a(Intent intent, h hVar, String str) {
        ComponentName component = intent.getComponent();
        if (!this.f.containsKey(component)) {
            com.bytedance.pangle.service.a aVarD = d(intent, str);
            if (aVarD == null) {
                return false;
            }
            this.f.put(component, aVarD);
        }
        com.bytedance.pangle.service.a aVar = this.f.get(component);
        if (!this.c.containsKey(component)) {
            this.c.put(component, aVar.onBind(intent));
        }
        IBinder iBinder = this.c.get(component);
        if (iBinder != null) {
            if (this.d.containsKey(component)) {
                if (!this.d.get(component).contains(hVar)) {
                    this.d.get(component).add(hVar);
                    this.e.put(hVar, intent);
                    hVar.a(component, iBinder);
                }
            } else {
                b bVar = new b();
                bVar.add(hVar);
                this.d.put(component, bVar);
                this.e.put(hVar, intent);
                hVar.a(component, iBinder);
            }
        }
        return true;
    }

    @Override // com.bytedance.pangle.e
    public final boolean a(final Intent intent, final h hVar, final int i, final String str) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return a(intent, hVar, str);
        }
        this.a.post(new Runnable() { // from class: com.bytedance.pangle.service.a.a.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    a.this.a(intent, hVar, str);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pan24.se.a.a$3", "ru", "android/os/RemoteException", ProfileManager.VERSION);
                    ZeusLogger.errReport("Zeus/service_pangle", "bindService failed", e);
                }
            }
        });
        return true;
    }
}
