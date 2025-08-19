package com.ss.android.ugc.incentive_social.socialgold.viewmodel;

import X.AbstractC1079860e69;
import X.C1GPY;
import X.C21620319cc;
import X.C775280UMp;
import X.C779860Ubl;
import Y.AConsumerS131S0100000_44;
import Y.AObserverS272S0100000_44;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.incentive_social.experiment.UGSocialBigFontExperiment;
import com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import io.reactivex.Observable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SocialGoldPresenter extends AbstractC1079860e69 {
    public ViewGroup a;
    public final TransmitHandler b;
    public String c;
    public boolean d;

    public SocialGoldPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SocialGoldPresenter_<init>_handler");
        this.b = transmitHandler;
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        V(8);
        this.d = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind ");
        sb.append(this.c);
        C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb));
    }

    public final void V(int i) {
        setModuleVisibility(i);
        if (i != 0) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS187S0101000_44(this, i, 10));
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null) {
            C1GPY.LIZIZ.taskLiveDate().observe(fragment, new AObserverS272S0100000_44(this, 37));
        }
    }

    public static boolean U(String str) {
        String taskDoing = DowngradeNativeGoldTaskManagerImpl.LIZ().getTaskDoing(str);
        C1GPY c1gpy = C1GPY.LIZIZ;
        String taskKey = c1gpy.getTaskKey();
        if (!TextUtils.isEmpty(taskDoing) && !Intrinsics.areEqual(taskDoing, taskKey)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bottom aid doingTask:");
            sb.append(taskDoing);
            sb.append(" but this task is ");
            sb.append(taskKey);
            c1gpy.logRemindForTest(StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void T(final ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.19eD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T(viewGroup);
                }
            });
        }
        if (viewGroup.getChildCount() <= 0) {
            try {
                viewGroup.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d14d3, null, false));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4cr_res_0x7f0ac518);
                if (textView != null) {
                    textView.setText(String.valueOf(C1GPY.LIZIZ.getAnchorAwardCount()));
                }
                W(viewGroup);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.inc1.soc2.vie1.soc27", "chcev", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCenterView addView e:");
                sb.append(th);
                C779860Ubl.LIZIZ("SocialGoldPresenter", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.AbstractC1079860e69
    public final void bind(final VideoItemParams videoItemParams) {
        String aid;
        Aweme aweme;
        super.bind(videoItemParams);
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.c = aid;
        this.a = (ViewGroup) getQuery().find(R.id.og_).viewNullable();
        this.b.post(new Runnable() { // from class: com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter.bind.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Observable<Unit> observableThrottleClick;
                ViewGroup viewGroup = SocialGoldPresenter.this.a;
                if (viewGroup != null && (observableThrottleClick = ViewKt.throttleClick(viewGroup, 1024L)) != null) {
                    observableThrottleClick.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(SocialGoldPresenter.this, videoItemParams, 47), 77), new AConsumerS131S0100000_44((Function1) AFLambdaS377S0000000_19.get$arr$(497), 77));
                }
            }
        });
        if (C1GPY.LIZIZ.isShowedInBottom(this.c)) {
            V(0);
        } else {
            V(8);
        }
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(final int i) {
        if (!hasBind()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has not bind: ");
            sb.append(i);
            C779860Ubl.LIZIZ("SocialGoldPresenter", StringBuilderCache.release(sb));
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("social bindingAid:");
        sb2.append(this.c);
        sb2.append(" handleModuleVisibility ");
        sb2.append(i);
        sb2.append(' ');
        sb2.append(this);
        C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb2));
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
        if (i == 0) {
            T(this.a);
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.19eB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        Object parent;
                        View view;
                        Object parent2;
                        View view2;
                        String eventType;
                        SocialGoldPresenter socialGoldPresenter = this.a;
                        ViewGroup viewGroup3 = socialGoldPresenter.a;
                        Integer numValueOf2 = null;
                        if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                            ViewGroup viewGroup4 = socialGoldPresenter.a;
                            if (viewGroup4 != null) {
                                parent2 = viewGroup4.getParent();
                            } else {
                                parent2 = null;
                            }
                            if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null && view2.getVisibility() == 0) {
                                SocialGoldPresenter socialGoldPresenter2 = this.a;
                                socialGoldPresenter2.d = false;
                                C1GPY c1gpy = C1GPY.LIZIZ;
                                String str = socialGoldPresenter2.c;
                                if (str == null) {
                                    str = "";
                                }
                                c1gpy.actualShowCoin(str, 1);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                VideoItemParams videoItemParams = this.a.videoItemParams;
                                if (videoItemParams != null) {
                                    eventType = videoItemParams.getEventType();
                                } else {
                                    eventType = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                                eventMapBuilderNewBuilder.appendParam("show_type", "quick_share");
                                eventMapBuilderNewBuilder.appendParam("button_style", "share_to_more");
                                eventMapBuilderNewBuilder.appendParam("is_gold_coins_show", ProfileManager.VERSION);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_friend_section_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter", "com.ss.android.ugc.incentive_social.socialgold.viewmodel.SocialGoldPresenter$handleModuleVisibility$1", "run", "()V", "0");
                                c1gpy.logRemindForTest("show bottom btn social coin for aid:" + this.a.c);
                            }
                        }
                        StringBuilder sb3 = new StringBuilder("delayed handleModuleVisibility ");
                        sb3.append(i);
                        sb3.append(" bindingAid:");
                        sb3.append(this.a.c);
                        sb3.append(" layout visibility:");
                        ViewGroup viewGroup5 = this.a.a;
                        if (viewGroup5 != null) {
                            numValueOf = Integer.valueOf(viewGroup5.getVisibility());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        sb3.append("  parent_visibility:");
                        ViewGroup viewGroup6 = this.a.a;
                        if (viewGroup6 != null) {
                            parent = viewGroup6.getParent();
                        } else {
                            parent = null;
                        }
                        if ((parent instanceof View) && (view = (View) parent) != null) {
                            numValueOf2 = Integer.valueOf(view.getVisibility());
                        }
                        sb3.append(numValueOf2);
                        sb3.append(' ');
                        sb3.append(this.a);
                        sb3.append(' ');
                        C779860Ubl.LIZJ("SocialGoldPresenter", sb3.toString());
                    }
                }, 200L);
            }
            return true;
        }
        return false;
    }

    public final void W(ViewGroup viewGroup) {
        float f;
        TextView textView;
        TextView textView2;
        if (UGSocialBigFontExperiment.LIZIZ()) {
            float fLIZ = UGSocialBigFontExperiment.LIZ();
            int i = C775280UMp.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f = 15.0f;
            } else {
                f = 13.0f;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4cq_res_0x7f0ac517);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                textView2.setTextSize(1, f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kjo);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                double d = 14;
                layoutParams.width = (int) (UnitUtils.dp2px(d) * fLIZ);
                layoutParams.height = (int) (UnitUtils.dp2px(d) * fLIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("suitLargeFont scaleRatio:");
                sb.append(fLIZ);
                sb.append(" fontTextSize:");
                sb.append(f);
                C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4cr_res_0x7f0ac518);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3) != null) {
                textView.setTextSize(1, f);
                return;
            }
            return;
        }
        C779860Ubl.LIZJ("SocialGoldPresenter", "suitLargeFont no");
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        AwemeLiteStruct liteInfo;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        User author;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String str = null;
        boolean z6 = false;
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), getDelegate().LIZ(videoItemParams), videoItemParams.getEventType(), null)) {
            return false;
        }
        if (!TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        String aid = videoItemParams.getAweme().getAid();
        if (!TextUtils.isEmpty(aid)) {
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(videoItemParams.getAweme());
            if (iLJIIIZ != 0 && iLJIIIZ != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (author = aweme.getAuthor()) != null && author.isGovMediaVip()) {
                z3 = true;
            } else {
                z3 = false;
            }
            C1GPY c1gpy = C1GPY.LIZIZ;
            boolean zPageEnable = c1gpy.pageEnable(videoItemParams.getEventType());
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && (liteInfo = aweme2.getLiteInfo()) != null && (awemeLiteFeedFissionStruct = liteInfo.feedFission) != null) {
                str = awemeLiteFeedFissionStruct.inviteToken;
            }
            if ((!TextUtils.isEmpty(str)) && !c1gpy.hasTaskInfo()) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean zNoTaskBottomInfoAfterInit = c1gpy.noTaskBottomInfoAfterInit();
            if (c1gpy.hasTaskInfo() && !c1gpy.intervalNumFilter(aid)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z && !z3 && zIsLogin && z2 && zPageEnable && !zNoTaskBottomInfoAfterInit && !z5 && !z4) {
                z6 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShow aid:");
            sb.append(aid);
            sb.append(", noTaskBottomInfoAfterInit:");
            sb.append(zNoTaskBottomInfoAfterInit);
            sb.append(",intervalNotShow:");
            sb.append(z5);
            sb.append(", shouldShow:");
            sb.append(z6);
            sb.append(' ');
            sb.append(this);
            sb.append(" releaseToWechat:");
            sb.append(z4);
            C779860Ubl.LIZJ("SocialGoldPresenter", StringBuilderCache.release(sb));
        }
        return z6;
    }
}
