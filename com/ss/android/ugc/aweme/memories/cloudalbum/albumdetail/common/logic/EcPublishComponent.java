package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic;

import X.C0MDO;
import X.C501180JeL;
import X.C528800Khn;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC524410Kai;
import X.InterfaceC527700Kg1;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.album.AlbumImportConfig;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes5.dex */
public final class EcPublishComponent extends LogicComponent<InterfaceC524410Kai> implements InterfaceC524410Kai, InterfaceC680210QfQ, CoroutineScope {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f11200m;
    public final ObjectContainer a;
    public final CompletableJob b;
    public final EcPublishComponent c;
    public final FragmentActivity d;
    public final C680150QfK e;
    public Job f;
    public Job g;
    public InterfaceC679930Qey h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // X.InterfaceC524410Kai
    public final AlbumImportConfig If0() {
        return (AlbumImportConfig) this.j.getValue();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(this.b);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        u0(true);
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EcPublishComponent.class, "assetDownloadApi", "getAssetDownloadApi()Lcom/ss/android/ugc/aweme/memories/cloudalbum/albumdetail/api/EcAssetDownloadApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f11200m = new KProperty[]{propertyReference1Impl};
    }

    public final void s0() {
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.g;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        ((InterfaceC527700Kg1) this.e.getValue(this, f11200m[0])).cancel();
    }

    public final void u0(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(this, C0MDO.LIZ, null, new EcPublishComponent$dismissDialogAndCancelTaskIfNeeded$1(this, null), 2, null);
        if (z) {
            s0();
        }
    }

    public EcPublishComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.c = this;
        this.d = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC527700Kg1.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 191));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(297));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 189));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, BuildConfig.VERSION_CODE));
    }

    public final void t0(int i, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(this, C0MDO.LIZ, null, new EcPublishComponent$dismissDialogAndAlertFailed$1(i, this, null), 2, null);
        if (z) {
            u0(true);
        }
    }

    public static final void A0(Function1<? super Boolean, Unit> function1, EcPublishComponent ecPublishComponent, int i) {
        if (i != 0) {
            C501180JeL.LIZ("EcPublishComponent startEditPage jump failed ");
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            ecPublishComponent.t0(0, false);
        } else if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        ecPublishComponent.s0();
    }

    @Override // X.InterfaceC524410Kai
    public final void tV0(String enterFrom, List<C528800Khn> list, Function1<? super Boolean, Unit> function1) {
        Job job;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Job job2 = this.f;
        if (job2 != null && job2.isActive() && (job = this.f) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f = BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcPublishComponent$goToPublish$1(this, list, function1, enterFrom, null), 3, null);
    }

    public final void x0(List<C528800Khn> list, List<C528800Khn> list2, List<C528800Khn> list3, Function1<? super Boolean, Unit> function1) {
        Job job;
        C501180JeL.LIZ("EcPublishComponent startEditPage");
        Job job2 = this.g;
        if (job2 != null && job2.isActive() && (job = this.g) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.g = BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcPublishComponent$startEditPage$1(list3, this, list2, list, function1, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x00e4, code lost:
    
        if (r10 != r13) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01fe  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z0(int r33, java.util.List<X.C528800Khn> r34, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent.z0(int, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
