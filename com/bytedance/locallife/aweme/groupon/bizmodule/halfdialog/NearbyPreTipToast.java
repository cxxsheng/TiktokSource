package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog;

import X.C972480bIx;
import X.C972830bJW;
import X.C989900bl3;
import X.C993790brK;
import android.graphics.drawable.Drawable;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyPreTipToast {
    public static final C972830bJW<NearbyPreTipToast> LIZIZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(60));
    public final NearbyPageType LIZ;

    public final void LIZ() {
        String str;
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(this.LIZ);
        if (c993790brKLJIIL != null) {
            str = c993790brKLJIIL.LJIIZILJ;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str) && str != null) {
            DuxToast.showToast(ApplicationUtil.LIZ(), str, (Drawable) null);
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType nearbyPageType = this.LIZ;
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
            if (newNearbyUndertakeManagerLIZ != null) {
                newNearbyUndertakeManagerLIZ.clearTipInfo();
            }
        }
    }

    public NearbyPreTipToast(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }
}
