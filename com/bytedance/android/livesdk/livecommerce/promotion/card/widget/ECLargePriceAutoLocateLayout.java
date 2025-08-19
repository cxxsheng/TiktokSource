package com.bytedance.android.livesdk.livecommerce.promotion.card.widget;

import X.C0XNL;
import X.C2215008fJ;
import X.C2215108fK;
import Y.AComparatorS9S0010000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ECLargePriceAutoLocateLayout extends LinearLayout {
    public AutoLocateMode a;
    public int b;
    public List<? extends Pair<? extends View, Boolean>> c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AutoLocateMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoLocateMode[] $VALUES;
        public static final AutoLocateMode CUSTOM_MODE;
        public static final AutoLocateMode DEFAULT_MODE;
        public static final AutoLocateMode HIDE_MODE;
        public static final AutoLocateMode REVERSE_MODE;

        public static EnumEntries<AutoLocateMode> getEntries() {
            return $ENTRIES;
        }

        public static AutoLocateMode[] values() {
            return (AutoLocateMode[]) $VALUES.clone();
        }

        static {
            AutoLocateMode autoLocateMode = new AutoLocateMode("HIDE_MODE", 0);
            HIDE_MODE = autoLocateMode;
            AutoLocateMode autoLocateMode2 = new AutoLocateMode("REVERSE_MODE", 1);
            REVERSE_MODE = autoLocateMode2;
            AutoLocateMode autoLocateMode3 = new AutoLocateMode("CUSTOM_MODE", 2);
            CUSTOM_MODE = autoLocateMode3;
            AutoLocateMode autoLocateMode4 = new AutoLocateMode("DEFAULT_MODE", 3);
            DEFAULT_MODE = autoLocateMode4;
            AutoLocateMode[] autoLocateModeArr = {autoLocateMode, autoLocateMode2, autoLocateMode3, autoLocateMode4};
            $VALUES = autoLocateModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoLocateModeArr);
        }

        public static AutoLocateMode valueOf(String str) {
            return (AutoLocateMode) Enum.valueOf(AutoLocateMode.class, str);
        }

        public AutoLocateMode(String str, int i) {
        }
    }

    public final void setCustomHideSequence(List<? extends Pair<? extends View, Boolean>> list) {
        this.a = AutoLocateMode.CUSTOM_MODE;
        this.c = list;
    }

    public final void setMode(AutoLocateMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.a = mode;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2215108fK(context, attrs);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C2215108fK(context, attrs);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECLargePriceAutoLocateLayout", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECLargePriceAutoLocateLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        int i;
        int i2;
        int iIntValue;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int childCount = getChildCount();
        if (childCount > 1) {
            int i4 = 1;
            do {
                View childAt = getChildAt(i4 - 1);
                View childAt2 = getChildAt(i4);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout.LayoutParams");
                C2215108fK c2215108fK = (C2215108fK) layoutParams;
                if (z) {
                    i = c2215108fK.LIZIZ;
                } else {
                    i = c2215108fK.LIZ;
                }
                ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout.LayoutParams");
                C2215108fK c2215108fK2 = (C2215108fK) layoutParams2;
                if (z) {
                    i2 = c2215108fK2.LIZIZ;
                } else {
                    i2 = c2215108fK2.LIZ;
                }
                if (i2 < i) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(ViewKt.getChildren(this));
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS9S0010000_4(z, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        View view = (View) it.next();
                        if (!z && view.getTag() == null) {
                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                                i3 = marginLayoutParams.leftMargin;
                            } else {
                                i3 = 0;
                            }
                            view.setTag(Integer.valueOf(i3));
                        }
                        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.promotion.card.widget.ECLargePriceAutoLocateLayout.LayoutParams");
                        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                        if (z) {
                            Object tag = view.getTag();
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                            iIntValue = ((Integer) tag).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        layoutParams5.leftMargin = iIntValue;
                        addView(view);
                    }
                    return;
                }
                i4++;
            } while (i4 < childCount);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECLargePriceAutoLocateLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount;
        View childAt;
        int i3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Pair<? extends View, Boolean> pair;
        int size = View.MeasureSpec.getSize(i);
        this.b = -1;
        if (this.a == AutoLocateMode.CUSTOM_MODE) {
            List<? extends Pair<? extends View, Boolean>> list = this.c;
            if (list != null) {
                childCount = list.size();
            } else {
                childCount = 0;
            }
        } else {
            childCount = getChildCount();
        }
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            if (this.a == AutoLocateMode.CUSTOM_MODE) {
                List<? extends Pair<? extends View, Boolean>> list2 = this.c;
                if (list2 != null && (pair = list2.get(i6)) != null) {
                    childAt = pair.getFirst();
                }
            } else {
                childAt = getChildAt(i6);
            }
            if (childAt != null && childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                int measuredWidth = childAt.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    i3 = marginLayoutParams2.leftMargin;
                } else {
                    i3 = 0;
                }
                int i7 = measuredWidth + i3;
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    i4 = marginLayoutParams.rightMargin;
                } else {
                    i4 = 0;
                }
                int i8 = i7 + i4;
                if (i8 > ((size - getPaddingLeft()) - getPaddingRight()) - i5) {
                    this.b = i6;
                    int i9 = C2215008fJ.LIZ[this.a.ordinal()];
                    if (i9 != 1) {
                        if (i9 == 2 && getOrientation() != 1) {
                            LIZ(false);
                            setOrientation(1);
                        }
                    } else if (getOrientation() != 0) {
                        LIZ(true);
                        setOrientation(0);
                    }
                    super.onMeasure(i, i2);
                    return;
                }
                i5 += i8;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
            }
        }
        if (getOrientation() != 0) {
            LIZ(true);
            setOrientation(0);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLargePriceAutoLocateLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        this.a = AutoLocateMode.HIDE_MODE;
        this.b = -1;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        List<? extends Pair<? extends View, Boolean>> list;
        Object second;
        Object next;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onLayout(z, i, i2, i3, i4);
        AutoLocateMode autoLocateMode = this.a;
        if (autoLocateMode == AutoLocateMode.HIDE_MODE) {
            for (int childCount = getChildCount() - 1; childCount > 0; childCount--) {
                View childAt = getChildAt(childCount);
                if (childAt.getVisibility() != 8) {
                    int i6 = this.b;
                    if (i6 >= 0 && i6 <= childCount) {
                        childAt.layout(childAt.getLeft(), childAt.getTop(), childAt.getLeft(), childAt.getBottom());
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        if (autoLocateMode == AutoLocateMode.CUSTOM_MODE && (list = this.c) != null && this.b > 0) {
            int size = list.size() - this.b;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).getFirst());
            }
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(arrayList, size);
            int childCount2 = getChildCount();
            int i7 = 0;
            boolean z2 = false;
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                Iterator<T> it2 = list.iterator();
                while (true) {
                    second = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((Pair) next).getFirst(), childAt2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null) {
                    second = pair.getSecond();
                }
                if (listTakeLast.contains(childAt2) && Intrinsics.areEqual(second, Boolean.TRUE)) {
                    int right = childAt2.getRight() - childAt2.getLeft();
                    Intrinsics.checkNotNull(childAt2);
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i5 = marginLayoutParams.leftMargin;
                    } else {
                        i5 = 0;
                    }
                    i7 += right + i5;
                    childAt2.layout(childAt2.getLeft(), childAt2.getTop(), childAt2.getLeft(), childAt2.getBottom());
                    z2 = true;
                } else if (z2) {
                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    childAt2.layout(childAt2.getLeft() - i7, childAt2.getTop() - (childAt2.getMeasuredHeight() - (childAt2.getBottom() - childAt2.getTop())), (childAt2.getRight() - i7) + (childAt2.getMeasuredWidth() - (childAt2.getRight() - childAt2.getLeft())), childAt2.getBottom());
                }
            }
        }
    }
}
