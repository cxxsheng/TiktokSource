package com.ss.android.ugc.aweme.tools.infini.previewbottombar;

import X.AbstractC2274651Dts;
import X.C01J3;
import X.C0S08;
import X.C677910Qbi;
import X.C680150QfK;
import X.C680170QfM;
import X.C715800Rvj;
import X.InterfaceC680210QfQ;
import X.InterfaceC715750Rve;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class DefaultInfiniPreviewBottomBarComponent extends UISlotComponent<InterfaceC715750Rve, C677910Qbi, C01J3, C715800Rvj> implements InterfaceC715750Rve, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Function0<C01J3> c;
    public final Function0<C715800Rvj> d;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01J3> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C715800Rvj> getSceneActions() {
        return this.d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DefaultInfiniPreviewBottomBarComponent.class, "params", "getParams()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPreviewPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultInfiniPreviewBottomBarComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0S08.class);
        this.c = new ALambdaS848S0100000_17(this, 672);
        this.d = AFLambdaS315S0000000_17.get$arr$(310);
    }
}
