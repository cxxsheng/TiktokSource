package com.ss.android.ugc.aweme.deximage;

import X.C443501hG;
import X.InterfaceC465580I7l;
import X.InterfaceC465590I7m;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interfaces.IDexImageConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ClassCollector {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(166));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ClassCollector$mDexImageRecorder$2) new Function0<C443501hG>() { // from class: com.ss.android.ugc.aweme.deximage.ClassCollector$mDexImageRecorder$2
        /* JADX WARN: Type inference failed for: r0v0, types: [X.01hG] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C443501hG invoke() {
            return new InterfaceC465580I7l() { // from class: X.01hG
                public Set<String> LIZ;
                public final Map<String, List<Set<String>>> LIZIZ = new HashMap();
                public final Map<String, List<Set<String>>> LIZJ = new ConcurrentHashMap();

                @Override // X.InterfaceC465580I7l
                public final void record(String str) {
                    Set<String> set = this.LIZ;
                    if (set != null) {
                        set.add(str);
                    }
                }

                public final void LIZIZ(Set<String> set) {
                    Iterator it = ((HashMap) this.LIZIZ).values().iterator();
                    while (it.hasNext()) {
                        ((List) it.next()).add(set);
                    }
                }

                @Override // X.InterfaceC465580I7l
                public final Set<String> LIZ(String str) {
                    List<Collection> list = (List) ((ConcurrentHashMap) this.LIZJ).remove(str);
                    HashSet hashSet = new HashSet();
                    if (list != null) {
                        for (Collection collection : list) {
                            synchronized (collection) {
                                hashSet.addAll(collection);
                            }
                        }
                    }
                    return hashSet;
                }

                @Override // X.InterfaceC465580I7l
                public final boolean start(String str) {
                    List list;
                    this.LIZ = Collections.synchronizedSet(new HashSet());
                    synchronized (this.LIZIZ) {
                        list = (List) ((HashMap) this.LIZIZ).get(str);
                    }
                    if (list != null) {
                        return false;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.LIZ);
                    synchronized (this.LIZIZ) {
                        LIZIZ(this.LIZ);
                        ((HashMap) this.LIZIZ).put(str, arrayList);
                    }
                    return true;
                }

                @Override // X.InterfaceC465580I7l
                public final boolean stop(String str) {
                    this.LIZ = Collections.synchronizedSet(new HashSet());
                    synchronized (this.LIZIZ) {
                        List list = (List) ((HashMap) this.LIZIZ).remove(str);
                        if (list == null) {
                            return false;
                        }
                        LIZIZ(this.LIZ);
                        ((ConcurrentHashMap) this.LIZJ).put(str, list);
                        return true;
                    }
                }
            };
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 113));
    public final AtomicInteger LIZLLL = new AtomicInteger();
    public volatile boolean LJ;

    public final IDexImageConfig LIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IDexImageConfig) value;
    }

    public final void LIZIZ(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        LIZ().onSceneStart(sceneName);
        if (!LIZ().enable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start: ");
        sb.append(sceneName);
        Logger.LIZIZ("DexImageManager", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC465590I7m) this.LIZJ.getValue()).LIZ();
        if (!((InterfaceC465580I7l) this.LIZIZ.getValue()).start(sceneName)) {
            return;
        }
        this.LIZLLL.incrementAndGet();
        this.LJ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start ");
        sb2.append(sceneName);
        sb2.append(" cost: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Logger.LIZIZ("DexImageManager", StringBuilderCache.release(sb2));
    }

    public final void LIZJ(final String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        if (!LIZ().enable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop: ");
        sb.append(sceneName);
        Logger.LIZIZ("DexImageManager", StringBuilderCache.release(sb));
        if (!this.LJ || !((InterfaceC465580I7l) this.LIZIZ.getValue()).stop(sceneName)) {
            return;
        }
        if (this.LIZLLL.decrementAndGet() == 0) {
            this.LJ = false;
        }
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0I7k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Set<String> setLIZ = ((InterfaceC465580I7l) this.a.LIZIZ.getValue()).LIZ(sceneName);
                Intrinsics.checkNotNullExpressionValue(setLIZ, "fetchRecordData(...)");
                ((InterfaceC465590I7m) this.a.LIZJ.getValue()).LIZIZ(sceneName, setLIZ);
            }
        });
    }
}
