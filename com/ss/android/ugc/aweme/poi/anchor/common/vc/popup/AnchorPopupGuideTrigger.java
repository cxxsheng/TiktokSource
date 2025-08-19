package com.ss.android.ugc.aweme.poi.anchor.common.vc.popup;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes33.dex */
public final class AnchorPopupGuideTrigger implements Trigger {
    public static final AnchorPopupGuideTrigger LIZ = new AnchorPopupGuideTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
