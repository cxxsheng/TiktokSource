package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.AbstractC1868520ycB;
import X.C1868230ybi;
import X.C1868240ybj;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.TempoExperiment;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class PreCreateNodeView {
    public static final C1868240ybj Companion = new Object() { // from class: X.0ybj
    };
    public final EvilEngine engine;
    public final ConcurrentHashMap<String, NodeHolder> viewCacheMap;

    public final EvilEngine getEngine() {
        return this.engine;
    }

    public final void preCreate(String str) {
        Lazy lazy = TempoExperiment.LIZ;
        if (Intrinsics.areEqual(((LinkedHashMap) C1868230ybi.LIZ).get("static_attrs_param"), (Object) 2)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, this.engine.LJII, null, new AnonymousClass1(str, null), 2, null);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.PreCreateNodeView$preCreate$1", f = "StretchTreeTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.evil.pipeline.task.PreCreateNodeView$preCreate$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $tagName;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation continuation) {
            super(2, continuation);
            this.$tagName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return PreCreateNodeView.this.new AnonymousClass1(this.$tagName, completion);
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
                AbstractC1868520ycB abstractC1868520ycBLJ = PreCreateNodeView.this.getEngine().LJ(this.$tagName);
                if (abstractC1868520ycBLJ != null) {
                    EvilEngine engine = PreCreateNodeView.this.getEngine();
                    engine.getClass();
                    CacheController cacheController = engine.LIZ;
                    Context context = engine.LJIIIIZZ;
                    cacheController.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    NodeHolder nodeHolderLIZ = abstractC1868520ycBLJ.LIZ(context);
                    ConcurrentLinkedQueue<NodeHolder> concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) cacheController.LIZJ).get(abstractC1868520ycBLJ.LJFF);
                    if (concurrentLinkedQueue == null) {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        cacheController.LIZJ.put(abstractC1868520ycBLJ.LJFF, concurrentLinkedQueue);
                    }
                    concurrentLinkedQueue.offer(nodeHolderLIZ);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public PreCreateNodeView(EvilEngine engine, ConcurrentHashMap<String, NodeHolder> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.engine = engine;
        this.viewCacheMap = concurrentHashMap;
    }
}
