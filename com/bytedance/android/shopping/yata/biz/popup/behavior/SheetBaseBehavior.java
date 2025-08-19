package com.bytedance.android.shopping.yata.biz.popup.behavior;

import X.C212663184c;
import X.C212665184e;
import X.InterfaceC212666184f;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class SheetBaseBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final /* synthetic */ int g = 0;
    public boolean a;
    public InterfaceC212666184f b;
    public boolean c;
    public boolean d;
    public final C212663184c e;
    public final C212665184e f;

    public void setPeekHeight(int i) {
    }

    public void setState(int i) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.184e] */
    public SheetBaseBehavior() {
        this.a = true;
        this.e = new C212663184c(this);
        this.f = new Object() { // from class: X.184e
        };
    }

    public final String LJFF(ViewGroup parent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Resources resources = parent.getResources();
        if (parent.getId() != -1 && resources != null) {
            String resourceEntryName = resources.getResourceEntryName(parent.getId());
            if (!Intrinsics.areEqual("commerce_design_bottom_sheet", resourceEntryName)) {
                Intrinsics.checkNotNull(resourceEntryName);
                return resourceEntryName;
            }
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                return LJFF((ViewGroup) childAt);
            }
            if (childAt.getId() != -1) {
                Intrinsics.checkNotNull(resources);
                String resourceEntryName2 = resources.getResourceEntryName(childAt.getId());
                Intrinsics.checkNotNullExpressionValue(resourceEntryName2, "getResourceEntryName(...)");
                return resourceEntryName2;
            }
        }
        return "";
    }

    public final View findScrollingChild(View view) {
        View childAt;
        View viewFindScrollingChild;
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        int i = 0;
        if (view instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) view;
            int currentItem = viewPager.getCurrentItem();
            int childCount = viewPager.getChildCount();
            while (i < childCount) {
                childAt = viewPager.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                try {
                    Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(layoutParams2);
                    if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Number) obj).intValue()) {
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.y.biz.po.beh.she7", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            childAt = null;
            if (childAt == null || (viewFindScrollingChild = findScrollingChild(childAt)) == null || viewFindScrollingChild.getVisibility() != 0) {
                return null;
            }
            return viewFindScrollingChild;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount2 = viewGroup.getChildCount();
            while (i < childCount2) {
                View viewFindScrollingChild2 = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild2 != null) {
                    return viewFindScrollingChild2;
                }
                i++;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.184e] */
    public SheetBaseBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.e = new C212663184c(this);
        this.f = new Object() { // from class: X.184e
        };
    }
}
