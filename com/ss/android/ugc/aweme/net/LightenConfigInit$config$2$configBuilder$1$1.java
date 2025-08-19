package com.ss.android.ugc.aweme.net;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.net.LightenConfigInit$config$2$configBuilder$1$1", f = "LightenConfigInit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LightenConfigInit$config$2$configBuilder$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isSucceed;
    public final /* synthetic */ JSONObject $jsonObject;
    public int label;
    public final /* synthetic */ LightenConfigInit this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightenConfigInit$config$2$configBuilder$1$1(LightenConfigInit lightenConfigInit, boolean z, JSONObject jSONObject, Continuation<? super LightenConfigInit$config$2$configBuilder$1$1> continuation) {
        super(2, continuation);
        this.this$0 = lightenConfigInit;
        this.$isSucceed = z;
        this.$jsonObject = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LightenConfigInit$config$2$configBuilder$1$1(this.this$0, this.$isSucceed, this.$jsonObject, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LightenConfigInit lightenConfigInit = this.this$0;
            boolean z = this.$isSucceed;
            JSONObject jSONObject = this.$jsonObject;
            lightenConfigInit.getClass();
            LightenConfigInit.LIZIZ(jSONObject, z);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
