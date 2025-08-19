package com.ss.android.ugc.aweme.im.sdk.feed.greet;

import X.C0G0D;
import X.C0QNA;
import X.C0XNL;
import X.C2247511CrC;
import X.C785000Uk3;
import X.InterfaceC1675940tbZ;
import X.InterfaceC2245011CnA;
import X.InterfaceC2245031CnC;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedSwipeGuideView;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsFeedCardPagerView extends FrameLayout implements InterfaceC1675940tbZ, InterfaceC2245011CnA {
    public final String a;
    public View b;
    public FeedSwipeGuideView c;
    public Drawable d;
    public boolean e;
    public View f;
    public C2247511CrC g;
    public Aweme h;
    public final Lazy i;
    public boolean j;
    public int k;
    public C0QNA l;

    public abstract void LJI(String str);

    @Override // X.InterfaceC1675940tbZ
    public abstract /* synthetic */ int getAwemeType();

    public abstract String getDefaultBgUrl();

    public abstract InterfaceC2245031CnC getMCardView();

    @Override // android.view.View, X.InterfaceC1675940tbZ
    public abstract /* synthetic */ String getTag();

    @Override // X.InterfaceC1675940tbZ
    public abstract /* synthetic */ int getViewHolderType();

    public final C0QNA getCardContext() {
        return this.l;
    }

    @Override // X.InterfaceC2245011CnA
    public final String getEventType() {
        return this.a;
    }

    public final Aweme getMAweme() {
        return this.h;
    }

    public final View getMBackgroundView() {
        return this.b;
    }

    public final boolean getMConfigurationChanged() {
        return this.j;
    }

    public final Drawable getMDefaultBgDrawable() {
        return this.d;
    }

    public final String getMEventType() {
        return this.a;
    }

    public final boolean getMHasBindPalletBg() {
        return this.e;
    }

    public final int getMPosition() {
        return this.k;
    }

    @Override // X.InterfaceC2245011CnA
    public final int getPagerViewMeasureHeight() {
        return getMeasuredHeight();
    }

    private final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    @Override // X.InterfaceC1675940tbZ
    public String getAwemeUniqueKey() {
        String aid;
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public final C785000Uk3 getMFeedSwipeGuideManager() {
        return (C785000Uk3) this.i.getValue();
    }

    @Override // X.InterfaceC1675940tbZ
    public String getMusicURL() {
        return RelationService.INSTANCE.abService().LJIILLIIL(getAwemeUniqueKey());
    }

    @Override // X.InterfaceC1675940tbZ
    public final void unBind() {
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            AnimatorSet animatorSet = feedSwipeGuideView.b;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            feedSwipeGuideView.b = null;
        }
    }

    private final int getBottomSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id.bottom_space);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC2245011CnA
    public final boolean LIZLLL() {
        Boolean boolValueOf;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            boolValueOf = Boolean.valueOf(ViewExtensionsKt.isVisibile(feedSwipeGuideView));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    public final void LJ() {
        double d;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            int bottomTabHeight = getBottomTabHeight();
            int bottomSpaceHeight = getBottomSpaceHeight();
            if (this.g.LIZIZ) {
                d = 6.0d;
            } else {
                d = 20.0d;
            }
            int iDp2px = UnitUtils.dp2px(d);
            if (bottomSpaceHeight == 0) {
                iDp2px += bottomTabHeight;
            }
            ViewGroup.LayoutParams layoutParams = feedSwipeGuideView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = iDp2px;
            }
            feedSwipeGuideView.requestLayout();
        }
    }

    public final void LJFF() {
        C785000Uk3 mFeedSwipeGuideManager = getMFeedSwipeGuideManager();
        mFeedSwipeGuideManager.getClass();
        if (SettingsManager.getInstance().getIntValue("big_rec_card_swipe_show_max_times", 3) > mFeedSwipeGuideManager.LIZIZ.LIZ().getInt("key_swipe_guide_shown_times", 0) && !this.g.LIZIZ && !this.j) {
            FeedSwipeGuideView feedSwipeGuideView = this.c;
            if (feedSwipeGuideView != null) {
                feedSwipeGuideView.LIZIZ();
                return;
            }
            return;
        }
        FeedSwipeGuideView feedSwipeGuideView2 = this.c;
        if (feedSwipeGuideView2 == null) {
            return;
        }
        AnimatorSet animatorSet = feedSwipeGuideView2.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        feedSwipeGuideView2.b = null;
        feedSwipeGuideView2.setVisibility(8);
    }

    @Override // X.InterfaceC1675940tbZ
    public void bind(Aweme aweme) {
        this.h = aweme;
    }

    public final void setCardContext(C0QNA c0qna) {
        this.l = c0qna;
    }

    public final void setMAweme(Aweme aweme) {
        this.h = aweme;
    }

    public final void setMBackgroundView(View view) {
        this.b = view;
    }

    public final void setMConfigurationChanged(boolean z) {
        this.j = z;
    }

    public final void setMDefaultBgDrawable(Drawable drawable) {
        this.d = drawable;
    }

    public final void setMHasBindPalletBg(boolean z) {
        this.e = z;
    }

    public final void setMPosition(int i) {
        this.k = i;
    }

    public final void setBgDrawable(Drawable drawable) {
        View view;
        if (drawable != null && (view = this.b) != null) {
            view.setBackground(drawable);
        }
    }

    @Override // X.InterfaceC1675940tbZ
    public void setContext(C0QNA cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.l = cardContext;
        getMCardView().setContext(cardContext);
    }

    @Override // X.InterfaceC1675940tbZ
    public void onViewHolderSelected(int i) {
        this.k = i;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null && feedSwipeGuideView.LIZ()) {
            FeedSwipeGuideView feedSwipeGuideView2 = this.c;
            if (feedSwipeGuideView2 != null) {
                feedSwipeGuideView2.a = 0;
            }
            getMFeedSwipeGuideManager().LIZ(getAwemeUniqueKey());
        }
    }

    @Override // X.InterfaceC1675940tbZ
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.g = new C2247511CrC(context);
        this.j = true;
        LJFF();
        View view = this.f;
        if (view != null) {
            view.getLayoutParams().height = (int) (this.g.LIZ * 0.35d);
            view.requestLayout();
        }
        LJ();
        getMCardView().LIZ(newConfig);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.AbsFeedCardPagerView", "com_ss_android_ugc_aweme_im_sdk_feed_greet_AbsFeedCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFeedCardPagerView(Context context, String mEventType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.a = mEventType;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        this.g = new C2247511CrC(context);
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 228));
        this.k = -1;
    }
}
