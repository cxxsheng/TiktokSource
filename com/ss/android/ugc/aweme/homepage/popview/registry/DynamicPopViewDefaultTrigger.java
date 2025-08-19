package com.ss.android.ugc.aweme.homepage.popview.registry;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes6.dex */
public final class DynamicPopViewDefaultTrigger implements Trigger {
    static {
        new DynamicPopViewDefaultTrigger();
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
