package com.bytedance.timonbase.sensitive.detect.cacher;

import X.C1242850iL2;
import X.C959170axU;
import android.app.Application;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TMSensitiveContentCacheManager {
    public static final TMSensitiveContentCacheManager LIZLLL = new TMSensitiveContentCacheManager();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(371));
    public static int LIZIZ = 5;
    public static final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();

    public static final class AppListDataCache implements ISensitiveContentCache {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(367));
        public final int LIZIZ;

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZIZ(Object obj) {
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<Object> LJ() {
            return null;
        }

        public final CopyOnWriteArrayList<C959170axU> LJFF() {
            return (CopyOnWriteArrayList) this.LIZ.getValue();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<C959170axU> LIZ() {
            return LJFF();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final boolean LIZLLL() {
            return !LJFF().isEmpty();
        }

        public AppListDataCache(int i) {
            this.LIZIZ = i;
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZJ(C959170axU c959170axU) {
            String packageName;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("android", "Android", "ANDROID");
            Object obj = c959170axU.LIZ;
            Application application = TMEnv.LJ;
            if (application != null) {
                packageName = application.getPackageName();
            } else {
                packageName = null;
            }
            if (!obj.equals(packageName) && !CollectionsKt___CollectionsKt.contains(arrayListArrayListOf, c959170axU.LIZ)) {
                if (LJFF().contains(c959170axU)) {
                    LJFF().remove(c959170axU);
                }
                while (LJFF().size() >= this.LIZIZ) {
                    LJFF().remove(0);
                }
                LJFF().add(c959170axU);
            }
        }
    }

    public static final class ClipboardContentCache implements ISensitiveContentCache {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(368));
        public final int LIZIZ;

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZIZ(Object obj) {
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<Object> LJ() {
            return null;
        }

        public final CopyOnWriteArrayList<C959170axU> LJFF() {
            return (CopyOnWriteArrayList) this.LIZ.getValue();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<C959170axU> LIZ() {
            return LJFF();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final boolean LIZLLL() {
            return !LJFF().isEmpty();
        }

        public ClipboardContentCache(int i) {
            this.LIZIZ = i;
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZJ(C959170axU c959170axU) {
            if (LJFF().contains(c959170axU)) {
                LJFF().remove(c959170axU);
            }
            while (LJFF().size() >= this.LIZIZ) {
                LJFF().remove(0);
            }
            LJFF().add(c959170axU);
        }
    }

    public static final class LocationDataCache implements ISensitiveContentCache {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(369));
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(102));
        public final int LIZJ;

        public final CopyOnWriteArrayList<C959170axU> LJFF() {
            return (CopyOnWriteArrayList) this.LIZ.getValue();
        }

        public final CopyOnWriteArrayList<String[]> LJI() {
            return (CopyOnWriteArrayList) this.LIZIZ.getValue();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<C959170axU> LIZ() {
            return LJFF();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<Object> LJ() {
            return LJI();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final boolean LIZLLL() {
            return !LJFF().isEmpty();
        }

        public LocationDataCache(int i) {
            this.LIZJ = i;
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZJ(C959170axU c959170axU) {
            if (LJFF().contains(c959170axU)) {
                LJFF().remove(c959170axU);
            }
            while (LJFF().size() >= this.LIZJ) {
                LJFF().remove(0);
            }
            LJFF().add(c959170axU);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZIZ(Object obj) {
            Object[] objArr = (Object[]) obj;
            Iterator<String[]> it = LJI().iterator();
            Intrinsics.checkExpressionValueIsNotNull(it, "contentCacheOriginList.iterator()");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String[] next = it.next();
                if (Arrays.equals(next, objArr)) {
                    LJI().remove(next);
                    break;
                }
            }
            while (LJI().size() >= this.LIZJ) {
                LJI().remove(0);
            }
            LJI().add(objArr);
        }
    }

    public static final class StorageDataCache implements ISensitiveContentCache {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(370));
        public final int LIZIZ;

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZIZ(Object obj) {
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<Object> LJ() {
            return null;
        }

        public final CopyOnWriteArrayList<C959170axU> LJFF() {
            return (CopyOnWriteArrayList) this.LIZ.getValue();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final List<C959170axU> LIZ() {
            return LJFF();
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final boolean LIZLLL() {
            return !LJFF().isEmpty();
        }

        public StorageDataCache(int i) {
            this.LIZIZ = i;
        }

        @Override // com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache
        public final void LIZJ(C959170axU c959170axU) {
            if (LJFF().contains(c959170axU)) {
                LJFF().remove(c959170axU);
            }
            while (LJFF().size() >= this.LIZIZ) {
                LJFF().remove(0);
            }
            LJFF().add(c959170axU);
        }
    }

    @Deprecated(message = "using string")
    public static int LIZ(ISensitiveContentCache.Type type) {
        Integer num = LIZJ.get(type.name());
        if (num != null) {
            return num.intValue();
        }
        return LIZIZ;
    }

    @Deprecated(message = "using string")
    public static ISensitiveContentCache LIZIZ(ISensitiveContentCache.Type type) {
        return (ISensitiveContentCache) ((ConcurrentHashMap) LIZ.getValue()).get(type.name());
    }

    @Deprecated(message = "using string")
    public final void LIZLLL(ISensitiveContentCache.Type type) {
        switch (C1242850iL2.LIZ[type.ordinal()]) {
            case 1:
                LJ(this, type.name(), new ClipboardContentCache(LIZ(type)));
                break;
            case 2:
                LJ(this, type.name(), new LocationDataCache(LIZ(type)));
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                LJ(this, type.name(), new StorageDataCache(LIZ(type)));
                break;
            case 9:
            case 10:
            case 11:
                LJ(this, type.name(), new AppListDataCache(LIZ(type)));
                break;
        }
    }

    @Deprecated(message = "using string")
    public static void LIZJ(ISensitiveContentCache.Type type, int i) {
        if (type != null) {
            LIZJ.put(type.name(), Integer.valueOf(i));
        } else {
            LIZIZ = i;
        }
    }

    public static void LJ(TMSensitiveContentCacheManager tMSensitiveContentCacheManager, String str, ISensitiveContentCache iSensitiveContentCache) {
        tMSensitiveContentCacheManager.getClass();
        Lazy lazy = LIZ;
        synchronized (lazy.getValue()) {
            if (!((ConcurrentHashMap) lazy.getValue()).contains(str)) {
                ((ConcurrentHashMap) lazy.getValue()).put(str, iSensitiveContentCache);
            }
        }
    }
}
