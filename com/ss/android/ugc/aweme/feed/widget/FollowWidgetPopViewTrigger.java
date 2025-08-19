package com.ss.android.ugc.aweme.feed.widget;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes6.dex */
public final class FollowWidgetPopViewTrigger implements Trigger {
    static {
        new FollowWidgetPopViewTrigger();
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
