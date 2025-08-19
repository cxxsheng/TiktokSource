package com.ss.android.ugc.aweme.following.recent;

import X.C0M2U;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQUIModule;
import com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RecentUpdateUnreadIndicatorModule extends DetailFeedQUIModule<RecentUpdateFeedParam> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "RecentUpdateUnreadIndicatorModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0M2U(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentUpdateUnreadIndicatorModule(int i, IDetailFeedContext<RecentUpdateFeedParam> detailFeedContext) {
        super(i, detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(final Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DetailFeedUnReadVideoNumIndicatorView detailFeedUnReadVideoNumIndicatorView = new DetailFeedUnReadVideoNumIndicatorView(context) { // from class: X.1APn
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.DetailFeedUnReadVideoIndicatorView", "com_ss_android_ugc_aweme_following_ui_DetailFeedUnReadVideoIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.ss.android.ugc.aweme.detail.ui.indicator.DetailFeedUnReadVideoNumIndicatorView
            public final void LIZJ(int i, int i2) {
                if (getMLastIndex() != getMCurIndex() && getMCurIndex() != i) {
                    setMLastIndex(getMCurIndex());
                }
                setMCurIndex(i);
                LIZ();
                if (i2 <= 1) {
                    ViewUtils.LJIILIIL(this, 8);
                    return;
                }
                if (i2 <= 5) {
                    ViewUtils.LJIILIIL(this, 0);
                    ViewUtils.LJIILIIL(getMOftenWatchIndicator(), 0);
                    ViewUtils.LJIILIIL(getMRecyclerView(), 8);
                } else {
                    ViewUtils.LJIILIIL(this, 0);
                    ViewUtils.LJIILIIL(getMRecyclerView(), 0);
                    ViewUtils.LJIILIIL(getMOftenWatchIndicator(), 8);
                }
                LIZLLL(i, i2);
                LIZIZ(i, i2);
            }
        };
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388627;
            layoutParams.setMarginStart(DimensUtilKt.getDp(12));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(detailFeedUnReadVideoNumIndicatorView, layoutParams);
        }
        return detailFeedUnReadVideoNumIndicatorView;
    }
}
