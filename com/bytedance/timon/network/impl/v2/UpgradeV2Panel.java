package com.bytedance.timon.network.impl.v2;

import X.C1242720iKp;
import com.bytedance.timon.network.api.v2.INetworkUpgradePanel;

/* loaded from: classes21.dex */
public final class UpgradeV2Panel implements INetworkUpgradePanel {
    public static volatile UpgradeV2Panel LIZ;

    public static UpgradeV2Panel LIZIZ() {
        if (LIZ == null) {
            synchronized (UpgradeV2Panel.class) {
                if (LIZ == null) {
                    LIZ = new UpgradeV2Panel();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.v2.INetworkUpgradePanel
    public final boolean LIZ() {
        return C1242720iKp.LIZ;
    }
}
