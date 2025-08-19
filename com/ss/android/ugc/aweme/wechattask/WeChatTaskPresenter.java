package com.ss.android.ugc.aweme.wechattask;

import X.AbstractC1079860e69;
import X.C21631219eN;
import X.C779860Ubl;
import X.RunnableC21630719eI;
import Y.AConsumerS131S0100000_44;
import Y.AObserverS272S0100000_44;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeLiteStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.wechattask.WeChatTaskPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AwemeLiteFeedFissionStruct;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class WeChatTaskPresenter extends AbstractC1079860e69 {
    public ViewGroup a;
    public final TransmitHandler b;
    public String c;
    public final RunnableC21630719eI d;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.19eI] */
    public WeChatTaskPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WeChatTaskPresenter_<init>_handler");
        this.b = transmitHandler;
        this.d = new Runnable() { // from class: X.19eI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.U(8);
            }
        };
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        QmiHandler.removeCallbacks2(this.b, this.d);
        U(8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBind ");
        sb.append(this.c);
        sb.append(' ');
        sb.append(this);
        C779860Ubl.LIZJ("WeChatTaskPresenter", StringBuilderCache.release(sb));
    }

    public final void U(int i) {
        setModuleVisibility(i);
        if (i != 0) {
            AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS187S0101000_44(this, i, 9));
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment != null) {
            C21631219eN.LIZIZ.taskLiveDate().observe(fragment, new AObserverS272S0100000_44(this, 35));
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
        this.a = (ViewGroup) getQuery().find(R.id.oj8).viewNullable();
        this.b.post(new Runnable() { // from class: com.ss.android.ugc.aweme.wechattask.WeChatTaskPresenter.bind.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Observable<Unit> observableThrottleClick;
                ViewGroup viewGroup = WeChatTaskPresenter.this.a;
                if (viewGroup != null && (observableThrottleClick = ViewKt.throttleClick(viewGroup, 1024L)) != null) {
                    observableThrottleClick.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(WeChatTaskPresenter.this, videoItemParams, 45), 76), new AConsumerS131S0100000_44((Function1) AFLambdaS377S0000000_19.get$arr$(496), 76));
                }
            }
        });
        U(8);
    }

    public final void T(final ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.19eH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.T(viewGroup);
                }
            });
        }
        if (viewGroup.getChildCount() <= 0) {
            try {
                viewGroup.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d14ea, null, false));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wec.wec3", "chcev", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkCenterView addView e:");
                sb.append(th);
                C779860Ubl.LIZIZ("WeChatTaskPresenter", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(final int i) {
        if (!hasBind()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has not bind: ");
            sb.append(i);
            C779860Ubl.LIZIZ("WeChatTaskPresenter", StringBuilderCache.release(sb));
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bindingAid:");
        sb2.append(this.c);
        sb2.append(" handleModuleVisibility ");
        sb2.append(i);
        sb2.append(' ');
        sb2.append(this);
        C779860Ubl.LIZJ("WeChatTaskPresenter", StringBuilderCache.release(sb2));
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
        if (i == 0) {
            T(this.a);
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup2, new Runnable() { // from class: X.19eF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        Object parent;
                        View view;
                        Object parent2;
                        View view2;
                        WeChatTaskPresenter weChatTaskPresenter = this.a;
                        ViewGroup viewGroup3 = weChatTaskPresenter.a;
                        Integer numValueOf2 = null;
                        if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                            ViewGroup viewGroup4 = weChatTaskPresenter.a;
                            if (viewGroup4 != null) {
                                parent2 = viewGroup4.getParent();
                            } else {
                                parent2 = null;
                            }
                            if ((parent2 instanceof ViewGroup) && (view2 = (View) parent2) != null && view2.getVisibility() == 0) {
                                this.a.getClass();
                                C21631219eN c21631219eN = C21631219eN.LIZIZ;
                                String str = this.a.c;
                                if (str == null) {
                                    str = "";
                                }
                                c21631219eN.actualShowCoin(str, 2);
                                WeChatTaskPresenter weChatTaskPresenter2 = this.a;
                                weChatTaskPresenter2.b.postDelayed(weChatTaskPresenter2.d, c21631219eN.getExistRemainSecond() * 1000);
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("delayed handleModuleVisibility ");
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
                        C779860Ubl.LIZJ("WeChatTaskPresenter", StringBuilderCache.release(sb3));
                    }
                }, 200L);
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        boolean z;
        String aid;
        boolean z2;
        boolean z3;
        AwemeLiteStruct liteInfo;
        AwemeLiteFeedFissionStruct awemeLiteFeedFissionStruct;
        User author;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        String str = null;
        boolean z4 = false;
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), getDelegate().LIZ(videoItemParams), eventType, null)) {
            return false;
        }
        if (!TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            z = false;
        } else {
            z = true;
        }
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            int iLJIIIZ = CommonAdDataBaseUtils.LJIIIZ(videoItemParams.getAweme());
            if (iLJIIIZ != 0 && iLJIIIZ != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null && (author = aweme2.getAuthor()) != null && author.isGovMediaVip()) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean zAreEqual = Intrinsics.areEqual("homepage_hot", eventType);
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 != null && (liteInfo = aweme3.getLiteInfo()) != null && (awemeLiteFeedFissionStruct = liteInfo.feedFission) != null) {
                str = awemeLiteFeedFissionStruct.inviteToken;
            }
            boolean z5 = !TextUtils.isEmpty(str);
            boolean zNoTaskBottomInfoAfterInit = C21631219eN.LIZIZ.noTaskBottomInfoAfterInit();
            if (!z && !z3 && zIsLogin && z2 && zAreEqual && z5 && !zNoTaskBottomInfoAfterInit) {
                z4 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShow aid:");
            sb.append(aid);
            sb.append(" shouldShow:");
            sb.append(z4);
            sb.append(" noBottomInfoAfterInit:");
            sb.append(zNoTaskBottomInfoAfterInit);
            sb.append(' ');
            sb.append(this);
            C779860Ubl.LIZJ("WeChatTaskPresenter", StringBuilderCache.release(sb));
        }
        return z4;
    }
}
