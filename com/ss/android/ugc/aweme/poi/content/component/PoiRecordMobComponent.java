package com.ss.android.ugc.aweme.poi.content.component;

import X.C0R1H;
import X.C0R66;
import X.C510820Jtt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C688270QsQ;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681980QiH;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC689590QuY;
import Y.AObjectS286S0100000_16;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class PoiRecordMobComponent extends LogicComponent<InterfaceC681980QiH> implements InterfaceC681980QiH, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680150QfK g;
    public long h;
    public boolean i;
    public boolean j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC681980QiH
    public final boolean YD() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC681980QiH
    public final void ci1() {
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS485S0200000_12(this, (PoiRecordMobComponent) null, (Map<String, String>) 253));
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.e.getValue(this, k[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZLLL(getActivity(), C688270QsQ.LIZ);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PoiRecordMobComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PoiRecordMobComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PoiRecordMobComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PoiRecordMobComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PoiRecordMobComponent.class, "callbackRegisterApi", "getCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PoiRecordMobComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl6);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataAR0;
        super.onCreate();
        LifecycleOwner lifecycleOwnerLJIIIIZZ = C0R66.LJIIIIZZ(this.a, getActivity());
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = k;
        ((C0R1H) c680150QfK.getValue(this, kPropertyArr[2])).PY0().observe(lifecycleOwnerLJIIIIZZ, new C510820Jtt(new ALambdaS900S0100000_16(this, 338)));
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.b.getValue(this, kPropertyArr[0]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(lifecycleOwnerLJIIIIZZ, new AObjectS286S0100000_16(this, 124));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.c.getValue(this, kPropertyArr[1]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().observe(lifecycleOwnerLJIIIIZZ, new AObjectS286S0100000_16(this, 125));
        }
        InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.f.getValue(this, kPropertyArr[4]);
        if (interfaceC688550Qss != null && (mutableLiveDataAR0 = interfaceC688550Qss.aR0()) != null) {
            mutableLiveDataAR0.observe(this, new C510820Jtt(AFLambdaS365S0000000_12.get$arr$(592)));
        }
    }

    @Override // X.InterfaceC681980QiH
    public final void OU(boolean z) {
        this.j = z;
    }

    public PoiRecordMobComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.g = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
    }
}
