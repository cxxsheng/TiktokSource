package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes21.dex */
public final class EcommerceVideoTrigger implements Trigger {
    public static final EcommerceVideoTrigger LIZ = new EcommerceVideoTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
