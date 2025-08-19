package com.ss.android.ugc.campaign.coin.alienation.coin_common;

import X.AbstractC1019903s2;
import X.C04CE;
import X.C04CL;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.InterfaceC1028803tT;
import X.InterfaceC1039503vC;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS0S0411000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public abstract class AbsCommonExtendUIHandler implements C04CL {
    public final AbstractC1019903s2 LIZ;
    public final Lazy LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public WeakReference<AnimatorSet> LJFF;
    public WeakReference<AnimatorSet> LJI;

    @Override // X.C04CL
    public final void LIZJ(float f, View view, View view2) {
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
    }

    public void LJI() {
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        return false;
    }

    public final void LJFF() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LJFF;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LJFF = null;
        WeakReference<AnimatorSet> weakReference2 = this.LJI;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJI = null;
    }

    public AbsCommonExtendUIHandler(AbstractC1019903s2 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((AbsCommonExtendUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AbsCommonExtendUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    @Override // X.C04CL
    public boolean interceptPendantClick(View view) {
        Context context;
        CoinPendantConfBubble bubble;
        if (this.LJ) {
            String bubbleUrl = null;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            if (context == null) {
                CampaignLogger.INSTANCE.e("AbsCommonExtendUIHandler", "interceptPendantClick context null");
                return false;
            }
            CoinPendantConf coinPendantConfLJIIL = this.LIZ.LJIIL();
            if (coinPendantConfLJIIL != null && (bubble = coinPendantConfLJIIL.getBubble()) != null) {
                bubbleUrl = bubble.getBubbleUrl();
            }
            if (!TextUtils.isEmpty(bubbleUrl)) {
                C04CE c04ce = C04CE.LIZIZ;
                InterfaceC1039503vC interfaceC1039503vCRouter = c04ce.router();
                if (interfaceC1039503vCRouter == null) {
                    CampaignLogger.INSTANCE.e("AbsCommonExtendUIHandler", "router is null");
                    return false;
                }
                c04ce.eventHelper().LJFF(this.LIZ.LJ(), false, false);
                Intrinsics.checkNotNull(bubbleUrl);
                interfaceC1039503vCRouter.LIZ(context, bubbleUrl, "coin_pendant_view", null, null);
                return true;
            }
        }
        return false;
    }

    public final void LJ(View view, View view2) {
        CampaignLogger.INSTANCE.i("AbsCommonExtendUIHandler", "clearAllShowAndFinishThis");
        if (view != null) {
            view.clearAnimation();
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        UIUtils.setViewVisibility(view2, 8);
        LJFF();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        this.LIZ.LJIIJJI(false);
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
        campaignLogger.e("AbsCommonExtendUIHandler", StringBuilderCache.release(sb));
        this.LJ = false;
        if (this.LIZLLL) {
            LJ(view, view3);
            return;
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        LJFF();
    }

    @Override // X.C04CL
    public final void LIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        boolean z;
        String content;
        String content2;
        int iIntValue;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        Typeface typeface;
        CoinPendantConfText bubbleSubTitle2;
        boolean zAreEqual;
        CoinPendantConfText bubbleTitle2;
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
        campaignLogger.e("AbsCommonExtendUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConfLJIIL = this.LIZ.LJIIL();
        if (coinPendantConfLJIIL == null) {
            LJ(view, view3);
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZJ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onShowBusinessInner hadShowNodeAnimation:");
            sb5.append(this.LIZLLL);
            campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb5));
            LJFF();
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = view3 instanceof C1040703vO;
            if (z2) {
                C1040703vO c1040703vO3 = (C1040703vO) view3;
                if (c1040703vO3 != null) {
                    c1040703vO3.LIZ(coinPendantConfLJIIL);
                }
                if (z2) {
                    C1040703vO c1040703vO4 = (C1040703vO) view3;
                    if (c1040703vO4 != null) {
                        CoinPendantConfBubble bubble = coinPendantConfLJIIL.getBubble();
                        if (bubble != null && (bubbleTitle2 = bubble.getBubbleTitle()) != null) {
                            zAreEqual = Intrinsics.areEqual(bubbleTitle2.getNeedBold(), Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        c1040703vO4.setMainTitleBold(zAreEqual);
                    }
                    if (z2 && (c1040703vO2 = (C1040703vO) view3) != null) {
                        CoinPendantConfBubble bubble2 = coinPendantConfLJIIL.getBubble();
                        if (bubble2 != null && (bubbleSubTitle2 = bubble2.getBubbleSubTitle()) != null && Intrinsics.areEqual(bubbleSubTitle2.getNeedBold(), Boolean.TRUE)) {
                            typeface = Typeface.DEFAULT_BOLD;
                        } else {
                            typeface = Typeface.DEFAULT;
                        }
                        c1040703vO2.setSubBold(typeface);
                    }
                }
            }
            CoinPendantConfBubble bubble3 = coinPendantConfLJIIL.getBubble();
            C04CE c04ce = C04CE.LIZIZ;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            StringBuilder sb6 = StringBuilderCache.get();
            if (bubble3 != null && (bubbleTitle = bubble3.getBubbleTitle()) != null) {
                content = bubbleTitle.getContent();
            } else {
                content = null;
            }
            sb6.append(content);
            sb6.append(';');
            if (bubble3 != null && (bubbleSubTitle = bubble3.getBubbleSubTitle()) != null) {
                content2 = bubbleSubTitle.getContent();
            } else {
                content2 = null;
            }
            sb6.append(content2);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb6), coinPendantConfLJIIL.getLogExtra());
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConfLJIIL, z);
            }
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
            CoinPendantConfBubble bubble4 = coinPendantConfLJIIL.getBubble();
            if (bubble4 != null && (bubbleShowSeconds = bubble4.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            if (view3 != null) {
                c04ce.extendAnimationHelper().LJFF(view3);
                this.LJFF = new WeakReference<>(c04ce.extendAnimationHelper().LJ(view3, z, this.LIZ.LJ(), 0, new ALambdaS0S0411000_1(reason, view, view3, this, iCoerceAtLeast, z, 1)));
            }
            this.LIZLLL = true;
            this.LIZJ = false;
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb7.append(this.LIZJ);
        sb7.append(' ');
        campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb7));
    }
}
