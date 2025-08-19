package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.flash;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C680120QfH;
import X.C680130QfI;
import X.C680140QfJ;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC680880QgV;
import X.InterfaceC683180QkD;
import X.InterfaceC690560Qw7;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS31S0001000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AIGCCameraFlashUIComponent extends UIStateComponent<InterfaceC683180QkD, C680130QfI, C680120QfH> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public int e;
    public final Function0<C680130QfI> f;
    public final Function0<C680120QfH> g;
    public final C680140QfJ h;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C680130QfI> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C680120QfH> getSceneActions() {
        return this.g;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCCameraFlashUIComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCCameraFlashUIComponent.class, Scene.SCENE_SERVICE, "getScene()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/flash/AIGCCameraFlashUIScene;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        int i2 = this.b;
        C680140QfJ c680140QfJ = this.h;
        KProperty<?>[] kPropertyArr = i;
        abstractC2274651Dts.add(i2, (Scene) c680140QfJ.getValue(this, kPropertyArr[1]), "aigc_flash_ui");
        if (this.c.LIZLLL(InterfaceC680880QgV.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC680880QgV.class, new ALambdaS900S0100000_16(this, 389));
        }
        int i3 = this.e;
        setState(new ALambdaS31S0001000_16(i3, 11));
        ((C0R1H) this.d.getValue(this, kPropertyArr[0])).SP0(i3);
        ((C0R1H) this.d.getValue(this, kPropertyArr[0])).O31(i3);
    }

    public AIGCCameraFlashUIComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.f = new ALambdaS847S0100000_16(this, 418);
        this.g = new ALambdaS847S0100000_16(this, 419);
        this.h = new C680140QfJ(this, AIGCCameraFlashUIScene.class);
    }
}
