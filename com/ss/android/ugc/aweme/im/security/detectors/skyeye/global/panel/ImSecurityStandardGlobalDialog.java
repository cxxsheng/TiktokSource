package com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.panel;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.ImBaseSecurityGlobalDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImSecurityStandardGlobalDialog extends ImBaseSecurityGlobalDialog {
    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.ImBaseSecurityGlobalDialog
    public int layoutId() {
        return R.layout.__res_0x7f0d1c71;
    }

    public ImSecurityStandardGlobalDialog() {
        this("", -1, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.ImBaseSecurityGlobalDialog
    public BaseGlobalPanel onCreatePanel(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new StandardGlobalPanel(view, getMPanelHost());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImSecurityStandardGlobalDialog(String toastCode, int i, SkyEyeContentConfig skyEyeContentConfig, String str) {
        super(toastCode, i, skyEyeContentConfig, str);
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
    }
}
