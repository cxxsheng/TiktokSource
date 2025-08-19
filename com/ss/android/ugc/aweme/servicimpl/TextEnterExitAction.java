package com.ss.android.ugc.aweme.servicimpl;

import X.C0R1H;
import X.C0RXV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C682410Qiy;
import X.C685170QnQ;
import X.C690170QvU;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC681900Qi9;
import X.InterfaceC684500QmL;
import X.InterfaceC685800QoR;
import X.InterfaceC685810QoS;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690860Qwb;
import X.InterfaceC690940Qwj;
import X.InterfaceC730710Seg;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TextEnterExitAction implements InterfaceC680210QfQ, InterfaceC681900Qi9 {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C682410Qiy g;
    public Effect h;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ShortVideoContext LIZJ() {
        return (ShortVideoContext) this.b.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextEnterExitAction.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextEnterExitAction.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TextEnterExitAction.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TextEnterExitAction.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TextEnterExitAction.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TextEnterExitAction.class, "aspectRatioApiComponent", "getAspectRatioApiComponent()Lcom/ss/android/ugc/gamora/recorder/aspectratio/AspectRatioApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC681900Qi9
    public final void LIZIZ() {
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 371));
        C690170QvU.LJ(this, InterfaceC690940Qwj.class, new ALambdaS900S0100000_16(this, 372));
        C690170QvU.LJ(this, InterfaceC690860Qwb.class, AFLambdaS371S0000000_16.get$arr$(162));
        Object objLJII = getDiContainer().LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688860QtN.class, new ALambdaS370S0000000_16(4));
    }

    @Override // X.InterfaceC681900Qi9
    public final void LIZ() {
        C680150QfK c680150QfK = this.f;
        KProperty<?>[] kPropertyArr = i;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[4])).Yj0(false);
        C690170QvU.LJ(this, InterfaceC685810QoS.class, new ALambdaS900S0100000_16(this, 369));
        C690170QvU.LJ(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(BalanceExecutionNormalLow.ID));
        C690170QvU.LJ(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(161));
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 370));
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.c.getValue(this, kPropertyArr[1]);
            if (interfaceC689590QuY != null) {
                interfaceC689590QuY.LJJJLIIL(true);
            }
            InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.d.getValue(this, kPropertyArr[2]);
            if (interfaceC685800QoR != null) {
                interfaceC685800QoR.LJJJLIIL(true);
            }
        }
        ((C0R1H) this.e.getValue(this, kPropertyArr[3])).NM0(0);
        C685170QnQ.LIZ.storeBoolean("key_is_text_tab_dot_show", true);
        LIZJ().x2 = 9;
        C0RXV.LJIIJ(9);
    }

    public TextEnterExitAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.g = new C682410Qiy(diContainer);
    }
}
