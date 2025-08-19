package com.bytedance.webx;

import X.AbstractC822500W8f;
import X.C0W9A;
import X.C0W9C;
import X.InterfaceC822460W8b;
import X.InterfaceC822480W8d;
import android.content.Context;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class WebXEnv {
    public static Context LJI;
    public static C0W9A LJII;
    public static final Map<String, List<Pair<Class<? extends IManager>, InitBuilder>>> LJIIIIZZ = new HashMap();
    public static final Map<String, Map<Class<? extends IManager>, WebXEnv>> LJIIIZ = new HashMap();
    public final Class<? extends IManager> LIZ;
    public final LinkedHashSet<Class<? extends AbstractC822500W8f>> LIZIZ;
    public final LinkedHashSet<Class<? extends AbstractC822500W8f>> LIZJ;
    public LinkedHashSet<IExtensionCreateListener> LIZLLL;
    public HashMap<Class<? extends AbstractC822500W8f>, LinkedHashSet<IExtensionCreateListener>> LJ;
    public HashSet<C0W9C> LJFF;

    public interface IExtensionCreateListener {
        void LIZ(AbstractC822500W8f abstractC822500W8f);
    }

    public static abstract class InitBuilder {
        public abstract void LIZ(Builder builder);
    }

    public WebXEnv() {
        throw null;
    }

    public static void LIZIZ() {
        LJII.getClass();
    }

    public static class Builder {
        public final LinkedHashSet<Class<? extends AbstractC822500W8f>> LIZ = new LinkedHashSet<>();
        public final LinkedHashSet<Class<? extends AbstractC822500W8f>> LIZIZ = new LinkedHashSet<>();
        public final LinkedHashSet<IExtensionCreateListener> LIZJ = new LinkedHashSet<>();
        public final HashMap<Class<? extends AbstractC822500W8f>, LinkedHashSet<IExtensionCreateListener>> LIZLLL = new HashMap<>();
        public final HashSet<C0W9C> LJ = new HashSet<>();

        public Builder addExtension(Class<? extends AbstractC822500W8f> cls) {
            LinkedHashSet<Class<? extends AbstractC822500W8f>> linkedHashSet;
            if (cls == null) {
                return this;
            }
            if (InterfaceC822480W8d.class.isAssignableFrom(cls)) {
                linkedHashSet = this.LIZ;
            } else if (InterfaceC822460W8b.class.isAssignableFrom(cls)) {
                linkedHashSet = this.LIZIZ;
            } else {
                throw new Error();
            }
            linkedHashSet.add(cls);
            return this;
        }
    }

    public static WebXEnv LIZ(Class cls, String str) {
        Map<String, Map<Class<? extends IManager>, WebXEnv>> map = LJIIIZ;
        Map hashtable = (Map) ((HashMap) map).get(str);
        if (hashtable == null) {
            synchronized (WebXEnv.class) {
                hashtable = (Map) ((HashMap) map).get(str);
                if (hashtable == null) {
                    hashtable = new Hashtable();
                    ((HashMap) map).put(str, hashtable);
                }
            }
        }
        WebXEnv webXEnv = (WebXEnv) hashtable.get(cls);
        if (webXEnv != null) {
            return webXEnv;
        }
        synchronized (WebXEnv.class) {
            WebXEnv webXEnv2 = (WebXEnv) hashtable.get(cls);
            if (webXEnv2 != null) {
                return webXEnv2;
            }
            Builder builder = new Builder();
            List<Pair> list = (List) ((HashMap) LJIIIIZZ).get(str);
            if (list == null) {
                return null;
            }
            for (Pair pair : list) {
                if (((Class) pair.first).equals(cls)) {
                    InitBuilder initBuilder = (InitBuilder) pair.second;
                    initBuilder.getClass();
                    initBuilder.LIZ(builder);
                }
            }
            WebXEnv webXEnv3 = new WebXEnv(cls, builder.LIZ, builder.LIZIZ);
            webXEnv3.LIZLLL = builder.LIZJ;
            webXEnv3.LJ = builder.LIZLLL;
            webXEnv3.LJFF = builder.LJ;
            hashtable.put(cls, webXEnv3);
            return webXEnv3;
        }
    }

    public WebXEnv(Class cls, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        this.LIZ = cls;
        this.LIZIZ = linkedHashSet;
        this.LIZJ = linkedHashSet2;
    }

    public static <T extends IManager> void initInstance(String str, Class<T> cls, InitBuilder initBuilder) {
        Map<String, List<Pair<Class<? extends IManager>, InitBuilder>>> map = LJIIIIZZ;
        List arrayList = (List) ((HashMap) map).get(str);
        if (arrayList == null) {
            synchronized (WebXEnv.class) {
                arrayList = (List) ((HashMap) map).get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    ((HashMap) map).put(str, arrayList);
                }
            }
        }
        Pair pair = new Pair(cls, initBuilder);
        synchronized (WebXEnv.class) {
            arrayList.add(pair);
        }
    }
}
