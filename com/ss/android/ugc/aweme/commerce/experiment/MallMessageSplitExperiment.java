package com.ss.android.ugc.aweme.commerce.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("mall_message_split")
/* loaded from: classes.dex */
public final class MallMessageSplitExperiment {
    public static final MallMessageSplitExperiment LIZ = new MallMessageSplitExperiment();
    public static Integer LIZIZ;

    public static boolean LIZ() {
        if (LIZIZ == null) {
            LIZIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_message_split", 31744, 0));
        }
        Integer num = LIZIZ;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }
}
