package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint;

import X.C0S1H;
import X.InterfaceC546680LPj;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$swapVideo$1", f = "StickPointVideoPresenter.kt", i = {0, 0}, l = {274}, m = "invokeSuspend", n = {"$this$launch", "ret"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class StickPointVideoPresenter$swapVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $from;
    public final /* synthetic */ InterfaceC546680LPj $listener;
    public final /* synthetic */ int $to;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ StickPointVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickPointVideoPresenter$swapVideo$1(StickPointVideoPresenter stickPointVideoPresenter, int i, int i2, InterfaceC546680LPj interfaceC546680LPj, Continuation<? super StickPointVideoPresenter$swapVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = stickPointVideoPresenter;
        this.$from = i;
        this.$to = i2;
        this.$listener = interfaceC546680LPj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StickPointVideoPresenter$swapVideo$1 stickPointVideoPresenter$swapVideo$1 = new StickPointVideoPresenter$swapVideo$1(this.this$0, this.$from, this.$to, this.$listener, continuation);
        stickPointVideoPresenter$swapVideo$1.L$0 = obj;
        return stickPointVideoPresenter$swapVideo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$swapVideo$1$1", f = "StickPointVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$swapVideo$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC546680LPj $listener;
        public final /* synthetic */ Ref.IntRef $ret;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC546680LPj interfaceC546680LPj, Ref.IntRef intRef, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listener = interfaceC546680LPj;
            this.$ret = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$listener, this.$ret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC546680LPj interfaceC546680LPj = this.$listener;
                if (interfaceC546680LPj != null) {
                    interfaceC546680LPj.LIZ(this.$ret.element);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$swapVideo$1$2", f = "StickPointVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter$swapVideo$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC546680LPj $listener;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InterfaceC546680LPj interfaceC546680LPj, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listener = interfaceC546680LPj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC546680LPj interfaceC546680LPj = this.$listener;
                if (interfaceC546680LPj != null) {
                    interfaceC546680LPj.onFailed();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Ref.IntRef intRef;
        int iLJJIIZI;
        int iLJIIJJI;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                intRef = (Ref.IntRef) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            intRef = new Ref.IntRef();
            C0S1H c0s1h = this.this$0.LIZ;
            int iLIZLLL = -1;
            if (c0s1h != null) {
                iLJJIIZI = c0s1h.LJJIIZI(this.$from, this.$to);
            } else {
                iLJJIIZI = -1;
            }
            intRef.element = iLJJIIZI;
            if (iLJJIIZI >= 0) {
                C0S1H c0s1h2 = this.this$0.LIZ;
                if (c0s1h2 != null) {
                    iLJIIJJI = c0s1h2.LJIIJJI();
                } else {
                    iLJIIJJI = -1;
                }
                intRef.element = iLJIIJJI;
                if (iLJIIJJI >= 0) {
                    C0S1H c0s1h3 = this.this$0.LIZ;
                    if (c0s1h3 != null) {
                        iLIZLLL = c0s1h3.LIZLLL();
                    }
                    intRef.element = iLIZLLL;
                }
            }
            if (intRef.element == 0) {
                StickPointVideoPresenter stickPointVideoPresenter = this.this$0;
                int i2 = this.$to;
                this.L$0 = coroutineScope;
                this.L$1 = intRef;
                this.label = 1;
                if (stickPointVideoPresenter.LJIILIIL(3, i2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass2(this.$listener, null), 2, null);
                return Unit.INSTANCE;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.$listener, intRef, null), 2, null);
        return Unit.INSTANCE;
    }
}
