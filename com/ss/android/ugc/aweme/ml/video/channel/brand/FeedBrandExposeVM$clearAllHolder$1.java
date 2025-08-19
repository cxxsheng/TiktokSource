package com.ss.android.ugc.aweme.ml.video.channel.brand;

import X.C1878720ysd;
import X.C2266471Dgg;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.brand.FeedBrandExposeVM$clearAllHolder$1", f = "FeedBrandExposeVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class FeedBrandExposeVM$clearAllHolder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedBrandExposeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBrandExposeVM$clearAllHolder$1(FeedBrandExposeVM feedBrandExposeVM, Continuation<? super FeedBrandExposeVM$clearAllHolder$1> continuation) {
        super(2, continuation);
        this.this$0 = feedBrandExposeVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedBrandExposeVM$clearAllHolder$1(this.this$0, continuation);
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
            C1878720ysd c1878720ysd = (C1878720ysd) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.this$0.c).values());
            if (c1878720ysd != null) {
                FeedBrandExposeVM feedBrandExposeVM = this.this$0;
                C2266471Dgg c2266471Dgg = c1878720ysd.LIZIZ;
                feedBrandExposeVM.dl1(c2266471Dgg.LIZ, c2266471Dgg.LJFF, c2266471Dgg.LJI);
            }
            Iterator it = ((LinkedHashMap) this.this$0.c).values().iterator();
            while (it.hasNext()) {
                ((C1878720ysd) it.next()).LIZ();
            }
            ((LinkedHashMap) this.this$0.c).clear();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
