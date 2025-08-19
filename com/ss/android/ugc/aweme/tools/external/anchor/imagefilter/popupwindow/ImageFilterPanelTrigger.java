package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.popupwindow;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;

/* loaded from: classes18.dex */
public final class ImageFilterPanelTrigger implements Trigger {
    public static final ImageFilterPanelTrigger LIZ = new ImageFilterPanelTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
