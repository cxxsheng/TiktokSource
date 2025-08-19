package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImSecurityVerticalButtonDialog extends ImBaseSecuritySkyEyeDialog2 {
    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog
    public int layoutId() {
        return R.layout.__res_0x7f0d1c70;
    }

    public ImSecurityVerticalButtonDialog() {
        this(-1, -1, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog2
    public BaseDialogPanel onCreatePanel(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new VerticalButtonDialogPanel(view, getMPanelHost());
    }

    public ImSecurityVerticalButtonDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        super(i, i2, imSecurityInterventionConfig, bundle);
    }
}
