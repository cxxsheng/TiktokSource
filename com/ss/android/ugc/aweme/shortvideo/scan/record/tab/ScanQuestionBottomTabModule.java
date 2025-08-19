package com.ss.android.ugc.aweme.shortvideo.scan.record.tab;

import X.AbstractC687310Qqs;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.InterfaceC680210QfQ;
import X.InterfaceC683510Qkk;
import X.InterfaceC684040Qlb;
import X.InterfaceC684210Qls;
import X.InterfaceC687330Qqu;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.scan.utils.ScanPitayaUitls;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import defpackage.ScanUiTagToolStyleExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanQuestionBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final String a;
    public final String b;
    public final boolean c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680160QfL g;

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
        return new C687410Qr2(this.a, this.b, "", this.c, new TabItemListener() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.record.tab.ScanQuestionBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ScanQuestionBottomTabModule scanQuestionBottomTabModule = this.LIZ;
                C680160QfL c680160QfL = scanQuestionBottomTabModule.e;
                KProperty<?>[] kPropertyArr = ScanQuestionBottomTabModule.h;
                InterfaceC683510Qkk interfaceC683510Qkk = (InterfaceC683510Qkk) c680160QfL.getValue(scanQuestionBottomTabModule, kPropertyArr[0]);
                if (interfaceC683510Qkk != null) {
                    interfaceC683510Qkk.f81(false);
                }
                if (!ScanUiTagToolStyleExp.LIZIZ) {
                    ScanQuestionBottomTabModule scanQuestionBottomTabModule2 = this.LIZ;
                    InterfaceC684210Qls interfaceC684210Qls = (InterfaceC684210Qls) scanQuestionBottomTabModule2.f.getValue(scanQuestionBottomTabModule2, kPropertyArr[1]);
                    if (interfaceC684210Qls != null) {
                        interfaceC684210Qls.df(false);
                    }
                }
                ScanQuestionBottomTabModule scanQuestionBottomTabModule3 = this.LIZ;
                InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) scanQuestionBottomTabModule3.g.getValue(scanQuestionBottomTabModule3, kPropertyArr[2]);
                if (interfaceC684040Qlb != null) {
                    interfaceC684040Qlb.Ia();
                }
                return true;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ScanQuestionBottomTabModule scanQuestionBottomTabModule = this.LIZ;
                C680160QfL c680160QfL = scanQuestionBottomTabModule.e;
                KProperty<?>[] kPropertyArr = ScanQuestionBottomTabModule.h;
                InterfaceC683510Qkk interfaceC683510Qkk = (InterfaceC683510Qkk) c680160QfL.getValue(scanQuestionBottomTabModule, kPropertyArr[0]);
                if (interfaceC683510Qkk != null) {
                    interfaceC683510Qkk.f81(true);
                }
                if (!ScanUiTagToolStyleExp.LIZIZ) {
                    ScanQuestionBottomTabModule scanQuestionBottomTabModule2 = this.LIZ;
                    InterfaceC684210Qls interfaceC684210Qls = (InterfaceC684210Qls) scanQuestionBottomTabModule2.f.getValue(scanQuestionBottomTabModule2, kPropertyArr[1]);
                    if (interfaceC684210Qls != null) {
                        interfaceC684210Qls.df(true);
                    }
                }
                ScanQuestionBottomTabModule scanQuestionBottomTabModule3 = this.LIZ;
                InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) scanQuestionBottomTabModule3.g.getValue(scanQuestionBottomTabModule3, kPropertyArr[2]);
                if (interfaceC684040Qlb != null) {
                    interfaceC684040Qlb.cb();
                }
                ScanPitayaUitls.LIZ("image_search_orientation_detect");
                return true;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanQuestionBottomTabModule.class, "scanNetLineApiComponent", "getScanNetLineApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanNetLineApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanQuestionBottomTabModule.class, "scanFlashLightApiComponent", "getScanFlashLightApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanFlashLightApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanQuestionBottomTabModule.class, "scanOrientationApiComponent", "getScanOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public ScanQuestionBottomTabModule(boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = "答疑";
        this.b = "question";
        this.c = z;
        this.d = diContainer;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC683510Qkk.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684210Qls.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
    }
}
