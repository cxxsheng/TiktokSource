package com.ss.android.ugc.aweme.search.view;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {
    public final List<View> a = new ArrayList();

    public static View LJFF(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view instanceof AppBarLayout) {
                return view;
            }
        }
        return null;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout parent, View child, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        int i5 = child.getLayoutParams().height;
        int i6 = 0;
        if (i5 == -2 || i5 == -1) {
            List<View> dependencies = parent.getDependencies(child);
            Intrinsics.checkNotNullExpressionValue(dependencies, "getDependencies(...)");
            View viewLJFF = LJFF(dependencies);
            if (viewLJFF != null) {
                if (ViewCompat.getFitsSystemWindows(viewLJFF) && !ViewCompat.getFitsSystemWindows(child)) {
                    ViewCompat.setFitsSystemWindows(child, true);
                    if (ViewCompat.getFitsSystemWindows(child)) {
                        child.requestLayout();
                        return true;
                    }
                }
                int size = View.MeasureSpec.getSize(i3);
                if (size == 0) {
                    size = parent.getHeight();
                }
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    View extraView = (View) it.next();
                    Intrinsics.checkNotNullParameter(extraView, "extraView");
                    if (!((ArrayList) this.a).contains(extraView)) {
                        ((ArrayList) this.a).add(extraView);
                    }
                    size -= extraView.getMeasuredHeight();
                }
                if (i5 == -1) {
                    i6 = 1073741824;
                }
                parent.onMeasureChild(child, i, i2, View.MeasureSpec.makeMeasureSpec(size, i6), i4);
                return true;
            }
        }
        return false;
    }
}
