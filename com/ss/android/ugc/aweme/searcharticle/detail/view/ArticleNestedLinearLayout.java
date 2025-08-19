package com.ss.android.ugc.aweme.searcharticle.detail.view;

import X.C0XNL;
import X.C105Y;
import X.InterfaceC1226770hv6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ArticleNestedLinearLayout extends LinearLayout implements NestedScrollingParent3 {
    public final int a;
    public final NestedScrollingParentHelper b;
    public final NestedViewHelper c;
    public int d;
    public View e;
    public Integer f;
    public boolean g;
    public boolean h;
    public final ArrayList<InterfaceC1226770hv6> i;

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return (i & 2) != 0;
    }

    public static final class NestedViewHelper {
        public int LIZ = -1;
        public int LIZIZ = -1;
        public int LIZJ = -1;
        public final HashMap<NestedViewType, View> LIZLLL = new HashMap<>();
        public final HashMap<Integer, NestedViewType> LJ = new HashMap<>();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class NestedViewType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ NestedViewType[] $VALUES;
            public static final NestedViewType BOTTOM;
            public static final NestedViewType MID;
            public static final NestedViewType TOP;

            public static EnumEntries<NestedViewType> getEntries() {
                return $ENTRIES;
            }

            public static NestedViewType[] values() {
                return (NestedViewType[]) $VALUES.clone();
            }

            static {
                NestedViewType nestedViewType = new NestedViewType("TOP", 0);
                TOP = nestedViewType;
                NestedViewType nestedViewType2 = new NestedViewType("MID", 1);
                MID = nestedViewType2;
                NestedViewType nestedViewType3 = new NestedViewType("BOTTOM", 2);
                BOTTOM = nestedViewType3;
                NestedViewType[] nestedViewTypeArr = {nestedViewType, nestedViewType2, nestedViewType3};
                $VALUES = nestedViewTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(nestedViewTypeArr);
            }

            public static NestedViewType valueOf(String str) {
                return (NestedViewType) Enum.valueOf(NestedViewType.class, str);
            }

            public NestedViewType(String str, int i) {
            }
        }

        public final void LIZ(View child, View target) {
            NestedViewType nestedViewType;
            Intrinsics.checkNotNullParameter(child, "child");
            Intrinsics.checkNotNullParameter(target, "target");
            int iHashCode = child.hashCode();
            if (iHashCode == this.LIZ) {
                nestedViewType = NestedViewType.TOP;
            } else if (iHashCode == this.LIZIZ) {
                nestedViewType = NestedViewType.MID;
            } else if (iHashCode != this.LIZJ) {
                return;
            } else {
                nestedViewType = NestedViewType.BOTTOM;
            }
            if (nestedViewType != null) {
                this.LJ.put(Integer.valueOf(target.hashCode()), nestedViewType);
                this.LIZLLL.put(nestedViewType, target);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.i.clear();
        NestedViewHelper nestedViewHelper = this.c;
        nestedViewHelper.LJ.clear();
        nestedViewHelper.LIZLLL.clear();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() == this.a) {
            LIZIZ();
        } else {
            if (getChildCount() <= this.a) {
                return;
            }
            getChildCount();
        }
    }

    public final void LIZ() {
        NestedScrollView nestedScrollView;
        stopNestedScroll();
        NestedViewHelper nestedViewHelper = this.c;
        NestedViewHelper.NestedViewType type = NestedViewHelper.NestedViewType.TOP;
        nestedViewHelper.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        View view = nestedViewHelper.LIZLLL.get(type);
        if (view != null && (view instanceof NestedScrollView) && (nestedScrollView = (NestedScrollView) view) != null) {
            nestedScrollView.stopNestedScroll();
            nestedScrollView.fling(0);
            if (nestedScrollView.canScrollVertically(1)) {
                nestedScrollView.fullScroll(130);
            }
        }
        scrollTo(0, this.d);
        this.g = true;
    }

    public final void LIZIZ() {
        if (getChildCount() != this.a) {
            return;
        }
        NestedViewHelper nestedViewHelper = this.c;
        nestedViewHelper.getClass();
        nestedViewHelper.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).hashCode();
        nestedViewHelper.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1).hashCode();
        nestedViewHelper.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2).hashCode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            nestedViewHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
    }

    public final void setCollapseTop(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.searcharticle.de.v.ArticleNestedLinearLayout", "com_ss_android_ugc_aweme_searcharticle_detail_view_ArticleNestedLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.b.onStopNestedScroll(target, i);
    }

    public final void LIZLLL(int i, int[] iArr) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
        scrollBy(0, i);
        iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArticleNestedLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        setOrientation(1);
        setMotionEventSplittingEnabled(false);
        this.b = new NestedScrollingParentHelper(this);
        this.c = new NestedViewHelper();
        this.i = new ArrayList<>();
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.d;
        if (i2 > i3) {
            i2 = i3;
        }
        super.scrollTo(i, i2);
        Iterator<InterfaceC1226770hv6> it = this.i.iterator();
        while (it.hasNext()) {
            InterfaceC1226770hv6 next = it.next();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            next.LLLLZIL();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        super.onMeasure(i, i2);
        if (getChildCount() == this.a) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams().height = -2;
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 3);
            int measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5.getMeasuredHeight();
            int size = View.MeasureSpec.getSize(i2);
            if (measuredHeight2 < size) {
                this.d = 0;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getLayoutParams().height = size;
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, i, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compute Height: ");
                sb.append(measuredHeight2);
                sb.append(" < ");
                sb.append(getMeasuredHeight());
                C105Y.LIZ(this, StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("compute Height: ");
                sb2.append(measuredHeight2);
                sb2.append(" > ");
                sb2.append(getMeasuredHeight());
                C105Y.LIZ(this, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("totalExpect: ");
                sb3.append(size);
                C105Y.LIZ(this, StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("header view: ");
                sb4.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight());
                C105Y.LIZ(this, StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("bottom view: ");
                sb5.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight());
                C105Y.LIZ(this, StringBuilderCache.release(sb5));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight() >= size) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getLayoutParams().height = size;
                    measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4, i, i2);
                    measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getMeasuredHeight();
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight() >= size) {
                    measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt4.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3.getMeasuredHeight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt5.getMeasuredHeight();
                } else {
                    measuredHeight = measuredHeight2 - size;
                }
                this.d = measuredHeight;
                if (measuredHeight < 0) {
                    this.d = 0;
                }
            }
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            int i3 = this.d;
            if (iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY > i3) {
                scrollTo(0, i3);
            }
            if (this.g) {
                scrollTo(0, this.d);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        NestedScrollingChild2 nestedScrollingChild2;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        View view = this.e;
        if (view != null && !Intrinsics.areEqual(target, view)) {
            KeyEvent.Callback callback = this.e;
            if ((callback instanceof NestedScrollingChild2) && (nestedScrollingChild2 = (NestedScrollingChild2) callback) != null) {
                Integer num = this.f;
                Intrinsics.checkNotNull(num);
                nestedScrollingChild2.stopNestedScroll(num.intValue());
            }
        }
        this.e = target;
        this.f = Integer.valueOf(i2);
        this.c.LIZ(child, target);
        this.g = false;
        this.b.onNestedScrollAccepted(child, target, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005e, code lost:
    
        if (r5.canScrollVertically(1) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r5, int r6, int r7, int[] r8) {
        /*
            r4 = this;
            boolean r0 = r4.h
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout$NestedViewHelper r1 = r4.c
            r1.getClass()
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.HashMap<java.lang.Integer, com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout$NestedViewHelper$NestedViewType> r1 = r1.LJ
            int r0 = r5.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout$NestedViewHelper$NestedViewType r0 = (com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout.NestedViewHelper.NestedViewType) r0
            r3 = -1
            if (r0 == 0) goto L3d
            int[] r1 = X.C1226780hv7.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r1 = 1
            if (r2 == r1) goto L58
            r0 = 2
            if (r2 == r0) goto L4a
            r0 = 3
            if (r2 != r0) goto L3d
            if (r6 <= 0) goto L3e
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            int r0 = r4.d
            if (r1 < r0) goto L46
        L3d:
            return
        L3e:
            if (r6 >= 0) goto L3d
            boolean r0 = r5.canScrollVertically(r3)
            if (r0 != 0) goto L3d
        L46:
            r4.LIZLLL(r6, r8)
            return
        L4a:
            if (r7 == 0) goto L54
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            int r0 = r4.d
            if (r1 >= r0) goto L3d
        L54:
            r4.LIZLLL(r6, r8)
            return
        L58:
            if (r6 <= 0) goto L71
            boolean r0 = r5.canScrollVertically(r1)
            if (r0 == 0) goto L79
        L60:
            boolean r0 = r5.canScrollVertically(r1)
            if (r0 == 0) goto L3d
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            if (r0 <= 0) goto L3d
            r0 = 0
            r4.scrollTo(r0, r0)
            return
        L71:
            if (r6 >= 0) goto L7d
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)
            if (r0 <= 0) goto L3d
        L79:
            r4.LIZLLL(r6, r8)
            return
        L7d:
            if (r6 <= 0) goto L3d
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout.LIZJ(android.view.View, int, int, int[]):void");
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        LIZIZ();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        LIZJ(target, i2, i3, consumed);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        LIZJ(target, i4, i5, consumed);
    }
}
