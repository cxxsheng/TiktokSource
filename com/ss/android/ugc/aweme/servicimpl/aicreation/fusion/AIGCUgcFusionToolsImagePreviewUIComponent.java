package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GR3;
import X.C0GV8;
import X.C0GVO;
import X.C0GX3;
import X.C422410Gaa;
import X.C422450Gae;
import X.C422460Gaf;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC419600GQp;
import X.InterfaceC419640GQt;
import X.InterfaceC680210QfQ;
import android.view.KeyEvent;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsImagePreviewUIComponent extends UISlotComponent<InterfaceC419600GQp, C422460Gaf, C422410Gaa, C422450Gae> implements InterfaceC419600GQp, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680150QfK d;

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f01043d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC419600GQp
    public final void nZ() {
        hide();
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C422410Gaa> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 109);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C422450Gae> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 110);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C0GX3 c0gx3 = (C0GX3) this.b.getValue(this, e[0]);
        if (c0gx3 != null) {
            c0gx3.LJJLIL(new C0GR3() { // from class: X.0Gab
                @Override // X.C0GR3
                public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        this.a.hide();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCUgcFusionToolsImagePreviewUIComponent.class, "mAVListenableActivityRegistry", "getMAVListenableActivityRegistry()Lcom/ss/android/ugc/tools/view/activity/AVListenableActivityRegistry;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCUgcFusionToolsImagePreviewUIComponent.class, "aigcUgcFusionToolUIApi", "getAigcUgcFusionToolUIApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/fusion/IAIGCUgcFusionToolsUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIGCUgcFusionToolsImagePreviewUIComponent.class, "businessRouteParams", "getBusinessRouteParams()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/AICreationBusinessRouteParams;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC419600GQp
    public final void gv0(AigcRefImageResource selectedRefImage) {
        Intrinsics.checkNotNullParameter(selectedRefImage, "selectedRefImage");
        super.show();
        setState(new ALambdaS893S0100000_9(selectedRefImage, 333));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsImagePreviewUIComponent(ObjectContainer diContainer, C0GVO parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0GX3.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC419640GQt.class);
        this.d = C680170QfM.LIZ(diContainer, C0GV8.class);
    }
}
