package com.ixigua.create.publish.video.coverpick.other;

import X.C548210LVg;
import X.C548310LVq;
import X.InterfaceC548220LVh;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.VideoFrameCache$onCompleted$1", f = "VideoFrameCache.kt", i = {}, l = {BalanceExecutionNormalLow.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class VideoFrameCache$onCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $b;
    public final /* synthetic */ C548310LVq $key;
    public int label;
    public final /* synthetic */ VideoFrameCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameCache$onCompleted$1(VideoFrameCache videoFrameCache, C548310LVq c548310LVq, Bitmap bitmap, Continuation<? super VideoFrameCache$onCompleted$1> continuation) {
        super(2, continuation);
        this.this$0 = videoFrameCache;
        this.$key = c548310LVq;
        this.$b = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoFrameCache$onCompleted$1(this.this$0, this.$key, this.$b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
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
            C548210LVg c548210LVg = this.this$0.b;
            C548310LVq c548310LVq = this.$key;
            Bitmap bitmap = this.$b;
            this.label = 1;
            c548210LVg.getClass();
            if (BuildersKt.withContext(Dispatchers.getMain(), new MainThreadCache$setBitmap$2(c548210LVg, c548310LVq, bitmap, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        VideoFrameCache videoFrameCache = this.this$0;
        synchronized (videoFrameCache.d) {
            list = CollectionsKt___CollectionsKt.toList(videoFrameCache.d);
        }
        C548310LVq c548310LVq2 = this.$key;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC548220LVh) it.next()).LJIILLIIL(c548310LVq2);
        }
        return Unit.INSTANCE;
    }
}
