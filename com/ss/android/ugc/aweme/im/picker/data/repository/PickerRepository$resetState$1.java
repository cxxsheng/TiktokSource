package com.ss.android.ugc.aweme.im.picker.data.repository;

import X.C0LU7;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.repository.PickerRepository$resetState$1", f = "PickerRepository.kt", i = {0, 1}, l = {191, 201}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class PickerRepository$resetState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ PickerRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRepository$resetState$1(PickerRepository pickerRepository, Continuation<? super PickerRepository$resetState$1> continuation) {
        super(2, continuation);
        this.this$0 = pickerRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PickerRepository$resetState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0LU7 c0lu7;
        Mutex mutex;
        C0LU7 c0lu72;
        Mutex mutex2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            c0lu72 = (C0LU7) this.L$1;
                            mutex2 = (Mutex) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            ((ArrayList) c0lu72.LIZJ).clear();
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0lu7 = (C0LU7) this.L$1;
                    mutex = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    c0lu7 = this.this$0;
                    mutex = c0lu7.LIZIZ;
                    this.L$0 = mutex;
                    this.L$1 = c0lu7;
                    this.label = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                ((ArrayList) c0lu72.LIZJ).clear();
                mutex.unlock(null);
                return Unit.INSTANCE;
            } finally {
            }
            ((ArrayList) c0lu7.LIZ).clear();
            mutex.unlock(null);
            c0lu72 = this.this$0;
            mutex2 = c0lu72.LIZLLL;
            this.L$0 = mutex2;
            this.L$1 = c0lu72;
            this.label = 2;
            if (mutex2.lock(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } finally {
        }
    }
}
