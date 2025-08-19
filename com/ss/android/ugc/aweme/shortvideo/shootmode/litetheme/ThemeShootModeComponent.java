package com.ss.android.ugc.aweme.shortvideo.shootmode.litetheme;

import X.AbstractC2274651Dts;
import X.AbstractC687310Qqs;
import X.C0RHL;
import X.C1496380ovx;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687530QrE;
import X.InterfaceC383470Ety;
import X.InterfaceC681350QhG;
import X.InterfaceC684500QmL;
import X.InterfaceC685140QnN;
import X.InterfaceC685150QnO;
import X.InterfaceC685810QoS;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688810QtI;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.ugc.aweme.creative.DyLiteParams;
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
public final class ThemeShootModeComponent extends BaseShootModeComponent<InterfaceC685150QnO> implements InterfaceC685150QnO {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer c;
    public final AbstractC2274651Dts d;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;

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

    public final AbstractC687310Qqs u0() {
        return (AbstractC687310Qqs) this.k.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThemeShootModeComponent.class, "musicRootApi", "getMusicRootApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThemeShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ThemeShootModeComponent.class, "maskApiComponent", "getMaskApiComponent()Lcom/ss/android/ugc/gamora/recorder/mask/MaskApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ThemeShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ThemeShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LIZ(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.d.isAdded(u0())) {
                this.d.add(R.id.von, u0(), "ThemeBottomScene");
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
    public final void q0(C687530QrE switchEvent) throws Resources.NotFoundException {
        InterfaceC685140QnN interfaceC685140QnN;
        InterfaceC688810QtI interfaceC688810QtIIH0;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = l;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[1])).VT0(true, false, true);
        InterfaceC685810QoS interfaceC685810QoS = (InterfaceC685810QoS) this.f.getValue(this, kPropertyArr[0]);
        if (interfaceC685810QoS != null && (interfaceC688810QtIIH0 = interfaceC685810QoS.IH0()) != null) {
            interfaceC688810QtIIH0.LIZ(Boolean.TRUE, null, null);
        }
        InterfaceC681350QhG interfaceC681350QhG = (InterfaceC681350QhG) this.h.getValue(this, kPropertyArr[2]);
        if (interfaceC681350QhG != null) {
            interfaceC681350QhG.Q51(true);
        }
        LifecycleOwner lifecycleOwnerU0 = u0();
        if ((lifecycleOwnerU0 instanceof InterfaceC685140QnN) && (interfaceC685140QnN = (InterfaceC685140QnN) lifecycleOwnerU0) != null) {
            interfaceC685140QnN.LLILLIZIL();
        }
        LIZ(false);
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) throws Resources.NotFoundException {
        InterfaceC685140QnN interfaceC685140QnN;
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = l;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[1])).VT0(false, false, true);
        whenReady(this, InterfaceC685810QoS.class, AFLambdaS371S0000000_16.get$arr$(262));
        whenReady(this, InterfaceC681350QhG.class, AFLambdaS371S0000000_16.get$arr$(263));
        whenReady(this, C0RHL.class, AFLambdaS371S0000000_16.get$arr$(264));
        C2268221DjV.LIZ().LJLIIIL().LJIL((ShortVideoContext) this.i.getValue(this, kPropertyArr[3]));
        DyLiteParams dyLiteParams = ((ShortVideoContext) this.i.getValue(this, kPropertyArr[3])).x6;
        if (dyLiteParams != null) {
            dyLiteParams.setLiteRedPacketTabType(0);
        }
        ((InterfaceC687550QrG) this.j.getValue(this, kPropertyArr[4])).HL(C1496380ovx.LIZ("bpea-camera_tools_dylite_theme_tab_enter_release"), true);
        ((InterfaceC687550QrG) this.j.getValue(this, kPropertyArr[4])).CL(true);
        LIZ(true);
        LifecycleOwner lifecycleOwnerU0 = u0();
        if ((lifecycleOwnerU0 instanceof InterfaceC685140QnN) && (interfaceC685140QnN = (InterfaceC685140QnN) lifecycleOwnerU0) != null) {
            interfaceC685140QnN.LLFZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemeShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = parentScene;
        this.e = registerShootMode;
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC685810QoS.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC681350QhG.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 660));
    }
}
