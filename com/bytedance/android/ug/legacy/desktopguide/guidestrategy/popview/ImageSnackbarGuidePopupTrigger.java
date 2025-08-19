package com.bytedance.android.ug.legacy.desktopguide.guidestrategy.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "左上角大图样式 Snackbar 桌面组件引导")
/* loaded from: classes19.dex */
public final class ImageSnackbarGuidePopupTrigger implements Trigger {
    public static final ImageSnackbarGuidePopupTrigger LIZ = new ImageSnackbarGuidePopupTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
