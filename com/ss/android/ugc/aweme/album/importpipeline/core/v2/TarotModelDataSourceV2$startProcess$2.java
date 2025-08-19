package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.AbstractC1880370yvI;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C376430Eic;
import X.InterfaceC376400EiZ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.AsyncProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotModelDataSourceV2;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotProcessorState;
import com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotModelDataSourceV2$startProcess$2", f = "AbstractTarotDataSourceV2.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class TarotModelDataSourceV2$startProcess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TarotModelDataSourceV2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TarotModelDataSourceV2$startProcess$2(TarotModelDataSourceV2<T> tarotModelDataSourceV2, Continuation<? super TarotModelDataSourceV2$startProcess$2> continuation) {
        super(2, continuation);
        this.this$0 = tarotModelDataSourceV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TarotModelDataSourceV2$startProcess$2 tarotModelDataSourceV2$startProcess$2 = new TarotModelDataSourceV2$startProcess$2(this.this$0, continuation);
        tarotModelDataSourceV2$startProcess$2.L$0 = obj;
        return tarotModelDataSourceV2$startProcess$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final TarotModelDataSourceV2<T> tarotModelDataSourceV2 = this.this$0;
                C376430Eic<T> c376430Eic = tarotModelDataSourceV2.LJIILIIL;
                if (c376430Eic != 0) {
                    C1880290yvA c1880290yvA = tarotModelDataSourceV2.LJI;
                    C1880220yv3 c1880220yv3 = tarotModelDataSourceV2.LJII;
                    InterfaceC376400EiZ<T> interfaceC376400EiZ = new InterfaceC376400EiZ<T>() { // from class: X.0yvH
                        @Override // X.InterfaceC376400EiZ
                        public final void LIZJ(AsyncProcessor processor) {
                            Intrinsics.checkNotNullParameter(processor, "processor");
                        }

                        @Override // X.InterfaceC376400EiZ
                        public final void LIZIZ(VideoCompileProcessor processor, int i2) {
                            Intrinsics.checkNotNullParameter(processor, "processor");
                            tarotModelDataSourceV2.LJIIIZ(processor, i2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC376400EiZ
                        public final void LIZ(TarotPipelineProcessor processor, Object obj2) {
                            Intrinsics.checkNotNullParameter(processor, "processor");
                            tarotModelDataSourceV2.LJIIIZ(processor, 1);
                            tarotModelDataSourceV2.LJIIJJI.put(processor.LIZ(), TarotProcessorState.FINISH);
                            TarotModelDataSourceV2<T> tarotModelDataSourceV22 = tarotModelDataSourceV2;
                            tarotModelDataSourceV22.getClass();
                            C0UAS c0uas = C0UAS.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("isClosed:");
                            sb.append(tarotModelDataSourceV22.LIZIZ);
                            sb.append(", sourceStatus:");
                            sb.append(tarotModelDataSourceV22.LIZ);
                            C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
                            synchronized (tarotModelDataSourceV22) {
                                if (tarotModelDataSourceV22.LIZIZ) {
                                    return;
                                }
                                tarotModelDataSourceV22.LIZLLL = obj2;
                                tarotModelDataSourceV22.LJI(false, false);
                            }
                        }
                    };
                    this.label = 1;
                    obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TarotPipelineProcessChain$process$2(c376430Eic, c1880290yvA, c1880220yv3, interfaceC376400EiZ, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    obj = null;
                }
            }
            Result.m1866constructorimpl(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.co.v2.TarotModelDataSourceV2$startProcess$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            obj = ResultKt.createFailure(th);
            Result.m1866constructorimpl(obj);
        }
        AbstractC1880370yvI abstractC1880370yvI = this.this$0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            abstractC1880370yvI.getClass();
            synchronized (abstractC1880370yvI) {
                if (!abstractC1880370yvI.LIZIZ && abstractC1880370yvI.LIZ == TarotDataSourceStatusV2.SYNC_PROGRESS) {
                    abstractC1880370yvI.LIZ = TarotDataSourceStatusV2.FAILURE;
                    abstractC1880370yvI.LJ = thM1869exceptionOrNullimpl;
                    abstractC1880370yvI.LJI(false, false);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
