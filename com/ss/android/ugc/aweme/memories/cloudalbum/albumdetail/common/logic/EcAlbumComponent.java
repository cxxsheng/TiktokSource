package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C501180JeL;
import X.C528780Khl;
import X.C528790Khm;
import X.C528900Khx;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC528870Khu;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes5.dex */
public final class EcAlbumComponent extends LogicComponent<InterfaceC528870Khu> implements InterfaceC528870Khu, InterfaceC680210QfQ, CoroutineScope {
    public static final C528900Khx j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final String l;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final Activity c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public boolean g;
    public final C694510R5y<List<C528780Khl>> h;
    public final C694510R5y i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC528870Khu
    public final C694510R5y Q81() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return Dispatchers.getMain().plus(this.b);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
    }

    public final C528790Khm s0() {
        return (C528790Khm) this.e.getValue(this, k[1]);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Khx] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcAlbumComponent.class, "albumDetailViewModel", "getAlbumDetailViewModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/list/logic/EcAssetListViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EcAlbumComponent.class, "ecAlumDetailModel", "getEcAlumDetailModel()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/common/model/EcAlbumDetailModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        j = new Object() { // from class: X.0Khx
        };
        l = Reflection.getOrCreateKotlinClass(EcAlbumComponent.class).getSimpleName();
    }

    @Override // X.InterfaceC528870Khu
    public final void delete() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append(" [delete]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.InterfaceC528870Khu
    public final void Oj0(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.g) {
            return;
        }
        this.g = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append(" [cancelAndRemove]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAlbumComponent$cancelAndRemove$1(this, callback, null), 2, null);
    }

    @Override // X.InterfaceC528870Khu
    public final void ig1(String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append(" [modifyCover]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAlbumComponent$modifyCover$1(this, assetId, null), 2, null);
    }

    @Override // X.InterfaceC528870Khu
    public final void xy0(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append(" [rename]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAlbumComponent$rename$1(this, name, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent$delete$1", f = "EcAlbumComponent.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAlbumComponent$delete$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EcAlbumComponent.this.new AnonymousClass1(continuation);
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
                CloudAlbumInnerService cloudAlbumInnerService = (CloudAlbumInnerService) EcAlbumComponent.this.f.getValue();
                Long lBoxLong = Boxing.boxLong(EcAlbumComponent.this.s0().LIZIZ);
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(EcAlbumComponent.this, 179);
                ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(EcAlbumComponent.this, 521);
                this.label = 1;
                if (cloudAlbumInnerService.LJIILL(lBoxLong, aLambdaS843S0100000_12, aLambdaS896S0100000_12, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public EcAlbumComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = (Activity) diContainer.LJII(null, Activity.class);
        this.d = C680170QfM.LIZ(diContainer, EcAssetListViewModel.class);
        this.e = C680170QfM.LIZ(diContainer, C528790Khm.class);
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(291));
        C694510R5y<List<C528780Khl>> c694510R5y = new C694510R5y<>();
        this.h = c694510R5y;
        this.i = c694510R5y;
    }

    @Override // X.InterfaceC528870Khu
    public final void Jl0(List<C528780Khl> allSelectedItem) {
        Intrinsics.checkNotNullParameter(allSelectedItem, "allSelectedItem");
        if (allSelectedItem.isEmpty()) {
            return;
        }
        if (allSelectedItem.size() > 100) {
            EcMob.LJIILLIIL(allSelectedItem.size(), String.valueOf(s0().LIZIZ), "count over 100", -1, false);
            CreativeStyleToastFactory.LIZJ(this.c, C739390Ssg.LIZJ(R.string.__res_0x7f111507));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(l);
        sb.append(" [removeAssets]");
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcAlbumComponent$removeAssets$1(this, allSelectedItem, null), 2, null);
    }
}
