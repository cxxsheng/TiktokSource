package com.ss.android.ugc.aweme.sidebar.entrance.anim.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes14.dex */
public final class SideBarEntryAnimTrigger implements Trigger {
    public static final SideBarEntryAnimTrigger LIZ = new SideBarEntryAnimTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
