package com.ss.android.ugc.campaign.coin.alienation.picture_center_extend;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1034203uL;
import X.C1040703vO;
import X.C689430QuI;
import X.InterfaceC1021603sJ;
import X.InterfaceC1028803tT;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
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
public final class PictureCenterUIHandler implements C04CL {
    public final PictureCenterBusinessOwner LIZ;
    public final Lazy LIZIZ;
    public volatile boolean LIZJ;
    public boolean LIZLLL;
    public WeakReference<AnimatorSet> LJ;
    public WeakReference<AnimatorSet> LJFF;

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

    public final void LJFF() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LJ;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        this.LJ = null;
        WeakReference<AnimatorSet> weakReference2 = this.LJFF;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJFF = null;
    }

    public PictureCenterUIHandler(PictureCenterBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((PictureCenterUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PictureCenterUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void LJ(View view, View view2) {
        CampaignLogger.INSTANCE.i("PictureCenterUIHandler", "clearAllShowAndFinishThis");
        if (view != null) {
            view.clearAnimation();
        }
        if (view2 != null) {
            view2.clearAnimation();
        }
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view2, 8);
        LJFF();
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
        PictureCenterBusinessOwner pictureCenterBusinessOwner = this.LIZ;
        if (pictureCenterBusinessOwner.LIZJ != null) {
            pictureCenterBusinessOwner.LIZJ = null;
            C1028103tM.LIZIZ(pictureCenterBusinessOwner);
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
        campaignLogger.e("PictureCenterUIHandler", StringBuilderCache.release(sb));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String content;
        String content2;
        int iIntValue;
        Integer bubbleShowSeconds;
        C1040703vO c1040703vO;
        CoinPendantConfText bubbleSubTitle;
        CoinPendantConfText bubbleTitle;
        C1040703vO c1040703vO2;
        ImageView imageView;
        int iIntValue2;
        int iIntValue3;
        String url;
        Integer width;
        Integer height;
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
        campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
        if (coinPendantConf == null) {
            LJ(view, view3);
            return;
        }
        if (!C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onShowBusiness pendantState not expand,state is ");
            sb2.append(pendantState);
            campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb2));
            LJ(view, view3);
            return;
        }
        if (reason.LIZJ() && !C1034203uL.LIZIZ(pendantState)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onShowBusiness pendantState not true reason,state is ");
            sb3.append(pendantState);
            campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb3));
            LJ(view, view3);
            return;
        }
        if (reason.LJ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onShowBusiness pendantState not true reason,state is ");
            sb4.append(pendantState);
            campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb4));
            return;
        }
        if (this.LIZJ) {
            if (this.LIZLLL) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onShowBusinessInner hadShowNodeAnimation:");
                sb5.append(this.LIZLLL);
                sb5.append(",this need check");
                campaignLogger.w("PictureCenterUIHandler", StringBuilderCache.release(sb5));
            }
            LJFF();
            if (pendantState.LIZ == 1) {
                z = true;
            } else {
                z = false;
            }
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d2x);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                CoinPendantConfCenterPicture centerPicture = coinPendantConf.getCenterPicture();
                if (centerPicture != null && (height = centerPicture.getHeight()) != null) {
                    iIntValue2 = height.intValue();
                } else {
                    iIntValue2 = 0;
                }
                int iLIZ = C689430QuI.LIZ(iIntValue2);
                CoinPendantConfCenterPicture centerPicture2 = coinPendantConf.getCenterPicture();
                if (centerPicture2 != null && (width = centerPicture2.getWidth()) != null) {
                    iIntValue3 = width.intValue();
                } else {
                    iIntValue3 = 0;
                }
                int iLIZ2 = C689430QuI.LIZ(iIntValue3);
                CoinPendantConfCenterPicture centerPicture3 = coinPendantConf.getCenterPicture();
                if (centerPicture3 != null) {
                    url = centerPicture3.getUrl();
                } else {
                    url = null;
                }
                if (!TextUtils.isEmpty(url)) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLoad.intoImageView(imageView);
                    lightenImageRequestBuilderLoad.display();
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("suitCenterContent url:");
                sb6.append(url);
                sb6.append(" iconWidth:");
                sb6.append(iLIZ2);
                sb6.append(" iconHeight:");
                sb6.append(iLIZ);
                campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb6));
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.width = iLIZ2;
                layoutParams.height = iLIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            }
            boolean z2 = view3 instanceof C1040703vO;
            if (z2 && (c1040703vO2 = (C1040703vO) view3) != null) {
                c1040703vO2.LIZ(coinPendantConf);
            }
            CoinPendantConfBubble bubble = coinPendantConf.getBubble();
            C04CE c04ce = C04CE.LIZIZ;
            InterfaceC1028803tT interfaceC1028803tTEventHelper = c04ce.eventHelper();
            StringBuilder sb7 = StringBuilderCache.get();
            if (bubble != null && (bubbleTitle = bubble.getBubbleTitle()) != null) {
                content = bubbleTitle.getContent();
            } else {
                content = null;
            }
            sb7.append(content);
            sb7.append(';');
            if (bubble != null && (bubbleSubTitle = bubble.getBubbleSubTitle()) != null) {
                content2 = bubbleSubTitle.getContent();
            } else {
                content2 = null;
            }
            sb7.append(content2);
            interfaceC1028803tTEventHelper.LJIIIZ(StringBuilderCache.release(sb7), coinPendantConf.getLogExtra());
            if (z2 && (c1040703vO = (C1040703vO) view3) != null) {
                c1040703vO.LIZIZ(coinPendantConf, z);
            }
            UIUtils.setViewVisibility(view, 0);
            QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
            CoinPendantConfBubble bubble2 = coinPendantConf.getBubble();
            if (bubble2 != null && (bubbleShowSeconds = bubble2.getBubbleShowSeconds()) != null) {
                iIntValue = bubbleShowSeconds.intValue();
            } else {
                iIntValue = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIntValue, 2);
            if (view3 != null) {
                c04ce.extendAnimationHelper().LJFF(view3);
                InterfaceC1021603sJ interfaceC1021603sJExtendAnimationHelper = c04ce.extendAnimationHelper();
                this.LIZ.getClass();
                this.LJ = new WeakReference<>(interfaceC1021603sJExtendAnimationHelper.LJ(view3, z, 4, 0, new ALambdaS0S0411000_1(reason, view, view3, this, iCoerceAtLeast, z, 3)));
            }
            this.LIZLLL = true;
            this.LIZJ = false;
            return;
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("onShowBusiness pendantState but data had use ,dateTimeValidity:");
        sb8.append(this.LIZJ);
        sb8.append(' ');
        campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb8));
    }
}
