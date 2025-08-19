package com.ss.android.ugc.aweme.album;

import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1", f = "MvChoosePhotoScene.kt", i = {}, l = {2390}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ ChooseMediaViewModel $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1(ChooseMediaViewModel chooseMediaViewModel, int i, Continuation<? super MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1> continuation) {
        super(2, continuation);
        this.$it = chooseMediaViewModel;
        this.$count = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MvChoosePhotoScene$initChooseListener$videoChooseListener$1$onSelectedImageCountChanged$1$1(this.$it, this.$count, continuation);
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
            MutableSharedFlow<Integer> mutableSharedFlow = this.$it.j;
            Integer numBoxInt = Boxing.boxInt(this.$count);
            this.label = 1;
            if (mutableSharedFlow.emit(numBoxInt, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
