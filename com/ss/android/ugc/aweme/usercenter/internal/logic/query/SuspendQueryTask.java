package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.C380830Epi;
import X.InterfaceC380860Epl;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UCCoroutineTools;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class SuspendQueryTask<V> implements InterfaceC380860Epl<V> {
    public final Function1<Continuation<? super V>, Object> LIZ;

    @Override // X.InterfaceC380860Epl
    public final Observable<V> LIZ() {
        Observable<V> observableCreate = Observable.create(new ObservableOnSubscribe(this) { // from class: com.ss.android.ugc.aweme.usercenter.internal.logic.query.SuspendQueryTask$getAsync$1
            public final /* synthetic */ SuspendQueryTask<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<V> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BuildersKt__Builders_commonKt.launch$default(UCCoroutineTools.LIZ(), new C380830Epi(CoroutineExceptionHandler.Key, emitter), null, new AnonymousClass1(this.LIZ, emitter, null), 2, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.query.SuspendQueryTask$getAsync$1$1", f = "SuspendQueryTask.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.usercenter.internal.logic.query.SuspendQueryTask$getAsync$1$1, reason: invalid class name */
            /* loaded from: classes53.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ ObservableEmitter<V> $emitter;
                public int label;
                public final /* synthetic */ SuspendQueryTask<V> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(SuspendQueryTask<V> suspendQueryTask, ObservableEmitter<V> observableEmitter, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = suspendQueryTask;
                    this.$emitter = observableEmitter;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$emitter, continuation);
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
                        Function1<Continuation<? super V>, Object> function1 = this.this$0.LIZ;
                        this.label = 1;
                        obj = function1.invoke(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.$emitter.onNext(obj);
                    this.$emitter.onComplete();
                    return Unit.INSTANCE;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SuspendQueryTask(Function1<? super Continuation<? super V>, ? extends Object> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
    }
}
