package com.ss.android.ugc.aweme.mvp;

import X.AbstractC1023460cdB;
import X.C1020330cY8;
import X.C1020380cYD;
import X.C1020740cYn;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1020390cYE;
import X.InterfaceC410620Fwf;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.presenter.b;
import com.ss.android.ugc.aweme.handler.TetrisChain;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.handler.TetrisHandlerLogger;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes17.dex */
public abstract class TetrisBaseListModel<PARAM extends InterfaceC1020390cYE, DATA, ITEM, MODEL extends b<ITEM, DATA>> extends AbstractC1023460cdB<ITEM, DATA> implements CoroutineScope {
    public static final C1020380cYD Companion = new Object() { // from class: X.0cYD
    };
    public final MutableSharedFlow<C1020750cYo<DATA>> dataFlow;
    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> notifyErrorListenerHandler;
    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> notifyListenerHandler;
    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> notifySuccessListenerHandler;
    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> resetStateHandler;
    public boolean enableLogger = true;
    public final Lazy requestHandlers$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23((TetrisBaseListModel) this, 421));
    public final Lazy responseHandlers$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23((TetrisBaseListModel) this, 422));

    public abstract List<InterfaceC1020310cY6<PARAM, MODEL>> LJJIIJ();

    public abstract List<InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>> LJJIIZ();

    public final void LJJIJIIJIL() {
        this.enableLogger = false;
    }

    public final MutableSharedFlow<C1020750cYo<DATA>> LJIILIIL() {
        return this.dataFlow;
    }

    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> LJIILL() {
        return this.notifyErrorListenerHandler;
    }

    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> LJIIZILJ() {
        return this.notifyListenerHandler;
    }

    public final InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL> LJIJJ() {
        return this.notifySuccessListenerHandler;
    }

    public TetrisHandlerLogger LJJII() {
        return new TetrisHandlerLogger("TetrisBaseListModel");
    }

    public CoroutineContext getCoroutineContext() {
        return C1020330cY8.LIZ.d;
    }

    public final TetrisHandlerLogger LJIIJJI() {
        TetrisHandlerLogger tetrisHandlerLoggerLJJII = LJJII();
        tetrisHandlerLoggerLJJII.LIZIZ = this.enableLogger;
        return tetrisHandlerLoggerLJJII;
    }

    public final List<InterfaceC1020310cY6<PARAM, MODEL>> LJIL() {
        return (List) this.requestHandlers$delegate.getValue();
    }

    public TetrisBaseListModel() {
        MutableSharedFlow<C1020750cYo<DATA>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, UserPublishActiveness.INVALID_VALUE, null, 5, null);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new TetrisBaseListModel$dataFlow$1$1(mutableSharedFlowMutableSharedFlow$default, this, null), 3, null);
        this.dataFlow = mutableSharedFlowMutableSharedFlow$default;
        this.resetStateHandler = (InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>) new InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>(this) { // from class: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$resetStateHandler$1
            public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

            @Override // X.InterfaceC1020310cY6
            public CoroutineDispatcher dispatcher() {
                return null;
            }

            {
                this.this$0 = this;
            }

            @Override // X.InterfaceC1020310cY6
            public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return true;
            }

            @Override // X.InterfaceC1020310cY6
            public Object handle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
                this.this$0.resetLoadingStatus(null);
                Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
        this.notifyErrorListenerHandler = (InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>) new InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>(this) { // from class: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$notifyErrorListenerHandler$1
            public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

            @Override // X.InterfaceC1020310cY6
            public CoroutineDispatcher dispatcher() {
                return null;
            }

            {
                this.this$0 = this;
            }

            @Override // X.InterfaceC1020310cY6
            public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return true;
            }

            @Override // X.InterfaceC1020310cY6
            public Object handle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
                C1020750cYo<DATA> c1020750cYoRequest = interfaceC1020340cY9.request();
                if (!C1020740cYn.LIZJ(c1020750cYoRequest)) {
                    this.this$0.resetLoadingStatus(null);
                    Exception exc = c1020750cYoRequest.LIZIZ;
                    Intrinsics.checkNotNull(exc);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                    for (InterfaceC410620Fwf interfaceC410620Fwf : this.this$0.mNotifyListeners) {
                        Exception exc2 = c1020750cYoRequest.LIZIZ;
                        Intrinsics.checkNotNull(exc2);
                        interfaceC410620Fwf.onFailed(exc2);
                    }
                    return Unit.INSTANCE;
                }
                Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
        this.notifySuccessListenerHandler = (InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>) new InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>(this) { // from class: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$notifySuccessListenerHandler$1
            public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

            @Override // X.InterfaceC1020310cY6
            public CoroutineDispatcher dispatcher() {
                return null;
            }

            {
                this.this$0 = this;
            }

            @Override // X.InterfaceC1020310cY6
            public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return true;
            }

            @Override // X.InterfaceC1020310cY6
            public Object handle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
                C1020750cYo<DATA> c1020750cYoRequest = interfaceC1020340cY9.request();
                this.this$0.resetLoadingStatus(C1020740cYn.LIZ(c1020750cYoRequest));
                if (C1020740cYn.LIZJ(c1020750cYoRequest)) {
                    Iterator<InterfaceC410620Fwf> it = this.this$0.mNotifyListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.notifyListenerHandler = (InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>) new InterfaceC1020310cY6<C1020750cYo<DATA>, MODEL>(this) { // from class: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$notifyListenerHandler$1
            public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

            @Override // X.InterfaceC1020310cY6
            public CoroutineDispatcher dispatcher() {
                return null;
            }

            {
                this.this$0 = this;
            }

            @Override // X.InterfaceC1020310cY6
            public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                return true;
            }

            @Override // X.InterfaceC1020310cY6
            public Object handle(InterfaceC1020340cY9<C1020750cYo<DATA>, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
                C1020750cYo<DATA> c1020750cYoRequest = interfaceC1020340cY9.request();
                this.this$0.resetLoadingStatus(null);
                if (!C1020740cYn.LIZJ(c1020750cYoRequest)) {
                    Exception exc = c1020750cYoRequest.LIZIZ;
                    Intrinsics.checkNotNull(exc);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                    for (InterfaceC410620Fwf interfaceC410620Fwf : this.this$0.mNotifyListeners) {
                        Exception exc2 = c1020750cYoRequest.LIZIZ;
                        Intrinsics.checkNotNull(exc2);
                        interfaceC410620Fwf.onFailed(exc2);
                    }
                } else {
                    Iterator<InterfaceC410620Fwf> it = this.this$0.mNotifyListeners.iterator();
                    while (it.hasNext()) {
                        it.next().onSuccess();
                    }
                }
                Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
                if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZ;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public C1020750cYo<DATA> LJJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C1020740cYn.LIZIZ(msg);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadLatestList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw new RuntimeException("loadLatestList can not be called now, use loadLatestHandler instead");
    }

    @Override // X.AbstractC1023460cdB
    public void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw new RuntimeException("loadMoreList can not be called now, use loadMoreHandler instead");
    }

    @Override // X.AbstractC1023460cdB
    public void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw new RuntimeException("refreshList can not be called now, use refreshHandler instead");
    }

    public final class QueryTypeHandler extends TetrisHandlerGroup<PARAM, MODEL> {
        public final int queryType;

        @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
        public boolean canHandle(InterfaceC1020340cY9<PARAM, MODEL> chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            if (chain.LIZIZ().getListQueryType() == this.queryType) {
                return true;
            }
            return false;
        }

        public QueryTypeHandler(int i) {
            super(false);
            this.queryType = i;
        }
    }

    @Override // X.C0G80
    public boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length != 1 || !(params[0] instanceof InterfaceC1020390cYE)) {
            return false;
        }
        return true;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(this, msg, null), 3, null);
    }

    @Override // X.AbstractC1023460cdB, X.C0G80
    public boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type PARAM of com.ss.android.ugc.aweme.mvp.TetrisBaseListModel");
        LJJIIZI((InterfaceC1020390cYE) obj);
        return true;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleMsg$1", f = "TetrisBaseListModel.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleMsg$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Message $msg;
        public int label;
        public final /* synthetic */ TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> tetrisBaseListModel, Message message, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = tetrisBaseListModel;
            this.$msg = message;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$msg, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                TetrisBaseListModel<PARAM, DATA, ITEM, MODEL> tetrisBaseListModel = this.this$0;
                C1020750cYo<DATA> c1020750cYoLJJI = tetrisBaseListModel.LJJI(this.$msg);
                this.label = 1;
                if (tetrisBaseListModel.LJJ(c1020750cYoLJJI, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public void LJJIIZI(InterfaceC1020390cYE param) {
        Intrinsics.checkNotNullParameter(param, "param");
        int iLIZ = 1;
        this.mIsLoading = true;
        if (!isDataEmpty()) {
            iLIZ = param.LIZ();
        }
        this.mListQueryType = iLIZ;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C2432821(this, param, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$sendRequest$1", f = "TetrisBaseListModel.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$sendRequest$1, reason: invalid class name and case insensitive filesystem */
    public final class C2432821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC1020390cYE $param;
        public int label;
        public final /* synthetic */ TetrisBaseListModel<InterfaceC1020390cYE, Object, Object, AbstractC1023460cdB<Object, Object>> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2432821(TetrisBaseListModel<InterfaceC1020390cYE, Object, Object, AbstractC1023460cdB<Object, Object>> tetrisBaseListModel, InterfaceC1020390cYE interfaceC1020390cYE, Continuation<? super C2432821> continuation) {
            super(2, continuation);
            this.this$0 = tetrisBaseListModel;
            this.$param = interfaceC1020390cYE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2432821(this.this$0, this.$param, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                List<InterfaceC1020310cY6<PARAM, MODEL>> listLJIL = this.this$0.LJIL();
                InterfaceC1020390cYE interfaceC1020390cYE = this.$param;
                TetrisBaseListModel<InterfaceC1020390cYE, Object, Object, AbstractC1023460cdB<Object, Object>> tetrisBaseListModel = this.this$0;
                Intrinsics.checkNotNull(tetrisBaseListModel, "null cannot be cast to non-null type MODEL of com.ss.android.ugc.aweme.mvp.TetrisBaseListModel");
                TetrisChain tetrisChain = new TetrisChain(listLJIL, interfaceC1020390cYE, tetrisBaseListModel, 0, this.this$0.LJIIJJI(), 24);
                InterfaceC1020390cYE interfaceC1020390cYE2 = this.$param;
                this.label = 1;
                if (tetrisChain.LIZ(interfaceC1020390cYE2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJ(X.C1020750cYo<DATA> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleInner$1
            r8 = r12
            if (r0 == 0) goto L69
            r4 = r14
            com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleInner$1 r4 = (com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleInner$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r4.label = r2
        L13:
            java.lang.Object r3 = r4.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L3d
            if (r0 != r2) goto L6f
            java.lang.Object r10 = r4.L$1
            com.ss.android.ugc.aweme.handler.TetrisHandlerLogger r10 = (com.ss.android.ugc.aweme.handler.TetrisHandlerLogger) r10
            java.lang.Object r0 = r4.L$0
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            kotlin.ResultKt.throwOnFailure(r3)
        L2b:
            int r1 = r0.mListQueryType
            r0 = 4
            if (r1 != r0) goto L37
            r0 = 0
            r10.LJ(r0)
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            if (r1 != r2) goto L34
            r10.LJ(r2)
            goto L34
        L3d:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.aweme.handler.TetrisHandlerLogger r10 = r8.LJIIJJI()
            com.ss.android.ugc.aweme.handler.TetrisChain r5 = new com.ss.android.ugc.aweme.handler.TetrisChain
            kotlin.Lazy r0 = r8.responseHandlers$delegate
            java.lang.Object r6 = r0.getValue()
            java.util.List r6 = (java.util.List) r6
            java.lang.String r0 = "null cannot be cast to non-null type MODEL of com.ss.android.ugc.aweme.mvp.TetrisBaseListModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            r9 = 0
            r11 = 24
            r7 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r4.L$0 = r8
            r4.L$1 = r10
            r4.label = r2
            java.lang.Object r0 = r5.LIZ(r7, r4)
            if (r0 != r1) goto L67
            return r1
        L67:
            r0 = r8
            goto L2b
        L69:
            com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleInner$1 r4 = new com.ss.android.ugc.aweme.mvp.TetrisBaseListModel$handleInner$1
            r4.<init>(r8, r14)
            goto L13
        L6f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mvp.TetrisBaseListModel.LJJ(X.0cYo, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
