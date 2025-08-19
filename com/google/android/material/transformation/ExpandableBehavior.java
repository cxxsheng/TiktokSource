package com.google.android.material.transformation;

import X.C0XNK;
import X.C1077710e2g;
import android.content.Context;
import android.os.Trace;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.expandable.ExpandableWidget;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.List;

/* loaded from: classes18.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    public int currentState;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    public abstract boolean onExpandedStateChange(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior() {
    }

    private boolean didStateChange(boolean z) {
        if (z) {
            int i = this.currentState;
            if (i != 0 && i != 2) {
                return false;
            }
            return true;
        }
        if (this.currentState != 1) {
            return false;
        }
        return true;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExpandableWidget findExpandableWidget(CoordinatorLayout coordinatorLayout, View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i = 0; i < size; i++) {
            View view2 = dependencies.get(i);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    public static <T extends ExpandableBehavior> T from(View view, Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
            if (behavior instanceof ExpandableBehavior) {
                return cls.cast(behavior);
            }
            throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i;
        ExpandableWidget expandableWidget = (ExpandableWidget) view2;
        if (didStateChange(expandableWidget.isExpanded())) {
            if (expandableWidget.isExpanded()) {
                i = 1;
            } else {
                i = 2;
            }
            this.currentState = i;
            return onExpandedStateChange((View) expandableWidget, view, expandableWidget.isExpanded(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, final View view, int i) {
        final ExpandableWidget expandableWidgetFindExpandableWidget;
        final int i2;
        if (!ViewCompat.isLaidOut(view) && (expandableWidgetFindExpandableWidget = findExpandableWidget(coordinatorLayout, view)) != null && didStateChange(expandableWidgetFindExpandableWidget.isExpanded())) {
            if (expandableWidgetFindExpandableWidget.isExpanded()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            this.currentState = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.transformation.ExpandableBehavior.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    return com_google_android_material_transformation_ExpandableBehavior$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public boolean com_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this);
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    if (expandableBehavior.currentState == i2) {
                        ExpandableWidget expandableWidget = expandableWidgetFindExpandableWidget;
                        expandableBehavior.onExpandedStateChange((View) expandableWidget, view, expandableWidget.isExpanded(), false);
                    }
                    return false;
                }

                public static boolean com_google_android_material_transformation_ExpandableBehavior$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(AnonymousClass1 anonymousClass1) {
                    boolean zCom_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___ = anonymousClass1.com_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___();
                    if (!zCom_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___) {
                        String strCheckClassName = OnPreDrawLancet.checkClassName(anonymousClass1.getClass().getName());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("predraw false ");
                        sb.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i3 = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i3 + 1;
                            if (i3 % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("OnPreDrawLancet ");
                                sb3.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return zCom_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___;
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return zCom_google_android_material_transformation_ExpandableBehavior$1__onPreDraw$___twin___;
                }
            });
            return false;
        }
        return false;
    }
}
