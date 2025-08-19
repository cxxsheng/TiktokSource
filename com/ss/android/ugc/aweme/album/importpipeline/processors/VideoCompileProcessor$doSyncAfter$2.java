package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880220yv3;
import X.C1880290yvA;
import X.InterfaceC376400EiZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2MockFail;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor$doSyncAfter$2", f = "VideoCompileProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class VideoCompileProcessor$doSyncAfter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1879630yu6 $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ InterfaceC376400EiZ<C1879630yu6> $processorCallback;
    public final /* synthetic */ C1880290yvA $taskContext;
    public int label;
    public final /* synthetic */ VideoCompileProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCompileProcessor$doSyncAfter$2(VideoCompileProcessor videoCompileProcessor, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, InterfaceC376400EiZ<C1879630yu6> interfaceC376400EiZ, Continuation<? super VideoCompileProcessor$doSyncAfter$2> continuation) {
        super(2, continuation);
        this.this$0 = videoCompileProcessor;
        this.$taskContext = c1880290yvA;
        this.$pipelineContext = c1880220yv3;
        this.$output = c1879630yu6;
        this.$processorCallback = interfaceC376400EiZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCompileProcessor$doSyncAfter$2(this.this$0, this.$taskContext, this.$pipelineContext, this.$output, this.$processorCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZIZ().LIZJ(this.$taskContext);
            try {
                VideoCompileProcessor videoCompileProcessor = this.this$0;
                if (videoCompileProcessor.LJFF == null) {
                    videoCompileProcessor.LJFF = new CutOptimizedCompressVideoHelper();
                }
                Lazy lazy = EnableTarotV2MockFail.LIZ;
                if ((EnableTarotV2MockFail.LIZ() & 16) != 0) {
                    throw new IllegalStateException("mock compile fail");
                }
                VideoCompileProcessor videoCompileProcessor2 = this.this$0;
                C1880290yvA c1880290yvA = this.$taskContext;
                C1880220yv3 c1880220yv3 = this.$pipelineContext;
                CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = videoCompileProcessor2.LJFF;
                Intrinsics.checkNotNull(cutOptimizedCompressVideoHelper);
                videoCompileProcessor2.LJI(c1880290yvA, c1880220yv3, cutOptimizedCompressVideoHelper, this.$output, this.$processorCallback);
                return Unit.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.VideoCompileProcessor$doSyncAfter$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                this.this$0.LIZIZ().LIZIZ(this.$taskContext, e);
                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
