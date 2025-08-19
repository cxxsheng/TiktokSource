package com.ss.android.ugc.aweme.experiment;

import X.C1277050jEC;
import X.C1277060jED;
import X.C1277070jEE;
import X.C1277090jEG;
import X.C1277100jEH;
import X.C1IIL;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

@ABKey("gson_reflect_opt")
/* loaded from: classes21.dex */
public final class GsonReflectExperiment {

    @Group(isDefault = true, value = "关闭所有优化")
    public static final int DISABLE = 0;

    @Group("开启LaunchType优化")
    public static final int GSON_LAUNCH_TYPE = 32;

    @Group("开启LaunchType优化和其他优化")
    public static final int GSON_LAUNCH_TYPE_ALL = 59;

    @Group("开启按需加载")
    public static final int GSON_NEED = 4;

    @Group("开启按需加载和缓存")
    public static final int GSON_NEED_CACHE = 7;

    @Group("开启按需加载并允许预加载")
    public static final int GSON_NEED_PRELOAD = 8;

    @Group("开启按需加载并允许预加载和缓存")
    public static final int GSON_NEED_PRELOAD_CACHE = 11;

    @Group("开启Redex优化和缓存")
    public static final int GSON_REDEX_CACHE = 19;

    @Group("开启Redex优化和缓存和按需")
    public static final int GSON_REDEX_CACHE_NEED = 27;

    @Group("开启Redex优化")
    public static final int GSON_REDEX_OPT = 16;

    @Group("开启反射缓存优化")
    public static final int GSON_REFLECT_CACHE = 2;

    @Group("开启反射缓存和统一优化")
    public static final int GSON_REFLECT_CACHE_DEFAULT = 3;
    public static final String KEY = "GSON_OPT";
    public static final String REPO = "GSON_REFLECT_OPT";

    @Group("开启统一默认配置Gson对象优化")
    public static final int UNIFIED_DEFAULT_GSON = 1;
    public static volatile int sValue;
    public static final GsonReflectExperiment INSTANCE = new GsonReflectExperiment();
    public static final ThreadLocal<Boolean> sDemandCalls = new ThreadLocal<Boolean>() { // from class: X.0ia9
        @Override // java.lang.ThreadLocal
        public final Boolean initialValue() {
            return Boolean.FALSE;
        }
    };
    public static final ThreadLocal<Boolean> sForcePreloadCalls = new ThreadLocal<Boolean>() { // from class: X.0iaA
        @Override // java.lang.ThreadLocal
        public final Boolean initialValue() {
            return Boolean.FALSE;
        }
    };
    public static final AtomicBoolean isInitialized = new AtomicBoolean(false);

    public final int getValue() {
        return sValue;
    }

    public final void closeDemandTypeAdapter() {
        if ((sValue & 8) > 0) {
            sDemandCalls.set(Boolean.FALSE);
        }
    }

    public final boolean getForcePreloadAdapter() {
        Boolean bool = sForcePreloadCalls.get();
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final Gson getGson() {
        Gson gson = GsonHolder.LIZIZ().getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        return gson;
    }

    public final void openDemandTypeAdapter() {
        if ((sValue & 8) > 0) {
            sDemandCalls.set(Boolean.TRUE);
        }
    }

    public final boolean isDemandTypeAdapter() {
        Boolean bool = sForcePreloadCalls.get();
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            return false;
        }
        if ((sValue & 4) <= 0) {
            if ((sValue & 8) <= 0) {
                return false;
            }
            Boolean bool2 = sDemandCalls.get();
            Intrinsics.checkNotNull(bool2);
            if (!bool2.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final void update() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(REPO, 1);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt(KEY, ABManager.getInstance().getIntValue(true, "gson_reflect_opt", 31744, 0));
        Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("ADAPTER_COUNT", ABManager.getInstance().getIntValue(true, "gson_adapter_cache_opt", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("REUSE_COUNT", ABManager.getInstance().getIntValue(true, "reflect_reuse_count", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("NODE_CACHE_COUNT", ABManager.getInstance().getIntValue(true, "node_reuse_count", 31744, 0));
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("gson_reflect_in_advance", ABManager.getInstance().getBooleanValue(true, "gson_reflect_in_advance", 31744, true));
    }

    public final boolean isEnable(int i) {
        if ((sValue & i) == i) {
            return true;
        }
        return false;
    }

    public final void setAllDemandEnable(boolean z) {
        int i;
        int i2 = sValue;
        if (z) {
            i = i2 | 4;
        } else {
            i = i2 & (-5);
        }
        sValue = i;
    }

    public final void setForcePreloadAdapter(boolean z) {
        sForcePreloadCalls.set(Boolean.valueOf(z));
    }

    public final void forcePreloadAdapter(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            ThreadLocal<Boolean> threadLocal = sForcePreloadCalls;
            threadLocal.set(Boolean.TRUE);
            runnable.run();
            threadLocal.set(Boolean.FALSE);
        } catch (Throwable th) {
            sForcePreloadCalls.set(Boolean.FALSE);
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0jEF] */
    public final void initValue(boolean z) {
        Keva repo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(REPO, 1);
        if (z) {
            Intrinsics.checkNotNull(repo);
            Intrinsics.checkNotNullParameter(repo, "repo");
            if (!repo.getBoolean("gson_reflect_in_advance", true)) {
                return;
            }
        }
        int i = 0;
        if (!isInitialized.compareAndSet(false, true)) {
            return;
        }
        Intrinsics.checkNotNull(repo);
        Intrinsics.checkNotNullParameter(repo, "repo");
        C1277060jED.LIZ = repo.getInt("ADAPTER_COUNT", 0);
        C1277070jEE.LIZ = repo.getInt("REUSE_COUNT", 0);
        C1277100jEH.LJIIIIZZ(C1277070jEE.LIZ);
        C1277050jEC.LIZ = repo.getInt("NODE_CACHE_COUNT", 0);
        if (C1277050jEC.LIZ > 0) {
            final int i2 = C1277050jEC.LIZ;
            C1277050jEC.LIZIZ = new LruCache<Class<?>, C1277090jEG>(i2) { // from class: X.0jEF
                @Override // android.util.LruCache
                public final void entryRemoved(boolean z2, Class<?> cls, C1277090jEG c1277090jEG, C1277090jEG c1277090jEG2) {
                    Map<String, C1277100jEH> map;
                    Collection<C1277100jEH> collectionValues;
                    C1277090jEG c1277090jEG3 = c1277090jEG;
                    if (c1277090jEG3 != null && (map = c1277090jEG3.LIZIZ) != null && (collectionValues = map.values()) != null) {
                        Iterator<T> it = collectionValues.iterator();
                        while (it.hasNext()) {
                            ((C1277100jEH) it.next()).LJII();
                        }
                        collectionValues.clear();
                    }
                }
            };
        }
        if (NoDidFeedServerOptAB.LIZ() || C1IIL.LJFF()) {
            i = 7;
        }
        sValue = repo.getInt(KEY, i);
    }
}
