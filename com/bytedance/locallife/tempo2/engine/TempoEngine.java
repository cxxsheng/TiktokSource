package com.bytedance.locallife.tempo2.engine;

import X.AbstractC1869420ydd;
import X.AbstractC1870190yes;
import X.AbstractC1870310yf4;
import X.C12ZY;
import X.C1758870vlK;
import X.C1869270ydO;
import X.C1869340ydV;
import X.C1869350ydW;
import X.C1869360ydX;
import X.C1869390yda;
import X.C1869460ydh;
import X.C1869770yeC;
import X.C1869840yeJ;
import X.C1869890yeO;
import X.C1870050yee;
import X.C1870120yel;
import X.C1870150yeo;
import X.C1870180yer;
import X.C1870220yev;
import X.C1870410yfE;
import X.C1870680yff;
import X.C1871120ygN;
import X.C1871390ygo;
import X.C1872510yic;
import X.C1873370yk0;
import X.C501330Jea;
import X.C961590b1O;
import X.C996070bv0;
import X.InterfaceC1869210ydI;
import X.InterfaceC1869510ydm;
import X.InterfaceC1870250yey;
import android.content.Context;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.view.holder.TempoYogaNodeHolder;
import com.bytedance.locallife.tempo2.widget.TempoConsoleWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoImageWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoInlineImageWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoInlineTextWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoLottieWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder;
import com.bytedance.locallife.tempo2.widget.TempoSwiperWidgetBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS613S0200000_37;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes32.dex */
public class TempoEngine {
    public static final int LJIILLIIL = Runtime.getRuntime().availableProcessors();
    public static final AtomicInteger LJIIZILJ = new AtomicInteger(0);
    public static float LJIJ = 2.0f;
    public C1869840yeJ LIZ;
    public final C1869840yeJ LIZIZ;
    public final Lazy LIZJ;
    public final Context LIZLLL;
    public final C1869890yeO LJ;
    public final C1870150yeo LJFF;
    public final Lazy LJI;
    public final Map<String, AbstractC1870310yf4> LJII;
    public Map<String, ? extends Object> LJIIIIZZ;
    public final HashMap<String, C1870680yff> LJIIIZ;
    public final CopyOnWriteArrayList<InterfaceC1869510ydm> LJIIJ;
    public final CopyOnWriteArrayList<InterfaceC1869210ydI> LJIIJJI;
    public final TransmitThreadPoolExecutor LJIIL;
    public final TransmitThreadPoolExecutor LJIILIIL;
    public final CompletableJob LJIILJJIL;
    public final CoroutineScope LJIILL;

    public void LJ() {
        Iterator<InterfaceC1869510ydm> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
        this.LJIIJ.clear();
        C1869840yeJ c1869840yeJ = this.LIZIZ;
        c1869840yeJ.LIZ.clear();
        ((LinkedHashMap) c1869840yeJ.LJ).clear();
        ((LinkedHashMap) c1869840yeJ.LIZJ).clear();
        ((LinkedHashMap) c1869840yeJ.LIZIZ).clear();
        ((LinkedHashMap) c1869840yeJ.LIZLLL).clear();
        C1870410yfE c1870410yfE = (C1870410yfE) this.LIZJ.getValue();
        c1870410yfE.LIZIZ = true;
        c1870410yfE.LIZJ = false;
        QmiHandler.removeCallbacks2(c1870410yfE.LJ, c1870410yfE.LJFF);
        Job.DefaultImpls.cancel$default((Job) this.LJIILJJIL, (CancellationException) null, 1, (Object) null);
        this.LIZ = null;
        C1869360ydX.LIZ();
    }

    public final TempoView LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TempoView tempoView = new TempoView(context);
        tempoView.setTempoEngine(this);
        return tempoView;
    }

    public final void LIZJ(AbstractC1870310yf4 widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJII.put(widget.LIZ, widget);
    }

    public final void LJI(String templateUrl) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        DefaultPipeLineController.LJ(new C1869460ydh(templateUrl), this, null, 4);
    }

    public final void LJIIIZ(C1872510yic widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (((LinkedHashMap) this.LJII).get(widget.LIZ) == null) {
            this.LJII.put(widget.LIZ, widget);
        }
    }

    public final AbstractC1870310yf4 LIZLLL(String str) {
        AbstractC1870310yf4 abstractC1870310yf4 = (AbstractC1870310yf4) ((LinkedHashMap) this.LJII).get(str);
        if (abstractC1870310yf4 != null) {
            if (!abstractC1870310yf4.LJFF) {
                synchronized (abstractC1870310yf4) {
                    if (!abstractC1870310yf4.LJFF) {
                        abstractC1870310yf4.LIZLLL();
                        abstractC1870310yf4.LJFF = true;
                    }
                }
            }
            return abstractC1870310yf4;
        }
        return null;
    }

    public final void LIZ(InterfaceC1869510ydm loadTask) {
        Intrinsics.checkNotNullParameter(loadTask, "loadTask");
        if (this.LJIIJ.isEmpty()) {
            C1869390yda.LIZ("TempoEngineLog", AFLambdaS335S0000000_37.get$arr$(271));
            return;
        }
        Iterator<InterfaceC1869510ydm> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            InterfaceC1869510ydm next = it.next();
            String strLIZJ = next.LIZJ();
            if (strLIZJ != null && Intrinsics.areEqual(strLIZJ, loadTask.LIZJ())) {
                C1869390yda.LIZ("TempoEngineLog", new ALambdaS868S0100000_37(next, 231));
                next.cancel();
            }
        }
    }

    @DebugMetadata(c = "com.bytedance.locallife.tempo2.engine.TempoEngine$1", f = "TempoEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.locallife.tempo2.engine.TempoEngine$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1870120yel $options;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1870120yel c1870120yel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$options = c1870120yel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TempoEngine.this.new AnonymousClass1(this.$options, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<AbstractC1870310yf4> list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) TempoEngine.this.LJII).values());
                C1870120yel c1870120yel = this.$options;
                TempoEngine tempoEngine = TempoEngine.this;
                for (AbstractC1870310yf4 abstractC1870310yf4 : list) {
                    if (!abstractC1870310yf4.LJFF) {
                        synchronized (abstractC1870310yf4) {
                            if (!abstractC1870310yf4.LJFF) {
                                abstractC1870310yf4.LIZLLL();
                                abstractC1870310yf4.LJFF = true;
                            }
                        }
                    }
                }
                PreCreateViewMode mode = c1870120yel.LIZJ;
                if (mode != PreCreateViewMode.NONE) {
                    C1869840yeJ c1869840yeJ = tempoEngine.LIZIZ;
                    Map<String, AbstractC1870310yf4> tempoWidgetMap = tempoEngine.LJII;
                    Context context = tempoEngine.LIZLLL;
                    Map<String, Integer> map = c1870120yel.LIZLLL;
                    boolean z = c1870120yel.LJ.LJFF;
                    c1869840yeJ.getClass();
                    Intrinsics.checkNotNullParameter(tempoWidgetMap, "tempoWidgetMap");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(mode, "mode");
                    if (mode == PreCreateViewMode.CUSTOM) {
                        if (map != null && !map.isEmpty()) {
                            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                                AbstractC1870310yf4 abstractC1870310yf42 = (AbstractC1870310yf4) ((LinkedHashMap) tempoWidgetMap).get(entry.getKey());
                                if (abstractC1870310yf42 != null && entry.getValue().intValue() > 0) {
                                    c1869840yeJ.LIZJ(entry.getValue().intValue(), abstractC1870310yf42, context, z);
                                }
                            }
                        }
                    } else {
                        for (AbstractC1870310yf4 abstractC1870310yf43 : list) {
                            if (abstractC1870310yf43 instanceof C1871390ygo) {
                                i = 20;
                            } else if (abstractC1870310yf43 instanceof TempoImageWidgetBuilder) {
                                i = 10;
                            } else if (mode != PreCreateViewMode.IMPORTANT) {
                                i = 5;
                            }
                            c1869840yeJ.LIZJ(i, abstractC1870310yf43, context, z);
                        }
                    }
                }
                try {
                    Result.m1866constructorimpl(Fresco.newDraweeControllerBuilder());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.eng.TempoEngine$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C1870220yev.LJ();
                C1869350ydW.LIZ.LIZ("tempo2_precreate_view_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("totalDuration", String.valueOf(jElapsedRealtime2)), TuplesKt.to("mode", this.$options.LIZJ.toString()), TuplesKt.to("engineName", TempoEngine.this.getClass().getName())));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public TempoEngine(C1870120yel options) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        Intrinsics.checkNotNullParameter(options, "options");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("engine_unique_id_");
        AtomicInteger atomicInteger = LJIIZILJ;
        sb.append(atomicInteger.get());
        sb.append('_');
        sb.append(new Date().getTime());
        StringBuilderCache.release(sb);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(272));
        Context context = options.LIZ;
        this.LIZLLL = context;
        this.LJ = options.LJ;
        C1758870vlK c1758870vlK = options.LJFF;
        C1870180yer c1870180yer = options.LJII;
        C1870150yeo c1870150yeo = options.LJI;
        this.LJFF = c1870150yeo;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 234));
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new CopyOnWriteArrayList<>();
        CopyOnWriteArrayList<InterfaceC1869210ydI> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(C1870050yee.a);
        copyOnWriteArrayList.add(C1869340ydV.a);
        if (C1869770yeC.LIZIZ) {
            copyOnWriteArrayList.add(C1869270ydO.a);
        }
        this.LJIIJJI = copyOnWriteArrayList;
        options.LJI.getClass();
        if (c1870150yeo.LIZ) {
            int i = LJIILLIIL + 1;
            transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Guk
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable, "tempo_view_tree_parallel");
                    transmitThread.setDaemon(false);
                    ThreadMethodProxy.setPriority(transmitThread, 10);
                    return transmitThread;
                }
            });
        } else {
            transmitThreadPoolExecutor = null;
        }
        this.LJIIL = transmitThreadPoolExecutor;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor2 = new TransmitThreadPoolExecutor(0, 4, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.LJIILIIL = transmitThreadPoolExecutor2;
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from((ExecutorService) transmitThreadPoolExecutor2);
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.LJIILJJIL = completableJobSupervisorJob$default;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(executorCoroutineDispatcherFrom.plus(completableJobSupervisorJob$default).plus(new C501330Jea(CoroutineExceptionHandler.Key)));
        this.LJIILL = CoroutineScope;
        InterfaceC1870250yey interfaceC1870250yey = options.LIZIZ;
        if (interfaceC1870250yey != null) {
            interfaceC1870250yey.LIZ();
        }
        atomicInteger.addAndGet(1);
        this.LIZIZ = new C1869840yeJ();
        LIZJ(new C1872510yic() { // from class: X.0yep
            @Override // X.AbstractC1870310yf4
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new TempoYogaNodeHolder(context2, this);
            }
        });
        LIZJ(new C1871390ygo("text", c1870180yer));
        LIZJ(new C1871390ygo("rich-text", c1870180yer));
        final AbstractC1870190yes abstractC1870190yes = (AbstractC1870190yes) this;
        LIZJ(new C1872510yic(abstractC1870190yes) { // from class: X.0ygy
            @Override // X.C1872510yic, X.AbstractC1870310yf4
            public final void LIZLLL() {
                super.LIZLLL();
                LJIIIIZZ("onCountdownTick", new InterfaceC1870330yf6() { // from class: X.0yh0
                    @Override // X.InterfaceC1870330yf6
                    public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (holder instanceof C1871480ygx) {
                            ((C1871480ygx) holder).LJIILLIIL = action;
                        }
                    }
                });
                LJIIIIZZ("onCountdownEnd", new InterfaceC1870330yf6() { // from class: X.0yh1
                    @Override // X.InterfaceC1870330yf6
                    public final void LIZ(NodeHolder holder, Function1<? super Map<String, ? extends Object>, Unit> action) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (holder instanceof C1871480ygx) {
                            ((C1871480ygx) holder).LJIIZILJ = action;
                        }
                    }
                });
                LJI(new String[]{"end-time", "unit", "interval"}, new InterfaceC1870350yf8() { // from class: X.0yh8
                    /* JADX WARN: Type inference failed for: r9v0, types: [X.0yh4, X.0yhB] */
                    @Override // X.InterfaceC1870800yfr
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
                        if (holder instanceof C1871480ygx) {
                            final C1871480ygx c1871480ygx = (C1871480ygx) holder;
                            if (Intrinsics.areEqual(string, "millseconds")) {
                                unit = TimeUnit.MILLISECONDS;
                            } else {
                                unit = TimeUnit.SECONDS;
                            }
                            Intrinsics.checkNotNullParameter(unit, "unit");
                            c1871480ygx.LJIJJ = j2;
                            if (unit == TimeUnit.SECONDS) {
                                j *= 1000;
                            }
                            long jCurrentTimeMillis = j - System.currentTimeMillis();
                            C1871550yh4 c1871550yh4 = c1871480ygx.LJIJI;
                            if (c1871550yh4 != null) {
                                c1871550yh4.LIZ();
                            }
                            ?? r9 = new AbstractC1871620yhB(jCurrentTimeMillis, c1871480ygx.LJIJJ) { // from class: X.0yh4
                                @Override // X.AbstractC1871620yhB
                                public final void LIZIZ() {
                                    c1871480ygx.LJJ(0L);
                                    Function1<? super Map<String, ? extends Object>, Unit> function1 = c1871480ygx.LJIIZILJ;
                                    if (function1 != null) {
                                        function1.invoke(null);
                                    }
                                }

                                @Override // X.AbstractC1871620yhB
                                public final void LIZJ(long j3) {
                                    c1871480ygx.LJJ(j3);
                                    Function1<? super Map<String, ? extends Object>, Unit> function1 = c1871480ygx.LJIILLIIL;
                                    if (function1 != null) {
                                        function1.invoke(null);
                                    }
                                }
                            };
                            c1871480ygx.LJIJI = r9;
                            synchronized (r9) {
                                r9.LIZLLL = false;
                                if (r9.LIZ <= 0) {
                                    r9.LIZIZ();
                                    return;
                                }
                                r9.LIZJ = SystemClock.elapsedRealtime() + r9.LIZ;
                                HandlerC1871630yhC handlerC1871630yhC = r9.LJ;
                                handlerC1871630yhC.sendMessage(handlerC1871630yhC.obtainMessage(1));
                            }
                        }
                    }
                }, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("countdown");
                Intrinsics.checkNotNullParameter(abstractC1870190yes, "engine");
            }

            @Override // X.AbstractC1870310yf4
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C1871480ygx(context2, this);
            }
        });
        LIZJ(new TempoImageWidgetBuilder(c1758870vlK));
        LIZJ(new C1873370yk0());
        LIZJ(new C1872510yic(abstractC1870190yes) { // from class: X.0ygW
            @Override // X.C1872510yic, X.AbstractC1870310yf4
            public final void LIZLLL() {
                super.LIZLLL();
                AbstractC1870310yf4.LJII(this, "direction", new InterfaceC1870020yeb() { // from class: X.0ygY
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                    java.lang.NullPointerException
                     */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                    @Override // X.InterfaceC1870800yfr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(java.lang.String r3, com.bytedance.locallife.tempo2.view.holder.NodeHolder r4) {
                        /*
                            r2 = this;
                            java.lang.String r3 = (java.lang.String) r3
                            java.lang.String r0 = "holder"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            X.0ygX r4 = (X.C1871220ygX) r4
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
                            com.bytedance.locallife.tempo2.widget.BounceDirection r1 = com.bytedance.locallife.tempo2.widget.BounceDirection.RIGHT
                        L14:
                            java.lang.String r0 = "<set-?>"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            r4.LJIILLIIL = r1
                            return
                        L1c:
                            java.lang.String r0 = "bottom"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.locallife.tempo2.widget.BounceDirection r1 = com.bytedance.locallife.tempo2.widget.BounceDirection.BOTTOM
                            goto L14
                        L27:
                            java.lang.String r0 = "top"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.locallife.tempo2.widget.BounceDirection r1 = com.bytedance.locallife.tempo2.widget.BounceDirection.TOP
                            goto L14
                        L32:
                            java.lang.String r0 = "left"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.locallife.tempo2.widget.BounceDirection r1 = com.bytedance.locallife.tempo2.widget.BounceDirection.LEFT
                            goto L14
                        L3d:
                            java.lang.String r0 = "right"
                            boolean r0 = r3.equals(r0)
                            if (r0 == 0) goto L12
                            com.bytedance.locallife.tempo2.widget.BounceDirection r1 = com.bytedance.locallife.tempo2.widget.BounceDirection.RIGHT
                            goto L14
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1871230ygY.LIZ(java.lang.Object, com.bytedance.locallife.tempo2.view.holder.NodeHolder):void");
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("bounce-view");
                Intrinsics.checkNotNullParameter(abstractC1870190yes, "engine");
            }

            @Override // X.AbstractC1870310yf4
            public final NodeHolder LIZ(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new C1871220ygX(context2, this);
            }
        });
        LIZJ(new TempoLottieWidgetBuilder());
        LIZJ(new TempoLynxWidgetBuilder());
        LIZJ(new TempoInlineTextWidgetBuilder());
        LIZJ(new TempoInlineImageWidgetBuilder(abstractC1870190yes));
        LIZJ(new TempoSwiperWidgetBuilder());
        LIZJ(new C1872510yic() { // from class: X.0yeq
            public final boolean LJI = true;

            @Override // X.C1872510yic, X.AbstractC1870310yf4
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1870310yf4
            public final boolean LJ() {
                return this.LJI;
            }

            @Override // X.AbstractC1870310yf4
            public final NodeHolder LIZ(final Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                return new NodeViewHolder(context2, this) { // from class: X.0yfP
                    public final C1870510yfO LJIILJJIL;
                    public final boolean LJIILL;

                    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
                    public final boolean LJI() {
                        return this.LJIILL;
                    }

                    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
                    public final View LJIILL() {
                        return this.LJIILJJIL;
                    }

                    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
                    public final void LJII(NodeHolder childViewHolder) {
                        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
                        ExtKt.LIZLLL(childViewHolder.LJIILL(), this.LJIILJJIL.b);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2, this);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(this, "widget");
                        this.LJIILJJIL = new C1870510yfO(context2);
                        this.LJIILL = true;
                    }
                };
            }
        });
        LIZJ(new TempoConsoleWidgetBuilder());
        LJIJ = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass1(options, null), 3, null);
    }

    public final void LJFF(AbstractC1870310yf4 widget, boolean z) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        C1869840yeJ c1869840yeJ = this.LIZIZ;
        Context context = this.LIZLLL;
        c1869840yeJ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        NodeHolder nodeHolderLIZ = widget.LIZ(context);
        if (z && nodeHolderLIZ != null) {
            nodeHolderLIZ.LJIILIIL();
        }
        ConcurrentLinkedQueue<NodeHolder> concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) c1869840yeJ.LIZLLL).get(widget.LIZ);
        if (concurrentLinkedQueue == null) {
            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
            c1869840yeJ.LIZLLL.put(widget.LIZ, concurrentLinkedQueue);
        }
        concurrentLinkedQueue.offer(nodeHolderLIZ);
    }

    public static void LJIIIIZZ(C1871120ygN c1871120ygN, String str, C961590b1O preloadOptions) {
        c1871120ygN.getClass();
        Intrinsics.checkNotNullParameter(preloadOptions, "preloadOptions");
        C1869460ydh c1869460ydh = new C1869460ydh(str);
        TempoView tempoViewLIZIZ = c1871120ygN.LIZIZ(new C12ZY(c1871120ygN.LIZLLL));
        C996070bv0 c996070bv0 = new C996070bv0(null, null, 0.0f, null, true, preloadOptions, 1903);
        C1869390yda.LIZ("TempoEngineLog", new ALambdaS846S0100000_15((AbstractC1869420ydd) c1869460ydh, 553));
        DefaultPipeLineController.LIZJ(c1869460ydh, System.currentTimeMillis(), tempoViewLIZIZ, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), c996070bv0, null, null, new ALambdaS974S0100000_37(c1869460ydh, 17));
    }

    public static void LJII(TempoEngine tempoEngine, Context context, String str, Map map, C961590b1O c961590b1O, int i) {
        Map mapEmptyMap = map;
        C961590b1O preloadOptions = c961590b1O;
        String str2 = str;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            mapEmptyMap = null;
        }
        if ((i & 32) != 0) {
            preloadOptions = new C961590b1O(null, 3, 0);
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preloadOptions, "preloadOptions");
        if (str2 != null) {
            C1869460ydh c1869460ydh = new C1869460ydh(str2);
            C1869390yda.LIZ("TempoEngineLog", new ALambdaS846S0100000_15((AbstractC1869420ydd) c1869460ydh, 552));
            TempoView tempoViewLIZIZ = tempoEngine.LIZIZ(context);
            C996070bv0 c996070bv0 = new C996070bv0(null, null, 0.0f, null, true, preloadOptions, 1903);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            tempoEngine.LJIIJ.add(DefaultPipeLineController.LIZJ(c1869460ydh, jCurrentTimeMillis, tempoViewLIZIZ, mapEmptyMap, MapsKt__MapsKt.emptyMap(), c996070bv0, null, null, new ALambdaS613S0200000_37(tempoEngine, c1869460ydh, 4)));
        }
    }
}
