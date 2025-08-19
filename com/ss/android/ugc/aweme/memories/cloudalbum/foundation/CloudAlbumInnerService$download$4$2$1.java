package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C527570Kfo;
import cn.ever.cloud.sdk.api.DownloadApi;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$2$1", f = "CloudAlbumInnerService.kt", i = {}, l = {692}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CloudAlbumInnerService$download$4$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $albumId;
    public final /* synthetic */ String $assetId;
    public final /* synthetic */ Function3<EcTask, EcTaskItem, Continuation<? super Unit>, Object> $callback;
    public final /* synthetic */ Ref.ObjectRef<EcTask> $currentEcTask;
    public final /* synthetic */ Ref.ObjectRef<EcTaskItem> $currentEcTaskItem;
    public final /* synthetic */ C527570Kfo $mobMonitor;
    public final /* synthetic */ Mutex $mutex;
    public final /* synthetic */ DownloadApi $this_apply;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumInnerService$download$4$2$1(DownloadApi downloadApi, long j, String str, Mutex mutex, C527570Kfo c527570Kfo, Ref.ObjectRef<EcTaskItem> objectRef, Function3<? super EcTask, ? super EcTaskItem, ? super Continuation<? super Unit>, ? extends Object> function3, Ref.ObjectRef<EcTask> objectRef2, Continuation<? super CloudAlbumInnerService$download$4$2$1> continuation) {
        super(2, continuation);
        this.$this_apply = downloadApi;
        this.$albumId = j;
        this.$assetId = str;
        this.$mutex = mutex;
        this.$mobMonitor = c527570Kfo;
        this.$currentEcTaskItem = objectRef;
        this.$callback = function3;
        this.$currentEcTask = objectRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$download$4$2$1(this.$this_apply, this.$albumId, this.$assetId, this.$mutex, this.$mobMonitor, this.$currentEcTaskItem, this.$callback, this.$currentEcTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            Flow<EcTaskItem> itemState = this.$this_apply.getItemState(String.valueOf(this.$albumId), this.$assetId);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mutex, this.$mobMonitor, this.$currentEcTaskItem, this.$callback, this.$currentEcTask);
            this.label = 1;
            if (itemState.collect(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public final /* synthetic */ Mutex a;
        public final /* synthetic */ C527570Kfo b;
        public final /* synthetic */ Ref.ObjectRef<EcTaskItem> c;
        public final /* synthetic */ Function3<EcTask, EcTaskItem, Continuation<? super Unit>, Object> d;
        public final /* synthetic */ Ref.ObjectRef<EcTask> e;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Mutex mutex, C527570Kfo c527570Kfo, Ref.ObjectRef<EcTaskItem> objectRef, Function3<? super EcTask, ? super EcTaskItem, ? super Continuation<? super Unit>, ? extends Object> function3, Ref.ObjectRef<EcTask> objectRef2) {
            this.a = mutex;
            this.b = c527570Kfo;
            this.c = objectRef;
            this.d = function3;
            this.e = objectRef2;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(cn.ever.cloud.sdk.entity.EcTaskItem r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 248
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$download$4$2$1.AnonymousClass1.emit(cn.ever.cloud.sdk.entity.EcTaskItem, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
