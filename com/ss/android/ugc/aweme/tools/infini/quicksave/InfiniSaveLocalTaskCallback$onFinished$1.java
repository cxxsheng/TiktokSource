package com.ss.android.ugc.aweme.tools.infini.quicksave;

import X.C0KP2;
import X.C0KP3;
import X.C0KP4;
import X.C1G59;
import X.C2268221DjV;
import X.C740490SuS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.SaveLocalAutoFailedTools;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcException;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniSaveLocalTaskCallback$onFinished$1", f = "InfiniSaveLocalExtended.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class InfiniSaveLocalTaskCallback$onFinished$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0KP4<String> $result;
    public int label;
    public final /* synthetic */ InfiniSaveLocalTaskCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSaveLocalTaskCallback$onFinished$1(C0KP4<String> c0kp4, InfiniSaveLocalTaskCallback infiniSaveLocalTaskCallback, Continuation<? super InfiniSaveLocalTaskCallback$onFinished$1> continuation) {
        super(2, continuation);
        this.$result = c0kp4;
        this.this$0 = infiniSaveLocalTaskCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSaveLocalTaskCallback$onFinished$1(this.$result, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? r0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0KP4<String> c0kp4 = this.$result;
            if (c0kp4 instanceof C0KP3) {
                C1G59.LJIILIIL(C740490SuS.LIZIZ, "save to local task success");
                ExecutorService executorServiceLJI = AVServiceImpl.LIZIZ().draftService().LJI();
                final InfiniSaveLocalTaskCallback infiniSaveLocalTaskCallback = this.this$0;
                executorServiceLJI.execute(new Runnable() { // from class: X.0KeI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.LJIIIZ(infiniSaveLocalTaskCallback.LIZ, "copy_draft_trigger");
                    }
                });
            } else if (c0kp4 instanceof C0KP2) {
                C740490SuS c740490SuS = C740490SuS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save to local task failed : ");
                sb.append(((C0KP2) this.$result).LIZIZ);
                C1G59.LJI(c740490SuS, StringBuilderCache.release(sb));
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11656e);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objectRef.element = string;
                C0KP2 c0kp2 = (C0KP2) this.$result;
                Throwable th = c0kp2.LIZJ;
                if (((th instanceof EcException) || (th instanceof SaveLocalAutoFailedTools.AutoFailedException)) && (r0 = c0kp2.LIZIZ) != 0) {
                    objectRef.element = r0;
                }
                if (!this.this$0.LIZIZ) {
                    CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), (String) objectRef.element);
                }
                ExecutorService executorServiceLJI2 = AVServiceImpl.LIZIZ().draftService().LJI();
                final InfiniSaveLocalTaskCallback infiniSaveLocalTaskCallback2 = this.this$0;
                executorServiceLJI2.execute(new Runnable() { // from class: X.0KeJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.LJIIIZ(infiniSaveLocalTaskCallback2.LIZ, "copy_draft_trigger");
                    }
                });
            }
            InfiniSaveLocalTaskCallback infiniSaveLocalTaskCallback3 = this.this$0;
            if (!infiniSaveLocalTaskCallback3.LIZIZ) {
                infiniSaveLocalTaskCallback3.LIZJ.invoke(Boxing.boxBoolean(this.$result instanceof C0KP3));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
