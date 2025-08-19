package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import X.C972830bJW;
import X.C987710bhW;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HalfStayDurationMob extends C987710bhW {
    public static final C972830bJW<HalfStayDurationMob> LJIIZILJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(61));
    public final NearbyPageType LIZ;
    public volatile long LIZIZ;
    public volatile long LIZJ;
    public volatile StartState LIZLLL;
    public volatile String LJ;
    public volatile String LJFF;
    public volatile long LJI;
    public NearbyHalfType LJII;
    public volatile long LJIIIIZZ;
    public volatile long LJIIIZ;
    public volatile long LJIIJ;
    public volatile long LJIIJJI;
    public volatile boolean LJIIL;
    public volatile boolean LJIILIIL;
    public volatile boolean LJIILJJIL;
    public volatile boolean LJIILL;
    public volatile boolean LJIILLIIL;

    public /* synthetic */ HalfStayDurationMob(NearbyPageType nearbyPageType, int i) {
        this(nearbyPageType);
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIIJ() {
        this.LJIILLIIL = true;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJ() {
        this.LJIILL = true;
    }

    public HalfStayDurationMob(NearbyPageType nearbyPageType) {
        this.LIZ = nearbyPageType;
        this.LIZLLL = StartState.ON_CREATE;
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIIZI(long j) {
        if (this.LJIIIZ <= 0) {
            this.LJIIIZ = j;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJIILIIL(long j, boolean z) {
        if (this.LJIIJJI <= 0) {
            this.LJIIJJI = j;
            this.LJIILIIL = z;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJJJLL(long j, boolean z) {
        if (this.LJIIIIZZ <= 0) {
            this.LJIIIIZZ = j;
            this.LJIIL = z;
        }
    }

    @Override // X.InterfaceC987530bhE
    public final void LJJIJL(FmpCallback.Type type, long j, FmpCallback.Metrics metrics, List cardFmpResult) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(cardFmpResult, "cardFmpResult");
        if (this.LJIIJ <= 0) {
            this.LJIIJ = j;
        }
    }
}
