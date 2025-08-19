package com.ss.android.ugc.aweme.servicimpl;

import X.AbstractC687310Qqs;
import X.C0R1H;
import X.C0R57;
import X.C0RXV;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C690170QvU;
import X.C739390Ssg;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685240QnX;
import X.InterfaceC685810QoS;
import X.InterfaceC685820QoT;
import X.InterfaceC686230Qp8;
import X.InterfaceC687330Qqu;
import X.InterfaceC687550QrG;
import X.InterfaceC688950QtW;
import X.InterfaceC690730QwO;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import X.InterfaceC730710Seg;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.UIAdjust;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class QuickShootBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final ObjectContainer e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    public final ShortVideoContext LIZJ() {
        return (ShortVideoContext) this.k.getValue(this, l[5]);
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
        C690170QvU.LJ(this, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 366));
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        return new C687410Qr2(this.a, this.b, this.c, this.d, new TabItemListener() { // from class: com.ss.android.ugc.aweme.servicimpl.QuickShootBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                return false;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                boolean z;
                FeatureConfig featureConfig;
                PageCamera pageCamera;
                FeatureCamera feature;
                UIAdjust uiAdjust;
                InterfaceC690730QwO interfaceC690730QwO;
                InterfaceC685820QoT interfaceC685820QoTHj1;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                Object objLJII = this.LIZ.e.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690940Qwj.class);
                if (interfaceC690940Qwj != null) {
                    interfaceC690940Qwj.VZ("record");
                }
                C690170QvU.LJ(this.LIZ, InterfaceC692890Qzs.class, AFLambdaS371S0000000_16.get$arr$(153));
                this.LIZ.LIZJ().x2 = 15;
                QuickShootBottomTabModule quickShootBottomTabModule = this.LIZ;
                C690170QvU.LJ(quickShootBottomTabModule, InterfaceC685240QnX.class, new ALambdaS900S0100000_16(quickShootBottomTabModule, 365));
                C690170QvU.LJ(this.LIZ, InterfaceC685810QoS.class, AFLambdaS371S0000000_16.get$arr$(154));
                QuickShootBottomTabModule quickShootBottomTabModule2 = this.LIZ;
                C680160QfL c680160QfL = quickShootBottomTabModule2.g;
                KProperty<?>[] kPropertyArr = QuickShootBottomTabModule.l;
                InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) c680160QfL.getValue(quickShootBottomTabModule2, kPropertyArr[1]);
                if (interfaceC684500QmL != null) {
                    interfaceC684500QmL.Yj0(true);
                }
                QuickShootBottomTabModule quickShootBottomTabModule3 = this.LIZ;
                InterfaceC690730QwO interfaceC690730QwO2 = (InterfaceC690730QwO) quickShootBottomTabModule3.h.getValue(quickShootBottomTabModule3, kPropertyArr[2]);
                QuickShootBottomTabModule quickShootBottomTabModule4 = this.LIZ;
                interfaceC690730QwO2.Lg();
                interfaceC690730QwO2.Ve(false);
                interfaceC690730QwO2.R7(1001, false);
                interfaceC690730QwO2.s9(true);
                Creation creation = quickShootBottomTabModule4.LIZJ().U6;
                if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (uiAdjust = feature.getUiAdjust()) != null && Intrinsics.areEqual(uiAdjust.getForbidSchemeIcon(), Boolean.TRUE) && (interfaceC690730QwO = (InterfaceC690730QwO) quickShootBottomTabModule4.h.getValue(quickShootBottomTabModule4, kPropertyArr[2])) != null && (interfaceC685820QoTHj1 = interfaceC690730QwO.Hj1()) != null) {
                    interfaceC685820QoTHj1.B7();
                }
                QuickShootBottomTabModule quickShootBottomTabModule5 = this.LIZ;
                C0R1H c0r1h = (C0R1H) quickShootBottomTabModule5.j.getValue(quickShootBottomTabModule5, kPropertyArr[4]);
                QuickShootBottomTabModule quickShootBottomTabModule6 = this.LIZ;
                c0r1h.O31(((C0R1H) quickShootBottomTabModule6.j.getValue(quickShootBottomTabModule6, kPropertyArr[4])).JQ());
                QuickShootBottomTabModule quickShootBottomTabModule7 = this.LIZ;
                String str = model.LIZIZ;
                ShortVideoContext shortVideoContextLIZJ = quickShootBottomTabModule7.LIZJ();
                boolean z2 = extraInfo.LIZ;
                if (!Intrinsics.areEqual(C739390Ssg.LIZJ(TabConfig.RECORD_QUICK.getTagResId()), str) && !Intrinsics.areEqual(C739390Ssg.LIZJ(TabConfig.RECORD_COMPLEX_QUICK.getTagResId()), str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && !shortVideoContextLIZJ.LJLLLL()) {
                    C0R57 c0r57 = new C0R57(true);
                    c0r57.LIZJ = z2;
                    c0r57.LIZIZ = 2;
                    ((InterfaceC686230Qp8) quickShootBottomTabModule7.i.getValue(quickShootBottomTabModule7, kPropertyArr[3])).LLZZZIL(c0r57);
                }
                C0RXV.LJIIJ(15);
                C690170QvU.LJ(this.LIZ, InterfaceC685160QnP.class, AFLambdaS371S0000000_16.get$arr$(155));
                C690170QvU.LJ(this.LIZ, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(156));
                C690170QvU.LJ(this.LIZ, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(157));
                if (C2268221DjV.LIZ().LJLIIIL().LJFF(this.LIZ.LIZJ())) {
                    QuickShootBottomTabModule quickShootBottomTabModule8 = this.LIZ;
                    ((InterfaceC686230Qp8) quickShootBottomTabModule8.i.getValue(quickShootBottomTabModule8, kPropertyArr[3])).n7(false);
                }
                QuickShootBottomTabModule quickShootBottomTabModule9 = this.LIZ;
                ((C0R1H) quickShootBottomTabModule9.j.getValue(quickShootBottomTabModule9, kPropertyArr[4])).l0().getCameraController().LLJJL(CameraRecordMode.QUICK_SHOOT);
                return true;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickShootBottomTabModule.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(QuickShootBottomTabModule.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(QuickShootBottomTabModule.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(QuickShootBottomTabModule.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(QuickShootBottomTabModule.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(QuickShootBottomTabModule.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public QuickShootBottomTabModule(String text, String tag, String shootMode, boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(shootMode, "shootMode");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = text;
        this.b = tag;
        this.c = shootMode;
        this.d = z;
        this.e = diContainer;
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC684500QmL.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC686230Qp8.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.k = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }
}
