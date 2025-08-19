package com.ss.android.ugc.aweme.im.share.sharelist;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DisableNestScrollBehavior<T extends View> extends BottomSheetBehavior<T> {
    public final List<WeakReference<View>> a = new ArrayList();

    public final void LJFF(View view) {
        if (view instanceof RecyclerView) {
            ((ArrayList) this.a).add(new WeakReference(view));
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, T child, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        ((ArrayList) this.a).clear();
        LJFF(parent);
        return super.onLayoutChild(parent, child, i);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, T child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        int x = (int) event.getX();
        int y = (int) event.getY();
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            View view = (View) ((Reference) it.next()).get();
            if (view != null && parent.isPointInChildBounds(view, x, y) && (view.canScrollVertically(1) || view.canScrollVertically(-1))) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(parent, child, event);
    }
}
