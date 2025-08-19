package com.ss.android.ugc.aweme.commercialize.service;

import X.C09AI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.commercialize.experiment.FeedOptionDialogCommentExp;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.experiment.LongPressAdFeedbackUrlSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class FeedOptionDialogCommentAdImpl implements C09AI {
    public static final FeedOptionDialogCommentAdImpl LIZJ = new FeedOptionDialogCommentAdImpl();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(197));
    public String LIZIZ;

    @Override // X.C09AI
    public final boolean LIZ(Aweme aweme) {
        return LJ(aweme);
    }

    public static boolean LJ(Aweme aweme) {
        if (!((Boolean) FeedOptionDialogCommentExp.LIZ.getValue()).booleanValue() || aweme == null || !aweme.isAd()) {
            return false;
        }
        return true;
    }

    public final boolean LJFF(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJ(aweme)) {
            return false;
        }
        this.LIZIZ = AccountProxyService.userService().getCurUserId();
        if (Intrinsics.areEqual(((Keva) this.LIZ.getValue()).getString("KEY_SHOWED_UID", ""), this.LIZIZ) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isHasConvertHistory()) {
            return false;
        }
        return true;
    }

    @Override // X.C09AI
    public final void LIZIZ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        iAdLogServiceLJI.LJ("long_press", awemeRawAdLIZIZ, "transfeedbackclick", null).LJIIIZ();
        if (aweme == null || !aweme.isAd() || context == null) {
            return;
        }
        String string = Uri.parse((String) LongPressAdFeedbackUrlSettings.LIZ.getValue()).buildUpon().appendQueryParameter("enter_from", "long_press").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AdsUriJumperServiceImpl.LIZ().startAdRifleContainer(context, string, null);
    }

    @Override // X.C09AI
    public final void LIZJ(final View view, Aweme aweme, final Activity activity) {
        Handler handler;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (view != null && LJFF(aweme) && (handler = view.getHandler()) != null) {
            handler.postDelayed(new Runnable() { // from class: X.0X5M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((Keva) this.a.LIZ.getValue()).storeString("KEY_SHOWED_UID", this.a.LIZIZ);
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(true);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                    builder.LJJIIJ = true;
                    builder.LJFF = true;
                    builder.LJIJ = -1;
                    builder.setBubbleText("近期点击过的广告体验如何？");
                    builder.setTextSize(13.0f);
                    builder.setAutoDismissDelayMillis(5000L);
                    builder.build().show(view, 48, true);
                }
            }, 300L);
        }
    }

    @Override // X.C09AI
    public final void LIZLLL(final SmartCircleImageView smartCircleImageView, Aweme aweme, final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (smartCircleImageView != null && LJFF(aweme)) {
            smartCircleImageView.getHandler().postDelayed(new Runnable() { // from class: X.0X5L
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((Keva) this.a.LIZ.getValue()).storeString("KEY_SHOWED_UID", this.a.LIZIZ);
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(true);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                    builder.LJJIIJ = true;
                    builder.LJFF = true;
                    builder.LJIJ = -1;
                    builder.setBubbleText("近期点击过的广告体验如何？");
                    builder.setTextSize(13.0f);
                    builder.setAutoDismissDelayMillis(5000L);
                    builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    builder.build().show(smartCircleImageView, 48, false);
                }
            }, 300L);
        }
    }
}
