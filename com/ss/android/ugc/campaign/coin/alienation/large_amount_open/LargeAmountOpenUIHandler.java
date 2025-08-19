package com.ss.android.ugc.campaign.coin.alienation.large_amount_open;

import X.C04CE;
import X.C04CL;
import X.C1028103tM;
import X.C1030803tn;
import X.C1034103uK;
import X.C1127350fKk;
import X.C1132900fTh;
import X.C1135130fXI;
import X.C689430QuI;
import X.InterfaceC1032403u3;
import android.animation.AnimatorSet;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterPicture;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchCircleProgressView;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LargeAmountOpenUIHandler implements C04CL {
    public static final /* synthetic */ int LJIIJ = 0;
    public final LargeAmountOpenBusinessOwner LIZ;
    public boolean LIZIZ;
    public volatile boolean LIZJ;
    public int LIZLLL;
    public WeakReference<View> LJ;
    public WeakReference<View> LJFF;
    public WeakReference<AnimatorSet> LJI;
    public WeakReference<AnimatorSet> LJII;
    public final Lazy LJIIIIZZ;
    public float LJIIIZ;

    @Override // X.C04CL
    public final boolean interceptPendantClick(View view) {
        return false;
    }

    public final void LJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        QmiHandler.removeCallbacksAndMessages2((Handler) this.LJIIIIZZ.getValue(), null);
        WeakReference<AnimatorSet> weakReference = this.LJI;
        this.LJI = null;
        if (weakReference != null && (animatorSet2 = weakReference.get()) != null && animatorSet2.isRunning()) {
            animatorSet2.cancel();
        }
        WeakReference<AnimatorSet> weakReference2 = this.LJII;
        this.LJII = null;
        if (weakReference2 != null && (animatorSet = weakReference2.get()) != null && animatorSet.isRunning()) {
            animatorSet.cancel();
        }
        this.LJII = null;
    }

    public LargeAmountOpenUIHandler(LargeAmountOpenBusinessOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy((LargeAmountOpenUIHandler$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LargeAmountOpenUIHandler$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static void LJII(View view) {
        WatchCircleProgressView watchCircleProgressView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3v);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof WatchCircleProgressView) && (watchCircleProgressView = (WatchCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            UIUtils.setViewVisibility(watchCircleProgressView, 0);
            watchCircleProgressView.setProgress(C04CE.LIZIZ.dyProgress());
        }
    }

    @Override // X.C04CL
    public final boolean interceptCloseClick(View view) {
        Object parent;
        View view2;
        ViewParent parent2;
        CoinPendantView coinPendantView;
        ImageView businessClose;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        if (view2 != null && view2.getId() == R.id.gp_) {
            ViewParent parent3 = view.getParent();
            if (parent3 != null) {
                parent2 = parent3.getParent();
            } else {
                parent2 = null;
            }
            if ((parent2 instanceof CoinPendantView) && (coinPendantView = (CoinPendantView) parent2) != null && (businessClose = coinPendantView.getBusinessClose()) != null) {
                UIUtils.setViewVisibility(businessClose, 8);
            }
        }
        LargeAmountOpenBusinessOwner largeAmountOpenBusinessOwner = this.LIZ;
        largeAmountOpenBusinessOwner.LIZJ = null;
        C1028103tM.LIZIZ(largeAmountOpenBusinessOwner);
        return false;
    }

    public final void LJI(View view, CoinPendantConf coinPendantConf) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        int iIntValue;
        Integer width;
        Integer height;
        String url = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3y);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            CoinPendantConfCenterPicture centerPicture = coinPendantConf.getCenterPicture();
            int iIntValue2 = 0;
            if (centerPicture != null && (height = centerPicture.getHeight()) != null) {
                iIntValue = height.intValue();
            } else {
                iIntValue = 0;
            }
            int iLIZ = C689430QuI.LIZ(iIntValue);
            CoinPendantConfCenterPicture centerPicture2 = coinPendantConf.getCenterPicture();
            if (centerPicture2 != null && (width = centerPicture2.getWidth()) != null) {
                iIntValue2 = width.intValue();
            }
            int iLIZ2 = C689430QuI.LIZ(iIntValue2);
            CoinPendantConfCenterPicture centerPicture3 = coinPendantConf.getCenterPicture();
            if (centerPicture3 != null) {
                url = centerPicture3.getUrl();
            }
            if (!TextUtils.isEmpty(url)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) url);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("suitCenterContent url:");
            sb.append(url);
            sb.append(" iconWidth:");
            sb.append(iLIZ2);
            sb.append(" iconHeight:");
            sb.append(iLIZ);
            campaignLogger.i("LargeAmountOpenUIHandler", StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = iLIZ2;
            layoutParams.height = iLIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }

    @Override // X.C04CL
    public final void LIZJ(final float f, final View view, View view2) {
        if (f == 0.0f || f == 1.0f || Math.abs(this.LJIIIZ - f) >= 0.005f) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.03tB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    WatchCircleProgressView watchCircleProgressView;
                    View view3 = view;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    if (view3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d3v);
                    }
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof WatchCircleProgressView) && (watchCircleProgressView = (WatchCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                        watchCircleProgressView.setProgress(f);
                    }
                }
            });
            this.LJIIIZ = f;
        }
    }

    public final void LJFF(View view, CoinPendantConf coinPendantConf, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PendantCapsuleView pendantCapsuleView;
        String color;
        Float fValueOf = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d3w);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof PendantCapsuleView) {
            pendantCapsuleView = (PendantCapsuleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            pendantCapsuleView = null;
        }
        CoinPendantCapsule pendantCommonCapsule = coinPendantConf.getPendantCommonCapsule();
        if (pendantCommonCapsule != null && !z) {
            if (pendantCapsuleView != null) {
                CoinPendantBackground background = pendantCommonCapsule.getBackground();
                if (background != null) {
                    color = background.getColor();
                } else {
                    color = null;
                }
                CoinPendantBackground background2 = pendantCommonCapsule.getBackground();
                if (background2 != null) {
                    fValueOf = Float.valueOf(background2.getAlpha());
                }
                pendantCapsuleView.showCapsule(new C1127350fKk(new C1135130fXI(color, fValueOf, "#FFFFFF", Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(100.0f)), new C1132900fTh(pendantCommonCapsule.getTextList(), null, null, null, null, false, null, 32, 94), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 60, null, null, 14332), false);
                UIUtils.setViewVisibility(pendantCapsuleView, 0);
                return;
            }
            return;
        }
        if (pendantCapsuleView == null) {
            return;
        }
        UIUtils.setViewVisibility(pendantCapsuleView, 8);
    }

    @Override // X.C04CL
    public final void LIZLLL(int i, View view, View view2, View view3) {
        if (i != 0) {
            if (i == 1) {
                this.LIZLLL = 1;
                return;
            }
            return;
        }
        if (this.LIZLLL == 1 && this.LIZIZ) {
            LJ();
            C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
            UIUtils.setViewVisibility(view3, 8);
            this.LIZIZ = false;
            CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
            if (coinPendantConf != null) {
                LJFF(view, coinPendantConf, false);
            }
        }
        this.LIZLLL = 0;
    }

    @Override // X.C04CL
    public final void LIZIZ(View view, View view2, View view3, C1030803tn reason, C1034103uK pendantState) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(pendantState, "pendantState");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideBusiness reason:");
        sb.append(reason);
        sb.append(" centerUI:");
        sb.append(view);
        sb.append(" extendUI:");
        sb.append(view3);
        sb.append(" pendantState:");
        sb.append(pendantState);
        campaignLogger.i("LargeAmountOpenUIHandler", StringBuilderCache.release(sb));
        this.LJ = null;
        this.LJFF = null;
        int i = reason.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return;
                    }
                    LJ();
                    C04CE.LIZIZ.extendAnimationHelper().LJFF(view3);
                    UIUtils.setViewVisibility(view3, 8);
                    return;
                }
                campaignLogger.e("LargeAmountOpenUIHandler", "onHideBusiness REASON_COIN_CHANGE_BY_EXPAND_OR_EDGE maybe some wrong");
                return;
            }
            LJ();
            C04CE c04ce = C04CE.LIZIZ;
            c04ce.extendAnimationHelper().LJFF(view3);
            c04ce.extendAnimationHelper().LIZJ(view, true);
            CoinPendantConf coinPendantConf = this.LIZ.LIZJ;
            if (coinPendantConf == null) {
                return;
            }
            LJFF(view, coinPendantConf, false);
            return;
        }
        LJ();
        UIUtils.setViewVisibility(view, 8);
        UIUtils.setViewVisibility(view3, 8);
        C04CE c04ce2 = C04CE.LIZIZ;
        c04ce2.extendAnimationHelper().LIZJ(view, false);
        InterfaceC1032403u3 interfaceC1032403u3PendantUIHelper = c04ce2.pendantUIHelper();
        if (interfaceC1032403u3PendantUIHelper == null) {
            return;
        }
        interfaceC1032403u3PendantUIHelper.LIZLLL(view, BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea A[PHI: r7
      0x00ea: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:52:0x00e8, B:50:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C04CL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r18, android.view.View r19, android.view.View r20, X.C1030803tn r21, X.C1034103uK r22) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.campaign.coin.alienation.large_amount_open.LargeAmountOpenUIHandler.LIZ(android.view.View, android.view.View, android.view.View, X.03tn, X.03uK):void");
    }
}
