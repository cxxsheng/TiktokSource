package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C057X;
import X.C0XNL;
import X.C1754050vdY;
import X.C2247371Cqy;
import X.C2247481Cr9;
import X.C396430FZm;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676010tbg;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public abstract class AbsFeedIMGreetPagerView extends FrameLayout implements InterfaceC1676010tbg {
    public View a;
    public LongPressLayout b;
    public FeedSwipeGuideView c;
    public Drawable d;
    public boolean e;
    public boolean f;
    public Aweme g;
    public String h;
    public boolean i;
    public boolean j;
    public C2247481Cr9 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C057X f10683m;
    public IUserActiveViewModel n;
    public final Function1<String, Unit> o;
    public final Function2<Integer, String, Unit> p;

    public void LJI(int i, String str) {
    }

    public void LJII() {
    }

    public abstract String getDefaultBgUrl();

    public abstract /* synthetic */ int getInflateLayoutId();

    public final C057X getAction() {
        return this.f10683m;
    }

    public final Aweme getMAweme() {
        return this.g;
    }

    public final View getMBackgroundView() {
        return this.a;
    }

    public final boolean getMChecked() {
        return this.j;
    }

    public final boolean getMConfigurationChanged() {
        return this.l;
    }

    public final Drawable getMDefaultBgDrawable() {
        return this.d;
    }

    public final String getMEventType() {
        return this.h;
    }

    public final boolean getMHasBindPalletBg() {
        return this.e;
    }

    public final boolean getMHolderIsSelected() {
        return this.f;
    }

    public final LongPressLayout getMLongPressLayout() {
        return this.b;
    }

    public final Function1<String, Unit> getMLongPressListener() {
        return this.o;
    }

    public final boolean getMPageOnResumed() {
        return this.i;
    }

    public final C2247481Cr9 getMPagerViewUIParam() {
        return this.k;
    }

    public final IUserActiveViewModel getMStatusViewModel() {
        return this.n;
    }

    public final FeedSwipeGuideView getMSwipeGuide() {
        return this.c;
    }

    public final Function2<Integer, String, Unit> getReduceIMGreetCardListener() {
        return this.p;
    }

    @Override // X.InterfaceC1676010tbg
    public void unBind() {
        IMLog iMLog = IMLog.LIZ;
    }

    private final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    @Override // X.InterfaceC1676010tbg
    public void LIZJ() {
        this.f = false;
        IUserActiveViewModel iUserActiveViewModel = this.n;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(false);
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

    @Override // X.InterfaceC1676010tbg
    public final void onDestroyView() {
        IMLog iMLog = IMLog.LIZ;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            AnimatorSet animatorSet = feedSwipeGuideView.b;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            feedSwipeGuideView.b = null;
        }
    }

    public final void LJ() {
        double d;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            int bottomTabHeight = getBottomTabHeight();
            int bottomSpaceHeight = getBottomSpaceHeight();
            C2247481Cr9 c2247481Cr9 = this.k;
            if (!c2247481Cr9.LIZIZ && !c2247481Cr9.LIZJ) {
                d = 20.0d;
            } else {
                d = 6.0d;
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
        C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
        if (3 > C1754050vdY.LJ().LIZ.getInt("key_familiar_feed_im_greet_swipe_guide_count", 0)) {
            C2247481Cr9 c2247481Cr9 = this.k;
            if (!c2247481Cr9.LIZIZ && !this.l && !c2247481Cr9.LIZLLL) {
                FeedSwipeGuideView feedSwipeGuideView = this.c;
                if (feedSwipeGuideView != null) {
                    feedSwipeGuideView.LIZIZ();
                    return;
                }
                return;
            }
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

    public final void setAction(C057X c057x) {
        this.f10683m = c057x;
    }

    public final void setMAweme(Aweme aweme) {
        this.g = aweme;
    }

    public final void setMBackgroundView(View view) {
        this.a = view;
    }

    public final void setMChecked(boolean z) {
        this.j = z;
    }

    public final void setMConfigurationChanged(boolean z) {
        this.l = z;
    }

    public final void setMDefaultBgDrawable(Drawable drawable) {
        this.d = drawable;
    }

    public final void setMHasBindPalletBg(boolean z) {
        this.e = z;
    }

    public final void setMHolderIsSelected(boolean z) {
        this.f = z;
    }

    public final void setMLongPressLayout(LongPressLayout longPressLayout) {
        this.b = longPressLayout;
    }

    public final void setMPageOnResumed(boolean z) {
        this.i = z;
    }

    public final void setMStatusViewModel(IUserActiveViewModel iUserActiveViewModel) {
        this.n = iUserActiveViewModel;
    }

    public final void setMSwipeGuide(FeedSwipeGuideView feedSwipeGuideView) {
        this.c = feedSwipeGuideView;
    }

    public final void setMEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public final void setMPagerViewUIParam(C2247481Cr9 c2247481Cr9) {
        Intrinsics.checkNotNullParameter(c2247481Cr9, "<set-?>");
        this.k = c2247481Cr9;
    }

    @Override // X.InterfaceC1676010tbg
    public final void LIZIZ(boolean z) {
        IMLog iMLog = IMLog.LIZ;
        IUserActiveViewModel iUserActiveViewModel = this.n;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    public final void setBgDrawable(Drawable drawable) {
        View view;
        if (drawable != null && (view = this.a) != null) {
            view.setBackground(drawable);
        }
    }

    @Override // X.InterfaceC1676010tbg
    public void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = new C2247481Cr9(context);
        this.l = true;
        LJFF();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.AbsFeedIMGreetPagerView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_AbsFeedIMGreetPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1676010tbg
    public void onViewHolderSelected(int i) {
        String aid;
        String aid2;
        IMLog iMLog = IMLog.LIZ;
        this.f = true;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null && feedSwipeGuideView.LIZ()) {
            FeedSwipeGuideView feedSwipeGuideView2 = this.c;
            if (feedSwipeGuideView2 != null) {
                feedSwipeGuideView2.a = 0;
            }
            C2247371Cqy c2247371Cqy = C2247371Cqy.LIZ;
            Aweme aweme = this.g;
            if (aweme != null && (aid2 = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid2) && !C2247371Cqy.LJI.contains(aid2)) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeInt("key_familiar_feed_im_greet_swipe_guide_count", c1754050vdYLJ.LIZ.getInt("key_familiar_feed_im_greet_swipe_guide_count", 0) + 1);
            }
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            C2247371Cqy c2247371Cqy2 = C2247371Cqy.LIZ;
            C2247371Cqy.LJJIII(aid);
        }
        IUserActiveViewModel iUserActiveViewModel = this.n;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(true);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbsFeedIMGreetPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1676010tbg
    public void bind(Aweme aweme, int i) {
        String aid;
        if (aweme == null) {
            return;
        }
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid)) {
            return;
        }
        this.g = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFeedIMGreetPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = "homepage_familiar";
        this.k = new C2247481Cr9(context);
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
        UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.FEED_FAMILIAR_PULL;
        imUserActiveServiceImplLIZ.getClass();
        this.n = ImUserActiveServiceImpl.LJIILIIL(context, userActiveFetchScene, true, true);
        this.o = new ALambdaS932S0100000_48(this, 210);
        this.p = new ALambdaS959S0100000_22(this, 33);
    }

    @Override // X.InterfaceC1676010tbg
    public void LIZLLL(String eventType, InterfaceC1659530tB6 feedContext, C057X c057x) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = eventType;
        this.f10683m = c057x;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apg);
        this.b = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23);
        this.c = (FeedSwipeGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlw);
    }
}
