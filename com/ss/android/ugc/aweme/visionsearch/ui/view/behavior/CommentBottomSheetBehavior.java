package com.ss.android.ugc.aweme.visionsearch.ui.view.behavior;

import X.AbstractC1228810hyO;
import X.C1228770hyK;
import X.C619630OBy;
import X.RunnableC1228780hyL;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class CommentBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final float a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public ViewDragHelper k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f13692m;
    public boolean n;
    public int o;
    public WeakReference<V> p;
    public WeakReference<View> q;
    public AbstractC1228810hyO r;
    public VelocityTracker s;

    /* renamed from: t, reason: collision with root package name */
    public int f13693t;
    public int u;
    public boolean v;
    public final boolean w;
    public float x;
    public final C1228770hyK y;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0hyK] */
    public CommentBottomSheetBehavior() {
        this.j = 4;
        this.w = true;
        this.y = new ViewDragHelper.Callback() { // from class: X.0hyK
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                int i;
                int i2;
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                if (commentBottomSheetBehavior.h) {
                    i = commentBottomSheetBehavior.o;
                    i2 = commentBottomSheetBehavior.f;
                } else {
                    i = commentBottomSheetBehavior.g;
                    i2 = commentBottomSheetBehavior.f;
                }
                return i - i2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                int i2 = commentBottomSheetBehavior.j;
                if (i2 == 1 || commentBottomSheetBehavior.v) {
                    return false;
                }
                if ((i2 == 3 && commentBottomSheetBehavior.f13693t == i && (weakReference = commentBottomSheetBehavior.q) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.p) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i, int i2) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i, int i2) {
                int i3;
                int i4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clampViewPositionVertical ");
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                int i5 = commentBottomSheetBehavior.f;
                if (commentBottomSheetBehavior.h) {
                    i3 = commentBottomSheetBehavior.o;
                } else {
                    i3 = commentBottomSheetBehavior.g;
                }
                sb.append(MathUtils.clamp(i, i5, i3));
                StringBuilderCache.release(sb);
                CommentBottomSheetBehavior commentBottomSheetBehavior2 = this.LIZ;
                int i6 = commentBottomSheetBehavior2.f;
                if (commentBottomSheetBehavior2.h) {
                    i4 = commentBottomSheetBehavior2.o;
                } else {
                    i4 = commentBottomSheetBehavior2.g;
                }
                return MathUtils.clamp(i, i6, i4);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int top;
                int i = 3;
                if (f2 < 0.0f) {
                    top = this.LIZ.f;
                } else {
                    CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                    if (commentBottomSheetBehavior.h && commentBottomSheetBehavior.shouldHide(view, f2)) {
                        CommentBottomSheetBehavior commentBottomSheetBehavior2 = this.LIZ;
                        if (commentBottomSheetBehavior2.w) {
                            top = commentBottomSheetBehavior2.o;
                        } else {
                            top = view.getTop();
                        }
                        i = !this.LIZ.e ? 5 : 4;
                    } else {
                        if (f2 == 0.0f) {
                            int top2 = view.getTop();
                            if (Math.abs(top2 - this.LIZ.f) < Math.abs(top2 - this.LIZ.g)) {
                                top = this.LIZ.f;
                            } else {
                                top = this.LIZ.g;
                            }
                        } else {
                            top = this.LIZ.g;
                        }
                    }
                }
                if (this.LIZ.k.settleCapturedViewAt(view.getLeft(), top)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1228780hyL(this.LIZ, view, i));
                } else {
                    this.LIZ.setStateInternal(i);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void setStateInternal(int i) {
        AbstractC1228810hyO abstractC1228810hyO;
        if (this.j == i) {
            return;
        }
        this.j = i;
        V v = this.p.get();
        if (v != null && (abstractC1228810hyO = this.r) != null) {
            abstractC1228810hyO.LIZIZ(v, i);
        }
    }

    public final void dispatchOnSlide(int i) {
        V v = this.p.get();
        if (v != null && this.r != null) {
            System.currentTimeMillis();
            if (i > this.g) {
                this.r.LIZ(v, (r3 - i) / (this.o - r3));
            } else {
                this.r.LIZ(v, (r3 - i) / (r3 - this.f));
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.c) {
                this.c = true;
            } else {
                return;
            }
        } else {
            if (!this.c && this.b == i) {
                return;
            }
            this.c = false;
            this.b = Math.max(0, i);
            this.g = this.o - i;
        }
        if (this.j == 4 && (weakReference = this.p) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final View findScrollingChild(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewFindScrollingChild;
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        int i = 0;
        if (view instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) view;
            Field field = C619630OBy.LIZ;
            int currentItem = viewPager.getCurrentItem();
            while (true) {
                if (i < viewPager.getChildCount()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewPager, i);
                    ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    try {
                        int iIntValue = ((Integer) C619630OBy.LIZ.get(layoutParams)).intValue();
                        if (!layoutParams.LIZ && currentItem == iIntValue) {
                            break;
                        }
                        i++;
                    } catch (IllegalAccessException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.uti.ViewPagerUtils", "gcuv", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                    break;
                }
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewFindScrollingChild = findScrollingChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                return viewFindScrollingChild;
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            while (i < childCount) {
                View viewFindScrollingChild2 = findScrollingChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                if (viewFindScrollingChild2 != null) {
                    return viewFindScrollingChild2;
                }
                i++;
            }
        }
        return null;
    }

    public final void setState(final int i) {
        if (i == this.j) {
            return;
        }
        WeakReference<V> weakReference = this.p;
        if (weakReference == null) {
            if (i == 4 || i == 3 || (this.h && i == 5)) {
                this.j = i;
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0hyN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.c.startSettlingAnimation(v, i);
                }
            });
        } else {
            startSettlingAnimation(v, i);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0hyM
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new CommentBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new CommentBottomSheetBehavior.SavedState(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final CommentBottomSheetBehavior.SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new CommentBottomSheetBehavior.SavedState(parcel, classLoader);
            }
        };
        public final int a;

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), this.j);
    }

    public boolean shouldHide(View view, float f) {
        if (this.i) {
            return true;
        }
        if (this.e) {
            this.e = false;
            return false;
        }
        if (view.getTop() >= this.g && Math.abs((view.getTop() + (f * 0.1f)) - this.g) / this.b > 0.5f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0hyK] */
    public CommentBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.j = 4;
        this.w = true;
        this.y = new ViewDragHelper.Callback() { // from class: X.0hyK
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                int i2;
                int i22;
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                if (commentBottomSheetBehavior.h) {
                    i2 = commentBottomSheetBehavior.o;
                    i22 = commentBottomSheetBehavior.f;
                } else {
                    i2 = commentBottomSheetBehavior.g;
                    i22 = commentBottomSheetBehavior.f;
                }
                return i2 - i22;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                Reference reference;
                WeakReference<View> weakReference;
                View view2;
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                int i22 = commentBottomSheetBehavior.j;
                if (i22 == 1 || commentBottomSheetBehavior.v) {
                    return false;
                }
                if ((i22 == 3 && commentBottomSheetBehavior.f13693t == i2 && (weakReference = commentBottomSheetBehavior.q) != null && (view2 = weakReference.get()) != null && view2.canScrollVertically(-1)) || (reference = this.LIZ.p) == null || reference.get() != view) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i2, int i22) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i2, int i22) {
                int i3;
                int i4;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clampViewPositionVertical ");
                CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                int i5 = commentBottomSheetBehavior.f;
                if (commentBottomSheetBehavior.h) {
                    i3 = commentBottomSheetBehavior.o;
                } else {
                    i3 = commentBottomSheetBehavior.g;
                }
                sb.append(MathUtils.clamp(i2, i5, i3));
                StringBuilderCache.release(sb);
                CommentBottomSheetBehavior commentBottomSheetBehavior2 = this.LIZ;
                int i6 = commentBottomSheetBehavior2.f;
                if (commentBottomSheetBehavior2.h) {
                    i4 = commentBottomSheetBehavior2.o;
                } else {
                    i4 = commentBottomSheetBehavior2.g;
                }
                return MathUtils.clamp(i2, i6, i4);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                int top;
                int i2 = 3;
                if (f2 < 0.0f) {
                    top = this.LIZ.f;
                } else {
                    CommentBottomSheetBehavior commentBottomSheetBehavior = this.LIZ;
                    if (commentBottomSheetBehavior.h && commentBottomSheetBehavior.shouldHide(view, f2)) {
                        CommentBottomSheetBehavior commentBottomSheetBehavior2 = this.LIZ;
                        if (commentBottomSheetBehavior2.w) {
                            top = commentBottomSheetBehavior2.o;
                        } else {
                            top = view.getTop();
                        }
                        i2 = !this.LIZ.e ? 5 : 4;
                    } else {
                        if (f2 == 0.0f) {
                            int top2 = view.getTop();
                            if (Math.abs(top2 - this.LIZ.f) < Math.abs(top2 - this.LIZ.g)) {
                                top = this.LIZ.f;
                            } else {
                                top = this.LIZ.g;
                            }
                        } else {
                            top = this.LIZ.g;
                        }
                    }
                }
                if (this.LIZ.k.settleCapturedViewAt(view.getLeft(), top)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new RunnableC1228780hyL(this.LIZ, view, i2));
                } else {
                    this.LIZ.setStateInternal(i2);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i2, int i22, int i3, int i4) {
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            setPeekHeight(i);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.h = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.i = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.a = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void startSettlingAnimation(View view, int i) {
        int i2;
        if (i == 4) {
            i2 = this.g;
        } else if (i == 3) {
            i2 = this.f;
        } else if (this.h && i == 5) {
            i2 = this.o;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (this.k.smoothSlideViewTo(view, view.getLeft(), i2)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new RunnableC1228780hyL(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.j = i;
        } else {
            this.j = 4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        int iMax;
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            ViewCompat.setFitsSystemWindows(v, true);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i);
        this.o = coordinatorLayout.getHeight();
        if (this.c) {
            if (this.d == 0) {
                this.d = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            iMax = Math.max(this.d, this.o - ((coordinatorLayout.getWidth() * 9) / 16));
        } else {
            iMax = this.b;
        }
        int iMax2 = Math.max(0, this.o - v.getHeight());
        this.f = iMax2;
        int iMax3 = Math.max(this.o - iMax, iMax2);
        this.g = iMax3;
        int i2 = this.j;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, this.f);
        } else if (this.h && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.o);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, iMax3);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top - v.getTop());
        }
        if (this.k == null) {
            this.k = ViewDragHelper.create(coordinatorLayout, this.y);
        }
        this.p = new WeakReference<>(v);
        this.q = new WeakReference<>(findScrollingChild(v));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.View r12) {
        /*
            r9 = this;
            int r1 = r11.getTop()
            int r0 = r9.f
            r5 = 3
            if (r1 != r0) goto Ld
            r9.setStateInternal(r5)
            return
        Ld:
            java.lang.ref.WeakReference<android.view.View> r0 = r9.q
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r0.get()
            if (r12 != r0) goto L3c
            boolean r0 = r9.n
            if (r0 == 0) goto L3c
            int r0 = r9.f13692m
            r6 = 0
            if (r0 <= 0) goto L41
            int r2 = r9.f
        L22:
            androidx.customview.widget.ViewDragHelper r1 = r9.k
            int r0 = r11.getLeft()
            boolean r0 = r1.smoothSlideViewTo(r11, r0, r2)
            if (r0 == 0) goto L3d
            r0 = 2
            r9.setStateInternal(r0)
            X.0hyL r0 = new X.0hyL
            r0.<init>(r9, r11, r5)
            androidx.core.view.ViewCompat.postOnAnimation(r11, r0)
        L3a:
            r9.n = r6
        L3c:
            return
        L3d:
            r9.setStateInternal(r5)
            goto L3a
        L41:
            boolean r0 = r9.h
            if (r0 == 0) goto L60
            android.view.VelocityTracker r2 = r9.s
            r1 = 1000(0x3e8, float:1.401E-42)
            float r0 = r9.a
            r2.computeCurrentVelocity(r1, r0)
            android.view.VelocityTracker r1 = r9.s
            int r0 = r9.f13693t
            float r0 = r1.getYVelocity(r0)
            boolean r0 = r9.shouldHide(r11, r0)
            if (r0 == 0) goto L60
            int r2 = r9.o
            r5 = 5
            goto L22
        L60:
            int r0 = r9.f13692m
            r7 = 4599075939470750515(0x3fd3333333333333, double:0.3)
            if (r0 != 0) goto L86
            int r2 = r11.getTop()
            int r0 = r9.g
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r9.f
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            double r2 = (double) r0
            double r0 = (double) r1
            double r0 = r0 * r7
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 >= 0) goto Lb0
            int r2 = r9.f
            goto L22
        L86:
            int r2 = r11.getTop()
            int r1 = r9.f13692m
            r0 = -60
            if (r1 >= r0) goto L93
            int r2 = r9.g
            goto Lb2
        L93:
            int r0 = r9.g
            int r0 = r2 - r0
            int r1 = java.lang.Math.abs(r0)
            int r0 = r9.f
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            double r3 = (double) r0
            double r1 = (double) r1
            double r1 = r1 * r7
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lad
            int r2 = r9.f
            goto L22
        Lad:
            int r2 = r9.g
            goto Lb2
        Lb0:
            int r2 = r9.g
        Lb2:
            r5 = 4
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.visionsearch.ui.view.behavior.CommentBottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.j == 1 && actionMasked == 0) {
            return true;
        }
        if (actionMasked == 2 && v.getTop() >= this.o - this.b && this.e) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.k;
        if (viewDragHelper != null) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked != 3 && actionMasked != 1) {
            if (actionMasked == 0) {
                this.f13693t = -1;
                VelocityTracker velocityTracker = this.s;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.s = null;
                }
            }
        } else {
            this.e = false;
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        if (actionMasked == 2 && !this.l && Math.abs(this.u - motionEvent.getY()) > this.k.getTouchSlop()) {
            this.k.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.l;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i) {
        this.f13692m = 0;
        this.n = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.q;
        if (weakReference != null && view == weakReference.get()) {
            if (this.j != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr) {
        WeakReference<View> weakReference = this.q;
        if (weakReference == null || view != weakReference.get()) {
            return;
        }
        int top = v.getTop();
        int i3 = top - i2;
        if (top >= this.o - this.b && this.e) {
            return;
        }
        if (i2 > 0) {
            int i4 = this.f;
            if (i3 < i4) {
                int i5 = top - i4;
                iArr[1] = i5;
                ViewCompat.offsetTopAndBottom(v, -i5);
                setStateInternal(3);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        } else if (i2 < 0 && !view.canScrollVertically(-1)) {
            int i6 = this.g;
            if (i3 > i6 && !this.h) {
                int i7 = top - i6;
                iArr[1] = i7;
                ViewCompat.offsetTopAndBottom(v, -i7);
                setStateInternal(4);
            } else {
                iArr[1] = i2;
                ViewCompat.offsetTopAndBottom(v, -i2);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v.getTop());
        this.f13692m = i2;
        this.n = true;
    }
}
