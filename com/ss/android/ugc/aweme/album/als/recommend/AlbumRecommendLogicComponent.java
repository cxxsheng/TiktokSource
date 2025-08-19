package com.ss.android.ugc.aweme.album.als.recommend;

import X.C099G;
import X.C507480JoV;
import X.C525930KdA;
import X.C525940KdB;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC525960KdD;
import X.InterfaceC526260Kdh;
import X.InterfaceC526270Kdi;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent;
import com.ss.android.ugc.aweme.album.als.search.authority.AlbumAuthorityDataCenter;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS19S1210000_12;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes5.dex */
public final class AlbumRecommendLogicComponent extends LogicComponent<InterfaceC526270Kdi> implements InterfaceC526270Kdi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public volatile CopyOnWriteArrayList<Long> e;
    public volatile boolean f;
    public Job g;
    public volatile boolean h;
    public volatile CopyOnWriteArrayList<MyMediaModel> i;
    public boolean j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public PthreadTimer f8554m;
    public final Lazy n;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final AvAlbumModel s0() {
        return (AvAlbumModel) this.c.getValue(this, o[1]);
    }

    public final ChooseMediaViewModel t0() {
        return (ChooseMediaViewModel) this.b.getValue(this, o[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        PthreadTimer pthreadTimer = this.f8554m;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        PthreadTimer pthreadTimer = new PthreadTimer("AlbumRecommendLogicComponent");
        this.f8554m = pthreadTimer;
        pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0KdC
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                String string;
                CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList;
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("time start search : ");
                AlbumRecommendModel albumRecommendModel = this.b.s0().f5;
                if (albumRecommendModel != null) {
                    string = albumRecommendModel.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                c1868270ybm.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb));
                if (!this.b.f) {
                    AlbumRecommendLogicComponent albumRecommendLogicComponent = this.b;
                    InterfaceC525960KdD interfaceC525960KdD = (InterfaceC525960KdD) albumRecommendLogicComponent.d.getValue(albumRecommendLogicComponent, AlbumRecommendLogicComponent.o[2]);
                    if (interfaceC525960KdD != null) {
                        interfaceC525960KdD.Az0();
                    }
                }
                AlbumRecommendModel albumRecommendModel2 = this.b.s0().f5;
                if (albumRecommendModel2 != null) {
                    this.b.x0(albumRecommendModel2);
                }
                if (this.b.h && (copyOnWriteArrayList = this.b.i) != null && !copyOnWriteArrayList.isEmpty()) {
                    AlbumRecommendLogicComponent albumRecommendLogicComponent2 = this.b;
                    CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList2 = albumRecommendLogicComponent2.i;
                    Intrinsics.checkNotNull(copyOnWriteArrayList2);
                    AlbumRecommendLogicComponent albumRecommendLogicComponent3 = this.b;
                    albumRecommendLogicComponent2.A0(albumRecommendLogicComponent3.k, copyOnWriteArrayList2, albumRecommendLogicComponent3.j);
                }
            }
        }, 0L, PageSessionHandleDelay.DEFAULT);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumRecommendLogicComponent.class, "viewModel", "getViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumRecommendLogicComponent.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AlbumRecommendLogicComponent.class, "scanApiComponent", "getScanApiComponent()Lcom/ss/android/ugc/aweme/album/ilasdk/ILAScanApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataVN0;
        super.onCreate();
        t0().q.observe(this, new C507480JoV(new ALambdaS896S0100000_12(this, 112)));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
        InterfaceC525960KdD interfaceC525960KdD = (InterfaceC525960KdD) this.d.getValue(this, o[2]);
        if (interfaceC525960KdD != null && (mutableLiveDataVN0 = interfaceC525960KdD.vN0()) != null) {
            mutableLiveDataVN0.observe(this, new C507480JoV(new ALambdaS896S0100000_12(this, 113)));
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass4(null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$onCreate$2", f = "AlbumRecommendLogicComponent.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumRecommendLogicComponent.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<List<C099G>> mutableSharedFlow = AlbumRecommendLogicComponent.this.t0().f;
                final AlbumRecommendLogicComponent albumRecommendLogicComponent = AlbumRecommendLogicComponent.this;
                FlowCollector<? super List<C099G>> flowCollector = new FlowCollector() { // from class: X.0Kd8
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        albumRecommendLogicComponent.h = true;
                        C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isAllMediaLoadFinish is ");
                        sb.append(albumRecommendLogicComponent.h);
                        c1868270ybm.LJIIJJI("AlbumRecommendApi", StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$onCreate$4", f = "AlbumRecommendLogicComponent.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent$onCreate$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumRecommendLogicComponent.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow<Boolean> mutableSharedFlow = AlbumAuthorityDataCenter.LIZ;
                MutableSharedFlow<Boolean> mutableSharedFlow2 = AlbumAuthorityDataCenter.LIZ;
                final AlbumRecommendLogicComponent albumRecommendLogicComponent = AlbumRecommendLogicComponent.this;
                FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.0Kd9
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList;
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        AlbumRecommendLogicComponent albumRecommendLogicComponent2 = albumRecommendLogicComponent;
                        albumRecommendLogicComponent2.l = zBooleanValue;
                        if (!zBooleanValue) {
                            ArrayList arrayList = new ArrayList();
                            AlbumRecommendLogicComponent albumRecommendLogicComponent3 = albumRecommendLogicComponent;
                            albumRecommendLogicComponent2.A0(albumRecommendLogicComponent3.k, arrayList, albumRecommendLogicComponent3.j);
                        } else if (albumRecommendLogicComponent2.h && (copyOnWriteArrayList = albumRecommendLogicComponent.i) != null && !copyOnWriteArrayList.isEmpty()) {
                            AlbumRecommendLogicComponent albumRecommendLogicComponent4 = albumRecommendLogicComponent;
                            CopyOnWriteArrayList<MyMediaModel> copyOnWriteArrayList2 = albumRecommendLogicComponent4.i;
                            Intrinsics.checkNotNull(copyOnWriteArrayList2);
                            AlbumRecommendLogicComponent albumRecommendLogicComponent5 = albumRecommendLogicComponent;
                            albumRecommendLogicComponent4.A0(albumRecommendLogicComponent5.k, copyOnWriteArrayList2, albumRecommendLogicComponent5.j);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow2.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public AlbumRecommendLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.c = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC525960KdD.class);
        this.k = "";
        this.l = AlbumAuthorityDataCenter.LIZ();
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 123));
    }

    public final void z0(int i) {
        Job job = this.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C525930KdA(CoroutineExceptionHandler.Key, this)), null, new AlbumRecommendLogicComponent$searchMediaJob$2(this, i, null), 2, null);
    }

    public final List<MyMediaModel> u0(List<MyMediaModel> list) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        CopyOnWriteArrayList<Long> copyOnWriteArrayList2 = this.e;
        if (copyOnWriteArrayList2 != null) {
            Iterator<Long> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                Long next = it.next();
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        long id = ((MediaModel) next2).getId();
                        if (next != null && id == next.longValue()) {
                            if (next2 != null) {
                                arrayList.add(next2);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final void x0(AlbumRecommendModel albumRecommendModel) {
        int recommendType = albumRecommendModel.getRecommendType();
        int i = 1;
        if (recommendType != 1) {
            if (recommendType != 2) {
                if (recommendType == 3) {
                    int i2 = s0().a;
                    if (i2 != 44) {
                        if (i2 != 52) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                    }
                    this.e = new CopyOnWriteArrayList<>(((InterfaceC526260Kdh) this.n.getValue()).LJ(i, Long.TYPE));
                    return;
                }
                return;
            }
            List<String> recommendKeywords = albumRecommendModel.getRecommendKeywords();
            if (recommendKeywords == null || recommendKeywords.isEmpty()) {
                return;
            }
            InterfaceC526260Kdh interfaceC526260Kdh = (InterfaceC526260Kdh) this.n.getValue();
            List<String> recommendKeywords2 = albumRecommendModel.getRecommendKeywords();
            Intrinsics.checkNotNull(recommendKeywords2);
            this.e = new CopyOnWriteArrayList<>(interfaceC526260Kdh.LJIIJ(Long.TYPE, recommendKeywords2));
            return;
        }
        String recommendText = albumRecommendModel.getRecommendText();
        if (recommendText == null) {
            return;
        }
        this.e = new CopyOnWriteArrayList<>(((InterfaceC526260Kdh) this.n.getValue()).LIZJ(Long.TYPE, recommendText));
    }

    @Override // X.InterfaceC526270Kdi
    public final void VI0(String folderKey, List allList) {
        Intrinsics.checkNotNullParameter(allList, "allList");
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        this.i = new CopyOnWriteArrayList<>(allList);
        this.j = true;
        this.k = folderKey;
        if (this.f) {
            A0(folderKey, allList, true);
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C525940KdB(CoroutineExceptionHandler.Key, this)), null, new AlbumRecommendLogicComponent$updateRecommendMediaList$2(this, allList, true, folderKey, null), 2, null);
        }
    }

    public final void A0(String str, List list, boolean z) {
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS19S1210000_12(this, (AlbumRecommendLogicComponent) list, (List<MyMediaModel>) z, (boolean) str, (String) 0));
    }
}
