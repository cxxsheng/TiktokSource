package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C527570Kfo;
import X.C528780Khl;
import cn.ever.cloud.sdk.api.DownloadApi;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.entity.EcTaskReq;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$1", f = "CloudAlbumInnerService.kt", i = {1, 2}, l = {636, 641, 686}, m = "invokeSuspend", n = {"$this$onSuccess$iv", "$this$onFailure$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class CloudAlbumInnerService$download$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.LongRef $bytesTotal;
    public final /* synthetic */ Function3<EcTask, EcTaskItem, Continuation<? super Unit>, Object> $callback;
    public final /* synthetic */ List<String> $cloudAssetIds;
    public final /* synthetic */ List<C528780Khl> $cloudAssets;
    public final /* synthetic */ Ref.ObjectRef<EcTask> $currentEcTask;
    public final /* synthetic */ Ref.ObjectRef<EcTaskItem> $currentEcTaskItem;
    public final /* synthetic */ EcTaskReq $ecTaskReq;
    public final /* synthetic */ Ref.IntRef $extraFailedSize;
    public final /* synthetic */ List<EcTaskItem> $failedList;
    public final /* synthetic */ int $invalidItem;
    public final /* synthetic */ Ref.IntRef $itemTotal;
    public final /* synthetic */ long $localBytesDone;
    public final /* synthetic */ int $localItem;
    public final /* synthetic */ Ref.IntRef $localItemTotal;
    public final /* synthetic */ Ref.LongRef $localbytesTotal;
    public final /* synthetic */ C527570Kfo $mobMonitor;
    public final /* synthetic */ Mutex $mutex;
    public final /* synthetic */ String $taskKey;
    public final /* synthetic */ DownloadApi $this_apply;
    public Object L$0;
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$download$4$1(DownloadApi downloadApi, EcTaskReq ecTaskReq, Ref.IntRef intRef, C527570Kfo c527570Kfo, Mutex mutex, int i, int i2, Ref.IntRef intRef2, long j, Ref.LongRef longRef, List<EcTaskItem> list, Ref.ObjectRef<EcTask> objectRef, Function3<? super EcTask, ? super EcTaskItem, ? super Continuation<? super Unit>, ? extends Object> function3, Ref.ObjectRef<EcTaskItem> objectRef2, List<String> list2, List<C528780Khl> list3, CloudAlbumInnerService cloudAlbumInnerService, String str, Ref.IntRef intRef3, Ref.LongRef longRef2, Continuation<? super CloudAlbumInnerService$download$4$1> continuation) {
        super(2, continuation);
        this.$this_apply = downloadApi;
        this.$ecTaskReq = ecTaskReq;
        this.$extraFailedSize = intRef;
        this.$mobMonitor = c527570Kfo;
        this.$mutex = mutex;
        this.$invalidItem = i;
        this.$localItem = i2;
        this.$localItemTotal = intRef2;
        this.$localBytesDone = j;
        this.$localbytesTotal = longRef;
        this.$failedList = list;
        this.$currentEcTask = objectRef;
        this.$callback = function3;
        this.$currentEcTaskItem = objectRef2;
        this.$cloudAssetIds = list2;
        this.$cloudAssets = list3;
        this.this$0 = cloudAlbumInnerService;
        this.$taskKey = str;
        this.$itemTotal = intRef3;
        this.$bytesTotal = longRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$download$4$1(this.$this_apply, this.$ecTaskReq, this.$extraFailedSize, this.$mobMonitor, this.$mutex, this.$invalidItem, this.$localItem, this.$localItemTotal, this.$localBytesDone, this.$localbytesTotal, this.$failedList, this.$currentEcTask, this.$callback, this.$currentEcTaskItem, this.$cloudAssetIds, this.$cloudAssets, this.this$0, this.$taskKey, this.$itemTotal, this.$bytesTotal, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
