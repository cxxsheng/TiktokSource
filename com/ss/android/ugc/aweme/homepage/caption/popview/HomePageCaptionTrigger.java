package com.ss.android.ugc.aweme.homepage.caption.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes14.dex */
public final class HomePageCaptionTrigger implements Trigger {
    public static final HomePageCaptionTrigger LIZ = new HomePageCaptionTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
