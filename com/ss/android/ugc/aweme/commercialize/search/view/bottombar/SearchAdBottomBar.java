package com.ss.android.ugc.aweme.commercialize.search.view.bottombar;

import X.C0XNL;
import X.C879230YUk;
import Y.AUListenerS206S0100000_21;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.presenter.BaseSearchBottomPresenter;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAdBottomBar extends FrameLayout {
    public SimpleDraweeView a;
    public DmtTextView b;
    public ImageView c;
    public DmtTextView d;
    public View e;
    public View f;
    public DmtTextView g;
    public DmtTextView h;
    public DmtTextView i;
    public View j;
    public ICommercializeFlowFeedCallback k;
    public BaseSearchBottomPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f9208m;

    public final DmtTextView getBlankArea() {
        return this.i;
    }

    public final ImageView getBottomBarArrow() {
        return this.c;
    }

    public final SimpleDraweeView getBottomBarIcon() {
        return this.a;
    }

    public final DmtTextView getBottomBarText() {
        return this.b;
    }

    public final DmtTextView getBottomBarTitle() {
        return this.d;
    }

    public final ICommercializeFlowFeedCallback getCallback() {
        return this.k;
    }

    public final View getDownloadMask1() {
        return this.e;
    }

    public final View getDownloadMask2() {
        return this.f;
    }

    public final DmtTextView getDownloadPermission() {
        return this.g;
    }

    public final DmtTextView getDownloadPolicy() {
        return this.h;
    }

    public final View getSplitLine() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BaseSearchBottomPresenter baseSearchBottomPresenter = this.l;
        if (baseSearchBottomPresenter != null) {
            baseSearchBottomPresenter.LJIIJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BaseSearchBottomPresenter baseSearchBottomPresenter = this.l;
        if (baseSearchBottomPresenter != null) {
            baseSearchBottomPresenter.LJIILIIL();
        }
    }

    public final int getMargin() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            return marginLayoutParams.topMargin;
        }
        return 0;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        this.b = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wcc
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setClassName(Button.class.getName());
                }
            });
        }
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arrow);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gef);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.geh);
        View view = this.e;
        if (view != null) {
            view.setBackgroundResource(R.drawable.__res_0x7f08150f);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.__res_0x7f08150f);
        }
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s_t_res_0x7f0a7ea4);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uap);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b0u);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_t_res_0x7f0a852c);
    }

    public final void setBlankArea(DmtTextView dmtTextView) {
        this.i = dmtTextView;
    }

    public final void setBottomBarArrow(ImageView imageView) {
        this.c = imageView;
    }

    public final void setBottomBarIcon(SimpleDraweeView simpleDraweeView) {
        this.a = simpleDraweeView;
    }

    public final void setBottomBarText(DmtTextView dmtTextView) {
        this.b = dmtTextView;
    }

    public final void setBottomBarTitle(DmtTextView dmtTextView) {
        this.d = dmtTextView;
    }

    public final void setCallback(ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback) {
        this.k = iCommercializeFlowFeedCallback;
    }

    public final void setDownloadMask1(View view) {
        this.e = view;
    }

    public final void setDownloadMask2(View view) {
        this.f = view;
    }

    public final void setDownloadPermission(DmtTextView dmtTextView) {
        this.g = dmtTextView;
    }

    public final void setDownloadPolicy(DmtTextView dmtTextView) {
        this.h = dmtTextView;
    }

    public final void setSplitLine(View view) {
        this.j = view;
    }

    public final void setTheme(int i) {
        BaseSearchBottomPresenter baseSearchBottomPresenter = this.l;
        if (baseSearchBottomPresenter != null) {
            baseSearchBottomPresenter.LJIIJJI = i;
            baseSearchBottomPresenter.LJIILLIIL();
        }
    }

    public final void setUpdateRoundCornerCallback(Function0<Unit> updateRoundCornerCallback) {
        Intrinsics.checkNotNullParameter(updateRoundCornerCallback, "updateRoundCornerCallback");
        BaseSearchBottomPresenter baseSearchBottomPresenter = this.l;
        if (baseSearchBottomPresenter != null) {
            baseSearchBottomPresenter.LIZJ = updateRoundCornerCallback;
        }
        this.f9208m = updateRoundCornerCallback;
    }

    public final void setMargin(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.bo.SearchAdBottomBar", "com_ss_android_ugc_aweme_commercialize_search_view_bottombar_SearchAdBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        AwemeRawAd awemeRawAd;
        final BaseSearchBottomPresenter baseSearchBottomPresenter = this.l;
        if (baseSearchBottomPresenter != null) {
            if (z) {
                baseSearchBottomPresenter.LJIIJJI();
                return;
            }
            int iLJFF = baseSearchBottomPresenter.LJFF();
            int i = baseSearchBottomPresenter.LJFF;
            if (iLJFF == i) {
                return;
            }
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(iLJFF), Integer.valueOf(i));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS206S0100000_21(baseSearchBottomPresenter, 1));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0YUA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    baseSearchBottomPresenter.LJIIJJI();
                }
            });
            valueAnimatorOfObject.setDuration(300L);
            valueAnimatorOfObject.start();
            if (!C879230YUk.LJI(baseSearchBottomPresenter.LJI) || (awemeRawAd = baseSearchBottomPresenter.LJI) == null || !awemeRawAd.isAppAd()) {
                return;
            }
            baseSearchBottomPresenter.LJIIIIZZ();
            SearchAdBottomBar searchAdBottomBar = baseSearchBottomPresenter.LIZ;
            DmtTextView bottomBarText = searchAdBottomBar.getBottomBarText();
            if (bottomBarText != null) {
                bottomBarText.setTextColor(baseSearchBottomPresenter.LIZLLL());
            }
            DmtTextView bottomBarTitle = searchAdBottomBar.getBottomBarTitle();
            if (bottomBarTitle != null) {
                bottomBarTitle.setTextColor(baseSearchBottomPresenter.LIZLLL());
            }
            DmtTextView downloadPermission = searchAdBottomBar.getDownloadPermission();
            if (downloadPermission != null) {
                downloadPermission.setTextColor(baseSearchBottomPresenter.LIZJ());
            }
            DmtTextView downloadPolicy = searchAdBottomBar.getDownloadPolicy();
            if (downloadPolicy != null) {
                downloadPolicy.setTextColor(baseSearchBottomPresenter.LIZJ());
            }
            View splitLine = searchAdBottomBar.getSplitLine();
            if (splitLine == null) {
                return;
            }
            splitLine.setBackgroundColor(baseSearchBottomPresenter.LIZJ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
