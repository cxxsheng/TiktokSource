package com.ss.android.ugc.aweme.im.sdk.widget;

import X.C0XNL;
import X.C1435805cv;
import X.C1720800ulv;
import X.C1740710vI2;
import X.C559630LqQ;
import X.C959280axf;
import X.InterfaceC1722660uov;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.ARunnableS372S0100000_36;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABTestTitleBarActiveLocationOpt;
import com.ss.android.ugc.aweme.im.abtest.ImTitleBarSizeFixSettingsV2;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeScaleOpt;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontTitleBarSize;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.MaxWidthFrameLayout;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.exview.ExViewStub;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public class ImTextTitleBar extends FrameLayout implements InterfaceC1722660uov {
    public static final /* synthetic */ int L0 = 0;
    public RelativeLayout A;
    public LinearLayout B;
    public View C;
    public ImageView D;
    public View E;
    public DmtTextView F;
    public AutoRTLImageView G;
    public AutoRTLImageView H;
    public final ViewTreeObserver.OnGlobalLayoutListener H0;
    public ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f10876J;
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public ImageView N;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC1847080y3b f10877O;
    public ConstraintLayout P;
    public boolean Q;
    public FrameLayout R;
    public View S;
    public ImageView T;
    public int U;
    public boolean V;
    public final ARunnableS372S0100000_36 W;
    public boolean a;
    public String b;
    public String c;
    public String d;
    public String e;
    public Drawable f;
    public Drawable g;
    public float h;
    public float i;
    public float j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10878m;
    public DmtTextView n;
    public DmtTextView o;
    public BadgeTextView p;
    public RelativeLayout q;
    public DmtTextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f10879t;
    public ImageView u;
    public View v;
    public DmtTextView w;
    public LinearLayout x;
    public LinearLayout y;
    public LinearLayout z;

    public LinearLayout getHintLayout() {
        return this.B;
    }

    public ImageView getHintRightImageView() {
        return this.u;
    }

    public DmtTextView getHintTextView() {
        return this.F;
    }

    public AutoRTLImageView getLeftIconView() {
        return this.G;
    }

    public View getLeftView() {
        return this.I;
    }

    public View getRightIconView() {
        return this.H;
    }

    public DmtTextView getRightTexView() {
        return this.o;
    }

    public ViewGroup getRightView() {
        return this.f10876J;
    }

    public ViewGroup getRootConstraintLayout() {
        return this.P;
    }

    public ViewGroup getTitleCollectionLayout() {
        return this.z;
    }

    public View getTitleLayout() {
        return this.q;
    }

    public DmtTextView getTitleTextView() {
        return this.r;
    }

    public final void LIZ() {
        this.r.setTextSize(1, 15.0f);
        this.r.setFontType("medium");
        this.r.setAlpha(0.7f);
        setLeftIcon(getContext().getResources().getDrawable(R.drawable.__res_0x7f082808));
    }

    public final void LIZJ() {
        if (!this.Q) {
            C559630LqQ.LJ(new IllegalStateException("can not addCustomView in left style"));
        }
        if (this.R == null) {
            this.R = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fl_custom_area);
        }
        if (ZoomUtils.LJIIIZ(getContext())) {
            FrameLayout frameLayout = this.R;
            if (frameLayout instanceof MaxWidthFrameLayout) {
                ((MaxWidthFrameLayout) frameLayout).setMaxWidth(ZoomUtils.LJI(getContext(), ((Number) IMLargeFontTitleBarSize.LIZ.getValue()).intValue()));
                this.R.requestLayout();
            }
        }
    }

    public String getTitleLayoutContentDescription() {
        String string;
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        DmtTextView dmtTextView = this.r;
        String strRelease2 = "";
        if (dmtTextView == null) {
            string = "";
        } else {
            string = dmtTextView.getText().toString();
        }
        sb.append(string);
        if (this.w == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(this.w.getText().toString());
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (this.F != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", ");
            sb3.append(this.F.getText().toString());
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL() {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.P);
        constraintSet.clear(this.q.getId());
        constraintSet.clear(this.I.getId());
        this.q.setGravity(1);
        constraintSet.constrainWidth(this.q.getId(), 0);
        constraintSet.constrainHeight(this.q.getId(), -2);
        constraintSet.constrainWidth(this.I.getId(), -2);
        constraintSet.constrainHeight(this.I.getId(), -2);
        constraintSet.constrainPercentWidth(this.q.getId(), 0.75f);
        constraintSet.connect(this.q.getId(), 6, this.P.getId(), 6);
        constraintSet.connect(this.q.getId(), 7, this.P.getId(), 7);
        constraintSet.connect(this.q.getId(), 3, this.P.getId(), 3);
        constraintSet.connect(this.q.getId(), 4, this.P.getId(), 4);
        constraintSet.connect(this.I.getId(), 6, this.P.getId(), 6);
        constraintSet.connect(this.I.getId(), 3, this.P.getId(), 3);
        constraintSet.connect(this.I.getId(), 4, this.P.getId(), 4);
        constraintSet.applyTo(this.P);
    }

    public void setOnTitleBarClickListener(InterfaceC1847080y3b interfaceC1847080y3b) {
        this.f10877O = interfaceC1847080y3b;
    }

    public void setHintOnClickListener(View.OnClickListener onClickListener) {
        DmtTextView dmtTextView = this.F;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, onClickListener);
        }
    }

    public void setHintRightIvClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.u;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, onClickListener);
        }
    }

    public void setRightBackgroudResource(int i) {
        ViewGroup viewGroup = this.f10876J;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(i);
        }
    }

    public void setTitle(CharSequence charSequence) {
        setTitle(charSequence.toString());
    }

    public void setTitleTextColor(int i) {
        this.f10878m = i;
        this.r.setTextColor(i);
    }

    public void setLeftIcon(int i) {
        setLeftIcon(getContext().getResources().getDrawable(i));
    }

    public void setLeftTextColor(int i) {
        this.k = i;
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
    }

    public void setLeftTextSize(float f) {
        this.h = f;
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(0, f);
        }
    }

    public void setRightIcon(int i) {
        setRightIcon(getContext().getResources().getDrawable(i));
    }

    public void setRightIconColor(int i) {
        this.U = i;
        Drawable drawable = this.g;
        if (drawable == null) {
            return;
        }
        drawable.setTint(i);
    }

    public void setRightText(int i) {
        setRightText(C1740710vI2.LIZJ().getResources().getString(i));
    }

    public void setRightTextColor(int i) {
        this.l = i;
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(i);
        }
    }

    public void setRightTextSize(float f) {
        this.i = f;
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(0, f);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getString(i));
    }

    public void setTitleTextSize(float f) {
        this.j = f;
        this.r.setTextSize(0, f);
    }

    public void setHintRightIvDrawable(Drawable drawable) {
        ImageView imageView = this.u;
        if (imageView != null && drawable != null) {
            imageView.setVisibility(0);
            this.u.setImageDrawable(drawable);
            this.v.setVisibility(0);
        }
    }

    public void setHintRightIvSrc(int i) {
        ImageView imageView = this.u;
        if (imageView != null) {
            imageView.setVisibility(0);
            this.u.setBackgroundResource(i);
            this.v.setVisibility(0);
        }
    }

    public void setRighLayoutGravity(int i) {
        ViewGroup viewGroup = this.f10876J;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams).gravity = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f10876J, layoutParams);
            }
        }
    }

    public void setShareView(Drawable drawable) {
        this.N.setImageDrawable(drawable);
        this.N.setVisibility(0);
        C1435805cv.LIZJ(this.N, getContext().getResources().getString(R.string.__res_0x7f1149e8));
    }

    public final void LJ(String str) {
        if (str == null || str.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getTitleLayoutContentDescription());
            sb.append(", ");
            sb.append(getContext().getString(R.string.__res_0x7f113a90));
            str = StringBuilderCache.release(sb);
        }
        C1435805cv.LIZIZ(this.q, str);
    }

    @Override // X.InterfaceC1722660uov
    public final View addCustomView(int i) {
        LIZJ();
        FrameLayout frameLayout = this.R;
        if (frameLayout == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        this.R.addView(viewInflate);
        this.R.setVisibility(0);
        return viewInflate;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.ImTextTitleBar", "com_ss_android_ugc_aweme_im_sdk_widget_ImTextTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setHint(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.F.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
            this.E.setVisibility(8);
            this.F.setText(str);
            this.F.setVisibility(0);
        } else {
            this.F.setText("");
            this.F.setVisibility(8);
        }
        LJ(null);
    }

    public void setTitle(String str) {
        DmtTextView dmtTextView;
        boolean z;
        if (str == null || (dmtTextView = this.r) == null || TextUtils.equals(dmtTextView.getText(), str)) {
            return;
        }
        if (this.d != null && str.length() > this.d.length()) {
            z = true;
        } else {
            z = false;
        }
        this.d = str;
        this.r.setText(str);
        if (this.Q || z) {
            this.r.requestLayout();
        }
        LJ(null);
    }

    public final boolean LIZIZ(boolean z) {
        int width;
        if (this.Q) {
            width = -1;
        } else {
            width = this.P.getWidth() - (Math.max(this.I.getWidth(), this.f10879t.getWidth()) * 2);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.q.getLayoutParams();
        if ((width > 0 || width == -1) && layoutParams.matchConstraintMaxWidth != width) {
            if (z) {
                layoutParams.matchConstraintMaxWidth = width;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImTextTitleBar title layout width change: ");
                sb.append(width);
                IMLog.i(StringBuilderCache.release(sb));
            }
            return true;
        }
        return false;
    }

    public void setLeftIcon(Drawable drawable) {
        this.f = drawable;
        DmtTextView dmtTextView = this.n;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        AutoRTLImageView autoRTLImageView = this.G;
        if (autoRTLImageView == null) {
            AutoRTLImageView autoRTLImageView2 = new AutoRTLImageView(getContext(), null);
            this.G = autoRTLImageView2;
            autoRTLImageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.I.addView(this.G);
            this.I.setVisibility(0);
        } else {
            autoRTLImageView.setVisibility(0);
        }
        C1435805cv.LIZJ(this.I, getResources().getString(R.string.__res_0x7f1108d8));
        this.G.setImageDrawable(this.f);
    }

    public void setLeftText(String str) {
        this.b = str;
        AutoRTLImageView autoRTLImageView = this.G;
        if (autoRTLImageView != null) {
            autoRTLImageView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.n;
        if (dmtTextView == null) {
            DmtTextView dmtTextView2 = new DmtTextView(getContext());
            this.n = dmtTextView2;
            this.I.addView(dmtTextView2);
            this.I.setVisibility(0);
            this.n.setTextColor(this.k);
            this.n.setTextSize(0, this.h);
        } else {
            dmtTextView.setVisibility(0);
        }
        this.n.setText(this.b);
        this.I.setContentDescription(this.b);
    }

    public void setRightIcon(Drawable drawable) {
        String string;
        this.g = drawable;
        DmtTextView dmtTextView = this.o;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        AutoRTLImageView autoRTLImageView = this.H;
        if (autoRTLImageView == null) {
            AutoRTLImageView autoRTLImageView2 = new AutoRTLImageView(getContext(), null);
            this.H = autoRTLImageView2;
            autoRTLImageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f10876J.addView(this.H);
            this.f10876J.setVisibility(0);
        } else {
            autoRTLImageView.setVisibility(0);
        }
        this.f10876J.setImportantForAccessibility(1);
        this.H.setImageDrawable(this.g);
        if (this.U != -1) {
            setRightIconColor(this.l);
        }
        if (this.f10876J.getContentDescription() != null) {
            string = this.f10876J.getContentDescription().toString();
        } else {
            string = "";
        }
        C1435805cv.LIZJ(this.f10876J, string);
    }

    public void setRightText(String str) {
        this.c = str;
        AutoRTLImageView autoRTLImageView = this.H;
        if (autoRTLImageView != null) {
            autoRTLImageView.setVisibility(8);
        }
        DmtTextView dmtTextView = this.o;
        if (dmtTextView == null) {
            DmtTextView dmtTextView2 = new DmtTextView(getContext());
            this.o = dmtTextView2;
            this.f10876J.addView(dmtTextView2);
            this.f10876J.setVisibility(0);
            this.o.setTextSize(0, this.i);
            this.o.setTextColor(this.l);
        } else {
            dmtTextView.setVisibility(0);
        }
        this.f10876J.setImportantForAccessibility(1);
        C1435805cv.LIZJ(this.f10876J, this.c);
        this.o.setText(this.c);
    }

    public void setTitleLayoutContentCenter(boolean z) {
        boolean zLIZ;
        if (!IMViewZoomHelper.LIZJ()) {
            zLIZ = false;
        } else {
            zLIZ = IMLargeFontModeScaleOpt.LIZ().LIZ();
        }
        if (zLIZ) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams2);
        }
        this.r.setGravity(17);
        this.F.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams3.addRule(14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.A, layoutParams3);
        this.x.setGravity(17);
        if (z) {
            this.z.setGravity(17);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.B.getLayoutParams();
            layoutParams4.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.B, layoutParams4);
        }
        this.B.setGravity(17);
    }

    public void setTitleLayoutWidth(float f) {
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.P);
        constraintSet.clear(this.q.getId());
        this.q.setGravity(1);
        constraintSet.constrainWidth(this.q.getId(), 0);
        constraintSet.constrainHeight(this.q.getId(), -2);
        constraintSet.constrainPercentWidth(this.q.getId(), f);
        constraintSet.connect(this.q.getId(), 3, this.P.getId(), 3);
        constraintSet.connect(this.q.getId(), 4, this.P.getId(), 4);
        constraintSet.connect(this.q.getId(), 6, this.P.getId(), 6);
        constraintSet.connect(this.q.getId(), 7, this.P.getId(), 7);
        constraintSet.applyTo(this.P);
    }

    public void setLeftUnReadCount(int i) {
        if (i > 0) {
            BadgeTextView badgeTextView = this.p;
            if (badgeTextView == null) {
                this.p = new BadgeTextView(getContext());
                int iLJFF = ZoomUtils.LJFF(getContext(), 5.5f);
                this.p.setPadding(iLJFF, 0, iLJFF, 0);
                this.p.setHeight(ZoomUtils.LJI(getContext(), 20));
                this.p.setMinWidth(ZoomUtils.LJI(getContext(), 20));
                this.p.setGravity(17);
                BadgeTextView badgeTextView2 = this.p;
                badgeTextView2.setBackground(ContextCompat.getDrawable(badgeTextView2.getContext(), R.drawable.im_bubble_unread_bg));
                BadgeTextView badgeTextView3 = this.p;
                badgeTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(badgeTextView3.getContext(), R.color.TextSecondary));
                this.p.setTextSize(1, 12.0f);
                this.p.setIncludeFontPadding(false);
                this.I.addView(this.p);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
                marginLayoutParams.setMargins(ZoomUtils.LJFF(getContext(), -8.0f), 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.p, marginLayoutParams);
                this.I.setVisibility(0);
            } else {
                badgeTextView.setVisibility(0);
            }
            this.p.setBadgeCount(i);
            ViewGroup viewGroup = this.I;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getResources().getString(R.string.__res_0x7f1108d8));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(getResources().getString(R.string.__res_0x7f114272, String.valueOf(i)));
            C1435805cv.LIZJ(viewGroup, StringBuilderCache.release(sb));
            int dimension = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f0706ee);
            ViewGroup viewGroup2 = this.I;
            viewGroup2.setPadding(viewGroup2.getPaddingLeft(), this.I.getPaddingTop(), dimension, this.I.getPaddingBottom());
            return;
        }
        BadgeTextView badgeTextView4 = this.p;
        if (badgeTextView4 != null && badgeTextView4.getVisibility() == 0) {
            this.p.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.I;
        viewGroup3.setPadding(viewGroup3.getPaddingLeft(), this.I.getPaddingTop(), ZoomUtils.LJI(getContext(), 8), this.I.getPaddingBottom());
        C1435805cv.LIZJ(this.I, getResources().getString(R.string.__res_0x7f1108d8));
    }

    public void setTitleLayoutStyle(boolean z) {
        if (z) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.P);
            constraintSet.clear(this.I.getId());
            constraintSet.constrainWidth(this.I.getId(), -2);
            constraintSet.constrainHeight(this.I.getId(), -2);
            constraintSet.connect(this.I.getId(), 3, this.P.getId(), 3);
            constraintSet.connect(this.I.getId(), 4, this.P.getId(), 4);
            constraintSet.connect(this.I.getId(), 6, this.P.getId(), 6);
            constraintSet.connect(this.I.getId(), 7, this.q.getId(), 6);
            constraintSet.clear(this.q.getId());
            constraintSet.constrainWidth(this.q.getId(), 0);
            constraintSet.constrainHeight(this.q.getId(), -2);
            constraintSet.connect(this.q.getId(), 3, this.P.getId(), 3);
            constraintSet.connect(this.q.getId(), 4, this.P.getId(), 4);
            constraintSet.connect(this.q.getId(), 6, this.I.getId(), 7);
            constraintSet.connect(this.q.getId(), 7, this.f10879t.getId(), 6);
            int id = this.q.getId();
            List<Integer> list = ZoomUtils.LIZ;
            Context topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                topActivity = C1740710vI2.LIZJ();
            }
            constraintSet.setMargin(id, 2, (int) ((12 * topActivity.getResources().getDisplayMetrics().density) + 0.5f));
            constraintSet.LJIILIIL(this.q.getId());
            constraintSet.applyTo(this.P);
            constraintSet.createHorizontalChain(0, 1, 0, 2, new int[]{this.I.getId(), this.q.getId(), this.f10879t.getId(), this.f10876J.getId()}, null, 1);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
            layoutParams.topMargin = ZoomUtils.LJFF(getContext(), 3.0f);
            layoutParams.addRule(5);
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.A, layoutParams);
            if (IMViewZoomHelper.LIZJ() && IMLargeFontModeScaleOpt.LIZ().LIZ()) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.r.getLayoutParams();
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams2);
            } else {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.r.getLayoutParams();
                layoutParams3.weight = 1.0f;
                layoutParams3.width = 0;
                layoutParams3.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams3);
            }
            this.r.setGravity(8388611);
            this.w.setGravity(8388611);
            this.F.setGravity(8388611);
            this.x.setGravity(8388611);
            this.B.setGravity(8388611);
            this.q.setGravity(8388611);
            this.Q = true;
            return;
        }
        this.L.setVisibility(8);
        LIZLLL();
        setTitleLayoutContentCenter(false);
        this.Q = false;
    }

    public ImTextTitleBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ImTextTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = true;
        this.U = -1;
        this.W = new ARunnableS372S0100000_36(this, 13);
        this.H0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0y3a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ImTextTitleBar imTextTitleBar = this.a;
                if (!imTextTitleBar.V && imTextTitleBar.LIZIZ(false)) {
                    imTextTitleBar.V = true;
                    TimonTransmit.android_view_View_post(imTextTitleBar, imTextTitleBar.W);
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406af, R.attr.__res_0x7f0406b0, R.attr.__res_0x7f0406b2, R.attr.__res_0x7f0406b3, R.attr.__res_0x7f0406b4, R.attr.__res_0x7f0406b6, R.attr.__res_0x7f0406b7, R.attr.__res_0x7f0406b8, R.attr.__res_0x7f0406b9, R.attr.__res_0x7f0406c7, R.attr.__res_0x7f0406c8, R.attr.__res_0x7f0406c9, R.attr.__res_0x7f0406ca, R.attr.__res_0x7f0406cb});
        this.a = typedArrayObtainStyledAttributes.getBoolean(13, true);
        this.b = typedArrayObtainStyledAttributes.getString(3);
        this.c = typedArrayObtainStyledAttributes.getString(7);
        this.d = typedArrayObtainStyledAttributes.getString(9);
        this.e = typedArrayObtainStyledAttributes.getString(0);
        if (TextUtils.isEmpty(this.b)) {
            this.f = typedArrayObtainStyledAttributes.getDrawable(2);
        }
        this.k = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        this.h = typedArrayObtainStyledAttributes.getDimension(4, ZoomUtils.LJI(context, 16));
        if (TextUtils.isEmpty(this.c)) {
            this.g = typedArrayObtainStyledAttributes.getDrawable(6);
        }
        this.l = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        this.i = typedArrayObtainStyledAttributes.getDimension(8, ZoomUtils.LJI(context, 16));
        this.f10878m = typedArrayObtainStyledAttributes.getColor(10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        this.j = typedArrayObtainStyledAttributes.getDimension(12, ZoomUtils.LJI(context, 17));
        this.Q = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1ab9, this, false));
        this.P = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.led);
        this.I = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.on_);
        this.f10876J = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_d);
        this.q = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zub);
        this.x = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v02);
        this.y = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0q7_res_0x7f0aae17);
        this.z = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0a1_res_0x7f0aab8b);
        this.A = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0qw_res_0x7f0aae0c);
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j1w);
        this.r = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        this.w = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e90);
        this.T = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hs__res_0x7f0a3647);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kn6);
        this.F = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kod);
        this.u = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kn__res_0x7f0a4859);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.koa);
        this.K = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkp);
        this.N = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.niu);
        this.L = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkn);
        this.M = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nko);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ll_start_call);
        this.D = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c0s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v_j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bck);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bce);
        if (ABTestTitleBarActiveLocationOpt.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_a_res_0x7f0a7858);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4l4_res_0x7f0ac68f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wex);
        final ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wew);
        new ExViewStub(viewStub) { // from class: X.0uP0
            @Override // com.ss.android.ugc.exview.ExViewStub
            public final int layoutDesc() {
                return R.layout.__res_0x7f0d1c04;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewStub);
                Intrinsics.checkNotNullParameter(viewStub, "viewStub");
            }

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                View realView = getRealView();
                if (realView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView, R.id.wey);
                }
                View realView2 = getRealView();
                if (realView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(realView2, R.id.weu);
                }
            }
        };
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rnp);
        this.f10879t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jop);
        setLeftTextColor(this.k);
        setLeftTextSize(this.h);
        if (!TextUtils.isEmpty(this.b)) {
            setLeftText(this.b);
        } else {
            Drawable drawable = this.f;
            if (drawable != null) {
                setLeftIcon(drawable);
            } else if (this.a) {
                setLeftIcon(getContext().getResources().getDrawable(R.drawable.im_title_bar_left_back_icon));
            }
        }
        setRightTextColor(this.l);
        setRightTextSize(this.i);
        if (!TextUtils.isEmpty(this.c)) {
            setRightText(this.c);
        } else {
            Drawable drawable2 = this.g;
            if (drawable2 != null) {
                setRightIcon(drawable2);
            }
        }
        setTitleTextColor(this.f10878m);
        setTitleTextSize(this.j);
        if (!TextUtils.isEmpty(this.d)) {
            setTitle(this.d);
        }
        if (!TextUtils.isEmpty(this.e)) {
            setHint(this.e);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.I, new ACListenerS40S0100000_2(this, 2931));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f10876J, new ACListenerS40S0100000_2(this, 2932));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.K, new ACListenerS73S0100000_36(this, 79));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.L, new ACListenerS73S0100000_36(this, 80));
        ImageView imageView = this.M;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS73S0100000_36(this, 81));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.N, new ACListenerS73S0100000_36(this, 82));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.D, new ACListenerS73S0100000_36(this, 83));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.T, new ACListenerS73S0100000_36(this, 84));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, new ACListenerS73S0100000_36(this, 85));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.z, new ACListenerS73S0100000_36(this, 86));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.S, new ACListenerS73S0100000_36(this, 78));
        C1720800ulv.LIZIZ(this.z);
        C1720800ulv.LIZIZ(this.S);
        C1720800ulv.LIZJ(this.I);
        C1720800ulv.LIZJ(this.f10876J);
        C1720800ulv.LIZJ(this.K);
        C1720800ulv.LIZJ(this.L);
        C1720800ulv.LIZJ(this.M);
        C1720800ulv.LIZJ(this.N);
        C1435805cv.LIZJ(this.K, getContext().getResources().getString(R.string.__res_0x7f114cae));
        C1435805cv.LIZJ(this.L, getContext().getResources().getString(R.string.__res_0x7f113b51));
        C1435805cv.LIZJ(this.K, getContext().getResources().getString(R.string.__res_0x7f1149e8));
        Lazy lazy = ImTitleBarSizeFixSettingsV2.LIZIZ;
        if (((C959280axf) lazy.getValue()).LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.P.getViewTreeObserver(), this.H0);
        }
        if (((C959280axf) lazy.getValue()).LIZJ() && Build.VERSION.SDK_INT >= 28) {
            this.r.setFallbackLineSpacing(false);
        }
        setTitleLayoutStyle(this.Q);
    }

    @Override // X.InterfaceC1722660uov
    public final View addCustomView(int i, int i2, int i3, int i4, int i5) {
        LIZJ();
        FrameLayout frameLayout = this.R;
        if (frameLayout == null) {
            return null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        View viewInflate = LayoutInflater.from(getContext()).inflate(i, (ViewGroup) null);
        this.R.setPadding(ZoomUtils.LJI(getContext(), 0), 0, ZoomUtils.LJI(getContext(), 0), 0);
        this.R.addView(viewInflate, new FrameLayout.LayoutParams(-2, ZoomUtils.LJI(getContext(), 24)));
        this.R.setVisibility(0);
        return viewInflate;
    }
}
