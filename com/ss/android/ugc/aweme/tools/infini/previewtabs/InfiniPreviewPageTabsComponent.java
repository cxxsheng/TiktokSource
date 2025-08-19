package com.ss.android.ugc.aweme.tools.infini.previewtabs;

import X.AbstractC2274651Dts;
import X.C680150QfK;
import X.C680170QfM;
import X.C711620Roz;
import X.C715740Rvd;
import X.InterfaceC680210QfQ;
import X.InterfaceC715730Rvc;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewPageTabsComponent extends UISlotComponent<InterfaceC715730Rvc, InfiniPreviewPageTabsScene, C715740Rvd, C711620Roz> implements InterfaceC715730Rvc, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C715740Rvd> getDefaultStates() {
        return new ALambdaS848S0100000_17(this, 677);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C711620Roz> getSceneActions() {
        return new ALambdaS848S0100000_17(this, 678);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewPageTabsComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewPageTabsComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
