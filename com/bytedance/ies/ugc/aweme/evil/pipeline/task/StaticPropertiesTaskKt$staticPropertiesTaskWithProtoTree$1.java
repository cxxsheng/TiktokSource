package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.AbstractC1868520ycB;
import X.C1868540ycD;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.node.EvilNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.view.holder.TempoYogaNodeHolder;
import java.util.concurrent.ConcurrentHashMap;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.task.StaticPropertiesTaskKt$staticPropertiesTaskWithProtoTree$1", f = "StaticPropertiesTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class StaticPropertiesTaskKt$staticPropertiesTaskWithProtoTree$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ EvilEngine $engine;
    public final /* synthetic */ C1868540ycD $loadConfig;
    public final /* synthetic */ EvilNode $node;
    public final /* synthetic */ ConcurrentHashMap $viewCacheMap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticPropertiesTaskKt$staticPropertiesTaskWithProtoTree$1(EvilNode evilNode, EvilEngine evilEngine, ConcurrentHashMap concurrentHashMap, Context context, C1868540ycD c1868540ycD, Continuation continuation) {
        super(2, continuation);
        this.$node = evilNode;
        this.$engine = evilEngine;
        this.$viewCacheMap = concurrentHashMap;
        this.$context = context;
        this.$loadConfig = c1868540ycD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new StaticPropertiesTaskKt$staticPropertiesTaskWithProtoTree$1(this.$node, this.$engine, this.$viewCacheMap, this.$context, this.$loadConfig, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC1868520ycB abstractC1868520ycBLJ;
        NodeHolder nodeHolderLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EvilNode evilNode = this.$node;
            EvilEngine evilEngine = this.$engine;
            ConcurrentHashMap concurrentHashMap = this.$viewCacheMap;
            Context context = this.$context;
            C1868540ycD c1868540ycD = this.$loadConfig;
            if ((evilNode instanceof EvilProtoNode) && (abstractC1868520ycBLJ = evilEngine.LJ(((EvilProtoNode) evilNode).getTagName())) != null && concurrentHashMap.get(evilNode.getId()) == null && (nodeHolderLIZ = abstractC1868520ycBLJ.LIZ(context)) != null) {
                nodeHolderLIZ.LIZJ(c1868540ycD);
                if (nodeHolderLIZ instanceof TempoYogaNodeHolder) {
                    ((TempoYogaNodeHolder) nodeHolderLIZ).LJIIJJI = true;
                }
                EvilProtoNode evilProtoNode = (EvilProtoNode) evilNode;
                StaticPropertiesTaskKt.LIZ(evilProtoNode, evilProtoNode.getStyleMap(), abstractC1868520ycBLJ.LIZ, nodeHolderLIZ, c1868540ycD, "style");
                StaticPropertiesTaskKt.LIZ(evilProtoNode, evilProtoNode.getAttributeMap(), abstractC1868520ycBLJ.LIZIZ, nodeHolderLIZ, c1868540ycD, "attribute");
                String id = evilNode.getId();
                if (concurrentHashMap.get(id) == null) {
                    concurrentHashMap.putIfAbsent(id, nodeHolderLIZ);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
