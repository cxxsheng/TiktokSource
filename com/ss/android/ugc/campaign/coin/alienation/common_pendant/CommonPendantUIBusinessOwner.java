package com.ss.android.ugc.campaign.coin.alienation.common_pendant;

import X.AbstractC1019903s2;
import X.C04CL;
import X.C1028103tM;
import X.InterfaceC1034303uM;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUICreator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommonPendantUIBusinessOwner extends AbstractC1019903s2 {
    public volatile CoinPendantConf LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 458));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 457));

    @Override // X.InterfaceC1033303uC
    public final String LIZ() {
        return "long_time_pendant";
    }

    @Override // X.InterfaceC1033303uC
    public final int LJ() {
        return 15;
    }

    @Override // X.InterfaceC1033303uC
    public final int priority() {
        return 1300000;
    }

    @Override // X.AbstractC1019903s2
    public final CoinPendantConf LJIIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1033303uC
    public final InterfaceC1034303uM LIZLLL() {
        return (AbsCommonExtendUICreator) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final C04CL LJIIIIZZ() {
        return (CommonPendantUIHandler) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1033303uC
    public final boolean LJI() {
        Object obj;
        Map<String, Object> logExtra;
        Map<String, Object> logExtra2;
        CoinPendantConf coinPendantConf = this.LIZ;
        Object obj2 = null;
        if (coinPendantConf != null && (logExtra2 = coinPendantConf.getLogExtra()) != null) {
            obj = logExtra2.get("pendant_type");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "piggy_bank")) {
            CoinPendantConf coinPendantConf2 = this.LIZ;
            if (coinPendantConf2 != null && (logExtra = coinPendantConf2.getLogExtra()) != null) {
                obj2 = logExtra.get("pendant_type");
            }
            if (!Intrinsics.areEqual(obj2, "read_progress")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.AbstractC1019903s2
    public final void LJIIJJI(boolean z) {
        C1028103tM.LIZIZ(this);
    }

    @Override // X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinPendantConf, boolean z) {
        boolean z2;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(coinPendantConf, "coinPendantConf");
        if (this.LIZ == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Map<String, Object> logExtra = coinPendantConf.getLogExtra();
        if (logExtra != null) {
            obj = logExtra.get("pendant_type");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "piggy_bank")) {
            Map<String, Object> logExtra2 = coinPendantConf.getLogExtra();
            if (logExtra2 != null) {
                obj2 = logExtra2.get("pendant_type");
            } else {
                obj2 = null;
            }
            if (!Intrinsics.areEqual(obj2, "read_progress")) {
                this.LIZ = null;
                return;
            }
        }
        this.LIZ = coinPendantConf;
        if (z2) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS832S0100000_1(this, 456));
    }
}
