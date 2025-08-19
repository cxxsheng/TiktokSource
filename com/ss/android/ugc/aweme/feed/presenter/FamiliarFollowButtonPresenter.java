package com.ss.android.ugc.aweme.feed.presenter;

import X.AbstractC1076190e0E;
import X.C0BEF;
import X.C10W6;
import X.C163700dE;
import X.C16EO;
import X.C19321610bj;
import X.C19419810rZ;
import X.C19419910ra;
import X.C19421210rn;
import X.C19421410rp;
import X.C19421810rt;
import X.C19422310ry;
import X.C19423010s5;
import X.C19423110s6;
import X.C19442610vF;
import X.C21629519e6;
import X.C302900zg;
import X.C784110Uic;
import X.C816770VuC;
import X.C8353038a;
import X.C840903Ae;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import X.InterfaceC19443110vK;
import X.InterfaceC19443410vN;
import X.InterfaceC19443610vP;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS644S0100000_38;
import Y.AUListenerS211S0200000_4;
import Y.AUListenerS222S0100000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.FamiliarVideoFollowPopViewTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter;
import com.ss.android.ugc.aweme.feed.utils.RelationStatistics;
import com.ss.android.ugc.aweme.feed.widget.FeedFollowUserBtn;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.metrics.RecommendUserEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.ugc.aweme.RecommendReasonData;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS119S0110000_4;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class FamiliarFollowButtonPresenter extends AbstractC1076190e0E {
    public final String r;

    /* renamed from: t, reason: collision with root package name */
    public C19442610vF f10006t;
    public boolean v;
    public final C19421810rt s = new C19421810rt();
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(295));

    public abstract boolean LJJJLL();

    public abstract void LJJLIIIJJI(int i);

    public abstract void LJJLIIJ(User user);

    public abstract void LJJLIL(int i, User user);

    public abstract void LJJLJ(FollowStatus followStatus);

    public abstract boolean LJJLL(VideoItemParams videoItemParams);

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
    }

    public final IGoldFamiliarFollowService LJJLIIIIJ() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IGoldFamiliarFollowService) value;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJLIJ(8);
        LJJLIIIJLLLLLLLZ(false);
    }

    public String LJJJZ() {
        String strLIZ = C302900zg.LIZ();
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ;
        }
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116314);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public int LJJLI() {
        if (LJJIJLIJ() == null) {
            return 20;
        }
        Set<String> set = RelationStatistics.LIZ;
        if (!RelationStatistics.LIZLLL(LJJIJLIJ())) {
            return 20;
        }
        return 39;
    }

    public final C19422310ry LJJLIIIJ() {
        if (isVideoItemParamInitialized()) {
            return C840903Ae.LIZ(LJJIZ().fragment);
        }
        return null;
    }

    public final void LJJJJLL() {
        getQuery().LJIIJ(R.id.che).LJJIII(LJJJZ());
        Context context = getQContext().context();
        if (context != null) {
            int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            getQuery().LJIIJ(R.id.che).LJIIIZ(0, -iDip2Px, 0, iDip2Px);
        }
        getQuery().LJIIJ(R.id.che).LJFF(new ACListenerS42S0100000_4(this, 276));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getQuery().LJIIJ(R.id.che).LJJIJIL(), new ATListenerS644S0100000_38(this, 2));
    }

    public int LJJL() {
        String str = this.h;
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1289597002:
                if (!str.equals("homepage_familiar")) {
                    return -1;
                }
                return 24;
            case -1271119582:
                if (!str.equals("homepage_follow")) {
                    return -1;
                }
                return 25;
            case 809483594:
                if (!str.equals("others_homepage")) {
                    return -1;
                }
                return 18;
            case 1691937916:
                if (!str.equals("homepage_hot")) {
                    return -1;
                }
                return 13;
            default:
                return -1;
        }
    }

    public final float LJJLIIIJILLIZJL() {
        View viewLJJIJL = getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJL();
        if (viewLJJIJL != null && viewLJJIJL.getWidth() > 0 && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return UIUtils.px2dip(getQContext().context(), viewLJJIJL.getWidth());
        }
        return UIUtils.px2dip(getQContext().context(), ScreenUtils.getScreenWidth(getQContext().context())) - 100.0f;
    }

    public final boolean LJJLIIIJJIZ() {
        String aid;
        Integer num;
        Integer num2;
        String str = this.h;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String aid2 = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        Aweme awemeLJJJJI = LJJIZ().LJJJJI();
        if (awemeLJJJJI != null) {
            aid2 = awemeLJJJJI.getAid();
        }
        if (str == null || aid == null) {
            return false;
        }
        HashMap<String, Integer> map = C19419910ra.LIZIZ.get(str);
        if (!TextUtils.isEmpty(aid2)) {
            if (map == null || !map.containsKey(aid2) || (num2 = map.get(aid2)) == null || num2.intValue() != 0) {
                return false;
            }
        } else if (map == null || !map.containsKey(aid) || (num = map.get(aid)) == null || num.intValue() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJIJLIJ()
            r4 = 0
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getAuthor()
        Lb:
            boolean r0 = r5.v
            r3 = 0
            if (r0 != 0) goto L27
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10mU r0 = r0.promoteService()
            r0.LIZIZ()
            com.ss.android.ugc.aweme.bizlogic.follow.greeting.FamiliarFollowBtnDowngradeSettings r0 = com.ss.android.ugc.aweme.bizlogic.follow.greeting.FamiliarFollowBtnDowngradeSettings.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L6b
            boolean r0 = X.C10W6.LJIILIIL(r1)
            if (r0 == 0) goto L73
        L27:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r5.getQuery()
            kotlin.jvm.internal.ALambdaS835S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 268(0x10c, float:3.76E-43)
            r1.<init>(r5, r0)
            r2.LJJ(r1)
        L35:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJJIJLIJ()
            boolean r0 = X.C21629519e6.LJIJI(r0)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r5.LJJIZ()
            boolean r0 = r0.LJJJJIZL()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r5.getQuery()
            r0 = 2131412803(0x7f0ac743, float:1.8446809E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
            android.view.View r1 = r0.LJJIJL()
            if (r1 == 0) goto L5e
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
        L5e:
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            android.widget.FrameLayout$LayoutParams r4 = (android.widget.FrameLayout.LayoutParams) r4
            r4.topMargin = r3
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r1, r4)
        L6a:
            return
        L6b:
            if (r1 == 0) goto L27
            int r0 = r1.getFollowStatus()
            if (r0 != 0) goto L27
        L73:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r5.getQuery()
            kotlin.jvm.internal.ALambdaS835S0100000_4 r1 = new kotlin.jvm.internal.ALambdaS835S0100000_4
            r0 = 269(0x10d, float:3.77E-43)
            r1.<init>(r5, r0)
            r2.LJJ(r1)
            goto L35
        L82:
            r1 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter.LJJJJLI():void");
    }

    public final void LJJJJZ() {
        User author;
        String secUid;
        getQuery().LJJ(new ALambdaS869S0100000_38(this, 244));
        LJJLIIIIJ().LJIIJJI();
        getQuery().LJIL(R.id.ch8, new ALambdaS922S0100000_38(this, 336));
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null && (secUid = author.getSecUid()) != null) {
            IMProxy.get().getExperimentService().LJJLIIIJ(CollectionsKt__CollectionsJVMKt.listOf("light_interaction_reverse_receiver"), CollectionsKt__CollectionsJVMKt.listOf(secUid));
        }
        Context context = getQContext().context();
        if (context != null) {
            int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            getQuery().LJIIJ(R.id.ch8).LJIIIZ(0, -iDip2Px, 0, iDip2Px);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQuery().LJIIJ(R.id.ch8).LJJIJIL(), R.id.ch_), new ATListenerS644S0100000_38(this, 3));
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        getQuery().LJJ(new ALambdaS119S0110000_4(this, z, 3));
    }

    public FamiliarFollowButtonPresenter(String str) {
        this.r = str;
    }

    public final void LJJZ(final View view) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(view, this, 12));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04XU
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(0);
            }
        });
        LJJJJZ();
        LJJJJLL();
        LJJJJLI();
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
        LJJLIIIJLLLLLLLZ(true);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        String uid;
        User author;
        if (LJJIJLIJ() == null) {
            return;
        }
        this.s.LIZ = LJJIJLIJ();
        RelationService.INSTANCE.getRelationUtils().init();
        final View view = getView();
        Lazy lazy = IMSendMessageLinkUtils.LIZ;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        IMSendMessageLinkUtils.LIZIZ(view, uid);
        if (this.f10006t == null) {
            KeyEvent.Callback callbackLJJIJIL = getQuery().LJIIJ(R.id.ch8).LJJIJIL();
            Intrinsics.checkNotNull(callbackLJJIJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.view.IFollowStatusView");
            C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) callbackLJJIJIL, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10jK
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int getChannelId() {
                    return 233;
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZ() {
                    return this.LIZ.LJJLI();
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final int LIZIZ() {
                    return this.LIZ.LJJL();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v13 */
                /* JADX WARN: Type inference failed for: r0v14, types: [int] */
                /* JADX WARN: Type inference failed for: r0v35 */
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i, User user) {
                    String str;
                    String aid;
                    String secondPreviousPage;
                    ?? IsForwardAweme;
                    String repostFromGroupId;
                    ProfileToFeedDetailParam profileToFeedDetailParam;
                    FamiliarFollowButtonPresenter familiarFollowButtonPresenter = this.LIZ;
                    familiarFollowButtonPresenter.LJJLIL(i, user);
                    if (user.getFollowStatus() == 0) {
                        str = "follow";
                    } else {
                        str = "follow_cancel";
                    }
                    FollowUserEvent followUserEvent = new FollowUserEvent(str);
                    followUserEvent.LJJJJIZL(familiarFollowButtonPresenter.i, familiarFollowButtonPresenter.LJJIJLIJ());
                    String str2 = familiarFollowButtonPresenter.h;
                    if (str2 == null) {
                        str2 = "";
                    }
                    followUserEvent.LIZJ = str2;
                    followUserEvent.LJJLI = "click_button";
                    Aweme awemeLJJIJLIJ2 = familiarFollowButtonPresenter.LJJIJLIJ();
                    String repostFromUserId = null;
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid = null;
                    }
                    followUserEvent.LJJIIJZLJL = aid;
                    FeedParam feedParamLJJ = familiarFollowButtonPresenter.LJJIZ().LJJ();
                    if (feedParamLJJ != null && (profileToFeedDetailParam = feedParamLJJ.getProfileToFeedDetailParam()) != null) {
                        secondPreviousPage = profileToFeedDetailParam.getSecondPreviousPage();
                    } else {
                        secondPreviousPage = null;
                    }
                    followUserEvent.LLIIII = secondPreviousPage;
                    Aweme awemeLJJIJLIJ3 = familiarFollowButtonPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ3 != null) {
                        IsForwardAweme = awemeLJJIJLIJ3.isForwardAweme();
                    } else {
                        IsForwardAweme = 0;
                    }
                    followUserEvent.LJJLIIIJILLIZJL = IsForwardAweme;
                    IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJJLIIIIJ = familiarFollowButtonPresenter.LJJLIIIIJ();
                    Aweme awemeLJJIJLIJ4 = familiarFollowButtonPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ4 != null) {
                        awemeLJJIJLIJ4.getAuthor();
                    }
                    iGoldFamiliarFollowServiceLJJLIIIIJ.LJIILL();
                    followUserEvent.LJJLJLI = false;
                    Aweme awemeLJJIJLIJ5 = familiarFollowButtonPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ5 != null) {
                        repostFromGroupId = awemeLJJIJLIJ5.getRepostFromGroupId();
                    } else {
                        repostFromGroupId = null;
                    }
                    followUserEvent.LJJLIIIJJI = repostFromGroupId;
                    Aweme awemeLJJIJLIJ6 = familiarFollowButtonPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ6 != null) {
                        repostFromUserId = awemeLJJIJLIJ6.getRepostFromUserId();
                    }
                    followUserEvent.LJJLIIIJJIZ = repostFromUserId;
                    followUserEvent.LJJJLZIJ = C16EO.LJJIIZ(familiarFollowButtonPresenter.i, familiarFollowButtonPresenter.LJJIJLIJ());
                    String uid2 = user.getUid();
                    followUserEvent.LJJJLL = uid2;
                    followUserEvent.LLFII = uid2;
                    if (Intrinsics.areEqual(str, "follow")) {
                        followUserEvent.LLF = 1;
                    }
                    followUserEvent.LIZ(new C032R(user));
                    followUserEvent.post();
                    if (user.getFollowStatus() == 0 && !familiarFollowButtonPresenter.LJJJLL()) {
                        familiarFollowButtonPresenter.LJJLIIIJLJLI(user, "follow");
                        EventBusWrapper.post(new C19368410jH(user.getUid()));
                    }
                }
            }, false);
            c19442610vF.p = true;
            c19442610vF.f = new InterfaceC19443110vK() { // from class: X.10rm
                @Override // X.InterfaceC19443110vK
                public final void LIZ() {
                }

                @Override // X.InterfaceC19443110vK
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC19443110vK
                public final void onFollowFail(Exception exc) {
                    String uid2;
                    User author2;
                    User author3;
                    Aweme awemeLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null && (author3 = awemeLJJIJLIJ2.getAuthor()) != null) {
                        this.LIZ.LJJLIIIJJI(author3.getFollowStatus());
                    }
                    ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
                    Aweme awemeLJJIJLIJ3 = this.LIZ.LJJIJLIJ();
                    if (awemeLJJIJLIJ3 != null && (author2 = awemeLJJIJLIJ3.getAuthor()) != null) {
                        uid2 = author2.getUid();
                    } else {
                        uid2 = null;
                    }
                    iCoinShareManagerServiceLJJIJLIJ.onCoinFollowTaskFailed(-1, uid2);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
                @Override // X.InterfaceC19443110vK
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFollowSuccess(com.ss.android.ugc.aweme.profile.model.FollowStatus r4) {
                    /*
                        r3 = this;
                        if (r4 == 0) goto L19
                        int r0 = r4.getFollowStatus()
                        if (r0 != 0) goto L19
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter r0 = r3.LIZ
                        X.10ry r1 = r0.LJJLIIIJ()
                        if (r1 == 0) goto L19
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter r0 = r3.LIZ
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        r1.Zk1(r0)
                    L19:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter r0 = r3.LIZ
                        com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService r2 = r0.LJJLIIIIJ()
                        if (r4 == 0) goto L2a
                        r4.getFollowStatus()
                        java.lang.String r1 = r4.getUserId()
                        if (r1 != 0) goto L2c
                    L2a:
                        java.lang.String r1 = ""
                    L2c:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter r0 = r3.LIZ
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto L3d
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                        if (r0 == 0) goto L3d
                        r0.getUid()
                    L3d:
                        r2.LJIILJJIL(r1)
                        if (r4 == 0) goto L45
                        r4.isFollowSuccess()
                    L45:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19421110rm.onFollowSuccess(com.ss.android.ugc.aweme.profile.model.FollowStatus):void");
                }
            };
            c19442610vF.k = new InterfaceC19443610vP() { // from class: X.10mT
                @Override // X.InterfaceC19443610vP
                public final boolean LIZ(int i) {
                    User author2;
                    User author3;
                    String uid2;
                    User author4;
                    RelationService relationService = RelationService.INSTANCE;
                    relationService.promoteService().LIZLLL();
                    C19388010mR c19388010mR = C19388010mR.LIZ;
                    Context context = this.LIZ.getQContext().context();
                    View view2 = view;
                    Aweme awemeLJJIJLIJ2 = this.LIZ.LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        author2 = awemeLJJIJLIJ2.getAuthor();
                    } else {
                        author2 = null;
                    }
                    boolean zLIZJ = c19388010mR.LIZJ(context, view2, author2, this.LIZ.h, 0);
                    boolean z = false;
                    followStatus = 0;
                    int followStatus = 0;
                    if (zLIZJ) {
                        relationService.promoteService().LIZ();
                        C781410UeG c781410UeG = C781410UeG.LIZ;
                        FamiliarFollowButtonPresenter familiarFollowButtonPresenter = this.LIZ;
                        String str = familiarFollowButtonPresenter.h;
                        if (str == null) {
                            str = "";
                        }
                        Aweme awemeLJJIJLIJ3 = familiarFollowButtonPresenter.LJJIJLIJ();
                        if (awemeLJJIJLIJ3 != null && (author4 = awemeLJJIJLIJ3.getAuthor()) != null) {
                            followStatus = author4.getFollowStatus();
                        }
                        c781410UeG.LIZ(followStatus, str);
                        FamiliarFollowButtonPresenter familiarFollowButtonPresenter2 = this.LIZ;
                        z = true;
                        z = true;
                        z = true;
                        z = true;
                        if (familiarFollowButtonPresenter2.h == null) {
                            return true;
                        }
                        Aweme awemeLJJIJLIJ4 = familiarFollowButtonPresenter2.LJJIJLIJ();
                        if (awemeLJJIJLIJ4 != null && (author3 = awemeLJJIJLIJ4.getAuthor()) != null && (uid2 = author3.getUid()) != null) {
                            IMProxy.get().getInteractionService().LJ("video_feed", uid2, true);
                        }
                    }
                    return z;
                }
            };
            c19442610vF.r = new InterfaceC19443410vN() { // from class: X.10l1
                @Override // X.InterfaceC19443410vN
                public final void onFollowFail(Exception exc) {
                }

                @Override // X.InterfaceC19443410vN
                public final void onFollowSuccess(FollowStatus followStatus) {
                    FamiliarFollowButtonPresenter familiarFollowButtonPresenter = this.LIZ;
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, familiarFollowButtonPresenter.getQContext().context(), familiarFollowButtonPresenter.getQContext().lifecycleOwner()), FamiliarVideoFollowPopViewTrigger.LIZ);
                }
            };
            c19442610vF.h = new C0BEF() { // from class: X.10rs
                @Override // X.C0BEF
                public final void onClick(View view2) {
                    FamiliarFollowButtonPresenter familiarFollowButtonPresenter = this.LIZ;
                    String str = familiarFollowButtonPresenter.r;
                    if (str != null) {
                        Lazy lazy2 = BottomActionTracker.LIZ;
                        BottomActionTracker.LIZIZ(str, familiarFollowButtonPresenter.LJJIZ().getAweme(), familiarFollowButtonPresenter.LJJIZ().getEventType(), null, null, null, false, false, null);
                        C19421810rt c19421810rt = familiarFollowButtonPresenter.s;
                        c19421810rt.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Action] ");
                        sb.append("click follow button");
                        sb.append(' ');
                        sb.append(c19421810rt.LIZ());
                        RelationLog.i("Social_Rec_Video", StringBuilderCache.release(sb));
                    }
                }
            };
            this.f10006t = c19442610vF;
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10ro
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        this.a.LJJJJLI();
                    }
                }
            });
        }
        LJJJJLI();
        LJJJJZ();
        LJJJJLL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatusUpdate(FollowStatus status) {
        String authorUid;
        Aweme awemeLJJIJLIJ;
        String authorUid2;
        User author;
        Intrinsics.checkNotNullParameter(status, "status");
        String userId = status.getUserId();
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        User author2 = null;
        if (awemeLJJIJLIJ2 != null) {
            authorUid = awemeLJJIJLIJ2.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (TextUtils.equals(userId, authorUid) && status.isFollowSuccess()) {
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (author = awemeLJJIJLIJ3.getAuthor()) != null) {
                author.setFollowStatus(status.getFollowStatus());
            }
            if (C163700dE.LIZLLL && status.getFollowStatus() == 1 && !LJJJLL()) {
                int i = C19423010s5.LIZLLL;
                C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null) {
                    authorUid2 = awemeLJJIJLIJ4.getAuthorUid();
                } else {
                    authorUid2 = null;
                }
                c19423010s5LIZ.LJI(authorUid2);
            }
            LJJLJ(status);
            if (status.getFollowFrom() == 20) {
                if (status.getFollowStatus() == 1 || status.getFollowStatus() == 2) {
                    Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                    if (awemeLJJIJLIJ5 != null) {
                        author2 = awemeLJJIJLIJ5.getAuthor();
                    }
                    if (!C10W6.LJIIJJI(author2) && !LJJJLL() && (awemeLJJIJLIJ = LJJIJLIJ()) != null) {
                        awemeLJJIJLIJ.appendMobParam("follow_from_familiar_aweme", "true");
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Aweme awemeLJJJJI;
        User author;
        String nickname;
        User author2;
        User author3;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        Integer numLIZ = this.q.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        boolean zLIZIZ = BottomActionReverseConfig.LIZIZ(aweme, numLIZ, eventType, this.r);
        String nickname2 = null;
        if (zLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShow: nickname=");
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (author3 = awemeLJJIJLIJ.getAuthor()) != null) {
                nickname = author3.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(", 命中框架反转实验");
            C19419810rZ.LIZ(StringBuilderCache.release(sb));
            C19421810rt c19421810rt = this.s;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldShow: nickname=");
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (author2 = awemeLJJIJLIJ2.getAuthor()) != null) {
                nickname2 = author2.getNickname();
            }
            sb2.append(nickname2);
            sb2.append(", 命中框架反转实验");
            c19421810rt.LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && aweme2.isStory() && C21629519e6.LJJLIIIJLJLI(videoItemParams.LJJJJI()) && (awemeLJJJJI = videoItemParams.LJJJJI()) != null && awemeLJJJJI.getIsForcePlaced()) {
            LJJLIIIIJ().LJI();
            C19421810rt c19421810rt2 = this.s;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("shouldShow: nickname=");
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (author = awemeLJJIJLIJ3.getAuthor()) != null) {
                nickname2 = author.getNickname();
            }
            sb3.append(nickname2);
            sb3.append(", aweme is Story");
            c19421810rt2.LIZIZ(StringBuilderCache.release(sb3));
            return false;
        }
        boolean zLJJLL = LJJLL(videoItemParams);
        LJJLIIIIJ().LJI();
        return zLJJLL;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowGuideEvent(C19421410rp event) {
        Aweme awemeLJJIJLIJ;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        String triggerType = event.LIZIZ;
        if (str != null && (awemeLJJIJLIJ = LJJIJLIJ()) != null) {
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            if (!ABManager.getInstance().getBooleanValue(true, "disable_follow_btn_guide_trigger", 31744, false)) {
                if ((Intrinsics.areEqual(triggerType, "like") || Intrinsics.areEqual(triggerType, "share") || Intrinsics.areEqual(triggerType, "comment_direct") || Intrinsics.areEqual(triggerType, "comment_replay_author") || Intrinsics.areEqual(triggerType, "comment_digg_author")) && !LJJLIIIJJIZ() && !C10W6.LJIIL(awemeLJJIJLIJ) && Intrinsics.areEqual(awemeLJJIJLIJ.getAid(), str) && hasBind() && C816770VuC.LIZIZ(getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJIL())) {
                    String authorUid = awemeLJJIJLIJ.getAuthorUid();
                    String str2 = C8353038a.LIZ;
                    if (!TextUtils.isEmpty(authorUid)) {
                        if (!Intrinsics.areEqual(C8353038a.LIZ, AccountProxyService.userService().getCurUserId())) {
                            C8353038a.LIZ = AccountProxyService.userService().getCurUserId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unfollowed_familiar_follow_guide_");
                            sb.append(C8353038a.LIZ);
                            Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
                            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                            C8353038a.LIZIZ = repo;
                        }
                        int i = C8353038a.LIZIZ.getInt(authorUid, 10);
                        if (i > 0) {
                            C8353038a.LIZIZ.storeInt(authorUid, i - 1);
                            String str3 = this.h;
                            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                            String aid2 = null;
                            if (awemeLJJIJLIJ2 != null) {
                                aid = awemeLJJIJLIJ2.getAid();
                            } else {
                                aid = null;
                            }
                            Aweme awemeLJJJJI = LJJIZ().LJJJJI();
                            if (awemeLJJJJI != null) {
                                aid2 = awemeLJJJJI.getAid();
                            }
                            if (str3 != null && aid != null) {
                                HashMap<String, HashMap<String, Integer>> map = C19419910ra.LIZIZ;
                                HashMap<String, Integer> map2 = map.get(str3);
                                if (map2 == null) {
                                    map2 = new HashMap<>(50);
                                }
                                map2.put(aid, 0);
                                if (aid2 != null) {
                                    map2.put(aid2, 0);
                                }
                                map.put(str3, map2);
                            }
                            this.v = true;
                            View viewLJJIJIL = getQuery().LJIIJ(R.id.ch8).LJJIJIL();
                            Intrinsics.checkNotNull(viewLJJIJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.widget.FeedFollowUserBtn");
                            FeedFollowUserBtn followUserBtn = (FeedFollowUserBtn) viewLJJIJIL;
                            View viewLJJIJIL2 = getQuery().LJIIJ(R.id.che).LJJIJIL();
                            Intrinsics.checkNotNull(viewLJJIJIL2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
                            final DmtTextView dmtTextView = (DmtTextView) viewLJJIJIL2;
                            Intrinsics.checkNotNullParameter(followUserBtn, "followUserBtn");
                            followUserBtn.LJIIIIZZ();
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) UIUtils.dip2Px(getQContext().context(), (LJJLIIIJILLIZJL() - 6.0f) / 2), (int) UIUtils.dip2Px(getQContext().context(), LJJLIIIJILLIZJL()));
                            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                            valueAnimatorOfInt.setDuration(200L);
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS222S0100000_38(followUserBtn, 0));
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView, "alpha", 1.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(200L);
                            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03h7
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    super.onAnimationEnd(animation);
                                    dmtTextView.setAlpha(1.0f);
                                    dmtTextView.setVisibility(8);
                                }
                            });
                            objectAnimatorOfFloat.start();
                            valueAnimatorOfInt.start();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
                            eventMapBuilderNewBuilder.appendParam("trigger_type", triggerType);
                            eventMapBuilderNewBuilder.appendParam("guide_type", "change_size");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card_button_guide", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter", "com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter", "mobFollowCardButtonGuide", "(Ljava/lang/String;)V", "0");
                        }
                    }
                }
            }
        }
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        EventBusWrapper.register(this);
    }

    public final void LJJLJLI(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.96f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.96f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                animatorSet.setDuration(240L);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                animatorSet.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.96f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.96f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(240L);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet2.start();
    }

    public final void LJJLIIIJLJLI(User user, String eventType) {
        boolean z;
        String str;
        String recommendReason;
        String aid;
        int iIntValue;
        String repostFromGroupId;
        String aid2;
        String str2;
        String str3;
        User author;
        RecommendReasonData recommendReasonData;
        HashMap<String, String> mobParams;
        HashMap<String, String> mobParams2;
        RelationDynamicLabel relationLabel;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (user == null) {
            return;
        }
        LJJLIIIIJ().setEnterFrom(this.h);
        IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJJLIIIIJ = LJJLIIIIJ();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        int i = 0;
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.isForwardAweme()) {
            z = true;
        } else {
            z = false;
        }
        String str4 = UGCMonitor.TYPE_REPOST;
        if (!z) {
            str = "item";
        } else {
            str = UGCMonitor.TYPE_REPOST;
        }
        iGoldFamiliarFollowServiceLJJLIIIIJ.setScene(str);
        RecommendUserEvent recommendUserEvent = new RecommendUserEvent(i);
        String str5 = this.h;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        recommendUserEvent.LIZJ = str5;
        recommendUserEvent.LJJJLIIL = eventType;
        recommendUserEvent.LJJLIIIJLLLLLLLZ = "click_button";
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        recommendUserEvent.LJJJJZ = uid;
        String strLJJIIZ = C16EO.LJJIIZ(this.i, LJJIJLIJ());
        if (strLJJIIZ == null) {
            strLJJIIZ = "";
        }
        recommendUserEvent.LJJJLL = strLJJIIZ;
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if ((awemeLJJIJLIJ2 == null || (relationLabel = awemeLJJIJLIJ2.getRelationLabel()) == null || (recommendReason = relationLabel.getLabelInfo()) == null) && (recommendReason = user.getRecommendReason()) == null) {
            recommendReason = "";
        }
        recommendUserEvent.LJJJZ = recommendReason;
        Map<String, Integer> map = C19421210rn.LIZ;
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 == null || (aid = awemeLJJIJLIJ3.getAid()) == null) {
            aid = "";
        }
        Integer num = (Integer) ((LinkedHashMap) map).get(aid);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        recommendUserEvent.LJJJLZIJ = iIntValue;
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 == null || !awemeLJJIJLIJ4.isForwardAweme()) {
            str4 = "item";
        }
        recommendUserEvent.LJJLIIIIJ = str4;
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        String str7 = null;
        if (awemeLJJIJLIJ5 == null || (repostFromGroupId = awemeLJJIJLIJ5.getRepostFromGroupId()) == null) {
            repostFromGroupId = "";
        }
        recommendUserEvent.LJJLIIIJ = repostFromGroupId;
        IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJJLIIIIJ2 = LJJLIIIIJ();
        Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
        if (awemeLJJIJLIJ6 != null) {
            awemeLJJIJLIJ6.getAuthor();
        }
        iGoldFamiliarFollowServiceLJJLIIIIJ2.LJIILL();
        recommendUserEvent.LJJLIIIJJI = false;
        Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
        if (awemeLJJIJLIJ7 == null || (aid2 = awemeLJJIJLIJ7.getAid()) == null) {
            aid2 = "";
        }
        recommendUserEvent.LJJIIJZLJL = aid2;
        Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
        if (awemeLJJIJLIJ8 == null || (mobParams2 = awemeLJJIJLIJ8.getMobParams()) == null || (str2 = mobParams2.get("gd_label")) == null) {
            str2 = "";
        }
        recommendUserEvent.LJLI = str2;
        Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
        if (awemeLJJIJLIJ9 == null || (mobParams = awemeLJJIJLIJ9.getMobParams()) == null || (str3 = mobParams.get("push_id")) == null) {
            str3 = "";
        }
        recommendUserEvent.LJJLIIIJLJLI = str3;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        recommendUserEvent.LJJLIIJ = curUserId;
        Set<String> set = RelationStatistics.LIZ;
        String strLIZJ = RelationStatistics.LIZJ(LJJIJLIJ(), LJJIZ().LJJ());
        if (strLIZJ != null) {
            str6 = strLIZJ;
        }
        recommendUserEvent.LJLILLLLZI = str6;
        if (Intrinsics.areEqual(eventType, "follow") && LJJLIIIJJIZ()) {
            recommendUserEvent.LJL = true;
        }
        Aweme awemeLJJIJLIJ10 = LJJIJLIJ();
        if (awemeLJJIJLIJ10 != null && (author = awemeLJJIJLIJ10.getAuthor()) != null && (recommendReasonData = author.recommendReasonData) != null) {
            str7 = recommendReasonData.followCardClientTrackInfo;
        }
        recommendUserEvent.LJLJI = str7;
        recommendUserEvent.post();
    }

    public static void LJJJLIIL(final FamiliarFollowButtonPresenter familiarFollowButtonPresenter, final boolean z, int i) {
        long j;
        if ((i & 1) != 0) {
            j = 600;
        } else {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        familiarFollowButtonPresenter.getClass();
        Task.delay(j).continueWith(new Continuation(familiarFollowButtonPresenter) { // from class: X.09DD
            public final /* synthetic */ FamiliarFollowButtonPresenter b;

            {
                this.b = familiarFollowButtonPresenter;
            }

            @Override // bolts.Continuation
            public final Object then(Task task) {
                String aid;
                Aweme awemeLJJIJLIJ;
                User author;
                if (z || (awemeLJJIJLIJ = this.b.LJJIJLIJ()) == null || (author = awemeLJJIJLIJ.getAuthor()) == null || author.getFollowStatus() != 0) {
                    final FamiliarFollowButtonPresenter familiarFollowButtonPresenter2 = this.b;
                    final View viewLJJIJIL = familiarFollowButtonPresenter2.getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJIL();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0200000_4(viewLJJIJIL, familiarFollowButtonPresenter2, 13));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08c3
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            familiarFollowButtonPresenter2.getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJLIJ(8);
                            ViewGroup.LayoutParams layoutParams = viewLJJIJIL.getLayoutParams();
                            layoutParams.height = (int) UIUtils.dip2Px(familiarFollowButtonPresenter2.getQContext().context(), 34.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIJIL, layoutParams);
                        }
                    });
                    AsyncQuery asyncQueryLJIIJ = familiarFollowButtonPresenter2.getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
                    String eventType = familiarFollowButtonPresenter2.LJJIZ().getEventType();
                    Aweme awemeLJJIJLIJ2 = familiarFollowButtonPresenter2.LJJIJLIJ();
                    String aid2 = null;
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid = null;
                    }
                    Aweme awemeLJJJJI = familiarFollowButtonPresenter2.LJJIZ().LJJJJI();
                    if (awemeLJJJJI != null) {
                        aid2 = awemeLJJJJI.getAid();
                    }
                    C19419910ra.LIZIZ(1, eventType, aid, aid2);
                    familiarFollowButtonPresenter2.LJJLIIIJLLLLLLLZ(false);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
