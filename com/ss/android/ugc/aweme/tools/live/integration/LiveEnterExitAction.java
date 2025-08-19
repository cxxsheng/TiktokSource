package com.ss.android.ugc.aweme.tools.live.integration;

import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C690170QvU;
import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC681900Qi9;
import X.InterfaceC684500QmL;
import X.InterfaceC685160QnP;
import X.InterfaceC685800QoR;
import X.InterfaceC688630Qt0;
import X.InterfaceC688860QtN;
import X.InterfaceC688950QtW;
import X.InterfaceC689590QuY;
import X.InterfaceC690560Qw7;
import X.InterfaceC690730QwO;
import X.InterfaceC690860Qwb;
import X.InterfaceC690940Qwj;
import X.InterfaceC730710Seg;
import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.camera.CameraRecordMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS370S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class LiveEnterExitAction implements InterfaceC680210QfQ, InterfaceC681900Qi9 {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final InterfaceC681900Qi9 b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680160QfL i;
    public Effect j;
    public int k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveEnterExitAction.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LiveEnterExitAction.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LiveEnterExitAction.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LiveEnterExitAction.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LiveEnterExitAction.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(LiveEnterExitAction.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(LiveEnterExitAction.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC681900Qi9
    public final void LIZIZ() {
        Window window;
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.b;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZIZ();
        }
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1158));
        C690170QvU.LJ(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(480));
        C690170QvU.LJ(this, InterfaceC690860Qwb.class, AFLambdaS371S0000000_16.get$arr$(481));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC688860QtN.class, new ALambdaS370S0000000_16(16));
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[5]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.n7(true);
        }
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.i.getValue(this, kPropertyArr[6]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.eo(true);
        }
        if (this.k != -1 && (window = ((Activity) this.c.getValue(this, kPropertyArr[0])).getWindow()) != null) {
            window.setSoftInputMode(this.k);
        }
    }

    @Override // X.InterfaceC681900Qi9
    public final void LIZ() {
        int i;
        WindowManager.LayoutParams attributes;
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.b;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZ();
        }
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = l;
        Window window = ((Activity) c680150QfK.getValue(this, kPropertyArr[0])).getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            i = attributes.softInputMode;
        } else {
            i = -1;
        }
        this.k = i;
        Window window2 = ((Activity) this.c.getValue(this, kPropertyArr[0])).getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(48);
        }
        C690170QvU.LJ(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(475));
        ((InterfaceC684500QmL) this.d.getValue(this, kPropertyArr[1])).Yj0(false);
        if (((ShortVideoContext) this.g.getValue(this, kPropertyArr[4])).b.g.isEmpty()) {
            ((C0R1H) this.f.getValue(this, kPropertyArr[3])).NM0(0);
            C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1156));
            C690170QvU.LJ(this, InterfaceC690940Qwj.class, AFLambdaS371S0000000_16.get$arr$(476));
        }
        ((InterfaceC690730QwO) this.e.getValue(this, kPropertyArr[2])).s9(false);
        C690170QvU.LJ(this, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 1157));
        ((ShortVideoContext) this.g.getValue(this, kPropertyArr[4])).x2 = 5;
        C690170QvU.LJ(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(477));
        C690170QvU.LJ(this, InterfaceC730710Seg.class, AFLambdaS371S0000000_16.get$arr$(478));
        C690170QvU.LJ(this, InterfaceC685160QnP.class, AFLambdaS371S0000000_16.get$arr$(479));
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.h.getValue(this, kPropertyArr[5]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.n7(false);
        }
        InterfaceC685800QoR interfaceC685800QoR = (InterfaceC685800QoR) this.i.getValue(this, kPropertyArr[6]);
        if (interfaceC685800QoR != null) {
            interfaceC685800QoR.eo(false);
        }
        ((InterfaceC690560Qw7) this.f.getValue(this, kPropertyArr[3])).l0().getCameraController().LLJJL(CameraRecordMode.LIVE);
    }

    public LiveEnterExitAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = null;
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.k = -1;
    }
}
