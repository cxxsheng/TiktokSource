package com.ss.android.ugc.aweme.commercialize;

import X.AbstractC1321470kNq;
import X.C1025120cfr;
import X.C1092090ePs;
import X.C1277010jE8;
import X.C1328480kZ9;
import X.C1348700l5l;
import X.C19ZD;
import X.C19ZQ;
import X.C19ZV;
import X.C818850VxY;
import X.InterfaceC1350650l8u;
import X.InterfaceC1669210tQi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.ScaleAnimation;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.FeedDouPlusPresenter;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedDouPlusPresenter extends C1348700l5l {
    public int u;
    public boolean v;
    public long w;
    public Context x;
    public final C19ZQ y = new InterfaceC1350650l8u() { // from class: X.19ZQ
        @Override // X.InterfaceC1350650l8u
        public boolean interceptClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u
        public boolean interceptLongClick(View view) {
            return false;
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, Integer> providePriorityInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1350650l8u, X.InterfaceC547400LSd
        public Map<String, String> providePrioritySceneInfo() {
            return new LinkedHashMap();
        }

        @Override // X.InterfaceC1350650l8u
        public void onClick() {
            boolean zLLJ;
            if (NoDoubleClickUtils.isDoubleClick(this.LIZ.getView())) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            FeedDouPlusPresenter feedDouPlusPresenter = this.LIZ;
            if (jCurrentTimeMillis - feedDouPlusPresenter.w < 800) {
                feedDouPlusPresenter.w = 0L;
                return;
            }
            feedDouPlusPresenter.w = jCurrentTimeMillis;
            if (feedDouPlusPresenter.h == null) {
                return;
            }
            C19ZV c19zvLIZ = C19ZD.LIZ(feedDouPlusPresenter.g);
            if (c19zvLIZ != null) {
                zLLJ = c19zvLIZ.LLJ();
            } else {
                zLLJ = false;
            }
            this.LIZ.h.setIsFromDouPlusGuideAnimate(zLLJ);
            C19ZV c19zvLIZ2 = C19ZD.LIZ(this.LIZ.g);
            if ((c19zvLIZ2 == null || !c19zvLIZ2.LLLII()) && zLLJ) {
                FeedDouPlusPresenter feedDouPlusPresenter2 = this.LIZ;
                String eventType = feedDouPlusPresenter2.i;
                if (feedDouPlusPresenter2.v) {
                    eventType = "homepage_emotionvedio";
                }
                int i = feedDouPlusPresenter2.u;
                Aweme aweme = feedDouPlusPresenter2.h;
                Intrinsics.checkNotNull(eventType);
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (i != 2) {
                    if (i != 3) {
                        C1092090ePs.LIZIZ(aweme, "click_douplus_popover", eventType);
                        return;
                    } else {
                        C1092090ePs.LIZ(aweme, "click_local_popads", eventType);
                        return;
                    }
                }
                C1092090ePs.LIZ(aweme, "click_qianchuan_highlight", eventType);
            }
        }
    };

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZLLL(InterfaceC1350650l8u.class, this.y);
        }
    }

    public final void LJJJIL(int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.share_container) != null && !FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJJ(this.h) && !this.h.isMeteor()) {
            this.u = i;
            C19ZV c19zvLIZ = C19ZD.LIZ(this.g);
            if (c19zvLIZ != null) {
                c19zvLIZ.LLLIILIL(true);
            }
            C19ZV c19zvLIZ2 = C19ZD.LIZ(this.g);
            if (c19zvLIZ2 != null) {
                c19zvLIZ2.LJZ();
            }
            LJJJJ(i);
        }
    }

    public final void LJJJJ(final int i) {
        C19ZV c19zvLIZ = C19ZD.LIZ(this.g);
        if (c19zvLIZ != null) {
            c19zvLIZ.LJLLI();
        }
        TimonTransmit.android_view_View_post(getView(), new Runnable() { // from class: com.ss.android.ugc.aweme.commercialize.FeedDouPlusPresenter$tryShowDouPlusOnShareButton$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getView(), R.id.share_container);
                ViewPropertyAnimator duration = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L);
                final FeedDouPlusPresenter feedDouPlusPresenter = this.a;
                final int i2 = i;
                duration.withEndAction(new Runnable() { // from class: com.ss.android.ugc.aweme.commercialize.FeedDouPlusPresenter$tryShowDouPlusOnShareButton$1.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3;
                        FeedDouPlusPresenter feedDouPlusPresenter2 = feedDouPlusPresenter;
                        Context context = feedDouPlusPresenter2.x;
                        if (context != null) {
                            int i4 = i2;
                            final View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    i3 = R.drawable.__res_0x7f08159f;
                                } else {
                                    i3 = R.drawable.__res_0x7f0815a0;
                                }
                            } else {
                                i3 = R.drawable.__res_0x7f08159e;
                            }
                            Drawable drawable = ContextCompat.getDrawable(context, i3);
                            if (drawable != null) {
                                feedDouPlusPresenter2.getQuery().LJIIJ(R.id.x37).LJIILL(drawable);
                                C19ZV c19zvLIZ2 = C19ZD.LIZ(feedDouPlusPresenter2.g);
                                if (c19zvLIZ2 != null) {
                                    c19zvLIZ2.LLILLIZIL();
                                }
                                String eventType = feedDouPlusPresenter2.i;
                                if (feedDouPlusPresenter2.v) {
                                    eventType = "homepage_emotionvedio";
                                }
                                Aweme aweme = feedDouPlusPresenter2.h;
                                Intrinsics.checkNotNull(eventType);
                                Intrinsics.checkNotNullParameter(eventType, "eventType");
                                if (i4 != 2) {
                                    if (i4 != 3) {
                                        C1092090ePs.LIZIZ(aweme, "show_douplus_popover", eventType);
                                    } else {
                                        C1092090ePs.LIZ(aweme, "show_local_popads", eventType);
                                    }
                                } else {
                                    C1092090ePs.LIZ(aweme, "show_qianchuan_highlight", eventType);
                                }
                            }
                            if (NunkiOptAB.LIZ()) {
                                ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(view, 136);
                                ALambdaS835S0100000_4 aLambdaS835S0100000_4 = new ALambdaS835S0100000_4(view, 166);
                                Nunki nunki = C818850VxY.LIZ;
                                if (nunki.LJIIIIZZ && nunki.LJII) {
                                    Object objLIZJ = nunki.LIZIZ().LIZJ("enable_share_widget_anim_degrade", aLambdaS832S0100000_1, aLambdaS835S0100000_4);
                                    Intrinsics.checkNotNull(objLIZJ);
                                    C1277010jE8.LIZIZ(objLIZJ, aLambdaS835S0100000_4);
                                    return;
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("nunki is not working!!!hasInit:");
                                    sb.append(nunki.LJII);
                                    NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                                    aLambdaS835S0100000_4.invoke();
                                    return;
                                }
                            }
                            if (BizDegradeStrategy.LIZ("enable_share_widget_anim_degrade")) {
                                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                            } else {
                                view.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new Runnable() { // from class: X.07lb
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ViewPropertyAnimator duration2 = view.animate().scaleX(0.95f).scaleY(0.95f).setDuration(150L);
                                        final View view2 = view;
                                        duration2.withEndAction(new Runnable() { // from class: X.0BfE
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                ScaleAnimation scaleAnimation = new ScaleAnimation(0.95f, 1.02f, 0.95f, 1.02f, 1, 0.5f, 1, 0.5f);
                                                scaleAnimation.setDuration(600L);
                                                scaleAnimation.setRepeatMode(2);
                                                scaleAnimation.setRepeatCount(-1);
                                                view2.startAnimation(scaleAnimation);
                                            }
                                        }).start();
                                    }
                                }).start();
                            }
                        }
                    }
                }).start();
            }
        });
        DowngradeNativeGoldTaskManagerImpl.LIZ().otherBusinessShareTaskStart(this.h);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.H.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.19ZC
            /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
            @Override // X.AbstractC1321470kNq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r7) {
                /*
                    r6 = this;
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.String r0 = "publishAwemeId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.commercialize.FeedDouPlusPresenter r0 = r6.a
                    r0.getClass()
                    com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                    com.ss.android.ugc.aweme.commercialize.FeedDouPlusPresenter r3 = r6.a
                    r3.getClass()
                    com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r3.h
                    java.lang.String r5 = r3.i
                    int r1 = r3.k
                    r2 = 1
                    if (r4 == 0) goto L51
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    if (r0 != 0) goto L51
                    java.lang.String r0 = r4.getAid()
                    boolean r0 = android.text.TextUtils.equals(r0, r7)
                    if (r0 == 0) goto L51
                    java.lang.String r0 = "homepage_follow"
                    boolean r0 = r0.equals(r5)
                    if (r0 == 0) goto L3a
                    if (r1 == r2) goto La7
                L3a:
                    java.lang.String r0 = "homepage_familiar"
                    boolean r0 = r0.equals(r5)
                    if (r0 == 0) goto L46
                    r0 = 22
                    if (r1 == r0) goto La7
                L46:
                    java.lang.String r0 = "homepage_fresh"
                    boolean r0 = r0.equals(r5)
                    if (r0 == 0) goto L51
                    r0 = 7
                    if (r1 == r0) goto La7
                L51:
                    r4 = 0
                L52:
                    android.view.View r1 = r3.getView()
                    r0 = 2131401927(0x7f0a9cc7, float:1.842475E38)
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.g
                    X.19ZV r0 = X.C19ZD.LIZ(r0)
                    if (r0 == 0) goto L6b
                    boolean r0 = r0.LLLII()
                    if (r0 != 0) goto La6
                L6b:
                    if (r1 == 0) goto La6
                    if (r4 == 0) goto La6
                    com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
                    com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r0.getFamiliarStoryService()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.h
                    boolean r0 = r1.LJJ(r0)
                    if (r0 != 0) goto La6
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.h
                    boolean r0 = r0.isMeteor()
                    if (r0 != 0) goto La6
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.g
                    X.19ZV r0 = X.C19ZD.LIZ(r0)
                    if (r0 == 0) goto L90
                    r0.LLLIILIL(r2)
                L90:
                    com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
                    r0.LJIJI()
                    com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
                    r0.LJJIZ()
                    X.0fvy r0 = X.C0LNQ.LIZ
                    r0.LIZ(r7)
                    r3.LJJJJ(r2)
                La6:
                    return
                La7:
                    boolean r0 = X.C10W6.LJIIIZ()
                    if (r0 != 0) goto L51
                    com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r1 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
                    boolean r0 = r1.LIZ(r4)
                    if (r0 != 0) goto L51
                    boolean r0 = r1.LJIIJJI(r4)
                    if (r0 != 0) goto L51
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
                    if (r0 == 0) goto L51
                    boolean r0 = r0.getIsOldDouPlusUser()
                    if (r0 == 0) goto L51
                    java.lang.String r1 = r4.getAuthorUid()
                    com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
                    java.lang.String r0 = r0.getCurUserId()
                    boolean r0 = android.text.TextUtils.equals(r1, r0)
                    if (r0 == 0) goto L51
                    com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
                    boolean r0 = r0.LJI()
                    if (r0 == 0) goto L51
                    r4 = 1
                    goto L52
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19ZC.LIZ(java.lang.Object):void");
            }
        });
        feedItemFragmentVM.I.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ZP
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                bool.booleanValue();
                FeedDouPlusPresenter feedDouPlusPresenter = this.a;
                feedDouPlusPresenter.getClass();
                C19ZV c19zvLIZ = C19ZD.LIZ(feedDouPlusPresenter.g);
                if (c19zvLIZ != null && c19zvLIZ.LLJ()) {
                    feedDouPlusPresenter.u = 0;
                    C19ZV c19zvLIZ2 = C19ZD.LIZ(feedDouPlusPresenter.g);
                    if (c19zvLIZ2 != null) {
                        c19zvLIZ2.LLLIILIL(false);
                    }
                }
            }
        });
        feedItemFragmentVM.L.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ZR
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                bool.booleanValue();
                this.a.LJJJIL(1);
            }
        });
        feedItemFragmentVM.M.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ZU
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                this.a.v = bool.booleanValue();
            }
        });
        feedItemFragmentVM.N.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ZS
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                bool.booleanValue();
                this.a.LJJJIL(2);
            }
        });
        feedItemFragmentVM.f10063O.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.19ZT
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                bool.booleanValue();
                this.a.LJJJIL(3);
            }
        });
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
    }

    @Override // X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        C1025120cfr c1025120cfr;
        InterfaceC1669210tQi interfaceC1669210tQiLIZ;
        this.x = getQContext().context();
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (interfaceC1669210tQiLIZ = C1328480kZ9.LIZ(c1025120cfr)) != null) {
            interfaceC1669210tQiLIZ.LIZIZ(InterfaceC1350650l8u.class, this.y);
        }
    }
}
