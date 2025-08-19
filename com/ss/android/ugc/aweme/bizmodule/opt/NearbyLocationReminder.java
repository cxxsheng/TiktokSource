package com.ss.android.ugc.aweme.bizmodule.opt;

import X.C149500aw;
import X.C972830bJW;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLocationReminder {
    public static final C972830bJW<NearbyLocationReminder> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(183));
    public final NearbyPageType LIZ;

    public final boolean LIZ() {
        if (this.LIZ != NearbyPageType.TAB_NEARBY) {
            return false;
        }
        int i = C149500aw.LIZ;
        if (C149500aw.LIZ != 1) {
            return false;
        }
        return true;
    }

    public NearbyLocationReminder(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }
}
