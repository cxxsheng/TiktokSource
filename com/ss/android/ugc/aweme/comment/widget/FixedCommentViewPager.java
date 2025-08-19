package com.ss.android.ugc.aweme.comment.widget;

import X.C0XNL;
import X.C1053000dOp;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.views.RtlViewPager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FixedCommentViewPager extends RtlViewPager {
    public boolean d;

    public final boolean getScrollEnable() {
        return this.d;
    }

    public final void setScrollEnable(boolean z) {
        this.d = z;
    }

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.d && super.onInterceptTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.w.FixedCommentViewPager", "com_ss_android_ugc_aweme_comment_widget_FixedCommentViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.RtlViewPager, androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.d && super.onTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.w.FixedCommentViewPager", "com_ss_android_ugc_aweme_comment_widget_FixedCommentViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedCommentViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        Object tag;
        int left;
        int right;
        Integer numValueOf;
        Integer numValueOf2;
        int right2;
        Integer numValueOf3;
        Integer numValueOf4;
        super.onLayout(z, i, i2, i3, i4);
        if (getChildCount() > 1 && (getAdapter() instanceof FragmentPagerAdapter)) {
            PagerAdapter adapter = getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type androidx.fragment.app.FragmentPagerAdapter");
            FragmentPagerAdapter fragmentPagerAdapter = (FragmentPagerAdapter) adapter;
            View view = fragmentPagerAdapter.getItem(0).getView();
            if (view != null) {
                tag = view.getTag();
            } else {
                tag = null;
            }
            if (tag instanceof String) {
                Object tag2 = view.getTag();
                Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.String");
                if (TextUtils.equals((String) tag2, "comment_list_page")) {
                    int count = fragmentPagerAdapter.getCount();
                    for (int i5 = 1; i5 < count; i5++) {
                        View view2 = fragmentPagerAdapter.getItem(i5).getView();
                        View view3 = fragmentPagerAdapter.getItem(i5 - 1).getView();
                        if (view2 != null) {
                            left = view2.getLeft();
                        } else {
                            left = 0;
                        }
                        if (view3 != null) {
                            right = view3.getRight();
                        } else {
                            right = 0;
                        }
                        if (left < right) {
                            if (view2 != null) {
                                numValueOf = Integer.valueOf(view2.getLeft());
                                numValueOf2 = Integer.valueOf(view2.getRight());
                            } else {
                                numValueOf = null;
                                numValueOf2 = null;
                            }
                            if (view3 != null) {
                                right2 = view3.getRight();
                            } else {
                                right2 = 0;
                            }
                            if (view2 != null) {
                                view2.layout(right2, view2.getTop(), view2.getMeasuredWidth() + right2, view2.getBottom());
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Comment ViewPager => child(");
                            sb.append(i5);
                            sb.append(") before fix: {");
                            sb.append(numValueOf);
                            sb.append(", ");
                            sb.append(numValueOf2);
                            sb.append("}, after fix: {");
                            if (view2 != null) {
                                numValueOf3 = Integer.valueOf(view2.getLeft());
                            } else {
                                numValueOf3 = null;
                            }
                            sb.append(numValueOf3);
                            sb.append(", ");
                            if (view2 != null) {
                                numValueOf4 = Integer.valueOf(view2.getRight());
                            } else {
                                numValueOf4 = null;
                            }
                            sb.append(numValueOf4);
                            sb.append("} = Strategy 0");
                            C1053000dOp.LJFF(StringBuilderCache.release(sb));
                        }
                    }
                    return;
                }
            }
            C1053000dOp.LJI("Comment ViewPager => child(0) is not CommentList = Strategy 0 ");
        }
    }
}
