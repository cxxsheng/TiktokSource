package com.ss.android.ugc.aweme.backflow.clipboard;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "粘贴并搜索抖音口令，且在非基本模式 & 非未成年人模式下")
/* loaded from: classes22.dex */
public final class SearchBackFlowClipboardPermissionTrigger implements Trigger {
    public static final SearchBackFlowClipboardPermissionTrigger LIZ = new SearchBackFlowClipboardPermissionTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
