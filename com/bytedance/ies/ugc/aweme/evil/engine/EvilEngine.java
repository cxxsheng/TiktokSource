package com.bytedance.ies.ugc.aweme.evil.engine;

import X.AbstractC1868520ycB;
import X.C1868200ybf;
import X.C1868230ybi;
import X.C1868250ybk;
import X.C1868740ycX;
import X.C1868760ycZ;
import X.C1868950ycs;
import X.C1871950yhi;
import X.C1873360yjz;
import X.C802890VUu;
import X.InterfaceC1869030yd0;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.TempoExperiment;
import com.bytedance.ies.ugc.aweme.evil.TempoScriptMethodModule;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.NativeStreeTask;
import com.bytedance.ies.ugc.aweme.evil.tree.NativeProtoTree;
import com.bytedance.ies.ugc.aweme.evil.view.ExtKt;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.view.holder.TempoYogaNodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineImageWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoInlineTextWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoLottieWidget;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoSwiperWidget;
import com.bytedance.ies.ugc.aweme.script.core.jni.JData;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.BuildInMethodContext;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.soloader.SoLoader;
import com.facebook.yoga.YogaNodeFactory;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public class EvilEngine {
    public static boolean LJIIJ;
    public final CacheController LIZ;
    public final Map<String, AbstractC1868520ycB> LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Set<Class<? extends IScriptMethodModule>> LIZLLL;
    public final CopyOnWriteArrayList<InterfaceC1869030yd0> LJ;
    public final C802890VUu LJFF;
    public final TransmitThreadPoolExecutor LJI;
    public final ExecutorCoroutineDispatcher LJII;
    public final Context LJIIIIZZ;
    public static final C1868950ycs LJIIL = new C1868950ycs();
    public static final AtomicInteger LJIIIZ = new AtomicInteger(0);
    public static float LJIIJJI = 2.0f;

    public Set<IScriptMethodModule> LIZLLL(LogMonitor logMonitor) {
        return null;
    }

    public static void LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("string", "");
        linkedHashMap.put("number", 0);
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("bool", bool);
        linkedHashMap.put("map", new LinkedHashMap());
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        arrayList.add(0);
        arrayList.add(bool);
        arrayList.add(new ArrayList());
        arrayList.add(new LinkedHashMap());
        arrayList.add(null);
        linkedHashMap.put("list", arrayList);
        linkedHashMap.put("array", new Integer[]{1});
        linkedHashMap.put("null", null);
        JData jData = new JData();
        jData.putAll(linkedHashMap);
        jData.putAll(new JData());
        jData.putMap("key", new JData());
    }

    public final void LIZJ() throws Throwable {
        synchronized (Boolean.valueOf(LJIIJ)) {
            try {
                if (!LJIIJ && ((Boolean) TempoExperiment.LIZ.getValue()).booleanValue()) {
                    LJIIJ = true;
                    LIZIZ();
                    new NativeProtoTree(null, 0L).preCallInitCall();
                    NativeStreeTask nativeStreeTask = NativeStreeTask.LIZ;
                    nativeStreeTask.native_load_stretchtree(null, null, 0L, 0L, 0L, null, 0L, null, null, true);
                    nativeStreeTask.native_load_prototree(null, null, "", null, null, true);
                    YogaNodeFactory.create();
                    try {
                        C1868200ybf.LIZ(this, null, null, null);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void LIZ(AbstractC1868520ycB widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZIZ.put(widget.LJFF, widget);
    }

    public final AbstractC1868520ycB LJ(String str) {
        AbstractC1868520ycB abstractC1868520ycB = (AbstractC1868520ycB) ((LinkedHashMap) this.LIZIZ).get(str);
        if (abstractC1868520ycB != null) {
            if (!abstractC1868520ycB.LJ) {
                synchronized (abstractC1868520ycB) {
                    if (!abstractC1868520ycB.LJ) {
                        abstractC1868520ycB.LIZLLL();
                        abstractC1868520ycB.LJ = true;
                    }
                }
            }
            return abstractC1868520ycB;
        }
        return null;
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine$2", f = "EvilEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PreCreateViewMode $preCreateViewMode;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PreCreateViewMode preCreateViewMode, Continuation continuation) {
            super(2, continuation);
            this.$preCreateViewMode = preCreateViewMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return EvilEngine.this.new AnonymousClass2(this.$preCreateViewMode, completion);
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
                int i = C1868250ybk.LIZ;
                List<? extends AbstractC1868520ycB> list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) EvilEngine.this.LIZIZ).values());
                for (AbstractC1868520ycB abstractC1868520ycB : list) {
                    if (!abstractC1868520ycB.LJ) {
                        synchronized (abstractC1868520ycB) {
                            if (!abstractC1868520ycB.LJ) {
                                abstractC1868520ycB.LIZLLL();
                                abstractC1868520ycB.LJ = true;
                            }
                        }
                    }
                }
                PreCreateViewMode preCreateViewMode = this.$preCreateViewMode;
                if (preCreateViewMode != PreCreateViewMode.NONE) {
                    EvilEngine evilEngine = EvilEngine.this;
                    evilEngine.LIZ.LIZ(evilEngine, list, evilEngine.LJIIIIZZ, preCreateViewMode);
                }
                BuildInMethodContext.getInstance();
                try {
                    EvilEngine.this.LIZJ();
                    Result.m1866constructorimpl(Fresco.newDraweeControllerBuilder());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.eng.EvilEngine$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public EvilEngine(Context context, PreCreateViewMode preCreateViewMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preCreateViewMode, "preCreateViewMode");
        this.LJIIIIZZ = context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine_unique_id_");
        sb.append(LJIIIZ.get());
        sb.append('_');
        sb.append(new Date().getTime());
        StringBuilderCache.release(sb);
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = SetsKt__SetsKt.mutableSetOf(TempoScriptMethodModule.class);
        this.LJ = new CopyOnWriteArrayList<>();
        this.LJFF = new C802890VUu();
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.LJI = transmitThreadPoolExecutor;
        this.LJII = ExecutorsKt.from((ExecutorService) transmitThreadPoolExecutor);
        if (Intrinsics.areEqual(((LinkedHashMap) C1868230ybi.LIZ).get("tempo_mmo_reverse_config"), Boolean.TRUE)) {
            try {
                if (!SoLoader.isInitialized()) {
                    synchronized (LJIIL) {
                        if (!SoLoader.isInitialized()) {
                            SoLoader.init(context, 0);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.eng.EvilEngine", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                C1868760ycZ.LIZ(th);
            }
        }
        LJIIIZ.addAndGet(1);
        this.LIZ = new CacheController();
        LIZ(new EvilViewWidget() { // from class: X.0ycw
            @Override // X.AbstractC1868520ycB
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new TempoYogaNodeHolder(context2, this);
            }
        });
        LIZ(new C1871950yhi("text"));
        LIZ(new C1871950yhi("rich-text"));
        final C1868740ycX c1868740ycX = (C1868740ycX) this;
        LIZ(new EvilViewWidget(c1868740ycX) { // from class: X.0ygz
            @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
            public final void LIZLLL() {
                super.LIZLLL();
                LJII("onCountdownTick", new InterfaceC1868530ycC() { // from class: X.0yh2
                    @Override // X.InterfaceC1868530ycC
                    public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (holder instanceof C1871610yhA) {
                            ((C1871610yhA) holder).LJIIL = action;
                        }
                    }
                });
                LJII("onCountdownEnd", new InterfaceC1868530ycC() { // from class: X.0yh3
                    @Override // X.InterfaceC1868530ycC
                    public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (holder instanceof C1871610yhA) {
                            ((C1871610yhA) holder).LJIILIIL = action;
                        }
                    }
                });
                LJFF(new String[]{"end-time", "unit", "interval"}, new InterfaceC1868510ycA() { // from class: X.0yh9
                    @Override // X.InterfaceC1870790yfq
                    public final void LIZ(Object obj, NodeHolder holder) {
                        long j;
                        String string;
                        long j2;
                        TimeUnit unit;
                        Object first;
                        String string2;
                        Object first2;
                        Object first3;
                        String string3;
                        List value = (List) obj;
                        Intrinsics.checkNotNullParameter(value, "value");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                        if (pair != null && (first3 = pair.getFirst()) != null && (string3 = first3.toString()) != null) {
                            j = (long) Double.parseDouble(string3);
                        } else {
                            j = 0;
                        }
                        Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                        if (pair2 == null || (first2 = pair2.getFirst()) == null || (string = first2.toString()) == null) {
                            string = "seconds";
                        }
                        Pair pair3 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 2);
                        if (pair3 != null && (first = pair3.getFirst()) != null && (string2 = first.toString()) != null) {
                            j2 = (long) Double.parseDouble(string2);
                        } else {
                            j2 = 500;
                        }
                        if (holder instanceof C1871610yhA) {
                            C1871610yhA c1871610yhA = (C1871610yhA) holder;
                            if (Intrinsics.areEqual(string, "millseconds")) {
                                unit = TimeUnit.MILLISECONDS;
                            } else {
                                unit = TimeUnit.SECONDS;
                            }
                            Intrinsics.checkNotNullParameter(unit, "unit");
                            if (unit == TimeUnit.SECONDS) {
                                j *= 1000;
                            }
                            c1871610yhA.LJIILLIIL = j2;
                            c1871610yhA.LJIIZILJ = j;
                            c1871610yhA.LJJIJ();
                        }
                    }
                }, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("countdown");
                Intrinsics.checkNotNullParameter(c1868740ycX, "engine");
            }

            @Override // X.AbstractC1868520ycB
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C1871610yhA(context2, this);
            }
        });
        LIZ(new EvilImageWidget());
        LIZ(new C1873360yjz());
        LIZ(new EvilViewWidget(c1868740ycX) { // from class: X.0ygZ
            @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
            public final void LIZLLL() {
                super.LIZLLL();
                AbstractC1868520ycB.LJI(this, "direction", new InterfaceC1868480yc7() { // from class: X.0ygb
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                    @Override // X.InterfaceC1870790yfq
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(java.lang.String r3, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r4) {
                        /*
                            r2 = this;
                            java.lang.String r3 = (java.lang.String) r3
                            java.lang.String r0 = "holder"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            X.0yga r4 = (X.C1871250yga) r4
                            if (r3 == 0) goto L12
                            int r0 = r3.hashCode()
                            switch(r0) {
                                case -1383228885: goto L1c;
                                case 115029: goto L27;
                                case 3317767: goto L32;
                                case 108511772: goto L3d;
                                default: goto L12;
                            }
                        L12:
                            com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection r1 = com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection.RIGHT
                        L14:
                            java.lang.String r0 = "<set-?>"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r4.LJIIL = r1
                            return
                        L1c:
                            java.lang.String r0 = "bottom"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection r1 = com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection.BOTTOM
                            goto L14
                        L27:
                            java.lang.String r0 = "top"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection r1 = com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection.TOP
                            goto L14
                        L32:
                            java.lang.String r0 = "left"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection r1 = com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection.LEFT
                            goto L14
                        L3d:
                            java.lang.String r0 = "right"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection r1 = com.bytedance.ies.ugc.aweme.evil.widget.BounceDirection.RIGHT
                            goto L14
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1871260ygb.LIZ(java.lang.Object, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder):void");
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("bounce-view");
                Intrinsics.checkNotNullParameter(c1868740ycX, "engine");
            }

            @Override // X.AbstractC1868520ycB
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C1871250yga(context2, this);
            }
        });
        LIZ(new TempoLottieWidget());
        LIZ(new TempoInlineTextWidget());
        LIZ(new TempoInlineImageWidget(c1868740ycX));
        LIZ(new TempoSwiperWidget());
        LIZ(new EvilViewWidget() { // from class: X.0ycv
            public final boolean LJI = true;

            @Override // com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget, X.AbstractC1868520ycB
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1868520ycB
            public final boolean LJ() {
                return this.LJI;
            }

            @Override // X.AbstractC1868520ycB
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new AbstractC1870930yg4(context2, this) { // from class: X.0ycu
                    public final C1868960yct LJIIJ;
                    public final boolean LJIIJJI;

                    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
                    public final boolean LJIIIIZZ() {
                        return this.LJIIJJI;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
                    public final View LJIL() {
                        return this.LJIIJ;
                    }

                    @Override // X.AbstractC1870930yg4, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder
                    public final void LJIIIZ(NodeHolder childViewHolder) {
                        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
                        ExtKt.LIZJ(childViewHolder.LJIL(), this.LJIIJ.b);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, this);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(this, "widget");
                        this.LJIIJ = new C1868960yct(context2);
                        this.LJIIJJI = true;
                    }
                };
            }
        });
        Resources resources = this.LJIIIIZZ.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "context.resources");
        LJIIJJI = TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics());
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, this.LJII, null, new AnonymousClass2(preCreateViewMode, null), 2, null);
    }
}
