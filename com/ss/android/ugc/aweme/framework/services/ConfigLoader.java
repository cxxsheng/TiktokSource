package com.ss.android.ugc.aweme.framework.services;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConfigLoader {
    public static final String[] DIRS = {"services/", "services/AwemeLive/", "services/AwemeIM/", "services/AwemeReactNative/", "services/AwemePush/", "services/AwemeShare/", "services/AwemeMain/", "services/AwemePlugin/", "services/SdkDebugger/", "services/AwemeMusic/", "services/AwemeVideo/", "services/AwemeFramework/", "services/AwemeCommerce/"};
    public static final Map<String, List<CacheItem>> CLASSES = Collections.synchronizedMap(new LinkedHashMap());

    public static class ConfigIterator<T> implements Iterator<T> {
        public Class mClass;
        public ClassLoader mClassLoader;
        public List<CacheItem> mClasses;
        public int mIndex;

        @Override // java.util.Iterator
        public boolean hasNext() {
            List<CacheItem> list = this.mClasses;
            if (list != null && this.mIndex < list.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            T t2;
            CacheItem cacheItem = this.mClasses.get(this.mIndex);
            this.mIndex++;
            synchronized (cacheItem) {
                boolean z = cacheItem.persistence;
                if (z && (t2 = (T) cacheItem.cacheService) != null) {
                    return t2;
                }
                if (z) {
                    T tNewService = newService(cacheItem);
                    cacheItem.cacheService = tNewService;
                    return tNewService;
                }
                return newService(cacheItem);
            }
        }

        private T newService(CacheItem cacheItem) throws NoSuchMethodException, SecurityException {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(cacheItem.className, false, this.mClassLoader);
                if (this.mClass.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                    try {
                        Constructor<T> declaredConstructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(new Class[0]);
                        declaredConstructor.setAccessible(true);
                        return declaredConstructor.newInstance(new Object[0]);
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fra1.ser.ConfigLoader$ConfigIterator", "newService", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fra1.ser.ConfigLoader$ConfigIterator", "newService", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException(e2);
                    } catch (NoSuchMethodException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fra1.ser.ConfigLoader$ConfigIterator", "newService", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        throw new RuntimeException(e3);
                    } catch (InvocationTargetException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fra1.ser.ConfigLoader$ConfigIterator", "newService", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        throw new RuntimeException(e4);
                    }
                }
                throw new RuntimeException(new ClassCastException(O.C("source: ", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName(), ", dest: ", this.mClass.getName())));
            } catch (ClassNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fra1.ser.ConfigLoader$ConfigIterator", "newService", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                throw new RuntimeException(e5);
            }
        }

        public ConfigIterator(List<CacheItem> list, Class<T> cls, ClassLoader classLoader) {
            this.mClassLoader = classLoader;
            this.mClass = cls;
            this.mClasses = list;
        }
    }

    static {
        addCache("com.bytedance.geckox.settings.IGeckoRegister", "com.bytedance.android.ec.core.gecko.ECGeckoRegister");
        addCache("com.bytedance.ies.im.core.api.proxy.IIMCoreProxyService", "com.bytedance.ies.im.core.service.IMCoreProxyService:true");
        addCache("com.ss.android.ugc.aweme.hotfix.service.IHotfixService", "com.ss.android.ugc.aweme.hotfix.impl.frankie.FrankieHotfixService:true");
        addCache("com.ss.android.ugc.aweme.live.IAdSupportService", "com.ss.android.ugc.aweme.live.LiveAdSupportService:true");
        addCache("com.ss.android.ugc.aweme.sdk.IIapWalletProxy", "com.ss.android.ugc.aweme.sdk.IapWalletProxy:true");
        addCache("com.ss.android.ugc.aweme.sdk.IWalletService", "com.ss.android.ugc.aweme.sdk.WalletService:true");
        addCache("com.ss.android.ugc.aweme.web.GeckoXClientManager", "com.ss.android.ugc.aweme.web.GeckoXClientManager:true");
        addCache("okhttp3.OkHttpClient", "com.ss.android.ugc.aweme.di.OkHttpClientImpl");
    }

    public static <T> Iterator<T> iterator(Class<T> cls) {
        ClassLoader classLoader = cls.getClassLoader();
        return new ConfigIterator(loadClasses(cls, classLoader), cls, classLoader);
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fra1.ser.ConfigLoader", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static class CacheItem {
        public Object cacheService;
        public final String className;
        public final boolean persistence;

        public static CacheItem fromConfig(String str) {
            if (str != null && !"".equals(str)) {
                String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
                boolean z = false;
                String str2 = strArrSplit[0];
                if (strArrSplit.length > 1) {
                    z = Boolean.parseBoolean(strArrSplit[1]);
                }
                return new CacheItem(str2, z);
            }
            return null;
        }

        public CacheItem(String str, boolean z) {
            this.className = str;
            this.persistence = z;
        }
    }

    public static List<CacheItem> parseSafely(URL url) throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            try {
                return parse(url);
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fra1.ser.ConfigLoader", "pasaf1", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                if (i < 2) {
                    try {
                        Thread.sleep(2L);
                    } catch (InterruptedException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fra1.ser.ConfigLoader", "pasaf1", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                } else {
                    throw e;
                }
            }
        }
        return new LinkedList();
    }

    public static List<CacheItem> parse(URL url) throws Throwable {
        InputStream inputStreamOpenStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        LinkedList linkedList = new LinkedList();
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamOpenStream = url.openStream();
            try {
                inputStreamReader = new InputStreamReader(inputStreamOpenStream);
            } catch (IOException e) {
                e = e;
                bufferedReader = null;
                inputStreamReader = null;
            } catch (Throwable th) {
                th = th;
                inputStreamReader = null;
            }
        } catch (IOException e2) {
            e = e2;
            inputStreamReader = null;
            bufferedReader = null;
            inputStreamOpenStream = null;
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenStream = null;
            inputStreamReader = null;
        }
        try {
            bufferedReader = new BufferedReader(inputStreamReader);
            try {
                try {
                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                        CacheItem cacheItemFromConfig = CacheItem.fromConfig(line);
                        if (cacheItemFromConfig != null) {
                            linkedList.add(cacheItemFromConfig);
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fra1.ser.ConfigLoader", "pa", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    closeQuietly(bufferedReader);
                    closeQuietly(inputStreamReader);
                    closeQuietly(inputStreamOpenStream);
                    return linkedList;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = bufferedReader;
                closeQuietly(bufferedReader2);
                closeQuietly(inputStreamReader);
                closeQuietly(inputStreamOpenStream);
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            closeQuietly(bufferedReader2);
            closeQuietly(inputStreamReader);
            closeQuietly(inputStreamOpenStream);
            throw th;
        }
        closeQuietly(bufferedReader);
        closeQuietly(inputStreamReader);
        closeQuietly(inputStreamOpenStream);
        return linkedList;
    }

    public static void addCache(String str, String str2) {
        String[] strArrSplit = str2.split("\n");
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArrSplit) {
            arrayList.add(CacheItem.fromConfig(str3));
        }
        CLASSES.put(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    public static <T> List<CacheItem> loadClasses(Class<T> cls, ClassLoader classLoader) {
        LinkedList linkedList;
        Map<String, List<CacheItem>> map = CLASSES;
        synchronized (map) {
            List<CacheItem> list = map.get(cls.getName());
            if (list != null) {
                return list;
            }
            LinkedList linkedList2 = new LinkedList();
            for (String str : DIRS) {
                Enumeration<URL> urls = getUrls(cls, classLoader, str);
                while (urls != null && urls.hasMoreElements()) {
                    linkedList2.addAll(parseSafely(urls.nextElement()));
                }
            }
            Map<String, List<CacheItem>> map2 = CLASSES;
            synchronized (map2) {
                if (!map2.containsKey(cls.getName())) {
                    map2.put(cls.getName(), linkedList2);
                    linkedList = linkedList2;
                } else {
                    linkedList = (List) map2.get(cls.getName());
                }
            }
            return linkedList;
        }
    }

    public static Enumeration<URL> getUrls(Class cls, ClassLoader classLoader, String str) {
        new StringBuilder();
        String strC = O.C(str, cls.getName());
        if (classLoader == null) {
            try {
                return ClassLoader.getSystemResources(strC);
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fra1.ser.ConfigLoader", "getUrls", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        try {
            return classLoader.getResources(strC);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fra1.ser.ConfigLoader", "getUrls", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }
}
