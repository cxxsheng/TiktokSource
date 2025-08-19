package com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble;

import X.C04CE;
import X.C04CL;
import X.C1010403qV;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1135110fXG;
import X.InterfaceC1021603sJ;
import android.os.Handler;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class NewUserLandingBubbleUIHandler implements C04CL {
    public final NewUserLandingBubbleBusinessOwner LIZ;
    public final Lazy LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public NewUserLandingBubbleUIHandler(NewUserLandingBubbleBusinessOwner bizOwner) {
        Intrinsics.checkNotNullParameter(bizOwner, "bizOwner");
        this.LIZ = bizOwner;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((NewUserLandingBubbleUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.new_user_landing_bubble.NewUserLandingBubbleUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "NewUserLandingBubbleUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2) {
        C1135110fXG c1135110fXG;
        CampaignLogger.INSTANCE.i("NewUserLandingBubbleUIHandler", "clearAllShowAndFinishThis");
        if (view != null) {
            view.clearAnimation();
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        if (view2 instanceof C1135110fXG) {
            c1135110fXG = (C1135110fXG) view2;
        } else {
            c1135110fXG = null;
        }
        if (c1135110fXG != null) {
            c1135110fXG.LIZIZ(false, null);
        }
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        NewUserLandingBubbleBusinessOwner newUserLandingBubbleBusinessOwner = this.LIZ;
        if (newUserLandingBubbleBusinessOwner.LIZJ != null) {
            newUserLandingBubbleBusinessOwner.LIZJ = null;
            C1028103tM.LIZIZ(newUserLandingBubbleBusinessOwner);
        }
        this.LIZLLL = false;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        sb.append(" hadShowNodeAnimation:");
        sb.append(this.LIZLLL);
        campaignLogger.e("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            LJ(view, view3);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        final C1135110fXG c1135110fXG;
        boolean z;
        int iIntValue;
        Integer bubbleShowSeconds;
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusiness centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(' ');
        sb.append(reason);
        campaignLogger.e("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        if (coinPendantConf == null) {
            LJ(view, view3);
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (view3 instanceof C1135110fXG) {
            c1135110fXG = (C1135110fXG) view3;
        } else {
            c1135110fXG = null;
        }
        if (this.LIZJ && c1135110fXG != null) {
            if (this.LIZLLL) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZLLL);
                sb5.append(",this need check");
                campaignLogger.w("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb5));
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.eventHelper().LJIIIZ("", coinPendantConf.getLogExtra());
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            if (bubble != null && (bubbleShowSeconds = bubble.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            final int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            c1135110fXG.setVisibility(0);
            InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
            this.LIZ.getClass();
            interfaceC1021603sJExtendAnimationHelper.LIZLLL(c1135110fXG, 12, coinPendantConf.getBubble(), z, new C1010403qV() { // from class: X.03rt
                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                public final void onFailed() {
                    this.LIZ.LJ(null, c1135110fXG);
                }

                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                public final void LIZJ(boolean z2) {
                    Handler handler = (Handler) this.LIZ.LIZIZ.getValue();
                    final C1135110fXG c1135110fXG2 = c1135110fXG;
                    final NewUserLandingBubbleUIHandler newUserLandingBubbleUIHandler = this.LIZ;
                    handler.postDelayed(new Runnable() { // from class: X.03rv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1135110fXG c1135110fXG3 = c1135110fXG2;
                            final NewUserLandingBubbleUIHandler newUserLandingBubbleUIHandler2 = newUserLandingBubbleUIHandler;
                            c1135110fXG3.LIZIZ(true, new C1010403qV() { // from class: X.03ru
                                @Override // X.C1010403qV, X.InterfaceC1133320fUN
                                public final void LIZJ(boolean z3) {
                                    NewUserLandingBubbleBusinessOwner newUserLandingBubbleBusinessOwner = newUserLandingBubbleUIHandler2.LIZ;
                                    if (newUserLandingBubbleBusinessOwner.LIZJ != null) {
                                        newUserLandingBubbleBusinessOwner.LIZJ = null;
                                        C1028103tM.LIZIZ(newUserLandingBubbleBusinessOwner);
                                    }
                                }
                            });
                        }
                    }, iCoerceAtLeast * 1000);
                }
            });
            this.LIZLLL = true;
            this.LIZJ = false;
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb6.append(this.LIZJ);
        sb6.append(", pendantExtendView=");
        sb6.append(c1135110fXG);
        campaignLogger.i("NewUserLandingBubbleUIHandler", StringBuilderCache.release(sb6));
        LJ(view, view3);
    }
}
