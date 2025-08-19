package com.ss.android.ugc.aweme.spi.services;

import X.C2271041Do3;
import X.C2271061Do5;
import X.InterfaceC2271051Do4;
import com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FpsMonitorExtraPropertyInjectServiceImpl implements IFpsMonitorExtraPropertyInjectService {
    public static volatile FpsMonitorExtraPropertyInjectServiceImpl LJI;
    public final List<InterfaceC2271051Do4> LIZ = new ArrayList();
    public final List<InterfaceC2271051Do4> LIZIZ = new ArrayList();
    public final List<InterfaceC2271051Do4> LIZJ = new ArrayList();
    public final Map<String, Object> LIZLLL = new LinkedHashMap();
    public final Map<String, Object> LJ = new LinkedHashMap();
    public final Map<String, Object> LJFF = new LinkedHashMap();

    public static FpsMonitorExtraPropertyInjectServiceImpl LJIIIZ() {
        if (LJI == null) {
            synchronized (FpsMonitorExtraPropertyInjectServiceImpl.class) {
                if (LJI == null) {
                    LJI = new FpsMonitorExtraPropertyInjectServiceImpl();
                }
            }
        }
        return LJI;
    }

    public FpsMonitorExtraPropertyInjectServiceImpl() {
        LIZJ(new InterfaceC2271051Do4() { // from class: X.1Do6
            /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
            @Override // X.InterfaceC2271051Do4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map LIZ(X.C2271041Do3 r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "chain"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.util.Map<java.lang.String, java.lang.Object> r3 = r5.LIZJ
                    java.lang.Class<com.ss.android.ugc.aweme.spi.IPendantShowService> r0 = com.ss.android.ugc.aweme.spi.IPendantShowService.class
                    r2 = 0
                    java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r2)
                    if (r0 == 0) goto L49
                    com.ss.android.ugc.aweme.spi.IPendantShowService r0 = (com.ss.android.ugc.aweme.spi.IPendantShowService) r0
                L12:
                    if (r0 == 0) goto L47
                    boolean r0 = r0.LIZIZ()
                    r1 = 1
                    if (r0 != r1) goto L47
                L1b:
                    java.lang.Class<com.ss.android.ugc.aweme.spi.IPendantShowService> r0 = com.ss.android.ugc.aweme.spi.IPendantShowService.class
                    java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r2)
                    if (r0 == 0) goto L42
                    com.ss.android.ugc.aweme.spi.IPendantShowService r0 = (com.ss.android.ugc.aweme.spi.IPendantShowService) r0
                L25:
                    if (r0 == 0) goto L2d
                    java.lang.String r2 = r0.LIZ()
                    if (r2 != 0) goto L2f
                L2d:
                    java.lang.String r2 = "else"
                L2f:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                    java.lang.String r0 = "pendant_show"
                    r3.put(r0, r1)
                    java.lang.String r0 = "pendant_type"
                    r3.put(r0, r2)
                    java.util.Map r0 = r5.LIZ(r3)
                    return r0
                L42:
                    com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.model.PendantShowServiceImpl r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.model.PendantShowServiceImpl.LIZJ()
                    goto L25
                L47:
                    r1 = 0
                    goto L1b
                L49:
                    com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.model.PendantShowServiceImpl r0 = com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedavoidextremecase.model.PendantShowServiceImpl.LIZJ()
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2271071Do6.LIZ(X.1Do3):java.util.Map");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final Map<String, Object> LIZIZ() {
        if (((ArrayList) this.LIZ).size() > 0) {
            if (!this.LIZLLL.isEmpty()) {
                ((LinkedHashMap) this.LIZLLL).clear();
            }
            return new C2271041Do3(0, this.LIZ, this.LIZLLL).LIZ(this.LIZLLL);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final Map<String, Object> LIZLLL() {
        if (((ArrayList) this.LIZJ).size() > 0) {
            if (!this.LJFF.isEmpty()) {
                ((LinkedHashMap) this.LJFF).clear();
            }
            return new C2271041Do3(0, this.LIZJ, this.LJFF).LIZ(this.LJFF);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final Map<String, Object> LJ() {
        if (((ArrayList) this.LIZIZ).size() > 0) {
            if (!this.LJ.isEmpty()) {
                ((LinkedHashMap) this.LJ).clear();
            }
            return new C2271041Do3(0, this.LIZIZ, this.LJ).LIZ(this.LJ);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LIZ(C2271061Do5 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        ((ArrayList) this.LIZJ).remove(injector);
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LJFF(C2271061Do5 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        ((ArrayList) this.LIZIZ).remove(injector);
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LJII(C2271061Do5 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        ((ArrayList) this.LIZ).remove(injector);
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LIZJ(InterfaceC2271051Do4 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        if (!this.LIZ.contains(injector)) {
            this.LIZ.add(injector);
        }
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LJI(C2271061Do5 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        if (!((ArrayList) this.LIZIZ).contains(injector)) {
            ((ArrayList) this.LIZIZ).add(injector);
        }
    }

    @Override // com.ss.android.ugc.aweme.spi.IFpsMonitorExtraPropertyInjectService
    public final void LJIIIIZZ(C2271061Do5 injector) {
        Intrinsics.checkNotNullParameter(injector, "injector");
        if (!((ArrayList) this.LIZJ).contains(injector)) {
            ((ArrayList) this.LIZJ).add(injector);
        }
    }
}
