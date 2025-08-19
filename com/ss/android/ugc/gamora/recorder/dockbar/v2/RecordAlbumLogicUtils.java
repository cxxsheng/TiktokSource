package com.ss.android.ugc.gamora.recorder.dockbar.v2;

import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690170QvU;
import X.C692300Qyv;
import X.C692320Qyx;
import X.C701330RWe;
import X.InterfaceC680210QfQ;
import X.InterfaceC682730QjU;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC692890Qzs;
import X.InterfaceC699930RQu;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordAlbumLogicUtils implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final LifecycleOwner b;
    public final C692300Qyv<Integer> c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final Lazy g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext LIZIZ() {
        return (ShortVideoContext) this.e.getValue(this, h[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordAlbumLogicUtils.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordAlbumLogicUtils.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordAlbumLogicUtils.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LIZ() {
        C692300Qyv c692300QyvRP;
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 1254));
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.d.getValue(this, h[0]);
        if (interfaceC684500QmL != null && (c692300QyvRP = interfaceC684500QmL.RP()) != null) {
            c692300QyvRP.observe(this.b, new AObjectS286S0100000_16(this, 691));
        }
        C690170QvU.LJ(this, InterfaceC682730QjU.class, new ALambdaS900S0100000_16(this, 1255));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
    public final void LIZJ(int i) {
        if (!((Boolean) this.g.getValue()).booleanValue() || !C2268221DjV.LIZ().LJLIIIL().LJIJJ(LIZIZ()) || C692320Qyx.LIZ()) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDockBarComponent -> setUploadVisibility: ");
        sb.append(i);
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (C701330RWe.LJIJI(LIZIZ()) || LIZIZ().LJJIIJZLJL().booleanValue()) {
            i = 8;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.c.LJFF(Integer.valueOf(i));
    }

    public RecordAlbumLogicUtils(ObjectContainer diContainer, LifecycleOwner lifecycleOwner, C692300Qyv<Integer> uploadVisibility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(uploadVisibility, "uploadVisibility");
        this.a = diContainer;
        this.b = lifecycleOwner;
        this.c = uploadVisibility;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1213));
    }
}
