package com.ss.android.ugc.aweme.bigcard;

import X.C0XNL;
import X.C1163980gHp;
import X.C19344610fR;
import X.C19365310im;
import X.C785000Uk3;
import X.InterfaceC1675930tbY;
import X.InterfaceC19352610gj;
import X.InterfaceC19365510io;
import X.RunnableC19364710ig;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bigcard.AbsFeedCardPagerView;
import com.ss.android.ugc.aweme.bigcard.exp.FamiliarFeedMateCardTextSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class AbsFeedCardPagerView extends FrameLayout implements InterfaceC1675930tbY, InterfaceC19352610gj {
    public String a;
    public View b;
    public FeedSwipeGuideView c;
    public Drawable d;
    public boolean e;
    public View f;
    public C19365310im g;
    public Aweme h;
    public final Lazy i;
    public boolean j;
    public int k;
    public C1163980gHp l;

    public abstract void LJFF(String str);

    public abstract /* synthetic */ int getAwemeType();

    public double getCustomSwipeGuideLayoutBottomMargin() {
        return 0.0d;
    }

    public abstract String getDefaultBgUrl();

    public abstract InterfaceC19365510io getMCardView();

    @Override // android.view.View, X.InterfaceC1675930tbY
    public abstract /* synthetic */ String getTag();

    public abstract /* synthetic */ int getViewHolderType();

    public final C1163980gHp getCardContext() {
        return this.l;
    }

    @Override // X.InterfaceC19352610gj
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

    public final FeedSwipeGuideView getMSwipeGuide() {
        return this.c;
    }

    @Override // X.InterfaceC19352610gj
    public final int getPagerViewMeasureHeight() {
        return getMeasuredHeight();
    }

    @Override // X.InterfaceC1675930tbY, X.InterfaceC19352610gj
    public String getAwemeUniqueKey() {
        String aid;
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    public final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    public final C785000Uk3 getMFeedSwipeGuideManager() {
        return (C785000Uk3) this.i.getValue();
    }

    @Override // X.InterfaceC1675930tbY
    public String getMusicURL() {
        return RelationService.INSTANCE.abService().LJIILLIIL(getAwemeUniqueKey());
    }

    public void unBind() {
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            AnimatorSet animatorSet = feedSwipeGuideView.c;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            feedSwipeGuideView.c = null;
        }
    }

    public final int getBottomSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id.bottom_space);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    public void LIZLLL() {
        if (!this.g.LIZIZ && !this.j) {
            FeedSwipeGuideView feedSwipeGuideView = this.c;
            if (feedSwipeGuideView != null) {
                String bottomSwipeGuideText = FamiliarFeedMateCardTextSettings.INSTANCE.get().getBottomSwipeGuideText();
                if (bottomSwipeGuideText == null) {
                    bottomSwipeGuideText = "上滑查看更多内容";
                }
                feedSwipeGuideView.setText(bottomSwipeGuideText);
            }
            FeedSwipeGuideView feedSwipeGuideView2 = this.c;
            if (feedSwipeGuideView2 != null) {
                feedSwipeGuideView2.setVisibility(0);
                return;
            }
            return;
        }
        FeedSwipeGuideView feedSwipeGuideView3 = this.c;
        if (feedSwipeGuideView3 == null) {
            return;
        }
        AnimatorSet animatorSet = feedSwipeGuideView3.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        feedSwipeGuideView3.c = null;
        feedSwipeGuideView3.setVisibility(8);
    }

    public void LJ() {
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apg);
        this.c = (FeedSwipeGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zlw);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j7__res_0x7f0a452e);
        LJFF("initBackground");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(getDefaultBgUrl());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.loadBitmap(new C19344610fR() { // from class: X.10ih
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                AbsFeedCardPagerView absFeedCardPagerView = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initBackground: onCompleted, bitmap=");
                sb.append(bitmap);
                absFeedCardPagerView.LJFF(StringBuilderCache.release(sb));
                if (bitmap == null) {
                    return;
                }
                this.a.setMDefaultBgDrawable(new BitmapDrawable(this.a.getResources(), bitmap));
                if (!this.a.getMHasBindPalletBg()) {
                    AbsFeedCardPagerView absFeedCardPagerView2 = this.a;
                    absFeedCardPagerView2.setBgDrawable(absFeedCardPagerView2.getMDefaultBgDrawable());
                }
            }
        });
        View view = this.f;
        if (view != null) {
            view.getLayoutParams().height = (int) (this.g.LIZ * 0.35d);
            view.requestLayout();
        }
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            TimonTransmit.android_view_View_post(feedSwipeGuideView, new RunnableC19364710ig(this, feedSwipeGuideView));
        }
    }

    public void bind(Aweme aweme) {
        this.h = aweme;
    }

    public final void setCardContext(C1163980gHp c1163980gHp) {
        this.l = c1163980gHp;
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

    public final void setMSwipeGuide(FeedSwipeGuideView feedSwipeGuideView) {
        this.c = feedSwipeGuideView;
    }

    public final void setMEventType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setBgDrawable(Drawable drawable) {
        View view;
        if (drawable != null && (view = this.b) != null) {
            view.setBackground(drawable);
        }
    }

    @Override // X.InterfaceC1675930tbY
    public void setContext(C1163980gHp cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.l = cardContext;
        getMCardView().setContext(cardContext);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.AbsFeedCardPagerView", "com_ss_android_ugc_aweme_bigcard_AbsFeedCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void onViewHolderSelected(int i) {
        AnimatorSet animatorSet;
        this.k = i;
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            AnimatorSet animatorSet2 = feedSwipeGuideView.c;
            if ((animatorSet2 != null && animatorSet2.isStarted()) || ((animatorSet = feedSwipeGuideView.c) != null && animatorSet.isRunning())) {
                FeedSwipeGuideView feedSwipeGuideView2 = this.c;
                if (feedSwipeGuideView2 != null) {
                    feedSwipeGuideView2.getClass();
                }
                getMFeedSwipeGuideManager().LIZ(getAwemeUniqueKey());
            }
        }
    }

    @Override // X.InterfaceC1675930tbY
    public final void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.g = new C19365310im(context);
        this.j = true;
        LIZLLL();
        View view = this.f;
        if (view != null) {
            view.getLayoutParams().height = (int) (this.g.LIZ * 0.35d);
            view.requestLayout();
        }
        FeedSwipeGuideView feedSwipeGuideView = this.c;
        if (feedSwipeGuideView != null) {
            TimonTransmit.android_view_View_post(feedSwipeGuideView, new RunnableC19364710ig(this, feedSwipeGuideView));
        }
        getMCardView().LIZ(newConfig);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsFeedCardPagerView(Context context, String mEventType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.a = mEventType;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        this.g = new C19365310im(context);
        this.i = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 41));
        this.k = -1;
    }
}
