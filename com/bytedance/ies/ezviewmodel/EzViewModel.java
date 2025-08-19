package com.bytedance.ies.ezviewmodel;

import X.C2321208wR;
import X.C374360EfH;
import X.InterfaceC373960Eed;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes54.dex */
public class EzViewModel<S extends InterfaceC373960Eed> extends ViewModel {
    public final C374360EfH a;

    public final S Zk1() {
        return this.a.LIZIZ;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        CoroutineScopeKt.cancel$default(ViewModelKt.getViewModelScope(this), null, 1, null);
    }

    public EzViewModel(S initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.a = new C374360EfH(initialState, ViewModelKt.getViewModelScope(this));
    }

    public final void setState(Function1<? super S, ? extends S> reducer) {
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        C374360EfH c374360EfH = this.a;
        c374360EfH.getClass();
        S sInvoke = reducer.invoke(c374360EfH.LIZIZ);
        Intrinsics.checkNotNullParameter(sInvoke, "<set-?>");
        c374360EfH.LIZIZ = sInvoke;
        c374360EfH.LIZ.tryEmit(c374360EfH.LIZIZ);
    }

    public final <T> Job Yk1(Flow<? extends T> flow, CoroutineDispatcher coroutineDispatcher, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        CoroutineContext coroutineContext = coroutineDispatcher;
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        if (coroutineContext == null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return BuildersKt__Builders_commonKt.launch$default(viewModelScope, coroutineContext, null, new EzViewModel$collectOnViewModelScope$1(flow, action, null), 2, null);
    }

    public static Job al1(EzViewModel ezViewModel, final PropertyReference1Impl prop1, Function2 action) {
        ezViewModel.getClass();
        Intrinsics.checkNotNullParameter(prop1, "prop1");
        Intrinsics.checkNotNullParameter(action, "action");
        final SharedFlow<S> sharedFlow = ezViewModel.a.LIZJ;
        return ezViewModel.Yk1(FlowKt.distinctUntilChanged(new Flow<C2321208wR<Object>>() { // from class: com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super C2321208wR<Object>> flowCollector, Continuation continuation) {
                Object objCollect = sharedFlow.collect(new AnonymousClass2(flowCollector, prop1), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ KProperty1 b;

                @DebugMetadata(c = "com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2", f = "EzViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2$1, reason: invalid class name */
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
                        boolean r0 = r8 instanceof com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3e
                        r5 = r8
                        com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2$1 r5 = (com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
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
                        X.08wR r1 = new X.08wR
                        kotlin.reflect.KProperty1 r0 = r6.b
                        java.lang.Object r0 = r0.get(r7)
                        r1.<init>(r0)
                        r5.label = r3
                        java.lang.Object r0 = r2.emit(r1, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L3e:
                        com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2$1 r5 = new com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1$2$1
                        r5.<init>(r8)
                        goto L12
                    L44:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezviewmodel.EzViewModel$onEach$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }), null, new EzViewModel$onEach$2(action, null));
    }
}
