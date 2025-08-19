package com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.preview.logic;

import X.AbstractC1294700jgf;
import X.C1294670jgc;
import X.C1294680jgd;
import X.C528780Khl;
import X.InterfaceC383470Ety;
import X.InterfaceC383480Etz;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class EcVideoInfoFetchComponent extends LogicComponent<InterfaceC383480Etz> implements InterfaceC383480Etz, InterfaceC680210QfQ, CoroutineScope {
    public final ObjectContainer a;
    public final CompletableJob b;
    public final Lazy c;
    public final Lazy d;
    public final EcVideoInfoFetchComponent e;
    public final CoroutineContext f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Job.DefaultImpls.cancel$default((Job) this.b, (CancellationException) null, 1, (Object) null);
    }

    public EcVideoInfoFetchComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.b = completableJobSupervisorJob$default;
        getDiContainer().LJII(null, Activity.class);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(302));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(301));
        this.e = this;
        this.f = Dispatchers.getMain().plus(completableJobSupervisorJob$default);
    }

    @Override // X.InterfaceC383480Etz
    public final void DF(String assetId, Function1<? super AbstractC1294700jgf, Unit> callback) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcVideoInfoFetchComponent$getVideoInfo$1(this, assetId, callback, null), 3, null);
    }

    @Override // X.InterfaceC383480Etz
    public final void eG0(List<C528780Khl> models, Function2<? super List<C1294670jgc>, ? super List<C1294680jgd>, Unit> callback) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new EcVideoInfoFetchComponent$prefetchVideoInfo$1(this, callback, models, null), 3, null);
    }
}
