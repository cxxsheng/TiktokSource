package com.ss.android.ugc.pendant.core.manager;

import X.C1102220egD;
import X.C1128120fLz;
import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.pendant.core.manager.FloatLayerExecutor$layerInfo$1$onValueChanged$2$1", f = "FloatLayerExecutor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class FloatLayerExecutor$layerInfo$1$onValueChanged$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1128120fLz $it;
    public final /* synthetic */ PointF $newPosition;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatLayerExecutor$layerInfo$1$onValueChanged$2$1(C1128120fLz c1128120fLz, PointF pointF, Continuation<? super FloatLayerExecutor$layerInfo$1$onValueChanged$2$1> continuation) {
        super(2, continuation);
        this.$it = c1128120fLz;
        this.$newPosition = pointF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatLayerExecutor$layerInfo$1$onValueChanged$2$1(this.$it, this.$newPosition, continuation);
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
            if (this.$it.LIZIZ.getX() != this.$newPosition.x || this.$it.LIZIZ.getY() != this.$newPosition.y) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("view position：");
                sb.append(new PointF(this.$it.LIZIZ.getX(), this.$it.LIZIZ.getY()));
                sb.append(" newPosition ");
                sb.append(this.$newPosition);
                C1102220egD.LIZJ("FloatLayerExecutor", StringBuilderCache.release(sb));
                C1128120fLz c1128120fLz = this.$it;
                PointF pointF = this.$newPosition;
                c1128120fLz.LIZ(pointF.x, pointF.y, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
