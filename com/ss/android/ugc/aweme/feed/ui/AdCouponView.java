package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C19818112Zc;
import X.C787810Uoa;
import X.C931320aEZ;
import X.C931330aEa;
import X.InterfaceC787820Uob;
import X.RunnableC931310aEY;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AvatarPendant;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.QponInfo;
import com.ss.android.ugc.aweme.feed.model.coupon.CNYBalance;
import com.ss.android.ugc.aweme.feed.model.coupon.CNYData;
import com.ss.android.ugc.aweme.feed.ui.AdCouponView;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AdCouponView extends FrameLayout {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10083t = 0;
    public final ViewGroup a;
    public final LottieAnimationView b;
    public final DuxTextView c;
    public final SmartImageView d;
    public String e;
    public AwemeRawAd f;
    public AvatarPendant g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10084m;
    public CNYData n;
    public TransmitHandler o;
    public AnimatorSet p;
    public final C931330aEa q;
    public final C931320aEZ r;
    public final RunnableC931310aEY s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdCouponView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJII();
    }

    public final boolean LIZIZ() {
        QponInfo qponInfo;
        AvatarPendant avatarPendant = this.g;
        if (avatarPendant != null && (qponInfo = avatarPendant.getQponInfo()) != null && qponInfo.getExchangeValue() > 0) {
            return false;
        }
        return true;
    }

    public final boolean LIZ() {
        String pendantText;
        AvatarPendant avatarPendant;
        String pendantIcon;
        AvatarPendant avatarPendant2;
        String pendantBackground;
        AvatarPendant avatarPendant3 = this.g;
        if (avatarPendant3 == null || (pendantText = avatarPendant3.getPendantText()) == null || pendantText.length() == 0 || (avatarPendant = this.g) == null || (pendantIcon = avatarPendant.getPendantIcon()) == null || pendantIcon.length() == 0 || (avatarPendant2 = this.g) == null || (pendantBackground = avatarPendant2.getPendantBackground()) == null || pendantBackground.length() == 0) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        AwemeRawAd awemeRawAd;
        String scene;
        QponInfo qponInfo;
        if (!LIZIZ() && (awemeRawAd = this.f) != null) {
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            String str = this.e;
            if (str == null) {
                str = "";
            }
            if (StringUtilsKt.isNonNullOrEmpty(creativeIdStr) && StringUtilsKt.isNonNullOrEmpty(str)) {
                ICouponService iCouponServiceLJ = CouponServiceImpl.LJ();
                AvatarPendant avatarPendant = awemeRawAd.getAvatarPendant();
                if (avatarPendant == null || (qponInfo = avatarPendant.getQponInfo()) == null || (scene = qponInfo.getScene()) == null) {
                    scene = "qcpx";
                }
                iCouponServiceLJ.LIZIZ(creativeIdStr, str, scene, null);
            }
        }
    }

    public final void LJI() {
        AnimatorSet animatorSet;
        this.h = false;
        setViewVisible(8);
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        AnimatorSet animatorSet2 = this.p;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.p) != null) {
            animatorSet.end();
        }
    }

    public final void LJII() {
        if (this.j) {
            setViewVisible(8);
            this.j = false;
            this.i = false;
            this.h = false;
            this.k = true;
            this.e = null;
            this.l = false;
            this.f10084m = false;
            this.n = null;
            TransmitHandler transmitHandler = this.o;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.s);
            }
            C787810Uoa.LJII(this.r);
        }
    }

    public final void LIZJ() {
        int balance;
        int exchangeValue;
        int balanceMargin;
        AnimatorSet animatorSet;
        QponInfo qponInfo;
        QponInfo qponInfo2;
        AnimatorSet animatorSet2;
        if (this.j && this.i && this.h && this.l) {
            if (LIZIZ()) {
                setViewVisible(0);
                LIZLLL(0, true);
                AnimatorSet animatorSet3 = this.p;
                if ((animatorSet3 == null || !animatorSet3.isRunning()) && (animatorSet2 = this.p) != null) {
                    animatorSet2.start();
                }
                LottieAnimationView lottieAnimationView = this.b;
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                    return;
                }
                return;
            }
            CNYData cNYData = this.n;
            if (cNYData == null) {
                return;
            }
            CNYBalance cnyData = cNYData.getCnyData();
            if (cnyData != null) {
                balance = cnyData.getBalance();
            } else {
                balance = 0;
            }
            AvatarPendant avatarPendant = this.g;
            if (avatarPendant != null) {
                avatarPendant.setBalanceCNY(balance);
            }
            int i = balance * 1000;
            AvatarPendant avatarPendant2 = this.g;
            if (avatarPendant2 != null && (qponInfo2 = avatarPendant2.getQponInfo()) != null) {
                exchangeValue = qponInfo2.getExchangeValue();
            } else {
                exchangeValue = 0;
            }
            AvatarPendant avatarPendant3 = this.g;
            if (avatarPendant3 != null && (qponInfo = avatarPendant3.getQponInfo()) != null) {
                balanceMargin = qponInfo.getBalanceMargin();
            } else {
                balanceMargin = 0;
            }
            if (i >= exchangeValue + balanceMargin) {
                setViewVisible(0);
                LIZLLL(0, true);
                AnimatorSet animatorSet4 = this.p;
                if ((animatorSet4 == null || !animatorSet4.isRunning()) && (animatorSet = this.p) != null) {
                    animatorSet.start();
                }
                LottieAnimationView lottieAnimationView2 = this.b;
                if (lottieAnimationView2 == null) {
                    return;
                }
                lottieAnimationView2.playAnimation();
                return;
            }
            setViewVisible(8);
            LIZLLL(1, false);
        }
    }

    public final void setViewVisible(int i) {
        boolean z;
        if (getVisibility() != i) {
            setVisibility(i);
            AvatarPendant avatarPendant = this.g;
            if (avatarPendant != null) {
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                avatarPendant.setVisible(z);
            }
            AvatarPendant avatarPendant2 = this.g;
            if (avatarPendant2 != null) {
                avatarPendant2.setClickPosition(0);
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.adc18", "com_ss_android_ugc_aweme_feed_ui_AdCouponView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @JvmStatic
    public static final void LJFF(AdCouponView adCouponView, boolean z) {
        if (adCouponView != null) {
            if (adCouponView.j && adCouponView.LIZ()) {
                if (z && adCouponView.k) {
                    C787810Uoa.LJFF(adCouponView.r, CollectionsKt__CollectionsJVMKt.listOf(ConvertPageType.LIVE_PAGE));
                } else {
                    adCouponView.LJI();
                    C787810Uoa.LJII(adCouponView.r);
                }
                adCouponView.i = z;
                return;
            }
            adCouponView.setViewVisible(8);
        }
    }

    public final void LIZLLL(int i, boolean z) {
        String str;
        Long creativeId;
        String logExtra;
        String pendantText;
        if (z) {
            str = "othershow";
        } else {
            str = "othershow_fail";
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        AwemeRawAd awemeRawAd = this.f;
        Long groupId = null;
        if (awemeRawAd != null) {
            creativeId = awemeRawAd.getCreativeId();
        } else {
            creativeId = null;
        }
        String strValueOf = String.valueOf(creativeId);
        AwemeRawAd awemeRawAd2 = this.f;
        if (awemeRawAd2 != null) {
            logExtra = awemeRawAd2.getLogExtra();
        } else {
            logExtra = null;
        }
        AwemeRawAd awemeRawAd3 = this.f;
        if (awemeRawAd3 != null) {
            groupId = awemeRawAd3.getGroupId();
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, strValueOf, logExtra, String.valueOf(groupId), null);
        c19818112ZcLIZ.LIZLLL("livehead_chrame", "refer");
        AvatarPendant avatarPendant = this.g;
        if (avatarPendant == null || (pendantText = avatarPendant.getPendantText()) == null) {
            pendantText = "";
        }
        c19818112ZcLIZ.LIZJ(pendantText, "coupon_amount");
        c19818112ZcLIZ.LIZJ("coupon", "sub_refer");
        c19818112ZcLIZ.LIZJ(Integer.valueOf(i), "is_insufficient_fallback");
        c19818112ZcLIZ.LJIIIZ();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aEa] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0aEZ] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0aEY] */
    public AdCouponView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.k = true;
        Intrinsics.checkNotNullExpressionValue(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f), "create(...)");
        this.q = new LottieListener() { // from class: X.0aEa
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.LIZ.k = false;
            }
        };
        this.r = new InterfaceC787820Uob() { // from class: X.0aEZ
            @Override // X.InterfaceC787820Uob
            public final void S1(int i2, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i2, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (type == ConvertPageType.LIVE_PAGE) {
                    this.a.LJ();
                }
            }
        };
        this.s = new Runnable() { // from class: X.0aEY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AdCouponView adCouponView = this.a;
                adCouponView.l = true;
                adCouponView.f10084m = true;
                adCouponView.LIZJ();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d09e0, this, true);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ys);
        this.b = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yu);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yt);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yr);
    }
}
