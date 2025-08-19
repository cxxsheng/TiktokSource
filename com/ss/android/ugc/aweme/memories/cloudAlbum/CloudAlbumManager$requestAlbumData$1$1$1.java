package com.ss.android.ugc.aweme.memories.cloudAlbum;

import X.C0GFX;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumData;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1", f = "CloudAlbumManager.kt", i = {0, 1, 1, 1, 2, 2}, l = {131, 140, 148, 151}, m = "invokeSuspend", n = {"$this$launch", "duration", "localAlbumData", "start", "duration", "localAlbumData"}, s = {"L$0", "L$0", "L$1", "J$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class CloudAlbumManager$requestAlbumData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function3<C0GFX, List<C0GFX>, Boolean, Unit> $callback;
    public final /* synthetic */ boolean $isLoadMore;
    public final /* synthetic */ ICloudAlbumService $this_apply;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CloudAlbumManager$requestAlbumData$1$1$1(ICloudAlbumService iCloudAlbumService, boolean z, Function3<? super C0GFX, ? super List<C0GFX>, ? super Boolean, Unit> function3, Continuation<? super CloudAlbumManager$requestAlbumData$1$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = iCloudAlbumService;
        this.$isLoadMore = z;
        this.$callback = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloudAlbumManager$requestAlbumData$1$1$1 cloudAlbumManager$requestAlbumData$1$1$1 = new CloudAlbumManager$requestAlbumData$1$1$1(this.$this_apply, this.$isLoadMore, this.$callback, continuation);
        cloudAlbumManager$requestAlbumData$1$1$1.L$0 = obj;
        return cloudAlbumManager$requestAlbumData$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1$1", f = "CloudAlbumManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<C0GFX, List<C0GFX>, Boolean, Unit> $callback;
        public final /* synthetic */ EcAlbumData $cloudAlbums;
        public final /* synthetic */ Ref.LongRef $duration;
        public final /* synthetic */ boolean $isLoadMore;
        public final /* synthetic */ Ref.ObjectRef<C0GFX> $localAlbumData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(EcAlbumData ecAlbumData, Function3<? super C0GFX, ? super List<C0GFX>, ? super Boolean, Unit> function3, Ref.ObjectRef<C0GFX> objectRef, Ref.LongRef longRef, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cloudAlbums = ecAlbumData;
            this.$callback = function3;
            this.$localAlbumData = objectRef;
            this.$duration = longRef;
            this.$isLoadMore = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cloudAlbums, this.$callback, this.$localAlbumData, this.$duration, this.$isLoadMore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            EcAlbumResult ecAlbumResult;
            String nextCursor;
            ArrayList arrayList;
            boolean hasMore;
            int size;
            String errorMsg;
            List<EcAlbumModel> albumList;
            List<EcAlbumModel> albumList2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int i = 0;
                CloudAlbumManager.LIZLLL = false;
                EcAlbumData ecAlbumData = this.$cloudAlbums;
                Integer numBoxInt = null;
                if (ecAlbumData != null) {
                    ecAlbumResult = ecAlbumData.getEcAlbumResult();
                } else {
                    ecAlbumResult = null;
                }
                CloudAlbumManager cloudAlbumManager = CloudAlbumManager.LIZ;
                if (ecAlbumResult == null || (nextCursor = ecAlbumResult.getNextCursor()) == null) {
                    cloudAlbumManager.getClass();
                    nextCursor = CloudAlbumManager.LIZJ;
                }
                cloudAlbumManager.getClass();
                CloudAlbumManager.LIZJ = nextCursor;
                if (ecAlbumResult != null && (albumList2 = ecAlbumResult.getAlbumList()) != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumList2, 10));
                    for (EcAlbumModel ecAlbumModel : albumList2) {
                        arrayList.add(new C0GFX(MemoriesEntranceType.CLOUD, ecAlbumModel.getCoverPath(), ecAlbumModel.getCoverUrl(), ecAlbumModel.getCoverAssetId(), ecAlbumModel.getAlbumId(), ecAlbumModel.getAlbumName()));
                    }
                } else {
                    arrayList = null;
                }
                Function3<C0GFX, List<C0GFX>, Boolean, Unit> function3 = this.$callback;
                C0GFX c0gfx = this.$localAlbumData.element;
                if (ecAlbumResult != null) {
                    hasMore = ecAlbumResult.getHasMore();
                } else {
                    hasMore = false;
                }
                function3.invoke(c0gfx, arrayList, Boxing.boxBoolean(hasMore));
                CloudAlbumManager cloudAlbumManager2 = CloudAlbumManager.LIZ;
                int i2 = 1;
                if (ecAlbumResult == null) {
                    i = 1;
                }
                long j = this.$duration.element;
                int errorCode = -1;
                if (ecAlbumResult != null && (albumList = ecAlbumResult.getAlbumList()) != null) {
                    size = albumList.size();
                } else {
                    size = -1;
                }
                if (this.$isLoadMore) {
                    i2 = 2;
                }
                if (ecAlbumResult == null) {
                    EcAlbumData ecAlbumData2 = this.$cloudAlbums;
                    if (ecAlbumData2 != null) {
                        errorCode = ecAlbumData2.getErrorCode();
                    }
                    numBoxInt = Boxing.boxInt(errorCode);
                }
                EcAlbumData ecAlbumData3 = this.$cloudAlbums;
                if (ecAlbumData3 == null || (errorMsg = ecAlbumData3.getErrorMsg()) == null) {
                    errorMsg = "unknown";
                }
                cloudAlbumManager2.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("status", i);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                eventMapBuilderNewBuilder.appendParam("count", size);
                eventMapBuilderNewBuilder.appendParam("type", i2);
                if (numBoxInt != null) {
                    eventMapBuilderNewBuilder.appendParam("error_code", numBoxInt.intValue());
                }
                if (!TextUtils.isEmpty(errorMsg)) {
                    eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_private_tab_load_data", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager", "com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager", "mobRequestCloudAlbumData", "(IJIILjava/lang/Integer;Ljava/lang/String;)V", "0");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudAlbum.CloudAlbumManager$requestAlbumData$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
