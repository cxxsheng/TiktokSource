package com.ss.android.ugc.aweme.shortvideo.shootmode.split;

import X.C680150QfK;
import X.C680170QfM;
import X.C685950Qog;
import X.C687530QrE;
import X.C687760Qrb;
import X.InterfaceC383470Ety;
import X.InterfaceC684500QmL;
import X.InterfaceC685240QnX;
import X.InterfaceC686010Qom;
import X.InterfaceC687120QqZ;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC690730QwO;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SplitShootModeComponent extends BaseShootModeComponent<InterfaceC686010Qom> implements InterfaceC686010Qom {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12544m;
    public final ObjectContainer c;
    public final CameraShootMode d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public CameraShootMode k;
    public final Lazy l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.g.getValue(this, f12544m[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C685950Qog c685950Qog;
        super.onDestroy();
        InterfaceC687120QqZ interfaceC687120QqZIU0 = t0().IU0(this.d);
        if ((interfaceC687120QqZIU0 instanceof C685950Qog) && (c685950Qog = (C685950Qog) interfaceC687120QqZIU0) != null) {
            c685950Qog.LIZIZ = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SplitShootModeComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SplitShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SplitShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SplitShootModeComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SplitShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        f12544m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        whenReady(this, InterfaceC685240QnX.class, AFLambdaS371S0000000_16.get$arr$(273));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0200  */
    @Override // X.InterfaceC687500QrB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZIIL(X.C687530QrE r15) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.split.SplitShootModeComponent.LLLZIIL(X.0QrE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SplitShootModeComponent(ObjectContainer diContainer, CameraShootMode shootMode, Function2<? super InterfaceC687510QrC, ? super InterfaceC687500QrB, Unit> registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = shootMode;
        this.e = registerShootMode;
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        String str = C687760Qrb.LIZ;
        this.k = shootMode;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 691));
    }
}
