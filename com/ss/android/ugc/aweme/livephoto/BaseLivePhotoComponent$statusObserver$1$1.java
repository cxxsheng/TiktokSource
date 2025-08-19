package com.ss.android.ugc.aweme.livephoto;

import X.C0MDL;
import X.C691830QyA;
import X.C691970QyO;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$statusObserver$1$1", f = "BaseLivePhotoComponent.kt", i = {}, l = {130, 138, 151, 158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class BaseLivePhotoComponent$statusObserver$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LivePhotoState $it;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$statusObserver$1$1(LivePhotoState livePhotoState, BaseLivePhotoComponent<Object> baseLivePhotoComponent, Continuation<? super BaseLivePhotoComponent$statusObserver$1$1> continuation) {
        super(2, continuation);
        this.$it = livePhotoState;
        this.this$0 = baseLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLivePhotoComponent$statusObserver$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.T0();
                }
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        LivePhotoState livePhotoState = this.$it;
        if (livePhotoState != null) {
            switch (C691970QyO.LIZ[livePhotoState.ordinal()]) {
                case 1:
                    BaseLivePhotoComponent<Object> baseLivePhotoComponent = this.this$0;
                    this.label = 1;
                    if (baseLivePhotoComponent.O0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 2:
                    this.this$0.P0();
                    break;
                case 3:
                case 4:
                    BaseLivePhotoComponent<Object> baseLivePhotoComponent2 = this.this$0;
                    this.label = 2;
                    baseLivePhotoComponent2.getClass();
                    Object objWithContext = BuildersKt.withContext(C0MDL.LIZ, new BaseLivePhotoComponent$realTakeLivePhoto$2(baseLivePhotoComponent2, null), this);
                    if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        objWithContext = Unit.INSTANCE;
                    }
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 5:
                    if (this.this$0.p) {
                        BaseLivePhotoComponent<Object> baseLivePhotoComponent3 = this.this$0;
                        baseLivePhotoComponent3.E0(new ALambdaS900S0100000_16(baseLivePhotoComponent3, 302));
                        break;
                    }
                    break;
                case 6:
                    BaseLivePhotoComponent<Object> baseLivePhotoComponent4 = this.this$0;
                    if (baseLivePhotoComponent4.b.LIZLLL) {
                        this.label = 3;
                        if (baseLivePhotoComponent4.I0(false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.this$0.T0();
                        break;
                    }
                    break;
                case 7:
                    BaseLivePhotoComponent<Object> baseLivePhotoComponent5 = this.this$0;
                    this.label = 4;
                    if (baseLivePhotoComponent5.u0(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
            }
        }
        return Unit.INSTANCE;
        BaseLivePhotoComponent<Object> baseLivePhotoComponent6 = this.this$0;
        C691830QyA c691830QyA = baseLivePhotoComponent6.b;
        BuildersKt__Builders_commonKt.launch$default(baseLivePhotoComponent6.c, null, null, new BaseLivePhotoComponent$stopWithDelay$1(c691830QyA.LIZJ + c691830QyA.LIZIZ, baseLivePhotoComponent6, null), 3, null);
        return Unit.INSTANCE;
    }
}
