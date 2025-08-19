package com.ss.android.ugc.aweme.record;

import X.AbstractC2274651Dts;
import X.C0QPA;
import X.C0R1H;
import X.C0RHL;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC690730QwO;
import com.bytedance.als.LogicComponent;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.ImSocialEffectModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class IMSocialSpecificRecordComponent extends LogicComponent<C0QPA> implements C0QPA, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final ShortVideoContext c;
    public final C680160QfL d;
    public final Lazy e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(C0RHL.class)) {
            whenReadyOrThrowInternal(this.a, C0RHL.class, new ALambdaS900S0100000_16(this, 352));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IMSocialSpecificRecordComponent.class, "recordControlProgressApi", "getRecordControlProgressApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IMSocialSpecificRecordComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IEffectController effectController;
        String string;
        super.onResume();
        C0R1H c0r1h = (C0R1H) this.d.getValue(this, f[1]);
        if (c0r1h != null && (iCaptureSessionProtoServiceL0 = c0r1h.l0()) != null && (effectController = iCaptureSessionProtoServiceL0.getEffectController()) != null) {
            ImSocialEffectModel imSocialEffectModel = (ImSocialEffectModel) this.e.getValue();
            if (imSocialEffectModel == null || (string = Boolean.valueOf(imSocialEffectModel.isGroupChat()).toString()) == null) {
                string = "false";
            }
            effectController.setRenderCacheString("im_shoot_from_group_chat", string);
        }
    }

    public final void s0(boolean z) {
        if (z) {
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
            if (interfaceC687510QrC != null) {
                interfaceC687510QrC.pG(0, CameraShootMode.SHOOT_MODE_QUICK, true);
            }
            InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.b.getValue(this, f[0]);
            if (interfaceC690730QwO != null) {
                interfaceC690730QwO.R7(1001, true);
                return;
            }
            return;
        }
        InterfaceC687510QrC interfaceC687510QrC2 = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
        if (interfaceC687510QrC2 != null) {
            interfaceC687510QrC2.pG(0, CameraShootMode.SHOOT_MODE_PHOTO, true);
        }
        InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) this.b.getValue(this, f[0]);
        if (interfaceC690730QwO2 == null) {
            return;
        }
        interfaceC690730QwO2.R7(1000, true);
    }

    public IMSocialSpecificRecordComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.c = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687550QrG.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 409));
    }
}
