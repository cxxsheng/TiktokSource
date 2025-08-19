package com.ss.android.ttvecamera.systemresmanager;

import X.C1762800vrf;
import X.InterfaceC1763650vt2;
import com.ss.android.ttvecamera.TEVBoostInterface;

/* loaded from: classes30.dex */
public final class TESystemResManager {
    public boolean LIZ;
    public InterfaceC1763650vt2 LIZIZ;

    public enum ActionType {
        UNKNOWN,
        BOOST_CPU,
        RESTORE_CPU
    }

    public final void LIZ(C1762800vrf c1762800vrf) {
        if (this.LIZ && this.LIZIZ != null) {
            ActionType actionType = c1762800vrf.LIZ;
            if (actionType == ActionType.BOOST_CPU) {
                int i = c1762800vrf.LIZIZ;
                TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MIN;
                if (TEVBoostInterface.LIZIZ(vBoostCapabilityType)) {
                    TEVBoostInterface.LIZJ(vBoostCapabilityType, i);
                }
                TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType2 = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MAX;
                if (TEVBoostInterface.LIZIZ(vBoostCapabilityType2)) {
                    TEVBoostInterface.LIZJ(vBoostCapabilityType2, i);
                    return;
                }
                return;
            }
            if (actionType != ActionType.RESTORE_CPU) {
                return;
            }
            TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType3 = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MIN;
            if (TEVBoostInterface.LIZIZ(vBoostCapabilityType3)) {
                TEVBoostInterface.LIZ(vBoostCapabilityType3);
            }
            TEVBoostInterface.VBoostCapabilityType vBoostCapabilityType4 = TEVBoostInterface.VBoostCapabilityType.CPU_FREQ_MAX;
            if (!TEVBoostInterface.LIZIZ(vBoostCapabilityType4)) {
                return;
            }
            TEVBoostInterface.LIZ(vBoostCapabilityType4);
        }
    }
}
