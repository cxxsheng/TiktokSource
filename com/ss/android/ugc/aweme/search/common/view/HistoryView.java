package com.ss.android.ugc.aweme.search.common.view;

import X.C0OBA;
import X.C0OBI;
import X.C0XNL;
import X.C617360O3f;
import X.C938603ev;
import Y.ACListenerS27S0200000_14;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.FlowLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.common.view.HistoryChip;
import com.ss.android.ugc.aweme.search.common.view.HistoryView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class HistoryView extends FlowLayout {
    public static final int c = (int) C938603ev.LIZ(4);
    public static final int d = (int) C938603ev.LIZ(8);
    public static final int e = (int) C938603ev.LIZ(8);
    public C0OBA a;
    public boolean b;

    public final C0OBA getActionListener() {
        return this.a;
    }

    public final int getHistoryChipCount() {
        return getChildCount();
    }

    public final void LIZIZ() {
        setChipsAllClosable(false);
        LJ(false);
        requestLayout();
    }

    public final void LIZLLL() {
        if (this.b) {
            return;
        }
        LJ(true);
        setChipsAllClosable(true);
    }

    public final View getLastVisibleChild() {
        int childCount;
        if (getChildCount() != 0 && (childCount = getChildCount()) >= 0) {
            while (true) {
                int i = childCount - 1;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, childCount);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
                if (i < 0) {
                    break;
                }
                childCount = i;
            }
        }
        return null;
    }

    public final int getVisibleChildCount() {
        int i = 0;
        if (getChildCount() == 0) {
            return 0;
        }
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                    i++;
                }
                if (i2 == childCount) {
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public final void setActionListener(C0OBA c0oba) {
        this.a = c0oba;
    }

    private final void setupChip(HistoryChip historyChip) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(historyChip, new View.OnLongClickListener() { // from class: X.0520
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass0520.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass0520 anonymousClass0520, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass0520.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.HistoryView$setupChip$1", "com_ss_android_ugc_aweme_search_common_view_HistoryView$setupChip$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                anonymousClass0520.a.LIZLLL();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(historyChip, new ACListenerS27S0200000_14(this, historyChip, 22));
    }

    public final void LJ(boolean z) {
        if (this.b == z) {
            return;
        }
        if (z) {
            C0OBA c0oba = this.a;
            if (c0oba != null) {
                c0oba.LIZJ();
            }
        } else {
            C0OBA c0oba2 = this.a;
            if (c0oba2 != null) {
                c0oba2.LIZIZ();
            }
        }
        this.b = z;
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.HistoryView", "com_ss_android_ugc_aweme_search_common_view_HistoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setChipsAllClosable(boolean z) {
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C617360O3f) && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (Object) null)) {
                    if (z) {
                        C617360O3f c617360O3f = (C617360O3f) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                        c617360O3f.setVisibility(0);
                        TextView textView = c617360O3f.getChip().b;
                        if (textView != null) {
                            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(textView, 0, 0, R.drawable.__res_0x7f0855a8, 0);
                            textView.requestLayout();
                        }
                    } else {
                        TextView textView2 = ((C617360O3f) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getChip().b;
                        if (textView2 != null) {
                            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(textView2, 0, 0, 0, 0);
                            textView2.requestLayout();
                        }
                    }
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final int LIZJ(HistoryChip historyChip) {
        int childCount;
        String str;
        if (getChildCount() != 0 && (childCount = getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C617360O3f) {
                    String str2 = null;
                    if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (Object) null)) {
                        C0OBI history = ((C617360O3f) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getChip().getHistory();
                        if (history != null) {
                            str = history.LIZLLL;
                        } else {
                            str = null;
                        }
                        C0OBI history2 = historyChip.getHistory();
                        if (history2 != null) {
                            str2 = history2.LIZLLL;
                        }
                        if (Intrinsics.areEqual(str, str2)) {
                            return i;
                        }
                    }
                }
                if (i == childCount) {
                    break;
                }
                i++;
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        setLineSpacing(e);
        setItemSpacing(d);
    }

    public final void LIZ(C0OBI history, int i) {
        Intrinsics.checkNotNullParameter(history, "history");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HistoryChip historyChip = new HistoryChip(context, HistoryChip.Style.TEXT, i);
        historyChip.setHistory(history);
        setupChip(historyChip);
        Context context2 = historyChip.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View c617360O3f = new C617360O3f(context2, historyChip);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i2 = c;
        layoutParams.setMargins(0, 0, i2, i2);
        addView(c617360O3f, 0, layoutParams);
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int paddingLeft;
        int paddingRight;
        int marginStart;
        int marginEnd;
        boolean z3;
        if (getChildCount() == 0) {
            return;
        }
        int i5 = 0;
        int i6 = 1;
        if (ViewCompat.getLayoutDirection(this) == 1) {
            z2 = true;
            paddingLeft = getPaddingRight();
            paddingRight = getPaddingLeft();
        } else {
            z2 = false;
            paddingLeft = getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int paddingTop = getPaddingTop();
        int i7 = (i3 - i) - paddingRight;
        int childCount = getChildCount();
        Object obj = null;
        int i8 = 0;
        int i9 = 1;
        int measuredWidth = paddingLeft;
        int lineSpacing = paddingTop;
        View view = null;
        while (true) {
            if (i8 >= childCount) {
                break;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i8);
            if (this.b && Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, obj)) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i5);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
            } else {
                marginStart = 0;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
            } else {
                marginEnd = 0;
            }
            int measuredWidth2 = measuredWidth + marginStart + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
            if (!isSingleLine() && measuredWidth2 > i7 && measuredWidth > 0) {
                z3 = true;
                i9++;
                measuredWidth = paddingLeft;
                lineSpacing = paddingTop + getLineSpacing();
            } else {
                z3 = false;
            }
            if (i8 == getChildCount() - i6 && Intrinsics.areEqual((Object) null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, getChildCount() - 1))) {
                if (i9 > 3 && (i9 != 4 || !z3)) {
                    break;
                }
            } else {
                if (i9 > 3) {
                    break;
                }
                int measuredWidth3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                obj = null;
                if (Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, (Object) null) && view != null) {
                    measuredWidth3 = view.getBottom() - view.getTop();
                    measuredHeight = measuredWidth3;
                }
                int i10 = measuredWidth + marginStart;
                int i11 = measuredWidth3 + i10;
                paddingTop = measuredHeight + lineSpacing;
                if (z2) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i7 - i11, lineSpacing, (i7 - measuredWidth) - marginStart, paddingTop);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i10, lineSpacing, i11, paddingTop);
                }
                measuredWidth += marginStart + marginEnd + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + getItemSpacing();
                i8++;
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                i6 = 1;
                i5 = 0;
            }
        }
        IntProgression intProgressionReversed = RangesKt___RangesKt.reversed(RangesKt___RangesKt.until(i8, getChildCount()));
        int first = intProgressionReversed.getFirst();
        int last = intProgressionReversed.getLast();
        int step = intProgressionReversed.getStep();
        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, first);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof C617360O3f) && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, (Object) null) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                }
                if (first == last) {
                    break;
                } else {
                    first += step;
                }
            }
        }
        requestLayout();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OB9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int height;
                View lastVisibleChild = this.a.getLastVisibleChild();
                if (lastVisibleChild != null) {
                    height = lastVisibleChild.getBottom();
                } else {
                    height = this.a.getHeight();
                }
                if (height != 0) {
                    int i12 = HistoryView.c;
                    int i13 = height + HistoryView.e;
                    if (i13 != 0 && i13 != this.a.getLayoutParams().height) {
                        ViewGroup.LayoutParams layoutParams3 = this.a.getLayoutParams();
                        layoutParams3.height = i13;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams3);
                    }
                }
            }
        });
    }
}
