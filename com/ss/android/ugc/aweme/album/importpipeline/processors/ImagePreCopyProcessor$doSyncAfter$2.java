package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C421990GZu;
import X.C756150Tec;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2MockFail;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.image.TarotDraftCopyException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor$doSyncAfter$2", f = "ImagePreCopyProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class ImagePreCopyProcessor$doSyncAfter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1879630yu6 $output;
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880290yvA $taskContext;
    public int label;
    public final /* synthetic */ ImagePreCopyProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagePreCopyProcessor$doSyncAfter$2(ImagePreCopyProcessor imagePreCopyProcessor, C1880290yvA c1880290yvA, C1879630yu6 c1879630yu6, C1880220yv3 c1880220yv3, Continuation<? super ImagePreCopyProcessor$doSyncAfter$2> continuation) {
        super(2, continuation);
        this.this$0 = imagePreCopyProcessor;
        this.$taskContext = c1880290yvA;
        this.$output = c1879630yu6;
        this.$pipelineContext = c1880220yv3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagePreCopyProcessor$doSyncAfter$2(this.this$0, this.$taskContext, this.$output, this.$pipelineContext, continuation);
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
                this.this$0.LJFF.lock();
                if ((EnableTarotV2MockFail.LIZ() & 2) != 0) {
                    throw new TarotDraftCopyException("mock pre copy fail");
                }
                Uri uriLJI = this.this$0.LJI(this.$pipelineContext, this.$output);
                this.$output.LIZLLL().LIZJ = uriLJI;
                this.this$0.LJIIIIZZ();
                C1880220yv3 c1880220yv3 = this.$pipelineContext;
                InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZ(c1880220yv3, this.this$0.LJ);
                }
                C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(this.$pipelineContext.LIZIZ, uriLJI, false, null);
                if (c756160TedLIZJ != null) {
                    this.$output.LJI().LIZ(C421990GZu.LIZ(uriLJI), c756160TedLIZJ);
                }
                this.this$0.LIZIZ().LIZLLL(this.$taskContext);
                return Unit.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.processors.ImagePreCopyProcessor$doSyncAfter$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                this.this$0.LJIIIIZZ();
                this.this$0.LIZIZ().LIZIZ(this.$taskContext, e);
                if (e instanceof TarotDraftCopyException) {
                    C1880220yv3 c1880220yv32 = this.$pipelineContext;
                    InterfaceC1880350yvG interfaceC1880350yvG2 = c1880220yv32.LJFF;
                    if (interfaceC1880350yvG2 == null) {
                        return null;
                    }
                    interfaceC1880350yvG2.LIZ(c1880220yv32, this.this$0.LJ);
                    return Unit.INSTANCE;
                }
                throw e;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
