package com.ss.android.ugc.aweme.tools.beauty.views;

import X.C0XNL;
import X.C1366610lYe;
import X.C1827270xXe;
import X.C1827280xXf;
import X.C1827820xYX;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BeautyResourceImageTextView extends C1827820xYX {
    public static final /* synthetic */ int V0 = 0;
    public C1827280xXf L0;
    public final ImageView P0;

    public static final class Builder extends C1827270xXe {
        public int dotTopMargin;
        public boolean isDefaultTextWidth;
        public boolean isSupportImageDisableTint;
        public int selectDotColorRes;
        public int textColorUnSelected;

        public final int getSelectDotColorRes() {
            return this.selectDotColorRes;
        }

        public final int getTextColorUnSelected() {
            return this.textColorUnSelected;
        }

        public final boolean isDefaultTextWidth() {
            return this.isDefaultTextWidth;
        }

        public final boolean isSupportImageDisableTint() {
            return this.isSupportImageDisableTint;
        }

        @Override // X.C1827270xXe
        public BeautyResourceImageTextView build() {
            C1827280xXf c1827280xXf = new C1827280xXf();
            c1827280xXf.LIZ = isCircle();
            c1827280xXf.LIZIZ = getRoundRadius();
            c1827280xXf.LIZJ = getImageWidth();
            c1827280xXf.LIZLLL = getImageHeight();
            c1827280xXf.LJ = getPlaceHolderRes();
            c1827280xXf.LJFF = getEnableText();
            c1827280xXf.LJII = getTextMarginTop();
            c1827280xXf.LJIIIIZZ = getTextMarginBottom();
            c1827280xXf.LJIIIZ = getTextColorSelected();
            c1827280xXf.LJIIJ = isTextMarquee();
            c1827280xXf.LJIIJJI = getEnableBorder();
            c1827280xXf.LJIIL = getBorderWidth();
            c1827280xXf.LJIILIIL = getBorderPadding();
            c1827280xXf.LJIILJJIL = getBorderColorRes();
            c1827280xXf.LJIILL = getDotColorRes();
            c1827280xXf.LJIILLIIL = getDotWidth();
            c1827280xXf.LJIIZILJ = this.dotTopMargin;
            c1827280xXf.LJIJ = this.selectDotColorRes;
            c1827280xXf.LJIJI = this.textColorUnSelected;
            c1827280xXf.LJIJJ = getRoundRadiusForIcon();
            c1827280xXf.LJIJJLI = this.isDefaultTextWidth;
            c1827280xXf.LJIL = this.isSupportImageDisableTint;
            c1827280xXf.LJI = getTextSize();
            return new BeautyResourceImageTextView(getContext(), c1827280xXf);
        }

        public final void setDefaultTextWidth(boolean z) {
            this.isDefaultTextWidth = z;
        }

        public final void setSelectDotColorRes(int i) {
            this.selectDotColorRes = i;
        }

        public final void setSupportImageDisableTint(boolean z) {
            this.isSupportImageDisableTint = z;
        }

        public final void setTextColorUnSelected(int i) {
            this.textColorUnSelected = i;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.dotTopMargin = 8;
            this.selectDotColorRes = R.color.white;
            this.textColorUnSelected = R.color.white;
            this.isSupportImageDisableTint = true;
        }
    }

    public final C1827280xXf getConfig() {
        return this.L0;
    }

    public final void setConfig(C1827280xXf c1827280xXf) {
        Intrinsics.checkNotNullParameter(c1827280xXf, "<set-?>");
        this.L0 = c1827280xXf;
    }

    public final void setEnableUI(boolean z) {
        LJIILIIL(z, false);
    }

    private final void setIconEnableUi(boolean z) {
        if (z) {
            getImageView().clearColorFilter();
        } else {
            getImageView().setColorFilter(R.color.__res_0x7f0603a7, PorterDuff.Mode.DST_IN);
        }
    }

    @Override // X.C1827820xYX
    public final View LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iDip2Px, iDip2Px);
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        return view;
    }

    public final void setTextEnableUi(boolean z) throws Resources.NotFoundException {
        Resources resources;
        int i;
        if (z) {
            resources = getResources();
            i = this.L0.LJIJI;
        } else {
            resources = getResources();
            i = R.color.__res_0x7f0603a7;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
        TextView textView = getTextView();
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    @Override // X.C1827820xYX
    public final View LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.L0.LJIJJLI) {
            return super.LJII(context);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C1366610lYe.LIZIZ(context), -2);
        StyleTextView styleTextView = new StyleTextView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView, layoutParams);
        styleTextView.setGravity(17);
        return styleTextView;
    }

    @Override // X.C1827820xYX
    public final void LJIIJJI(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (z) {
            View dotView = getDotView();
            if (dotView != null) {
                layoutParams = dotView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = 81;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams2.topMargin = (int) UIUtils.dip2Px(context, this.L0.LJIIZILJ);
            View dotView2 = getDotView();
            if (dotView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dotView2, layoutParams2);
            }
        }
        super.LJIIJJI(z);
    }

    @Override // X.C1827820xYX, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.BeautyResourceImageTextView", "com_ss_android_ugc_aweme_tools_beauty_views_BeautyResourceImageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1827820xYX
    public void setCustomSelected(boolean z) throws Resources.NotFoundException {
        Resources resources;
        int i;
        super.setCustomSelected(z);
        if (z) {
            resources = getResources();
            i = this.L0.LJIIIZ;
        } else {
            resources = getResources();
            i = this.L0.LJIJI;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i);
        TextView textView = getTextView();
        if (textView != null) {
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(boolean r6, boolean r7) {
        /*
            r5 = this;
            X.0xXf r0 = r5.L0
            boolean r0 = r0.LJIL
            if (r0 == 0) goto L9
            r5.setIconEnableUi(r6)
        L9:
            if (r7 == 0) goto L49
            if (r6 == 0) goto L58
            android.content.res.Resources r1 = r5.getResources()
            X.0xXf r0 = r5.L0
            int r0 = r0.LJIJ
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
        L19:
            android.view.View r3 = r5.getDotView()
            if (r3 == 0) goto L48
            X.0QZ3 r2 = new X.0QZ3
            r2.<init>()
            r0 = 1
            r2.LIZLLL(r0)
            r2.LIZIZ(r4)
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0xXf r0 = r5.L0
            int r0 = r0.LJIILLIIL
            float r0 = (float) r0
            float r0 = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            r2.LJ(r4, r0)
            android.graphics.drawable.GradientDrawable r0 = r2.LIZ()
            r3.setBackground(r0)
        L48:
            return
        L49:
            if (r6 == 0) goto L58
            android.content.res.Resources r1 = r5.getResources()
            X.0xXf r0 = r5.L0
            int r0 = r0.LJIILL
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            goto L19
        L58:
            android.content.res.Resources r1 = r5.getResources()
            r0 = 2131100583(0x7f0603a7, float:1.7813552E38)
            int r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.beauty.views.BeautyResourceImageTextView.LJIILIIL(boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautyResourceImageTextView(Context context, C1827280xXf config) throws Resources.NotFoundException {
        super(context, config.LIZ, config.LIZIZ, config.LIZJ, config.LIZLLL, 0, 0, config.LJ, config.LJFF, 0, 0, config.LJII, config.LJIIIIZZ, 0, 0, config.LJIIIZ, 0, false, config.LJIIJ, config.LJIIJJI, config.LJIIL, config.LJIILJJIL, config.LJIILL, config.LJIILLIIL, config.LJIJJ, false, false, true, config.LJIILIIL, config.LJI, false, false, false, false, false, false, false, false, null, false, -972881920, 255);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.L0 = config;
        LIZJ(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mxa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.P0 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
