package com.ss.android.ugc.aweme.feed.multi_device_resume.ui;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;

@TriggerDescription(description = "mdr_notice")
/* loaded from: classes19.dex */
public final class MultiDeviceResumeNoticeTrigger implements Trigger {
    public static final MultiDeviceResumeNoticeTrigger LIZ = new MultiDeviceResumeNoticeTrigger();
    public static final String[] LIZIZ;

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return LIZIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    static {
        EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
        enterHomeTrigger.getClass();
        LIZIZ = new String[]{C0LNW.LIZ(enterHomeTrigger)};
    }
}
