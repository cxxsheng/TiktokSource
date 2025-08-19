package com.ss.android.ugc.aweme.tools.infini.previewfeed;

import X.AbstractC2274651Dts;
import X.C0S08;
import X.C680150QfK;
import X.C680170QfM;
import X.C728770SbY;
import X.C728780SbZ;
import X.C728810Sbc;
import X.InterfaceC680210QfQ;
import X.InterfaceC728820Sbd;
import X.InterfaceC756950Tfu;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewFeedComponent extends UISlotComponent<InterfaceC728820Sbd, C728770SbY, C728780SbZ, C728810Sbc> implements InterfaceC728820Sbd, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Function0<C728780SbZ> e;
    public final Function0<C728810Sbc> f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C728780SbZ> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C728810Sbc> getSceneActions() {
        return this.f;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, g[2]);
    }

    public final C0S08 s0() {
        return (C0S08) this.b.getValue(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewFeedComponent.class, "params", "getParams()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPreviewPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewFeedComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPreviewFeedComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewFeedComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0S08.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new ALambdaS848S0100000_17(this, 676);
        this.f = AFLambdaS315S0000000_17.get$arr$(311);
    }
}
