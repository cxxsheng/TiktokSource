package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAI;
import X.C849140XCr;
import Y.AObjectS149S0100000_9;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.features.IDanmakuMask;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuMaskAsyncComputeAB;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes14.dex */
public final class DanmakuMaskCompat {
    public final C0XAI LIZ;
    public final Fragment LIZIZ;
    public final Flow<BarrageMaskData> LIZJ;
    public final XmlPullParser LIZLLL;
    public final Matrix LJ;
    public final MutableStateFlow<Rect> LJFF;
    public final MutableStateFlow<Rect> LJI;
    public final MutableStateFlow<Boolean> LJII;
    public final Rect LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.01WW] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0FU7, android.view.View$OnLayoutChangeListener] */
    public final void LIZ(IDanmakuView danmakuView, final IDanmakuPlayer player) {
        Intrinsics.checkNotNullParameter(danmakuView, "danmakuView");
        Intrinsics.checkNotNullParameter(player, "player");
        player.invoke(Reflection.getOrCreateKotlinClass(IDanmakuMask.class), AFLambdaS360S0000000_8.get$arr$(191));
        final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 371);
        aLambdaS851S0100000_20.invoke();
        final ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20(danmakuView, this, 58);
        aLambdaS545S0200000_20.invoke();
        this.LIZ.Sw0(this.LIZIZ, new View.OnLayoutChangeListener() { // from class: X.0FU8
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                IDanmakuALog debugALog;
                if (i2 != i6) {
                    DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                    if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
                        IDanmakuALog.DefaultImpls.log$default(debugALog, "DanmakuRect", "receive video layout change", null, 4, null);
                    }
                    aLambdaS851S0100000_20.invoke();
                }
            }
        });
        ?? r2 = new View.OnLayoutChangeListener() { // from class: X.0FU7
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                IDanmakuALog debugALog;
                DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive danmaku rect change: left=");
                    sb.append(i);
                    sb.append(", top=");
                    sb.append(i2);
                    sb.append(", right=");
                    sb.append(i3);
                    sb.append(", bottom=");
                    sb.append(i4);
                    IDanmakuALog.DefaultImpls.log$default(debugALog, "DanmakuRect", StringBuilderCache.release(sb), null, 4, null);
                }
                aLambdaS545S0200000_20.invoke();
            }
        };
        danmakuView.getView().addOnLayoutChangeListener(r2);
        this.LIZIZ.getLifecycle().addObserver(new C849140XCr(this, danmakuView, r2));
        this.LIZ.DG0(this.LIZIZ, new Observer() { // from class: X.01WW
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (((Number) ((Pair) obj).getSecond()).intValue() == 0) {
                    aLambdaS851S0100000_20.invoke();
                    aLambdaS545S0200000_20.invoke();
                }
            }
        });
        this.LIZ.nY0(this.LIZIZ, new AObjectS149S0100000_9(aLambdaS545S0200000_20, 4));
        final StateFlow<IUpdateDriver.DriverState> driverStateFlow = player.getDriverStateFlow();
        final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.channelFlow(new DanmakuMaskCompat$timeoutInsertNull$1(FlowKt.combine(this.LJFF, this.LJI, FlowKt.combine(this.LIZJ, new Flow<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = driverStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2", f = "DanmakuMaskCompat.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L3e
                        r4 = r7
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                        int r2 = r4.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L3e
                        int r2 = r2 - r1
                        r4.label = r2
                    L12:
                        java.lang.Object r1 = r4.result
                        java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r4.label
                        r2 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r2) goto L44
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                        com.bytedance.common.ultra.danmaku.core.IUpdateDriver$DriverState r0 = com.bytedance.common.ultra.danmaku.core.IUpdateDriver.DriverState.RUNNING
                        if (r6 != r0) goto L3c
                        r0 = 1
                    L2f:
                        java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                        r4.label = r2
                        java.lang.Object r0 = r1.emit(r0, r4)
                        if (r0 != r3) goto L22
                        return r3
                    L3c:
                        r0 = 0
                        goto L2f
                    L3e:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1$2$1
                        r4.<init>(r7)
                        goto L12
                    L44:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$maskPathFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new DanmakuMaskCompat$usefulDataFlow$1(null)), new DanmakuMaskCompat$maskPathFlow$2(this, null)), 500L, null)));
        final Flow<Path> flowFlowOn = new Flow<Path>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Path> flowCollector, Continuation continuation) {
                Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2", f = "DanmakuMaskCompat.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L5a
                        r5 = r15
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L5a
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L60
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r13.a
                        com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder r2 = com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder.INSTANCE
                        int r1 = r2.getLevel()
                        r0 = 2
                        if (r1 > r0) goto L51
                        com.bytedance.common.ultra.danmaku.util.IDanmakuALog r7 = r2.getVerboseALog()
                        if (r7 == 0) goto L51
                        java.lang.String r8 = "DanmakuMaskCompat"
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "蒙版路径: "
                        r1.append(r0)
                        r1.append(r14)
                        java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r10 = 0
                        r11 = 4
                        r12 = r10
                        com.bytedance.common.ultra.danmaku.util.IDanmakuALog.DefaultImpls.log$default(r7, r8, r9, r10, r11, r12)
                    L51:
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r14, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L5a:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1$2$1
                        r5.<init>(r15)
                        goto L12
                    L60:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        if (((Boolean) DanmakuMaskAsyncComputeAB.LIZ.getValue()).booleanValue()) {
            flowFlowOn = FlowKt.flowOn(flowFlowOn, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().limitedParallelism(1));
        }
        FlowKt.launchIn(FlowKt.onEach(FlowKt.flowCombine(new Flow<Path>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector<? super Path> flowCollector, Continuation continuation) {
                Object objCollect = flowFlowOn.collect(new AnonymousClass2(flowCollector, player), continuation);
                if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objCollect;
                }
                return Unit.INSTANCE;
            }

            /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;
                public final /* synthetic */ IDanmakuPlayer b;

                @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2", f = "DanmakuMaskCompat.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    public Object L$0;
                    public Object L$1;
                    public int label;
                    public /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, IDanmakuPlayer iDanmakuPlayer) {
                    this.a = flowCollector;
                    this.b = iDanmakuPlayer;
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
                    /*
                        r13 = this;
                        boolean r0 = r15 instanceof com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L71
                        r5 = r15
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2$1 r5 = (com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r5
                        int r2 = r5.label
                        r1 = -2147483648(0xffffffff80000000, float:-0.0)
                        r0 = r2 & r1
                        if (r0 == 0) goto L71
                        int r2 = r2 - r1
                        r5.label = r2
                    L12:
                        java.lang.Object r1 = r5.result
                        java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r0 = r5.label
                        r6 = 1
                        if (r0 == 0) goto L25
                        if (r0 != r6) goto L77
                        kotlin.ResultKt.throwOnFailure(r1)
                    L22:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L25:
                        kotlin.ResultKt.throwOnFailure(r1)
                        kotlinx.coroutines.flow.FlowCollector r3 = r13.a
                        com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer r0 = r13.b
                        kotlinx.coroutines.flow.StateFlow r0 = r0.getDriverStateFlow()
                        java.lang.Object r1 = r0.getValue()
                        com.bytedance.common.ultra.danmaku.core.IUpdateDriver$DriverState r0 = com.bytedance.common.ultra.danmaku.core.IUpdateDriver.DriverState.RUNNING
                        if (r1 == r0) goto L6f
                        com.bytedance.common.ultra.danmaku.core.IUpdateDriver$DriverState r0 = com.bytedance.common.ultra.danmaku.core.IUpdateDriver.DriverState.IDLE
                        if (r1 == r0) goto L6f
                        r2 = 0
                    L3d:
                        com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder r7 = com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder.INSTANCE
                        int r1 = r7.getLevel()
                        r0 = 2
                        if (r1 > r0) goto L64
                        com.bytedance.common.ultra.danmaku.util.IDanmakuALog r7 = r7.getVerboseALog()
                        if (r7 == 0) goto L64
                        java.lang.String r8 = "DanmakuMaskCompat"
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "蒙版过滤条件: "
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r10 = 0
                        r11 = 4
                        r12 = r10
                        com.bytedance.common.ultra.danmaku.util.IDanmakuALog.DefaultImpls.log$default(r7, r8, r9, r10, r11, r12)
                    L64:
                        if (r2 == 0) goto L22
                        r5.label = r6
                        java.lang.Object r0 = r3.emit(r14, r5)
                        if (r0 != r4) goto L22
                        return r4
                    L6f:
                        r2 = 1
                        goto L3d
                    L71:
                        com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2$1 r5 = new com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1$2$1
                        r5.<init>(r15)
                        goto L12
                    L77:
                        java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r1.<init>(r0)
                        throw r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat$init$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, this.LJII, new DanmakuMaskCompat$init$9(null)), new DanmakuMaskCompat$init$10(player, null)), LifecycleOwnerKt.getLifecycleScope(this.LIZIZ));
    }

    public final <Path> Pair<Path, Rect> LIZIZ(String str, Function1<? super List<String>, ? extends Path> function1) throws XmlPullParserException, IOException {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String attributeValue;
        this.LIZLLL.setInput(new StringReader(str));
        int eventType = this.LIZLLL.getEventType();
        ArrayList arrayList = new ArrayList();
        String attributeValue2 = "";
        while (eventType != 1) {
            if (eventType == 2) {
                String name = this.LIZLLL.getName();
                if (Intrinsics.areEqual(name, "svg")) {
                    attributeValue2 = this.LIZLLL.getAttributeValue(null, "viewBox");
                    Intrinsics.checkNotNullExpressionValue(attributeValue2, "getAttributeValue(...)");
                } else if (Intrinsics.areEqual(name, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) && (attributeValue = this.LIZLLL.getAttributeValue(null, "d")) != null) {
                    arrayList.add(attributeValue);
                }
            }
            eventType = this.LIZLLL.next();
        }
        int iIntValue4 = 0;
        List<String> listSplit = new Regex("\\s").split(attributeValue2, 0);
        if (listSplit.size() == 4) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(listSplit.get(0));
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(listSplit.get(1));
            if (intOrNull2 != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(listSplit.get(2));
            if (intOrNull3 != null) {
                iIntValue3 = intOrNull3.intValue();
            } else {
                iIntValue3 = 0;
            }
            Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(listSplit.get(3));
            if (intOrNull4 != null) {
                iIntValue4 = intOrNull4.intValue();
            }
            return TuplesKt.to(function1.invoke(arrayList), new Rect(iIntValue, iIntValue2, iIntValue3, iIntValue4));
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }

    public DanmakuMaskCompat(C0XAI model, Fragment lifecycleFragment, MutableStateFlow maskDataFlow) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(lifecycleFragment, "lifecycleFragment");
        Intrinsics.checkNotNullParameter(maskDataFlow, "maskDataFlow");
        this.LIZ = model;
        this.LIZIZ = lifecycleFragment;
        this.LIZJ = maskDataFlow;
        this.LIZLLL = XmlPullParserFactory.newInstance().newPullParser();
        this.LJ = new Matrix();
        this.LJFF = StateFlowKt.MutableStateFlow(new Rect());
        this.LJI = StateFlowKt.MutableStateFlow(new Rect());
        this.LJII = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.LJIIIIZZ = new Rect();
    }

    public final void LIZJ(Path path, Rect rect, Rect rect2, Rect rect3) {
        boolean z;
        boolean z2;
        float fIntValue;
        if (rect.width() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (rect.height() > 0) {
                if (rect2.width() > 0) {
                    if (rect2.height() > 0) {
                        if (rect3.width() > 0) {
                            if (rect3.height() > 0) {
                                Integer numValueOf = Integer.valueOf(rect.width());
                                if (numValueOf.intValue() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    numValueOf = null;
                                }
                                float fIntValue2 = 1.0f;
                                if (numValueOf != null) {
                                    fIntValue = numValueOf.intValue();
                                } else {
                                    fIntValue = 1.0f;
                                }
                                Integer numValueOf2 = Integer.valueOf(rect.height());
                                if (numValueOf2.intValue() > 0) {
                                    fIntValue2 = numValueOf2.intValue();
                                }
                                this.LJ.reset();
                                this.LJ.postScale(0.1f, -0.1f);
                                this.LJ.postTranslate(0.0f, fIntValue2);
                                this.LJ.postScale(rect2.width() / fIntValue, rect2.height() / fIntValue2);
                                this.LJ.postTranslate(rect2.left - rect3.left, rect2.top - rect3.top);
                                path.transform(this.LJ);
                                if (rect3.left < rect2.left) {
                                    path.addRect(0.0f, 0.0f, r0 - r1, rect3.bottom - rect3.top, Path.Direction.CW);
                                }
                                if (rect3.top < rect2.top) {
                                    path.addRect(0.0f, 0.0f, rect3.right - rect3.left, r1 - r2, Path.Direction.CW);
                                }
                                int i = rect3.right;
                                if (i > rect2.right) {
                                    path.addRect(r1 - r0, 0.0f, i - rect3.left, rect3.bottom - rect3.top, Path.Direction.CW);
                                }
                                int i2 = rect3.bottom;
                                if (i2 > rect2.bottom) {
                                    path.addRect(0.0f, r0 - r1, rect3.right - rect3.left, i2 - rect3.top, Path.Direction.CW);
                                    return;
                                }
                                return;
                            }
                            "Failed requirement.".toString();
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        "Failed requirement.".toString();
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    "Failed requirement.".toString();
                    throw new IllegalArgumentException("Failed requirement.");
                }
                "Failed requirement.".toString();
                throw new IllegalArgumentException("Failed requirement.");
            }
            "Failed requirement.".toString();
            throw new IllegalArgumentException("Failed requirement.");
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
