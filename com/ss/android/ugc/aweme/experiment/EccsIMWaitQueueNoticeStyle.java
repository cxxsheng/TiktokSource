package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(preciseExperiment = true, value = "eccs_im_wait_queue_notice_style")
/* loaded from: classes.dex */
public final class EccsIMWaitQueueNoticeStyle {
    public static final EccsIMWaitQueueNoticeStyle INSTANCE = new EccsIMWaitQueueNoticeStyle();

    public final int expFlag() {
        return ABManager.getInstance().getIntValue(true, "eccs_im_wait_queue_notice_style", 31744, 0);
    }
}
