package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.antiaddiction;

import X.AbstractC2245231CnW;
import X.C0XNL;
import X.C1540640q5L;
import X.C1740710vI2;
import X.C2246471CpW;
import X.C2246481CpX;
import X.C559630LqQ;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS136S1000000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class AntiAddictionPushBanner extends AbstractC2245231CnW {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy geckoResLoader$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 304));
    public PushState pushState;
    public Animator stateChangeAnimator;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC2245231CnW, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.AbstractC2245231CnW, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.ADDICTION_PUSH;
    }

    public final C1540640q5L getGeckoResLoader() {
        return (C1540640q5L) this.geckoResLoader$delegate.getValue();
    }

    public final void setDefaultUi() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.k0v);
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.laf);
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.kza);
        if (view_$_findCachedViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view_$_findCachedViewById, R.id.laf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (simpleDraweeView != null) {
            simpleDraweeView.setActualImageResource(R.drawable.im_anti_addiction_icon_default);
        }
    }

    public AntiAddictionPushBanner() {
        this.pushState = PushState.NONE;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ != null) {
            try {
                View.inflate(new ContextThemeWrapper(activityLJ, R.style.__res_0x7f120516), R.layout.__res_0x7f0d172e, this);
                DmtTextView dmtTextView = (DmtTextView) _$_findCachedViewById(R.id.content);
                if (dmtTextView != null) {
                    dmtTextView.setText(R.string.__res_0x7f11061b);
                }
                this.pushState = PushState.HOME;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant6", "<i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.AbstractC2245231CnW, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        runWithFallback(new ALambdaS573S0200000_48(this, content, 44));
    }

    private final void runWithFallback(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant6", "ruwfal", "java/lang/Throwable", ProfileManager.VERSION);
            setDefaultUi();
        }
    }

    public final boolean isSmallScreen(Context context) {
        if (UIUtils.px2dip(context, ScreenUtils.getScreenWidth(context)) < 360.0f) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2245231CnW, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        Animator animator = this.stateChangeAnimator;
        if (animator != null) {
            animator.cancel();
        }
        this.stateChangeAnimator = null;
        getGeckoResLoader().LIZJ();
        super.onWindowDismiss(z);
    }

    @Override // X.AbstractC2245231CnW
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(AntiAddictionPushBanner antiAddictionPushBanner, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(antiAddictionPushBanner.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, antiAddictionPushBanner);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.ant.ant6", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_antiaddiction_AntiAddictionPushBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Drawable generateBackground(Context context, C2246471CpW c2246471CpW) {
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_compliance_anti_addiction_push_bg);
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        if (!(drawableMutate instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) drawableMutate) == null) {
            return null;
        }
        int iLIZIZ = C2246481CpX.LIZIZ(-722433, c2246471CpW.LIZLLL());
        int iLIZIZ2 = C2246481CpX.LIZIZ(-787969, c2246471CpW.LJ());
        int iLIZIZ3 = C2246481CpX.LIZIZ(-1711276033, c2246471CpW.LJFF());
        gradientDrawable.setColors(new int[]{iLIZIZ, iLIZIZ2});
        gradientDrawable.setStroke((int) UIUtils.dip2Px(0.7f), iLIZIZ3);
        return gradientDrawable;
    }

    public final void tryOpenTimeManagerPage(AntiAddictionBannerInfo antiAddictionBannerInfo, C2246471CpW c2246471CpW) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            String strLIZ = c2246471CpW.LIZ();
            if (strLIZ != null && (!StringsKt__StringsKt.isBlank(strLIZ))) {
                String enterFrom = antiAddictionBannerInfo.getEnterFrom();
                final ALambdaS136S1000000_48 aLambdaS136S1000000_48 = new ALambdaS136S1000000_48(strLIZ, 3);
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                if (AccountProxyService.userService().isLogin()) {
                    aLambdaS136S1000000_48.invoke();
                    return;
                } else {
                    AccountProxyService.showLogin(topActivity, enterFrom, "click_time_manage", null, new AccountProxyService.OnLoginCallback() { // from class: X.07jP
                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                            AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                        }

                        @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                        public final void onResultOK() {
                            aLambdaS136S1000000_48.invoke();
                        }
                    });
                    return;
                }
            }
            AntiAddictionServiceImpl.LIZIZ().LJJJJIZL(topActivity, antiAddictionBannerInfo.getEnterFrom());
        }
    }
}
