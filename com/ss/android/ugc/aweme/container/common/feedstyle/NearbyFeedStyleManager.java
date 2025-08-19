package com.ss.android.ugc.aweme.container.common.feedstyle;

import X.C01VC;
import X.C547560LSt;
import X.C972830bJW;
import X.C979800bUl;
import X.C980480bVr;
import X.C981400bXL;
import X.C985030bdC;
import X.C989900bl3;
import X.C994510bsU;
import X.InterfaceC994440bsN;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.guide.NearbyTripGuideManager;
import com.ss.android.ugc.aweme.container.common.fragment.C2StrategyType;
import com.ss.android.ugc.aweme.container.common.fragment.NearbyC2StrategyManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyFeedStyleConfig;
import com.ss.android.ugc.aweme.local_test.services.nearby.INearbyLocalService;
import com.ss.android.ugc.aweme.local_test.services.nearby.INearbyOfflineServiceKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleManager implements InterfaceC994440bsN {
    public final NearbyPageType LIZ;
    public NearbyFeedStyle LIZIZ;

    @Override // X.InterfaceC994440bsN
    public final NearbyFeedStyle LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC994440bsN
    public final boolean LJI() {
        int i = C994510bsU.LIZ[LIZJ().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZIZ();
    }

    @Override // X.InterfaceC994440bsN
    public final NearbyFeedStyle LIZJ() {
        if (LIZ()) {
            return NearbyFeedStyle.DUAL;
        }
        if (isFullScreen()) {
            return NearbyFeedStyle.FULL;
        }
        AFLambdaS321S0000000_23 action = AFLambdaS321S0000000_23.get$arr$(437);
        Intrinsics.checkNotNullParameter(action, "action");
        return NearbyFeedStyle.FULL;
    }

    @Override // X.InterfaceC994440bsN
    public final boolean LJ() {
        NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ;
        Boolean boolValueOf;
        Boolean boolLIZIZ;
        NearbyFeedStyleConfig nearbyFeedStyleConfig;
        C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(this.LIZ);
        if (nearbyTripGuideManagerLIZ != null && nearbyTripGuideManagerLIZ.LJI()) {
            return false;
        }
        C979800bUl c979800bUlLJI = C989900bl3.LJI(this.LIZ);
        if ((c979800bUlLJI != null && (nearbyFeedStyleConfig = c979800bUlLJI.LIZ) != null && (boolLIZIZ = nearbyFeedStyleConfig.LIZIZ()) != null) || ((nearbyFeedStyleInitConfigLIZ = NearbyFeedStyleInitConfig.LJIIIIZZ.LIZ(this.LIZ, true)) != null && (boolLIZIZ = nearbyFeedStyleInitConfigLIZ.LIZIZ()) != null)) {
            return boolLIZIZ.booleanValue();
        }
        INearbyLocalService nearbyLocalService = INearbyOfflineServiceKt.getNearbyLocalService();
        if (nearbyLocalService == null || (boolValueOf = Boolean.valueOf(nearbyLocalService.enableSwitchFeedStyle())) == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    @Override // X.InterfaceC994440bsN
    public final boolean isFullScreen() {
        NearbyFeedStyle nearbyFeedStyleLIZ;
        NearbyFeedStyle nearbyFeedStyleLIZ2;
        NearbyFeedStyle nearbyFeedStyleLIZ3;
        NearbyFeedStyle nearbyFeedStyle = this.LIZIZ;
        if (nearbyFeedStyle != null) {
            if (nearbyFeedStyle == NearbyFeedStyle.FULL) {
                return true;
            }
            return false;
        }
        C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(this.LIZ);
        if (nearbyTripGuideManagerLIZ != null && (nearbyFeedStyleLIZ3 = nearbyTripGuideManagerLIZ.LIZ()) != null) {
            return nearbyFeedStyleLIZ3.isFull();
        }
        C979800bUl c979800bUlLJI = C989900bl3.LJI(this.LIZ);
        if (c979800bUlLJI != null && (nearbyFeedStyleLIZ2 = c979800bUlLJI.LIZ()) != null) {
            return nearbyFeedStyleLIZ2.isFull();
        }
        if (!LJ()) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.LIZ);
            if (nearbyTabPopupMenuManagerLIZ == null || !nearbyTabPopupMenuManagerLIZ.LJII()) {
                if (!LIZ() && C01VC.LIZJ()) {
                    return true;
                }
                return false;
            }
        }
        NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(this.LIZ, true);
        if (nearbyFeedStyleKevaLIZ != null && (nearbyFeedStyleLIZ = nearbyFeedStyleKevaLIZ.LIZ()) != null) {
            if (nearbyFeedStyleLIZ == NearbyFeedStyle.FULL) {
                return true;
            }
            return false;
        }
        if (!LIZ() && C01VC.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC994440bsN
    public final boolean LIZ() {
        NearbyFeedStyle nearbyFeedStyleLIZ;
        NearbyFeedStyle nearbyFeedStyleLIZ2;
        NearbyFeedStyle nearbyFeedStyleLIZ3;
        NearbyFeedStyle nearbyFeedStyle = this.LIZIZ;
        if (nearbyFeedStyle != null) {
            if (nearbyFeedStyle == NearbyFeedStyle.DUAL) {
                return true;
            }
            return false;
        }
        C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(this.LIZ);
        Boolean boolValueOf = null;
        if (nearbyTripGuideManagerLIZ != null && (nearbyFeedStyleLIZ3 = nearbyTripGuideManagerLIZ.LIZ()) != null) {
            return nearbyFeedStyleLIZ3.isDual();
        }
        C979800bUl c979800bUlLJI = C989900bl3.LJI(this.LIZ);
        if (c979800bUlLJI != null && (nearbyFeedStyleLIZ2 = c979800bUlLJI.LIZ()) != null) {
            return nearbyFeedStyleLIZ2.isDual();
        }
        if (!LJ()) {
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW2 = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.LIZ);
            if (nearbyTabPopupMenuManagerLIZ == null || !nearbyTabPopupMenuManagerLIZ.LJII()) {
                NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(this.LIZ, true);
                if (nearbyC2StrategyManagerLIZ != null) {
                    boolValueOf = Boolean.valueOf(nearbyC2StrategyManagerLIZ.LIZLLL());
                }
                return C547560LSt.LIZLLL(boolValueOf, false);
            }
        }
        NearbyFeedStyleKeva nearbyFeedStyleKevaLIZ = NearbyFeedStyleKeva.LIZJ.LIZ(this.LIZ, true);
        if (nearbyFeedStyleKevaLIZ != null && (nearbyFeedStyleLIZ = nearbyFeedStyleKevaLIZ.LIZ()) != null) {
            if (nearbyFeedStyleLIZ == NearbyFeedStyle.DUAL) {
                return true;
            }
            return false;
        }
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ2 = NearbyC2StrategyManager.LJII.LIZ(this.LIZ, true);
        if (nearbyC2StrategyManagerLIZ2 != null) {
            boolValueOf = Boolean.valueOf(nearbyC2StrategyManagerLIZ2.LIZLLL());
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    @Override // X.InterfaceC994440bsN
    public final boolean LIZIZ() {
        boolean z;
        boolean zLJ;
        boolean z2;
        NearbyFeedStyleConfig nearbyFeedStyleConfig;
        Boolean boolLIZ;
        Integer num;
        C972830bJW<NearbyTripGuideManager> c972830bJW = NearbyTripGuideManager.LJIIIZ;
        NearbyTripGuideManager nearbyTripGuideManagerLIZ = C981400bXL.LIZ(this.LIZ);
        if (nearbyTripGuideManagerLIZ != null && nearbyTripGuideManagerLIZ.LJI()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = null;
        Integer numValueOf = null;
        if (z) {
            NearbyTripGuideManager nearbyTripGuideManagerLIZ2 = C981400bXL.LIZ(this.LIZ);
            if (nearbyTripGuideManagerLIZ2 == null) {
                return false;
            }
            if (nearbyTripGuideManagerLIZ2.LIZLLL) {
                num = nearbyTripGuideManagerLIZ2.LJ;
            } else {
                if (nearbyTripGuideManagerLIZ2.LJ().contains("dual_mode_setting_for_guide")) {
                    numValueOf = Integer.valueOf(nearbyTripGuideManagerLIZ2.LJ().getInt("dual_mode_setting_for_guide", 0));
                }
                nearbyTripGuideManagerLIZ2.LJ = numValueOf;
                nearbyTripGuideManagerLIZ2.LIZLLL = true;
                num = nearbyTripGuideManagerLIZ2.LJ;
            }
            int value = C2StrategyType.DUAL_WITH_SEARCH.getValue();
            if (num != null && num.intValue() == value) {
                return true;
            }
            return false;
        }
        C979800bUl c979800bUlLJI = C989900bl3.LJI(this.LIZ);
        if (c979800bUlLJI != null && (nearbyFeedStyleConfig = c979800bUlLJI.LIZ) != null && (boolLIZ = nearbyFeedStyleConfig.LIZ()) != null) {
            zLJ = boolLIZ.booleanValue();
        } else {
            zLJ = LJ();
        }
        if (zLJ) {
            return true;
        }
        NearbyC2StrategyManager nearbyC2StrategyManagerLIZ = NearbyC2StrategyManager.LJII.LIZ(this.LIZ, true);
        if (nearbyC2StrategyManagerLIZ != null) {
            int i = C980480bVr.LIZ[nearbyC2StrategyManagerLIZ.LIZ.ordinal()];
            if (i != 1 && i != 2 && ((Number) nearbyC2StrategyManagerLIZ.LIZLLL.getValue()).intValue() != C2StrategyType.DUAL_WITH_SEARCH.getValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        if (C547560LSt.LIZLLL(boolValueOf, false)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC994440bsN
    public final void LIZLLL(NearbyFeedStyle nearbyFeedStyle) {
        this.LIZIZ = nearbyFeedStyle;
    }

    public NearbyFeedStyleManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }
}
