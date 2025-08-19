package com.ss.android.ugc.aweme.shortvideo.shootmode;

import X.C686130Qoy;
import X.InterfaceC687120QqZ;
import X.InterfaceC687510QrC;
import X.InterfaceC687590QrK;
import X.InterfaceC687600QrL;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public /* synthetic */ class NewBottomTabComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function2<InterfaceC687120QqZ, Integer, Unit> {
    public NewBottomTabComponent$sceneActions$1$1(Object obj) {
        super(2, obj, NewBottomTabComponent.class, "switchTab", "switchTab(Lcom/ss/android/ugc/aweme/shortvideo/shootmode/IShootModeUIConfig;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC687120QqZ interfaceC687120QqZ, Integer num) {
        invoke(interfaceC687120QqZ, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(InterfaceC687120QqZ p0, int i) {
        CameraShootMode cameraShootModeD2;
        InterfaceC687600QrL interfaceC687600QrL;
        Intrinsics.checkNotNullParameter(p0, "p0");
        NewBottomTabComponent newBottomTabComponent = (NewBottomTabComponent) this.receiver;
        newBottomTabComponent.getClass();
        int i2 = C686130Qoy.LIZ[p0.LIZIZ().ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || (interfaceC687600QrL = (InterfaceC687600QrL) newBottomTabComponent.g.getValue(newBottomTabComponent, NewBottomTabComponent.n[3])) == null || (cameraShootModeD2 = interfaceC687600QrL.d2()) == null) {
                cameraShootModeD2 = p0.LIZIZ();
            }
        } else if (p0.LIZJ()) {
            cameraShootModeD2 = CameraShootMode.SHOOT_MODE_SNAP;
        } else {
            cameraShootModeD2 = ((InterfaceC687590QrK) newBottomTabComponent.f.getValue(newBottomTabComponent, NewBottomTabComponent.n[2])).d2();
        }
        ((InterfaceC687510QrC) newBottomTabComponent.h.getValue(newBottomTabComponent, NewBottomTabComponent.n[4])).pG(i, cameraShootModeD2, false);
        ChangeTabMobKt.LIZ(newBottomTabComponent.c, newBottomTabComponent.getShortVideoContext(), newBottomTabComponent.k.getLabel(), p0.LIZIZ().getLabel(), i, false);
        newBottomTabComponent.k = p0.LIZIZ();
    }
}
