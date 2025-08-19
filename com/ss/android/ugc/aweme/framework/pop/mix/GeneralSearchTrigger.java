package com.ss.android.ugc.aweme.framework.pop.mix;

import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "综合搜索接口下发弹窗")
/* loaded from: classes38.dex */
public final class GeneralSearchTrigger implements Trigger {
    public static final GeneralSearchTrigger LIZ = new GeneralSearchTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return "general_search_trigger";
    }
}
