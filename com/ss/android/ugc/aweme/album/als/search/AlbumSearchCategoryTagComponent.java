package com.ss.android.ugc.aweme.album.als.search;

import X.C099G;
import X.C1167304ai;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC526190Kda;
import X.InterfaceC526240Kdf;
import X.InterfaceC680210QfQ;
import Y.AObjectS283S0100000_12;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.album.utils.MediaModelObjectPool;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes5.dex */
public final class AlbumSearchCategoryTagComponent extends LogicComponent<InterfaceC526190Kda> implements InterfaceC526190Kda, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final AlbumSearchCategoryTagComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public volatile boolean e;
    public Job f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final ChooseMediaViewModel t0() {
        return (ChooseMediaViewModel) this.d.getValue(this, h[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AlbumSearchCategoryTagComponent.class, "avAlbumModel", "getAvAlbumModel()Lcom/ss/android/ugc/aweme/album/model/AvAlbumModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AlbumSearchCategoryTagComponent.class, "chooseMediaViewModel", "getChooseMediaViewModel()Lcom/ss/android/ugc/aweme/album/model/ChooseMediaViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.e = false;
        t0().q.observe(this, new C1167304ai(new ALambdaS896S0100000_12(this, 114)));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
    }

    @Override // X.InterfaceC526190Kda
    public final void Ji1() {
        C694510R5y c694510R5yTz;
        AlbumSearchTagModel albumSearchTagModel = ((AvAlbumModel) this.c.getValue(this, h[0])).g5;
        if (albumSearchTagModel == null || !AlbumSearchTagModelKt.LIZ(albumSearchTagModel)) {
            return;
        }
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus((CoroutineContext) AlbumExecutors.LIZLLL.getValue()), null, new AlbumSearchCategoryTagComponent$startSearchTagIfNeeded$1(albumSearchTagModel, this, null), 2, null);
        InterfaceC526240Kdf interfaceC526240Kdf = (InterfaceC526240Kdf) findReadyComponent(this, InterfaceC526240Kdf.class);
        if (interfaceC526240Kdf != null && (c694510R5yTz = interfaceC526240Kdf.tz()) != null) {
            c694510R5yTz.observe(this, new AObjectS283S0100000_12(this, 0));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent$onCreate$2", f = "AlbumSearchCategoryTagComponent.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.als.search.AlbumSearchCategoryTagComponent$onCreate$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AlbumSearchCategoryTagComponent.this.new AnonymousClass2(continuation);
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
                MutableSharedFlow<List<C099G>> mutableSharedFlow = AlbumSearchCategoryTagComponent.this.t0().f;
                final AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent = AlbumSearchCategoryTagComponent.this;
                FlowCollector<? super List<C099G>> flowCollector = new FlowCollector() { // from class: X.0Kdc
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        T next;
                        List<MyMediaModel> listEmptyList;
                        C526060KdN value;
                        AlbumSearchCategoryTagComponent albumSearchCategoryTagComponent2 = albumSearchCategoryTagComponent;
                        albumSearchCategoryTagComponent2.getClass();
                        Iterator<T> it = ((List) obj2).iterator();
                        if (!it.hasNext()) {
                            next = (T) null;
                        } else {
                            next = it.next();
                            if (it.hasNext()) {
                                int iLIZ = ((C099G) next).LIZ();
                                do {
                                    T next2 = it.next();
                                    int iLIZ2 = ((C099G) next2).LIZ();
                                    if (iLIZ < iLIZ2) {
                                        next = next2;
                                        iLIZ = iLIZ2;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        C099G c099g = next;
                        if (c099g == null || (listEmptyList = c099g.LIZIZ) == null) {
                            C526060KdN value2 = albumSearchCategoryTagComponent2.t0().k.getValue();
                            if (value2 != null) {
                                listEmptyList = value2.LIZ;
                            } else {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        }
                        if (!listEmptyList.isEmpty() && (value = albumSearchCategoryTagComponent2.t0().p.getValue()) != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, C526220Kdd> map = value.LIZLLL;
                            if (map != null) {
                                for (Map.Entry<String, C526220Kdd> entry : map.entrySet()) {
                                    List<MyMediaModel> list = entry.getValue().LIZJ;
                                    ArrayList arrayList = new ArrayList();
                                    Iterator<T> it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        MyMediaModel myMediaModelS0 = albumSearchCategoryTagComponent2.s0((MyMediaModel) it2.next(), listEmptyList);
                                        if (myMediaModelS0 != null) {
                                            arrayList.add(myMediaModelS0);
                                        }
                                    }
                                    C526220Kdd value3 = entry.getValue();
                                    MyMediaModel myMediaModelS02 = albumSearchCategoryTagComponent2.s0(entry.getValue().LIZIZ, listEmptyList);
                                    String name = value3.LIZ;
                                    Intrinsics.checkNotNullParameter(name, "name");
                                    linkedHashMap.put(entry.getKey(), new C526220Kdd(name, myMediaModelS02, arrayList));
                                }
                            }
                            ChooseMediaViewModel chooseMediaViewModelT0 = albumSearchCategoryTagComponent2.t0();
                            chooseMediaViewModelT0.getClass();
                            chooseMediaViewModelT0.p.setValue(new C526060KdN(null, false, "", linkedHashMap, 1));
                        }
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

    public AlbumSearchCategoryTagComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, AvAlbumModel.class);
        this.d = C680170QfM.LIZ(diContainer, ChooseMediaViewModel.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 124));
    }

    public final MyMediaModel s0(MyMediaModel myMediaModel, List<MyMediaModel> list) {
        Object obj = null;
        if (myMediaModel == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((MediaModel) next).getId() == myMediaModel.getId()) {
                obj = next;
                break;
            }
        }
        MyMediaModel myMediaModel2 = (MyMediaModel) obj;
        if (myMediaModel2 != null) {
            return myMediaModel2;
        }
        MyMediaModel myMediaModelKl1 = t0().kl1(myMediaModel.getType(), myMediaModel.getId());
        if (myMediaModelKl1 != null) {
            return myMediaModelKl1;
        }
        MediaModelObjectPool mediaModelObjectPool = MediaModelObjectPool.a;
        return MediaModelObjectPool.LJ(myMediaModel.getId());
    }
}
