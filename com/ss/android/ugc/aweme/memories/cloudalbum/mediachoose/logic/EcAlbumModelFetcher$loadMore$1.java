package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import X.C501180JeL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumModel;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumResult;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$loadMore$1", f = "EcAlbumModelFetcher.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class EcAlbumModelFetcher$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EcAlbumModelFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAlbumModelFetcher$loadMore$1(EcAlbumModelFetcher ecAlbumModelFetcher, Continuation<? super EcAlbumModelFetcher$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = ecAlbumModelFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EcAlbumModelFetcher$loadMore$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$loadMore$1$2, reason: invalid class name */
    /* loaded from: classes24.dex */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass2(Object obj) {
            super(0, obj, EcAlbumModelFetcher.class, "onLoadMoreFailed", "onLoadMoreFailed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            EcAlbumModelFetcher ecAlbumModelFetcher = (EcAlbumModelFetcher) this.receiver;
            ecAlbumModelFetcher.getClass();
            C501180JeL.LIZ("EcAlbumModelFetcher onLoadMoreFailed");
            ecAlbumModelFetcher.LIZJ(EcAlbumModelFetcher.LoadStatus.LOAD_MORE_FAILED);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher$loadMore$1$1, reason: invalid class name */
    /* loaded from: classes24.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<EcAlbumResult, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, EcAlbumModelFetcher.class, "onLoadMoreSuccess", "onLoadMoreSuccess(Lcom/ss/android/ugc/aweme/services/social/memories/cloudalbum/model/EcAlbumResult;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EcAlbumResult ecAlbumResult) {
            invoke2(ecAlbumResult);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(EcAlbumResult p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            EcAlbumModelFetcher ecAlbumModelFetcher = (EcAlbumModelFetcher) this.receiver;
            ecAlbumModelFetcher.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcAlbumModelFetcher onLoadMoreSuccess, hasMore: ");
            sb.append(p0.getHasMore());
            sb.append(", nextCursor: ");
            sb.append(p0.getNextCursor());
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            boolean hasMore = p0.getHasMore();
            ecAlbumModelFetcher.LIZJ = hasMore;
            ecAlbumModelFetcher.LJIIJJI.setValue(Boolean.valueOf(hasMore));
            ecAlbumModelFetcher.LIZLLL = p0.getNextCursor();
            List<EcAlbumModel> albumList = p0.getAlbumList();
            if (albumList != null && !albumList.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EcAlbumModelFetcher load more albumlist size is ");
                sb2.append(p0.getAlbumList().size());
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                List<EcAlbumModel> data = p0.getAlbumList();
                Intrinsics.checkNotNullParameter(data, "data");
                ecAlbumModelFetcher.LJII.LJI(data);
                ecAlbumModelFetcher.LIZJ(EcAlbumModelFetcher.LoadStatus.LOAD_MORE_SUCCESS);
                return;
            }
            C501180JeL.LIZ("EcAlbumModelFetcher load more albumlist is null or empty");
            ecAlbumModelFetcher.LIZJ(EcAlbumModelFetcher.LoadStatus.LOAD_MORE_SUCCESS);
        }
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
            EcAlbumModelFetcher ecAlbumModelFetcher = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (ecAlbumModelFetcher.LIZ(anonymousClass2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
