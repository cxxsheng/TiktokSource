package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload;

import X.C07W6;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility$openWithData$1", f = "PaidOpenSchemaWithDataAbility.kt", i = {0}, l = {174}, m = "invokeSuspend", n = {"bundle"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class PaidOpenSchemaWithDataAbility$openWithData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C07W6 $info;
    public Object L$0;
    public int label;
    public final /* synthetic */ PaidOpenSchemaWithDataAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidOpenSchemaWithDataAbility$openWithData$1(PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility, C07W6 c07w6, Continuation<? super PaidOpenSchemaWithDataAbility$openWithData$1> continuation) {
        super(2, continuation);
        this.this$0 = paidOpenSchemaWithDataAbility;
        this.$info = c07w6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaidOpenSchemaWithDataAbility$openWithData$1(this.this$0, this.$info, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                bundle = (Bundle) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.f = this.$info;
            bundle = new Bundle();
            PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility = this.this$0;
            String str = this.$info.LIZ;
            this.L$0 = bundle;
            this.label = 1;
            obj = paidOpenSchemaWithDataAbility.LIZJ(str, "openWithData", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS305S0300000_31(this.this$0, (Uri) obj, bundle, 1));
        return Unit.INSTANCE;
    }
}
