package com.ss.android.ugc.bytex.async.stack;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.HandlerRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;

/* loaded from: classes21.dex */
public final class DelegateManager {
    public static final DelegateManager INSTANCE = new DelegateManager();
    public static final Map<Integer, Map<Integer, WeakReference<HandlerRunnable>>> delegateHandler = new ConcurrentHashMap();

    @JvmStatic
    public static final void startReleaseUnusedWeakRef() {
        if (!ConfigCenter.releaseUnusedWeakRef) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor().scheduleWithFixedDelay(new Runnable() { // from class: com.ss.android.ugc.bytex.async.stack.DelegateManager.startReleaseUnusedWeakRef.1
            @Override // java.lang.Runnable
            public final void run() {
                for (Map.Entry entry : DelegateManager.access$getDelegateHandler$p(DelegateManager.INSTANCE).entrySet()) {
                    Map map = (Map) entry.getValue();
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (((Reference) entry2.getValue()).get() == null) {
                            map.remove(entry2.getKey());
                        }
                    }
                    if (map.isEmpty()) {
                        DelegateManager.access$getDelegateHandler$p(DelegateManager.INSTANCE).remove(entry.getKey());
                    }
                }
            }
        }, 15L, 20L, TimeUnit.SECONDS);
    }

    public static final /* synthetic */ Map access$getDelegateHandler$p(DelegateManager delegateManager) {
        return delegateHandler;
    }

    @JvmStatic
    public static final void tryRemoveRelated(Handler handler, Object obj) {
        if (handler != null && obj == null) {
            int iIdentityHashCode = UtilsKt.identityHashCode(handler);
            Map<Integer, Map<Integer, WeakReference<HandlerRunnable>>> map = delegateHandler;
            Map<Integer, WeakReference<HandlerRunnable>> map2 = map.get(Integer.valueOf(iIdentityHashCode));
            if (map2 != null) {
                map2.clear();
                map.remove(Integer.valueOf(iIdentityHashCode));
            }
        }
    }

    @JvmStatic
    public static final Runnable removeDelegate(Object obj, Runnable runnable) {
        HandlerRunnable handlerRunnable;
        HandlerRunnable handlerRunnable2 = null;
        if (obj != null && runnable != null) {
            int iIdentityHashCode = UtilsKt.identityHashCode(obj);
            int iIdentityHashCode2 = UtilsKt.identityHashCode(runnable);
            Map<Integer, Map<Integer, WeakReference<HandlerRunnable>>> map = delegateHandler;
            Map<Integer, WeakReference<HandlerRunnable>> map2 = map.get(Integer.valueOf(iIdentityHashCode));
            if (map2 != null) {
                WeakReference<HandlerRunnable> weakReference = map2.get(Integer.valueOf(iIdentityHashCode2));
                if (weakReference != null && (handlerRunnable = weakReference.get()) != null) {
                    handlerRunnable.setRefCount(handlerRunnable.getRefCount() - 1);
                    if (handlerRunnable.getRefCount() == 0) {
                        map2.remove(Integer.valueOf(iIdentityHashCode2));
                    }
                    handlerRunnable2 = handlerRunnable;
                }
                if (map2.isEmpty()) {
                    map.remove(Integer.valueOf(iIdentityHashCode));
                }
            }
        }
        return handlerRunnable2;
    }

    @JvmStatic
    public static final Runnable getDelegate(Object obj, Runnable runnable, boolean z) {
        WeakReference<HandlerRunnable> weakReference;
        HandlerRunnable handlerRunnable;
        if (obj != null && runnable != null) {
            int iIdentityHashCode = UtilsKt.identityHashCode(obj);
            int iIdentityHashCode2 = UtilsKt.identityHashCode(runnable);
            Map<Integer, WeakReference<HandlerRunnable>> map = delegateHandler.get(Integer.valueOf(iIdentityHashCode));
            if (map != null && (weakReference = map.get(Integer.valueOf(iIdentityHashCode2))) != null && (handlerRunnable = weakReference.get()) != null) {
                if (z) {
                    handlerRunnable.setRefCount(handlerRunnable.getRefCount() + 1);
                }
                return handlerRunnable;
            }
        }
        return null;
    }

    @JvmStatic
    public static final void saveDelegate(Object obj, Runnable runnable, HandlerRunnable handlerRunnable) {
        if (obj != null && runnable != null && handlerRunnable != null) {
            int iIdentityHashCode = UtilsKt.identityHashCode(obj);
            int iIdentityHashCode2 = UtilsKt.identityHashCode(runnable);
            Map<Integer, Map<Integer, WeakReference<HandlerRunnable>>> map = delegateHandler;
            Map<Integer, WeakReference<HandlerRunnable>> concurrentHashMap = map.get(Integer.valueOf(iIdentityHashCode));
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
                map.put(Integer.valueOf(iIdentityHashCode), concurrentHashMap);
            }
            concurrentHashMap.put(Integer.valueOf(iIdentityHashCode2), new WeakReference<>(handlerRunnable));
        }
    }
}
