package com.bytedance.locallife.tempo2.pipeline;

import X.AbstractC1869420ydd;
import X.C1869320ydT;
import X.C1869690ye4;
import X.C1869810yeG;
import X.C1869850yeK;
import X.C996070bv0;
import X.C996100bv3;
import X.InterfaceC1869510ydm;
import android.content.Context;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$mainLoad$1", f = "DefaultPipeLineController.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {244, 287, 328}, m = "invokeSuspend", n = {"context", "engine", "currentCard", "loadConfig", "staticTaskResultHolder", "updateOptions", "context", "engine", "currentCard", "loadConfig", "staticTaskResultHolder", "updateOptions", "fullyPreloadOutput", "preCreateNodeView", "context", "currentCard", "loadConfig", "staticTaskResultHolder", "updateOptions", "fullyPreloadOutput"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$mainLoad$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ ConcurrentHashMap<String, NodeHolder> $currentHoldersInView;
    public final /* synthetic */ Map<String, Object> $data;
    public final /* synthetic */ Function3<C1869320ydT, List<C1869690ye4>, String, Unit> $endCallback;
    public final /* synthetic */ Map<String, Object> $globalProps;
    public final /* synthetic */ AbstractC1869420ydd $loadResource;
    public final /* synthetic */ InterfaceC1869510ydm $loadTask;
    public final /* synthetic */ long $loadTimestamps;
    public final /* synthetic */ TempoTemplateCard $oldCard;
    public final /* synthetic */ C996100bv3 $performanceOpt;
    public final /* synthetic */ TempoView $rootView;
    public final /* synthetic */ C1869810yeG $threadSwitchCallback;
    public final /* synthetic */ long $triggerTimestamps;
    public final /* synthetic */ C996070bv0 $viewLoadConfig;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DefaultPipeLineController$mainLoad$1(C1869810yeG c1869810yeG, TempoView tempoView, Function3<? super C1869320ydT, ? super List<C1869690ye4>, ? super String, Unit> function3, C996070bv0 c996070bv0, long j, long j2, InterfaceC1869510ydm interfaceC1869510ydm, AbstractC1869420ydd abstractC1869420ydd, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C996100bv3 c996100bv3, TempoTemplateCard tempoTemplateCard, Continuation<? super DefaultPipeLineController$mainLoad$1> continuation) {
        super(1, continuation);
        this.$threadSwitchCallback = c1869810yeG;
        this.$rootView = tempoView;
        this.$endCallback = function3;
        this.$viewLoadConfig = c996070bv0;
        this.$loadTimestamps = j;
        this.$triggerTimestamps = j2;
        this.$loadTask = interfaceC1869510ydm;
        this.$loadResource = abstractC1869420ydd;
        this.$currentHoldersInView = concurrentHashMap;
        this.$data = map;
        this.$globalProps = map2;
        this.$performanceOpt = c996100bv3;
        this.$oldCard = tempoTemplateCard;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new DefaultPipeLineController$mainLoad$1(this.$threadSwitchCallback, this.$rootView, this.$endCallback, this.$viewLoadConfig, this.$loadTimestamps, this.$triggerTimestamps, this.$loadTask, this.$loadResource, this.$currentHoldersInView, this.$data, this.$globalProps, this.$performanceOpt, this.$oldCard, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$mainLoad$1$6", f = "DefaultPipeLineController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$mainLoad$1$6, reason: invalid class name */
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ C1869320ydT $loadConfig;
        public final /* synthetic */ ConcurrentHashMap<String, NodeHolder> $newResult;
        public final /* synthetic */ ProtoTree $protoTree;
        public final /* synthetic */ TempoView $rootView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Context context, ProtoTree protoTree, C1869320ydT c1869320ydT, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, TempoView tempoView, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$protoTree = protoTree;
            this.$loadConfig = c1869320ydT;
            this.$newResult = concurrentHashMap;
            this.$rootView = tempoView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass6(this.$context, this.$protoTree, this.$loadConfig, this.$newResult, this.$rootView, continuation);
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
                Context context = this.$context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                C1869850yeK.LIZIZ(context, this.$protoTree, this.$loadConfig, this.$newResult, this.$rootView);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bc  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.bytedance.locallife.tempo2.TempoTemplateCard] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r4v56, types: [T, com.bytedance.locallife.tempo2.TempoTemplateCard] */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v88 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r5v31, types: [X.01Lk] */
    /* JADX WARN: Type inference failed for: r5v33, types: [X.01Lj] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) throws java.util.concurrent.ExecutionException, org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.InterruptedException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$mainLoad$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
