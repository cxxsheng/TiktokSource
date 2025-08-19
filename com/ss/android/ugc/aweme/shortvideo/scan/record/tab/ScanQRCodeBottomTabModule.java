package com.ss.android.ugc.aweme.shortvideo.scan.record.tab;

import X.AbstractC687310Qqs;
import X.AbstractC698790RMk;
import X.C0R17;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C698880RMt;
import X.C698900RMv;
import X.InterfaceC680210QfQ;
import X.InterfaceC684270Qly;
import X.InterfaceC684310Qm2;
import X.InterfaceC684420QmD;
import X.InterfaceC684570QmS;
import X.InterfaceC687330Qqu;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanShootComponent;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import defpackage.ScanUiHintStyleExp;
import defpackage.ScanUiTagToolStyleExp;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanQRCodeBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final String a;
    public final String b;
    public final boolean c;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680160QfL j;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        return new C687410Qr2(this.a, this.b, "", this.c, new TabItemListener() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.tab.ScanQRCodeBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                if (!ScanUiTagToolStyleExp.LIZIZ) {
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule = this.LIZ;
                    C680160QfL c680160QfL = scanQRCodeBottomTabModule.h;
                    KProperty<?>[] kPropertyArr = ScanQRCodeBottomTabModule.k;
                    InterfaceC684310Qm2 interfaceC684310Qm2 = (InterfaceC684310Qm2) c680160QfL.getValue(scanQRCodeBottomTabModule, kPropertyArr[3]);
                    if (interfaceC684310Qm2 != null) {
                        interfaceC684310Qm2.ff0(false);
                    }
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule2 = this.LIZ;
                    InterfaceC684310Qm2 interfaceC684310Qm22 = (InterfaceC684310Qm2) scanQRCodeBottomTabModule2.h.getValue(scanQRCodeBottomTabModule2, kPropertyArr[3]);
                    if (interfaceC684310Qm22 != null) {
                        interfaceC684310Qm22.df(false);
                    }
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule3 = this.LIZ;
                    InterfaceC684270Qly interfaceC684270Qly = (InterfaceC684270Qly) scanQRCodeBottomTabModule3.i.getValue(scanQRCodeBottomTabModule3, kPropertyArr[4]);
                    if (interfaceC684270Qly != null) {
                        interfaceC684270Qly.fB(false);
                    }
                }
                if (!ScanUiHintStyleExp.LIZIZ) {
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule4 = this.LIZ;
                    InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) scanQRCodeBottomTabModule4.j.getValue(scanQRCodeBottomTabModule4, ScanQRCodeBottomTabModule.k[5]);
                    if (interfaceC684570QmS != null) {
                        interfaceC684570QmS.showScene(false);
                    }
                }
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule5 = this.LIZ;
                C680160QfL c680160QfL2 = scanQRCodeBottomTabModule5.g;
                KProperty<?>[] kPropertyArr2 = ScanQRCodeBottomTabModule.k;
                ScanShootComponent scanShootComponent = (ScanShootComponent) c680160QfL2.getValue(scanQRCodeBottomTabModule5, kPropertyArr2[2]);
                if (scanShootComponent != null) {
                    ((Scene) scanShootComponent.i.getValue()).requireViewById(R.id.wva).setVisibility(0);
                }
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule6 = this.LIZ;
                ((InterfaceC684420QmD) scanQRCodeBottomTabModule6.f.getValue(scanQRCodeBottomTabModule6, kPropertyArr2[1])).Jc1();
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule7 = this.LIZ;
                ((C0R17) scanQRCodeBottomTabModule7.e.getValue(scanQRCodeBottomTabModule7, kPropertyArr2[0])).Nh("ScanQRCodeBottomTabModule");
                return true;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                if (!ScanUiTagToolStyleExp.LIZIZ) {
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule = this.LIZ;
                    C680160QfL c680160QfL = scanQRCodeBottomTabModule.h;
                    KProperty<?>[] kPropertyArr = ScanQRCodeBottomTabModule.k;
                    InterfaceC684310Qm2 interfaceC684310Qm2 = (InterfaceC684310Qm2) c680160QfL.getValue(scanQRCodeBottomTabModule, kPropertyArr[3]);
                    if (interfaceC684310Qm2 != null) {
                        interfaceC684310Qm2.ff0(true);
                    }
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule2 = this.LIZ;
                    InterfaceC684270Qly interfaceC684270Qly = (InterfaceC684270Qly) scanQRCodeBottomTabModule2.i.getValue(scanQRCodeBottomTabModule2, kPropertyArr[4]);
                    if (interfaceC684270Qly != null) {
                        interfaceC684270Qly.fB(true);
                    }
                }
                if (!ScanUiHintStyleExp.LIZIZ) {
                    ScanQRCodeBottomTabModule scanQRCodeBottomTabModule3 = this.LIZ;
                    InterfaceC684570QmS interfaceC684570QmS = (InterfaceC684570QmS) scanQRCodeBottomTabModule3.j.getValue(scanQRCodeBottomTabModule3, ScanQRCodeBottomTabModule.k[5]);
                    if (interfaceC684570QmS != null) {
                        interfaceC684570QmS.showScene(true);
                    }
                }
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule4 = this.LIZ;
                C680160QfL c680160QfL2 = scanQRCodeBottomTabModule4.g;
                KProperty<?>[] kPropertyArr2 = ScanQRCodeBottomTabModule.k;
                ScanShootComponent scanShootComponent = (ScanShootComponent) c680160QfL2.getValue(scanQRCodeBottomTabModule4, kPropertyArr2[2]);
                if (scanShootComponent != null) {
                    ((Scene) scanShootComponent.i.getValue()).requireViewById(R.id.wva).setVisibility(8);
                }
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule5 = this.LIZ;
                ((InterfaceC684420QmD) scanQRCodeBottomTabModule5.f.getValue(scanQRCodeBottomTabModule5, kPropertyArr2[1])).kN();
                ScanQRCodeBottomTabModule scanQRCodeBottomTabModule6 = this.LIZ;
                C0R17 c0r17 = (C0R17) scanQRCodeBottomTabModule6.e.getValue(scanQRCodeBottomTabModule6, kPropertyArr2[0]);
                ArrayList<AbstractC698790RMk> arrayList = new ArrayList<>();
                arrayList.add(C698880RMt.LIZLLL);
                arrayList.add(C698900RMv.LIZLLL);
                c0r17.cd0("ScanQRCodeBottomTabModule", arrayList);
                return true;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanQRCodeAnimComponent", "getScanQRCodeAnimComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/qrcode/ScanQRCodeAnimLineApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanShootComponent", "getScanShootComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanShootComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanDarkFlashLightApiComponent", "getScanDarkFlashLightApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanDarkFlashLightApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanToolsApiComponent", "getScanToolsApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tools/ScanToolsApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ScanQRCodeBottomTabModule.class, "scanBottomHintApi", "getScanBottomHintApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanBottomHintApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public ScanQRCodeBottomTabModule(boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = "扫一扫";
        this.b = "qr_code";
        this.c = z;
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, C0R17.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684420QmD.class);
        this.g = C680170QfM.LIZIZ(diContainer, ScanShootComponent.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC684310Qm2.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC684270Qly.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC684570QmS.class);
    }
}
