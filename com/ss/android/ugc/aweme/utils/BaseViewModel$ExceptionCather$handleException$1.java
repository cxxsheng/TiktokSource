package com.ss.android.ugc.aweme.utils;

import X.C371640Eat;
import X.InterfaceC371780Eb7;
import X.InterfaceC371800Eb9;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import com.ss.android.ugc.aweme.utils.base.NormalRequestAction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$ExceptionCather$handleException$1", f = "MVVMExtension.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BaseViewModel$ExceptionCather$handleException$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Throwable $exception;
    public int label;
    public final /* synthetic */ BaseViewModel.ExceptionCather this$0;
    public final /* synthetic */ BaseViewModel this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseViewModel$ExceptionCather$handleException$1(BaseViewModel.ExceptionCather exceptionCather, BaseViewModel baseViewModel, Throwable th, Continuation<? super BaseViewModel$ExceptionCather$handleException$1> continuation) {
        super(2, continuation);
        this.this$0 = exceptionCather;
        this.this$1 = baseViewModel;
        this.$exception = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseViewModel$ExceptionCather$handleException$1(this.this$0, this.this$1, this.$exception, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.this$1, this.$exception, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.utils.BaseViewModel$ExceptionCather$handleException$1$1", f = "MVVMExtension.kt", i = {}, l = {218, 225, 232}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.utils.BaseViewModel$ExceptionCather$handleException$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Throwable $exception;
        public int label;
        public final /* synthetic */ BaseViewModel.ExceptionCather this$0;
        public final /* synthetic */ BaseViewModel this$1;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseViewModel.ExceptionCather exceptionCather, BaseViewModel baseViewModel, Throwable th, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = exceptionCather;
            this.this$1 = baseViewModel;
            this.$exception = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.this$1, this.$exception, continuation);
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
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                int i2 = C371640Eat.LIZ[this.this$0.a.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            this.this$1.al1().LIZJ = false;
                            Object obj2 = this.this$1;
                            if (obj2 instanceof NormalRequestAction) {
                                this.label = 3;
                                if (((NormalRequestAction) obj2).Hr() == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                    } else {
                        this.this$1.al1().LIZIZ = false;
                        Object obj3 = this.this$1;
                        if (obj3 instanceof InterfaceC371800Eb9) {
                            this.label = 2;
                            if (((InterfaceC371800Eb9) obj3).a41() == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    this.this$1.al1().LIZ = false;
                    Object obj4 = this.this$1;
                    if (obj4 instanceof InterfaceC371780Eb7) {
                        Throwable th = this.$exception;
                        this.label = 1;
                        if (((InterfaceC371780Eb7) obj4).zt(th, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }
}
