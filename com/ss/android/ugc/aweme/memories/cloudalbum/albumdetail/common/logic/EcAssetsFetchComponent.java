package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import X.C528780Khl;
import X.C528790Khm;
import X.C540890L3c;
import X.C540900L3d;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC539350Kyo;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$LoadStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes5.dex */
public final class EcAssetsFetchComponent extends LogicComponent<InterfaceC539350Kyo> implements InterfaceC539350Kyo, InterfaceC680210QfQ, CoroutineScope {
    public static final C540890L3c n;
    public static final /* synthetic */ KProperty<Object>[] o;
    public static final String p;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final EcAssetsFetchComponent c;
    public final C680150QfK d;
    public final Lazy e;
    public boolean f;
    public String g;
    public EcAssetListApi$LoadStatus h;
    public Job i;
    public final C694510R5y<C540900L3d> j;
    public final C694510R5y<C540900L3d> k;
    public final C694510R5y<EcAssetListApi$LoadStatus> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y f11199m;

    @Override // X.InterfaceC539350Kyo
    public final C694510R5y D6() {
        return this.k;
    }

    @Override // X.InterfaceC539350Kyo
    public final C694510R5y Id() {
        return this.j;
    }

    @Override // X.InterfaceC539350Kyo
    public final C694510R5y Ij1() {
        return this.f11199m;
    }

    @Override // X.InterfaceC539350Kyo
    public final EcAssetListApi$LoadStatus LE() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC539350Kyo
    public final boolean hasMore() {
        return this.f;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.b);
    }

    public final C528790Khm s0() {
        return (C528790Khm) this.d.getValue(this, o[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.f = true;
        this.g = null;
        Z80(false);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcAssetsFetchComponent$fetchAlbum$1(this, null), 3, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
        Job job = this.i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0L3c] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAssetsFetchComponent.class, "alumDetailModel", "getAlumDetailModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/model/EcAlbumDetailModel;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
        n = new Object() { // from class: X.0L3c
        };
        p = Reflection.getOrCreateKotlinClass(EcAssetsFetchComponent.class).getSimpleName();
    }

    @Override // X.InterfaceC539350Kyo
    public final void loadMore() {
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus = this.h;
        EcAssetListApi$LoadStatus ecAssetListApi$LoadStatus2 = EcAssetListApi$LoadStatus.LOADING_MORE;
        if (ecAssetListApi$LoadStatus != ecAssetListApi$LoadStatus2 && ecAssetListApi$LoadStatus != EcAssetListApi$LoadStatus.LOADING) {
            if (!this.f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(p);
                sb.append(" loadMore: has no more return");
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(p);
            sb2.append(" loadMore: start");
            C501180JeL.LIZ(StringBuilderCache.release(sb2));
            t0(ecAssetListApi$LoadStatus2);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(jCurrentTimeMillis, null), 3, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(p);
        sb3.append(" loadMore: is loading more return");
        C501180JeL.LIZ(StringBuilderCache.release(sb3));
    }

    public final void t0(EcAssetListApi$LoadStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.h = status;
        this.l.LJI(status);
    }

    public final void u0(C540900L3d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (s0().LJFF == null) {
            s0().LJFF = new CopyOnWriteArrayList<>(result.LIZ);
        } else {
            CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = s0().LJFF;
            Intrinsics.checkNotNull(copyOnWriteArrayList);
            copyOnWriteArrayList.addAll(result.LIZ);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetsFetchComponent$loadMore$1", f = "EcAssetsFetchComponent.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetsFetchComponent$loadMore$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $startTime;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAssetsFetchComponent.this.new AnonymousClass1(this.$startTime, continuation);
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
                CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) EcAssetsFetchComponent.this.e.getValue();
                long j = EcAssetsFetchComponent.this.s0().LIZIZ;
                EcAssetsFetchComponent ecAssetsFetchComponent = EcAssetsFetchComponent.this;
                String str = ecAssetsFetchComponent.g;
                ALambdaS40S0100100_12 aLambdaS40S0100100_12 = new ALambdaS40S0100100_12(ecAssetsFetchComponent, this.$startTime, 18);
                ALambdaS40S0100100_12 aLambdaS40S0100100_122 = new ALambdaS40S0100100_12(EcAssetsFetchComponent.this, this.$startTime, 19);
                this.label = 1;
                if (cloudAlbumInnerService.LJIJJLI(j, str, 50, aLambdaS40S0100100_12, aLambdaS40S0100100_122, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public EcAssetsFetchComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = this;
        diContainer.LJII(null, Activity.class);
        this.d = C680170QfM.LIZ(diContainer, C528790Khm.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(296));
        this.f = true;
        this.h = EcAssetListApi$LoadStatus.LOADING;
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        C694510R5y<EcAssetListApi$LoadStatus> c694510R5y = new C694510R5y<>();
        this.l = c694510R5y;
        this.f11199m = c694510R5y;
    }

    @Override // X.InterfaceC539350Kyo
    public final void Z80(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(p);
        sb.append(" fetchAssets: start");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (z) {
            t0(EcAssetListApi$LoadStatus.LOADING);
        } else {
            this.i = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new EcAssetsFetchComponent$delayLoading$1(this, null), 3, null);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        s0().LJFF = null;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcAssetsFetchComponent$fetchAssets$1(this, jCurrentTimeMillis, null), 3, null);
    }
}
