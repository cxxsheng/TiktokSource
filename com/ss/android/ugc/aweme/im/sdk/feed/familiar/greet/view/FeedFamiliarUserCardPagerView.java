package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C0XNL;
import X.C2247211Cqi;
import X.InterfaceC2247331Cqu;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FeedFamiliarUserCardPagerView extends FeedIMGreetSingleCardPagerView {
    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedIMGreetSingleCardPagerView, com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView
    public int getInflateLayoutId() {
        return R.layout.__res_0x7f0d17d7;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, X.InterfaceC1676010tbg
    public final void unBind() {
        super.unBind();
        InterfaceC2247331Cqu mCardViewRoot = getMCardViewRoot();
        if (mCardViewRoot != null) {
            mCardViewRoot.unbind();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedIMGreetSingleCardPagerView
    public final void LJIIIIZZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2247211Cqi c2247211Cqi = new C2247211Cqi(context);
        c2247211Cqi.setId(R.id.k8l);
        SceneContextHookUtil.setViewInvokePoint(c2247211Cqi, "com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedFamiliarUserCardPagerView.addCardView()");
        container.addView(c2247211Cqi, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.FeedIMGreetSingleCardPagerView, com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.FeedFamiliarUserCardPagerView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_FeedFamiliarUserCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFamiliarUserCardPagerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
