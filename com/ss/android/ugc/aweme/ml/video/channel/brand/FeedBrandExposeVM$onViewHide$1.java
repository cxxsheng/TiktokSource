package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.C1878720ysd;
import X.C2266471Dgg;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM$onViewHide$1", f = "FeedBrandExposeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class FeedBrandExposeVM$onViewHide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C2266471Dgg $exposeParam;
    public int label;
    public final /* synthetic */ FeedBrandExposeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBrandExposeVM$onViewHide$1(C2266471Dgg c2266471Dgg, FeedBrandExposeVM feedBrandExposeVM, Continuation<? super FeedBrandExposeVM$onViewHide$1> continuation) {
        super(2, continuation);
        this.$exposeParam = c2266471Dgg;
        this.this$0 = feedBrandExposeVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedBrandExposeVM$onViewHide$1(this.$exposeParam, this.this$0, continuation);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$exposeParam.LIZIZ);
            sb.append('_');
            sb.append(this.$exposeParam.LIZJ);
            String strRelease = StringBuilderCache.release(sb);
            C1878720ysd c1878720ysd = (C1878720ysd) ((LinkedHashMap) this.this$0.c).get(strRelease);
            if (c1878720ysd != null) {
                c1878720ysd.LIZ();
            }
            this.this$0.c.remove(strRelease);
            if (this.this$0.c.isEmpty()) {
                FeedBrandExposeVM feedBrandExposeVM = this.this$0;
                C2266471Dgg c2266471Dgg = this.$exposeParam;
                feedBrandExposeVM.dl1(c2266471Dgg.LIZ, c2266471Dgg.LJFF, c2266471Dgg.LJI);
            }
            Long l = (Long) ((LinkedHashMap) this.this$0.d).get(strRelease);
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue;
                    this.this$0.d.remove(strRelease);
                    FeedBrandExposeVM feedBrandExposeVM2 = this.this$0;
                    C2266471Dgg c2266471Dgg2 = this.$exposeParam;
                    feedBrandExposeVM2.getClass();
                    FeedBrandExposeVM.Yk1(jElapsedRealtime, c2266471Dgg2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
