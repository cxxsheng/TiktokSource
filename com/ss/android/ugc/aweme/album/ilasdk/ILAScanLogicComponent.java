package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776240wDL;
import X.C23635097u;
import X.C676440QYl;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC525960KdD;
import X.InterfaceC675470QUs;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$2;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$3;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$4;
import com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$initObserver$5;
import com.ss.android.ugc.aweme.album.ilasdk.callback.ILAScanObserver;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScan;
import com.ss.android.ugc.aweme.album.settings.AlbumOptiScanV2;
import com.ss.android.ugc.aweme.album.widget.FastScrollDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class ILAScanLogicComponent extends LogicComponent<InterfaceC525960KdD> implements InterfaceC525960KdD, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final Scene b;
    public final Lazy c;
    public final Lazy d;
    public final C676440QYl e;
    public volatile int f;
    public volatile boolean g;
    public volatile ILAScanObserver h;
    public final C680150QfK i;
    public final MutableLiveData<Integer> j;
    public final C23635097u k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC525960KdD
    public final MutableLiveData vN0() {
        return this.j;
    }

    public final ChooseMediaViewModel s0() {
        return (ChooseMediaViewModel) this.c.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ILAScanLogicComponent.class, "fastScrollDispatcher", "getFastScrollDispatcher()Lcom/ss/android/ugc/aweme/album/widget/FastScrollDispatcher;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlinx.coroutines.Job] */
    @Override // X.InterfaceC525960KdD
    public final void Az0() {
        String string;
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ILAScanLogicComponent:startScan] component call. from: ");
        StackTraceElement[] stackTrace = new RuntimeException("").getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, 2);
        if (stackTraceElement != null) {
            string = stackTraceElement.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c1776240wDL.LIZ(StringBuilderCache.release(sb));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$startScan$1(this, objectRef, null, null), 2, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C676440QYl c676440QYl = this.e;
        c676440QYl.getClass();
        try {
            c676440QYl.LIZIZ.writeLock().lock();
            ((LinkedHashMap) c676440QYl.LIZ).clear();
            c676440QYl.LIZIZ.writeLock().unlock();
            Lazy lazy = SCreationConfig.LIZ;
            if (((Boolean) SCreationConfig.LJIJJ.getValue()).booleanValue()) {
                ((ConcurrentHashMap) ILASDKExt.LIZIZ.getValue()).clear();
            }
            FastScrollDispatcher fastScrollDispatcher = (FastScrollDispatcher) this.i.getValue(this, l[0]);
            C23635097u listener = this.k;
            fastScrollDispatcher.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            fastScrollDispatcher.LIZIZ.remove(listener);
            this.h = null;
        } catch (Throwable th) {
            c676440QYl.LIZIZ.writeLock().unlock();
            throw th;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1", f = "ILAScanLogicComponent.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ILAScanLogicComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1$2", f = "ILAScanLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    C1776240wDL.LIZJ.LJII((Throwable) this.L$0);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1$1", f = "ILAScanLogicComponent.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.album.ilasdk.ILAScanLogicComponent$onCreate$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02181 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
            public /* synthetic */ Object L$0;
            public int label;

            public C02181(Continuation<? super C02181> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02181 c02181 = new C02181(continuation);
                c02181.L$0 = obj;
                return c02181;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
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
                    FlowCollector flowCollector = (FlowCollector) this.L$0;
                    ILASDKInitializer.LIZ.LIZIZ();
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (flowCollector.emit(unit, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                Flow flowM3542catch = FlowKt.m3542catch(FlowKt.flowOn(FlowKt.flow(new C02181(null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), new AnonymousClass2(null));
                final ILAScanLogicComponent iLAScanLogicComponent = ILAScanLogicComponent.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.097q
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        ILAScanLogicComponent iLAScanLogicComponent2 = iLAScanLogicComponent;
                        iLAScanLogicComponent2.getClass();
                        if (AlbumOptiScan.LIZ()) {
                            iLAScanLogicComponent2.s0().k.observe(iLAScanLogicComponent2, new C03G7(new ALambdaS888S0100000_4(iLAScanLogicComponent2, 132)));
                        }
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent2), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$initObserver$2(iLAScanLogicComponent2, null), 2, null);
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent2), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$initObserver$3(iLAScanLogicComponent2, null), 2, null);
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent2), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$initObserver$4(iLAScanLogicComponent2, null), 2, null);
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(iLAScanLogicComponent2), Dispatchers.getMain().getImmediate(), null, new ILAScanLogicComponent$initObserver$5(iLAScanLogicComponent2, null), 2, null);
                        FastScrollDispatcher fastScrollDispatcher = (FastScrollDispatcher) iLAScanLogicComponent2.i.getValue(iLAScanLogicComponent2, ILAScanLogicComponent.l[0]);
                        C23635097u listener = iLAScanLogicComponent2.k;
                        fastScrollDispatcher.getClass();
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        fastScrollDispatcher.LIZIZ.add(listener);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowM3542catch.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.097u] */
    public ILAScanLogicComponent(ObjectContainer diContainer, Scene scene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = scene;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 183));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(62));
        this.e = new C676440QYl();
        this.i = C680170QfM.LIZ(diContainer, FastScrollDispatcher.class);
        this.j = new MutableLiveData<>(0);
        this.k = new InterfaceC675470QUs() { // from class: X.097u
            @Override // X.InterfaceC675470QUs
            public final void LIZIZ(String str) {
            }

            @Override // X.InterfaceC675470QUs
            public final void LIZJ(String str) {
            }

            @Override // X.InterfaceC675470QUs
            public final void LIZLLL(String str) {
            }

            @Override // X.InterfaceC675470QUs
            public final void LIZ() {
                ILAScanObserver iLAScanObserver;
                if (((Number) AlbumOptiScanV2.LIZ.getValue()).intValue() != 2 && (iLAScanObserver = this.LIZ.h) != null) {
                    iLAScanObserver.LIZLLL(ILAScanObserver.State.PAUSE);
                }
            }

            @Override // X.InterfaceC675470QUs
            public final void LJ(RecyclerView recyclerView, boolean z) {
                Lazy lazy = AlbumOptiScanV2.LIZ;
                if (((Number) lazy.getValue()).intValue() == 1) {
                    if (recyclerView != null) {
                        final ILAScanLogicComponent iLAScanLogicComponent = this.LIZ;
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.097t
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ILAScanObserver iLAScanObserver = iLAScanLogicComponent.h;
                                if (iLAScanObserver != null) {
                                    iLAScanObserver.LIZLLL(ILAScanObserver.State.RUNNING);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                if (((Number) lazy.getValue()).intValue() != 2 && recyclerView != null) {
                    final ILAScanLogicComponent iLAScanLogicComponent2 = this.LIZ;
                    TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.097v
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ILAScanObserver iLAScanObserver = iLAScanLogicComponent2.h;
                            if (iLAScanObserver != null) {
                                iLAScanObserver.LIZLLL(ILAScanObserver.State.PAUSE);
                            }
                        }
                    });
                }
            }

            @Override // X.InterfaceC675470QUs
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                ILAScanObserver iLAScanObserver;
                Lazy lazy = AlbumOptiScanV2.LIZ;
                if (((Number) lazy.getValue()).intValue() != 2 && ((Number) lazy.getValue()).intValue() != 1 && (iLAScanObserver = this.LIZ.h) != null) {
                    iLAScanObserver.LIZLLL(ILAScanObserver.State.PAUSE);
                }
            }
        };
    }
}
