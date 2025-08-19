package com.bytedance.ies.ugc.aweme.evil.pipeline;

import X.C1868370ybw;
import X.C1868420yc1;
import X.C1868540ycD;
import X.C1868880ycl;
import X.InterfaceC1868380ybx;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.BuildViewTreeTaskKt;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.FullyPreloadTaskKt;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.UtilsKt;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$load$launch$1", f = "DefaultPipeLineController.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4}, l = {90, 97, 104, 105, 106, 131}, m = "invokeSuspend", n = {"loadConfig", "preBindStaticViewHolderMap", "loadConfig", "preBindStaticViewHolderMap", "preCreateNodeView", "loadConfig", "preBindStaticViewHolderMap", "preCreateNodeView", "loadConfig", "preBindStaticViewHolderMap", "preCreateNodeView", "loadConfig", "preBindStaticViewHolderMap"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes32.dex */
public final class DefaultPipeLineController$load$launch$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef $card;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ Map $data;
    public final /* synthetic */ InterfaceC1868380ybx $dispatcher;
    public final /* synthetic */ Function1 $endCallback;
    public final /* synthetic */ EvilEngine $engine;
    public final /* synthetic */ Card $oldCard;
    public final /* synthetic */ EvilView $rootView;
    public final /* synthetic */ long $startTimestamps;
    public final /* synthetic */ byte[] $templateBytes;
    public final /* synthetic */ String $uri;
    public final /* synthetic */ ConcurrentHashMap $viewCacheMap;
    public final /* synthetic */ C1868370ybw $viewLoadConfig;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultPipeLineController$load$launch$1(Ref.ObjectRef objectRef, EvilEngine evilEngine, C1868370ybw c1868370ybw, long j, byte[] bArr, String str, ConcurrentHashMap concurrentHashMap, Context context, Map map, InterfaceC1868380ybx interfaceC1868380ybx, EvilView evilView, Card card, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.$card = objectRef;
        this.$engine = evilEngine;
        this.$viewLoadConfig = c1868370ybw;
        this.$startTimestamps = j;
        this.$templateBytes = bArr;
        this.$uri = str;
        this.$viewCacheMap = concurrentHashMap;
        this.$context = context;
        this.$data = map;
        this.$dispatcher = interfaceC1868380ybx;
        this.$rootView = evilView;
        this.$oldCard = card;
        this.$endCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new DefaultPipeLineController$load$launch$1(this.$card, this.$engine, this.$viewLoadConfig, this.$startTimestamps, this.$templateBytes, this.$uri, this.$viewCacheMap, this.$context, this.$data, this.$dispatcher, this.$rootView, this.$oldCard, this.$endCallback, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$load$launch$1$4", f = "DefaultPipeLineController.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$load$launch$1$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef $loadConfig;
        public final /* synthetic */ Ref.ObjectRef $preBindStaticViewHolderMap;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Continuation continuation) {
            super(1, continuation);
            this.$loadConfig = objectRef;
            this.$preBindStaticViewHolderMap = objectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return DefaultPipeLineController$load$launch$1.this.new AnonymousClass4(this.$loadConfig, this.$preBindStaticViewHolderMap, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            Boolean boolBoxBoolean;
            C1868880ycl c1868880ycl;
            C1868880ycl c1868880ycl2;
            LogMonitor logMonitor;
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
                C1868540ycD c1868540ycD = (C1868540ycD) this.$loadConfig.element;
                if (c1868540ycD != null && (logMonitor = c1868540ycD.LJIIL) != null) {
                    logMonitor.logLoadDebug(new ALambdaS868S0100000_37(this, 123));
                }
                Context context = DefaultPipeLineController$load$launch$1.this.$context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$1 = DefaultPipeLineController$load$launch$1.this;
                ConcurrentHashMap<String, NodeHolder> concurrentHashMapLIZIZ = BuildViewTreeTaskKt.LIZIZ(context, (Card) defaultPipeLineController$load$launch$1.$card.element, defaultPipeLineController$load$launch$1.$oldCard, defaultPipeLineController$load$launch$1.$viewCacheMap, (ConcurrentHashMap) this.$preBindStaticViewHolderMap.element);
                C1868540ycD c1868540ycD2 = (C1868540ycD) this.$loadConfig.element;
                if (c1868540ycD2 != null && (c1868880ycl2 = c1868540ycD2.LJIIIZ) != null) {
                    C1868880ycl.LJ(c1868880ycl2, "viewtree_finish_timestamps");
                }
                DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$12 = DefaultPipeLineController$load$launch$1.this;
                C1868420yc1.LIZ((Card) defaultPipeLineController$load$launch$12.$card.element, defaultPipeLineController$load$launch$12.$rootView);
                C1868540ycD c1868540ycD3 = (C1868540ycD) this.$loadConfig.element;
                if (c1868540ycD3 != null && (c1868880ycl = c1868540ycD3.LJIIIZ) != null) {
                    C1868880ycl.LJ(c1868880ycl, "yoga_layout_start_timestamps");
                }
                FullyPreloadTaskKt.LIZ((Card) DefaultPipeLineController$load$launch$1.this.$card.element, (C1868540ycD) this.$loadConfig.element, concurrentHashMapLIZIZ);
                C1868540ycD c1868540ycD4 = (C1868540ycD) this.$loadConfig.element;
                if (c1868540ycD4 != null && (boolBoxBoolean = Boxing.boxBoolean(c1868540ycD4.LJIIZILJ)) != null) {
                    zBooleanValue = boolBoxBoolean.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37(this, concurrentHashMapLIZIZ, 49);
                this.label = 1;
                if (UtilsKt.LIZ(zBooleanValue, aLambdaS562S0200000_37, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x030c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fe A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v97, types: [T, X.0ycD] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [T, X.0ycD] */
    /* JADX WARN: Type inference failed for: r3v34 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$load$launch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
