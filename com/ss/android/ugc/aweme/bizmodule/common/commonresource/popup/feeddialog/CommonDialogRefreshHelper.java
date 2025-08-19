package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.C972830bJW;
import X.C973600bKl;
import X.C979490bUG;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommonDialogRefreshHelper {
    public static final C972830bJW<CommonDialogRefreshHelper> LIZLLL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(139));
    public final NearbyPageType LIZ;
    public C973600bKl LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        this.LIZJ = true;
        C973600bKl c973600bKl = this.LIZIZ;
        if (c973600bKl != null) {
            C979490bUG.LIZ(c973600bKl, this.LIZ);
        }
        this.LIZIZ = null;
    }

    public CommonDialogRefreshHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }
}
