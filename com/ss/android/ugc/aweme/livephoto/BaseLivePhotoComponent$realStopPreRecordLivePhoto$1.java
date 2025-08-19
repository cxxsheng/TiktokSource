package com.ss.android.ugc.aweme.livephoto;

import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$realStopPreRecordLivePhoto$1", f = "BaseLivePhotoComponent.kt", i = {}, l = {438}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseLivePhotoComponent$realStopPreRecordLivePhoto$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Integer, Unit> $onDone;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseLivePhotoComponent$realStopPreRecordLivePhoto$1(BaseLivePhotoComponent<T> baseLivePhotoComponent, Function1<? super Integer, Unit> function1, Continuation<? super BaseLivePhotoComponent$realStopPreRecordLivePhoto$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLivePhotoComponent;
        this.$onDone = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLivePhotoComponent$realStopPreRecordLivePhoto$1(this.this$0, this.$onDone, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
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
            CukaieManifest.LJFF().d("livephoto stop pre record");
            BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1 baseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1 = new BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(2000L, baseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Integer num = (Integer) obj;
        this.this$0.o = true;
        Function1<Integer, Unit> function1 = this.$onDone;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -111;
        }
        function1.invoke(Boxing.boxInt(iIntValue));
        return Unit.INSTANCE;
    }
}
