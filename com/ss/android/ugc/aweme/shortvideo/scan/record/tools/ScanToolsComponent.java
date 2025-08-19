package com.ss.android.ugc.aweme.shortvideo.scan.record.tools;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684290Qm0;
import X.C684300Qm1;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684270Qly;
import X.InterfaceC684310Qm2;
import X.InterfaceC687550QrG;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import defpackage.ScanUiTagToolStyleExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanToolsComponent extends UIStateComponent<InterfaceC684270Qly, C684300Qm1, C684290Qm0> implements InterfaceC684270Qly, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final ScanToolsComponent c;
    public final Function0<C684300Qm1> d;
    public final Function0<C684290Qm0> e;
    public final Lazy f;
    public final C680150QfK g;
    public boolean h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684300Qm1> getDefaultStates() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684290Qm0> getSceneActions() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        s0(false);
        super.onPause();
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.i.getValue(this, l[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (ScanUiTagToolStyleExp.LIZIZ) {
            fB(true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanToolsComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanToolsComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanToolsComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanToolsComponent.class, "darkFlashLightApiComponent", "getDarkFlashLightApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanDarkFlashLightApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC684270Qly
    public final void rb(boolean z) {
        this.h = z;
        setState(new ALambdaS26S0010000_16(z, 47));
    }

    @Override // X.InterfaceC684270Qly
    public final void w10(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 46));
    }

    @Override // X.InterfaceC684270Qly
    public final void fB(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded((Scene) this.f.getValue())) {
                this.a.add(R.id.vo7, (Scene) this.f.getValue(), "ScanToolsScene");
            }
            this.a.show((Scene) this.f.getValue());
        } else {
            if (!this.a.isAdded((Scene) this.f.getValue())) {
                return;
            }
            this.a.hide((Scene) this.f.getValue());
        }
    }

    public final void s0(boolean z) {
        this.h = z;
        if (z) {
            ((C0R1H) this.g.getValue(this, l[0])).NM0(2);
        } else {
            ((C0R1H) this.g.getValue(this, l[0])).NM0(0);
        }
        setState(new ALambdaS26S0010000_16(z, 45));
        InterfaceC684310Qm2 interfaceC684310Qm2 = (InterfaceC684310Qm2) this.k.getValue(this, l[3]);
        if (interfaceC684310Qm2 != null) {
            interfaceC684310Qm2.rb(z);
        }
    }

    public ScanToolsComponent(ScanRecordRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = AFLambdaS314S0000000_16.get$arr$(586);
        this.e = new ALambdaS847S0100000_16(this, 637);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 636));
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC684310Qm2.class);
    }
}
