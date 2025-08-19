package com.bytedance.android.xr.ringtone.ui;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XrRingToneSelectRootPageDlg extends XrBaseRingToneInnerDlg {
    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneInnerDlg
    public int generateLayoutParamsHeight() {
        return (int) ((ScreenUtils.getScreenHeight(getContext()) + 0.5f) * 0.7f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneSelectRootPageDlg(Context context) {
        super(context, R.style.__res_0x7f1208cc);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
