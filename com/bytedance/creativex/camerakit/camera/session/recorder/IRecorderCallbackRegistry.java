package com.bytedance.creativex.camerakit.camera.session.recorder;

import X.C1764600vuZ;
import X.C704220Rd3;
import X.InterfaceC1763540vsr;
import X.InterfaceC1764440vuJ;
import X.InterfaceC1767010vyS;
import X.InterfaceC688790QtG;
import X.InterfaceC694090R4i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public interface IRecorderCallbackRegistry {
    void LIZ(InterfaceC1764440vuJ interfaceC1764440vuJ);

    void LIZIZ();

    void LIZJ();

    void LIZLLL(C1764600vuZ c1764600vuZ);

    void LJ(InterfaceC1763540vsr interfaceC1763540vsr);

    void LJFF(C704220Rd3 c704220Rd3);

    void LJI();

    void LJII(InterfaceC688790QtG interfaceC688790QtG);

    void LJIIIIZZ(InterfaceC688790QtG interfaceC688790QtG);

    void LJIIIZ(InterfaceC694090R4i interfaceC694090R4i);

    void LJIIJ(Function1<? super Integer, Unit> function1);

    void addOnProgressUpdateCallback(Function1<? super Long, Unit> function1);

    int getFPS();

    void registerExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> function3);

    void removeOnProgressUpdateCallback(Function1<? super Long, Unit> function1);

    void setControllerCallback(InterfaceC1767010vyS interfaceC1767010vyS);

    void unRegisterExternalOnInfoCallback(Function3<? super Integer, ? super Integer, ? super String, Unit> function3);
}
