package com.bytedance.rts.foundation;

import X.C2333971GHo;
import X.C2333981GHp;
import X.C948920agx;
import X.C950050aim;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS176S0400000_22;
import kotlin.jvm.internal.ALambdaS185S0400000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class Promise<T> {
    public static final Companion LJ = new Companion();
    public PromiseStates LIZ;
    public T LIZIZ;
    public Object LIZJ;
    public final ArrayList<Function3<PromiseStates, T, Object, Unit>> LIZLLL;

    public final void runThenCallbacks() {
        C2333971GHo c2333971GHo;
        if (this.LIZ != PromiseStates.PENDING && (c2333971GHo = C950050aim.LIZ.get()) != null) {
            final C2333981GHp c2333981GHp = new C2333981GHp(new ALambdaS881S0100000_50((Promise) this, 118), c2333971GHo);
            ((LinkedList) c2333971GHo.LIZJ).add(c2333981GHp);
            AsyncStackHandler.postAtFrontOfQueue(c2333971GHo.LIZIZ, new Runnable() { // from class: X.1GHm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c2333981GHp.LJ.LIZIZ();
                }
            });
        }
    }

    /* renamed from: catch, reason: not valid java name */
    public final Promise<T> m626catch(Function1<Object, ? extends T> onrejected) {
        Intrinsics.checkNotNullParameter(onrejected, "onrejected");
        return catchInside(onrejected, null);
    }

    public final Promise<T> catchPromise(Function1<Object, ? extends Promise<? extends T>> onrejected) {
        Intrinsics.checkNotNullParameter(onrejected, "onrejected");
        return catchInside(null, onrejected);
    }

    public final void rejectInside(Object obj) {
        if (this.LIZ != PromiseStates.PENDING) {
            return;
        }
        Intrinsics.checkNotNull(obj);
        this.LIZJ = obj;
        this.LIZ = PromiseStates.REJECTED;
        runThenCallbacks();
    }

    public final void resolveInside(T t2) {
        if (this.LIZ != PromiseStates.PENDING) {
            return;
        }
        this.LIZIZ = t2;
        this.LIZ = PromiseStates.RESOLVED;
        runThenCallbacks();
    }

    public Promise(Function2<? super Function1<? super T, Unit>, ? super Function1<Object, Unit>, Unit> executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = PromiseStates.PENDING;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = new ArrayList<>();
        try {
            executor.invoke(new ALambdaS934S0100000_50(this, 102), new ALambdaS934S0100000_50(this, 103));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rts.fou.pro106", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            rejectInside(th);
        }
    }

    /* loaded from: classes16.dex */
    public static final class Companion {
        public static Promise LIZ(ArrayList values) {
            Intrinsics.checkNotNullParameter(values, "values");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ArrayList arrayList = new ArrayList(values.size());
            int iLIZ = C948920agx.LIZ(arrayList);
            int iLIZ2 = C948920agx.LIZ(arrayList);
            if (iLIZ < 0) {
                iLIZ += iLIZ2;
            }
            int iMin = Math.min(iLIZ, iLIZ2);
            if (arrayList.isEmpty()) {
                for (int i = 0; i < iLIZ2; i++) {
                    arrayList.add(null);
                }
            }
            while (arrayList.size() < iMin) {
                arrayList.add(null);
            }
            for (int iMin2 = Math.min(0, arrayList.size()); iMin2 < iMin; iMin2++) {
                arrayList.set(iMin2, null);
            }
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = values.size();
            return new Promise(new ALambdaS176S0400000_22(values, (ArrayList<Promise<Object>>) arrayList, (ArrayList<Object>) intRef, (Ref.IntRef) objectRef, (Ref.ObjectRef<Object>) 2));
        }
    }

    public final Promise<T> catchInside(Function1<Object, ? extends T> function1, Function1<Object, ? extends Promise<? extends T>> function12) {
        return new Promise<>(new ALambdaS185S0400000_50(this, function1, function12, this, 0));
    }

    public final <R> Promise<R> then(Function1<? super T, ? extends R> onfulfilled, Function1<Object, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(onfulfilled, "onfulfilled");
        return thenInside(onfulfilled, function1, null, null);
    }

    public final <R> Promise<R> thenPromiseOnfulfilled(Function1<? super T, ? extends Promise<? extends R>> onfulfilled, Function1<Object, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(onfulfilled, "onfulfilled");
        return thenInside(null, function1, onfulfilled, null);
    }

    public final <R> Promise<R> thenInside(final Function1<? super T, ? extends R> function1, final Function1<Object, ? extends R> function12, final Function1<? super T, ? extends Promise<? extends R>> function13, final Function1<Object, ? extends Promise<? extends R>> function14) {
        return new Promise<>(new Function2<Function1<? super R, ? extends Unit>, Function1<? super Object, ? extends Unit>, Unit>(this) { // from class: com.bytedance.rts.foundation.Promise.thenInside.1
            public final /* synthetic */ Promise<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Object obj, Function1<? super Object, ? extends Unit> function15) {
                final Function1 resolve = (Function1) obj;
                final Function1<? super Object, ? extends Unit> reject = function15;
                Intrinsics.checkNotNullParameter(resolve, "resolve");
                Intrinsics.checkNotNullParameter(reject, "reject");
                ArrayList<Function3<PromiseStates, T, Object, Unit>> arrayList = this.this$0.LIZLLL;
                final Function1<T, R> function16 = function1;
                final Function1<T, Promise<R>> function17 = function13;
                final Function1<Object, R> function18 = function12;
                final Function1<Object, Promise<R>> function19 = function14;
                C948920agx.LJIIJ(new Function3<PromiseStates, T, Object, Unit>() { // from class: com.bytedance.rts.foundation.Promise.thenInside.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(PromiseStates promiseStates, Object obj2, Object obj3) {
                        Promise<R> promiseInvoke;
                        PromiseStates state = promiseStates;
                        Intrinsics.checkNotNullParameter(state, "state");
                        try {
                            if (state == PromiseStates.RESOLVED) {
                                Function1<T, R> function110 = function16;
                                if (function110 != null) {
                                    if (obj2 == null) {
                                        resolve.invoke(function110.invoke(null));
                                    } else {
                                        resolve.invoke(function110.invoke(obj2));
                                    }
                                } else {
                                    Function1<T, Promise<R>> function111 = function17;
                                    if (function111 != null) {
                                        if (obj2 != null) {
                                            promiseInvoke = function111.invoke(obj2);
                                        } else {
                                            promiseInvoke = function111.invoke(null);
                                        }
                                        promiseInvoke.then(resolve, reject);
                                    }
                                }
                            } else {
                                Function1<Object, R> function112 = function18;
                                if (function112 == null) {
                                    if (function19 == null) {
                                        Function1<Object, Unit> function113 = reject;
                                        Intrinsics.checkNotNull(obj3);
                                        function113.invoke(obj3);
                                    } else {
                                        Function1<Object, Promise<R>> function114 = function19;
                                        Intrinsics.checkNotNull(function114);
                                        Intrinsics.checkNotNull(obj3);
                                        function114.invoke(obj3).then(resolve, reject);
                                    }
                                } else {
                                    Intrinsics.checkNotNull(obj3);
                                    resolve.invoke(function112.invoke(obj3));
                                }
                            }
                        } catch (Error e) {
                            CatcherTrace.reportThrowable(e, "c.b.rts.fou.Promise$thenInside$1$1", "inv1", "java/lang/Error", ProfileManager.VERSION);
                            reject.invoke(e);
                        }
                        return Unit.INSTANCE;
                    }
                }, arrayList);
                this.this$0.runThenCallbacks();
                return Unit.INSTANCE;
            }
        });
    }
}
