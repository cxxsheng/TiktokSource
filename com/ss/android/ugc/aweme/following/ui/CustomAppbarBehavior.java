package com.ss.android.ugc.aweme.following.ui;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import java.util.List;

/* loaded from: classes20.dex */
public class CustomAppbarBehavior extends AppBarLayout.ScrollingViewBehavior {
    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = view.getLayoutParams().height;
        if (i6 == -1 || i6 == -2) {
            List<View> dependencies = coordinatorLayout.getDependencies(view);
            int size = dependencies.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                View view2 = dependencies.get(i7);
                if (view2 instanceof AppBarLayout) {
                    if (view2 != null) {
                        if (ViewCompat.getFitsSystemWindows(view2) && !ViewCompat.getFitsSystemWindows(view)) {
                            ViewCompat.setFitsSystemWindows(view, true);
                            if (ViewCompat.getFitsSystemWindows(view)) {
                                view.requestLayout();
                                return true;
                            }
                        }
                        int size2 = View.MeasureSpec.getSize(i3);
                        if (size2 == 0) {
                            size2 = coordinatorLayout.getHeight();
                        }
                        int measuredHeight = size2 - view2.getMeasuredHeight();
                        if (i6 == -1) {
                            i5 = 1073741824;
                        } else {
                            i5 = Integer.MIN_VALUE;
                        }
                        coordinatorLayout.onMeasureChild(view, i, i2, View.MeasureSpec.makeMeasureSpec(measuredHeight, i5), i4);
                        return true;
                    }
                } else {
                    i7++;
                }
            }
        }
        return false;
    }
}
