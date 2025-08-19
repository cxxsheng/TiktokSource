package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C1893940zHB;
import X.C1B9D;
import X.C2226908hE;
import X.C2227308hI;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.image.experiment.ABMLVideoImageCustomCache;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.FastLoadMoreComponent$onViewCreated$3$1", f = "FastLoadMoreComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FastLoadMoreComponent$onViewCreated$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C1B9D> $resultList;
    public int label;
    public final /* synthetic */ FastLoadMoreComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FastLoadMoreComponent$onViewCreated$3$1(List<? extends C1B9D> list, FastLoadMoreComponent fastLoadMoreComponent, Continuation<? super FastLoadMoreComponent$onViewCreated$3$1> continuation) {
        super(2, continuation);
        this.$resultList = list;
        this.this$0 = fastLoadMoreComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FastLoadMoreComponent$onViewCreated$3$1(this.$resultList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<C1B9D> list = this.$resultList;
            FastLoadMoreComponent fastLoadMoreComponent = this.this$0;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                UrlModel urlModelLJIILIIL = ((C1B9D) it.next()).LJIILIIL();
                if (((C1893940zHB) ABMLVideoImageCustomCache.LIZIZ.getValue()).LIZIZ()) {
                    str = "ml_video_image_cache";
                } else {
                    str = null;
                }
                fastLoadMoreComponent.getClass();
                if (urlModelLJIILIIL != null) {
                    C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModelLJIILIIL);
                    if (str != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZ);
                        lightenImageRequestBuilderLoad.callerId(fastLoadMoreComponent.LJIILIIL().getScene().getValue());
                        lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                        lightenImageRequestBuilderLoad.LJJJJI = str;
                        lightenImageRequestBuilderLoad.loadBitmap();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hELIZ);
                        lightenImageRequestBuilderLoad2.callerId(fastLoadMoreComponent.LJIILIIL().getScene().getValue());
                        lightenImageRequestBuilderLoad2.loadBitmap();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
