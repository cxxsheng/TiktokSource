package com.ss.android.ugc.incentive_social.sendgold.vm;

import X.AbstractC1079860e69;
import X.C098S;
import X.C1157360g79;
import X.C779860Ubl;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import X.InterpolatorC2184871AWc;
import Y.AConsumerS133S0100000_46;
import Y.AObserverS273S0100000_46;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldApi;
import com.ss.android.ugc.incentive_social.sendgold.SendGoldRequest;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SendGoldPresenter extends AbstractC1079860e69 {
    public ViewGroup a;
    public ImageView b;
    public View c;
    public RotateAnimation d;
    public Disposable e;
    public Aweme f;
    public boolean g;
    public SmartImageView h;
    public final InterpolatorC2184871AWc i = new Interpolator() { // from class: X.1AWc
        /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r4
          0x001f: PHI (r4v4 double) = (r4v3 double), (r4v5 double) binds: [B:6:0x0017, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.animation.TimeInterpolator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final float getInterpolation(float r8) {
            /*
                r7 = this;
                com.ss.android.ugc.incentive_social.sendgold.vm.SendGoldPresenter r6 = r7.LIZ
                double r4 = (double) r8
                r1 = 4596373779694328218(0x3fc999999999999a, double:0.2)
                int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r0 >= 0) goto L22
                r2 = 4614219293217783808(0x4009000000000000, double:3.125)
                double r2 = r2 * r4
                double r2 = r2 * r4
            L10:
                r6.getClass()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 < 0) goto L1f
                r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L20
            L1f:
                r2 = r4
            L20:
                float r0 = (float) r2
                return r0
            L22:
                r1 = 4605380978949069210(0x3fe999999999999a, double:0.8)
                int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                if (r0 <= 0) goto L37
                r2 = -4609152743636992000(0xc009000000000000, double:-3.125)
                double r2 = r2 * r4
                double r2 = r2 * r4
                r0 = 4618722892845154304(0x4019000000000000, double:6.25)
                double r4 = r4 * r0
                double r2 = r2 + r4
                r0 = 4611967493404098560(0x4001000000000000, double:2.125)
                double r2 = r2 - r0
                goto L10
            L37:
                r0 = 4608308318706860032(0x3ff4000000000000, double:1.25)
                double r4 = r4 * r0
                r0 = 4593671619917905920(0x3fc0000000000000, double:0.125)
                double r2 = r4 - r0
                goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: X.InterpolatorC2184871AWc.getInterpolation(float):float");
        }
    };

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean U() {
        boolean z;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if (!(fragmentActivityActivity instanceof FragmentActivity)) {
            fragmentActivityActivity = null;
        }
        if (fragmentActivityActivity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, fragmentActivityActivity);
        if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(fragmentActivityActivity)) {
            z = true;
        } else {
            z = false;
        }
        if (!GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage() || !z) {
            return false;
        }
        return true;
    }

    public final void T() {
        String str;
        String authorUid;
        AwemeLiteStruct liteInfoV2;
        String str2;
        AwemeLiteStruct liteInfoV22;
        W(true);
        SendGoldRequest sendGoldRequest = SendGoldApi.LIZ;
        Aweme aweme = this.f;
        String str3 = "";
        if (aweme == null || (liteInfoV22 = aweme.getLiteInfoV2()) == null || (str = liteInfoV22.taskToken) == null) {
            str = "";
        }
        Aweme aweme2 = this.f;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        Aweme aweme3 = this.f;
        if (aweme3 != null && (liteInfoV2 = aweme3.getLiteInfoV2()) != null && (str2 = liteInfoV2.socialLibraInfo) != null) {
            str3 = str2;
        }
        this.e = SendGoldApi.LIZIZ(str, authorUid, str3, false).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 818), 135), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 819), 135));
    }

    public final void X() {
        Boolean boolValueOf;
        String str;
        Aweme aweme = this.f;
        ImageView imageView = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isFamiliarGroup());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                viewGroup = null;
            }
            UtilityKotlinExtentionsKt.setVisibilityVisible(viewGroup);
        }
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup2 = null;
        }
        viewGroup2.setClickable(true);
        if (this.g) {
            str = "送TA金币";
        } else {
            str = "免费送TA金币";
        }
        getQuery().find(R.id._4cq_res_0x7f0ac517).text(str);
        getQuery().find(R.id.kjo).visibility(0);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
    }

    public final void V() {
        String authorUid;
        String aid;
        String str;
        String eventType = this.videoItemParams.getEventType();
        Aweme aweme = this.f;
        ViewGroup viewGroup = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme2 = this.f;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        boolean zU = U();
        if (this.g) {
            str = "gold_coins";
        } else {
            str = "free_goid_coins";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        eventMapBuilderNewBuilder.appendParam("is_from_task_list", zU ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("button_content", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_light_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsLightShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "0");
        View view = getQuery().find(R.id.lms).view();
        this.c = view;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgShine");
            view = null;
        }
        view.setVisibility(0);
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgShine");
            view2 = null;
        }
        float[] fArr = new float[2];
        View view3 = this.c;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imgShine");
            view3 = null;
        }
        fArr[0] = -view3.getWidth();
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
        } else {
            viewGroup = viewGroup2;
        }
        fArr[1] = viewGroup.getWidth();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", fArr);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setInterpolator(this.i);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1AWb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.c;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgShine");
                    view4 = null;
                }
                view4.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view4 = this.a.c;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imgShine");
                    view4 = null;
                }
                view4.setVisibility(8);
            }
        });
        objectAnimatorOfFloat.start();
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        if (fragment != null && (feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)) != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS273S0100000_46(this, 55));
        }
    }

    public final void W(boolean z) {
        String str;
        ViewGroup viewGroup = this.a;
        ImageView imageView = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup = null;
        }
        viewGroup.setClickable(false);
        if (z) {
            str = "";
        } else {
            str = "赠送中";
        }
        getQuery().find(R.id._4cq_res_0x7f0ac517).text(str);
        getQuery().find(R.id.kjo).visibility(8);
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            imageView2 = null;
        }
        imageView2.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.d = rotateAnimation;
        rotateAnimation.setDuration(800L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        ImageView imageView3 = this.b;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            imageView = imageView3;
        }
        imageView.startAnimation(this.d);
    }

    @Override // X.AbstractC1079860e69
    public final void bind(VideoItemParams videoItemParams) {
        TextView textView;
        String str;
        Object settingsByKey;
        AwemeLiteStruct liteInfoV2;
        Aweme aweme;
        AwemeLiteStruct liteInfoV22;
        super.bind(videoItemParams);
        if (videoItemParams != null) {
            this.f = videoItemParams.getAweme();
            this.a = (ViewGroup) getQuery().find(R.id.og__res_0x7f0a60ed).view();
            this.b = (ImageView) getQuery().find(R.id.kf__res_0x7f0a4712).view();
            this.h = (SmartImageView) getQuery().find(R.id.kjo).view();
            Aweme aweme2 = this.f;
            boolean z = false;
            if (aweme2 != null && (liteInfoV2 = aweme2.getLiteInfoV2()) != null && liteInfoV2.hasInteractionGiftTab && (aweme = this.f) != null && (liteInfoV22 = aweme.getLiteInfoV2()) != null && liteInfoV22.showInteractionGiftTab) {
                z = true;
            }
            this.g = z;
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            } else {
                try {
                    if (UGSocialBigFontExperiment.LIZIZ()) {
                        float fLIZ = UGSocialBigFontExperiment.LIZ();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kjo);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                            double d = 14;
                            layoutParams.width = (int) (UnitUtils.dp2px(d) * fLIZ);
                            layoutParams.height = (int) (UnitUtils.dp2px(d) * fLIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kf__res_0x7f0a4712);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            double d2 = 14;
                            layoutParams2.width = (int) (UnitUtils.dp2px(d2) * fLIZ);
                            layoutParams2.height = (int) (UnitUtils.dp2px(d2) * fLIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4cq_res_0x7f0ac517);
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                            textView.setTextSize(1, 14.0f * fLIZ);
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.lms);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                            layoutParams3.width = (int) (UnitUtils.dp2px(25) * fLIZ);
                            layoutParams3.height = (int) (UnitUtils.dp2px(36) * fLIZ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, layoutParams3);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.sen7.vm.sen48", "suilarfon", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("SendGoldPresenter", "suitLargeFont " + th);
                }
            }
            ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
            if (settingsService != null && (settingsByKey = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.button_config.icon_url")) != null && (settingsByKey instanceof String)) {
                str = (String) settingsByKey;
            } else {
                str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/button_icon_coin.png";
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            X();
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                viewGroup2 = null;
            }
            Observable<Unit> observableThrottleClick = ViewKt.throttleClick(viewGroup2, 1024L);
            if (observableThrottleClick != null) {
                observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(videoItemParams, this, 166), 135));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x012f  */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.incentive_social.sendgold.vm.SendGoldPresenter.shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }
}
