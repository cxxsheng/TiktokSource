package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C0T36;
import X.C0XNL;
import X.C1371290lgC;
import X.C1371380lgL;
import X.C1371430lgQ;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class TextSelectFontStyleGridLayout extends C1371290lgC {
    public ScrollView l;

    /* renamed from: m, reason: collision with root package name */
    public C1371430lgQ f9676m;
    public C1371430lgQ n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextSelectFontStyleGridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1371290lgC
    public final void LJ() {
        List<C1371430lgQ> mFontTextViewList = this.c;
        Intrinsics.checkNotNullExpressionValue(mFontTextViewList, "mFontTextViewList");
        for (C1371430lgQ c1371430lgQ : mFontTextViewList) {
            c1371430lgQ.setBackground(0);
            c1371430lgQ.LIZIZ();
        }
        ScrollView scrollView = this.l;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView = null;
        }
        scrollView.scrollTo(0, 0);
    }

    @Override // X.C1371290lgC
    public final void LJFF() {
        String strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(this.g);
        List<C1371430lgQ> mFontTextViewList = this.c;
        Intrinsics.checkNotNullExpressionValue(mFontTextViewList, "mFontTextViewList");
        for (C1371430lgQ c1371430lgQ : mFontTextViewList) {
            if (strLIZLLL != null && strLIZLLL.length() != 0 && Intrinsics.areEqual(strLIZLLL, c1371430lgQ.getTag())) {
                if (c1371430lgQ.LIZJ() || c1371430lgQ.getFontData().LJIILJJIL) {
                    c1371430lgQ.setBackground(1);
                }
            } else {
                c1371430lgQ.setBackground(0);
            }
            c1371430lgQ.LIZIZ();
        }
    }

    @Override // X.C1371290lgC, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.TextSelectFontStyleGridLayout", "com_ss_android_ugc_aweme_editSticker_text_view_TextSelectFontStyleGridLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1371290lgC
    public final void LIZLLL(int i) {
        float fDip2Px;
        this.g = i;
        GridLayout gridLayout = new GridLayout(getContext());
        gridLayout.setColumnCount(4);
        gridLayout.setClipToPadding(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gridLayout, new FrameLayout.LayoutParams(-1, -2));
        this.f = gridLayout;
        ScrollView scrollView = new ScrollView(getContext());
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.setClipToPadding(false);
        if (i == 6) {
            Context context = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fDip2Px = UIUtils.dip2Px(context, 8.0f);
        } else {
            Context context2 = scrollView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            fDip2Px = UIUtils.dip2Px(context2, 12.0f);
        }
        int i2 = (int) fDip2Px;
        if (i == 6) {
            scrollView.setPadding(i2, i2, i2, 80);
        } else {
            scrollView.setPadding(i2, i2, i2, i2);
        }
        scrollView.addView(this.f);
        this.l = scrollView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ScrollView scrollView2 = this.l;
        if (scrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
            scrollView2 = null;
        }
        addView(scrollView2, layoutParams);
    }

    @Override // X.C1371290lgC
    public final C1371430lgQ LIZIZ(int i, C1371380lgL c1371380lgL) {
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        C1371430lgQ c1371430lgQLIZIZ = super.LIZIZ(i, c1371380lgL);
        GridLayout.LayoutParams layoutParams3 = new GridLayout.LayoutParams();
        Context context = c1371430lgQLIZIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        layoutParams3.width = 0;
        layoutParams3.columnSpec = GridLayout.spec(Integer.MIN_VALUE, GridLayout.FILL, 1.0f);
        layoutParams3.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1371430lgQLIZIZ, layoutParams3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1371430lgQLIZIZ, R.id._3ol_res_0x7f0ac0a8);
        ViewGroup.LayoutParams layoutParams4 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        }
        if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4) != null) {
            layoutParams2.rightMargin = 0;
            layoutParams2.setMarginEnd(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1371430lgQLIZIZ, R.id.u7g);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
            layoutParams.width = -2;
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
        }
        return c1371430lgQLIZIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextSelectFontStyleGridLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        final C1371430lgQ c1371430lgQ = this.f9676m;
        if (c1371430lgQ != null) {
            ScrollView scrollView = this.l;
            if (scrollView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                scrollView = null;
            }
            TimonTransmit.android_view_View_post(scrollView, new Runnable() { // from class: X.0lgF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (c1371430lgQ.getTop() > 0) {
                        ScrollView scrollView2 = this.l;
                        if (scrollView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                            scrollView2 = null;
                        }
                        scrollView2.scrollTo(0, c1371430lgQ.getTop());
                    }
                }
            });
            this.f9676m = null;
        }
    }
}
