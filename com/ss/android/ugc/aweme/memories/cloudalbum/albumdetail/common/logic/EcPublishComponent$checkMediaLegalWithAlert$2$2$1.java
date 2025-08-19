package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C0K3V;
import X.C1403505Uo;
import X.C501180JeL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$checkMediaLegalWithAlert$2$2$1", f = "EcPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class EcPublishComponent$checkMediaLegalWithAlert$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isSinglePublish;
    public final /* synthetic */ C0K3V $it;
    public final /* synthetic */ MyMediaModel $mediaModel;
    public final /* synthetic */ CancellableContinuation<Boolean> $ret;
    public int label;
    public final /* synthetic */ EcPublishComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EcPublishComponent$checkMediaLegalWithAlert$2$2$1(boolean z, EcPublishComponent ecPublishComponent, C0K3V c0k3v, MyMediaModel myMediaModel, CancellableContinuation<? super Boolean> cancellableContinuation, Continuation<? super EcPublishComponent$checkMediaLegalWithAlert$2$2$1> continuation) {
        super(2, continuation);
        this.$isSinglePublish = z;
        this.this$0 = ecPublishComponent;
        this.$it = c0k3v;
        this.$mediaModel = myMediaModel;
        this.$ret = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcPublishComponent$checkMediaLegalWithAlert$2$2$1(this.$isSinglePublish, this.this$0, this.$it, this.$mediaModel, this.$ret, continuation);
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
            if (this.$isSinglePublish) {
                EcPublishComponent ecPublishComponent = this.this$0;
                C1403505Uo.LIZIZ(ecPublishComponent.d, this.$it.LJ, (int) ((AvAlbumModel) ecPublishComponent.k.getValue()).x1, (int) ((AvAlbumModel) this.this$0.k.getValue()).y1, -1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcPublishComponent check video ");
            sb.append(this.$mediaModel.getFileLocalUriPath());
            sb.append(" result : failed, reason = ");
            sb.append(this.$it.LJ);
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            CancellableContinuation<Boolean> cancellableContinuation = this.$ret;
            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
            Result.m1866constructorimpl(boolBoxBoolean);
            cancellableContinuation.resumeWith(boolBoxBoolean);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
