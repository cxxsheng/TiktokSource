package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1879660yu9;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C429440Glv;
import X.C691240QxD;
import X.C756150Tec;
import X.C756160Ted;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2MockFail;
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$2", f = "LivePhotoDecodeProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class LivePhotoDecodeProcessor$doSyncAfter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public final /* synthetic */ C1879630yu6 $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880290yvA $taskContext;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LivePhotoDecodeProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePhotoDecodeProcessor$doSyncAfter$2(LivePhotoDecodeProcessor livePhotoDecodeProcessor, C1880290yvA c1880290yvA, C1879630yu6 c1879630yu6, C1880220yv3 c1880220yv3, Continuation<? super LivePhotoDecodeProcessor$doSyncAfter$2> continuation) {
        super(2, continuation);
        this.this$0 = livePhotoDecodeProcessor;
        this.$taskContext = c1880290yvA;
        this.$output = c1879630yu6;
        this.$pipelineContext = c1880220yv3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LivePhotoDecodeProcessor$doSyncAfter$2 livePhotoDecodeProcessor$doSyncAfter$2 = new LivePhotoDecodeProcessor$doSyncAfter$2(this.this$0, this.$taskContext, this.$output, this.$pipelineContext, continuation);
        livePhotoDecodeProcessor$doSyncAfter$2.L$0 = obj;
        return livePhotoDecodeProcessor$doSyncAfter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$2$1", f = "LivePhotoDecodeProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.processors.LivePhotoDecodeProcessor$doSyncAfter$2$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
                Lazy lazy = AlbumLivePhotoRepo.LIZ;
                LivePhotoModel livePhotoModel = new LivePhotoModel(false, AlbumLivePhotoRepo.LIZJ, "", 0, 0, "", 0, 0, false, 0);
                C691240QxD.LIZ();
                C429440Glv.LIZ(livePhotoModel, AFLambdaS362S0000000_9.get$arr$(69), AFLambdaS305S0000000_9.get$arr$(128));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            this.this$0.LIZIZ().LIZJ(this.$taskContext);
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.LivePhotoDecodeProcessor$doSyncAfter$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                this.this$0.LIZIZ().LIZIZ(this.$taskContext, e);
            }
            if ((EnableTarotV2MockFail.LIZ() & 8) != 0) {
                throw new IllegalStateException("mock livephoto decode fail");
            }
            LivePhotoDecodeProcessor livePhotoDecodeProcessor = this.this$0;
            C1879630yu6 c1879630yu6 = this.$output;
            C1880220yv3 c1880220yv3 = this.$pipelineContext;
            livePhotoDecodeProcessor.getClass();
            Triple tripleLJII = LivePhotoDecodeProcessor.LJII(c1880220yv3, c1879630yu6);
            Context context = this.$pipelineContext.LIZIZ;
            Uri uri = Uri.parse((String) tripleLJII.getFirst());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            C756160Ted c756160TedLIZLLL = C756150Tec.LIZLLL(context, uri, false, this.$pipelineContext.LIZ, null);
            Context context2 = this.$pipelineContext.LIZIZ;
            Uri uri2 = Uri.parse((String) tripleLJII.getSecond());
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            C756160Ted c756160TedLIZLLL2 = C756150Tec.LIZLLL(context2, uri2, true, this.$pipelineContext.LIZ, null);
            String str = this.this$0.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imageInfo:");
            sb.append(c756160TedLIZLLL);
            sb.append(" videoInfo:");
            sb.append(c756160TedLIZLLL2);
            C1879660yu9.LIZJ(str, StringBuilderCache.release(sb));
            if (c756160TedLIZLLL != null && c756160TedLIZLLL2 != null && c756160TedLIZLLL2.LJFF > 500) {
                this.$output.LJI().LIZIZ((String) tripleLJII.getFirst(), c756160TedLIZLLL, (String) tripleLJII.getSecond(), c756160TedLIZLLL2, ((Number) tripleLJII.getThird()).longValue());
            }
            this.this$0.LIZIZ().LIZLLL(this.$taskContext);
            return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
