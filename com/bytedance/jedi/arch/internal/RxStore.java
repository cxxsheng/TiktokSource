package com.bytedance.jedi.arch.internal;

import X.C0DWK;
import X.C2320671Flu;
import Y.AConsumerS137S0100000_50;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RxStore<S> implements C0DWK<S> {
    public final BehaviorSubject<S> LIZ;
    public final BehaviorSubject<Unit> LIZIZ;
    public final C2320671Flu<S> LIZJ;
    public final Observable<S> LIZLLL;

    @Override // X.C0DWK
    public final Observable<S> LIZ() {
        return this.LIZLLL;
    }

    @Override // X.C0DWK
    public final S getState() {
        S value = this.LIZ.getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    public final void LJ() {
        C2320671Flu<S> c2320671Flu = this.LIZJ;
        synchronized (c2320671Flu) {
            if (!c2320671Flu.LIZIZ.isEmpty()) {
                LinkedList<Function1<S, S>> linkedList = c2320671Flu.LIZIZ;
                c2320671Flu.LIZIZ = new LinkedList<>();
                if (linkedList != null) {
                    S state = getState();
                    Iterator<Function1<S, S>> it = linkedList.iterator();
                    while (it.hasNext()) {
                        state = it.next().invoke(state);
                    }
                    this.LIZ.onNext(state);
                }
            }
        }
    }

    /* renamed from: com.bytedance.jedi.arch.internal.RxStore$2, reason: invalid class name */
    /* loaded from: classes53.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, RxStore.class, "handleError", "handleError(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws Throwable {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) throws Throwable {
            Intrinsics.checkNotNullParameter(p0, "p0");
            this.receiver.getClass();
            while (p0.getCause() != null) {
                p0 = p0.getCause();
                if (p0 == null) {
                    return;
                }
            }
            if (p0 != null) {
                throw p0;
            }
        }
    }

    @Override // X.C0DWK
    public final void LIZIZ(Function1<? super S, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C2320671Flu<S> c2320671Flu = this.LIZJ;
        synchronized (c2320671Flu) {
            c2320671Flu.LIZ.add(block);
        }
        this.LIZIZ.onNext(Unit.INSTANCE);
    }

    @Override // X.C0DWK
    public final void LIZJ(Function1<? super S, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        this.LIZ.onNext(stateReducer.invoke(getState()));
    }

    @Override // X.C0DWK
    public final void LIZLLL(Function1<? super S, ? extends S> stateReducer) {
        Intrinsics.checkNotNullParameter(stateReducer, "stateReducer");
        C2320671Flu<S> c2320671Flu = this.LIZJ;
        synchronized (c2320671Flu) {
            c2320671Flu.LIZIZ.add(stateReducer);
        }
        this.LIZIZ.onNext(Unit.INSTANCE);
    }

    public RxStore(S initialState, Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        BehaviorSubject<S> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(initialState);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(initialState)");
        this.LIZ = behaviorSubjectCreateDefault;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        BehaviorSubject<Unit> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create<Unit>()");
        this.LIZIZ = behaviorSubjectCreate;
        this.LIZJ = new C2320671Flu<>();
        Observable<S> observableHide = behaviorSubjectCreateDefault.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "subject.hide()");
        this.LIZLLL = observableHide;
        Disposable disposableSubscribe = behaviorSubjectCreate.observeOn(scheduler).subscribe(new AConsumerS137S0100000_50((Object) new Function1<Unit, Unit>(this) { // from class: com.bytedance.jedi.arch.internal.RxStore.1
            public final /* synthetic */ RxStore<S> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                Function1<S, Unit> function1RemoveFirst;
                RxStore<S> rxStore = this.this$0;
                while (true) {
                    C2320671Flu<S> c2320671Flu = rxStore.LIZJ;
                    synchronized (c2320671Flu) {
                        if (c2320671Flu.LIZ.isEmpty()) {
                            function1RemoveFirst = null;
                        } else {
                            function1RemoveFirst = c2320671Flu.LIZ.removeFirst();
                        }
                    }
                    rxStore.LJ();
                    if (function1RemoveFirst == null) {
                        return Unit.INSTANCE;
                    }
                    function1RemoveFirst.invoke(rxStore.getState());
                }
            }
        }, 23), new AConsumerS137S0100000_50((Object) new AnonymousClass2(this), 24));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "flushQueueSubject.observ…ueues() }, ::handleError)");
        compositeDisposable.add(disposableSubscribe);
    }
}
