package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker;

import X.C1256604p7;
import X.C678010Qbs;
import X.C680150QfK;
import X.C680170QfM;
import X.C766740Tvh;
import X.C769150Tza;
import X.InterfaceC680210QfQ;
import X.InterfaceC762370Toe;
import X.InterfaceC766750Tvi;
import X.InterfaceC766760Tvj;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SelectFrameTrackerComponent extends UISlotComponent<InterfaceC766760Tvj, C769150Tza, C766740Tvh, C1256604p7> implements InterfaceC680210QfQ, InterfaceC766760Tvj {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1256604p7> getSceneActions() {
        return new ALambdaS849S0100000_18(this, 763);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<C769150Tza> getSceneInstance() {
        return new ALambdaS849S0100000_18(this, 764);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C766740Tvh> getDefaultStates() {
        return AFLambdaS316S0000000_18.get$arr$(659);
    }

    public final InfiniSelectFrameEditParams s0() {
        return (InfiniSelectFrameEditParams) this.b.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectFrameTrackerComponent.class, "params", "getParams()Lcom/ss/android/ugc/aweme/selectframe/InfiniSelectFrameEditParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SelectFrameTrackerComponent.class, "selectFramePreviewComponentApi", "getSelectFramePreviewComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/selectframe/preview/SelectFramePreviewComponentApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SelectFrameTrackerComponent.class, "selectFrameEditData", "getSelectFrameEditData()Lcom/ss/android/ugc/aweme/shortvideo/selectframe/SelectFrameEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SelectFrameTrackerComponent.class, "selectFrameApi", "getSelectFrameApi()Lcom/ss/android/ugc/aweme/tools/infini/selectframe/InfiniSelectFrameApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectFrameTrackerComponent(C678010Qbs parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniSelectFrameEditParams.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC766750Tvi.class);
        this.d = C680170QfM.LIZ(diContainer, SelectFrameEditData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC762370Toe.class);
    }
}
