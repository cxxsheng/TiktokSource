package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes33.dex */
public final class VideoPlayTrigger implements Trigger {
    public static final VideoPlayTrigger LIZ = new VideoPlayTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
