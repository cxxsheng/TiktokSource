package com.ss.android.ugc.aweme.homepage.popguide;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes14.dex */
public final class TabPopGuideTrigger implements Trigger {
    public static final TabPopGuideTrigger LIZ = new TabPopGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
