package com.tt.miniapp.monitor;

import android.content.ComponentCallbacks2;
import com.bytedance.bdp.appbase.BdpBaseApp;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MemoryMonitor {
    public static final MemoryMonitor INSTANCE = new MemoryMonitor();
    public static final HashSet<OnMemoryChangeListener> mListeners = new HashSet<>();
    public static final Lazy mCallbacks2$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(565));

    public interface OnMemoryChangeListener {
        void onTrimMemory(int i);
    }

    private final ComponentCallbacks2 getMCallbacks2() {
        return (ComponentCallbacks2) mCallbacks2$delegate.getValue();
    }

    public final synchronized void onTrimMemory(int i) {
        Iterator<OnMemoryChangeListener> it = mListeners.iterator();
        while (it.hasNext()) {
            it.next().onTrimMemory(i);
        }
    }

    public final synchronized void register(OnMemoryChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        HashSet<OnMemoryChangeListener> hashSet = mListeners;
        if (hashSet.isEmpty()) {
            BdpBaseApp.getApplication().registerComponentCallbacks(getMCallbacks2());
        }
        hashSet.add(l);
    }

    public final synchronized void unregister(OnMemoryChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        HashSet<OnMemoryChangeListener> hashSet = mListeners;
        hashSet.remove(l);
        if (hashSet.isEmpty()) {
            BdpBaseApp.getApplication().unregisterComponentCallbacks(getMCallbacks2());
        }
    }
}
