package com.ss.android.ugc.aweme.livephoto;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1", f = "BaseLivePhotoComponent.kt", i = {}, l = {522}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1(BaseLivePhotoComponent<T> baseLivePhotoComponent, Continuation<? super BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLivePhotoComponent$realStopPreRecordLivePhoto$1$ret$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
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
            BaseLivePhotoComponent<T> baseLivePhotoComponent = this.this$0;
            this.L$0 = baseLivePhotoComponent;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            baseLivePhotoComponent.l0().getMediaController().stopRecord(new VEListener.VECallListener() { // from class: X.0G9e
                @Override // com.ss.android.vesdk.VEListener.VECallListener
                public final void onDone(int i2) {
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("livephoto try resume ret = ");
                    sb.append(i2);
                    sb.append(" object = ");
                    sb.append(this);
                    interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                    if (cancellableContinuationImpl.isActive()) {
                        Integer numValueOf = Integer.valueOf(i2);
                        CancellableContinuation<Integer> cancellableContinuation = cancellableContinuationImpl;
                        Result.m1866constructorimpl(numValueOf);
                        cancellableContinuation.resumeWith(numValueOf);
                    }
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
