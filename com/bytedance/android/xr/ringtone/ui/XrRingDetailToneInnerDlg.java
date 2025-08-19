package com.bytedance.android.xr.ringtone.ui;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XrRingDetailToneInnerDlg extends XrBaseRingToneInnerDlg {
    @Override // com.bytedance.android.xr.ringtone.ui.XrBaseRingToneInnerDlg
    public int generateLayoutParamsHeight() {
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingDetailToneInnerDlg(Context context) {
        super(context, R.style.__res_0x7f1208cc);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
