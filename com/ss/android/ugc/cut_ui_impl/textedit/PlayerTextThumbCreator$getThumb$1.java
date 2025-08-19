package com.ss.android.ugc.cut_ui_impl.textedit;

import X.C1378270lrS;
import X.C973010bJo;
import X.C973020bJp;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.cut_ui_impl.textedit.PlayerTextThumbCreator$getThumb$1", f = "PlayerTextThumbCreator.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PlayerTextThumbCreator$getThumb$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $height;
    public final /* synthetic */ int[] $timeAry;
    public final /* synthetic */ int $width;
    public int label;
    public final /* synthetic */ C973010bJo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerTextThumbCreator$getThumb$1(C973010bJo c973010bJo, int[] iArr, int i, int i2, Continuation<? super PlayerTextThumbCreator$getThumb$1> continuation) {
        super(2, continuation);
        this.this$0 = c973010bJo;
        this.$timeAry = iArr;
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerTextThumbCreator$getThumb$1(this.this$0, this.$timeAry, this.$width, this.$height, continuation);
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
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1378270lrS c1378270lrS = this.this$0.LIZLLL;
        Intrinsics.checkNotNull(c1378270lrS);
        c1378270lrS.LJIIJ(this.$timeAry, this.$width, this.$height, new C973020bJp(this.this$0));
        return Unit.INSTANCE;
    }
}
