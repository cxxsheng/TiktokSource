package com.ss.android.ugc.aweme.shortvideo.shootmode.social;

import X.AbstractC2274651Dts;
import X.C0K3C;
import X.C1339120kqJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C684080Qlf;
import X.C687530QrE;
import X.C688800QtH;
import X.InterfaceC383470Ety;
import X.InterfaceC685630QoA;
import X.InterfaceC686000Qol;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688720Qt9;
import X.InterfaceC688730QtA;
import X.InterfaceC691210QxA;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class SocialCameraCommonModeComponent extends BaseShootModeComponent<InterfaceC686000Qol> implements InterfaceC686000Qol {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final SocialCameraCommonModeComponent e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public boolean i;
    public AVMusic j;
    public final Lazy k;

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.d;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, l[2]);
    }

    public final InterfaceC688720Qt9 u0() {
        return (InterfaceC688720Qt9) this.f.getValue(this, l[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        u0().Fo().removeObserver((Observer) this.k.getValue());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SocialCameraCommonModeComponent.class, "switchRootApi", "getSwitchRootApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SocialCameraCommonModeComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SocialCameraCommonModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        u0().Fo().observeForever((Observer) this.k.getValue());
        u0().Tl().observe(this, new C0K3C(new ALambdaS900S0100000_16(this, 649)));
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) {
        Float fValueOf;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        u0().GM0(u0().DH());
        InterfaceC688720Qt9 interfaceC688720Qt9U0 = u0();
        CameraShootMode cameraShootMode = switchEvent.LIZIZ;
        CameraShootMode cameraShootMode2 = switchEvent.LIZ;
        InterfaceC685630QoA interfaceC685630QoA = (InterfaceC685630QoA) findReadyComponent(this, InterfaceC685630QoA.class);
        String label = null;
        if (interfaceC685630QoA != null) {
            fValueOf = Float.valueOf(interfaceC685630QoA.Ut0());
        } else {
            fValueOf = null;
        }
        int i = switchEvent.LIZLLL;
        CameraShootMode cameraShootMode3 = CameraShootMode.SHOOT_MODE_STORY;
        AVMusic aVMusic = this.j;
        InterfaceC691210QxA interfaceC691210QxA = (InterfaceC691210QxA) findReadyComponent(this, InterfaceC688730QtA.class);
        if (interfaceC691210QxA != null) {
            boolValueOf = Boolean.valueOf(interfaceC691210QxA.sF());
        } else {
            boolValueOf = null;
        }
        interfaceC688720Qt9U0.lj1(new C688800QtH(cameraShootMode, cameraShootMode2, fValueOf, i, cameraShootMode3, aVMusic, boolValueOf));
        u0().Ly0(C684080Qlf.LIZ);
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch back to main: toMode: ");
        sb.append(switchEvent.LIZIZ.getLabel());
        sb.append(", fromMode：");
        CameraShootMode cameraShootMode4 = switchEvent.LIZ;
        if (cameraShootMode4 != null) {
            label = cameraShootMode4.getLabel();
        }
        sb.append(label);
        sb.append(", changeType: ");
        sb.append(switchEvent.LIZLLL);
        ToolsLogUtil.i(c1339120kqJ, "SocialCameraCommonModeComponent", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialCameraCommonModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        this.e = this;
        this.f = C680170QfM.LIZ(diContainer, InterfaceC688720Qt9.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = true;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 686));
    }
}
