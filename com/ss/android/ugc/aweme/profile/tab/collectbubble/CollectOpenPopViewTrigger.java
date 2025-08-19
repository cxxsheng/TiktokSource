package com.ss.android.ugc.aweme.profile.tab.collectbubble;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "收藏公开，引导弹窗底部按钮被点击以后")
/* loaded from: classes33.dex */
public final class CollectOpenPopViewTrigger implements Trigger {
    public static final CollectOpenPopViewTrigger LIZ = new CollectOpenPopViewTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
