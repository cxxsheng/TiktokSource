package com.ss.android.ugc.aweme.tools.infini.cover.change;

import X.AbstractC2274651Dts;
import X.C1376805Kh;
import X.C1400905To;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC729050Sc0;
import Y.AObjectS155S0100000_17;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CoverChangeThumbsComponent extends UISlotComponent<InterfaceC729050Sc0, CoverChangeThumbsScene, C1400905To, C1376805Kh> implements InterfaceC680210QfQ, InterfaceC729050Sc0 {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final Function0<C1400905To> b;
    public final Function0<C1376805Kh> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final AObjectS155S0100000_17 f;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1400905To> getDefaultStates() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1376805Kh> getSceneActions() {
        return this.c;
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.e.getValue(this, g[1]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().Ec().observe(this, this.f);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        s0().Ec().removeObserver(this.f);
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverChangeThumbsComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverChangeThumbsComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverChangeThumbsComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ALambdaS848S0100000_17(this, 546);
        this.c = new ALambdaS848S0100000_17(this, 547);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = new AObjectS155S0100000_17(this, 49);
    }
}
