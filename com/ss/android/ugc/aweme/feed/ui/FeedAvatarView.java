package com.ss.android.ugc.aweme.feed.ui;

import X.AbstractC21601019Yv;
import X.AbstractC922680a0d;
import X.AbstractViewOnClickListenerC2164708Ti;
import X.C09BC;
import X.C0HHR;
import X.C0T9N;
import X.C0UTR;
import X.C0YR2;
import X.C0YU2;
import X.C1012950cME;
import X.C1067490dmC;
import X.C10K4;
import X.C10W6;
import X.C11B2;
import X.C1233120i5L;
import X.C1318760kJT;
import X.C13E4;
import X.C14BS;
import X.C1653010t0a;
import X.C1667410tNo;
import X.C16EO;
import X.C1752380var;
import X.C1848030y58;
import X.C19368410jH;
import X.C19423410s9;
import X.C19423510sA;
import X.C194868115r;
import X.C1975207hj;
import X.C1994307ko;
import X.C1AVY;
import X.C1IUN;
import X.C2026907q4;
import X.C21586419Tf;
import X.C21602919Zo;
import X.C21615119bm;
import X.C21629419e5;
import X.C21629519e6;
import X.C2227308hI;
import X.C421970GZs;
import X.C620150ODy;
import X.C694602gf;
import X.C701902hq;
import X.C786380UmH;
import X.C815020VrN;
import X.C819710Vyw;
import X.C923160a1P;
import X.C924930a4G;
import X.C928740aAP;
import X.C930890aDs;
import X.C937470aOU;
import X.C939240aRL;
import X.C946460acz;
import X.InterfaceC1067480dmB;
import X.InterfaceC19423310s8;
import X.InterfaceC787010UnI;
import X.InterfaceC934420aJZ;
import X.RunnableC780560Uct;
import X.ViewOnTouchListenerC2204408db;
import Y.AConsumerS142S0300000_19;
import Y.AConsumerS276S0200000_19;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS93S0300000_44;
import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.commercialize.IAvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AvatarDecorationViewService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.feed.exception.FeedAvatarException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.feed.ui.FeedAvatarView;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.festival.common.FestivalResHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailBackupEvent;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedAvatarView extends AbstractC21601019Yv {
    public LinearLayout A;
    public FeedShareIconView B;
    public TreasureBoxView C;
    public SmartImageView D;
    public C0YU2 E;
    public C21615119bm F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10092J;
    public boolean K;
    public IAvatarDecorationViewService L;
    public VideoItemParams M;
    public AConsumerS276S0200000_19 N;
    public SmartAvatarBorderView r;
    public AvatarImageWithLive s;

    /* renamed from: t, reason: collision with root package name */
    public LiveCircleView f10093t;
    public RelativeLayout u;
    public ImageView v;
    public ImageView w;
    public AnimationImageView x;
    public int y;
    public ImageView z;

    @Override // X.AbstractC21601019Yv
    public final void LJIIJJI() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIILL() {
        LJJIIJ();
    }

    public final boolean LJJIFFI() {
        return C14BS.LIZIZ.LJII().LLJLLIL(this.p);
    }

    public static boolean LJJIIJZLJL() {
        if (C21586419Tf.LIZ().LIZ) {
            C21586419Tf c21586419TfLIZ = C21586419Tf.LIZ();
            if (!c21586419TfLIZ.LIZJ) {
                c21586419TfLIZ.LIZIZ = C939240aRL.LIZ();
                c21586419TfLIZ.LIZJ = true;
            }
            return c21586419TfLIZ.LIZIZ;
        }
        return C939240aRL.LIZ();
    }

    public final void LJJIIJ() {
        TreasureBoxView treasureBoxView = this.C;
        if (treasureBoxView != null) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS380S0100000_44(treasureBoxView, 63), false));
        }
        if (!this.H) {
            return;
        }
        this.H = false;
        final C0YU2 c0yu2 = this.E;
        if (c0yu2 != null && c0yu2.LJIIIZ != null) {
            C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19Zi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c0yu2.LIZJ();
                }
            }, false));
        }
    }

    public final void LJJIIZ() {
        String vsResultId;
        String repostFromGroupId;
        FeedParam feedParamLJJ;
        if (TextUtils.isEmpty(C1994307ko.Yk1(this.i).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(this.d);
        } else {
            vsResultId = C1994307ko.Yk1(this.i).getVsResultId();
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(this.g, this.d);
        String str = this.e;
        enterPersonalDetailEvent.LIZJ = str;
        enterPersonalDetailEvent.LLIIJI = str;
        enterPersonalDetailEvent.LJJJJI = C1994307ko.Yk1(this.i).getScene();
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = C1994307ko.Yk1(this.i).getPreviousPage();
        enterPersonalDetailEvent.LJJLJLI = this.d.isForwardAweme() ? 1 : 0;
        String repostFromUserId = "";
        if (!this.d.isForwardAweme()) {
            repostFromGroupId = "";
        } else {
            repostFromGroupId = this.d.getRepostFromGroupId();
        }
        enterPersonalDetailEvent.LJJLL = repostFromGroupId;
        if (this.d.isForwardAweme()) {
            repostFromUserId = this.d.getRepostFromUserId();
        }
        enterPersonalDetailEvent.LJJZ = repostFromUserId;
        enterPersonalDetailEvent.LJJJJIZL("click_head");
        C21629519e6.LJJJJLI(this.d);
        enterPersonalDetailEvent.LJJJJLI(this.i);
        enterPersonalDetailEvent.LJJJZ = this.d.getAid();
        enterPersonalDetailEvent.LJLLLL = IAvatarDecorationViewService.CC.getWithDecoration(this.d.getAuthor());
        enterPersonalDetailEvent.LJJIL = C1994307ko.Yk1(this.i).getSearchId();
        enterPersonalDetailEvent.LJJIZ = C1994307ko.Yk1(this.i).getVsEnterFrom();
        enterPersonalDetailEvent.LJJJ = C1994307ko.Yk1(this.i).getVsEntranceType();
        enterPersonalDetailEvent.LJJJI = C1994307ko.Yk1(this.i).getVsSessionId();
        enterPersonalDetailEvent.LJJJIL = vsResultId;
        enterPersonalDetailEvent.LJLJLJ = C1994307ko.Yk1(this.i).getFromGroupId();
        enterPersonalDetailEvent.appendExtraParams(C0YR2.LIZLLL(this.d, "enter_personal_detail", this.e));
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        VideoItemParams videoItemParams = this.M;
        c1067490dmC.getClass();
        enterPersonalDetailEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
        enterPersonalDetailEvent.post();
        EnterPersonalDetailBackupEvent enterPersonalDetailBackupEvent = new EnterPersonalDetailBackupEvent();
        enterPersonalDetailBackupEvent.LJIJJLI(this.d);
        enterPersonalDetailBackupEvent.LJIJJ = this.d.getAuthorUid();
        enterPersonalDetailBackupEvent.LIZJ = this.e;
        enterPersonalDetailBackupEvent.post();
        InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
        Aweme aweme = this.d;
        String str2 = this.e;
        FeedLiveShareParams feedLiveShareParamsLIZLLL = C14BS.LIZIZ.getMobService().LIZLLL(this.f4519m);
        VideoItemParams videoItemParams2 = this.M;
        if (videoItemParams2 != null) {
            feedParamLJJ = videoItemParams2.LJJ();
        } else {
            feedParamLJJ = null;
        }
        interfaceC19423310s8FeedService.LJI(new C19423410s9(aweme, str2, "enter_profile", "", -1, new C1233120i5L(feedLiveShareParamsLIZLLL, feedParamLJJ)));
        if (this.h != null) {
            CrashlyticsWrapper.log(4, "FeedAvatarView", "click to profile in FeedAvatar");
            this.h.bl1("click_avatar", "to_profile");
        } else {
            FeedAvatarException feedAvatarException = new FeedAvatarException("dataCenter is null! can't go!");
            CrashlyticsWrapper.logException(feedAvatarException);
            ExceptionMonitor.ensureNotReachHere(feedAvatarException);
        }
    }

    public FeedAvatarView(View view) {
        super(view);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJ(VideoItemParams videoItemParams) {
        super.LJ(videoItemParams);
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZ(VideoItemParams videoItemParams) {
        LJ(videoItemParams);
        this.M = videoItemParams;
    }

    public final void LJIJJLI(boolean z) {
        if (z) {
            this.D.setVisibility(0);
            this.r.setVisibility(8);
        } else {
            this.D.setVisibility(8);
            this.r.setVisibility(0);
        }
    }

    public final void LJJI(boolean z) {
        boolean z2;
        this.I = z;
        C0YU2 c0yu2 = this.E;
        if (c0yu2 != null) {
            if (z && this.f10092J) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0yu2.LJIILIIL = z2;
        }
    }

    @Subscribe
    public void onPageChangedToCancelIconAnimation(C0UTR c0utr) {
        FeedShareIconView feedShareIconView;
        Aweme aweme = c0utr.LIZIZ;
        if (aweme != null && aweme.equals(this.d) && c0utr.LIZ == 0 && (feedShareIconView = this.B) != null) {
            feedShareIconView.LIZ();
            feedShareIconView.LIZLLL(true);
        }
    }

    @Override // X.AbstractC21601019Yv
    public final void LJFF(View view) {
        View view2 = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(this.i, R.layout.__res_0x7f0d08d8);
        this.k = view2;
        new FeedAvatarView_ViewBinding(this, view2);
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.r, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.s, viewOnTouchListenerC2204408db);
        EventBusWrapper.register(this);
        IAvatarDecorationViewService iAvatarDecorationViewServiceLJIIIZ = AvatarDecorationViewService.LJIIIZ();
        this.L = iAvatarDecorationViewServiceLJIIIZ;
        iAvatarDecorationViewServiceLJIIIZ.LJ(this.k, true);
    }

    @Override // X.AbstractC21601019Yv
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("startPlayAnimation", this.b, false);
        c1318760kJT.al1("stopPlayAnimation", this.b, false);
        c1318760kJT.al1("pausePlayAnimation", this.b, false);
        c1318760kJT.al1("on_page_selected", this.b, false);
        c1318760kJT.al1("on_page_unselected", this.b, false);
        c1318760kJT.al1("image_pause", this.b, false);
        c1318760kJT.al1("update_ad_user_follow_ui", this.b, false);
        c1318760kJT.al1("avatar_view_animate", this.b, false);
    }

    public final void LJIJI(User user) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("aweme_state", this.d);
        C21615119bm c21615119bm = this.F;
        if (c21615119bm != null) {
            map.put("ad_state", c21615119bm);
        }
        LJIJJ(this.d.getAuthor(), map);
        if (user != null) {
            LJIJ(user, map);
        }
    }

    public final void LJJ(boolean z) {
        FeedShareIconView feedShareIconView;
        boolean z2;
        this.f10092J = z;
        C0YU2 c0yu2 = this.E;
        if (c0yu2 != null) {
            if (this.I && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0yu2.LJIILIIL = z2;
        }
        if (z && (feedShareIconView = this.B) != null) {
            int followStatus = this.d.getFollowStatus();
            int i = this.g;
            this.d.isLike();
            feedShareIconView.LIZJ(followStatus, i, z);
        }
    }

    public final boolean LJJIII(User user) {
        if (CommonAdDataBaseUtils.LJJLL(this.d)) {
            return true;
        }
        if (user != null && user.isLive() && !LJJIFFI() && LJJIIJZLJL() && !user.isBlock() && !C10W6.LJIIIZ()) {
            return true;
        }
        return false;
    }

    @Subscribe
    public void onClickFamiliarFollowBtnEvent(C19368410jH c19368410jH) {
        String str;
        Aweme aweme;
        if (c19368410jH != null && (str = c19368410jH.LIZ) != null && (aweme = this.d) != null && TextUtils.equals(str, aweme.getAuthorUid())) {
            this.x.setAnimation("anim_follow_people.json");
            this.x.playAnimation();
            this.x.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.19Zg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.a.G = false;
                }
            });
            this.G = true;
        }
    }

    @Subscribe
    public void onFollowEvent(FollowStatus followStatus) {
        ARunnableS93S0300000_44 aRunnableS93S0300000_44 = new ARunnableS93S0300000_44(this, followStatus, this.d, 4);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            aRunnableS93S0300000_44.run();
            return;
        }
        AnimationImageView animationImageView = this.x;
        if (animationImageView != null) {
            TimonTransmit.android_view_View_post(animationImageView, aRunnableS93S0300000_44);
        } else {
            CrashlyticsWrapper.log("onFollowEvent mFollowView is null!");
        }
    }

    @Override // X.AbstractC21601019Yv
    public final C09BC LJIILLIIL(C09BC c09bc) {
        if (c09bc == null) {
            return null;
        }
        super.LJIILLIIL(c09bc);
        if (!TextUtils.equals(c09bc.LIZ, "video_params")) {
            return null;
        }
        Object obj = c09bc.LIZIZ;
        if (obj != null) {
            this.F = ((VideoItemParams) obj).LJ();
        }
        Aweme aweme = this.d;
        HashMap<String, Object> map = new HashMap<>();
        C09BC c09bc2 = new C09BC("ui_state", map);
        map.put("aweme_state", aweme);
        Object obj2 = this.F;
        if (obj2 != null) {
            map.put("ad_state", obj2);
        }
        if (aweme.getAuthor() != null) {
            LJIJJ(aweme.getAuthor(), map);
        }
        return c09bc2;
    }

    @Override // X.AbstractC21601019Yv
    public final void LIZLLL(C09BC c09bc) {
        int i;
        int i2;
        if (!this.c) {
            this.c = true;
            View view = this.j;
            if (view instanceof FrameLayout) {
                ((ViewGroup) view).addView(this.k);
            }
        }
        if (c09bc == null) {
            return;
        }
        Object obj = c09bc.LIZIZ;
        if (obj == null) {
            obj = null;
        }
        HashMap map = (HashMap) obj;
        if (map.get("aweme_state") == null) {
            return;
        }
        Aweme aweme = (Aweme) map.get("aweme_state");
        C1012950cME.LIZJ(this.j);
        RelativeLayout relativeLayout = this.u;
        if (C10W6.LJIIIZ()) {
            i = 4;
        } else {
            i = 0;
        }
        relativeLayout.setVisibility(i);
        AnimationImageView animationImageView = this.x;
        if (!CommonAdDataBaseUtils.LJLJI(aweme) && !aweme.isDelete()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        animationImageView.setVisibility(i2);
        if (!CommonAdDataBaseUtils.LJLJI(aweme)) {
            this.v.setVisibility(8);
            this.w.setVisibility(8);
        } else if (1 == AwemeRawAdExtensions.LIZIZ(aweme).getAdAvatarLinkTagStyle()) {
            this.v.setVisibility(0);
            this.w.setVisibility(8);
        } else if (2 == AwemeRawAdExtensions.LIZIZ(aweme).getAdAvatarLinkTagStyle()) {
            this.v.setVisibility(8);
            this.w.setVisibility(0);
        }
        User author = aweme.getAuthor();
        if (author != null) {
            LJIJ(author, map);
        }
    }

    public final void LJJII(final SmartAvatarBorderView smartAvatarBorderView) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAvatarView_");
        Aweme aweme = this.d;
        if (aweme == null) {
            aid = "no_aid";
        } else {
            aid = aweme.getAid();
        }
        sb.append(aid);
        final String strRelease = StringBuilderCache.release(sb);
        Aweme aweme2 = this.d;
        if (aweme2 != null && aweme2.getAuthor() != null && this.d.getAuthor().getAvatarThumb() != null && !CollectionUtils.isEmpty(this.d.getAuthor().getAvatarThumb().getUrlList())) {
            if (smartAvatarBorderView == this.r && C701902hq.LIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadAvatarViews:");
                sb2.append(this.d.getAuthor().getAvatarThumb().getUrlList());
                CrashlyticsWrapper.log(4, "FeedAvatarView", StringBuilderCache.release(sb2));
            }
            if (C21586419Tf.LIZ().LIZ) {
                LegoExecutor.INSTANCE.workExecutor(true).execute(new Runnable() { // from class: X.19Ze
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UrlModel avatarThumb;
                        if (AccountProxyService.userService().isMe(this.c.d.getAuthor().getUid())) {
                            avatarThumb = AccountProxyService.userService().getCurUser().getAvatarThumb();
                        } else {
                            avatarThumb = this.c.d.getAuthor().getAvatarThumb();
                        }
                        SmartAvatarBorderView smartAvatarBorderView2 = smartAvatarBorderView;
                        int[] iArrLIZ = C10K4.LIZ(101);
                        int i = this.c.y;
                        smartAvatarBorderView2.LJIIL(avatarThumb, iArrLIZ, i, i, strRelease, true, null, false);
                    }
                });
                return;
            }
            UrlModel avatarThumb = this.d.getAuthor().getAvatarThumb();
            int[] iArrLIZ = C10K4.LIZ(101);
            int i = this.y;
            smartAvatarBorderView.LJIIL(avatarThumb, iArrLIZ, i, i, strRelease, true, null, false);
            return;
        }
        if (C21586419Tf.LIZ().LIZ) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
            lightenImageRequestBuilderLoad.LJJIZ = true;
            lightenImageRequestBuilderLoad.callerId(strRelease);
            lightenImageRequestBuilderLoad.into(smartAvatarBorderView);
            lightenImageRequestBuilderLoad.display();
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
        lightenImageRequestBuilderLoad2.LJJIZ = true;
        lightenImageRequestBuilderLoad2.callerId(strRelease);
        lightenImageRequestBuilderLoad2.into(smartAvatarBorderView);
        lightenImageRequestBuilderLoad2.display();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    @Override // X.AbstractC21601019Yv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C09BC r8) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedAvatarView.LJIIL(X.09BC):void");
    }

    @Subscribe
    public void onLiveStatusEvent(RoomStatusEvent roomStatusEvent) {
        final long j;
        final User author = this.d.getAuthor();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.fee57", "olivstae", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(author.getUid())) {
            j = Long.parseLong(author.getUid());
        } else {
            j = 0;
            if (author == null) {
                return;
            }
        }
        if (String.valueOf(roomStatusEvent.b).equals(author.getUid())) {
            if (roomStatusEvent.d) {
                if (author.roomId != 0) {
                    InterfaceC787010UnI interfaceC787010UnILIZIZ = C786380UmH.LIZIZ();
                    LiveStateManagerV2 liveStateManagerV2 = (LiveStateManagerV2) interfaceC787010UnILIZIZ;
                    liveStateManagerV2.LJIIJ(C786380UmH.LIZ(this.d, this.e), j);
                    C815020VrN.LIZ(author, false, 0L);
                }
                author.roomId = 0L;
            } else if (roomStatusEvent.a != 0) {
                if (author.roomId == 0) {
                    InterfaceC787010UnI interfaceC787010UnILIZIZ2 = C786380UmH.LIZIZ();
                    LiveStateManagerV2 liveStateManagerV22 = (LiveStateManagerV2) interfaceC787010UnILIZIZ2;
                    liveStateManagerV22.LJIIJ(C786380UmH.LIZ(this.d, this.e), j);
                    C815020VrN.LIZ(author, true, roomStatusEvent.a);
                }
                author.roomId = roomStatusEvent.a;
            }
            if (((Boolean) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_check_live_status_change", Boolean.TRUE)).booleanValue()) {
                LiveStateRequest.Builder builder = new LiveStateRequest.Builder();
                builder.LIZLLL(Collections.singletonList(Long.valueOf(j)));
                builder.LIZJ(Collections.singletonList(Integer.valueOf(C786380UmH.LIZ(this.d, this.e))));
                builder.LIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(this.d))));
                builder.LIZIZ(Collections.singletonList(Integer.valueOf(LiveAdSupportService.LJIJ().LJIIL(this.d))));
                builder.LJIIIZ = new Function1() { // from class: X.0Uo0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        FeedAvatarView feedAvatarView = this.a;
                        long j2 = j;
                        User user = author;
                        UserLiveStatus userLiveStatus = (UserLiveStatus) ((Map) ((Map) obj).get(Integer.valueOf(C786380UmH.LIZ(feedAvatarView.d, feedAvatarView.e)))).get(Long.valueOf(j2));
                        if (userLiveStatus == null) {
                            userLiveStatus = new UserLiveStatus();
                            userLiveStatus.setRoomId(0L);
                            userLiveStatus.setLiveStatus(0);
                        }
                        if (!feedAvatarView.d.isLive()) {
                            user.roomId = userLiveStatus.LIZJ();
                            user.liveStatus = userLiveStatus.getLiveStatus();
                        }
                        feedAvatarView.LJIJI(user);
                        return Unit.INSTANCE;
                    }
                };
                ((LiveStateManagerV2) C786380UmH.LIZIZ()).LIZLLL(new LiveStateRequest(builder));
                return;
            }
            LJIJI(author);
        }
    }

    public final void LJIL(User user) throws JSONException {
        String strLJJIIJ;
        String str;
        LiveOuterService.LLLLLLIL().LJJIJLIJ();
        if (C819710Vyw.LIZ.LIZIZ()) {
            return;
        }
        if (CommonAdDataBaseUtils.LJJLJ(this.d)) {
            SplashAdServices.LJI().getRouter().LIZ(this.i, this.d, this.F, 43, new InterfaceC934420aJZ() { // from class: X.19Zk
                @Override // X.InterfaceC934420aJZ
                public final void LIZ() {
                }

                @Override // X.InterfaceC934420aJZ
                public final void LIZJ() {
                }

                @Override // X.InterfaceC934420aJZ
                public final void LIZIZ() {
                    this.LIZ.LJJIIZ();
                }
            });
            return;
        }
        if (CommonAdDataBaseUtils.LJJL(this.d)) {
            AdOpenUtilsService.LIZ().LJIIIIZZ(this.d, this.e);
            AdOpenUtilsService.LIZ().LIZIZ(this.i, this.d);
            return;
        }
        int awemePosition = -1;
        if (TextUtils.equals(this.e, "homepage_hot")) {
            C930890aDs.LJ(this.i, "homepage_hot", user.getRequestId(), user.getUid(), user.roomId, this.d.getAid());
            strLJJIIJ = "homepage_hot";
        } else {
            strLJJIIJ = "homepage_follow";
            if (TextUtils.equals(this.e, "homepage_follow")) {
                C930890aDs.LJ(this.i, "homepage_follow", user.getRequestId(), user.getUid(), user.roomId, this.d.getAid());
                Aweme aweme = this.d;
                if (aweme != null) {
                    awemePosition = aweme.getAwemePosition();
                }
            } else {
                C930890aDs.LJ(this.i, this.e, user.getRequestId(), user.getUid(), user.roomId, this.d.getAid());
                strLJJIIJ = this.e;
            }
        }
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        Bundle bundle = new Bundle();
        bundle.putInt("order", awemePosition);
        ItemMobParam itemMobParamR = C1IUN.LIZJ.r();
        if (itemMobParamR != null) {
            try {
                bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("search_id", itemMobParamR.LJIIL).put("search_result_id", this.d.getAid())));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee57", "enlivinn", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (!C1012950cME.LIZIZ(this.d)) {
            if (C10W6.LJIIL(this.d)) {
                str = "followed";
            } else {
                str = "unfollowed";
            }
            bundle.putString("anchor_type", str);
        }
        if (CommonAdDataBaseUtils.LJJJJL(this.d)) {
            HashMap map = new HashMap();
            map.put("log_extra", AwemeRawAdExtensions.LIZIZ(this.d).getLogExtra());
            map.put("value", AwemeRawAdExtensions.LIZIZ(this.d).getCreativeId());
            map.put("ad_id", AwemeRawAdExtensions.LIZIZ(this.d).getAdId());
            map.put("rit", Integer.valueOf(AwemeRawAdExtensions.LIZIZ(this.d).getRit()));
            bundle.putSerializable("live_douplus_log_extra", map);
            bundle.putBoolean("enter_from_dou_plus", true);
            if (!TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.d).getSecRenQiBaoBuyerId())) {
                bundle.putString("ren_qi_bao_sec_buyer_id", AwemeRawAdExtensions.LIZIZ(this.d).getSecRenQiBaoBuyerId());
            }
            if (!TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(this.d).getSecDouPlusBuyerId())) {
                bundle.putString("dou_plus_sec_buyer_id", AwemeRawAdExtensions.LIZIZ(this.d).getSecDouPlusBuyerId());
            }
        } else if (C1975207hj.LIZ(this.d)) {
            HashMap map2 = new HashMap();
            map2.put("log_extra", AwemeRawAdExtensions.LIZIZ(this.d).getLogExtra());
            map2.put("value", AwemeRawAdExtensions.LIZIZ(this.d).getCreativeIdStr());
            map2.put("ad_id", String.valueOf(AwemeRawAdExtensions.LIZIZ(this.d).getAdId()));
            map2.put("rit", Integer.valueOf(AwemeRawAdExtensions.LIZIZ(this.d).getRit()));
            bundle.putSerializable("live_effect_ad_log_extra_map", map2);
            bundle.putString("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.d));
            bundle.putString("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.d));
            bundle.putString("enter_from_ad_type", CommonAdDataBaseUtils.LJJIII(this.d, "homepage_hot"));
            strLJJIIJ = CommonAdDataBaseUtils.LJJIIJ(this.d, this.e);
            bundle.putBoolean("enter_from_effect_ad", true);
        }
        if (this.d.isAd() && AwemeRawAdExtensions.LIZIZ(this.d) != null && AwemeRawAdExtensions.LIZIZ(this.d).getAdStyleType() == 11) {
            HashMap map3 = new HashMap();
            if (AwemeRawAdExtensions.LIZIZ(this.d).getCreativeIdStr() != null && AwemeRawAdExtensions.LIZIZ(this.d).getLogExtra() != null) {
                map3.put("value", AwemeRawAdExtensions.LIZIZ(this.d).getCreativeIdStr());
                map3.put("enter_from_merge", "general_search");
                map3.put("log_extra", AwemeRawAdExtensions.LIZIZ(this.d).getLogExtra());
            }
            bundle.putSerializable("live_effect_ad_log_extra_map", map3);
            bundle.putBoolean("enter_from_effect_ad", true);
            bundle.putString("live_ad_type", String.valueOf(AwemeRawAdExtensions.LIZIZ(this.d).getLiveAdType()));
        }
        Aweme aweme2 = this.d;
        if (aweme2 != null && Intrinsics.areEqual(C1667410tNo.LIZIZ(aweme2), "live")) {
            bundle.putString("extra_live_notice_video_room_info", String.valueOf(this.d.getAuthor().roomId));
        }
        C923160a1P c923160a1P = new C923160a1P(this.i, this.d);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = strLJJIIJ;
        abstractC922680a0d.LJFF = "video_head";
        c923160a1P.LIZ(EntranceTag.TAG_FEED_HEADER);
        c923160a1P.LIZIZ.LJII = bundle;
        c937470aOU.LIZJ(c923160a1P);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(View view) throws JSONException {
        HeadBubble bubble;
        Object[] objArr;
        Aweme aweme;
        User author;
        int iIntValue;
        AwemeRawAd awemeRawAdLIZIZ;
        int id = view.getId();
        boolean z = true;
        if (id == R.id.jbw) {
            if (view.getVisibility() != 4) {
                this.h.bl1(this.d.getAid(), "VIDEO_CANCEL_REPORT_SKIP_BEHAVIOR");
                if (!CommonAdDataBaseUtils.LJJJLIIL(this.d) && !LIZJ() && (aweme = this.d) != null && !aweme.isDelete() && (author = this.d.getAuthor()) != null && author.getFollowStatus() == 0 && !TextUtils.equals(author.getUid(), AccountProxyService.userService().getCurUserId())) {
                    C21615119bm c21615119bm = this.F;
                    if (c21615119bm != null && c21615119bm.isAd() && !CommonAdDataBaseUtils.LJJJLL(this.d)) {
                        FeedRawAdLogServiceImpl.LJLLI().LJJIJL(view.getContext(), this.d);
                    }
                    Aweme aweme2 = this.d;
                    Map<String, Float> map = CommonAdUtilsKt.LIZ;
                    if (aweme2 != null && ((CommonAdDataBaseUtils.LJJJJL(aweme2) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getDisableFollowToClick() == 0) || CommonAdDataBaseUtils.LJJJLL(aweme2))) {
                        FeedRawAdLogServiceImpl.LJLLI().LJIJJ(this.i, this.d, "plus_sign");
                    }
                    if (!NetworkStateManager.getInstance().LIZ()) {
                        DmtToast.makeNegativeToast(this.i, R.string.network_unavailable).show();
                        return;
                    }
                    if (this.h != null) {
                        C21629419e5 c21629419e5 = new C21629419e5(12, this.d);
                        c21629419e5.LIZJ = "feed";
                        this.h.bl1(c21629419e5, "feed_internal_event");
                    }
                    if (!AccountProxyService.userService().isLogin()) {
                        return;
                    }
                    IHitRankService.LIZ.getClass();
                    C194868115r.LIZ();
                    C421970GZs.LIZ.LIZIZ(5, author);
                    this.x.setAnimation("anim_follow_people.json");
                    this.x.playAnimation();
                    this.x.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.19Zh
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            this.a.G = false;
                        }
                    });
                    this.G = true;
                    VideoItemParams videoItemParams = this.M;
                    if (videoItemParams == null || videoItemParams.LJJ() == null || (!TextUtils.equals(this.M.LJJ().getFrom(), "from_rec_large_card") && !TextUtils.equals(this.M.LJJ().getFrom(), "from_relation_list_card"))) {
                        z = false;
                    }
                    FeedParam feedParamLJJ = null;
                    String secondPreviousPage = null;
                    if (!z && TextUtils.equals(this.e, "others_homepage")) {
                        ProfileToFeedDetailParam profileToFeedDetailParam = C1994307ko.Yk1(this.i).getProfileToFeedDetailParam();
                        if (profileToFeedDetailParam != null) {
                            secondPreviousPage = profileToFeedDetailParam.getSecondPreviousPage();
                        }
                        RelationService relationService = RelationService.INSTANCE;
                        Aweme aweme3 = this.d;
                        relationService.mobFollowFromCard(new C19423510sA(aweme3, aweme3.getRequestId(), C1994307ko.Yk1(this.i).getPreviousPage(), C1994307ko.Yk1(this.i).getReasonFromRecommendCard(), secondPreviousPage, C1994307ko.Yk1(this.i).getIsFromMessageInFamiliar()));
                        return;
                    }
                    RelationService relationService2 = RelationService.INSTANCE;
                    Integer num = relationService2.feedService().LJIJJ().get(this.d.getAid());
                    InterfaceC19423310s8 interfaceC19423310s8FeedService = relationService2.feedService();
                    Aweme aweme4 = this.d;
                    String str = this.e;
                    if (num == null) {
                        iIntValue = -1;
                    } else {
                        iIntValue = num.intValue();
                    }
                    FeedLiveShareParams feedLiveShareParamsLIZLLL = C14BS.LIZIZ.getMobService().LIZLLL(this.f4519m);
                    VideoItemParams videoItemParams2 = this.M;
                    if (videoItemParams2 != null) {
                        feedParamLJJ = videoItemParams2.LJJ();
                    }
                    interfaceC19423310s8FeedService.LJI(new C19423410s9(aweme4, str, "follow", "click_head", iIntValue, new C1233120i5L(feedLiveShareParamsLIZLLL, feedParamLJJ)));
                    return;
                }
                return;
            }
            return;
        }
        String str2 = "0";
        if (id != R.id.user_avatar && id != R.id._3z6_res_0x7f0ac27b && id != R.id._06h_res_0x7f0ab095) {
            if (id != R.id.v2h || this.d == null || !(this.i instanceof FragmentActivity)) {
                return;
            }
            final Long lValueOf = Long.valueOf(System.currentTimeMillis());
            HashMap map2 = new HashMap();
            map2.put("enter_method", "homepage_friend_fast_reply");
            map2.put("enter_from", this.e);
            if (!C21629519e6.LJJIL(this.d)) {
                objArr = "0";
            } else {
                objArr = ProfileManager.VERSION;
            }
            map2.put("is_moment", objArr);
            if (C21629519e6.LJJJZ(this.d)) {
                str2 = ProfileManager.VERSION;
            }
            map2.put("is_new_story", str2);
            Aweme aweme5 = this.d;
            if (aweme5 != null && aweme5.getAuthor() != null) {
                IMUser iMUserFromUser = IMUser.fromUser(this.d.getAuthor());
                C1848030y58 c1848030y58 = new C1848030y58(this.d, IMProxy.get().getFeedService().LJIIIIZZ(this.i, this.d), new C1752380var(IMProxy.get().getShareService().LJZL(1)));
                c1848030y58.LJFF = map2;
                IMProxy.get().getShareService().LJJLIIIJILLIZJL((FragmentActivity) this.i, c1848030y58, iMUserFromUser, new SimpleImShareCallback() { // from class: com.ss.android.ugc.aweme.feed.ui.FeedAvatarView.6
                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareCancel(SharePackage sharePackage) {
                        C13E4.LJFF(FeedAvatarView.this.g, lValueOf);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.share.callback.SimpleImShareCallback, com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                    public void onShareSuccess(SharePackage sharePackage, boolean z2) {
                        FeedAvatarView feedAvatarView = FeedAvatarView.this;
                        boolean zLIZIZ = feedAvatarView.B.LIZIZ(feedAvatarView.d.authorUserId);
                        C21602919Zo.LIZ(FeedAvatarView.this.B);
                        C21602919Zo.LIZJ("head_icon", "send", "homepage_friend", "icon", zLIZIZ);
                    }
                });
                String strLIZ = C13E4.LIZ(this.g);
                boolean zLIZIZ = this.B.LIZIZ(this.d.authorUserId);
                C21602919Zo.LIZ(this.B);
                C21602919Zo.LIZJ("head_icon", "click", strLIZ, "icon", zLIZIZ);
                return;
            }
            return;
        }
        if (id == R.id._3z6_res_0x7f0ac27b && CommonAdDataBaseUtils.LJJJJL(this.d)) {
            FeedRawAdLogServiceImpl.LJLLI().LJJJJZ(this.i, this.d, "draw_ad");
            FeedRawAdLogServiceImpl.LJLLI().LJJIIZI(this.i, this.d, "draw_ad");
        }
        PoiMobServiceImpl.LJJIJIL().LJ(this.d, "draw_ad", "head_sculpture_click", "head_sculpture");
        EventBusWrapper.post(new C946460acz());
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null) {
            iIMServiceCreateIIMServicebyMonsterPlugin.getInnerPushService().LJIIJ();
        }
        TreasureBoxView treasureBoxView = this.C;
        if (treasureBoxView != null && (bubble = treasureBoxView.getBubble()) != null) {
            TreasureBoxView.u.getClass();
            if (C924930a4G.LIZ(bubble)) {
                this.C.LIZLLL();
            }
        }
        if (!LIZJ() && !C2026907q4.LIZIZ(this.d) && !C14BS.LIZIZ.LIZ().LJI(this.f4519m, this.d.getAuthor(), Boolean.FALSE)) {
            Aweme aweme6 = this.d;
            if (aweme6 != null && (!aweme6.isCanPlay() || this.d.isDelete())) {
                if (this.d.isImage()) {
                    DmtToast.makeNegativeToast(this.i, R.string.__res_0x7f114dd9).show();
                } else {
                    DmtToast.makeNegativeToast(this.i, R.string.__res_0x7f11b77c).show();
                }
            } else {
                C21615119bm c21615119bm2 = this.F;
                if (c21615119bm2 != null) {
                    c21615119bm2.LJIIIZ(UGCMonitor.TYPE_PHOTO);
                }
                Aweme aweme7 = this.d;
                if (aweme7 != null && aweme7.getAuthor() != null) {
                    JSONObject jSONObject = this.f;
                    if (jSONObject != null) {
                        String strOptString = jSONObject.optString("request_id");
                        if (!TextUtils.isEmpty(strOptString)) {
                            this.d.setRequestId(strOptString);
                        }
                    }
                    C1318760kJT c1318760kJT = this.h;
                    if (c1318760kJT != null) {
                        c1318760kJT.bl1(new C21629419e5(19, this.d), "feed_internal_event");
                    }
                    User author2 = this.d.getAuthor();
                    if (LJJIII(author2) && LJJIIJZLJL()) {
                        CrashlyticsWrapper.log(4, "FeedAvatarView", "turnProfile not video FeedAvatar");
                        if (author2 != null && author2.liveStatus == 2) {
                            Aweme aweme8 = this.d;
                            if (aweme8 == null) {
                                throw new NullPointerException("getAuthor");
                            }
                            LiveStateManagerV2 liveStateManagerV2 = (LiveStateManagerV2) C786380UmH.LIZIZ();
                            int iLJ = liveStateManagerV2.LJ(aweme8, this.e);
                            LiveStateApi liveStateApiLJI = liveStateManagerV2.LJI();
                            String uid = aweme8.getAuthor().getUid();
                            String strValueOf = String.valueOf(iLJ);
                            String strValueOf2 = String.valueOf(LiveAdSupportService.LJIJ().LJIIIIZZ(aweme8));
                            String strValueOf3 = String.valueOf(LiveAdSupportService.LJIJ().LJIIL(aweme8));
                            String requestId = aweme8.getRequestId();
                            if (aweme8.getAuthor().isLive()) {
                                str2 = ProfileManager.VERSION;
                            }
                            liveStateApiLJI.checkUserLiveStatus(uid, strValueOf, strValueOf2, strValueOf3, requestId, str2, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.ui.FeedAvatarView.8
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }
                            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS142S0300000_19(this, liveStateManagerV2, aweme8, 0), new C694602gf());
                        } else {
                            LJIL(author2);
                        }
                    } else {
                        LJJIIZ();
                    }
                } else {
                    CrashlyticsWrapper.log(4, "FeedAvatarView", "aweme == null FeedAvatarView");
                }
            }
        } else {
            CrashlyticsWrapper.log(4, "FeedAvatarView", "turnProfile failed because return FeedAvatar");
        }
        if (id != R.id.user_avatar) {
            return;
        }
        try {
            if (this.d.getAuthor() == null || this.d.getAuthor().getAvatarThumb() == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click avatar:");
            sb.append(this.d.getAuthor().getAvatarThumb().getUrlList());
            CrashlyticsWrapper.log(4, "FeedAvatarView", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.fee57", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }

    public final void LJIJJ(User user, HashMap<String, Object> map) {
        boolean z;
        boolean z2;
        View view;
        if (user != null) {
            z = true;
        } else {
            z = false;
        }
        map.put("step_one_state", Boolean.valueOf(z));
        if (z) {
            if (AccountProxyService.userService().isMe(user.getUid())) {
                user.roomId = AccountProxyService.userService().getCurUser().roomId;
            }
            if (this.E == null) {
                if (!LJJIFFI() && user.isLive()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                AvatarImageWithLive avatarImageWithLive = this.s;
                if (C1AVY.b.LIZJ(user, C11B2.LIZ)) {
                    view = this.D;
                } else {
                    view = this.r;
                }
                C0YU2 c0yu2 = new C0YU2(z2, avatarImageWithLive, view, this.f10093t, 0);
                this.E = c0yu2;
                c0yu2.LJIILJJIL = this.e;
                c0yu2.LJIILIIL = false;
            }
            Aweme aweme = this.d;
            if (aweme != null && aweme.getAuthor() != null && this.N == null) {
                this.N = new AConsumerS276S0200000_19(user, this, 2);
            }
            map.put("border_view_state", this.E);
            String str = this.e;
            this.E.LJIILJJIL = str;
            map.put("event_type_state", str);
        }
    }

    public final void LJIJ(User user, Map<String, Object> map) {
        String aid;
        int i;
        Aweme aweme = (Aweme) map.get("aweme_state");
        if (((Boolean) map.get("step_one_state")).booleanValue()) {
            final String strLIZ = UserNameUtils.LIZ(user);
            this.r.setContentDescription(strLIZ);
            C0HHR.LJ(this.s, new C0T9N() { // from class: X.19Zl
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    accessibilityNodeInfoCompat.setContentDescription(String.format(this.LIZIZ.i.getResources().getString(R.string.__res_0x7f11514e), strLIZ));
                }
            });
            C0HHR.LJ(this.u, new C0T9N() { // from class: X.19Zm
                @Override // X.C0T9N
                public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                    accessibilityNodeInfoCompat.setContentDescription(this.LIZ.i.getString(R.string.__res_0x7f11334f));
                }
            });
            if (this.E != null) {
                LiveCircleView liveCircleView = this.f10093t;
                if (user.isLive() && !LJJIFFI()) {
                    i = 0;
                } else {
                    i = 8;
                }
                liveCircleView.setVisibility(i);
            }
            C0YU2 c0yu2 = (C0YU2) map.get("border_view_state");
            if (aweme != null && aweme.getAuthor() != null && !LJJIFFI()) {
                c0yu2.LIZ(user, this.N, aweme);
            }
            TreasureBoxView.LIZ(this.C, aweme);
            if (LJJIII(user)) {
                this.s.setBorderColor(R.color.SDQuaternary);
                LJJII(this.s.getAvatarImageView());
                JSONObject jSONObjectLIZ = C928740aAP.LIZ(user);
                this.s.LIZLLL(true, AvatarImageWithLive.LIZ(user), jSONObjectLIZ);
                IAvatarDecorationViewService iAvatarDecorationViewService = this.L;
                if (iAvatarDecorationViewService != null) {
                    iAvatarDecorationViewService.LJI();
                }
                TreasureBoxView.LJFF(this.C, true);
                LJIJJLI(false);
            } else {
                C1AVY c1avy = C1AVY.b;
                C11B2 c11b2 = C11B2.LIZ;
                if (c1avy.LIZJ(user, c11b2)) {
                    this.s.LIZJ();
                    SmartImageView smartImageView = this.D;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FeedAvatarView_");
                    Aweme aweme2 = this.d;
                    if (aweme2 == null) {
                        aid = "no_aid";
                    } else {
                        aid = aweme2.getAid();
                    }
                    sb.append(aid);
                    String strRelease = StringBuilderCache.release(sb);
                    UrlModel urlModelLJIIJ = c1avy.LJIIJ(user, c11b2);
                    if (urlModelLJIIJ != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLJIIJ));
                        lightenImageRequestBuilderLoad.LIZJ();
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.callerId(strRelease);
                        lightenImageRequestBuilderLoad.into(smartImageView);
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.ic_img_signin_defaultavatar);
                        lightenImageRequestBuilderLoad2.LJJIZ = true;
                        lightenImageRequestBuilderLoad2.callerId(strRelease);
                        lightenImageRequestBuilderLoad2.into(smartImageView);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    LJIJJLI(true);
                } else {
                    this.r.setBorderColor(R.color.ConstTextInverse);
                    LJJII(this.r);
                    LJIJJLI(false);
                    this.s.LIZJ();
                    IAvatarDecorationViewService iAvatarDecorationViewService2 = this.L;
                    if (iAvatarDecorationViewService2 != null) {
                        iAvatarDecorationViewService2.LIZJ(user, this.i, new AbstractViewOnClickListenerC2164708Ti() { // from class: X.08Nq
                            {
                                super(null);
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, C2149908Nq.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(C2149908Nq c2149908Nq, View view) {
                                String simpleName;
                                SmartAvatarBorderView smartAvatarBorderView = c2149908Nq.c.r;
                                if (smartAvatarBorderView != null) {
                                    smartAvatarBorderView.performClick();
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ2 = v2.LIZ();
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(System.currentTimeMillis());
                                        sb2.append(",2,");
                                        sb2.append(c2149908Nq.toString());
                                        sb2.append(',');
                                        if (view == null) {
                                            simpleName = null;
                                        } else {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb2.append(simpleName);
                                        sb2.append(',');
                                        sb2.append(strLIZ2);
                                        C0XNL.LIZJ.LIZ(sb2.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedAvatarView$2", "com_ss_android_ugc_aweme_feed_ui_FeedAvatarView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        });
                    }
                    TreasureBoxView.LJFF(this.C, false);
                }
            }
            LJJIIZI(user.getFollowStatus(), map);
            if (user.isActivityUser()) {
                Drawable drawableLIZ = FestivalResHandler.LIZ();
                if (drawableLIZ != null) {
                    this.z.setVisibility(0);
                    this.z.setImageDrawable(drawableLIZ);
                    return;
                } else {
                    this.z.setVisibility(8);
                    return;
                }
            }
            this.z.setVisibility(8);
            return;
        }
        AvatarImageWithLive avatarImageWithLive = this.s;
        if (avatarImageWithLive != null) {
            avatarImageWithLive.setVisibility(4);
            this.s.LIZJ();
        }
        TreasureBoxView.LJFF(this.C, false);
        this.r.setVisibility(0);
        this.r.setBorderColor(R.color.ConstTextInverse);
        LJJII(this.r);
        IAvatarDecorationViewService iAvatarDecorationViewService3 = this.L;
        if (iAvatarDecorationViewService3 == null) {
            return;
        }
        iAvatarDecorationViewService3.LJI();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x023e, code lost:
    
        r0 = r11.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0240, code lost:
    
        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0242, code lost:
    
        r0.setVisibility(0);
        r11.K = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0247, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0248, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f6, code lost:
    
        if ("inner_push".equals(r11.e) != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0200, code lost:
    
        if (com.xiaomi.push.BuildConfig.BUILD_TYPE.equals(r11.e) != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0204, code lost:
    
        if (r11.g == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x020e, code lost:
    
        if ("others_homepage".equals(r11.e) == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0212, code lost:
    
        if (r11.d == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x021c, code lost:
    
        if (com.ss.android.ugc.aweme.account.AccountProxyService.userService().isLogin() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0228, code lost:
    
        if (X.C10W6.LJIL(r11.d.getAuthor()) != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x022a, code lost:
    
        r3 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJLJI(r11.d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0230, code lost:
    
        if (r3 != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0232, code lost:
    
        r2 = LJJIII(r11.d.getAuthor());
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x023c, code lost:
    
        if (r2 != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff A[Catch: Exception -> 0x0181, TryCatch #0 {Exception -> 0x0181, blocks: (B:27:0x00cc, B:30:0x00d4, B:32:0x00da, B:34:0x00f0, B:38:0x00fa, B:39:0x00ff, B:42:0x0104), top: B:105:0x00cc }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZI(int r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.FeedAvatarView.LJJIIZI(int, java.util.Map):void");
    }
}
