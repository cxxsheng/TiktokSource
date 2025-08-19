package com.bytedance.ug.sdk.service;

import O.O;
import X.C1251450iYu;
import X.InterfaceC1251470iYw;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public final class UgServiceMgr {
    public static final Map<Class<IUgService>, IUgService> clzToInst;
    public static final Map<Class<IUgService>, Set<UgServiceListener<IUgService>>> clzToListeners;
    public static boolean enableLog;
    public static final Object locker4listener = new Object();
    public static final Handler mainHandler;
    public static final Set<InterfaceC1251470iYw> multiListenerSet;
    public static final Set<C1251450iYu> wraps;

    public static void log(String str) {
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UgServiceMgr_<clinit>_mainHandler");
        mainHandler = transmitHandler;
        clzToInst = new ConcurrentHashMap();
        clzToListeners = new HashMap();
        wraps = new HashSet();
        multiListenerSet = new HashSet();
        enableLog = false;
    }

    public static void setEnableLog(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableLog=");
        sb.append(z);
        log(StringBuilderCache.release(sb));
        enableLog = z;
    }

    public static <T extends IUgService> T get(Class<T> cls) {
        T t2 = (T) clzToInst.get(cls);
        if (enableLog) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get clazzOfT=");
            sb.append(cls.getSimpleName());
            sb.append(" t=");
            sb.append(str(t2));
            log(StringBuilderCache.release(sb));
        }
        return t2;
    }

    public static boolean removeListener(InterfaceC1251470iYw interfaceC1251470iYw) {
        if (interfaceC1251470iYw != null) {
            synchronized (locker4listener) {
                if (multiListenerSet.remove(interfaceC1251470iYw)) {
                    Iterator<C1251450iYu> it = wraps.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }
            return false;
        }
        return false;
    }

    public static <T> T safeIter(Iterator<T> it) {
        try {
            return it.next();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.se.UgServiceMgr", "safeIter", "java/lang/Exception", ProfileManager.VERSION);
            log(O.C("safeIter nextLocal=", str(null), " item=", str(null), " e=", e.getMessage()));
            return null;
        }
    }

    public static String str(Object obj) {
        if (obj == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(obj.getClass().getSimpleName());
        sb.append("@");
        sb.append(obj.hashCode());
        return StringBuilderCache.release(sb);
    }

    public static <T extends IUgService> int removeListener(UgServiceListener<T> ugServiceListener) {
        int i = 0;
        if (ugServiceListener == null) {
            return 0;
        }
        synchronized (locker4listener) {
            Iterator<Set<UgServiceListener<IUgService>>> it = clzToListeners.values().iterator();
            while (it.hasNext()) {
                if (it.next().remove(ugServiceListener)) {
                    i++;
                }
            }
        }
        return i;
    }

    public static String strCollection(Collection<?> collection) {
        if (collection == null) {
            return "null";
        }
        if (collection.isEmpty()) {
            return "empty";
        }
        StringBuilder sb = new StringBuilder("[");
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            sb.append(str(it.next()));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("] size=");
        sb.append(collection.size());
        return sb.toString();
    }

    public static void addListener(Set<Class<? extends IUgService>> set, InterfaceC1251470iYw interfaceC1251470iYw) {
        if (set != null && !set.isEmpty() && interfaceC1251470iYw != null) {
            synchronized (locker4listener) {
                if (multiListenerSet.add(interfaceC1251470iYw)) {
                    wraps.add(new C1251450iYu(set));
                }
            }
        }
    }

    public static <T extends IUgService> void addListener(Class<T> cls, UgServiceListener<T> ugServiceListener) {
        if (cls == null || ugServiceListener == null) {
            return;
        }
        synchronized (locker4listener) {
            Map<Class<IUgService>, Set<UgServiceListener<IUgService>>> map = clzToListeners;
            Set<UgServiceListener<IUgService>> set = map.get(cls);
            if (set == null) {
                HashSet hashSet = new HashSet();
                hashSet.add(ugServiceListener);
                map.put(cls, hashSet);
            } else {
                set.add(ugServiceListener);
            }
            if (enableLog) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addListener caredService=");
                sb.append(cls.getName());
                sb.append(" listener=");
                sb.append(str(ugServiceListener));
                log(StringBuilderCache.release(sb));
            }
        }
    }

    public static <T extends IUgService> void set(Class<T> cls, T t2) {
        if (cls == null) {
            return;
        }
        Map<Class<IUgService>, IUgService> map = clzToInst;
        IUgService iUgService = map.get(cls);
        if (enableLog) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set clazzOfT=");
            sb.append(cls.getSimpleName());
            sb.append(" t=");
            sb.append(str(t2));
            sb.append(" origin=");
            sb.append(str(t2));
            log(StringBuilderCache.release(sb));
        }
        if (t2 == null) {
            map.remove(cls);
        } else {
            map.put(cls, t2);
        }
        if (iUgService != t2) {
            notifyServiceChange(cls, t2, new HashMap(map));
        }
    }

    public static <T extends IUgService> void notifyServiceChange(final Class<T> cls, final T t2, HashMap<Class<IUgService>, IUgService> map) {
        synchronized (locker4listener) {
            Set<UgServiceListener<IUgService>> set = clzToListeners.get(cls);
            if (enableLog) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyServiceChange clazzOfT=");
                sb.append(cls.getSimpleName());
                sb.append(" t=");
                sb.append(str(t2));
                sb.append(" listeners=");
                sb.append(strCollection(set));
                log(StringBuilderCache.release(sb));
            }
            if (set != null && !set.isEmpty()) {
                for (final UgServiceListener<IUgService> ugServiceListener : set) {
                    mainHandler.post(new Runnable() { // from class: X.0iYt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (UgServiceMgr.enableLog) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("serviceChange clazzOfT=");
                                sb2.append(cls.getSimpleName());
                                sb2.append(" t=");
                                sb2.append(UgServiceMgr.str(t2));
                                sb2.append(" listener=");
                                sb2.append(UgServiceMgr.str(ugServiceListener));
                                UgServiceMgr.log(StringBuilderCache.release(sb2));
                            }
                            ugServiceListener.serviceChange(cls, t2);
                        }
                    });
                }
            }
            HashSet hashSet = new HashSet();
            Iterator<C1251450iYu> it = wraps.iterator();
            while (it.hasNext()) {
                C1251450iYu c1251450iYu = (C1251450iYu) safeIter(it);
                if (c1251450iYu != null && c1251450iYu.LIZ.contains(cls)) {
                    hashSet.add(c1251450iYu);
                }
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                final C1251450iYu c1251450iYu2 = (C1251450iYu) safeIter(it2);
                if (c1251450iYu2 != null) {
                    final HashMap map2 = new HashMap();
                    final boolean z = true;
                    for (Class<? extends IUgService> cls2 : c1251450iYu2.LIZ) {
                        IUgService iUgService = map.get(cls2);
                        if (iUgService == null) {
                            z = false;
                        }
                        map2.put(cls2, iUgService);
                    }
                    mainHandler.post(new Runnable(map2, z) { // from class: X.0iYv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.getClass();
                            throw null;
                        }
                    });
                }
            }
        }
    }
}
