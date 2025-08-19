package com.ss.android.ugc.aweme.commercialize.search.view;

import X.C0XNL;
import X.C10814044r;
import X.C10838045p;
import X.C19779812Kj;
import X.InterfaceC1572150quA;
import Y.AUListenerS206S0100000_21;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdTagView;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAdTagView extends C10814044r {
    public final int i;
    public final int j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public AwemeRawAd f9207m;
    public Animator n;
    public Animator o;

    private final int getDefaultBgColor() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final int getDefaultTextColor() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final int getTopMargin() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.n;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.o;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AwemeRawAd awemeRawAd = this.f9207m;
        if (awemeRawAd == null) {
            return;
        }
        if (awemeRawAd.getShowLabelSeconds() <= 0) {
            setTopMargin(0);
            setAlpha(1.0f);
        } else {
            setTopMargin(-UnitUtils.dp2px(24.0d));
            setAlpha(0.0f);
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0YTs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchAdTagView searchAdTagView = this.a;
                    searchAdTagView.setTopMargin(-searchAdTagView.getMeasuredHeight());
                }
            });
        }
    }

    public final void setTopMargin(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
    }

    @Override // X.C10814044r, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea200", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(SearchAdTagView searchAdTagView) {
        if (searchAdTagView.getTopMargin() != 0) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(searchAdTagView.getTopMargin(), 0);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS206S0100000_21(searchAdTagView, 2));
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setTarget(searchAdTagView);
            valueAnimatorOfInt.start();
            searchAdTagView.n = valueAnimatorOfInt;
            ObjectAnimator duration = ObjectAnimator.ofFloat(searchAdTagView, "alpha", 0.0f, 1.0f).setDuration(200L);
            searchAdTagView.o = duration;
            if (duration != null) {
                duration.setStartDelay(100L);
            }
            Animator animator = searchAdTagView.o;
            if (animator != null) {
                animator.start();
            }
        }
    }

    public final void LIZ(AwemeRawAd awemeRawAd) {
        List<AwemeTextLabelModel> featuredLabel;
        String labelName;
        String whiteTextColor;
        int defaultTextColor;
        String whiteBgColor;
        int defaultBgColor;
        if (awemeRawAd != null && (featuredLabel = awemeRawAd.getFeaturedLabel()) != null && !featuredLabel.isEmpty()) {
            setVisibility(0);
            this.f9207m = awemeRawAd;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            setMaxLine(awemeRawAd.getShowLabelRows());
            for (AwemeTextLabelModel awemeTextLabelModel : featuredLabel) {
                if (awemeTextLabelModel != null && (labelName = awemeTextLabelModel.getLabelName()) != null && labelName.length() != 0) {
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ != null && interfaceC1572150quALIZ.isNightMode()) {
                        whiteTextColor = awemeTextLabelModel.getTextColor();
                    } else {
                        whiteTextColor = awemeTextLabelModel.getWhiteTextColor();
                    }
                    try {
                        defaultTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteTextColor);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.sea200", "bi", "java/lang/Exception", ProfileManager.VERSION);
                        defaultTextColor = getDefaultTextColor();
                    }
                    InterfaceC1572150quA interfaceC1572150quALIZ2 = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ2 != null && interfaceC1572150quALIZ2.isNightMode()) {
                        whiteBgColor = awemeTextLabelModel.getBgColor();
                    } else {
                        whiteBgColor = awemeTextLabelModel.getWhiteBgColor();
                    }
                    try {
                        defaultBgColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteBgColor);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.sea.v.sea200", "bi", "java/lang/Exception", ProfileManager.VERSION);
                        defaultBgColor = getDefaultBgColor();
                    }
                    String labelName2 = awemeTextLabelModel.getLabelName();
                    DmtTextView dmtTextView = new DmtTextView(getContext());
                    dmtTextView.setText(labelName2);
                    dmtTextView.setTextSize(11.0f);
                    dmtTextView.setTextColor(defaultTextColor);
                    dmtTextView.setBackgroundColor(defaultBgColor);
                    dmtTextView.setGravity(17);
                    dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                    dmtTextView.setMaxLines(1);
                    dmtTextView.setOutlineProvider(new C10838045p(this.i));
                    dmtTextView.setClipToOutline(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new ViewGroup.MarginLayoutParams(-2, UnitUtils.sp2px(16.0d)));
                    int i = this.j;
                    dmtTextView.setPadding(i, 0, i, 0);
                    addView(dmtTextView);
                }
            }
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = UnitUtils.dp2px(2.0d);
        int iDp2px = UnitUtils.dp2px(4.0d);
        this.j = iDp2px;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 139));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 138));
        setSpaceH(iDp2px);
        new DmtTextView(context).setTextSize(11.0f);
    }
}
