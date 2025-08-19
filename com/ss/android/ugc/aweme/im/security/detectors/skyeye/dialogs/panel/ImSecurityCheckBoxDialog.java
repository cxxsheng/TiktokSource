package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImSecurityCheckBoxDialog extends ImBaseSecuritySkyEyeDialog2 {
    public final Bundle intentParam;

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog
    public int layoutId() {
        return R.layout.__res_0x7f0d1c6f;
    }

    public final Bundle getIntentParam() {
        return this.intentParam;
    }

    public ImSecurityCheckBoxDialog() {
        this(-1, -1, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImBaseSecuritySkyEyeDialog2
    public BaseDialogPanel onCreatePanel(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new CheckBoxDialogPanel(view, getMPanelHost());
    }

    public ImSecurityCheckBoxDialog(int i, int i2, ImSecurityInterventionConfig imSecurityInterventionConfig, Bundle bundle) {
        super(i, i2, imSecurityInterventionConfig, bundle);
        this.intentParam = bundle;
    }
}
