package com.ss.android.ugc.aweme.shortvideo.shootmode.album;

import X.AbstractC2274651Dts;
import X.C0QRU;
import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C681880Qi7;
import X.C687530QrE;
import X.C689040Qtf;
import X.InterfaceC383470Ety;
import X.InterfaceC673000QLf;
import X.InterfaceC684500QmL;
import X.InterfaceC685130QnM;
import X.InterfaceC685160QnP;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC688950QtW;
import X.InterfaceC690860Qwb;
import X.InterfaceC690940Qwj;
import X.InterfaceC730710Seg;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CreationAlbumShootModeComponent extends BaseShootModeComponent<InterfaceC685130QnM> implements InterfaceC685130QnM, C0QRU, InterfaceC673000QLf {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public boolean j;
    public final Lazy k;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // X.InterfaceC676910Qa6
    public final void getPriority() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.e;
    }

    public final C681880Qi7 u0() {
        return (C681880Qi7) this.k.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C689040Qtf<Pair<Boolean, Boolean>> c689040QtfRw;
        super.onCreate();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) this.g.getValue(this, l[2]);
        if (interfaceC684500QmL != null && (c689040QtfRw = interfaceC684500QmL.rw()) != null) {
            c689040QtfRw.observe(this, new AObjectS286S0100000_16(this, 266));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CreationAlbumShootModeComponent.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CreationAlbumShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CreationAlbumShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CreationAlbumShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CreationAlbumShootModeComponent.class, "aspectRatioApiComponent", "getAspectRatioApiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC673000QLf
    public void onAlbumFolderPageVisibilityEvent(boolean z) {
        whenReady(this, InterfaceC685800QoR.class, new ALambdaS86S0110000_16(z, this, 23));
    }

    @Override // X.C0QRU
    public void onBottomTabMixedViewShowHideEvent(boolean z) {
        whenReady(this, InterfaceC685800QoR.class, new ALambdaS86S0110000_16(this, z, 24));
    }

    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.d.isAdded(u0())) {
                this.d.add(R.id.von, u0(), "CreationAlbumScene");
                u0().show();
                return;
            } else {
                this.d.show(u0());
                u0().show();
                return;
            }
        }
        if (!this.d.isAdded(u0())) {
            return;
        }
        this.d.hide(u0());
        u0().hide();
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        whenReady(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 624));
        whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(252));
        whenReady(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(253));
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[2]);
        if (interfaceC684500QmL != null) {
            interfaceC684500QmL.Yj0(false);
        }
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 625));
        C0R1H c0r1h = (C0R1H) this.h.getValue(this, kPropertyArr[3]);
        if (c0r1h != null) {
            c0r1h.NM0(0);
        }
        LIZ(true);
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 626));
        whenReady(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(254));
        whenReady(this, InterfaceC690860Qwb.class, AFLambdaS371S0000000_16.get$arr$(255));
        if (this.c.LIZLLL(InterfaceC688860QtN.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC688860QtN.class, new ALambdaS370S0000000_16(6));
        }
        LIZ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreationAlbumShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = parentScene;
        this.e = registerShootMode;
        C680170QfM.LIZ(diContainer, LifecycleOwner.class);
        this.f = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685160QnP.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 659));
    }
}
