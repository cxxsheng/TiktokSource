package com.bytedance.android.shopping.feed.fragment;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CustomNestedRollingChildBehavior extends BottomSheetBehavior<View> {
    public final Field a;
    public View b;

    public CustomNestedRollingChildBehavior() {
        this(null, null);
    }

    public final void LJFF(RecyclerView recyclerView) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.b = recyclerView;
            Field field = this.a;
            if (field != null) {
                field.set(this, new WeakReference(recyclerView));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.fra.CustomNestedRollingChildBehavior", "updateNestedScrollingChildRef", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    public CustomNestedRollingChildBehavior(Context context, AttributeSet attributeSet) throws NoSuchFieldException, SecurityException {
        super(context, attributeSet);
        try {
            Field declaredField = BottomSheetBehavior.class.getDeclaredField("nestedScrollingChildRef");
            declaredField.setAccessible(true);
            this.a = declaredField;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.fra.CustomNestedRollingChildBehavior", "<i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, View child, int i) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        boolean zOnLayoutChild = super.onLayoutChild(parent, child, i);
        View view = this.b;
        if (view != null) {
            try {
                Field field = this.a;
                if (field != null) {
                    field.set(this, new WeakReference(view));
                    return zOnLayoutChild;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.fra.CustomNestedRollingChildBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere();
            }
        }
        return zOnLayoutChild;
    }
}
