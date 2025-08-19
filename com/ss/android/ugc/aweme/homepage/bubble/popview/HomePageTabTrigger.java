package com.ss.android.ugc.aweme.homepage.bubble.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes33.dex */
public final class HomePageTabTrigger implements Trigger {
    public static final HomePageTabTrigger LIZ = new HomePageTabTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
