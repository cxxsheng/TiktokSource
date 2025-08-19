package com.bytedance.ies.dmt.ui.toast;

import android.content.Context;

/* loaded from: classes46.dex */
public interface IDesignBugFixInvoker {
    DmtToast makeNegativeToast(Context context, int i);

    DmtToast makeNegativeToast(Context context, String str);

    DmtToast makeNeutralToast(Context context, int i);

    DmtToast makeNeutralToast(Context context, String str);

    DmtToast makePositiveToast(Context context, int i);

    DmtToast makePositiveToast(Context context, String str);
}
