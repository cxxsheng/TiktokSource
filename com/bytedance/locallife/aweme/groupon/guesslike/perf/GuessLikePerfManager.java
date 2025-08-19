package com.bytedance.locallife.aweme.groupon.guesslike.perf;

import X.C977050bQK;
import X.C977190bQY;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikePerfManager {
    public static final GuessLikePerfManager LIZ = new GuessLikePerfManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(113));
    public static final ConcurrentHashMap<C977050bQK, C977190bQY> LIZJ = new ConcurrentHashMap<>();

    public static String LIZIZ() {
        return (String) LIZIZ.getValue();
    }

    public final synchronized C977190bQY LIZ(Lifecycle lifecycle, String scene) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LIZJ.get(new C977050bQK(lifecycle, scene));
    }

    public final synchronized void LIZJ(Context context, final Lifecycle lifecycle, final String scene) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C977050bQK c977050bQK = new C977050bQK(lifecycle, scene);
        ConcurrentHashMap<C977050bQK, C977190bQY> concurrentHashMap = LIZJ;
        if (concurrentHashMap.containsKey(c977050bQK)) {
            return;
        }
        final C977190bQY c977190bQY = new C977190bQY(context, scene);
        concurrentHashMap.put(c977050bQK, c977190bQY);
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bQS
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                Iterator it = ((LinkedHashMap) c977190bQY.LIZLLL.LIZJ).values().iterator();
                while (it.hasNext()) {
                    ((AbstractC977160bQV) it.next()).LIZ();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C977190bQY c977190bQY2 = c977190bQY;
                Iterator it = ((LinkedHashMap) c977190bQY2.LIZLLL.LIZJ).values().iterator();
                while (it.hasNext()) {
                    ((AbstractC977160bQV) it.next()).LIZJ();
                }
                Iterator it2 = ((LinkedHashMap) c977190bQY2.LIZLLL.LIZLLL).values().iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((LinkedHashMap) ((C977360bQp) it2.next()).LIZJ.LIZJ).values().iterator();
                    while (it3.hasNext()) {
                        ((AbstractC977140bQT) it3.next()).LJIIIZ();
                    }
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C977190bQY c977190bQY2 = c977190bQY;
                Iterator it = ((LinkedHashMap) c977190bQY2.LIZLLL.LIZJ).values().iterator();
                while (it.hasNext()) {
                    ((AbstractC977160bQV) it.next()).LIZLLL();
                }
                Iterator it2 = ((LinkedHashMap) c977190bQY2.LIZLLL.LIZLLL).values().iterator();
                while (it2.hasNext()) {
                    Iterator it3 = ((LinkedHashMap) ((C977360bQp) it2.next()).LIZJ.LIZJ).values().iterator();
                    while (it3.hasNext()) {
                        ((AbstractC977140bQT) it3.next()).LJIIJ();
                    }
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C977190bQY c977190bQY2 = c977190bQY;
                Iterator it = ((LinkedHashMap) c977190bQY2.LIZLLL.LIZJ).values().iterator();
                while (it.hasNext()) {
                    ((AbstractC977160bQV) it.next()).LIZIZ();
                }
                for (C977360bQp c977360bQp : ((LinkedHashMap) c977190bQY2.LIZLLL.LIZLLL).values()) {
                    Iterator it2 = ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).values().iterator();
                    while (it2.hasNext()) {
                        ((AbstractC977140bQT) it2.next()).LJIIIIZZ();
                    }
                    ((LinkedHashMap) c977360bQp.LIZJ.LIZJ).clear();
                }
                ((LinkedHashMap) c977190bQY2.LIZLLL.LIZLLL).clear();
                ((LinkedHashMap) c977190bQY2.LIZLLL.LIZJ).clear();
                GuessLikePerfManager.LIZJ.remove(new C977050bQK(lifecycle, scene));
            }
        });
    }
}
