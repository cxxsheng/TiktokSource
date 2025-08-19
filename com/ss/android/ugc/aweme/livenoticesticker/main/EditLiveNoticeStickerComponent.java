package com.ss.android.ugc.aweme.livenoticesticker.main;

import X.AbstractC2274651Dts;
import X.C0RBV;
import X.C0RG2;
import X.C1373670lk2;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C742870SyI;
import X.HandlerC285110Azi;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.RunnableC708870RkY;
import Y.AObjectS350S0200000_16;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIScene;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class EditLiveNoticeStickerComponent extends UIStateComponent<C0RBV, EditLiveNoticeStickerState, Unit> implements C0RBV, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final Lazy d;
    public final EditLiveNoticeStickerComponent e;
    public final Function0<Unit> f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;

    @Override // X.C0RBV
    public final MutableLiveData NE0() {
        return this.j;
    }

    @Override // X.C0RBV
    public final MutableLiveData SU() {
        return this.k;
    }

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.f;
    }

    @Override // X.C0RBV
    public final void LJJIJLIJ() {
        this.k.setValue(Boolean.TRUE);
    }

    @Override // X.C0RBV
    public final void eL() {
        this.j.setValue(Boolean.TRUE);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<EditLiveNoticeStickerState> getDefaultStates() {
        return AFLambdaS314S0000000_16.get$arr$(237);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditLiveNoticeStickerComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditLiveNoticeStickerComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditLiveNoticeStickerComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        attachStateAndAction((UIScene) this.d.getValue());
        if (!this.b.isAdded((Scene) this.d.getValue())) {
            this.b.add(this.c, (Scene) this.d.getValue(), "EditCountDownStickerScene");
        }
        C680160QfL c680160QfL = this.g;
        KProperty<?>[] kPropertyArr = l;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(this, new AObjectS350S0200000_16(interfaceC689590QuY, this, 12));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.h.getValue(this, kPropertyArr[1]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().observe(this, new AObjectS350S0200000_16(interfaceC687510QrC, this, 13));
        }
        if (Intrinsics.areEqual("live_page", ((ShortVideoContext) this.i.getValue(this, kPropertyArr[2])).getEditReportModel().getShootEnterFrom())) {
            C0RG2 c0rg2 = (C0RG2) this.d.getValue();
            c0rg2.getClass();
            HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(c0rg2);
            QmiHandler.setName2(handlerC285110Azi, "EditLiveNoticeStickerScene_showEditLiveNoticeLayout");
            handlerC285110Azi.postDelayed(new RunnableC708870RkY(c0rg2), 300L);
        }
    }

    @Override // X.C0RBV
    public final void Lf(boolean z) {
        C0RG2 c0rg2 = (C0RG2) this.d.getValue();
        C742870SyI c742870SyI = c0rg2.LLJJJ().f;
        if (c742870SyI != null) {
            c742870SyI.LJ(false);
        }
        if (z) {
            C742870SyI c742870SyI2 = c0rg2.LLJJJ().f;
            if (c742870SyI2 != null) {
                C1373670lk2.LJI(c742870SyI2);
                return;
            }
            return;
        }
        C742870SyI c742870SyI3 = c0rg2.LLJJJ().f;
        if (c742870SyI3 == null) {
            return;
        }
        C1373670lk2.LIZIZ(c742870SyI3);
    }

    public EditLiveNoticeStickerComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.vok;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 323));
        this.e = this;
        this.f = AFLambdaS314S0000000_16.get$arr$(238);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
    }
}
