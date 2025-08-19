package com.bytedance.ies.dmt.ui.common.views;

import X.C0XNL;
import X.C1463605hP;
import X.C1485705ky;
import X.C1CRF;
import X.C1CRG;
import X.C831790WdK;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes43.dex */
public class CommonItemView extends RelativeLayout {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean a;
    public boolean b;
    public TextView c;
    public DmtTextView d;
    public DmtTextView e;
    public SimpleDraweeView f;
    public AutoRTLImageView g;
    public ViewGroup h;
    public ViewGroup i;
    public DuxBadgeView j;
    public DmtSettingSwitch k;
    public CharSequence l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f7577m;
    public CharSequence n;
    public CharSequence o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7578t;
    public int u;
    public boolean v;
    public int w;
    public int x;
    public float y;
    public int z;

    public CommonItemView() {
        throw null;
    }

    public int getColorDesc() {
        return this.D;
    }

    public int getColorLeft() {
        return this.B;
    }

    public int getColorRight() {
        return this.C;
    }

    public SimpleDraweeView getIvwLeft() {
        return this.f;
    }

    public ImageView getIvwRight() {
        return this.g;
    }

    public int getResLeft() {
        return this.z;
    }

    public int getResRight() {
        return this.A;
    }

    public int getRightUIMode() {
        return this.w;
    }

    public DmtSettingSwitch getSwitchRight() {
        return this.k;
    }

    public CharSequence getTextDesc() {
        return this.n;
    }

    public CharSequence getTextLeft() {
        return this.l;
    }

    public CharSequence getTextRight() {
        return this.f7577m;
    }

    public TextView getTvwDesc() {
        return this.e;
    }

    public TextView getTvwLeft() {
        return this.c;
    }

    public TextView getTvwRight() {
        return this.d;
    }

    public ViewGroup getVgLeftContainer() {
        return this.i;
    }

    public ViewGroup getVgRightContainer() {
        return this.h;
    }

    public final boolean LJIIIZ() {
        DmtSettingSwitch dmtSettingSwitch = this.k;
        if (dmtSettingSwitch == null) {
            return false;
        }
        return dmtSettingSwitch.isChecked();
    }

    public int getBadgeViewMode() {
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView != null) {
            return duxBadgeView.getMode();
        }
        return 0;
    }

    public int getDotMode() {
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView != null) {
            return duxBadgeView.getMode();
        }
        return 0;
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.com.vie3.com337", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZ() {
        if (this.j == null) {
            DuxBadgeView duxBadgeView = new DuxBadgeView(getContext());
            this.j = duxBadgeView;
            int i = this.G;
            if (i != 0) {
                duxBadgeView.setBadgeColor(i);
            }
            addView(this.j, new RelativeLayout.LayoutParams(-2, -2));
        }
    }

    public final void LJFF() {
        DmtTextView dmtTextView;
        this.r = false;
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView == null) {
            return;
        }
        duxBadgeView.hide();
        int i = this.x;
        if ((i == 3 || i == 2) && (dmtTextView = this.d) != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtTextView.getLayoutParams();
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginEnd(0);
            this.a = true;
        }
    }

    public void LJIIIIZZ() {
        this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pvo);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pvr);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id._3mg_res_0x7f0ac053);
        this.f = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.nut);
        this.c.setBreakStrategy(0);
        LIZJ();
    }

    private void LJIIJJI() {
        int i;
        if (this.n == null) {
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.e == null) {
            DmtTextView dmtTextView2 = new DmtTextView(getContext());
            this.e = dmtTextView2;
            dmtTextView2.setLineSpacing(UIUtils.dip2Px(getContext(), 2.0f), 1.0f);
            DmtTextView dmtTextView3 = this.e;
            if (this.v) {
                i = 2;
            } else {
                i = 1;
            }
            dmtTextView3.setTextSize(i, 13.0f);
            this.e.setTextColor(this.D);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
            layoutParams.leftMargin = (int) this.y;
            layoutParams.addRule(3, R.id.pvo);
            addView(this.e, layoutParams);
            this.e.setBreakStrategy(0);
        }
        this.e.setText(this.n);
        this.e.setVisibility(0);
        this.b = true;
    }

    public final void LIZIZ() {
        Context context;
        int i;
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.l)) {
                sb.append(this.l);
            }
            if (!TextUtils.isEmpty(this.f7577m)) {
                sb.append(this.f7577m);
            }
            DmtSettingSwitch dmtSettingSwitch = this.k;
            if (dmtSettingSwitch != null && dmtSettingSwitch.getVisibility() == 0) {
                if (this.k.isChecked()) {
                    context = getContext();
                    i = R.string.__res_0x7f111ef5;
                } else {
                    context = getContext();
                    i = R.string.__res_0x7f111ef4;
                }
                sb.append(context.getString(i));
                sb.append(getContext().getString(R.string.__res_0x7f111ef7));
            }
            if (!TextUtils.isEmpty(this.n)) {
                sb.append(this.n);
            }
            String string = sb.toString();
            this.o = string;
            setContentDescription(string);
        }
    }

    public final void LJIILL() {
        int i;
        LIZ();
        int i2 = this.x;
        if (i2 != 3 && i2 != 2) {
            if (!this.l.equals(this.c.getText())) {
                this.j.setVisibility(0);
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.l);
                spannableStringBuilder.append((CharSequence) " ");
                C1CRF c1crf = new C1CRF();
                c1crf.a = new C1CRG(this);
                spannableStringBuilder.setSpan(c1crf, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                this.c.setText(spannableStringBuilder);
            }
        } else {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
            layoutParams.addRule(21);
            layoutParams.addRule(10);
            int measuredHeight = this.h.getMeasuredHeight();
            if (measuredHeight == 0) {
                measuredHeight = this.c.getLineHeight();
            }
            if (this.x == 3) {
                layoutParams.topMargin = (measuredHeight - this.j.getMeasuredHeight()) / 2;
            } else {
                layoutParams.topMargin = 0;
            }
            if (this.w == 1) {
                int iLIZLLL = (int) (LIZLLL(this.h) + UIUtils.dip2Px(getContext(), 8.0f));
                layoutParams.rightMargin = iLIZLLL;
                layoutParams.setMarginEnd(iLIZLLL);
            } else {
                AutoRTLImageView autoRTLImageView = this.g;
                if (autoRTLImageView != null && autoRTLImageView.getVisibility() == 0) {
                    if (this.j.getMode() == 3) {
                        layoutParams.rightMargin = this.g.getMeasuredWidth() - 4;
                    } else {
                        layoutParams.rightMargin = this.g.getMeasuredWidth();
                    }
                } else {
                    layoutParams.rightMargin = 0;
                }
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                DmtTextView dmtTextView = this.d;
                if (dmtTextView != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtTextView.getLayoutParams();
                    if (this.j.getMode() == 3) {
                        i = 14;
                    } else {
                        i = 7;
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(getContext(), i + 4);
                    marginLayoutParams.rightMargin = iDip2Px;
                    marginLayoutParams.setMarginEnd(iDip2Px);
                    this.a = true;
                }
            }
        }
        this.r = true;
    }

    public final void LIZJ() {
        float fApplyDimension;
        int i = this.w;
        if (i == 1) {
            AutoRTLImageView autoRTLImageView = this.g;
            if (autoRTLImageView != null) {
                autoRTLImageView.setVisibility(8);
            }
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            if (this.k == null) {
                DmtSettingSwitch dmtSettingSwitch = new DmtSettingSwitch(getContext(), null);
                this.k = dmtSettingSwitch;
                dmtSettingSwitch.setId(R.id.zli);
                SceneContextHookUtil.setViewInvokePoint(dmtSettingSwitch, "com.bytedance.ies.dmt.ui.common.views.CommonItemView.setSwitchUI()");
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 36.0f), -2);
                layoutParams.addRule(15);
                this.k.setTrackRadius((int) UIUtils.dip2Px(getContext(), 42.0f));
                this.k.setEnableTouch(false);
                this.k.setTrackPadding((int) UIUtils.dip2Px(getContext(), 3.0f));
                this.k.setThumbDrawable(getResources().getDrawable(R.drawable.__res_0x7f087c17));
                this.k.setTrackTintList(LJ(getContext()));
                this.h.addView(this.k, layoutParams);
            }
            this.h.setVisibility(0);
            this.k.setVisibility(0);
        } else if (i == 0) {
            LJIIL();
        } else {
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.k);
                this.k = null;
                this.h.setVisibility(8);
            }
        }
        if (this.z == 0) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            if (this.E != 0) {
                this.f.setImageDrawable(C831790WdK.LIZ(getContext(), this.z, this.E));
            } else {
                this.f.setImageResource(this.z);
            }
        }
        if (this.v && LargeFontOptSettings.LIZ()) {
            ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
            Context context = getContext();
            if (context != null) {
                fApplyDimension = TypedValue.applyDimension(2, 20.0f, context.getResources().getDisplayMetrics());
            } else {
                fApplyDimension = 0.0f;
            }
            int i2 = (int) fApplyDimension;
            layoutParams2.width = i2;
            layoutParams2.height = i2;
        }
        this.c.setText(this.l);
        if (this.f7578t) {
            this.c.setTextSize(2, 14.0f);
        } else if (this.v) {
            this.c.setTextSize(2, 15.0f);
        } else {
            this.c.setTextSize(1, 15.0f);
        }
        this.c.setTextColor(this.B);
        LJIIJJI();
    }

    public final void LJIIL() {
        AutoRTLImageView autoRTLImageView;
        float f;
        DmtSettingSwitch dmtSettingSwitch = this.k;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setVisibility(8);
        }
        if (this.f7577m == null && this.A == 0) {
            this.h.setVisibility(8);
            return;
        }
        if (!this.s && this.g == null) {
            AutoRTLImageView autoRTLImageView2 = new AutoRTLImageView(getContext(), null);
            this.g = autoRTLImageView2;
            autoRTLImageView2.setId(R.id.nuv);
            SceneContextHookUtil.setViewInvokePoint(autoRTLImageView2, "com.bytedance.ies.dmt.ui.common.views.CommonItemView.setImageUI()");
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 20.0f);
            if (this.v && LargeFontOptSettings.LIZ()) {
                iDip2Px = (int) UIUtils.sp2px(getContext(), 20.0f);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iDip2Px, iDip2Px);
            layoutParams.addRule(21);
            layoutParams.addRule(15);
            Context context = getContext();
            if (this.f7578t) {
                f = 14.0f;
            } else {
                f = 15.0f;
            }
            double dSp2px = ((UIUtils.sp2px(context, f) - iDip2Px) * 0.5d) + UIUtils.dip2Px(getContext(), 4.0f);
            if (dSp2px > 0.0d) {
                layoutParams.topMargin = (int) dSp2px;
            }
            this.h.addView(this.g, layoutParams);
        }
        if (!this.s && (autoRTLImageView = this.g) != null) {
            int i = this.A;
            if (i != 0) {
                if (this.F != 0) {
                    this.g.setImageDrawable(C831790WdK.LIZ(getContext(), this.A, this.F));
                } else {
                    autoRTLImageView.setImageResource(i);
                }
                this.g.setVisibility(0);
            } else {
                autoRTLImageView.setVisibility(8);
            }
        }
        if (this.f7577m != null && this.d == null) {
            DmtTextView dmtTextView = new DmtTextView(getContext());
            this.d = dmtTextView;
            dmtTextView.setId(R.id._3mf_res_0x7f0ac052);
            SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.bytedance.ies.dmt.ui.common.views.CommonItemView.setImageUI()");
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(15);
            layoutParams2.addRule(16, R.id.nuv);
            this.d.setTextColor(this.C);
            this.d.setEllipsize(TextUtils.TruncateAt.END);
            int i2 = 1;
            this.d.setMaxLines(1);
            if (this.u == 0) {
                DmtTextView dmtTextView2 = this.d;
                if (this.v) {
                    i2 = 2;
                }
                dmtTextView2.setTextSize(i2, 15.0f);
            } else {
                DmtTextView dmtTextView3 = this.d;
                if (this.v) {
                    i2 = 2;
                }
                dmtTextView3.setTextSize(i2, 14.0f);
            }
            this.h.addView(this.d, layoutParams2);
        }
        CharSequence charSequence = this.f7577m;
        if (charSequence != null) {
            this.d.setText(charSequence);
            this.d.setTextColor(this.C);
            this.d.setVisibility(0);
        } else {
            DmtTextView dmtTextView4 = this.d;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
        }
        this.h.setVisibility(0);
    }

    public void setColorDesc(int i) {
        this.D = i;
    }

    public void setColorLeft(int i) {
        this.B = i;
    }

    public void setColorRight(int i) {
        this.C = i;
    }

    public void setHideRightIcon(boolean z) {
        this.s = z;
    }

    public void setLeftIconTint(int i) {
        this.E = i;
    }

    public void setResLeft(int i) {
        this.z = i;
    }

    public void setResRight(int i) {
        this.A = i;
    }

    public void setRightIconTint(int i) {
        this.F = i;
    }

    public void setRightTextSizeStyle(int i) {
        this.u = i;
    }

    public void setRightUIModeNotUpdateUI(int i) {
        this.w = i;
    }

    public void setShowYellowDot(boolean z) {
        this.r = z;
    }

    public void setSlideSettingStyle(boolean z) {
        this.f7578t = z;
    }

    public void setStyleInLargeFontMode(boolean z) {
        this.v = z;
    }

    public void setTextDesc(CharSequence charSequence) {
        this.n = charSequence;
    }

    public void setTextLeft(CharSequence charSequence) {
        this.l = charSequence;
    }

    public void setTextRight(CharSequence charSequence) {
        this.f7577m = charSequence;
    }

    public void setUseItemDefaultBackground(boolean z) {
        this.q = z;
    }

    public void setUseItemDefaultPadding(boolean z) {
        this.p = z;
    }

    public void setYellowDotMode(int i) {
        this.x = i;
    }

    public void setBackgroundAlpha(int i) {
        getBackground().setAlpha(i);
    }

    public void setBadgeColor(int i) {
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView != null) {
            duxBadgeView.setBadgeColor(i);
        }
    }

    public void setCount(int i) {
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView != null) {
            duxBadgeView.LJJIFFI(i);
        }
    }

    public void setLeftIcon(int i) {
        LJIILIIL(i, this.l);
    }

    public void setLeftText(CharSequence charSequence) {
        LJIILIIL(this.z, charSequence);
    }

    public void setLeftTextOnly(CharSequence charSequence) {
        this.l = charSequence;
        this.c.setText(charSequence);
    }

    public void setOnCheckedChangeListener(DmtSettingSwitch.OnCheckedChangeListener onCheckedChangeListener) {
        this.k.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public void setRightIconRes(int i) {
        LJIILJJIL(i, this.f7577m);
    }

    public void setRightText(CharSequence charSequence) {
        LJIILJJIL(this.A, charSequence);
    }

    public void setDesc(CharSequence charSequence) {
        this.n = charSequence;
        LJIIJJI();
        LIZIZ();
    }

    public void setDotMode(int i) {
        DuxBadgeView duxBadgeView = this.j;
        if (duxBadgeView != null) {
            duxBadgeView.setMode(i);
            this.j.setVisibility(0);
        }
    }

    public void setLeftIconImageUrl(String str) {
        this.f.setVisibility(0);
        this.f.setImageURI(str);
        this.a = true;
    }

    public void setRightUIMode(int i) {
        if (this.w == i) {
            return;
        }
        this.w = i;
        LIZJ();
    }

    public static ColorStateList LJ(Context context) {
        int i;
        Resources resources = context.getResources();
        if (C1485705ky.LIZIZ(context)) {
            i = R.color.__res_0x7f0607ee;
        } else {
            i = R.color.__res_0x7f060716;
        }
        return resources.getColorStateList(i);
    }

    public static int LIZLLL(ViewGroup viewGroup) {
        int measuredWidth = 0;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            measuredWidth = measuredWidth + childAt.getMeasuredWidth() + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
        }
        return measuredWidth;
    }

    public final void LJIIJ(Drawable drawable) {
        this.x = 3;
        LIZ();
        this.j.setMode(3);
        this.j.setText("!");
        if (drawable != null) {
            this.j.setBadgeBackground(drawable);
        }
        LJIILL();
        this.j.setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.com.vie3.com337", "com_bytedance_ies_dmt_ui_common_views_CommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setChecked(boolean z) {
        AccessibilityManager accessibilityManager;
        DmtSettingSwitch dmtSettingSwitch = this.k;
        if (dmtSettingSwitch == null) {
            return;
        }
        boolean zIsChecked = dmtSettingSwitch.isChecked();
        this.k.setChecked(z);
        LIZIZ();
        if (zIsChecked != z && (accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility")) != null && accessibilityManager.isEnabled() && isAccessibilityFocused()) {
            C1463605hP.LIZ(this.k, this.o);
        }
    }

    public void setCheckedWithoutAnimator(boolean z) {
        AccessibilityManager accessibilityManager;
        DmtSettingSwitch dmtSettingSwitch = this.k;
        if (dmtSettingSwitch == null) {
            return;
        }
        boolean zIsChecked = dmtSettingSwitch.isChecked();
        this.k.setCheckedWithoutAnimator(z);
        LIZIZ();
        if (zIsChecked != z && (accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility")) != null && accessibilityManager.isEnabled() && isAccessibilityFocused()) {
            C1463605hP.LIZ(this.k, this.o);
        }
    }

    public CommonItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void LJI(Context context, AttributeSet attributeSet) throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4401, this, true);
        LJII(context, attributeSet);
        LJIIIIZZ();
    }

    public void LJIILJJIL(int i, CharSequence charSequence) {
        this.f7577m = charSequence;
        this.A = i;
        if (this.w == 1) {
            return;
        }
        LJIIL();
        this.a = true;
        LIZIZ();
    }

    public final void LJIILIIL(int i, CharSequence charSequence) {
        this.z = i;
        if (i != 0) {
            if (this.E != 0) {
                this.f.setImageDrawable(C831790WdK.LIZ(getContext(), this.z, this.E));
            } else {
                this.f.setImageResource(i);
            }
            if (this.f.getVisibility() != 0) {
                this.f.setVisibility(0);
            }
        }
        this.l = charSequence;
        this.c.setText(charSequence);
        if (this.r) {
            LJIILL();
        }
        this.a = true;
        LIZIZ();
    }

    public final void LJII(Context context, AttributeSet attributeSet) {
        int i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404de, R.attr.__res_0x7f0404e0, R.attr.__res_0x7f0404e1, R.attr.__res_0x7f04064a, R.attr.__res_0x7f040835, R.attr.__res_0x7f040836, R.attr.__res_0x7f040839, R.attr.__res_0x7f04083a, R.attr.__res_0x7f040b16, R.attr.__res_0x7f040b17, R.attr.__res_0x7f040b18, R.attr.__res_0x7f040b19, R.attr.__res_0x7f040b1a, R.attr.__res_0x7f040c4e, R.attr.__res_0x7f040d1c, R.attr.__res_0x7f040d1d, R.attr.__res_0x7f040edc, R.attr.__res_0x7f040edd, R.attr.__res_0x7f040f4d});
        this.l = typedArrayObtainStyledAttributes.getString(6);
        this.f7577m = typedArrayObtainStyledAttributes.getString(10);
        this.n = typedArrayObtainStyledAttributes.getString(0);
        this.z = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.A = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.__res_0x7f0873c6);
        this.B = typedArrayObtainStyledAttributes.getColor(7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextPrimary));
        this.C = typedArrayObtainStyledAttributes.getColor(11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060198));
        this.D = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060198));
        this.p = typedArrayObtainStyledAttributes.getBoolean(17, true);
        this.q = typedArrayObtainStyledAttributes.getBoolean(16, true);
        this.r = typedArrayObtainStyledAttributes.getBoolean(13, false);
        this.s = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.f7578t = typedArrayObtainStyledAttributes.getBoolean(15, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.y = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        this.w = typedArrayObtainStyledAttributes.getInt(12, 0);
        this.x = typedArrayObtainStyledAttributes.getInt(18, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            this.E = typedArrayObtainStyledAttributes.getColor(5, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            this.F = typedArrayObtainStyledAttributes.getColor(9, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (this.p) {
            if (this.f7578t) {
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 24.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 11.0f);
                setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
            } else {
                int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 16.0f);
                setPadding(iDip2Px3, iDip2Px3, iDip2Px3, iDip2Px3);
            }
        }
        if (this.q) {
            Resources resources = context.getResources();
            if (AppCompatDelegate.getDefaultNightMode() == 2) {
                i = R.drawable.__res_0x7f0873b1;
            } else {
                i = R.drawable.__res_0x7f0873af;
            }
            setBackground(resources.getDrawable(i));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DmtTextView dmtTextView;
        boolean z = this.a;
        if (!z && !this.b) {
            if (this.r) {
                LJIILL();
            }
        } else {
            if (z) {
                if (this.h.getVisibility() == 8) {
                    this.i.getLayoutParams().width = -1;
                    this.a = false;
                } else {
                    int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
                    if (this.w == 1) {
                        this.h.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), i2);
                        this.i.getLayoutParams().width = size - LIZLLL(this.h);
                    } else {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
                        this.i.measure(iMakeMeasureSpec, i2);
                        this.h.measure(iMakeMeasureSpec, i2);
                        int measuredWidth = this.i.getMeasuredWidth();
                        int iLIZLLL = LIZLLL(this.h);
                        if (measuredWidth + iLIZLLL <= size) {
                            this.i.getLayoutParams().width = measuredWidth;
                            this.h.getLayoutParams().width = size - measuredWidth;
                        } else {
                            double d = size;
                            int i3 = (int) (0.204d * d);
                            if (iLIZLLL <= i3) {
                                this.h.getLayoutParams().width = i3;
                                this.i.getLayoutParams().width = size - i3;
                            } else if (measuredWidth <= i3) {
                                this.h.getLayoutParams().width = size - i3;
                                this.i.getLayoutParams().width = i3;
                            } else {
                                int i4 = (int) (0.372d * d);
                                if (measuredWidth <= i4) {
                                    this.i.getLayoutParams().width = i4;
                                    this.h.getLayoutParams().width = size - i4;
                                } else if (iLIZLLL <= i4) {
                                    this.i.getLayoutParams().width = size - i4;
                                    this.h.getLayoutParams().width = i4;
                                } else {
                                    int i5 = (int) (d * 0.29d);
                                    this.i.getLayoutParams().width = size - i5;
                                    this.h.getLayoutParams().width = i5;
                                }
                            }
                        }
                    }
                    this.a = false;
                }
            }
            if (this.b && (dmtTextView = this.e) != null && dmtTextView.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                if (this.f.getVisibility() != 0) {
                    marginLayoutParams.leftMargin = (int) this.y;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f.getLayoutParams();
                    marginLayoutParams.leftMargin = marginLayoutParams2.rightMargin + marginLayoutParams2.width + ((int) this.y);
                }
                marginLayoutParams.setMarginStart(marginLayoutParams.leftMargin);
                this.b = false;
            }
            if (this.r) {
                LJIILL();
            }
        }
        super.onMeasure(i, i2);
    }

    public CommonItemView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        this.a = true;
        this.b = true;
        this.p = true;
        this.q = true;
        this.w = -1;
        LJI(context, attributeSet);
    }
}
