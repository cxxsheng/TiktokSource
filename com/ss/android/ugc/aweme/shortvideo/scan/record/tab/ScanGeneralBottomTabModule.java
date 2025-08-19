package com.ss.android.ugc.aweme.shortvideo.scan.record.tab;

import X.AbstractC687310Qqs;
import X.AbstractC698790RMk;
import X.C0R17;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C698890RMu;
import X.InterfaceC680210QfQ;
import X.InterfaceC684270Qly;
import X.InterfaceC684440QmF;
import X.InterfaceC684450QmG;
import X.InterfaceC684460QmH;
import X.InterfaceC684470QmI;
import X.InterfaceC687330Qqu;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanGeneralBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final String a;
    public final String b;
    public final boolean c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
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

    public final InterfaceC684440QmF LIZJ() {
        return (InterfaceC684440QmF) this.g.getValue(this, k[2]);
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        return new C687410Qr2(this.a, this.b, "", this.c, new TabItemListener() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.tab.ScanGeneralBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ScanGeneralBottomTabModule scanGeneralBottomTabModule = this.LIZ;
                C680160QfL c680160QfL = scanGeneralBottomTabModule.e;
                KProperty<?>[] kPropertyArr = ScanGeneralBottomTabModule.k;
                InterfaceC684450QmG interfaceC684450QmG = (InterfaceC684450QmG) c680160QfL.getValue(scanGeneralBottomTabModule, kPropertyArr[0]);
                if (interfaceC684450QmG != null) {
                    interfaceC684450QmG.rf(false);
                }
                ScanGeneralBottomTabModule scanGeneralBottomTabModule2 = this.LIZ;
                ((C0R17) scanGeneralBottomTabModule2.f.getValue(scanGeneralBottomTabModule2, kPropertyArr[1])).Nh("ScanGeneralBottomTabModule");
                ScanGeneralBottomTabModule scanGeneralBottomTabModule3 = this.LIZ;
                InterfaceC684470QmI interfaceC684470QmI = (InterfaceC684470QmI) scanGeneralBottomTabModule3.i.getValue(scanGeneralBottomTabModule3, kPropertyArr[4]);
                if (interfaceC684470QmI != null) {
                    interfaceC684470QmI.rf(false);
                }
                this.LIZ.LIZJ().Fa0(false);
                this.LIZ.LIZJ().u70(false);
                ScanGeneralBottomTabModule scanGeneralBottomTabModule4 = this.LIZ;
                InterfaceC684270Qly interfaceC684270Qly = (InterfaceC684270Qly) scanGeneralBottomTabModule4.h.getValue(scanGeneralBottomTabModule4, kPropertyArr[3]);
                if (interfaceC684270Qly != null) {
                    interfaceC684270Qly.w10(false);
                }
                ScanGeneralBottomTabModule scanGeneralBottomTabModule5 = this.LIZ;
                InterfaceC684460QmH interfaceC684460QmH = (InterfaceC684460QmH) scanGeneralBottomTabModule5.j.getValue(scanGeneralBottomTabModule5, kPropertyArr[5]);
                if (interfaceC684460QmH != null) {
                    interfaceC684460QmH.ls(false);
                }
                return true;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ScanGeneralBottomTabModule scanGeneralBottomTabModule = this.LIZ;
                C680160QfL c680160QfL = scanGeneralBottomTabModule.e;
                KProperty<?>[] kPropertyArr = ScanGeneralBottomTabModule.k;
                InterfaceC684450QmG interfaceC684450QmG = (InterfaceC684450QmG) c680160QfL.getValue(scanGeneralBottomTabModule, kPropertyArr[0]);
                if (interfaceC684450QmG != null) {
                    interfaceC684450QmG.rf(true);
                }
                ScanGeneralBottomTabModule scanGeneralBottomTabModule2 = this.LIZ;
                C0R17 c0r17 = (C0R17) scanGeneralBottomTabModule2.f.getValue(scanGeneralBottomTabModule2, kPropertyArr[1]);
                ArrayList<AbstractC698790RMk> arrayList = new ArrayList<>();
                arrayList.add(C698890RMu.LIZLLL);
                c0r17.cd0("ScanGeneralBottomTabModule", arrayList);
                this.LIZ.LIZJ().Fa0(true);
                this.LIZ.LIZJ().u70(true);
                ScanGeneralBottomTabModule scanGeneralBottomTabModule3 = this.LIZ;
                InterfaceC684270Qly interfaceC684270Qly = (InterfaceC684270Qly) scanGeneralBottomTabModule3.h.getValue(scanGeneralBottomTabModule3, kPropertyArr[3]);
                if (interfaceC684270Qly != null) {
                    interfaceC684270Qly.w10(true);
                }
                ScanGeneralBottomTabModule scanGeneralBottomTabModule4 = this.LIZ;
                InterfaceC684470QmI interfaceC684470QmI = (InterfaceC684470QmI) scanGeneralBottomTabModule4.i.getValue(scanGeneralBottomTabModule4, kPropertyArr[4]);
                if (interfaceC684470QmI != null) {
                    interfaceC684470QmI.rf(true);
                }
                return true;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanBEFViewApi", "getScanBEFViewApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanBEFViewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanCoreApiComponent", "getScanCoreApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanTitleApiComponent", "getScanTitleApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanTitleApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanToolsApi", "getScanToolsApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tools/ScanToolsApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanTagApiComponent", "getScanTagApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tag/ScanTagApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ScanGeneralBottomTabModule.class, "scanShootApi", "getScanShootApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/ScanShootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public ScanGeneralBottomTabModule(String text, boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = text;
        this.b = "scan";
        this.c = z;
        this.d = diContainer;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684450QmG.class);
        this.f = C680170QfM.LIZ(diContainer, C0R17.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684440QmF.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC684270Qly.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC684470QmI.class);
        this.j = C680170QfM.LIZIZ(diContainer, InterfaceC684460QmH.class);
    }
}
