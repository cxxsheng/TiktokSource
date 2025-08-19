package com.bytedance.gamecp.cloudgame_impl.helper.performance;

import X.C197424125z;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper$injectParam2FC$1", f = "FeatureHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes16.dex */
public final class FeatureHelper$injectParam2FC$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $key;
    public final /* synthetic */ IFeatureService.FeatureType $type;
    public final /* synthetic */ String $value;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeatureHelper$injectParam2FC$1(String str, String str2, IFeatureService.FeatureType featureType, Continuation<? super FeatureHelper$injectParam2FC$1> continuation) {
        super(2, continuation);
        this.$key = str;
        this.$value = str2;
        this.$type = featureType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeatureHelper$injectParam2FC$1(this.$key, this.$value, this.$type, continuation);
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
            IFeatureService iFeatureService = FeatureHelper.h;
            C197424125z.LJFF(this.$key, this.$value, this.$type);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
