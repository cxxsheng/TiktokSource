package com.bytedance.dux.infopanel;

import X.C05ZB;
import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class DuxInfoPanelView extends ConstraintLayout {
    public final ViewGroup a;
    public final ViewGroup b;
    public final ViewGroup c;
    public final ImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final NestedScrollView g;
    public View h;
    public final C05ZB i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxInfoPanelView(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    static {
        DuxComponent duxComponent = DuxComponent.DIALOG;
    }

    public final ViewGroup getCustomContainer() {
        return this.c;
    }

    public final ImageView getTopBannerView() {
        this.a.setPadding(0, 0, 0, 0);
        return this.d;
    }

    public final ImageView getTopImgView() {
        this.a.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        return this.d;
    }

    public final int getPaddingWithContentCenter() {
        int paddingTop;
        int[] iArr = new int[2];
        ImageView imageView = this.d;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(imageView, iArr);
        }
        int[] iArr2 = new int[2];
        View view = this.h;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr2);
        }
        int[] iArr3 = new int[2];
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(duxTextView, iArr3);
        }
        int height = iArr2[1] - (iArr3[1] + this.f.getHeight());
        View view2 = this.h;
        if (view2 != null) {
            paddingTop = view2.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int i = height + paddingTop;
        int i2 = iArr[1];
        return ((i + i2) / 2) - i2;
    }

    public final void setInsetTopImg(int i) {
        getTopBannerView().setImageResource(i);
    }

    public final void setTitleLineHeight(int i) {
        this.e.setLineHeight(i);
    }

    public final void setUnInsetImg(int i) {
        getTopImgView().setImageResource(i);
    }

    public final void setBackgroundColorRes(int i) {
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setContentContainerHorizontalPadding(int i) {
        this.b.setPadding(i, getTopPaddingOffset(), i, getBottomPaddingOffset());
    }

    public final void setDescColor(int i) {
        this.f.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setDescTextSpec(DuxTextView.TextSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.f.setTextSpec(spec);
    }

    public final void setScrollableDesc(CharSequence charSequence) {
        setDesc(charSequence);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.i);
    }

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.e.setText(title);
    }

    public final void setTitleColor(int i) {
        this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
    }

    public final void setTitleTextSpec(DuxTextView.TextSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.e.setTextSpec(spec);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.infopanel.DuxInfoPanelView", "com_bytedance_dux_infopanel_DuxInfoPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDesc(CharSequence charSequence) {
        if (charSequence == null) {
            ViewExtensionsKt.makeGone(this.f);
            ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            return;
        }
        this.f.setText(charSequence);
        ViewExtensionsKt.LJIIIIZZ(this.f);
    }

    public static void D1(DuxInfoPanelView duxInfoPanelView, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        duxInfoPanelView.c.addView(view);
    }

    public final void H1(int i, int i2) {
        ImageView imageView = this.d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void E1(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a.setPadding(0, 0, 0, 0);
        if (this.b.getLayoutParams() != null) {
            ViewGroup viewGroup = this.b;
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        }
        this.d.setVisibility(8);
        if (layoutParams != null) {
            this.a.addView(view, layoutParams);
        } else {
            this.a.addView(view);
        }
    }

    public final void setBottomActionView(IDuxInfoPanelActionView view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = view.getView();
        this.h = view2;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        layoutParams.topToBottom = this.b.getId();
        layoutParams.verticalBias = 1.0f;
        if (z) {
            layoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        }
        addView(view2, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.05ZB] */
    public DuxInfoPanelView(final Context context, int i) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setMinimumHeight(0);
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0c09, this);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        setMinHeight(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hte);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fv_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (NestedScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m6g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        duxTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(duxTextView.getTextSize() * 1.4d));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "apply(...)");
        this.f = duxTextView;
        this.i = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05ZB
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View view = this.a.h;
                if (view == null) {
                    return;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
                View view2 = this.a.h;
                Intrinsics.checkNotNull(view2);
                int height = view2.getHeight() + iArr[1];
                int iLIZIZ = DuxUnitExtensionKt.LIZIZ(context);
                if (height > iLIZIZ) {
                    if (TextUtils.isEmpty(this.a.f.getText().toString())) {
                        this.a.getClass();
                        return;
                    }
                    int height2 = this.a.g.getHeight() - ((height - iLIZIZ) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (height2 < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        this.a.getClass();
                    } else {
                        NestedScrollView nestedScrollView = this.a.g;
                        ViewGroup.LayoutParams layoutParams2 = nestedScrollView.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.height = height2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nestedScrollView, layoutParams2);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                }
            }
        };
    }
}
