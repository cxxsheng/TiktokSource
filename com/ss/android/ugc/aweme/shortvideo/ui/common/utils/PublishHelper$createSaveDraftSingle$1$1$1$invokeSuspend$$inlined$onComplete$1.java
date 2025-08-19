package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GEE;
import X.C758960Tj9;
import com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog;
import io.reactivex.SingleEmitter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onComplete$1", f = "PublishHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SingleEmitter $emitter$inlined;
    public final /* synthetic */ Object $it;
    public final /* synthetic */ BlankDialog $waitingDialog$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, BlankDialog blankDialog, SingleEmitter singleEmitter) {
        super(2, continuation);
        this.$it = obj;
        this.$waitingDialog$inlined = blankDialog;
        this.$emitter$inlined = singleEmitter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.$waitingDialog$inlined, this.$emitter$inlined);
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
            Object obj2 = this.$it;
            BlankDialog blankDialog = this.$waitingDialog$inlined;
            if (blankDialog != null) {
                Result.m1865boximpl(C758960Tj9.LIZ(blankDialog));
            }
            Intrinsics.checkNotNull(this.$emitter$inlined);
            C0GEE.LIZIZ(this.$emitter$inlined, obj2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
