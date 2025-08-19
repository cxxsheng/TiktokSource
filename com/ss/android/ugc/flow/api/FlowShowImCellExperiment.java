package com.ss.android.ugc.flow.api;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_im_entrance")
/* loaded from: classes22.dex */
public final class FlowShowImCellExperiment {
    public static final FlowShowImCellExperiment INSTANCE = new FlowShowImCellExperiment();
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flow_im_entrance", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }

    public final boolean isShow() {
        if (LIZ && IFlowBizService.Companion.get().isConformCommonSetting()) {
            return true;
        }
        return false;
    }
}
