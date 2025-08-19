package kotlin.jvm.internal;

import X.C04CE;
import X.C1030803tn;
import Y.AUListenerS208S0200000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.view.View;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS276S0300000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class ALambdaS0S0411000_1 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0411000_1 aLambdaS0S0411000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" actualShowSecond:");
        sb.append(aLambdaS0S0411000_1.i5);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0411000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0411000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0411000_1.l1);
        campaignLogger.i("CoinAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((CoinAnimationRemindUIHandler) aLambdaS0S0411000_1.l3).LJ.getValue();
            final CoinAnimationRemindUIHandler coinAnimationRemindUIHandler = (CoinAnimationRemindUIHandler) aLambdaS0S0411000_1.l3;
            final View view = (View) aLambdaS0S0411000_1.l0;
            final View view2 = (View) aLambdaS0S0411000_1.l1;
            final boolean z = aLambdaS0S0411000_1.z4;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationRemindUIHandler$onShowBusinessInner$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    final LottieAnimationView lottieAnimationView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    CampaignLogger.INSTANCE.i("CoinAnimationRemindUIHandler", "onShowBusinessInner hideCenterAnimation start");
                    CoinAnimationHandler coinAnimationHandler = (CoinAnimationHandler) coinAnimationRemindUIHandler.LIZLLL.getValue();
                    View view3 = view;
                    final ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(coinAnimationRemindUIHandler, 454);
                    coinAnimationHandler.getClass();
                    coinAnimationHandler.LIZIZ();
                    final View view4 = null;
                    if (view3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d2a);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
                        lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    } else {
                        lottieAnimationView = null;
                    }
                    if (lottieAnimationView != null) {
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        lottieAnimationView.cancelAnimation();
                        lottieAnimationView.setScaleX(1.0f);
                        lottieAnimationView.setScaleY(1.0f);
                    } else {
                        lottieAnimationView = null;
                    }
                    if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d2b)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                        view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(lottieAnimationView, view4, 48));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_animation_remind.CoinAnimationHandler$hideCenterAnimation$hideAnimation$1$2
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS832S0100000_1, (Function0<String>) 451));
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS276S0300000_1(lottieAnimationView, (LottieAnimationView) view4, (View) aLambdaS832S0100000_1, (Function0<Unit>) 12));
                        }
                    });
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
                    valueAnimatorOfFloat.start();
                    coinAnimationHandler.LJ = new WeakReference<>(valueAnimatorOfFloat);
                    CoinAnimationHandler coinAnimationHandler2 = (CoinAnimationHandler) coinAnimationRemindUIHandler.LIZLLL.getValue();
                    View view5 = view2;
                    boolean z2 = z;
                    coinAnimationHandler2.getClass();
                    if (view5 != null) {
                        coinAnimationHandler2.LIZJ = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view5, AFLambdaS353S0000000_1.get$arr$(453), z2));
                    }
                }
            }, aLambdaS0S0411000_1.i5 * 1000);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0411000_1 aLambdaS0S0411000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0411000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0411000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0411000_1.l1);
        campaignLogger.i("AbsCommonExtendUIHandler", StringBuilderCache.release(sb));
        AbsCommonExtendUIHandler absCommonExtendUIHandler = (AbsCommonExtendUIHandler) aLambdaS0S0411000_1.l3;
        absCommonExtendUIHandler.LJ = true;
        Handler handler = (Handler) absCommonExtendUIHandler.LIZIZ.getValue();
        final View view = (View) aLambdaS0S0411000_1.l1;
        final boolean z = aLambdaS0S0411000_1.z4;
        final AbsCommonExtendUIHandler absCommonExtendUIHandler2 = (AbsCommonExtendUIHandler) aLambdaS0S0411000_1.l3;
        handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.coin_common.AbsCommonExtendUIHandler$onShowBusinessInner$1$extendPlayer$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view2 = view;
                boolean z2 = z;
                AbsCommonExtendUIHandler absCommonExtendUIHandler3 = absCommonExtendUIHandler2;
                absCommonExtendUIHandler3.LJI = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view2, new ALambdaS885S0100000_1(absCommonExtendUIHandler3, 295), z2));
            }
        }, aLambdaS0S0411000_1.i5 * 1000);
        ((AbsCommonExtendUIHandler) aLambdaS0S0411000_1.l3).LJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0411000_1 aLambdaS0S0411000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" actualShowSecond:");
        sb.append(aLambdaS0S0411000_1.i5);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0411000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0411000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0411000_1.l1);
        campaignLogger.i("NodeAnimationRemindUIHandler", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            Handler handler = (Handler) ((NodeAnimationRemindUIHandler) aLambdaS0S0411000_1.l3).LJ.getValue();
            final NodeAnimationRemindUIHandler nodeAnimationRemindUIHandler = (NodeAnimationRemindUIHandler) aLambdaS0S0411000_1.l3;
            final View view = (View) aLambdaS0S0411000_1.l0;
            final View view2 = (View) aLambdaS0S0411000_1.l1;
            final boolean z = aLambdaS0S0411000_1.z4;
            handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeAnimationRemindUIHandler$onShowBusinessInner$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    final LottieAnimationView lottieAnimationView;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    CampaignLogger.INSTANCE.i("NodeAnimationRemindUIHandler", "onShowBusinessInner hideCenterAnimation start");
                    NodeRemindAnimationHandler nodeRemindAnimationHandler = (NodeRemindAnimationHandler) nodeAnimationRemindUIHandler.LIZLLL.getValue();
                    View view3 = view;
                    final ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(nodeAnimationRemindUIHandler, LivePhotoEditExperiments.DEFAULT);
                    nodeRemindAnimationHandler.getClass();
                    nodeRemindAnimationHandler.LIZIZ();
                    final View view4 = null;
                    if (view3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d39);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
                        lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    } else {
                        lottieAnimationView = null;
                    }
                    if (lottieAnimationView != null) {
                        UIUtils.setViewVisibility(lottieAnimationView, 0);
                        lottieAnimationView.cancelAnimation();
                        lottieAnimationView.setScaleX(1.0f);
                        lottieAnimationView.setScaleY(1.0f);
                    } else {
                        lottieAnimationView = null;
                    }
                    if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.d3__res_0x7f0a1edc)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.clearAnimation();
                        UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 0);
                        view4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(lottieAnimationView, view4, 49));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.campaign.coin.alienation.node_remind.NodeRemindAnimationHandler$hideCenterAnimation$hideAnimation$1$2
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS832S0100000_1(aLambdaS832S0100000_1, (Function0<String>) 501));
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ThreadUtilsKt.runOnMainThread(new ALambdaS276S0300000_1(lottieAnimationView, (LottieAnimationView) view4, (View) aLambdaS832S0100000_1, (Function0<Unit>) 13));
                        }
                    });
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.0f, 0.83f, 1.0f));
                    valueAnimatorOfFloat.start();
                    nodeRemindAnimationHandler.LJFF = new WeakReference<>(valueAnimatorOfFloat);
                    NodeRemindAnimationHandler nodeRemindAnimationHandler2 = (NodeRemindAnimationHandler) nodeAnimationRemindUIHandler.LIZLLL.getValue();
                    View view5 = view2;
                    boolean z2 = z;
                    nodeRemindAnimationHandler2.getClass();
                    if (view5 != null) {
                        nodeRemindAnimationHandler2.LIZLLL = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view5, AFLambdaS353S0000000_1.get$arr$(460), z2));
                    }
                }
            }, aLambdaS0S0411000_1.i5 * 1000);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0411000_1 aLambdaS0S0411000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowBusinessInner show animation result:");
        sb.append(zBooleanValue);
        sb.append(" reason:");
        sb.append((C1030803tn) aLambdaS0S0411000_1.l2);
        sb.append(" centerUI:");
        sb.append((View) aLambdaS0S0411000_1.l0);
        sb.append(" extendUI:");
        sb.append((View) aLambdaS0S0411000_1.l1);
        campaignLogger.i("PictureCenterUIHandler", StringBuilderCache.release(sb));
        Handler handler = (Handler) ((PictureCenterUIHandler) aLambdaS0S0411000_1.l3).LIZIZ.getValue();
        final View view = (View) aLambdaS0S0411000_1.l1;
        final boolean z = aLambdaS0S0411000_1.z4;
        final PictureCenterUIHandler pictureCenterUIHandler = (PictureCenterUIHandler) aLambdaS0S0411000_1.l3;
        handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.campaign.coin.alienation.picture_center_extend.PictureCenterUIHandler$onShowBusinessInner$1$extendPlayer$1$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view2 = view;
                boolean z2 = z;
                PictureCenterUIHandler pictureCenterUIHandler2 = pictureCenterUIHandler;
                pictureCenterUIHandler2.LJFF = new WeakReference<>(C04CE.LIZIZ.extendAnimationHelper().LIZ(view2, new ALambdaS885S0100000_1(pictureCenterUIHandler2, 323), z2));
            }
        }, aLambdaS0S0411000_1.i5 * 1000);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0411000_1(int i, C1030803tn c1030803tn, View view, View view2, CoinAnimationRemindUIHandler coinAnimationRemindUIHandler, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i5 = i;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l3 = coinAnimationRemindUIHandler;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0411000_1(C1030803tn c1030803tn, View view, View view2, PictureCenterUIHandler pictureCenterUIHandler, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l3 = pictureCenterUIHandler;
        this.i5 = i;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0411000_1(int i, C1030803tn c1030803tn, View view, View view2, NodeAnimationRemindUIHandler nodeAnimationRemindUIHandler, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.i5 = i;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l3 = nodeAnimationRemindUIHandler;
        this.z4 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0411000_1(C1030803tn c1030803tn, View view, View view2, AbsCommonExtendUIHandler absCommonExtendUIHandler, int i, boolean z, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1030803tn;
        this.l0 = view;
        this.l1 = view2;
        this.l3 = absCommonExtendUIHandler;
        this.i5 = i;
        this.z4 = z;
    }
}
