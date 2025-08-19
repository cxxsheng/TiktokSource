package com.ss.android.ugc.aweme.shortvideo.shootmode.video;

import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687530QrE;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC683350QkU;
import X.InterfaceC684500QmL;
import X.InterfaceC685630QoA;
import X.InterfaceC685640QoB;
import X.InterfaceC685800QoR;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC690730QwO;
import X.InterfaceC692890Qzs;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowCamera;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import java.util.Iterator;
import java.util.List;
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
public final class VideoShootModeComponent extends BaseShootModeComponent<InterfaceC685640QoB> implements InterfaceC685640QoB {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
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
        return this.d;
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.f.getValue(this, l[1]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, l[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VideoShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VideoShootModeComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VideoShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VideoShootModeComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VideoShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(VideoShootModeComponent.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl nextFlowControl;
        super.onDestroy();
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            Object objLJII = this.c.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            if (((InterfaceC419010GOi) objLJII).B41(InterfaceC683350QkU.class) != null) {
                Iterator it = ((List) this.k.getValue()).iterator();
                while (it.hasNext()) {
                    C2268221DjV.LIZ().LJL().LIZJ(((IFlowControlService) it.next()).getActionTag());
                }
            }
        }
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        if (this.c.LIZLLL(InterfaceC685630QoA.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC685630QoA.class, new ALambdaS900S0100000_16(switchEvent, 661));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    @Override // X.InterfaceC687500QrB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZIIL(X.C687530QrE r12) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.shootmode.video.VideoShootModeComponent.LLLZIIL(X.0QrE):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoShootModeComponent(ObjectContainer diContainer, CameraShootMode shootMode, Function2<? super InterfaceC687510QrC, ? super InterfaceC687500QrB, Unit> registerShootMode) {
        FlowConfig flowConfig;
        FlowCamera flowCamera;
        FlowControl nextFlowControl;
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC685800QoR.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 698));
        whenReady(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 657));
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (flowConfig = creation.getFlowConfig()) != null && (flowCamera = flowConfig.getFlowCamera()) != null && (nextFlowControl = flowCamera.getNextFlowControl()) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE)) {
            whenReady(this, InterfaceC683350QkU.class, new ALambdaS900S0100000_16(this, 658));
        }
    }
}
