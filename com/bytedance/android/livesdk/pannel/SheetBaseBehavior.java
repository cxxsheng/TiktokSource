package com.bytedance.android.livesdk.pannel;

import X.AnonymousClass1847;
import X.AnonymousClass1849;
import X.C184F;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class SheetBaseBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public AnonymousClass1847 b;
    public boolean c;
    public AnonymousClass1849 d;
    public C184F e;

    public void setPeekHeight(int i) {
    }

    public void setState(int i) {
    }

    public SheetBaseBehavior() {
        this.d = new AnonymousClass1849() { // from class: X.184X
            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZJ(MotionEvent motionEvent) {
                return false;
            }
        };
        this.e = new C184F() { // from class: X.184W
            @Override // X.C184F
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184F
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean inIgnoreArea(MotionEvent motionEvent) {
                return false;
            }
        };
    }

    public final String LJFF(ViewGroup viewGroup) throws Resources.NotFoundException {
        Resources resources = viewGroup.getResources();
        if (viewGroup.getId() != -1 && resources != null) {
            String idStr = resources.getResourceEntryName(viewGroup.getId());
            if (!Intrinsics.areEqual("ttlive_design_bottom_sheet", idStr)) {
                Intrinsics.checkExpressionValueIsNotNull(idStr, "idStr");
                return idStr;
            }
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = viewGroup.getChildAt(i);
            if (child instanceof ViewGroup) {
                return LJFF((ViewGroup) child);
            }
            Intrinsics.checkExpressionValueIsNotNull(child, "child");
            if (child.getId() != -1) {
                if (resources == null) {
                    Intrinsics.throwNpe();
                }
                String resourceEntryName = resources.getResourceEntryName(child.getId());
                Intrinsics.checkExpressionValueIsNotNull(resourceEntryName, "resources!!.getResourceEntryName(child.id)");
                return resourceEntryName;
            }
        }
        return "";
    }

    public final View findScrollingChild(View view) {
        View child;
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
                child = viewPager.getChildAt(i);
                Intrinsics.checkExpressionValueIsNotNull(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                if (layoutParams != null) {
                    ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                    try {
                        Field positionF = layoutParams2.getClass().getDeclaredField("position");
                        Intrinsics.checkExpressionValueIsNotNull(positionF, "positionF");
                        positionF.setAccessible(true);
                        Object obj = positionF.get(layoutParams2);
                        if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Integer) obj).intValue()) {
                            break;
                        }
                        i++;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.pannel.she7", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type android.support.v4.view.ViewPager.LayoutParams");
                }
            }
            child = null;
            if (child == null || (viewFindScrollingChild = findScrollingChild(child)) == null || viewFindScrollingChild.getVisibility() != 0) {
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

    public SheetBaseBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new AnonymousClass1849() { // from class: X.184X
            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.AnonymousClass1849
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.AnonymousClass1849
            public final /* synthetic */ boolean LIZJ(MotionEvent motionEvent) {
                return false;
            }
        };
        this.e = new C184F() { // from class: X.184W
            @Override // X.C184F
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184F
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184F
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184F
            public final boolean inIgnoreArea(MotionEvent motionEvent) {
                return false;
            }
        };
    }
}
