package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import X.C528780Khl;
import X.C528790Khm;
import X.C528810Kho;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C705340Rer;
import X.InterfaceC383470Ety;
import X.InterfaceC524430Kak;
import X.InterfaceC527800KgB;
import X.InterfaceC680210QfQ;
import Y.AObjectS283S0100000_12;
import android.app.Activity;
import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes5.dex */
public final class EcAssetUploadComponent extends LogicComponent<InterfaceC527800KgB> implements InterfaceC527800KgB, InterfaceC524430Kak, InterfaceC680210QfQ, CoroutineScope {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final Activity c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public EcTaskStatus g;
    public boolean h;
    public boolean i;
    public String j;
    public final C694510R5y<Unit> k;
    public final C694510R5y l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11198m;
    public boolean n;
    public final C694510R5y<EcTaskStatus> o;
    public final C694510R5y p;
    public final C694510R5y<EcTask> q;
    public final C694510R5y<Triple<Integer, C528780Khl, EcTaskItem>> r;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC527800KgB
    public final C694510R5y A70() {
        return this.p;
    }

    @Override // X.InterfaceC527800KgB
    public final C694510R5y EY() {
        return this.r;
    }

    @Override // X.InterfaceC527800KgB
    public final boolean P6() {
        return this.i;
    }

    @Override // X.InterfaceC527800KgB
    public final EcTaskStatus currentStatus() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC527800KgB
    public final C694510R5y gn0() {
        return this.q;
    }

    @Override // X.InterfaceC527800KgB
    public final C694510R5y jZ() {
        return this.l;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    public final CloudAlbumInnerService s0() {
        return (CloudAlbumInnerService) this.f.getValue();
    }

    public final C528790Khm t0() {
        return (C528790Khm) this.e.getValue(this, s[1]);
    }

    @Override // X.InterfaceC527800KgB
    public final void GU() {
        this.i = true;
        C501180JeL.LIZ("EcAssetUploadComponent [resumeNetworkTasks]");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAssetUploadComponent$resumeNetworkTasks$1(this, null), 2, null);
    }

    @Override // X.InterfaceC527800KgB
    public final void cancel() {
        C501180JeL.LIZ("EcAssetUploadComponent [cancel]");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
        CloudAlbumInnerService cloudAlbumInnerServiceS0 = s0();
        cloudAlbumInnerServiceS0.getClass();
        cloudAlbumInnerServiceS0.LIZIZ.remove("EcAssetUploadComponent");
    }

    @Override // X.InterfaceC527800KgB
    public final void pause() {
        if (this.f11198m) {
            return;
        }
        this.f11198m = true;
        C501180JeL.LIZ("EcAssetUploadComponent [pause]");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432251(null), 2, null);
    }

    @Override // X.InterfaceC527800KgB
    public final void pauseAll() {
        C501180JeL.LIZ("EcAssetUploadComponent [pauseAll]");
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new C2432261(null), 2, null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAssetUploadComponent.class, "albumDetailViewModel", "getAlbumDetailViewModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/list/logic/EcAssetListViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcAssetUploadComponent.class, "ecAlumDetailModel", "getEcAlumDetailModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/model/EcAlbumDetailModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC527800KgB
    public final void retry() {
        if (this.n) {
            return;
        }
        this.n = true;
        C501180JeL.LIZ("EcAssetUploadComponent [retry] list");
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, CoroutineStart.LAZY, new EcAssetUploadComponent$retry$retryJob$1(this, null), 1, null);
        s0().LJIJI(t0().LIZIZ, jobLaunch$default);
        jobLaunch$default.start();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.h = false;
        this.g = EcTaskStatus.IDLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetUploadComponent [addTaskStateObserver]: albumId = ");
        sb.append(t0().LIZIZ);
        sb.append(" albumName: ");
        sb.append(t0().LIZJ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcAssetUploadComponent$addTaskStateObserver$1(this, null), 3, null);
        CloudAlbumInnerService cloudAlbumInnerServiceS0 = s0();
        cloudAlbumInnerServiceS0.getClass();
        cloudAlbumInnerServiceS0.LIZIZ.put("EcAssetUploadComponent", this);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("EcAssetUploadComponent [addAddAssetsEventObserver:] albumId: ");
        sb2.append(t0().LIZIZ);
        sb2.append(" albumName: ");
        sb2.append(t0().LIZJ);
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
        long j = t0().LIZIZ;
        Map<Long, C694510R5y<Unit>> map = cloudAlbumInnerService.LJI;
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object c694510R5y = linkedHashMap.get(lValueOf);
        if (c694510R5y == null) {
            c694510R5y = new C694510R5y();
            linkedHashMap.put(lValueOf, c694510R5y);
        }
        ((C705340Rer) c694510R5y).observe(this, new AObjectS283S0100000_12(this, 4));
        EcAlbumDetailConfig ecAlbumDetailConfig = (EcAlbumDetailConfig) this.c.getIntent().getParcelableExtra("album_config");
        if (ecAlbumDetailConfig != null) {
            this.i = ecAlbumDetailConfig.getMobileNetUploadAllowed();
        }
    }

    @Override // X.InterfaceC527800KgB
    public final void QD(EcTaskStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.g = status;
        this.o.LJI(status);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$pauseAll$1", f = "EcAssetUploadComponent.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$pauseAll$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2432261(Continuation<? super C2432261> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetUploadComponent.this.new C2432261(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerServiceS0 = EcAssetUploadComponent.this.s0();
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(EcAssetUploadComponent.this, 186);
                AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(488);
                this.label = 1;
                if (cloudAlbumInnerServiceS0.LJJIIZ(aLambdaS843S0100000_12, aFLambdaS365S0000000_12, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC524430Kak
    public final void K(String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetUploadComponent [addItemStateObserver]: assetId = ");
        sb.append(assetId);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcAssetUploadComponent$addItemStateObserver$1(this, assetId, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$cancel$1", f = "EcAssetUploadComponent.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$cancel$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetUploadComponent.this.new AnonymousClass1(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerServiceS0 = EcAssetUploadComponent.this.s0();
                String strValueOf = String.valueOf(EcAssetUploadComponent.this.t0().LIZIZ);
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(EcAssetUploadComponent.this, 184);
                ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(EcAssetUploadComponent.this, 524);
                this.label = 1;
                if (cloudAlbumInnerServiceS0.LJIIIZ(strValueOf, aLambdaS896S0100000_12, aLambdaS843S0100000_12, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$pause$1", f = "EcAssetUploadComponent.kt", i = {}, l = {329}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetUploadComponent$pause$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2432251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2432251(Continuation<? super C2432251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetUploadComponent.this.new C2432251(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CloudAlbumInnerService cloudAlbumInnerServiceS0 = EcAssetUploadComponent.this.s0();
                String strValueOf = String.valueOf(EcAssetUploadComponent.this.t0().LIZIZ);
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(EcAssetUploadComponent.this, 185);
                ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(EcAssetUploadComponent.this, 525);
                this.label = 1;
                if (cloudAlbumInnerServiceS0.LJJIJ(strValueOf, aLambdaS896S0100000_12, aLambdaS843S0100000_12, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public EcAssetUploadComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = (Activity) diContainer.LJII(null, Activity.class);
        this.d = C680170QfM.LIZ(diContainer, EcAssetListViewModel.class);
        this.e = C680170QfM.LIZ(diContainer, C528790Khm.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(295));
        this.g = EcTaskStatus.IDLE;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.k = c694510R5y;
        this.l = c694510R5y;
        C694510R5y<EcTaskStatus> c694510R5y2 = new C694510R5y<>();
        this.o = c694510R5y2;
        this.p = c694510R5y2;
        this.q = new C694510R5y<>();
        this.r = new C694510R5y<>();
        new C694510R5y();
    }

    @Override // X.InterfaceC527800KgB
    public final void BF0(int i, EcTaskItem ecTaskItem, C528780Khl retryItem) {
        Intrinsics.checkNotNullParameter(retryItem, "retryItem");
        C501180JeL.LIZ("EcAssetUploadComponent [retry] item");
        String str = this.j;
        if (str != null && str.length() != 0) {
            return;
        }
        this.j = retryItem.LIZIZ;
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, CoroutineStart.LAZY, new EcAssetUploadComponent$retry$retryJob$2(this, retryItem, ecTaskItem, i, null), 1, null);
        s0().LJIJI(t0().LIZIZ, jobLaunch$default);
        jobLaunch$default.start();
    }

    public final void u0(String str, EcTaskItem ecTaskItem, EcAsset ecAsset) {
        int size;
        C528780Khl c528780Khl;
        EcItemStatus ecItemStatus = EcItemStatus.DONE;
        C528810Kho c528810Kho = EcItemStatus.Companion;
        int state = ecTaskItem.getState();
        c528810Kho.getClass();
        String str2 = null;
        if (ecItemStatus == C528810Kho.LIZ(state)) {
            IExternalService.Companion.asyncSpi(null).execute(AFLambdaS365S0000000_12.get$arr$(487));
        }
        C528780Khl c528780Khl2 = t0().LIZLLL;
        if (c528780Khl2 != null) {
            str2 = c528780Khl2.LIZIZ;
        }
        if (Intrinsics.areEqual(str2, str) && (c528780Khl = t0().LIZLLL) != null && ecAsset != null && Intrinsics.areEqual(ecAsset.getAssetId(), c528780Khl.LIZIZ)) {
            c528780Khl.LIZ = ecAsset;
        }
        CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = t0().LJFF;
        if (copyOnWriteArrayList != null) {
            Iterator<C528780Khl> it = copyOnWriteArrayList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().LIZIZ, str)) {
                        if (i >= 0) {
                            CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList2 = t0().LJFF;
                            if (copyOnWriteArrayList2 != null) {
                                size = copyOnWriteArrayList2.size();
                            } else {
                                size = 0;
                            }
                            if (i <= size) {
                                CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList3 = t0().LJFF;
                                Intrinsics.checkNotNull(copyOnWriteArrayList3);
                                C528780Khl c528780Khl3 = copyOnWriteArrayList3.get(i);
                                c528780Khl3.getClass();
                                if (ecAsset != null && Intrinsics.areEqual(ecAsset.getAssetId(), c528780Khl3.LIZIZ)) {
                                    c528780Khl3.LIZ = ecAsset;
                                }
                                CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList4 = t0().LJFF;
                                Intrinsics.checkNotNull(copyOnWriteArrayList4);
                                C528780Khl c528780Khl4 = copyOnWriteArrayList4.get(i);
                                Intrinsics.checkNotNullExpressionValue(c528780Khl4, "get(...)");
                                this.r.LJI(new Triple<>(Integer.valueOf(i), c528780Khl4, ecTaskItem));
                                return;
                            }
                        }
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EcAssetUploadComponent position invalid ");
            sb.append(i);
            C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        }
    }
}
