package com.ss.android.ugc.aweme.xtab.newtab.preload.viewholder;

import O.O;
import X.C565920M1j;
import X.C925940a5t;
import X.C931970aFc;
import X.C932320aGB;
import X.C932530aGW;
import X.InterfaceC930530aDI;
import X.InterfaceC932330aGC;
import Y.ACallableS56S0300000_22;
import Y.AFunctionS455S0100000_22;
import android.os.Looper;
import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsLiveTabViewHolderPreloadProvider implements InterfaceC930530aDI {
    public static final Lazy<Scheduler> e = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(826));
    public final InterfaceC932330aGC a;
    public final CompositeDisposable b;
    public final SparseArray<LinkedList<RecyclerView.ViewHolder>> c;
    public final LinkedHashMap<Integer, C932320aGB> d;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
        new StringBuilder();
        C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", O.C(LLJLLIL(), ", release"));
        try {
            this.c.clear();
            this.d.clear();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xt.new10.pre1.vie.abs89", "rel", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e2);
        }
    }

    public final void LIZ() {
        LambdaObserver lambdaObserver;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJLLIL());
        sb.append(", preload");
        C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", StringBuilderCache.release(sb));
        if (isDisposed() || this.d.size() == 0) {
            return;
        }
        Collection<C932320aGB> collectionValues = this.d.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C932320aGB c932320aGB : collectionValues) {
            c932320aGB.dispose();
            AbsLiveTabViewHolderPreloadProvider absLiveTabViewHolderPreloadProvider = c932320aGB.c;
            if (absLiveTabViewHolderPreloadProvider.isDisposed()) {
                lambdaObserver = null;
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(absLiveTabViewHolderPreloadProvider.LLJLLIL());
                sb2.append(", preload work:");
                sb2.append(c932320aGB.a.LIZ);
                C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", StringBuilderCache.release(sb2));
                ALambdaS547S0200000_22 aLambdaS547S0200000_22 = new ALambdaS547S0200000_22(c932320aGB, absLiveTabViewHolderPreloadProvider, CameraPositionSearchWaitTime.DEFAULT);
                long j = c932320aGB.a.LIZJ;
                C925940a5t c925940a5t = Functions.LIZLLL;
                lambdaObserver = new LambdaObserver(c925940a5t, c925940a5t, Functions.LIZJ, c925940a5t);
                if (j <= 0) {
                    Observable.fromCallable(new ACallableS56S0300000_22(aLambdaS547S0200000_22, absLiveTabViewHolderPreloadProvider, lambdaObserver, 2)).subscribeOn(e.getValue()).subscribe(lambdaObserver);
                } else {
                    Observable.just(1).delay(j, TimeUnit.MILLISECONDS).map(new AFunctionS455S0100000_22(new ALambdaS245S0300000_22((Function0) aLambdaS547S0200000_22, (Function0<Unit>) absLiveTabViewHolderPreloadProvider, (AbsLiveTabViewHolderPreloadProvider) lambdaObserver, (LambdaObserver<Object>) 44), 20)).subscribeOn(e.getValue()).subscribe(lambdaObserver);
                }
                absLiveTabViewHolderPreloadProvider.b.add(lambdaObserver);
            }
            c932320aGB.b = lambdaObserver;
        }
    }

    public AbsLiveTabViewHolderPreloadProvider(InterfaceC932330aGC preloadHelper) {
        Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
        this.a = preloadHelper;
        this.b = new CompositeDisposable();
        this.c = new SparseArray<>();
        this.d = new LinkedHashMap<>();
    }

    public final void LIZIZ(C931970aFc config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C932320aGB c932320aGB = this.d.get(Integer.valueOf(config.LIZ));
        if (c932320aGB != null) {
            c932320aGB.dispose();
        }
        this.d.put(Integer.valueOf(config.LIZ), new C932320aGB(this, config));
    }

    public final void LIZJ(C932320aGB c932320aGB, boolean z) {
        C931970aFc c931970aFc = c932320aGB.a;
        LinkedList<RecyclerView.ViewHolder> linkedList = this.c.get(c931970aFc.LIZ);
        if (linkedList != null) {
            synchronized (linkedList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LLJLLIL());
                sb.append(", release, work:");
                sb.append(c932320aGB.a.LIZ);
                sb.append(", recycle:");
                sb.append(z);
                C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", StringBuilderCache.release(sb));
                if (!z) {
                    linkedList.clear();
                } else {
                    while (linkedList.size() > 0) {
                        RecyclerView.ViewHolder viewHolderPoll = linkedList.poll();
                        if (viewHolderPoll != null) {
                            this.a.LIZIZ(c931970aFc.LIZ, viewHolderPoll);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC930530aDI
    public final RecyclerView.ViewHolder bK0(int i, String bizType) {
        boolean z;
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        RecyclerView.ViewHolder viewHolderPoll = null;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return null;
        }
        LinkedList<RecyclerView.ViewHolder> linkedList = this.c.get(i);
        if (linkedList != null) {
            synchronized (linkedList) {
                viewHolderPoll = linkedList.poll();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LLJLLIL());
        sb.append(", getFromViewPool viewHolder: ");
        sb.append(viewHolderPoll);
        sb.append(", bizType:");
        sb.append(bizType);
        C932530aGW.LIZ("AbsLiveTabViewHolderPreloadProvider", StringBuilderCache.release(sb));
        if (viewHolderPoll != null) {
            z = true;
        } else {
            z = false;
        }
        C565920M1j.LIZ(i, bizType, z);
        return viewHolderPoll;
    }
}
