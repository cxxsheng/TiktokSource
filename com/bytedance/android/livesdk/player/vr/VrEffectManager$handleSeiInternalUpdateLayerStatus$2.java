package com.bytedance.android.livesdk.player.vr;

import X.C0ZNT;
import X.C902420ZLp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.livesdk.player.vr.VrEffectManager$handleSeiInternalUpdateLayerStatus$2", f = "VrEffectManager.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class VrEffectManager$handleSeiInternalUpdateLayerStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C902420ZLp $innerEffectInfo;
    public final /* synthetic */ boolean $isVrEnableNotPkOrMultiLink;
    public int label;
    public final /* synthetic */ C0ZNT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VrEffectManager$handleSeiInternalUpdateLayerStatus$2(C902420ZLp c902420ZLp, boolean z, C0ZNT c0znt, Continuation<? super VrEffectManager$handleSeiInternalUpdateLayerStatus$2> continuation) {
        super(2, continuation);
        this.$innerEffectInfo = c902420ZLp;
        this.$isVrEnableNotPkOrMultiLink = z;
        this.this$0 = c0znt;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VrEffectManager$handleSeiInternalUpdateLayerStatus$2(this.$innerEffectInfo, this.$isVrEnableNotPkOrMultiLink, this.this$0, continuation);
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
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.$innerEffectInfo.LJII == this.$isVrEnableNotPkOrMultiLink) {
            return Unit.INSTANCE;
        }
        Function0<Unit> function0 = this.this$0.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
