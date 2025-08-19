package com.ss.android.ugc.aweme.record;

import X.AbstractC2274651Dts;
import X.C0QP7;
import X.C0R1H;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C681020Qgj;
import X.C681040Qgl;
import X.C694950R7q;
import X.C703930Rca;
import X.C706770RhA;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AICreationRecordHintComponent extends LogicComponent<C0QP7> implements C0QP7, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C681020Qgj b;
    public final C680150QfK c;
    public final Lazy d;
    public final AICreationRecordHintComponent e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AICreationRecordHintComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AICreationRecordHintComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        View view;
        C0R1H c0r1h;
        C703930Rca c703930RcaOf1;
        super.onCreate();
        View view2 = (View) this.d.getValue();
        if ((view2 == null || view2.getParent() == null) && (view = (View) this.d.getValue()) != null && (c0r1h = (C0R1H) this.b.getValue(this, f[0])) != null && (c703930RcaOf1 = c0r1h.Of1()) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 49;
            layoutParams.topMargin = (int) (C706770RhA.LJI(C2274291DtI.LJ(this)) * 0.2f);
            C694950R7q.LIZ(c703930RcaOf1, view, layoutParams);
        }
        C681040Qgl c681040Qgl = (C681040Qgl) this.d.getValue();
        if (c681040Qgl != null) {
            c681040Qgl.b = true;
            c681040Qgl.f.invoke(null);
        }
    }

    public AICreationRecordHintComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C681020Qgj(diContainer);
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 406));
        this.e = this;
    }
}
