package com.ss.android.excitingvideo.utils;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;

/* loaded from: classes52.dex */
public class ViewUtils {
    public static boolean isViewIdGenerated(int i) {
        return ((-16777216) & i) == 0 && (i & ViewCompat.MEASURED_SIZE_MASK) != 0;
    }

    public static int getAvailableWidth(TextView textView) {
        if (textView != null) {
            return (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
        }
        return 0;
    }

    public static boolean isTextOverflow(TextView textView) {
        if (textView != null && textView.getPaint().measureText(textView.getText().toString()) > getAvailableWidth(textView)) {
            return true;
        }
        return false;
    }

    public static void setVisibility(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        if (i != 8 && i != 4 && i != 0) {
            return;
        }
        view.setVisibility(i);
    }
}
