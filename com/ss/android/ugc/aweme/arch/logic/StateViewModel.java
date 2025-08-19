package com.ss.android.ugc.aweme.arch.logic;

import X.C08TW;
import X.C2277508pO;
import X.C2321308wS;
import X.C23454090v;
import X.C788130Up6;
import X.InterfaceC1037470czm;
import X.InterfaceC1038990d2E;
import X.InterfaceC1056560dUZ;
import X.InterfaceC374110Ees;
import X.InterfaceC829830WaA;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes18.dex */
public abstract class StateViewModel<S extends InterfaceC374110Ees> extends ViewModel implements InterfaceC1038990d2E {
    public S a;
    public Map<Class<? extends InterfaceC1037470czm>, InterfaceC1037470czm> b;
    public final MutableStateFlow<S> c;
    public final MutableLiveData<S> d;
    public InterfaceC1056560dUZ e;
    public final C23454090v<C08TW> f;

    public void Yk1() {
    }

    public boolean Zk1() {
        return true;
    }

    public abstract void cl1(C08TW c08tw);

    public boolean fl1() {
        return false;
    }

    public InterfaceC1037470czm hl1() {
        return null;
    }

    public final S bl1() {
        if (fl1()) {
            S value = this.d.getValue();
            if (value == null) {
                return this.c.getValue();
            }
            return value;
        }
        return this.c.getValue();
    }

    public final void kl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1056560dUZ interfaceC1056560dUZ = this.e;
        if (interfaceC1056560dUZ != null) {
            interfaceC1056560dUZ.onEventReceive(event);
        }
    }

    @Override // X.InterfaceC1038990d2E
    public final void tY0(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C23454090v<C08TW> c23454090v = this.f;
        c23454090v.getClass();
        c23454090v.LIZIZ.tryEmit(event);
    }

    @Override // X.InterfaceC1038990d2E
    public final void v6(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        cl1(event);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.arch.logic.StateViewModel$1", f = "StateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.arch.logic.StateViewModel$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C08TW, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ StateViewModel<S> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StateViewModel<S> stateViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = stateViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C08TW c08tw, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c08tw, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.cl1((C08TW) this.L$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final <T extends InterfaceC1037470czm> T al1(Class<T> cls) {
        T t2;
        Intrinsics.checkNotNullParameter(cls, "cls");
        Map<Class<? extends InterfaceC1037470czm>, InterfaceC1037470czm> map = this.b;
        if (map != null) {
            t2 = (T) map.get(cls);
        } else {
            t2 = null;
        }
        if (!(t2 instanceof InterfaceC1037470czm)) {
            return null;
        }
        return t2;
    }

    public final boolean dl1(PropertyReference1Impl prop) {
        Intrinsics.checkNotNullParameter(prop, "prop");
        return !Intrinsics.areEqual(prop.get(this.a), prop.get(this.c.getValue()));
    }

    public StateViewModel(S initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.a = initialState;
        this.c = StateFlowKt.MutableStateFlow(initialState);
        this.d = new MutableLiveData<>(initialState);
        C23454090v<C08TW> c23454090v = new C23454090v<>();
        this.f = c23454090v;
        if (Zk1()) {
            C23454090v.LIZ(c23454090v, null, ViewModelKt.getViewModelScope(this), new AnonymousClass1(this, null), 1);
        }
    }

    public void ll1(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        S value = this.c.getValue();
        this.a = value;
        S sInvoke = reducer.invoke(value);
        if (fl1()) {
            this.d.setValue(sInvoke);
        }
        this.c.tryEmit(sInvoke);
    }

    public final void il1(StateViewModel<?> parentViewModel) {
        Intrinsics.checkNotNullParameter(parentViewModel, "parentViewModel");
        Map linkedHashMap = parentViewModel.b;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
        }
        this.b = linkedHashMap;
        InterfaceC1037470czm interfaceC1037470czmHl1 = hl1();
        if (interfaceC1037470czmHl1 != null) {
            Class<?>[] interfaces = interfaceC1037470czmHl1.getClass().getInterfaces();
            Iterator it = ArrayIteratorKt.iterator(interfaces);
            boolean z = false;
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                if (InterfaceC1037470czm.class.isAssignableFrom(cls) && !Intrinsics.areEqual(InterfaceC1037470czm.class, cls)) {
                    Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.ss.android.ugc.aweme.arch.logic.DataProvider>");
                    linkedHashMap.put(cls, interfaceC1037470czmHl1);
                    z = true;
                }
            }
            if (interfaces.length == 1 && !z) {
                linkedHashMap.put(interfaceC1037470czmHl1.getClass(), interfaceC1037470czmHl1);
            }
        }
    }

    public final void el1(LifecycleOwner lifecycleOwner, Function1<? super S, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (fl1() && lifecycleOwner != null) {
            Transformations.distinctUntilChanged(this.d).observe(lifecycleOwner, new C2277508pO(new ALambdaS908S0100000_24(action, (Function1<? super GamecpSubscriberJsEvent, Unit>) 105)));
            return;
        }
        StateViewModel$observeViewState$2 stateViewModel$observeViewState$2 = new StateViewModel$observeViewState$2(action);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), EmptyCoroutineContext.INSTANCE, null, new StateViewModel$collectOnViewModelScope$1(this.c, stateViewModel$observeViewState$2, null), 2, null);
    }

    @Deprecated(message = "不建议用这种方式，建议监听renderState回调")
    public final void gl1(final PropertyReference1Impl prop1, Function2 action) {
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        final MutableStateFlow<S> mutableStateFlow = this.c;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), EmptyCoroutineContext.INSTANCE, null, new StateViewModel$collectOnViewModelScope$1(FlowKt.drop(FlowKt.distinctUntilChanged(new Flow<C2321308wS<Object>>() { // from class: com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super C2321308wS<Object>> flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new AnonymousClass2(flowCollector, prop1), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ KProperty1 b;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2", f = "StateViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, KProperty1 kProperty1) {
                    this.a = flowCollector;
                    this.b = kProperty1;
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3e
                        r5 = r8
                        com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L3e
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r3 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r3) goto L44
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r2 = r6.a
                        X.08wS r1 = new X.08wS
                        kotlin.reflect.KProperty1 r0 = r6.b
                        java.lang.Object r0 = r0.get(r7)
                        r1.<init>(r0)
                        r5.label = r3
                        java.lang.Object r0 = r2.emit(r1, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L3e:
                        com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1$2$1
                        r5.<init>(r8)
                        goto L12
                    L44:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.arch.logic.StateViewModel$onEachIgnoreFirst$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }), 1), new StateViewModel$onEachIgnoreFirst$2(action, null), null), 2, null);
    }

    public static void jl1(Class clazz, InterfaceC829830WaA ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(clazz, ability, lifecycleOwner);
    }
}
