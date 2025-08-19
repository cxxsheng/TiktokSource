package com.ss.android.ugc.aweme.interactsticker.videoqa;

import X.AbstractC2274651Dts;
import X.C1382280lxv;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C742800SyB;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC683730Ql6;
import X.InterfaceC684500QmL;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC692890Qzs;
import X.InterfaceC742970SyS;
import Y.AObjectS287S0100000_17;
import Y.AObjectS351S0200000_17;
import android.content.res.Resources;
import android.view.KeyEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class RecordVideoQAStickerComponent extends LogicComponent<InterfaceC683730Ql6> implements InterfaceC683730Ql6, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final RecordVideoQAStickerComponent c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Lazy g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC683730Ql6
    public final void LJJJIL() {
        s0().LLJLIL();
    }

    @Override // X.InterfaceC683730Ql6
    public final void S9() {
        s0().S9();
    }

    public final RecordVideoQAStickerScene s0() {
        return (RecordVideoQAStickerScene) this.g.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordVideoQAStickerComponent.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordVideoQAStickerComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordVideoQAStickerComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.von, s0(), "RecordCommentStickerScene");
        if (this.b.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC692890Qzs.class, new ALambdaS901S0100000_17(this, 85));
        }
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = h;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).rw().observe(this, new AObjectS287S0100000_17(this, 13));
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) this.e.getValue(this, kPropertyArr[1]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(this, new AObjectS351S0200000_17(this, interfaceC689590QuY, 2));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.f.getValue(this, kPropertyArr[2]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().observe(this, new AObjectS351S0200000_17(this, interfaceC687510QrC, 3));
        }
    }

    @Override // X.InterfaceC683730Ql6
    public final void LIZ(boolean z) {
        InterfaceC742970SyS interfaceC742970SyS;
        if (!z) {
            C742800SyB c742800SyB = s0().j;
            if (c742800SyB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInteractView");
                c742800SyB = null;
            }
            KeyEvent.Callback drawView = c742800SyB.getDrawView();
            if (!(drawView instanceof InterfaceC742970SyS) || (interfaceC742970SyS = (InterfaceC742970SyS) drawView) == null || !interfaceC742970SyS.LIZ()) {
                C1382280lxv.LIZIZ(this.a, "RecordCommentStickerScene");
                return;
            }
        }
        QuestionInfoModel questionInfoModel = s0().getShortVideoContext().f12359t;
        if (questionInfoModel != null && questionInfoModel.getDeleted()) {
            return;
        }
        C1382280lxv.LJ(this.a, "RecordCommentStickerScene");
    }

    public RecordVideoQAStickerComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, NitaOptAB.OPEN_ALL));
    }
}
