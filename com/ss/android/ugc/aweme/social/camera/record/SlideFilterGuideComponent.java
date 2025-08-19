package com.ss.android.ugc.aweme.social.camera.record;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C0R1H;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1375250lma;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC685090QnI;
import X.InterfaceC687550QrG;
import X.InterfaceC760660Tlt;
import Y.AObjectS289S0100000_29;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class SlideFilterGuideComponent extends LogicComponent<InterfaceC685090QnI> implements InterfaceC685090QnI, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final String c;
    public final String d;
    public final Lazy e;
    public final Lazy f;
    public final MutableLiveData<Boolean> g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SlideFilterGuideComponent.class, "globalGestureApi", "getGlobalGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/core/root/GlobalGestureApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yLB;
        super.onCreate();
        whenReady(this, C0R03.class, new ALambdaS901S0100000_17(this, 216));
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((Keva) value).getBoolean(this.d, false)) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0R1H c0r1h = (C0R1H) ((InterfaceC419010GOi) objLJII).B41(InterfaceC687550QrG.class);
            if (c0r1h != null && (c694510R5yLB = c0r1h.LB()) != null) {
                c694510R5yLB.observe(this, new AObjectS289S0100000_29(this, 25));
            }
        }
    }

    public final void LIZ(boolean z) {
        if (!this.a.isAdded((Scene) this.e.getValue())) {
            this.a.add(R.id.voj, (Scene) this.e.getValue(), "SlideEffectGuideScene");
            SlideFilterGuideScene slideFilterGuideScene = (SlideFilterGuideScene) this.e.getValue();
            InterfaceC1375250lma interfaceC1375250lma = new InterfaceC1375250lma() { // from class: X.0llu
                @Override // X.InterfaceC1375250lma
                public final void hide() {
                    this.LIZ.g.setValue(Boolean.FALSE);
                }

                @Override // X.InterfaceC1375250lma
                public final void show() {
                    this.LIZ.g.setValue(Boolean.TRUE);
                }
            };
            slideFilterGuideScene.getClass();
            slideFilterGuideScene.i = interfaceC1375250lma;
        }
        if (z) {
            ((SlideFilterGuideScene) this.e.getValue()).LLJJIJIL();
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeBoolean(this.d, true);
            return;
        }
        ((SlideFilterGuideScene) this.e.getValue()).LLJJIJIIJIL();
    }

    public SlideFilterGuideComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = "SOCIAL_RECORD_FILTER_GUIDE_KEVA";
        this.d = "SHOW_STATUS";
        C680170QfM.LIZIZ(diContainer, InterfaceC760660Tlt.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 731));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 729));
        this.f = lazy;
        Intrinsics.checkNotNullExpressionValue(lazy.getValue(), "getValue(...)");
        this.g = new MutableLiveData<>(Boolean.valueOf(!((Keva) r1).getBoolean("SHOW_STATUS", false)));
    }
}
