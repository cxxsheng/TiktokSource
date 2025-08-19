package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet;

import X.AbstractC2274651Dts;
import X.C0GON;
import X.C0GR4;
import X.C0GX3;
import X.C1244004n5;
import X.C420780GVd;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC419210GPc;
import X.InterfaceC680210QfQ;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class MultiLoraDuetPanelComponent extends UIStateComponent<InterfaceC419210GPc, C0GON, C1244004n5> implements C0GR4, InterfaceC419210GPc, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final Lazy d;
    public final C680150QfK e;

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return true;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GON> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 137);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1244004n5> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 139);
    }

    public final AICreationLoraBusinessParams s0() {
        return (AICreationLoraBusinessParams) this.e.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiLoraDuetPanelComponent.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ComponentCallbacks2 activity = ((Scene) this.d.getValue()).getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.X(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C0GX3 c0gx3;
        super.onCreate();
        this.a.add(this.b, (Scene) this.d.getValue(), "MultiLoraDuetPanelComponent");
        ComponentCallbacks2 activity = ((Scene) this.d.getValue()).getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LLIIZ(this);
        }
    }

    public MultiLoraDuetPanelComponent(ObjectContainer diContainer, C420780GVd parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.wvs;
        this.c = diContainer;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 138));
        this.e = C680170QfM.LIZ(diContainer, AICreationLoraBusinessParams.class);
    }
}
