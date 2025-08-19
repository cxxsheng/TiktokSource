package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.preview;

import X.AbstractC2274651Dts;
import X.C1300504wC;
import X.C1496380ovx;
import X.C1AI5;
import X.C2186041AaF;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC680880QgV;
import X.InterfaceC681110Qgs;
import X.InterfaceC684500QmL;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS20S1001000_46;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AIGCPhotoPreviewUIStateComponent extends UIStateComponent<InterfaceC681110Qgs, C1AI5, C1300504wC> implements InterfaceC680210QfQ, InterfaceC681110Qgs {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f12233m;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final Function0<C1AI5> g;
    public final Function0<C1300504wC> h;
    public final C694510R5y<Integer> i;
    public final C694510R5y<Pair<Integer, String>> j;
    public final C694510R5y<Integer> k;
    public final Lazy l;

    @Override // X.InterfaceC681110Qgs
    public final C694510R5y HR() {
        return this.i;
    }

    @Override // X.InterfaceC681110Qgs
    public final C694510R5y J11() {
        return this.j;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1AI5> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1300504wC> getSceneActions() {
        return this.h;
    }

    @Override // X.InterfaceC681110Qgs
    public final C694510R5y h50() {
        return this.k;
    }

    public final AIGCPhotoPreviewScene s0() {
        return (AIGCPhotoPreviewScene) this.l.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCPhotoPreviewUIStateComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCPhotoPreviewUIStateComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCPhotoPreviewUIStateComponent.class, "aigcShootModeApi", "getAigcShootModeApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/AIGCShootModeApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        f12233m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f12233m;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).yH().observe(this, new AObjectS286S0100000_16(this, 153));
        ((InterfaceC680880QgV) this.f.getValue(this, kPropertyArr[2])).HB0().observe(this, new AObjectS286S0100000_16(this, 154));
    }

    @Override // X.InterfaceC681110Qgs
    public final void i31(List<String> imagePathList) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(imagePathList, "imagePathList");
        setState(new ALambdaS930S0100000_46(imagePathList, (List<C2186041AaF>) 743));
        u0(this, true);
    }

    public final void t0(boolean z) throws Resources.NotFoundException {
        if (z) {
            if (!this.a.isAdded(s0())) {
                attachStateAndAction(s0());
                this.a.add(this.b, s0(), "AIGCPhotoPreviewScene");
                ((InterfaceC687550QrG) this.e.getValue(this, f12233m[1])).Kf1(C1496380ovx.LIZ("bpea-camera_tools_aigc_record_captured_done"), true, false);
                return;
            } else {
                this.a.show(s0());
                ((InterfaceC687550QrG) this.e.getValue(this, f12233m[1])).Kf1(C1496380ovx.LIZ("bpea-camera_tools_aigc_record_captured_done"), true, false);
                return;
            }
        }
        if (!this.a.isAdded(s0())) {
            return;
        }
        this.a.remove(s0());
        setState(AFLambdaS405S0000000_46.get$arr$(264));
    }

    public static void u0(AIGCPhotoPreviewUIStateComponent aIGCPhotoPreviewUIStateComponent, boolean z) throws Resources.NotFoundException {
        ((InterfaceC680880QgV) aIGCPhotoPreviewUIStateComponent.f.getValue(aIGCPhotoPreviewUIStateComponent, f12233m[2])).KQ();
        aIGCPhotoPreviewUIStateComponent.t0(z);
    }

    @Override // X.InterfaceC681110Qgs
    public final void G90(int i, String imagePath) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        setState(new ALambdaS20S1001000_46(imagePath, i, 1));
        u0(this, true);
    }

    public AIGCPhotoPreviewUIStateComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.von;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC680880QgV.class);
        this.g = AFLambdaS344S0000000_46.get$arr$(550);
        this.h = new ALambdaS847S0100000_16(this, 422);
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(443));
    }
}
