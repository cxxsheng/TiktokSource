package com.ss.android.ugc.aweme.platform.collect.base;

import X.C1341150kta;
import X.C1341190kte;
import X.C1341200ktf;
import X.C1341320ktr;
import X.InterfaceC1074120dwt;
import X.InterfaceC1340110kru;
import X.InterfaceC1340670kso;
import X.InterfaceC1340760ksx;
import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import X.InterfaceC1340810kt2;
import X.InterfaceC1341160ktb;
import X.InterfaceC1341170ktc;
import X.InterfaceC1341230kti;
import X.InterfaceC1341240ktj;
import X.InterfaceC1341270ktm;
import X.InterfaceC1341300ktp;
import X.InterfaceC1341310ktq;
import Y.AObjectS221S0300000_28;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectController;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.DefaultCollectRequester;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CollectClient<T extends InterfaceC1340790kt0, MT extends InterfaceC1341160ktb<T>, V extends InterfaceC1340780ksz, R> implements InterfaceC1340110kru {
    public static final C1341320ktr LJJ = new Object() { // from class: X.0ktr
    };
    public final InterfaceC1341270ktm<T, R> LIZ;
    public final InterfaceC1340670kso<T> LIZIZ;
    public final ICollectEventManager<T> LIZJ;
    public final InterfaceC1340760ksx<T, V, R> LIZLLL;
    public final InterfaceC1341170ktc<T, MT, R> LJ;
    public final InterfaceC1074120dwt<T> LJFF;
    public final InterfaceC1341230kti<T, R> LJI;
    public final InterfaceC1341300ktp<T, R> LJII;
    public final String LJIIIIZZ;
    public final InterfaceC1341240ktj<T, V> LJIIIZ;
    public final Lazy LJIIJ;
    public T LJIIJJI;
    public final List<Function0<Unit>> LJIIL;
    public Context LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public LifecycleOwner LJIILLIIL;
    public boolean LJIIZILJ;
    public From LJIJ;
    public boolean LJIJI;
    public Function2<? super Boolean, ? super InterfaceC1340790kt0, Boolean> LJIJJ;
    public Function1<? super InterfaceC1340790kt0, Unit> LJIJJLI;
    public Function2<? super T, ? super Boolean, Unit> LJIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class From {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ From[] $VALUES;
        public static final From FROM_COLLECT_FOLDER;
        public static final From LONG_PRESS_BUTTON;
        public static final From ON_EVENT_PAD_KEY_EVENT;
        public static final From ON_FEED_BOTTOM_COLLECT_BTN;
        public static final From ON_FEED_BOTTOM_LEFT_COLLECT_MODULE;
        public static final From O_COMPONENT_COLLECT;
        public final String value;

        public static EnumEntries<From> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static From[] values() {
            return (From[]) $VALUES.clone();
        }

        static {
            From from = new From("LONG_PRESS_BUTTON", 0, "long_press_button");
            LONG_PRESS_BUTTON = from;
            From from2 = new From("FROM_COLLECT_FOLDER", 1, "from_collect_folder");
            FROM_COLLECT_FOLDER = from2;
            From from3 = new From("ON_EVENT_PAD_KEY_EVENT", 2, "onEventPadKeyEvent");
            ON_EVENT_PAD_KEY_EVENT = from3;
            From from4 = new From("O_COMPONENT_COLLECT", 3, "o_component_collect");
            O_COMPONENT_COLLECT = from4;
            From from5 = new From("ON_FEED_BOTTOM_LEFT_COLLECT_MODULE", 4, "detail_feed_bottom_left_collect_module");
            ON_FEED_BOTTOM_LEFT_COLLECT_MODULE = from5;
            From from6 = new From("ON_FEED_BOTTOM_COLLECT_BTN", 5, "feed_bottom_collect_btn");
            ON_FEED_BOTTOM_COLLECT_BTN = from6;
            From[] fromArr = {from, from2, from3, from4, from5, from6};
            $VALUES = fromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fromArr);
        }

        public static From valueOf(String str) {
            return (From) Enum.valueOf(From.class, str);
        }

        public From(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.InterfaceC1340110kru
    public final Context context() {
        return this.LJIILIIL;
    }

    public final String LIZJ() {
        String str = this.LJIILL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1340110kru
    public final String LJI() {
        String str = this.LJIILJJIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZLLL() {
        T t2 = this.LJIIJJI;
        if (t2 != null) {
            return t2.LIZ();
        }
        return false;
    }

    public final void LJIIIZ() {
        Object objCreateFailure;
        if (!this.LJIIZILJ) {
            return;
        }
        try {
            this.LJIIIZ.unBindView();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla.col.ba.col7", "unbi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            this.LJI.LIZJ(this.LJIIIZ.getClass(), this.LJIIIIZZ, "controller.unBindView()");
        }
        this.LJIILIIL = null;
        Iterator<Function0<Unit>> it = this.LJIIL.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) this.LJIIL).clear();
        this.LJIIZILJ = false;
    }

    public final Function0<Unit> LJFF(Function2<? super T, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIL = listener;
        return new ALambdaS859S0100000_28(this, 535);
    }

    public final void LJ(InterfaceC1341310ktq listener) {
        String strId;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIIZILJ) {
            T t2 = this.LJIIJJI;
            if (t2 != null && (strId = t2.id()) != null) {
                this.LIZJ.LIZ(strId, listener, this.LJIILLIIL);
                return;
            } else {
                AFLambdaS326S0000000_28.get$arr$(452);
                return;
            }
        }
        throw new Exception("must call after bindView");
    }

    /* renamed from: com.ss.android.ugc.aweme.platform.collect.base.CollectClient$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Function1<InterfaceC1340790kt0, ? extends Unit>, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit>, Unit> {
        public AnonymousClass1(Object obj) {
            super(2, obj, CollectClient.class, "triggerCollectStateSwitch", "triggerCollectStateSwitch(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Function1<InterfaceC1340790kt0, ? extends Unit> function1, Function2<? super Integer, ? super Function1<? super Context, ? extends Unit>, ? extends Unit> function2) {
            invoke2((Function1<InterfaceC1340790kt0, Unit>) function1, (Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit>) function2);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final Function1<InterfaceC1340790kt0, Unit> p0, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            final CollectClient collectClient = (CollectClient) this.receiver;
            final T t2 = collectClient.LJIIJJI;
            if (t2 != null) {
                collectClient.LJI.LIZIZ(collectClient.LJIIIIZZ, t2, "clickView");
                final boolean z = !t2.LIZ();
                collectClient.LIZIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.platform.collect.base.CollectClient$triggerCollectStateSwitch$allow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ICollectEventManager.CollectEventReason collectEventReason;
                        CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient2 = collectClient;
                        collectClient2.LJI.LJFF(collectClient2.LJIIIIZZ, t2);
                        CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient3 = collectClient;
                        if (collectClient3.LJIJI) {
                            collectClient3.LJFF.LIZ(collectClient3, z, t2);
                        }
                        Function2<? super Boolean, ? super InterfaceC1340790kt0, Boolean> function2 = collectClient.LJIJJ;
                        if (function2 != null && function2.invoke(Boolean.valueOf(z), t2).booleanValue()) {
                            collectClient.LJIJJLI.invoke(t2);
                        } else {
                            collectClient.LJ.LIZLLL(z);
                            CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient4 = collectClient;
                            ICollectEventManager<T> iCollectEventManager = collectClient4.LIZJ;
                            InterfaceC1340790kt0 interfaceC1340790kt0 = t2;
                            if (z) {
                                collectEventReason = ICollectEventManager.CollectEventReason.COLLECT;
                            } else {
                                collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT;
                            }
                            iCollectEventManager.LIZIZ(interfaceC1340790kt0, collectEventReason, collectClient4.LJIIIIZZ);
                            CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient5 = collectClient;
                            collectClient5.LJI.LJII(t2, collectClient5.LJIIIIZZ, z);
                            CollectClient<InterfaceC1340790kt0, InterfaceC1341160ktb<Object>, InterfaceC1340780ksz, Object> collectClient6 = collectClient;
                            collectClient6.LIZ.LIZIZ(t2, collectClient6.LJI(), z);
                            Function2<? super T, ? super Boolean, Unit> function22 = collectClient.LJIL;
                            if (function22 != 0) {
                                function22.invoke(t2, Boolean.valueOf(z));
                            }
                            p0.invoke(t2);
                        }
                        return Unit.INSTANCE;
                    }
                }, p1);
                collectClient.LJIJ = null;
                collectClient.LJIJI = true;
            }
        }
    }

    public static void LJIIIIZZ(CollectClient collectClient, From from) {
        collectClient.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        T t2 = collectClient.LJIIJJI;
        if (t2 != null) {
            collectClient.LJIJ = from;
            collectClient.LJIJI = true;
            collectClient.LJI.LIZIZ(collectClient.LJIIIIZZ, t2, from.getValue());
            InterfaceC1340780ksz view = collectClient.LJIIIZ.getView();
            if (view != null) {
                view.performClick();
            }
        }
    }

    public final void LIZIZ(Function0<Unit> successCallback, Function2<? super Integer, ? super Function1<? super Context, Unit>, Unit> function2) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        T t2 = this.LJIIJJI;
        if (t2 == null) {
            return;
        }
        try {
            this.LIZIZ.LIZ(this, t2, successCallback, new AObjectS221S0300000_28(this, t2, function2, 1));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla.col.ba.col7", "chall", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            InterfaceC1341230kti<T, R> interfaceC1341230kti = this.LJI;
            String str = this.LJIIIIZZ;
            Class<?> cls = this.LIZIZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checker.checkAllow ");
            sb.append(t2.id());
            interfaceC1341230kti.LIZJ(cls, str, StringBuilderCache.release(sb));
            if (function2 != null) {
                function2.invoke(-1, AFLambdaS386S0000000_28.get$arr$(114));
            }
        }
    }

    public final void onCollectEvent(T collectData, ICollectEventManager.CollectEventReason reason, String from) {
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZJ.LIZIZ(collectData, reason, from);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031 A[Catch: all -> 0x003c, TryCatch #0 {all -> 0x003c, blocks: (B:12:0x0031, B:13:0x0036, B:8:0x0029, B:10:0x002d), top: B:42:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(T r16, com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager.CollectEventReason r17, java.lang.String r18) {
        /*
            r15 = this;
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "ocol1stacha"
            java.lang.String r3 = "c.s.a.u.aw.pla.col.ba.col7"
            X.0kti<T extends X.0kt0, R> r9 = r15.LJI
            java.lang.String r10 = r15.LJIIIIZZ
            r11 = r16
            boolean r12 = r11.LIZ()
            r14 = r18
            r13 = r17
            r9.LJI(r10, r11, r12, r13, r14)
            T extends X.0kt0 r0 = r15.LJIIJJI
            r9 = 1
            if (r11 != r0) goto L22
            r8 = 1
        L1f:
            if (r8 == 0) goto L31
            goto L29
        L22:
            r8 = 0
            X.0ktc<T extends X.0kt0, MT extends X.0ktb<T>, R> r0 = r15.LJ
            r0.LIZJ(r11)
            goto L1f
        L29:
            com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager$CollectEventReason r0 = com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager.CollectEventReason.COLLECT_SUCCESS     // Catch: java.lang.Throwable -> L3c
            if (r13 == r0) goto L36
            com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager$CollectEventReason r0 = com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS     // Catch: java.lang.Throwable -> L3c
            if (r13 == r0) goto L36
        L31:
            X.0ktj<T extends X.0kt0, V extends X.0ksz> r0 = r15.LJIIIZ     // Catch: java.lang.Throwable -> L3c
            r0.LIZ(r11, r13)     // Catch: java.lang.Throwable -> L3c
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3c
            goto L47
        L3c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L47:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L5c
            X.0kti<T extends X.0kt0, R> r7 = r15.LJI
            java.lang.String r2 = r15.LJIIIIZZ
            X.0ktj<T extends X.0kt0, V extends X.0ksz> r0 = r15.LJIIIZ
            java.lang.Class r1 = r0.getClass()
            java.lang.String r0 = "controller.setViewDataWhenUpdateFromEvent(collectData, reason)"
            r7.LIZJ(r1, r2, r0)
        L5c:
            if (r8 == 0) goto Ld4
            kotlin.Lazy r0 = r15.LJIIJ
            java.lang.Object r0 = r0.getValue()
            java.util.Set r0 = (java.util.Set) r0
            java.util.Iterator r10 = r0.iterator()
        L6a:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Ld4
            java.lang.Object r2 = r10.next()
            X.0kt2 r2 = (X.InterfaceC1340810kt2) r2
            int[] r1 = X.C1341250ktk.LIZ     // Catch: java.lang.Throwable -> L9f
            int r0 = r13.ordinal()     // Catch: java.lang.Throwable -> L9f
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L9f
            if (r1 == r9) goto L8a
            r0 = 2
            if (r1 == r0) goto L8a
            r0 = 3
            if (r1 == r0) goto L92
            r0 = 4
            if (r1 == r0) goto L92
            goto L99
        L8a:
            boolean r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L9f
            r2.LIZJ(r0)     // Catch: java.lang.Throwable -> L9f
            goto L99
        L92:
            boolean r0 = r11.LIZ()     // Catch: java.lang.Throwable -> L9f
            r2.LIZLLL(r0)     // Catch: java.lang.Throwable -> L9f
        L99:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9f
            goto Laa
        L9f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        Laa:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L6a
            X.0kti<T extends X.0kt0, R> r8 = r15.LJI
            java.lang.String r7 = r15.LJIIIIZZ
            java.lang.Class r2 = r0.getClass()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "分发给响应 "
            r1.append(r0)
            r1.append(r13)
            r0 = 32
            r1.append(r0)
            r1.append(r14)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8.LIZJ(r2, r7, r0)
            goto L6a
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.platform.collect.base.CollectClient.LJII(X.0kt0, com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager$CollectEventReason, java.lang.String):void");
    }

    public final void LIZ(V view, MT collectData, String enterFrom, String enterMethod, LifecycleOwner lifecycleOwner) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        view.onBind();
        ((ArrayList) this.LJIIL).add(new ALambdaS859S0100000_28(view, 533));
        this.LJIIZILJ = true;
        this.LJIILIIL = view.context();
        this.LJIILJJIL = enterFrom;
        this.LJIILL = enterMethod;
        this.LJIILLIIL = lifecycleOwner;
        T t2 = (T) collectData.LIZIZ();
        this.LJIIJJI = t2;
        ((ArrayList) this.LJIIL).add(this.LIZ.LIZ(new CollectClient$initRequester$1(this), new CollectClient$initRequester$2(this)));
        ((ArrayList) this.LJIIL).add(this.LIZJ.LIZ(t2.id(), new C1341190kte(this), lifecycleOwner));
        ((ArrayList) this.LJIIL).add(this.LIZJ.LIZJ(t2.id(), new C1341200ktf(this), lifecycleOwner));
        for (InterfaceC1340810kt2 interfaceC1340810kt2 : (Set) this.LJIIJ.getValue()) {
            interfaceC1340810kt2.LIZIZ(view, t2, this);
            ((ArrayList) this.LJIIL).add(new ALambdaS859S0100000_28(interfaceC1340810kt2, (InterfaceC1340810kt2<InterfaceC1340790kt0, InterfaceC1340780ksz, Object>) 534));
        }
        this.LJ.LIZ(collectData);
        try {
            this.LJIIIZ.LIZJ(view);
            this.LJIIIZ.LIZIZ(t2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla.col.ba.col7", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            this.LJI.LIZJ(this.LJIIIZ.getClass(), this.LJIIIIZZ, " controller.setViewDataWhenInit(immutableData)");
        }
    }

    public CollectClient(DefaultCollectRequester requester, InterfaceC1340670kso checker, CollectEventManager eventManager, InterfaceC1340760ksx responseComponentStrategy, C1341150kta statusManager, InterfaceC1074120dwt mob, InterfaceC1341230kti logger, InterfaceC1341300ktp monitor, String tag, CollectController controller) {
        Intrinsics.checkNotNullParameter(requester, "requester");
        Intrinsics.checkNotNullParameter(checker, "checker");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(responseComponentStrategy, "responseComponentStrategy");
        Intrinsics.checkNotNullParameter(statusManager, "statusManager");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = requester;
        this.LIZIZ = checker;
        this.LIZJ = eventManager;
        this.LIZLLL = responseComponentStrategy;
        this.LJ = statusManager;
        this.LJFF = mob;
        this.LJI = logger;
        this.LJII = monitor;
        this.LJIIIIZZ = tag;
        this.LJIIIZ = controller;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 536));
        this.LJIIL = new ArrayList();
        this.LJIJI = true;
        this.LJIJJLI = AFLambdaS386S0000000_28.get$arr$(115);
        controller.LIZ = this;
        controller.LIZIZ = new AnonymousClass1(this);
    }
}
