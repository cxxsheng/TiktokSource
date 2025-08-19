package com.ss.android.ugc.aweme.teen.ui;

import X.AbstractC687310Qqs;
import X.AbstractC707570RiS;
import X.C0R03;
import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C739390Ssg;
import X.InterfaceC680210QfQ;
import X.InterfaceC684500QmL;
import X.InterfaceC687330Qqu;
import X.InterfaceC687550QrG;
import X.InterfaceC688210QsK;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import android.content.res.Resources;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TeenSmartScanBottomTab implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final boolean b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() throws Resources.NotFoundException {
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = l;
        String string = ((ContextThemeWrapper) c680150QfK.getValue(this, kPropertyArr[0])).getResources().getString(R.string.__res_0x7f11744c);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = ((ContextThemeWrapper) this.c.getValue(this, kPropertyArr[0])).getResources().getString(R.string.__res_0x7f11744d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new C687410Qr2(string, string2, "recognize", this.b, new TabItemListener() { // from class: com.ss.android.ugc.aweme.teen.ui.TeenSmartScanBottomTab$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                TeenSmartScanBottomTab teenSmartScanBottomTab = this.LIZ;
                C680150QfK c680150QfK2 = teenSmartScanBottomTab.g;
                KProperty<?>[] kPropertyArr2 = TeenSmartScanBottomTab.l;
                ((InterfaceC690730QwO) c680150QfK2.getValue(teenSmartScanBottomTab, kPropertyArr2[4])).Qb(true);
                TeenSmartScanBottomTab teenSmartScanBottomTab2 = this.LIZ;
                if (((ShortVideoContext) teenSmartScanBottomTab2.d.getValue(teenSmartScanBottomTab2, kPropertyArr2[1])).b.u != null) {
                    TeenSmartScanBottomTab teenSmartScanBottomTab3 = this.LIZ;
                    ((InterfaceC688630Qt0) teenSmartScanBottomTab3.i.getValue(teenSmartScanBottomTab3, kPropertyArr2[6])).Dg();
                }
                TeenSmartScanBottomTab teenSmartScanBottomTab4 = this.LIZ;
                InterfaceC688210QsK interfaceC688210QsK = (InterfaceC688210QsK) teenSmartScanBottomTab4.e.getValue(teenSmartScanBottomTab4, kPropertyArr2[2]);
                if (interfaceC688210QsK != null) {
                    interfaceC688210QsK.hide();
                }
                TeenSmartScanBottomTab teenSmartScanBottomTab5 = this.LIZ;
                ((C0R03) teenSmartScanBottomTab5.j.getValue(teenSmartScanBottomTab5, kPropertyArr2[7])).Im0(7);
                return false;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                TeenSmartScanBottomTab teenSmartScanBottomTab = this.LIZ;
                C680150QfK c680150QfK2 = teenSmartScanBottomTab.f;
                KProperty<?>[] kPropertyArr2 = TeenSmartScanBottomTab.l;
                ((InterfaceC684500QmL) c680150QfK2.getValue(teenSmartScanBottomTab, kPropertyArr2[3])).Yj0(false);
                TeenSmartScanBottomTab teenSmartScanBottomTab2 = this.LIZ;
                ((InterfaceC690730QwO) teenSmartScanBottomTab2.g.getValue(teenSmartScanBottomTab2, kPropertyArr2[4])).Qb(false);
                TeenSmartScanBottomTab teenSmartScanBottomTab3 = this.LIZ;
                if (((ShortVideoContext) teenSmartScanBottomTab3.d.getValue(teenSmartScanBottomTab3, kPropertyArr2[1])).b.u != null) {
                    TeenSmartScanBottomTab teenSmartScanBottomTab4 = this.LIZ;
                    ((InterfaceC688630Qt0) teenSmartScanBottomTab4.i.getValue(teenSmartScanBottomTab4, kPropertyArr2[6])).Ue();
                }
                TeenSmartScanBottomTab teenSmartScanBottomTab5 = this.LIZ;
                InterfaceC688210QsK interfaceC688210QsK = (InterfaceC688210QsK) teenSmartScanBottomTab5.e.getValue(teenSmartScanBottomTab5, kPropertyArr2[2]);
                if (interfaceC688210QsK != null) {
                    interfaceC688210QsK.show();
                }
                TeenSmartScanBottomTab teenSmartScanBottomTab6 = this.LIZ;
                ((C0R1H) teenSmartScanBottomTab6.h.getValue(teenSmartScanBottomTab6, kPropertyArr2[5])).clearZoom();
                TeenSmartScanBottomTab teenSmartScanBottomTab7 = this.LIZ;
                ((C0R03) teenSmartScanBottomTab7.j.getValue(teenSmartScanBottomTab7, kPropertyArr2[7])).Nv0(7, (AbstractC707570RiS) this.LIZ.k.getValue());
                return false;
            }
        });
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "mTeenSmartScanApi", "getMTeenSmartScanApi()Lcom/ss/android/ugc/aweme/teen/smartscan/TeenSmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "mRecordUIApiComponent", "getMRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "stickeRootApi", "getStickeRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(TeenSmartScanBottomTab.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl8);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public TeenSmartScanBottomTab(ObjectContainer diContainer, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = z;
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC688210QsK.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC688630Qt0.class);
        this.j = C680170QfM.LIZ(diContainer, C0R03.class);
        C739390Ssg.LIZJ(R.string.__res_0x7f11744d);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(745));
    }
}
