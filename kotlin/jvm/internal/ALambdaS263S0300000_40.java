package kotlin.jvm.internal;

import X.AnonymousClass1417;
import X.AnonymousClass1419;
import X.AnonymousClass1421;
import X.AnonymousClass1422;
import X.AnonymousClass1424;
import X.C0G0D;
import X.C13FO;
import X.C13GW;
import X.C13H0;
import X.C141A;
import X.C141B;
import X.C141G;
import X.C141H;
import X.C141I;
import X.C141J;
import X.C141Q;
import X.C141R;
import X.C141T;
import X.C141Y;
import X.C141Z;
import X.C142W;
import X.C14BS;
import X.C14EW;
import X.C14EZ;
import X.C14FX;
import X.C14FZ;
import X.C14K1;
import X.C14K2;
import X.C14KG;
import X.C14LT;
import X.C1791600wc7;
import X.C1837620xoL;
import X.C19273510Lq;
import X.C1AS2;
import X.C20139313kK;
import X.C20140813kZ;
import X.C20188513sG;
import X.C20227113yU;
import X.C20231413zB;
import X.C202393141c;
import X.C202396141f;
import X.C202401141k;
import X.C202413141w;
import X.C20274014El;
import X.C20274214En;
import X.C20275514Fa;
import X.C20275814Fd;
import X.C20275914Fe;
import X.C890590Ypy;
import X.C939740aS9;
import X.C967480bAt;
import X.InterfaceC1146810fq8;
import X.InterfaceC2285111EPq;
import Y.ACListenerS16S0200000_2;
import Y.ACallableS9S0200100_40;
import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineFeedParam;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.SkylightRequestType;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.biz.highunread.SkyLightHighValueUnreadDataUtil;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.FollowSkyLiveMonitor;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagElementType;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IManageRoomService;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageTouteBundleKey;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more.MiniAppLandingPageMoreFragment;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AddSongToListenLaterResponse;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AppendLaterListenDisplayInfo;
import com.ss.android.ugc.aweme.musiccard.MusicCardPlaylistPage;
import com.ss.android.ugc.aweme.musiccard.listenlater.MusicCardListenLaterFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.play_together.FriendPlayMovieBall;
import com.ss.android.ugc.aweme.rank.api.search.ab.AdSearchPitayaReRankClientAB;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchAsyncFetchAdRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.search.utils.SearchTraceUtils;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelImageInfo;
import com.ss.ugc.aweme.LabelMultiImagesInfo;
import com.ss.ugc.aweme.LabelMultiTextsInfo;
import com.ss.ugc.aweme.LabelTextInfo;
import io.reactivex.Observable;
import io.reactivex.internal.observers.LambdaObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes36.dex */
public class ALambdaS263S0300000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(C141I c141i, C141H c141h, C141A c141a, int i) {
        super(1);
        this.$t = i;
        this.l2 = c141i;
        this.l1 = c141h;
        this.l0 = c141a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(C141I c141i, C141I c141i2, List<? extends C141R<Object>> list, C141A c141a) {
        super(1);
        this.$t = c141a;
        this.l2 = c141i;
        this.l0 = c141i2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(C14K2 c14k2, C14K2 c14k22, List<IMContact> list, IXrtcProxyService iXrtcProxyService) {
        super(1);
        this.$t = iXrtcProxyService;
        this.l0 = c14k2;
        this.l1 = c14k22;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(Aweme aweme, Context context, FamiliarRecommendUsersDialog familiarRecommendUsersDialog, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = context;
        this.l2 = familiarRecommendUsersDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(FollowSkyLightLiveBiz followSkyLightLiveBiz, C141A c141a, AnonymousClass1424 anonymousClass1424, int i) {
        super(1);
        this.$t = i;
        this.l2 = followSkyLightLiveBiz;
        this.l1 = c141a;
        this.l0 = anonymousClass1424;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(FollowSkyLightLiveBiz followSkyLightLiveBiz, FollowSkyLightLiveBiz followSkyLightLiveBiz2, C141A c141a, Map<String, AnonymousClass1421> map) {
        super(1);
        this.$t = map;
        this.l2 = followSkyLightLiveBiz;
        this.l0 = followSkyLightLiveBiz2;
        this.l1 = c141a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(ListenAwemeNewPlayer listenAwemeNewPlayer, C20140813kZ c20140813kZ, PlayMethod playMethod, int i) {
        super(1);
        this.$t = i;
        this.l2 = listenAwemeNewPlayer;
        this.l0 = c20140813kZ;
        this.l1 = playMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(PlayMethod playMethod, ListenAwemeNewPlayer listenAwemeNewPlayer, C20140813kZ c20140813kZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = playMethod;
        this.l2 = listenAwemeNewPlayer;
        this.l0 = c20140813kZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(LandingPageMiniAppInfo landingPageMiniAppInfo, LandingPageMiniAppInfo landingPageMiniAppInfo2, MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = landingPageMiniAppInfo;
        this.l2 = landingPageMiniAppInfo2;
        this.l0 = miniAppLandingPageMoreFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment, MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment2, LandingPageMiniAppInfo landingPageMiniAppInfo, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = miniAppLandingPageMoreFragment;
        this.l1 = miniAppLandingPageMoreFragment2;
        this.l0 = landingPageMiniAppInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(SearchAsyncFetchAdRequestHandler searchAsyncFetchAdRequestHandler, SearchAsyncFetchAdRequestHandler searchAsyncFetchAdRequestHandler2, C13FO c13fo, C13GW<C13H0> c13gw) {
        super(1);
        this.$t = c13gw;
        this.l2 = searchAsyncFetchAdRequestHandler;
        this.l1 = searchAsyncFetchAdRequestHandler2;
        this.l0 = c13fo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(LabelContainer labelContainer, LabelContainer labelContainer2, List<? extends C14FZ> list, TemplateTagView templateTagView) {
        super(1);
        this.$t = templateTagView;
        this.l1 = labelContainer;
        this.l0 = labelContainer2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(Observable observable, Observable<Boolean> observable2, Observable<Boolean> observable3, Observable<Boolean> observable4) {
        super(1);
        this.$t = observable4;
        this.l1 = observable;
        this.l2 = observable2;
        this.l0 = observable3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(CountDownLatch countDownLatch, C14EZ c14ez, C14EW c14ew, int i) {
        super(1);
        this.$t = i;
        this.l1 = countDownLatch;
        this.l2 = c14ez;
        this.l0 = c14ew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(CountDownLatch countDownLatch, C20274214En c20274214En, C20274014El c20274014El, int i) {
        super(1);
        this.$t = i;
        this.l1 = countDownLatch;
        this.l2 = c20274214En;
        this.l0 = c20274014El;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            ((ListenAwemeNewPlayer) aLambdaS263S0300000_40.l2).LJJIFFI(new C20139313kK((C20140813kZ) aLambdaS263S0300000_40.l0, (PlayMethod) aLambdaS263S0300000_40.l1, false));
        } else {
            ((ListenAwemeNewPlayer) aLambdaS263S0300000_40.l2).LJJI((PlayMethod) aLambdaS263S0300000_40.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS263S0300000_40.l0).invoke();
        return Boolean.valueOf(((C14LT) aLambdaS263S0300000_40.l2).d.remove((LambdaObserver) aLambdaS263S0300000_40.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((CountDownLatch) aLambdaS263S0300000_40.l1).countDown();
        if (result.LIZ == 0) {
            ((ArrayList) ((C14EZ) aLambdaS263S0300000_40.l2).LJ).add((C14EW) aLambdaS263S0300000_40.l0);
        } else {
            C14EW c14ew = (C14EW) aLambdaS263S0300000_40.l0;
            c14ew.getClass();
            c14ew.LIZJ = "5";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        ((CountDownLatch) aLambdaS263S0300000_40.l1).countDown();
        if (result.LIZ == 0) {
            ((ArrayList) ((C20274214En) aLambdaS263S0300000_40.l2).LIZLLL).add((C20274014El) aLambdaS263S0300000_40.l0);
        } else {
            C20274014El c20274014El = (C20274014El) aLambdaS263S0300000_40.l0;
            c20274014El.getClass();
            c20274014El.LIZJ = "5";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        FollowSkyLightLiveBiz followSkyLightLiveBiz;
        C202396141f c202396141f;
        AnonymousClass1422 anonymousClass1422;
        C141T c141t = (C141T) obj;
        if (c141t != null) {
            Object obj2 = c141t.LIZIZ;
            if (obj2 instanceof C142W) {
                C142W c142w = (C142W) obj2;
                if (c142w.LIZ == null) {
                    List<C141Y> listLJJI = ((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LJJI(c142w, (C141A) aLambdaS263S0300000_40.l1);
                    if (c142w.LIZ == null) {
                        final C202413141w c202413141wOnSuccess = ((AnonymousClass1424) aLambdaS263S0300000_40.l0).onSuccess(listLJJI);
                        FollowSkyLightLiveBiz followSkyLightLiveBiz2 = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2;
                        followSkyLightLiveBiz2.getClass();
                        Intrinsics.checkNotNullParameter(listLJJI, "<set-?>");
                        followSkyLightLiveBiz2.LIZIZ = listLJJI;
                        ((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LJJIIJZLJL();
                        final FollowSkyLightLiveBiz followSkyLightLiveBiz3 = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1423
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1422 anonymousClass14222;
                                FollowSkyLightLiveBiz followSkyLightLiveBiz4 = followSkyLightLiveBiz3;
                                C202396141f c202396141f2 = followSkyLightLiveBiz4.LIZ;
                                if (c202396141f2 != null && (anonymousClass14222 = c202396141f2.LIZJ) != null) {
                                    anonymousClass14222.LIZLLL(followSkyLightLiveBiz4, c202413141wOnSuccess);
                                }
                            }
                        });
                        if (((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LIZIZ() && ((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).hasMore() && (c202396141f = (followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LIZ) != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                            anonymousClass1422.LJFF(followSkyLightLiveBiz);
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C141T rawResp = (C141T) obj;
        Intrinsics.checkNotNullParameter(rawResp, "rawResp");
        C141Q c141q = null;
        if (((C141R) aLambdaS263S0300000_40.l0).hasMore()) {
            ((AnonymousClass1417) aLambdaS263S0300000_40.l2).LJIILIIL(null);
            C141G.LIZ("load more end --- only cur biz load more");
        } else {
            C141Q c141q2 = ((AnonymousClass1417) aLambdaS263S0300000_40.l2).LJ;
            if (c141q2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                c141q = c141q2;
            }
            c141q.LIZ((C141A) aLambdaS263S0300000_40.l1, new ALambdaS924S0100000_40((AnonymousClass1417) aLambdaS263S0300000_40.l2, NitaOptAB.OPEN_ALL));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        Long lValueOf;
        Long l = (Long) obj;
        if (l != null) {
            C14K2 c14k2 = (C14K2) aLambdaS263S0300000_40.l0;
            List<IMContact> list = (List) aLambdaS263S0300000_40.l1;
            IXrtcProxyService iXrtcProxyService = (IXrtcProxyService) aLambdaS263S0300000_40.l2;
            c14k2.LJIJ = Long.valueOf(l.longValue());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (IMContact iMContact : list) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                IMUser iMUser = (IMUser) iMContact;
                String uid = iMUser.getUid();
                if (uid != null) {
                    lValueOf = Long.valueOf(Long.parseLong(uid));
                } else {
                    lValueOf = null;
                }
                arrayList.add(new Pair(Long.valueOf(C0G0D.LJII(lValueOf)), iMUser.getNickName()));
            }
            C14K1.a.getClass();
            C14K1.LJI(c14k2, arrayList, iXrtcProxyService);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        if (Intrinsics.areEqual((Boolean) obj, Boolean.TRUE)) {
            PlayMethod playMethod = (PlayMethod) aLambdaS263S0300000_40.l1;
            if (playMethod == PlayMethod.AUTO) {
                ((ListenAwemeNewPlayer) aLambdaS263S0300000_40.l2).LJJIFFI(new C20139313kK((C20140813kZ) aLambdaS263S0300000_40.l0, PlayMethod.COMPILATION_AUTO, false));
            } else {
                ((ListenAwemeNewPlayer) aLambdaS263S0300000_40.l2).LJJIFFI(new C20139313kK((C20140813kZ) aLambdaS263S0300000_40.l0, playMethod, false));
            }
        } else {
            ((ListenAwemeNewPlayer) aLambdaS263S0300000_40.l2).LJIL((PlayMethod) aLambdaS263S0300000_40.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C20227113yU c20227113yU;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1).setCollected(false);
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2;
        if (!miniAppLandingPageMoreFragment.n && (c20227113yU = miniAppLandingPageMoreFragment.e) != null) {
            c20227113yU.LJI((LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1);
        }
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment2 = (MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1;
        miniAppLandingPageMoreFragment2.getClass();
        Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), miniAppLandingPageMoreFragment2, 7));
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS263S0300000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2).getContext(), R.string.__res_0x7f115bab).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1).setCollected(true);
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1;
        miniAppLandingPageMoreFragment.getClass();
        Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), miniAppLandingPageMoreFragment, 6));
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS263S0300000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2).getContext(), R.string.__res_0x7f115ba8).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20227113yU c20227113yU = ((MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2).e;
        if (c20227113yU != null) {
            c20227113yU.LJI((LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1);
        }
        MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = (MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2;
        LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aLambdaS263S0300000_40.l1;
        miniAppLandingPageMoreFragment.getClass();
        Task.callInBackground(new ACallableS9S0200100_40(landingPageMiniAppInfo, System.currentTimeMillis(), miniAppLandingPageMoreFragment, 8));
        C20231413zB.LJJ(miniAppLandingPageMoreFragment.k, landingPageMiniAppInfo, landingPageMiniAppInfo.isCollected());
        Function0 function0 = (Function0) ((Ref.ObjectRef) aLambdaS263S0300000_40.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
        DmtToast.makeNeutralToast(((MiniAppLandingPageMoreFragment) aLambdaS263S0300000_40.l2).getContext(), R.string.__res_0x7f115bb2).show();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        List list = (List) obj;
        ALog.i("FriendPlayMovieBall", "clickConfirmButton");
        ((FriendPlayMovieBall.PadFriendPlayMovieDialogFragment) aLambdaS263S0300000_40.l2).dismissInviteFriendDialog();
        Context context = ((View) aLambdaS263S0300000_40.l0).getContext();
        if (context != null && NetworkUtils.isNetworkAvailable(context)) {
            IManageRoomService iManageRoomServiceLJIIJJI = C14BS.LIZIZ.LJIIJJI();
            FragmentActivity fragmentActivityRequireActivity = ((FriendPlayMovieBall.PadFriendPlayMovieDialogFragment) aLambdaS263S0300000_40.l2).requireActivity();
            C14K2 c14k2 = new C14K2();
            C1837620xoL c1837620xoL = (C1837620xoL) aLambdaS263S0300000_40.l1;
            List<IMContact> mutableList = null;
            c14k2.LJ = null;
            c14k2.LIZJ = null;
            c14k2.LIZLLL = null;
            if (list != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            }
            c14k2.LJIJI = mutableList;
            c1837620xoL.LJIIIIZZ = "homepage_pad_cinema";
            c14k2.LJII = 0;
            c14k2.LJI = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.getValue();
            c14k2.LJIIL = false;
            c14k2.LJIILJJIL = true;
            C19273510Lq c19273510Lq = new C19273510Lq();
            c19273510Lq.LIZ = "livesdk_co_play";
            c19273510Lq.LIZIZ = "homepage_pad_cinema";
            c19273510Lq.LJ = "homepage_pad_cinema";
            c14k2.LIZIZ = c19273510Lq;
            iManageRoomServiceLJIIJJI.LIZJ(fragmentActivityRequireActivity, c14k2);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, R.string.__res_0x7f116154, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return Observable.merge((Observable) aLambdaS263S0300000_40.l1, (Observable) aLambdaS263S0300000_40.l2, (Observable) aLambdaS263S0300000_40.l0).firstElement().map(new AFunctionS472S0100000_40(new ALambdaS888S0100000_4(data, 628), 15)).LJIILLIIL().doOnNext(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(101), 66));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        String errMsg = (String) obj;
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ((SearchAsyncFetchAdRequestHandler) aLambdaS263S0300000_40.l2).LIZIZ((C13FO) aLambdaS263S0300000_40.l1, ((C13H0) ((C13GW) aLambdaS263S0300000_40.l0).LIZ).LIZJ);
        Lazy lazy = SearchTraceUtils.LIZ;
        SearchTraceUtils.LIZ("request_failed_async", (C13H0) ((C13GW) aLambdaS263S0300000_40.l0).LIZ, "", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - ((C13H0) ((C13GW) aLambdaS263S0300000_40.l0).LIZ).LJIIL)), TuplesKt.to("err_code", "0"), TuplesKt.to("err_msg", errMsg)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        String str = (String) obj;
        if (str != null) {
            Bundle bundle = (Bundle) aLambdaS263S0300000_40.l0;
            InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) aLambdaS263S0300000_40.l2;
            Function3 function3 = (Function3) aLambdaS263S0300000_40.l1;
            String string = bundle.getString(interfaceC1146810fq8.ba0(HomePageTouteBundleKey.Url));
            C1AS2 c1as2 = C1AS2.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabLand landTo ");
            sb.append(bundle);
            sb.append(" success, targetTabId ");
            sb.append(str);
            sb.append(", finalSchema ");
            sb.append(string);
            c1as2.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb));
            function3.invoke(Boolean.TRUE, str, string);
        } else {
            Bundle bundle2 = (Bundle) aLambdaS263S0300000_40.l0;
            Function3 function32 = (Function3) aLambdaS263S0300000_40.l1;
            C1AS2 c1as22 = C1AS2.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tabLand landTo ");
            sb2.append(bundle2);
            sb2.append(" failed");
            c1as22.LIZLLL("FeedTabGuideManager", StringBuilderCache.release(sb2));
            function32.invoke(Boolean.FALSE, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        AddSongToListenLaterResponse addSongToListenLaterResponse = (AddSongToListenLaterResponse) obj;
        AddSongToListenLaterUtils addSongToListenLaterUtils = AddSongToListenLaterUtils.LIZ;
        Activity activity = (Activity) aLambdaS263S0300000_40.l0;
        final C14KG c14kg = (C14KG) aLambdaS263S0300000_40.l2;
        AppendLaterListenDisplayInfo displayInfo = addSongToListenLaterResponse.getDisplayInfo();
        addSongToListenLaterUtils.getClass();
        if (activity != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DX
            });
            builder.setLeftTitle(activity.getString(R.string.__res_0x7f115f94));
            if (displayInfo != null && StringExtKt.isNotNullOrEmpty(displayInfo.getDefaultText()) && StringExtKt.isNotNullOrEmpty(displayInfo.getTotalText())) {
                builder.setLeftTitle(displayInfo.getTotalText());
                builder.setLeftTextAttrs(new ALambdaS924S0100000_40(displayInfo, 49));
            }
            builder.setRightTitle(activity.getString(R.string.__res_0x7f111aa3));
            builder.setLeftIconAttrs(AFLambdaS387S0000000_29.get$arr$(73));
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(152));
            builder.setPopViewClickAction(new ALambdaS263S0300000_40(activity, c14kg, displayInfo, 1));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.14KF
                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj2) {
                    Intrinsics.checkNotNullParameter(obj2, "obj");
                    AddSongToListenLaterUtils addSongToListenLaterUtils2 = AddSongToListenLaterUtils.LIZ;
                    C14KG c14kg2 = c14kg;
                    addSongToListenLaterUtils2.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", c14kg2.LIZ);
                    eventMapBuilderNewBuilder.appendParam("group_id", c14kg2.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("author_id", c14kg2.LIZLLL);
                    eventMapBuilderNewBuilder.appendParam("aweme_type", c14kg2.LJ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("later_listen_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils", "com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils", "logListenLaterNoticeShow", "(Lcom/ss/android/ugc/aweme/dsp/luna/AddListenLaterParams;)V", "0");
                }
            });
            builder.setOutsideTouchable(true);
            builder.build().show();
        }
        ((Function2) aLambdaS263S0300000_40.l1).invoke((C14KG) aLambdaS263S0300000_40.l2, addSongToListenLaterResponse.getDisplayInfo());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        String popviewTotalText;
        String popviewDefaultText;
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(duxPopupNotice, "<this>");
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        AddSongToListenLaterUtils addSongToListenLaterUtils = AddSongToListenLaterUtils.LIZ;
        Activity activity = (Activity) aLambdaS263S0300000_40.l0;
        C14KG c14kg = (C14KG) aLambdaS263S0300000_40.l2;
        AppendLaterListenDisplayInfo appendLaterListenDisplayInfo = (AppendLaterListenDisplayInfo) aLambdaS263S0300000_40.l1;
        addSongToListenLaterUtils.getClass();
        if ((activity instanceof FragmentActivity) && activity != null && !activity.isFinishing()) {
            String page = MusicCardPlaylistPage.PAGE_FEED_LATER_LISTEN_POP.getPage();
            String str = c14kg.LIZ;
            String str2 = c14kg.LIZIZ;
            String str3 = c14kg.LIZJ;
            String str4 = c14kg.LIZLLL;
            if (appendLaterListenDisplayInfo != null) {
                popviewTotalText = appendLaterListenDisplayInfo.getPopviewTotalText();
                popviewDefaultText = appendLaterListenDisplayInfo.getPopviewDefaultText();
            } else {
                popviewTotalText = null;
                popviewDefaultText = null;
            }
            MusicCardExtensionDialogContext musicCardExtensionDialogContext = new MusicCardExtensionDialogContext(page, str, str2, str3, str4, popviewTotalText, popviewDefaultText, 16160);
            MusicCardListenLaterFragment.Companion.getClass();
            MusicCardListenLaterFragment musicCardListenLaterFragment = new MusicCardListenLaterFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("page_context", musicCardExtensionDialogContext);
            musicCardListenLaterFragment.setArguments(bundle);
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            if (!fragmentActivity.getSupportFragmentManager().isDestroyed()) {
                musicCardListenLaterFragment.show(fragmentActivity.getSupportFragmentManager(), (String) null);
            }
        }
        C14KG c14kg2 = (C14KG) aLambdaS263S0300000_40.l2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c14kg2.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", c14kg2.LIZJ);
        eventMapBuilderNewBuilder.appendParam("author_id", c14kg2.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("aweme_type", c14kg2.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("later_listen_notice_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils", "com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils", "logListenLaterNoticeClick", "(Lcom/ss/android/ugc/aweme/dsp/luna/AddListenLaterParams;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C939740aS9 c939740aS9;
        Room roomLIZJ;
        User owner;
        Object obj2 = ((C141T) obj).LIZIZ;
        if (obj2 instanceof C142W) {
            C142W c142w = (C142W) obj2;
            if (c142w.LIZ == null) {
                List<C141Y> listLJJI = ((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LJJI(c142w, (C141A) aLambdaS263S0300000_40.l0);
                if (c142w.LIZ == null) {
                    FollowSkyLightLiveBiz followSkyLightLiveBiz = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2;
                    Map map = (Map) aLambdaS263S0300000_40.l1;
                    followSkyLightLiveBiz.getClass();
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    int i = 0;
                    for (Object obj3 : listLJJI) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C141Y c141y = (C141Y) obj3;
                        if (c141y.LIZ() && (c939740aS9 = c141y.LIZIZ) != null && (roomLIZJ = c939740aS9.LIZJ()) != null && (owner = roomLIZJ.getOwner()) != null && map.containsKey(owner.getIdString())) {
                            arrayList.add(owner);
                            if (i < 5) {
                                z = true;
                            }
                        }
                        i = i2;
                    }
                    final C202413141w c202413141w = new C202413141w();
                    if (z && (!arrayList.isEmpty())) {
                        c202413141w.LIZ = arrayList;
                    }
                    FollowSkyLightLiveBiz followSkyLightLiveBiz2 = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2;
                    followSkyLightLiveBiz2.getClass();
                    followSkyLightLiveBiz2.LIZIZ = listLJJI;
                    ((FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2).LJJIIJZLJL();
                    final FollowSkyLightLiveBiz followSkyLightLiveBiz3 = (FollowSkyLightLiveBiz) aLambdaS263S0300000_40.l2;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.141y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass1422 anonymousClass1422;
                            FollowSkyLightLiveBiz followSkyLightLiveBiz4 = followSkyLightLiveBiz3;
                            C202396141f c202396141f = followSkyLightLiveBiz4.LIZ;
                            if (c202396141f != null && (anonymousClass1422 = c202396141f.LIZJ) != null) {
                                anonymousClass1422.LIZLLL(followSkyLightLiveBiz4, c202413141w);
                            }
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        FragmentActivity activity;
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 3) {
                IDetailFeedContext iDetailFeedContext = (IDetailFeedContext) aLambdaS263S0300000_40.l0;
                if (iDetailFeedContext != null) {
                    activity = iDetailFeedContext.getActivity();
                } else {
                    activity = null;
                }
                DmtToast.makeNeutralToast(activity, "目前无网络可用", 1).show();
                ((OfflineModeUIExt) aLambdaS263S0300000_40.l2).flagHasSHowAlert = false;
                ((C20188513sG) ((Lazy) aLambdaS263S0300000_40.l1).getValue()).d.setValue(-1);
                OfflineReportEvent.LJFF(5);
                OfflineModeCacheVideoManager.LIZ().LJIIIZ(true);
            } else if (num != null) {
                if (num.intValue() == 2) {
                    OfflineModeUIExt offlineModeUIExt = (OfflineModeUIExt) aLambdaS263S0300000_40.l2;
                    if (!offlineModeUIExt.flagHasSHowAlert) {
                        OfflineModeSettingDialog offlineModeSettingDialog = offlineModeUIExt.settingDialog;
                        if (offlineModeSettingDialog != null) {
                            offlineModeSettingDialog.flowChangeToPauseView();
                        }
                        OfflineModeSettingDialog offlineModeSettingDialog2 = ((OfflineModeUIExt) aLambdaS263S0300000_40.l2).settingDialog;
                        if (offlineModeSettingDialog2 != null) {
                            offlineModeSettingDialog2.showNotWifiAlert(true);
                        }
                        ((OfflineModeUIExt) aLambdaS263S0300000_40.l2).flagHasSHowAlert = true;
                        ((C20188513sG) ((Lazy) aLambdaS263S0300000_40.l1).getValue()).d.setValue(-1);
                        OfflineReportEvent.LJFF(4);
                    }
                } else if (num.intValue() == 4) {
                    ((OfflineModeUIExt) aLambdaS263S0300000_40.l2).flagHasSHowAlert = false;
                    OfflineModeCacheVideoManager.LIZ().LJIIJJI();
                    OfflineModeSettingDialog offlineModeSettingDialog3 = ((OfflineModeUIExt) aLambdaS263S0300000_40.l2).settingDialog;
                    if (offlineModeSettingDialog3 != null) {
                        offlineModeSettingDialog3.updateCacheButtonView();
                    }
                    OfflineReportEvent.LJI(5);
                    OfflineModeCacheVideoManager.LIZ().LJIIIZ(false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [X.0Ypy] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        ?? r7;
        String str;
        Map map;
        String str2;
        Set it = (Set) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map map2 = (Map) aLambdaS263S0300000_40.l2;
        Pair pair = (Pair) aLambdaS263S0300000_40.l0;
        C13GW c13gw = (C13GW) aLambdaS263S0300000_40.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(it, 10));
        for (Object obj2 : it) {
            String str3 = "empty desc";
            if (AdSearchPitayaReRankClientAB.LIZIZ().LIZLLL()) {
                if (map2.get(obj2) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PitayaRequestHandler: try get origin item: desc: ");
                    C890590Ypy c890590Ypy = (C890590Ypy) map2.get(obj2);
                    if (c890590Ypy != null && (str2 = c890590Ypy.LJI) != null) {
                        str3 = str2;
                    }
                    sb.append(str3);
                    StringBuilderCache.release(sb);
                    r7 = map2.get(obj2);
                } else if (pair != null && (map = (Map) pair.getSecond()) != null) {
                    r7 = (C890590Ypy) map.get(obj2);
                    if (r7 != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PitayaRequestHandler: async item desc: ");
                        String str4 = r7.LJI;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        sb2.append(str3);
                        StringBuilderCache.release(sb2);
                        Object obj3 = c13gw.LIZ;
                        ((C13H0) obj3).LJIILIIL = true;
                        ((C13H0) obj3).LJIILJJIL++;
                    }
                } else {
                    r7 = 0;
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PitayaRequestHandler: enableAsyncGetAd: false; desc: ");
                C890590Ypy c890590Ypy2 = (C890590Ypy) map2.get(obj2);
                if (c890590Ypy2 != null && (str = c890590Ypy2.LJI) != null) {
                    str3 = str;
                }
                sb3.append(str3);
                StringBuilderCache.release(sb3);
                r7 = map2.get(obj2);
            }
            arrayList.add(r7);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C939740aS9 c939740aS9;
        Room roomLIZJ;
        String idStr;
        List list = (List) obj;
        if (FollowSkyLightUnreadDotUnderTakeStyle.LIZIZ()) {
            ((C141I) aLambdaS263S0300000_40.l2).LIZJ.remove(C202393141c.LJFF);
        }
        Context context = ((C141I) aLambdaS263S0300000_40.l2).LIZIZ.LJ().LIZ;
        List<SecType> list2 = ((C141I) aLambdaS263S0300000_40.l2).LIZJ;
        List<C967480bAt> list3 = SkyLightHighValueUnreadDataUtil.LIZ;
        Intrinsics.checkNotNull(list);
        C141Z c141zLIZ = C202401141k.LIZ(context, list2, SkyLightHighValueUnreadDataUtil.LIZ(list), ((C141I) aLambdaS263S0300000_40.l2).LIZIZ);
        List<C141Y> listLIZ = c141zLIZ.LIZ();
        ((C141I) aLambdaS263S0300000_40.l2).LJ = false;
        if (listLIZ.isEmpty()) {
            ((C141H) aLambdaS263S0300000_40.l1).LIZIZ(((C141A) aLambdaS263S0300000_40.l0).LIZ);
        } else {
            ((C141H) aLambdaS263S0300000_40.l1).LJII(c141zLIZ, ((C141A) aLambdaS263S0300000_40.l0).LIZ);
        }
        ArrayList arrayList = new ArrayList();
        for (C141Y c141y : listLIZ) {
            if (c141y != null && (c939740aS9 = c141y.LIZIZ) != null && (roomLIZJ = c939740aS9.LIZJ()) != null && (idStr = roomLIZJ.getIdStr()) != null) {
                arrayList.add(idStr);
            }
        }
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        liveStateManagerV2LLLIILIL.LJIILLIIL(arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        C141B c141bLJIILIIL;
        Object[] respList = (Object[]) obj;
        Intrinsics.checkNotNullParameter(respList, "respList");
        C141I c141i = (C141I) aLambdaS263S0300000_40.l2;
        List list = (List) aLambdaS263S0300000_40.l0;
        C141A c141a = (C141A) aLambdaS263S0300000_40.l1;
        c141i.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : respList) {
            if (obj2 instanceof C141T) {
                linkedHashMap.put(((C141T) obj2).LIZ, obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C141R<Object> c141r = (C141R) it.next();
            SkyLightReq skyLightReqLJIILL = c141r.LJIILL();
            C141T c141t = (C141T) linkedHashMap.get(skyLightReqLJIILL);
            if (skyLightReqLJIILL != null && c141t != null && (c141bLJIILIIL = c141r.LJIILIIL(skyLightReqLJIILL, c141t.LIZIZ, c141a)) != null) {
                if (c141bLJIILIIL.LJ != null) {
                    arrayList.addAll(c141bLJIILIIL.LIZJ);
                } else if (c141bLJIILIIL != null) {
                }
                arrayList2.add(c141bLJIILIIL);
            }
            C141J.LIZ.getClass();
            if (C141J.LIZ() && c141r.LIZIZ() && c141r.hasMore()) {
                c141i.LIZIZ.LJFF(c141r);
                break;
            }
        }
        AnonymousClass1419.LIZ.getClass();
        AnonymousClass1419.LIZ(c141a, arrayList2, arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS263S0300000_40 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS263S0300000_40.invoke$9(kotlin.jvm.internal.ALambdaS263S0300000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        TemplateTagElementType templateTagElementType;
        List<LabelTextInfo> list;
        List<LabelImageInfo> list2;
        LabelImageInfo labelImageInfo;
        TemplateTagContainer container = (TemplateTagContainer) obj;
        Intrinsics.checkNotNullParameter(container, "$this$container");
        List actions = C14FX.LIZ((List) aLambdaS263S0300000_40.l0, ((LabelContainer) aLambdaS263S0300000_40.l1).eventId);
        container.getClass();
        Intrinsics.checkNotNullParameter(actions, "actions");
        Iterator it = ((ArrayList) actions).iterator();
        while (it.hasNext()) {
            C14FZ c14fz = (C14FZ) it.next();
            if (c14fz instanceof C20275514Fa) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS16S0200000_2(c14fz, container, 545));
            }
        }
        List<LabelElement> list3 = ((LabelContainer) aLambdaS263S0300000_40.l1).elements;
        if (list3 != null) {
            TemplateTagView templateTagView = (TemplateTagView) aLambdaS263S0300000_40.l2;
            List list4 = (List) aLambdaS263S0300000_40.l0;
            for (LabelElement labelElement : list3) {
                StringBuilder sb = new StringBuilder();
                C20275914Fe c20275914Fe = TemplateTagElementType.Companion;
                int i = labelElement.type;
                c20275914Fe.getClass();
                TemplateTagElementType[] templateTagElementTypeArrValues = TemplateTagElementType.values();
                int length = templateTagElementTypeArrValues.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        templateTagElementType = templateTagElementTypeArrValues[i2];
                        if (templateTagElementType.getValue() == i) {
                            break;
                        }
                        i2++;
                    } else {
                        templateTagElementType = TemplateTagElementType.TEXT;
                        break;
                    }
                }
                int i3 = C20275814Fd.LIZ[templateTagElementType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 == 4) {
                                ThreadUtilsKt.runOnMainThread(new ALambdaS314S0300000_40(container, (TemplateTagContainer) labelElement, (LabelElement) list4, (List<? extends C14FZ>) 8));
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            LabelMultiImagesInfo labelMultiImagesInfo = labelElement.multiImages;
                            if (labelMultiImagesInfo != null && (list2 = labelMultiImagesInfo.images) != null && (labelImageInfo = (LabelImageInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                ThreadUtilsKt.runOnMainThread(new ALambdaS159S0400000_40(container, (TemplateTagContainer) labelImageInfo, (LabelImageInfo) labelElement, (LabelElement) list4, (List<? extends C14FZ>) 7));
                            }
                        }
                    } else {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS314S0300000_40(container, (TemplateTagContainer) labelElement, (LabelElement) list4, (List<? extends C14FZ>) 7));
                        LabelMultiTextsInfo labelMultiTextsInfo = labelElement.multiTexts;
                        if (labelMultiTextsInfo != null && (list = labelMultiTextsInfo.texts) != null) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                sb.append(((LabelTextInfo) it2.next()).content);
                            }
                        }
                    }
                } else {
                    LabelTextInfo labelTextInfo = labelElement.text;
                    if (labelTextInfo != null) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS159S0400000_40(container, (TemplateTagContainer) labelTextInfo, (LabelTextInfo) labelElement, (LabelElement) list4, (List<? extends C14FZ>) 6));
                        sb.append(labelTextInfo.content);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(templateTagView.getDisplayContent());
                sb2.append((Object) sb);
                templateTagView.setDisplayContent(StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS263S0300000_40 aLambdaS263S0300000_40, Object obj) {
        int followingCount;
        int followerCount;
        int followingCount2;
        Throwable throwable = (Throwable) obj;
        ((C141I) aLambdaS263S0300000_40.l2).LJ = false;
        ((C141H) aLambdaS263S0300000_40.l1).LIZJ();
        FollowSkyLiveMonitor.Companion companion = FollowSkyLiveMonitor.LIZ;
        Intrinsics.checkNotNull(throwable);
        companion.monitorSkyFail(throwable);
        AnonymousClass1419 anonymousClass1419 = AnonymousClass1419.LIZ;
        C141A requestParams = (C141A) aLambdaS263S0300000_40.l0;
        anonymousClass1419.getClass();
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        SkylightRequestType skylightRequestType = requestParams.LIZJ;
        com.ss.android.ugc.aweme.profile.model.User curUser = AccountProxyService.userService().getCurUser();
        int followerCount2 = -1;
        if (curUser != null) {
            followingCount = curUser.getFollowingCount();
        } else {
            followingCount = -1;
        }
        com.ss.android.ugc.aweme.profile.model.User curUser2 = AccountProxyService.userService().getCurUser();
        if (curUser2 != null) {
            followerCount = curUser2.getFollowerCount();
        } else {
            followerCount = -1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_background", Boolean.valueOf(AnonymousClass1419.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("following_count", followingCount);
        eventMapBuilderNewBuilder.appendParam("request_type", skylightRequestType);
        eventMapBuilderNewBuilder.appendParam("is_process_error", Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        eventMapBuilderNewBuilder.appendParam("is_live_request_error", bool);
        eventMapBuilderNewBuilder.appendParam("is_often_watch_request_error", bool);
        eventMapBuilderNewBuilder.appendParam("follower_count", followerCount);
        eventMapBuilderNewBuilder.appendParam("following_and_follower_diff", followingCount - followerCount);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_skylight_monitor", mapBuilder, "com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightMonitor", "com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightMonitor", "monitorSkyLightProcessError", "(Lcom/ss/android/ugc/aweme/feed/presenter/FollowSkylightRequestModel;Ljava/lang/Throwable;)V", "0");
        Intrinsics.checkNotNull(mapBuilder);
        Iterator<Map.Entry<String, String>> it = mapBuilder.entrySet().iterator();
        String str = "";
        while (it.hasNext()) {
            str = str + ',' + it.next();
        }
        FollowSkyLightLogger.LIZ.getClass();
        SkylightRequestType skylightRequestType2 = requestParams.LIZJ;
        com.ss.android.ugc.aweme.profile.model.User curUser3 = AccountProxyService.userService().getCurUser();
        if (curUser3 != null) {
            followingCount2 = curUser3.getFollowingCount();
        } else {
            followingCount2 = -1;
        }
        com.ss.android.ugc.aweme.profile.model.User curUser4 = AccountProxyService.userService().getCurUser();
        if (curUser4 != null) {
            followerCount2 = curUser4.getFollowerCount();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("following_count=");
        sb.append(followingCount2);
        sb.append(", follower_count=");
        sb.append(followerCount2);
        sb.append("is_cold_start=");
        sb.append(AnonymousClass1417.LJJIIJZLJL);
        sb.append(", exception_message=");
        sb.append(throwable.getMessage());
        sb.append(", request_type=");
        sb.append(skylightRequestType2);
        sb.append(", feed_params=");
        sb.append(requestParams);
        sb.append(", ");
        CrashlyticsWrapper.log("follow_skylight_request_fail", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(Activity activity, Activity activity2, C14KG c14kg, Function2<? super C14KG, ? super AppendLaterListenDisplayInfo, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = c14kg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(Bundle bundle, Bundle bundle2, InterfaceC1146810fq8 interfaceC1146810fq8, Function3<? super Boolean, ? super String, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l0 = bundle;
        this.l2 = bundle2;
        this.l1 = interfaceC1146810fq8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(Function0 function0, Function0<Unit> function02, C14LT c14lt, LambdaObserver<Object> lambdaObserver) {
        super(1);
        this.$t = lambdaObserver;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c14lt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(Activity activity, C14KG c14kg, AppendLaterListenDisplayInfo appendLaterListenDisplayInfo, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = c14kg;
        this.l1 = appendLaterListenDisplayInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(C141R c141r, C141R<Object> c141r2, AnonymousClass1417 anonymousClass1417, C141A c141a) {
        super(1);
        this.$t = c141a;
        this.l0 = c141r;
        this.l2 = c141r2;
        this.l1 = anonymousClass1417;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(IDetailFeedContext iDetailFeedContext, IDetailFeedContext<OfflineFeedParam> iDetailFeedContext2, OfflineModeUIExt offlineModeUIExt, Lazy<C20188513sG> lazy) {
        super(1);
        this.$t = lazy;
        this.l0 = iDetailFeedContext;
        this.l2 = iDetailFeedContext2;
        this.l1 = offlineModeUIExt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS263S0300000_40(FriendPlayMovieBall.PadFriendPlayMovieDialogFragment padFriendPlayMovieDialogFragment, View view, C1837620xoL c1837620xoL, int i) {
        super(1);
        this.$t = i;
        this.l2 = padFriendPlayMovieDialogFragment;
        this.l0 = view;
        this.l1 = c1837620xoL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS263S0300000_40(Map map, Map<Integer, C890590Ypy> map2, Pair<? extends List<C890590Ypy>, ? extends Map<Integer, C890590Ypy>> pair, C13GW<C13H0> c13gw) {
        super(1);
        this.$t = c13gw;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = pair;
    }
}
