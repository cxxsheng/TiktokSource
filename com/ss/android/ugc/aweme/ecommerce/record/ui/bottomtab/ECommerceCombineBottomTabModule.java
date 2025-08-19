package com.ss.android.ugc.aweme.ecommerce.record.ui.bottomtab;

import X.AbstractC687310Qqs;
import X.C08VT;
import X.C0R1H;
import X.C0R57;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684430QmE;
import X.C686190Qp4;
import X.C687410Qr2;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC686230Qp8;
import X.InterfaceC687330Qqu;
import X.InterfaceC687550QrG;
import X.InterfaceC690730QwO;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceCombineBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final ObjectContainer f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f9661m;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f;
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        return new C687410Qr2(this.a, this.b, this.c, this.e, new TabItemListener() { // from class: com.ss.android.ugc.aweme.ecommerce.record.ui.bottomtab.ECommerceCombineBottomTabModule$createBottomTabItem$1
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
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule = this.LIZ;
                C680150QfK c680150QfK = eCommerceCombineBottomTabModule.g;
                KProperty<?>[] kPropertyArr = ECommerceCombineBottomTabModule.n;
                ((C0R1H) c680150QfK.getValue(eCommerceCombineBottomTabModule, kPropertyArr[0])).NM0(0);
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule2 = this.LIZ;
                ((InterfaceC692890Qzs) eCommerceCombineBottomTabModule2.h.getValue(eCommerceCombineBottomTabModule2, kPropertyArr[1])).tw0(C684430QmE.class);
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule3 = this.LIZ;
                InterfaceC690940Qwj interfaceC690940Qwj = (InterfaceC690940Qwj) eCommerceCombineBottomTabModule3.i.getValue(eCommerceCombineBottomTabModule3, kPropertyArr[2]);
                if (interfaceC690940Qwj != null) {
                    interfaceC690940Qwj.VZ("record");
                }
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule4 = this.LIZ;
                ((InterfaceC684500QmL) eCommerceCombineBottomTabModule4.j.getValue(eCommerceCombineBottomTabModule4, kPropertyArr[3])).Yj0(true);
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule5 = this.LIZ;
                ((InterfaceC690730QwO) eCommerceCombineBottomTabModule5.k.getValue(eCommerceCombineBottomTabModule5, kPropertyArr[4])).Lg();
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule6 = this.LIZ;
                ((InterfaceC690730QwO) eCommerceCombineBottomTabModule6.k.getValue(eCommerceCombineBottomTabModule6, kPropertyArr[4])).R7(3, false);
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule7 = this.LIZ;
                ((InterfaceC690730QwO) eCommerceCombineBottomTabModule7.k.getValue(eCommerceCombineBottomTabModule7, kPropertyArr[4])).s9(true);
                boolean z = extraInfo.LIZ;
                ECommerceCombineBottomTabModule eCommerceCombineBottomTabModule8 = this.LIZ;
                C0R57 c0r57 = new C0R57(!eCommerceCombineBottomTabModule8.d);
                c0r57.LIZJ = z;
                c0r57.LIZIZ = 2;
                ((InterfaceC686230Qp8) eCommerceCombineBottomTabModule8.l.getValue(eCommerceCombineBottomTabModule8, kPropertyArr[5])).LLZZZIL(c0r57);
                return true;
            }
        });
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
        C680150QfK c680150QfK = this.l;
        KProperty<?>[] kPropertyArr = n;
        ((InterfaceC686230Qp8) c680150QfK.getValue(this, kPropertyArr[5])).R0().observe((ComponentActivity) this.f9661m.getValue(this, kPropertyArr[6]), new C08VT() { // from class: X.0Qja
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ((C686210Qp6) obj).LJI.toString();
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "beautyApiComponent", "getBeautyApiComponent()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ECommerceCombineBottomTabModule.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl7);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public ECommerceCombineBottomTabModule(String text, String tag, boolean z, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = text;
        this.b = tag;
        this.c = "video_60";
        this.d = true;
        this.e = z;
        this.f = diContainer;
        this.g = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690940Qwj.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC686230Qp8.class);
        this.f9661m = C680170QfM.LIZ(diContainer, FragmentActivity.class);
    }
}
