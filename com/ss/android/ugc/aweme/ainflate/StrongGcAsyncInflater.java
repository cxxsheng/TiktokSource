package com.ss.android.ugc.aweme.ainflate;

import X.C1181500gk5;
import X.C673850QOm;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class StrongGcAsyncInflater extends C1181500gk5 implements ByteXGenericLifecycleObserver {
    public final CompositeDisposable e;
    public final Lazy f;

    @Override // X.C1180380giH
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.e.clear();
        LJFF();
        ComponentCallbacks2 componentCallbacks2 = this.a;
        if (componentCallbacks2 instanceof LifecycleOwner) {
            Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            ((LifecycleOwner) componentCallbacks2).getLifecycle().removeObserver(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StrongGcAsyncInflater(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = new CompositeDisposable();
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(26));
        if (activity instanceof LifecycleOwner) {
            ((LifecycleOwner) activity).getLifecycle().addObserver(this);
        }
    }

    public final void LJIIIZ(final C673850QOm target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.e.add(Completable.timer(this.c, TimeUnit.MILLISECONDS).subscribeOn((Scheduler) this.f.getValue()).subscribe(new Action() { // from class: X.0giG
            @Override // io.reactivex.functions.Action
            public final void run() {
                StrongGcAsyncInflater strongGcAsyncInflater = this.a;
                C673850QOm target2 = target;
                strongGcAsyncInflater.getClass();
                Intrinsics.checkNotNullParameter(target2, "target");
                if (!strongGcAsyncInflater.a.isFinishing() && !strongGcAsyncInflater.a.isDestroyed()) {
                    Iterator it = ((ArrayList) target2.LIZ).iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Object first = pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        int iIntValue2 = ((Number) first).intValue();
                        LinkedList<View> linkedList = strongGcAsyncInflater.b.get(Integer.valueOf(iIntValue2));
                        if (linkedList != null) {
                            if (linkedList.size() <= iIntValue) {
                                strongGcAsyncInflater.b.remove(Integer.valueOf(iIntValue2));
                            } else {
                                synchronized (linkedList) {
                                    int i = 0;
                                    while (true) {
                                        if (i >= iIntValue) {
                                            break;
                                        } else if (linkedList.poll() == null) {
                                            break;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
                strongGcAsyncInflater.LJFF();
            }
        }));
    }

    @Override // X.C1180380giH, X.AbstractC673860QOn
    public void LIZLLL(C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.a.isFinishing() && !this.a.isDestroyed()) {
            super.LIZLLL(target, j);
            LJIIIZ(target);
        }
    }
}
