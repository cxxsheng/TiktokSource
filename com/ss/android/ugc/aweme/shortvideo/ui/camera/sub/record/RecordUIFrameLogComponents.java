package com.ss.android.ugc.aweme.shortvideo.ui.camera.sub.record;

import X.AbstractC2274651Dts;
import X.AbstractC689400QuF;
import X.C1067903zm;
import X.C512090Jvw;
import X.C680150QfK;
import X.C680170QfM;
import X.C690170QvU;
import X.InterfaceC383470Ety;
import X.InterfaceC686390QpO;
import X.InterfaceC686440QpT;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordUIFrameLogComponents extends AbstractC689400QuF<InterfaceC686390QpO, C1067903zm> implements InterfaceC686390QpO {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12590m;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final int e;
    public final MutableLiveData<Long> f;
    public final MutableLiveData<Long> g;
    public final C680150QfK h;
    public final RecordUIFrameLogComponents i;
    public final Lazy j;
    public final Lazy k;
    public final ScheduleType l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, f12590m[0]);
    }

    @Override // X.AbstractC689400QuF
    public final void t0() {
        ObjectContainerExtensionsKt.LIZIZ(this.c, InterfaceC686440QpT.class, new ALambdaS900S0100000_16(this, 727));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordUIFrameLogComponents.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        f12590m = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractC689400QuF, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Intent intent = (Intent) this.c.LJIILIIL(null, Intent.class);
        this.f.observe(this, new C512090Jvw(new ALambdaS489S0200000_16(intent, this, 251)));
        this.g.observe(this, new C512090Jvw(new ALambdaS489S0200000_16(intent, this, 252)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordUIFrameLogComponents(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(diContainer, parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.c = diContainer;
        this.d = parentScene;
        this.e = R.id.vo4;
        MutableLiveData<Long> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>();
        this.g = mutableLiveData2;
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = this;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 729));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 728));
        this.l = ScheduleType.DEFAULT;
        C690170QvU.LJFF(mutableLiveData, mutableLiveData2);
    }
}
