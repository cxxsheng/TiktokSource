package com.ss.android.ugc.aweme.profile.tab;

import X.C0XNL;
import X.C10HV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ProfileRecyclerView extends RecyclerView implements C10HV {
    public int a;
    public boolean b;
    public boolean c;

    public boolean getCanLoadLatest() {
        return this.c;
    }

    public boolean getCanLoadMore() {
        return this.b;
    }

    public int getCannotScrollHeightAtTop() {
        return this.a;
    }

    public int getMaxScrollSizeInY() {
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        RecyclerView.LayoutManager layoutManager2;
        View childAt2;
        int spanCount;
        int itemCount;
        if (getChildCount() <= 0 || (layoutManager = getLayoutManager()) == null || (childAt = layoutManager.getChildAt(0)) == null || (layoutManager2 = getLayoutManager()) == null || (childAt2 = layoutManager2.getChildAt(getChildCount() - 1)) == null) {
            return 0;
        }
        int height = childAt.getHeight();
        RecyclerView.LayoutManager layoutManager3 = getLayoutManager();
        if (layoutManager3 instanceof GridLayoutManager) {
            spanCount = ((GridLayoutManager) layoutManager3).getSpanCount();
        } else {
            spanCount = 1;
        }
        if (layoutManager3 instanceof StaggeredGridLayoutManager) {
            spanCount = ((StaggeredGridLayoutManager) layoutManager3).getSpanCount();
        }
        Integer[] numArr = new Integer[3];
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        numArr[0] = Integer.valueOf((itemCount / spanCount) * height);
        numArr[1] = Integer.valueOf(childAt2.getBottom());
        numArr[2] = Integer.valueOf(childAt2.getBottom() - childAt.getTop());
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) numArr));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.C10HV
    public void setCanLoadLatest(boolean z) {
        this.c = z;
    }

    @Override // X.C10HV
    public void setCanLoadMore(boolean z) {
        this.b = z;
    }

    public void setCannotScrollHeightAtTop(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ProfileRecyclerView", "com_ss_android_ugc_aweme_profile_tab_ProfileRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ProfileRecyclerView", "com_ss_android_ugc_aweme_profile_tab_ProfileRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProfileRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
    }
}
