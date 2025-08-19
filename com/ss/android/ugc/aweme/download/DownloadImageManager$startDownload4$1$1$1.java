package com.ss.android.ugc.aweme.download;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload4$1$1$1", f = "DownloadImageManager.kt", i = {}, l = {BalanceExecutionNormalLow.ID, 161, 163}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DownloadImageManager$startDownload4$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ProducerScope<IndexedValue<String>> $$this$channelFlow;
    public final /* synthetic */ ImageUrlStruct $imageUrlStruct;
    public final /* synthetic */ int $index;
    public int label;
    public final /* synthetic */ DownloadImageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DownloadImageManager$startDownload4$1$1$1(ImageUrlStruct imageUrlStruct, DownloadImageManager downloadImageManager, ProducerScope<? super IndexedValue<String>> producerScope, int i, Continuation<? super DownloadImageManager$startDownload4$1$1$1> continuation) {
        super(2, continuation);
        this.$imageUrlStruct = imageUrlStruct;
        this.this$0 = downloadImageManager;
        this.$$this$channelFlow = producerScope;
        this.$index = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadImageManager$startDownload4$1$1$1(this.$imageUrlStruct, this.this$0, this.$$this$channelFlow, this.$index, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r7 = 3
            r5 = 2
            r6 = 1
            if (r0 == 0) goto L19
            if (r0 == r6) goto L50
            if (r0 == r5) goto L79
            if (r0 == r7) goto L79
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.ugc.aweme.ImageUrlStruct r0 = r8.$imageUrlStruct
            java.util.List<java.lang.String> r0 = r0.urlList
            r4 = 0
            if (r0 == 0) goto L65
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L65
            int r0 = r2.length()
            if (r0 == 0) goto L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.bytedance.common.utility.DigestUtils.md5Hex(r2)
            r1.append(r0)
            java.lang.String r0 = ".png"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.download.DownloadImageManager r0 = r8.this$0
            r8.label = r6
            java.lang.Object r9 = r0.LIZ(r2, r1, r4, r8)
            if (r9 != r3) goto L53
            return r3
        L50:
            kotlin.ResultKt.throwOnFailure(r9)
        L53:
            kotlinx.coroutines.channels.ProducerScope<kotlin.collections.IndexedValue<java.lang.String>> r2 = r8.$$this$channelFlow
            kotlin.collections.IndexedValue r1 = new kotlin.collections.IndexedValue
            int r0 = r8.$index
            r1.<init>(r0, r9)
            r8.label = r5
            java.lang.Object r0 = r2.send(r1, r8)
            if (r0 != r3) goto L7c
            return r3
        L65:
            kotlinx.coroutines.channels.ProducerScope<kotlin.collections.IndexedValue<java.lang.String>> r4 = r8.$$this$channelFlow
            kotlin.collections.IndexedValue r2 = new kotlin.collections.IndexedValue
            int r1 = r8.$index
            java.lang.String r0 = ""
            r2.<init>(r1, r0)
            r8.label = r7
            java.lang.Object r0 = r4.send(r2, r8)
            if (r0 != r3) goto L7c
            return r3
        L79:
            kotlin.ResultKt.throwOnFailure(r9)
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.download.DownloadImageManager$startDownload4$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
