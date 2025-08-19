package com.bytedance.android.xr.fusion.kefu;

import com.bytedance.android.xr.business.ab.XrKefuFullScreenDowngradeExp;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrKefuBulletCache {
    public static BulletContainerView LIZ;

    public static void LIZIZ() {
        if (XrKefuFullScreenDowngradeExp.LIZ()) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, AFLambdaS334S0000000_36.get$arr$(138));
    }

    public static void LIZ(BulletContainerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (XrKefuFullScreenDowngradeExp.LIZ()) {
            return;
        }
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS867S0100000_36(view, 133));
    }
}
