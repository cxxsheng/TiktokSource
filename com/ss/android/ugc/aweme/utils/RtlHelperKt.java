package com.ss.android.ugc.aweme.utils;

import X.C1069280dp5;
import android.widget.TextView;

/* loaded from: classes18.dex */
public final class RtlHelperKt {
    public static final void adjustRtlInList(TextView textView) {
        int i;
        if (textView != null) {
            boolean zLIZ = C1069280dp5.LIZ(textView.getContext());
            textView.setTextDirection(2);
            if (zLIZ) {
                i = 5;
            } else {
                i = 3;
            }
            textView.setGravity(i);
        }
    }
}
