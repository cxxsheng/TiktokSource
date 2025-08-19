package com.bytedance.bdp.app.miniapp.lynx.view;

import X.C2226341By9;
import X.C2226501ByP;
import X.InterfaceC2226711Byk;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MiniAppBulletCard implements InterfaceC2226711Byk {
    public final String LIZ = "OneBullet_MiniAppBulletCard";

    @Override // X.InterfaceC2226711Byk
    public final String ie(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        C2226501ByP c2226501ByPLIZJ = C2226341By9.LIZJ(containerId);
        if (c2226501ByPLIZJ == null) {
            return "something is null";
        }
        if (c2226501ByPLIZJ.LJIIL != null) {
            BdpPool.postMain(new ALambdaS878S0100000_47(c2226501ByPLIZJ, 36));
            return null;
        }
        return "bulletContainer is null";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.1ByS, com.bytedance.ies.bullet.core.IBulletLifeCycle] */
    @Override // X.InterfaceC2226711Byk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2226651Bye r26) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.lynx.view.MiniAppBulletCard.LIZ(X.1Bye):void");
    }
}
