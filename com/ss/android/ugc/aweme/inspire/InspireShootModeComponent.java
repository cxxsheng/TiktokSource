package com.ss.android.ugc.aweme.inspire;

import X.AbstractC2274651Dts;
import X.C0GWF;
import X.C0R1H;
import X.C0RXV;
import X.C423870Gcw;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C687530QrE;
import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import X.InterfaceC420350GTm;
import X.InterfaceC420390GTq;
import X.InterfaceC681350QhG;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685780QoP;
import X.InterfaceC685790QoQ;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687500QrB;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC688950QtW;
import X.InterfaceC690860Qwb;
import X.InterfaceC690940Qwj;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.recorder.exit.RecordExitComponent;
import com.ss.android.ugc.gamora.recorder.inspire.InspireUIComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InspireShootModeComponent extends BaseShootModeComponent<InterfaceC685790QoQ> implements InterfaceC685790QoQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer c;
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> d;
    public final InspireShootModeComponent e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10924m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.shootmode.BaseShootModeComponent
    public final Function2<InterfaceC687510QrC, InterfaceC687500QrB, Unit> s0() {
        return this.d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InspireShootModeComponent.class, "inspireApi", "getInspireApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireUIComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InspireShootModeComponent.class, "aspectRatioApiComponent", "getAspectRatioApiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InspireShootModeComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InspireShootModeComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InspireShootModeComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InspireShootModeComponent.class, "effectInterceptExitApi", "getEffectInterceptExitApi()Lcom/ss/android/ugc/gamora/recorder/inspire/EffectInterceptExitApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InspireShootModeComponent.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InspireShootModeComponent.class, "inspireBottomAICreationEntranceApi", "getInspireBottomAICreationEntranceApi()Lcom/ss/android/ugc/gamora/recorder/inspire/InspireBottomAICreationEntranceApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void u0(boolean z) {
        Triple<Integer, Integer, Integer> tripleC6;
        InterfaceC685800QoR interfaceC685800QoR;
        if (!AigcUgcFusionMainConfig.LIZ()) {
            return;
        }
        if (!z && (interfaceC685800QoR = (InterfaceC685800QoR) this.k.getValue(this, n[6])) != null) {
            tripleC6 = interfaceC685800QoR.C6(CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag());
        } else {
            tripleC6 = null;
        }
        C680160QfL c680160QfL = this.l;
        KProperty<?>[] kPropertyArr = n;
        InterfaceC685780QoP interfaceC685780QoP = (InterfaceC685780QoP) c680160QfL.getValue(this, kPropertyArr[7]);
        if (interfaceC685780QoP != null) {
            interfaceC685780QoP.zq0(!z, tripleC6);
        }
        InterfaceC685800QoR interfaceC685800QoR2 = (InterfaceC685800QoR) this.k.getValue(this, kPropertyArr[6]);
        if (interfaceC685800QoR2 != null) {
            interfaceC685800QoR2.Mr((View) this.f10924m.getValue(), CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag(), z);
        }
    }

    @Override // X.InterfaceC687500QrB
    public final void LLLZIIL(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        InterfaceC420390GTq interfaceC420390GTq = (InterfaceC420390GTq) findReadyComponent(this, InterfaceC420390GTq.class);
        if (interfaceC420390GTq != null) {
            interfaceC420390GTq.hX0();
        }
        whenReady(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 270));
        whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(105));
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = n;
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[4]);
        if (interfaceC684500QmL != null) {
            interfaceC684500QmL.Yj0(false);
        }
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 271));
        whenReady(this, EditStickerAdaptApi.class, AFLambdaS371S0000000_16.get$arr$(106));
        C0R1H c0r1h = (C0R1H) this.i.getValue(this, kPropertyArr[3]);
        if (c0r1h != null) {
            c0r1h.NM0(0);
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.h.getValue(this, kPropertyArr[2]);
        if (shortVideoContext != null) {
            shortVideoContext.x2 = 29;
        }
        C0RXV.LJIIJ(29);
        ((InspireUIComponent) this.f.getValue(this, kPropertyArr[0])).LJJLIIIIJ(true);
        InterfaceC420350GTm interfaceC420350GTm = (InterfaceC420350GTm) findReadyComponent(this, InterfaceC420350GTm.class);
        if (interfaceC420350GTm != null) {
            interfaceC420350GTm.LJJLIIIIJ(true);
        }
        Object objLJII = this.c.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        RecordExitComponent recordExitComponent = (RecordExitComponent) ((InterfaceC419010GOi) objLJII).B41(RecordExitComponent.class);
        if (recordExitComponent != null) {
            recordExitComponent.u0(true);
        }
        u0(false);
        if (this.c.LIZLLL(InterfaceC681350QhG.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC681350QhG.class, new ALambdaS370S0000000_16(0));
        }
        C423870Gcw.LIZIZ(new ALambdaS847S0100000_16(this, 314), AFLambdaS314S0000000_16.get$arr$(232), false);
    }

    @Override // X.InterfaceC687500QrB
    public final void q0(C687530QrE switchEvent) {
        Intrinsics.checkNotNullParameter(switchEvent, "switchEvent");
        whenReady(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 272));
        whenReady(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(107));
        whenReady(this, InterfaceC690860Qwb.class, AFLambdaS371S0000000_16.get$arr$(108));
        if (this.c.LIZLLL(InterfaceC688860QtN.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC688860QtN.class, new ALambdaS370S0000000_16(1));
        }
        ((InspireUIComponent) this.f.getValue(this, n[0])).LJJLIIIIJ(false);
        u0(true);
        InterfaceC420350GTm interfaceC420350GTm = (InterfaceC420350GTm) findReadyComponent(this, InterfaceC420350GTm.class);
        if (interfaceC420350GTm != null) {
            interfaceC420350GTm.LJJLIIIIJ(false);
        }
        if (this.c.LIZLLL(InterfaceC681350QhG.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC681350QhG.class, new ALambdaS370S0000000_16(2));
        }
        C423870Gcw.LIZIZ(new ALambdaS847S0100000_16(this, 315), AFLambdaS314S0000000_16.get$arr$(233), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireShootModeComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene, CameraShootMode shootMode, Function2 registerShootMode) {
        super(registerShootMode);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(registerShootMode, "registerShootMode");
        this.c = diContainer;
        this.d = registerShootMode;
        this.e = this;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InspireUIComponent.class);
        this.f = c680150QfKLIZ;
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC685160QnP.class);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        C680170QfM.LIZIZ(diContainer, C0GWF.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC685780QoP.class);
        this.f10924m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 63));
        InspireUIComponent inspireUIComponent = (InspireUIComponent) c680150QfKLIZ.getValue(this, n[0]);
        inspireUIComponent.getClass();
        inspireUIComponent.b = parentScene;
        inspireUIComponent.c = R.id.von;
        u0(true);
    }
}
