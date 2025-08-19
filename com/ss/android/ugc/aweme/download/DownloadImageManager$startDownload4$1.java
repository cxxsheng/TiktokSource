package com.ss.android.ugc.aweme.download;

import com.GlobalProxyLancet;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload4$1", f = "DownloadImageManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DownloadImageManager$startDownload4$1 extends SuspendLambda implements Function2<ProducerScope<? super IndexedValue<? extends String>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<ImageUrlStruct> $images;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ DownloadImageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageManager$startDownload4$1(List<ImageUrlStruct> list, DownloadImageManager downloadImageManager, Continuation<? super DownloadImageManager$startDownload4$1> continuation) {
        super(2, continuation);
        this.$images = list;
        this.this$0 = downloadImageManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DownloadImageManager$startDownload4$1 downloadImageManager$startDownload4$1 = new DownloadImageManager$startDownload4$1(this.$images, this.this$0, continuation);
        downloadImageManager$startDownload4$1.L$0 = obj;
        return downloadImageManager$startDownload4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super IndexedValue<? extends String>> producerScope, Continuation<? super Unit> continuation) {
        return invoke2((ProducerScope<? super IndexedValue<String>>) producerScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProducerScope<? super IndexedValue<String>> producerScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            List<ImageUrlStruct> list = this.$images;
            DownloadImageManager downloadImageManager = this.this$0;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BuildersKt__Builders_commonKt.launch$default(producerScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DownloadImageManager$startDownload4$1$1$1((ImageUrlStruct) obj2, downloadImageManager, producerScope, i, null), 2, null);
                i = i2;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
