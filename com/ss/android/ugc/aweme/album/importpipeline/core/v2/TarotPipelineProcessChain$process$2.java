package com.ss.android.ugc.aweme.album.importpipeline.core.v2;

import X.C1880220yv3;
import X.C1880290yvA;
import X.C376420Eib;
import X.C376430Eic;
import X.InterfaceC376390EiY;
import X.InterfaceC376400EiZ;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessChain$process$2", f = "TarotPipelineProcessChain.kt", i = {0, 0}, l = {99}, m = "invokeSuspend", n = {"$this$withContext", "deferredList"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class TarotPipelineProcessChain$process$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ InterfaceC376400EiZ<Object> $processorCallback;
    public final /* synthetic */ C1880290yvA $taskContext;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C376430Eic<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TarotPipelineProcessChain$process$2(C376430Eic<Object> c376430Eic, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, InterfaceC376400EiZ<Object> interfaceC376400EiZ, Continuation<? super TarotPipelineProcessChain$process$2> continuation) {
        super(2, continuation);
        this.this$0 = c376430Eic;
        this.$taskContext = c1880290yvA;
        this.$pipelineContext = c1880220yv3;
        this.$processorCallback = interfaceC376400EiZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TarotPipelineProcessChain$process$2 tarotPipelineProcessChain$process$2 = new TarotPipelineProcessChain$process$2(this.this$0, this.$taskContext, this.$pipelineContext, this.$processorCallback, continuation);
        tarotPipelineProcessChain$process$2.L$0 = obj;
        return tarotPipelineProcessChain$process$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<Object> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessChain$process$2$2", f = "TarotPipelineProcessChain.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessChain$process$2$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Pair<TarotProcessorScene, Deferred<Object>>> $deferredList;
        public final /* synthetic */ Object $result;
        public Object L$0;
        public int label;
        public final /* synthetic */ C376430Eic<Object> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<Pair<TarotProcessorScene, Deferred<Object>>> list, C376430Eic<Object> c376430Eic, Object obj, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deferredList = list;
            this.this$0 = c376430Eic;
            this.$result = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$deferredList, this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                it = this.$deferredList.iterator();
            }
            while (it.hasNext()) {
                Deferred deferred = (Deferred) ((Pair) it.next()).getSecond();
                this.L$0 = it;
                this.label = 1;
                if (deferred.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Iterator it2 = ((ArrayList) this.this$0.LIZ).iterator();
            while (it2.hasNext()) {
                ((InterfaceC376390EiY) it2.next()).LIZIZ();
            }
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        List<Pair<TarotProcessorScene, Deferred<Object>>> arrayList;
        Object objLIZJ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                arrayList = (List) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(objLIZJ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZJ);
            coroutineScope = (CoroutineScope) this.L$0;
            arrayList = new ArrayList<>();
            C376420Eib c376420Eib = this.this$0.LIZIZ;
            C1880290yvA c1880290yvA = this.$taskContext;
            C1880220yv3 c1880220yv3 = this.$pipelineContext;
            InterfaceC376400EiZ<Object> interfaceC376400EiZ = this.$processorCallback;
            this.L$0 = coroutineScope;
            this.L$1 = arrayList;
            this.label = 1;
            objLIZJ = c376420Eib.LIZJ(c1880290yvA, c1880220yv3, arrayList, interfaceC376400EiZ, this);
            if (objLIZJ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Iterator it = ((ArrayList) this.this$0.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC376390EiY) it.next()).LIZ();
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(arrayList, this.this$0, objLIZJ, null), 3, null);
        return objLIZJ;
    }
}
