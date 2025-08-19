package com.ss.android.ugc.aweme.ml.api;

import X.AnonymousClass1397;
import X.C134E;
import X.C1868100ybV;
import X.C959780ayT;
import X.C962250b2S;
import X.InterfaceC200061139k;
import X.InterfaceC595170NFw;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;

/* loaded from: classes36.dex */
public interface SmartOHRService {
    C962250b2S LIZ();

    C962250b2S LIZJ(boolean z);

    void LIZLLL(InterfaceC200061139k interfaceC200061139k);

    C1868100ybV LJ();

    void LJFF(C134E c134e);

    void LJI(boolean z);

    void LJII(AnonymousClass1397 anonymousClass1397);

    void LJIIIIZZ(InterfaceC200061139k interfaceC200061139k);

    ConcurrentLinkedDeque<Pair<String, Pair<Float, Float>>> LJIIIZ();

    C959780ayT LJIIJ();

    InterfaceC595170NFw getRecentlyUsedHand();

    C962250b2S mostUsedHand(boolean z);
}
