package com.ss.android.ugc.aweme.basic.utils;

import X.C972830bJW;
import X.C988060bi5;
import X.C989900bl3;
import X.C993790brK;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyEnterStatusHelper {
    public static boolean LIZLLL = true;
    public static final C972830bJW<NearbyEnterStatusHelper> LJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(109));
    public final NearbyPageType LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final C988060bi5 LIZ() {
        String str;
        C993790brK c993790brKLJIIL;
        String str2 = "";
        if (!C989900bl3.LJIILJJIL(this.LIZ) || (c993790brKLJIIL = C989900bl3.LJIIL(this.LIZ)) == null) {
            str = "";
        } else {
            String str3 = c993790brKLJIIL.LJJIJIL;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c993790brKLJIIL.LJJIJL;
            if (str4 != null) {
                str2 = str4;
            }
            str = str2;
            str2 = str3;
        }
        return new C988060bi5(this.LIZIZ, this.LIZJ, str2, str);
    }

    public final boolean LIZIZ() {
        String enterFrom;
        if (this.LIZIZ.length() == 0) {
            return LIZLLL;
        }
        String str = this.LIZIZ;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            enterFrom = topTabAbility.getEnterFrom("homepage_hot", false);
        } else {
            enterFrom = null;
        }
        return Intrinsics.areEqual(str, enterFrom);
    }

    public NearbyEnterStatusHelper(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        this.LIZ = nearbyPageType;
        this.LIZIZ = "";
        this.LIZJ = "";
    }
}
