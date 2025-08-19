package com.ss.android.ugc.aweme.homepage.touch;

import X.C0XGD;
import X.C1021510ca2;
import X.C853210XSi;
import X.C853640XTz;
import X.C964800b6Z;
import X.InterfaceC1022260cbF;
import X.InterfaceC565180LzN;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public final class MsgReachSideBarEntranceServiceImpl implements IMsgReachSideBarEntranceService {
    public static volatile MsgReachSideBarEntranceServiceImpl LIZJ;
    public final /* synthetic */ MsgReachSideBarEntranceManager LIZIZ = MsgReachSideBarEntranceManager.LIZIZ;

    public static MsgReachSideBarEntranceServiceImpl LJIILIIL() {
        if (LIZJ == null) {
            synchronized (MsgReachSideBarEntranceServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new MsgReachSideBarEntranceServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C853210XSi LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZJ(C1021510ca2 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZIZ.LIZJ(data);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZLLL(String str) {
        this.LIZIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJ(C964800b6Z c964800b6Z) throws JSONException {
        this.LIZIZ.LJ(c964800b6Z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJFF(C853640XTz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJFF(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJI(InterfaceC1022260cbF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJI(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJII() {
        return this.LIZIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIIIZZ(int i) {
        this.LIZIZ.LJIIIIZZ(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIIZ() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LJIIJ(int i) {
        this.LIZIZ.LJIIJ(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final Map<String, String> LJIIJJI() {
        return this.LIZIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final boolean Y() {
        return this.LIZIZ.Y();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void c0() {
        this.LIZIZ.c0();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final C0XGD d0() {
        return this.LIZIZ.d0();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final InterfaceC565180LzN LJIIL() {
        this.LIZIZ.getClass();
        return MsgReachSideBarEntranceManager.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService
    public final void LIZIZ(boolean z) {
        this.LIZIZ.getClass();
        MsgReachSideBarEntranceManager.LJIIJ = z;
    }
}
