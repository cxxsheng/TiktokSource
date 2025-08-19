package com.ss.android.ugc.aweme.follow.service;

import X.AbstractC1399900mQL;
import X.AnonymousClass1415;
import X.C018D;
import X.C088500Eu;
import X.C0CUB;
import X.C0G81;
import X.C0XL3;
import X.C1021870cac;
import X.C1025120cfr;
import X.C1090570eNQ;
import X.C1115400f1T;
import X.C1233880i6Z;
import X.C1293830jfG;
import X.C140D;
import X.C140E;
import X.C140F;
import X.C140G;
import X.C140I;
import X.C140J;
import X.C140L;
import X.C140O;
import X.C140P;
import X.C140Q;
import X.C142P;
import X.C142S;
import X.C143X;
import X.C1533070pt8;
import X.C158Z;
import X.C19929112rW;
import X.C1B2O;
import X.C1BSL;
import X.C1BTA;
import X.C1BTI;
import X.C20137313k0;
import X.C20192613sv;
import X.C20199513u2;
import X.C20217513ww;
import X.C20218013x1;
import X.C20223013xp;
import X.C20223513xu;
import X.C20234513zg;
import X.C20236313zy;
import X.C202377140m;
import X.C2255108lm;
import X.C376701Rq;
import X.C469830INu;
import X.C782120UfP;
import X.C782130UfQ;
import X.C782140UfR;
import X.C788130Up6;
import X.C818150VwQ;
import X.C960100ayz;
import X.InterfaceC1021850caa;
import X.InterfaceC1023720cdb;
import X.InterfaceC20107513fC;
import X.InterfaceC20236113zw;
import X.InterfaceC205147159a;
import X.InterfaceC205148159b;
import X.InterfaceC927240a7z;
import X.InterfaceC927910a94;
import X.InterfaceC937550aOc;
import X.RunnableC1294210jfs;
import Y.AObjectS518S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.comment.model.CommentEmoji;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.FeedAvatarDecoupleFollowSettings;
import com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.feed.quick.module.FeedSpecialFollowActionModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.LeftSlideGuideManager;
import com.ss.android.ugc.aweme.feed.util.FollowFeedIndicatorReporter;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.follow.experiment.FollowFeedFakeRefresh;
import com.ss.android.ugc.aweme.follow.gson.FollowFeedCollectionTypeAdapterFactory;
import com.ss.android.ugc.aweme.follow.innerpush.FollowInnerPushHandler;
import com.ss.android.ugc.aweme.follow.preload.FeedFollowAsyncInflater;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedPreloadTask;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedRequestViewModel;
import com.ss.android.ugc.aweme.follow.preload.FollowFeedStatusViewInflate;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.redpoint.FollowNoticeApiManager;
import com.ss.android.ugc.aweme.follow.task.ClickLivePreviewTask;
import com.ss.android.ugc.aweme.follow.task.FollowRedPointTimedTask;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedAidCacheAdvanceCheckComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedAidPreloadPlayComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.MFFollowComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.MPFFollowComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.FollowRedPointComponentNew;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom.BottomFollowTabRedPointComponent;
import com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom.TopFollowTabRedPointComponent;
import com.ss.android.ugc.aweme.follow.util.FollowFeedActiveManager;
import com.ss.android.ugc.aweme.follow.util.FollowNoticeHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.IFollowFeedService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes36.dex */
public final class FollowFeedServiceImpl implements IFollowFeedService {
    public static volatile FollowFeedServiceImpl LIZIZ;
    public FeedFollowAsyncInflater LIZ;

    public static FollowFeedServiceImpl LJFF() {
        if (LIZIZ == null) {
            synchronized (FollowFeedServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FollowFeedServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIIIIZZ(int i) {
        return i == 38 || i == 39 || i == 40 || i == 41 || i == 152 || i == 153 || i == 154 || i == 155 || i == 491;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJIJIIJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Class<?> LIZIZ() {
        return C140O.class;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205148159b LJJIII() {
        return C142P.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205147159a LJJIL() {
        return C140J.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC927240a7z LJJJJLL() {
        return C20236313zy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC205147159a LJJLIIIIJ() {
        return C140J.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC1023720cdb LJJLIIIJILLIZJL() {
        return new InterfaceC1023720cdb() { // from class: X.140H
            @Override // X.InterfaceC1023720cdb
            public final C140O LIZIZ() {
                return new C140O();
            }

            @Override // X.InterfaceC1023720cdb
            public final boolean LIZ(Fragment fragment) {
                if (C1328330kYu.LIZIZ.LIZIZ(fragment) || (fragment instanceof C140O) || (fragment instanceof C20234513zg)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final C0XL3 LJJLIIIJLJLI() {
        return C1533070pt8.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC937550aOc LJJLIIJ() {
        return FollowFeedBehaviorRecorderImpl.a;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final LegoTask LJIILIIL() {
        return new FollowRedPointTimedTask();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final BaseComponentGroup<? extends ViewModel> LJJIIZ() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034m
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "MAFollowFeedComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new MAFollowFeedComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC20107513fC LJJJLL() {
        return new InterfaceC20107513fC() { // from class: X.03i9
            public WeakReference<VideoItemParams> LIZ;
            public double LIZIZ;
            public double LIZJ;
            public double LIZLLL;
            public final Set<String> LJ = new LinkedHashSet();

            @Override // X.InterfaceC20107513fC
            public final void onDestroy() {
                this.LIZ = null;
            }

            @Override // X.InterfaceC20107513fC
            public final void onPause() {
            }

            @Override // X.InterfaceC20107513fC
            public final void onPlayCompleted() {
                double d = this.LIZJ;
                if (d > 0.0d) {
                    this.LIZLLL = d;
                }
                this.LIZJ = 0.0d;
                double d2 = this.LIZLLL;
                if (0.0d < d2) {
                    this.LIZIZ += d2;
                }
            }

            @Override // X.InterfaceC20107513fC
            public final void LIZ(VideoItemParams videoItemParams) {
                if (!(videoItemParams instanceof VideoItemParams)) {
                    return;
                }
                this.LIZLLL = 0.0d;
                this.LIZ = new WeakReference<>(videoItemParams);
                double d = this.LIZJ;
                if (d > 0.0d) {
                    this.LIZIZ += d;
                    this.LIZJ = 0.0d;
                }
            }

            @Override // X.InterfaceC20107513fC
            public final void LIZIZ(Aweme aweme, float f) {
                int duration;
                Video video;
                boolean z;
                String aid;
                VideoItemParams videoItemParams;
                C1025120cfr c1025120cfr;
                String aid2;
                String aid3;
                int duration2;
                Music music;
                if (C21629519e6.LJJJIL(aweme)) {
                    if (aweme != null && (music = aweme.getMusic()) != null) {
                        duration2 = music.getDuration();
                    } else {
                        duration2 = 0;
                    }
                    duration = duration2 * 1000;
                } else if (aweme != null && (video = aweme.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                double d = (duration * (f / 100)) / 1000.0d;
                this.LIZJ = d;
                if (d > 5.0d) {
                    Set<String> set = this.LJ;
                    if (aweme == null || (aid3 = aweme.getAid()) == null) {
                        aid3 = "";
                    }
                    set.add(aid3);
                }
                double d2 = this.LIZIZ + this.LIZJ;
                if ((this.LJ.size() > 4 && d2 > 86.0d) || (this.LJ.size() > 2 && d2 > 300.0d)) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playTime=");
                sb.append(d2);
                sb.append(" hasWatchedNum=");
                sb.append(this.LJ.size());
                sb.append(" needShowGuideComponent=");
                sb.append(z);
                CrashlyticsWrapper.log("follow.component.guide", StringBuilderCache.release(sb));
                if (z) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    WeakReference<VideoItemParams> weakReference = this.LIZ;
                    if (weakReference != null && (videoItemParams = weakReference.get()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.isAdded()) {
                        QLiveData<String> qLiveData = ((FeedItemFragmentVM) ViewModelProviders.of(videoItemParams.feedItemFragment).get(FeedItemFragmentVM.class)).o3;
                        Aweme awemeLJJJJI = videoItemParams.LJJJJI();
                        if (awemeLJJJJI != null && (aid2 = awemeLJJJJI.getAid()) != null) {
                            aid = aid2;
                        }
                        if (!Intrinsics.areEqual(qLiveData.getValue(), aid)) {
                            qLiveData.setValue(aid);
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZ() {
        C158Z.LIZIZ.LJJIJIIJIL(new FollowNoticeHandler());
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZLLL() {
        FeedFollowAsyncInflater feedFollowAsyncInflaterLJI = LJI();
        if (feedFollowAsyncInflaterLJI != null) {
            feedFollowAsyncInflaterLJI.LJFF();
        }
        this.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final QUIModule LJJ() {
        if (C1115400f1T.LIZIZ()) {
            return new FeedSpecialFollowActionModule();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final QIPresenter LJJII() {
        if (FeedAvatarDecoupleFollowSettings.LIZ()) {
            return new C818150VwQ() { // from class: X.0t2y
                public C1025120cfr a;
                public final C14AI b = new InterfaceC21603719Zw() { // from class: X.14AI
                    @Override // X.InterfaceC21603719Zw
                    public boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, Aweme aweme) {
                        return false;
                    }

                    @Override // X.InterfaceC21603719Zw
                    public boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i) {
                        return false;
                    }

                    @Override // X.InterfaceC21603719Zw
                    public void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme) {
                    }

                    @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
                    public Map<String, Integer> providePriorityInfo() {
                        return new LinkedHashMap();
                    }

                    @Override // X.InterfaceC21603719Zw, X.InterfaceC547400LSd
                    public Map<String, String> providePrioritySceneInfo() {
                        return new LinkedHashMap();
                    }

                    @Override // X.InterfaceC21603719Zw
                    public void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme) {
                        FeedParam feedParamLJJ;
                        if (aweme != null) {
                            User userLJ = C21618419cJ.LJ(aweme, this.LIZ.videoItemParams.LJJ());
                            if ((userLJ == null && (userLJ = aweme.getAuthor()) == null) || (feedParamLJJ = this.LIZ.videoItemParams.LJJ()) == null || feedParamLJJ.getSpecialFollowStatus() == null || !Intrinsics.areEqual(userLJ.getUid(), feedParamLJJ.getUid())) {
                                return;
                            }
                            Integer specialFollowStatus = feedParamLJJ.getSpecialFollowStatus();
                            Intrinsics.checkNotNullExpressionValue(specialFollowStatus, "getSpecialFollowStatus(...)");
                            userLJ.setSpecialFollowStatus(specialFollowStatus.intValue());
                        }
                    }

                    @Override // X.InterfaceC21603719Zw
                    public void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String enterMethod) {
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
                    @Override // X.InterfaceC21603719Zw
                    public void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view) {
                        Fragment fragment;
                        Intrinsics.checkNotNullParameter(view, "view");
                        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            CallResult callResult = callScope.getCallResult();
                            if ((qModel instanceof VideoItemParams) && (fragment = ((VideoItemParams) qModel).fragment) != null) {
                                iPushApiCreateIPushApibyMonsterPlugin.registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW, new C15DJ(fragment));
                            }
                            callResult.value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                    }
                };

                @Override // X.C818150VwQ
                public final void unBindSafe() {
                    super.unBindSafe();
                    C1025120cfr c1025120cfr = this.a;
                    if (c1025120cfr != null) {
                        C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC21603719Zw.class, this.b);
                    }
                }

                @Override // X.C818150VwQ
                public final void onBindSafe(QModel qModel) {
                    C1025120cfr c1025120cfr;
                    super.onBindSafe(qModel);
                    VideoItemParams videoItemParams = this.videoItemParams;
                    if (videoItemParams != null) {
                        c1025120cfr = videoItemParams.feedItemFragment;
                    } else {
                        c1025120cfr = null;
                    }
                    this.a = c1025120cfr;
                    if (c1025120cfr != null) {
                        C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC21603719Zw.class, this.b);
                    }
                }
            };
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIIJ() {
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).registerInnerPushHandler(new FollowInnerPushHandler());
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJI() {
        System.currentTimeMillis();
        AppMonitor.INSTANCE.getLastTimeEnterBackground();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJIL() {
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).unregisterInnerPushHandler(new FollowInnerPushHandler());
    }

    public static IFollowFeedService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowFeedService.class, false);
        if (serviceFromMap != null) {
            return (IFollowFeedService) serviceFromMap;
        }
        return LJFF();
    }

    public final FeedFollowAsyncInflater LJI() {
        FeedFollowAsyncInflater feedFollowAsyncInflater;
        if (this.LIZ == null) {
            AhaUtil.Companion.activity().getClass();
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                feedFollowAsyncInflater = null;
            } else {
                feedFollowAsyncInflater = new FeedFollowAsyncInflater(mainActivity);
            }
            this.LIZ = feedFollowAsyncInflater;
        }
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final int LJIIJ() {
        PortraitCenterService.LJIIJ.getClass();
        return C19929112rW.LIZ().getPortraitAsInt("enter_homepage_follow_label", -1);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIILLIIL() {
        LeftSlideGuideManager.LIZIZ.getClass();
        if (!AbstractC1399900mQL.LJIILIIL && !AbstractC1399900mQL.LJIILJJIL && !AbstractC1399900mQL.LJIILL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIL() {
        C20199513u2 c20199513u2Zi0;
        C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
        if (iMPFPageAbility != null) {
            c20199513u2Zi0 = iMPFPageAbility.zi0("homepage_follow");
        } else {
            c20199513u2Zi0 = null;
        }
        return c20199513u2Zi0 instanceof C1BTI;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final InterfaceC1021850caa LJJI() {
        if (C1BTA.LIZIZ.LJIJJLI("homepage_follow") == "homepage_home") {
            return new InterfaceC1021850caa() { // from class: X.0caW
                @Override // X.InterfaceC1021850caa
                public final boolean C7() {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    return C1021840caZ.LJFF(FollowNoticeType.LIVE.getComponentId());
                }

                @Override // X.InterfaceC1021850caa
                public final boolean b9() {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    return C1021840caZ.LJFF(FollowNoticeType.OFTEN_WATCH.getComponentId());
                }

                @Override // X.InterfaceC1021850caa
                public final boolean Fd() {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility == null || topTabAbility.getBadgeStyle("homepage_follow") == 0) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1021850caa
                public final void LLIIIJ() {
                    InterfaceC1021880cad interfaceC1021880cad;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.LLIIIJ();
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final int LLIZLLLIL() {
                    InterfaceC1021860cab interfaceC1021860cab;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (interfaceC1021860cab = (InterfaceC1021860cab) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        return interfaceC1021860cab.LLIZLLLIL();
                    }
                    return 0;
                }

                @Override // X.InterfaceC1021850caa
                public final void N81() {
                    InterfaceC1021880cad interfaceC1021880cad;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.LLIIIL();
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final boolean eg() {
                    String strYE;
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        strYE = mPFHomeTabBubbleAbility.yE();
                    } else {
                        strYE = null;
                    }
                    return Intrinsics.areEqual(strYE, "homepage_follow");
                }

                @Override // X.InterfaceC1021850caa
                public final boolean ij() {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility == null || topTabAbility.getBadgeStyle("homepage_follow") != 1) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1021850caa
                public final void jj() {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("checkShowing", true);
                    bundle.putString("route_cid", "FollowTabDelegate_click_bubble");
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        topTabAbility.switchToTab("homepage_follow", bundle);
                    }
                    EventBusWrapper.post(new C1021890cae());
                }

                @Override // X.InterfaceC1021850caa
                public final void A0(boolean z) {
                    InterfaceC1021880cad interfaceC1021880cad;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) topTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.A0(false);
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final boolean th(String componentId) {
                    int badgeStyle;
                    String componentId2;
                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        badgeStyle = topTabAbility.getBadgeStyle("homepage_follow");
                    } else {
                        badgeStyle = 0;
                    }
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        componentId2 = topTabAbility2.getComponentId("homepage_follow");
                    } else {
                        componentId2 = null;
                    }
                    if (badgeStyle == 0 || !TextUtils.equals(componentId, componentId2)) {
                        return false;
                    }
                    return true;
                }
            };
        }
        if (AnonymousClass1415.LIZ()) {
            return new InterfaceC1021850caa() { // from class: X.0caX
                @Override // X.InterfaceC1021850caa
                public final boolean C7() {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    return C1021840caZ.LJFF(FollowNoticeType.LIVE.getComponentId());
                }

                @Override // X.InterfaceC1021850caa
                public final boolean b9() {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    return C1021840caZ.LJFF(FollowNoticeType.OFTEN_WATCH.getComponentId());
                }

                @Override // X.InterfaceC1021850caa
                public final boolean Fd() {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility == null || bottomTabAbility.getBadgeStyle("homepage_follow") == 0) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1021850caa
                public final void LLIIIJ() {
                    InterfaceC1021880cad interfaceC1021880cad;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) bottomTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.LLIIIJ();
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final int LLIZLLLIL() {
                    InterfaceC1021860cab interfaceC1021860cab;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (interfaceC1021860cab = (InterfaceC1021860cab) bottomTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        return interfaceC1021860cab.LLIZLLLIL();
                    }
                    return 0;
                }

                @Override // X.InterfaceC1021850caa
                public final void N81() {
                    InterfaceC1021880cad interfaceC1021880cad;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) bottomTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.LLIIIL();
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final boolean eg() {
                    String strYE;
                    C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                    if (mPFHomeTabBubbleAbility != null) {
                        strYE = mPFHomeTabBubbleAbility.yE();
                    } else {
                        strYE = null;
                    }
                    return Intrinsics.areEqual(strYE, "homepage_follow");
                }

                @Override // X.InterfaceC1021850caa
                public final boolean ij() {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility == null || bottomTabAbility.getBadgeStyle("homepage_follow") != 1) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1021850caa
                public final void jj() {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("checkShowing", true);
                    bundle.putString("route_cid", "FollowTabDelegate_click_bubble");
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        bottomTabAbility.switchToTab("homepage_follow", bundle);
                    }
                    EventBusWrapper.post(new C1021890cae());
                }

                @Override // X.InterfaceC1021850caa
                public final void A0(boolean z) {
                    InterfaceC1021880cad interfaceC1021880cad;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null && (interfaceC1021880cad = (InterfaceC1021880cad) bottomTabAbility.getTabAbility(InterfaceC1021860cab.class)) != null) {
                        interfaceC1021880cad.A0(false);
                    }
                }

                @Override // X.InterfaceC1021850caa
                public final boolean th(String componentId) {
                    int badgeStyle;
                    String componentId2;
                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        badgeStyle = bottomTabAbility.getBadgeStyle("homepage_follow");
                    } else {
                        badgeStyle = 0;
                    }
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        componentId2 = bottomTabAbility2.getComponentId("homepage_follow", 1);
                    } else {
                        componentId2 = null;
                    }
                    if (badgeStyle == 0 || !TextUtils.equals(componentId, componentId2)) {
                        return false;
                    }
                    return true;
                }
            };
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIIL() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof IMainActivity) && (currentActivity instanceof FragmentActivity)) {
            C788130Up6.LIZ.getClass();
            InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, (LifecycleOwner) currentActivity);
            if (interfaceC20236113zw != null) {
                return interfaceC20236113zw.x5(currentActivity);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<BaseComponent<ViewModel>> LJJIJIL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MPFFollowComponent());
        if (C1021870cac.LIZ) {
            C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
            if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
                arrayList.add(new BottomFollowTabRedPointComponent());
            }
            if (C202377140m.LJI) {
                arrayList.add(new MAFollowFeedAidCacheAdvanceCheckComponent());
            }
            if (C202377140m.LJII) {
                arrayList.add(new MAFollowFeedAidPreloadPlayComponent());
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJI() {
        ComponentActivity componentActivity;
        AhaUtil.Companion.activity().getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            componentActivity = (ComponentActivity) mainActivity;
        } else {
            componentActivity = null;
        }
        if (componentActivity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC20236113zw interfaceC20236113zw = (InterfaceC20236113zw) C788130Up6.LJFF(InterfaceC20236113zw.class, componentActivity);
        if (interfaceC20236113zw == null) {
            return false;
        }
        return interfaceC20236113zw.x5(componentActivity);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<C1090570eNQ> LJJJJJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C1090570eNQ(R.drawable.__res_0x7f081ff0, R.string.__res_0x7f113174, 0), new C1090570eNQ(R.drawable.__res_0x7f081511, R.string.__res_0x7f113173, 1), new C1090570eNQ(R.drawable.__res_0x7f081ff1, R.string.__res_0x7f113175, 2));
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<LegoComponent> LJJJJZ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new FollowFeedPreloadTask(LJI(), new AObjectS518S0100000_40(this, 0)), new FollowFeedStatusViewInflate());
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<C1090570eNQ> LJJJLIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C1090570eNQ(R.drawable.__res_0x7f081ff0, R.string.__res_0x7f113174, 0), new C1090570eNQ(R.drawable.__res_0x7f081511, R.string.__res_0x7f113173, 1), new C1090570eNQ(R.drawable.__res_0x7f081ff1, R.string.__res_0x7f1131bb, 3));
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<CommentEmoji> LJJJZ() {
        C140G[] c140gArr;
        C140L.LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C140F.LIZ.getClass();
        try {
            c140gArr = (C140G[]) SettingsManager.getInstance().getValueSafely("follow_feed_quick_comment_emoji_list", C140G[].class, C140F.LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.set1.fol69", "gawrep2emcon", "java/lang/Exception", ProfileManager.VERSION);
            c140gArr = null;
        }
        if (c140gArr == null) {
            C140F.LIZ.getClass();
            c140gArr = C140F.LIZIZ;
        }
        for (C140G c140g : c140gArr) {
            Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(applicationContext, c140g.LIZIZ());
            if (realDrawable != null) {
                CommentEmoji commentEmoji = new CommentEmoji();
                commentEmoji.LJI(realDrawable);
                commentEmoji.LJII(c140g.LIZIZ());
                commentEmoji.LJFF(c140g.LIZ());
                arrayList.add(commentEmoji);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<BaseComponent<ViewModel>> LJJLIIIJLLLLLLLZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MFFollowComponent());
        C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
        if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB)) {
            if (C1021870cac.LIZ) {
                arrayList.add(new TopFollowTabRedPointComponent());
            } else {
                arrayList.add(new FollowRedPointComponentNew());
            }
        }
        if (!C1021870cac.LIZ) {
            if (C202377140m.LJI) {
                arrayList.add(new MAFollowFeedAidCacheAdvanceCheckComponent());
            }
            if (C202377140m.LJII) {
                arrayList.add(new MAFollowFeedAidPreloadPlayComponent());
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final int LJIJI() {
        Long l;
        int timeInMillis;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) FollowFeedActiveManager.LIZIZ.getValue();
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            boolean z = false;
            while (it.hasNext()) {
                Long l2 = (Long) it.next();
                Intrinsics.checkNotNull(l2);
                long jLongValue = l2.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - jLongValue <= 0) {
                    timeInMillis = 0;
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(new Date(jLongValue));
                    calendar.set(11, 0);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTime(new Date(jCurrentTimeMillis));
                    calendar2.set(11, 0);
                    calendar2.set(12, 0);
                    calendar2.set(13, 0);
                    calendar2.set(14, 0);
                    timeInMillis = (int) ((calendar2.getTimeInMillis() - calendar.getTimeInMillis()) / 86400000);
                }
                if (timeInMillis <= C088500Eu.LIZ) {
                    break;
                }
                copyOnWriteArrayList.remove(l2);
                z = true;
            }
            if (z) {
                FollowFeedActiveManager.LIZ(copyOnWriteArrayList);
            }
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) FollowFeedActiveManager.LIZIZ.getValue();
        if (copyOnWriteArrayList2 == null) {
            return 0;
        }
        if (copyOnWriteArrayList2.isEmpty()) {
            l = 0L;
        } else {
            l = (Long) copyOnWriteArrayList2.get(CollectionsKt__CollectionsKt.getLastIndex(copyOnWriteArrayList2));
        }
        Intrinsics.checkNotNull(l);
        if (DateUtils.isSameDay(l.longValue())) {
            return copyOnWriteArrayList2.size() - 1;
        }
        return copyOnWriteArrayList2.size();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LIZJ(GsonBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.registerTypeAdapterFactory(new FollowFeedCollectionTypeAdapterFactory());
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final C960100ayz LJIIJJI(String str) {
        return C0CUB.LIZ.get(str);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIIZILJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20223013xp.LIZ(activity).c = 3;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final LiveData<Pair<Boolean, Boolean>> LJJIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C2255108lm.LIZ(activity).c;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJIJJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Boolean value = C2255108lm.LIZ(activity).b.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final IPlayerManager LJJIJL(String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        p pVarLIZJ = q.a.LIZ.LIZJ(shareId);
        if (pVarLIZJ != null) {
            return pVarLIZJ.LJI;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJJZI(Fragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        InterfaceC927910a94 interfaceC927910a94 = (InterfaceC927910a94) C788130Up6.LJFF(InterfaceC927910a94.class, lifecycleOwner);
        if (interfaceC927910a94 != null) {
            interfaceC927910a94.Zh0();
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Boolean LJJLIIIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C20223013xp.LIZ(activity).b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final List<Aweme> LJJLIIIJJI(List<? extends FollowFeed> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<Aweme> listLIZ = C1293830jfG.LIZ(list);
        if (listLIZ == null) {
            return new ArrayList();
        }
        return listLIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIJJLI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            return;
        }
        C782120UfP c782120UfP = C782130UfQ.b;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c782120UfP.getClass();
        C782120UfP.LIZ(fragmentActivityRequireActivity).a = null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Long LJJIIZI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Lazy lazy = FollowFeedIndicatorReporter.LIZ;
        HashMap map = (HashMap) FollowFeedIndicatorReporter.LIZ.getValue();
        if (!TextUtils.isEmpty(aid) && map.containsKey(aid)) {
            return (Long) map.get(aid);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final Boolean LJJIJIIJI(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Lazy lazy = FollowFeedIndicatorReporter.LIZ;
        HashMap map = (HashMap) FollowFeedIndicatorReporter.LIZIZ.getValue();
        if (!TextUtils.isEmpty(aid) && map.containsKey(aid)) {
            return (Boolean) map.get(aid);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final String LJJIJLIJ(C1025120cfr fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            return null;
        }
        C782120UfP c782120UfP = C782130UfQ.b;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c782120UfP.getClass();
        return C782120UfP.LIZ(fragmentActivityRequireActivity).a;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJIZ(Context context) {
        if (!(context instanceof Activity)) {
            return null;
        }
        boolean zLIZIZ = C143X.LIZIZ(R.layout.__res_0x7f0d0888);
        if (zLIZIZ) {
            C1233880i6Z.LIZ("holder_view_from", "nita_cache");
        }
        View viewLIZ = C143X.LIZ((Activity) context, R.layout.__res_0x7f0d0888);
        if (!zLIZIZ && viewLIZ != null) {
            C1233880i6Z.LIZ("holder_view_from", "nita");
        }
        return viewLIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJ(FragmentActivity activity) {
        FollowFeedRequestViewModel followFeedRequestViewModel = (FollowFeedRequestViewModel) ViewModelProviders.of(activity).get(FollowFeedRequestViewModel.class);
        followFeedRequestViewModel.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (followFeedRequestViewModel.b && AccountProxyService.userService().isLogin()) {
            followFeedRequestViewModel.b = false;
            followFeedRequestViewModel.Zk1(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJ(Fragment fragment) {
        Boolean boolLS0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(fragment instanceof C20234513zg)) {
            if (fragment instanceof C140O) {
                C140P c140p = (C140P) ((C140O) fragment).l.LIZIZ(C140P.class);
                if (c140p != null && (boolLS0 = c140p.LS0()) != null) {
                    return boolLS0.booleanValue();
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJLIIIJL(int i) {
        FeedFollowAsyncInflater feedFollowAsyncInflaterLJI = LJI();
        if (feedFollowAsyncInflaterLJI != null && feedFollowAsyncInflaterLJI.hasView(i)) {
            View viewLIZ = feedFollowAsyncInflaterLJI.LIZ(i);
            if (viewLIZ != null && i == R.layout.__res_0x7f0d0888) {
                C1233880i6Z.LIZ("holder_view_from", "follow_service");
            }
            return viewLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJLIL(Aweme aweme) {
        Aweme aweme2;
        String aid;
        if (aweme != null && aweme.getAid() != null && C20218013x1.LIZ && (aweme2 = C20218013x1.LIZJ) != null && (aid = aweme2.getAid()) != null && LJIIL() && TextUtils.equals(aid, aweme.getAid())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIIJZLJL(String aid) {
        if (aid != null && aid.length() != 0) {
            LruCache<String, Integer> lruCache = C469830INu.LIZ;
            Intrinsics.checkNotNullParameter(aid, "aid");
            LruCache<String, Integer> lruCache2 = C469830INu.LIZ;
            Integer num = lruCache2.get(aid);
            if (num != null && num.intValue() == 1) {
                return;
            }
            lruCache2.put(aid, 1);
            if (C018D.LIZ) {
                FollowColdStartOptManager.LIZ.getClass();
                ThreadPoolHelper.getIOExecutor().submit(new RunnableC1294210jfs(false, aid));
            }
            Lazy lazy = FollowFeedFakeRefresh.LIZ;
            C20217513ww.LIZ.getClass();
            if (aid.length() == 0) {
                return;
            }
            C20217513ww.LJFF.add(aid);
            if (!FollowFeedFakeRefresh.LIZ()) {
                return;
            }
            LinkedHashMap<String, String> linkedHashMap = C20217513ww.LIZJ;
            if (!linkedHashMap.containsKey(aid)) {
                return;
            }
            linkedHashMap.remove(aid);
            if (!(!linkedHashMap.isEmpty())) {
                return;
            }
            C20217513ww.LIZIZ.storeString("persist_cache", linkedHashMap.values().toString());
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIILL(Activity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            Intent intent = activity.getIntent();
            try {
                C20192613sv c20192613svLIZ = C782140UfR.LIZ((FragmentActivity) activity);
                C20223513xu c20223513xu = new C20223513xu();
                c20223513xu.LIZ = intent.getStringExtra("top_user_ids");
                c20223513xu.LIZIZ = intent.getStringExtra("enter_from");
                c20223513xu.LIZJ = intent.getStringExtra("enter_method");
                boolean z2 = false;
                if (intent.getIntExtra("fold_skylight", 0) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c20223513xu.LIZLLL = z;
                c20223513xu.LJ = intent.getStringExtra("gid");
                c20223513xu.LJII = intent.getStringExtra("extra_info");
                String stringExtra = intent.getStringExtra("push_from");
                c20223513xu.LJFF = stringExtra;
                if (Intrinsics.areEqual(stringExtra, "outside_push") || Intrinsics.areEqual(stringExtra, "inner_push") || Intrinsics.areEqual(stringExtra, "widget")) {
                    z2 = true;
                }
                c20223513xu.LJI = z2;
                c20192613svLIZ.getClass();
                c20192613svLIZ.c = c20223513xu;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.se.fol34", "pafolfepusp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJJJLI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getAwemeType() != 13 && aweme.getAwemeType() != 0 && !i.LIZ(aweme) && aweme.getAwemeType() != 52 && aweme.getAwemeType() != 51 && aweme.getAwemeType() != 54 && aweme.getAwemeType() != 53 && aweme.getAwemeType() != 61 && aweme.getAwemeType() != 109 && aweme.getAwemeType() != 55 && aweme.getAwemeType() != 56 && aweme.getAwemeType() != 62 && aweme.getAwemeType() != 66 && aweme.getAwemeType() != 67 && aweme.getAwemeType() != 110 && aweme.getAwemeType() != 135) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final boolean LJJLI(String str) {
        boolean z;
        Keva keva = C140I.LIZ;
        if (str == null) {
            return false;
        }
        Keva keva2 = C140I.LIZ;
        if (!DateUtils.isSameDay(keva2.getLong("last_show_time", 0L))) {
            keva2.storeStringSet("today_shown_uid_count", new LinkedHashSet());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shown_uid__");
        sb.append(str);
        if (jCurrentTimeMillis - keva2.getLong(StringBuilderCache.release(sb), 0L) < 2592000000L) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("shown_count_of_uid__");
        sb2.append(str);
        keva2.storeLong(StringBuilderCache.release(sb2), 0L);
        if (str.length() == 0 || keva2.getStringSet("guide_ignored_uids", new LinkedHashSet()).contains(str)) {
            return false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shown_uid__");
        sb3.append(str);
        long j = keva2.getLong(StringBuilderCache.release(sb3), 0L);
        Set<String> stringSet = keva2.getStringSet("today_shown_uid_count", new LinkedHashSet());
        if (!stringSet.contains(str) && stringSet.size() >= 3) {
            return false;
        }
        if (DateUtils.isSameDay(j)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("shown_count_of_uid__");
            sb4.append(str);
            if (keva2.getInt(StringBuilderCache.release(sb4), 0) >= 3) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJLZIJ(int i, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C20223013xp.LIZ(activity).c = i;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJL(IPlayerManager iPlayerManager, String shareId) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        p pVarLIZJ = q.a.LIZ.LIZJ(shareId);
        if (pVarLIZJ != null) {
            pVarLIZJ.LJI = iPlayerManager;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [V, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIILJJIL(Aweme aweme, String eventType) {
        String aid;
        if (C20137313k0.LIZIZ) {
            if (!Intrinsics.areEqual(eventType, "homepage_follow")) {
                FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = FollowFeedGlobalUnwatchStateMachine.b;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                followFeedGlobalUnwatchStateMachine.getClass();
                if (aid != null && aid.length() != 0 && eventType.length() != 0) {
                    C140D<C0G81<String>, Object> c140d = FollowFeedGlobalUnwatchStateMachine.d;
                    C0G81 c0g81 = new C0G81(aid, eventType);
                    ?? r1 = FollowFeedGlobalUnwatchStateMachine.c;
                    C140E<K, V> c140e = (C140E) ((ConcurrentHashMap) c140d.LIZIZ).get(c0g81);
                    if (c140e == 0) {
                        C140E<K, V> c140e2 = new C140E<>(c0g81, r1);
                        ((ConcurrentHashMap) c140d.LIZIZ).put(c0g81, c140e2);
                        C140E c140e3 = c140d.LIZJ;
                        c140e2.LIZJ = c140e3;
                        c140e2.LIZLLL = c140e3.LIZLLL;
                        c140e3.LIZLLL.LIZJ = c140e2;
                        c140e3.LIZLLL = c140e2;
                        if (((ConcurrentHashMap) c140d.LIZIZ).size() > c140d.LIZ) {
                            C140E<C0G81<String>, Object> c140e4 = c140d.LIZLLL.LIZJ;
                            ((ConcurrentHashMap) c140d.LIZIZ).remove(c140e4.LIZ);
                            C140E c140e5 = c140e4.LIZJ;
                            c140e5.LIZLLL = c140e4.LIZLLL;
                            c140e4.LIZLLL.LIZJ = c140e5;
                        }
                    } else {
                        c140e.LIZIZ = r1;
                        C140E<K, V> c140e6 = c140e.LIZJ;
                        c140e6.LIZLLL = c140e.LIZLLL;
                        c140e.LIZLLL.LIZJ = c140e6;
                        C140E c140e7 = c140d.LIZJ;
                        c140e.LIZJ = c140e7;
                        c140e.LIZLLL = c140e7.LIZLLL;
                        c140e7.LIZLLL.LIZJ = c140e;
                        c140e7.LIZLLL = c140e;
                    }
                }
            }
            FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine2 = FollowFeedGlobalUnwatchStateMachine.b;
            IUnwatchStateMachine.WatchedScene.Companion.getClass();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Map<String, IUnwatchStateMachine.WatchedScene> map = IUnwatchStateMachine.WatchedScene.map;
            IUnwatchStateMachine.WatchedScene watchedScene = (IUnwatchStateMachine.WatchedScene) MapsKt__MapsKt.getValue(map, eventType);
            watchedScene.setTag(eventType);
            followFeedGlobalUnwatchStateMachine2.onPlayEvent(watchedScene, aweme);
            C140Q c140q = C140Q.b;
            IUnwatchStateMachine.WatchedScene watchedScene2 = (IUnwatchStateMachine.WatchedScene) MapsKt__MapsKt.getValue(map, eventType);
            watchedScene2.setTag(eventType);
            c140q.onPlayEvent(watchedScene2, aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void pullUnReadSocialCount(IBDNetworkTagContextProvider iBDNetworkTagContextProvider, boolean z, int i) {
        FollowNoticeApiManager.a.LIZ(iBDNetworkTagContextProvider, z, i);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJIFFI(Aweme aweme, String eventType, Function2 addFunForEach) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(addFunForEach, "addFunForEach");
        StringsKt__StringsJVMKt.equals("homepage_follow", eventType, true);
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final View LJJLIIIJJIZ(int i, ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            FeedFollowAsyncInflater feedFollowAsyncInflaterLJI = LJI();
            if (feedFollowAsyncInflaterLJI != null) {
                return feedFollowAsyncInflaterLJI.LIZ(i);
            }
            return null;
        }
        FeedFollowAsyncInflater feedFollowAsyncInflaterLJI2 = LJI();
        if (feedFollowAsyncInflaterLJI2 != null) {
            return feedFollowAsyncInflaterLJI2.getView(i, viewGroup, z);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJIJ(Fragment fragment, String enterFrom, boolean z) {
        long j;
        C1B2O c1b2o;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z && Intrinsics.areEqual(enterFrom, "homepage_follow") && Intrinsics.areEqual(C142S.LIZ, "live") && !C142S.LJFF) {
            Lego.Transaction transaction = Lego.INSTANCE.transaction();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if ((fragment instanceof C1B2O) && (c1b2o = (C1B2O) fragment) != null) {
                j = c1b2o.c;
            } else {
                j = 0;
            }
            transaction.add((LegoTask) new ClickLivePreviewTask(Long.valueOf(jCurrentTimeMillis - j)));
            transaction.commit();
            C142S.LJFF = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0030, code lost:
    
        continue;
     */
    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C775940UPd LJJJJIZL(androidx.fragment.app.FragmentActivity r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, java.lang.String r12) {
        /*
            r9 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0UDg r0 = X.C772850UDg.LIZ
            r0.getClass()
            X.0UPd r3 = new X.0UPd
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r12, r0)
            r2 = 0
            r5 = 1
            if (r0 == 0) goto L95
            boolean r0 = X.C10W6.LJIIL(r11)
            if (r0 != 0) goto L95
            if (r11 == 0) goto L95
            X.13sv r0 = X.C782140UfR.LIZ(r10)
            java.util.List<? extends com.ss.android.ugc.aweme.follow.presenter.FollowFeed> r0 = r0.e
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.util.Iterator r8 = r0.iterator()
        L30:
            boolean r0 = r8.hasNext()
            r4 = 0
            if (r0 == 0) goto L7e
            java.lang.Object r7 = r8.next()
            r1 = r7
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r1 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto La1
            boolean r0 = r0.isStory()
            if (r0 != r5) goto La1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
            if (r0 == 0) goto L30
            java.util.List r0 = r0.getStoryIdList()
            if (r0 == 0) goto L30
            java.util.Iterator r6 = r0.iterator()
        L60:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r4 = r6.next()
            r0 = r4
            com.ss.android.ugc.aweme.feed.model.StoryIdStruct r0 = (com.ss.android.ugc.aweme.feed.model.StoryIdStruct) r0
            java.lang.String r1 = r0.getStoryId()
            java.lang.String r0 = r11.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            if (r4 == 0) goto L30
        L7d:
            r4 = r7
        L7e:
            com.ss.android.ugc.aweme.follow.presenter.FollowFeed r4 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeed) r4
            if (r4 == 0) goto L95
            boolean r0 = r4.isRecommendInterestedItem()
            if (r0 != r5) goto L95
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10s8 r0 = r0.feedService()
            boolean r0 = r0.LIZIZ(r11, r12)
            if (r0 != 0) goto L95
            r2 = 1
        L95:
            X.13sv r0 = X.C782140UfR.LIZ(r10)
            boolean r0 = r0.l
            r0 = r0 ^ 1
            r3.<init>(r2, r0)
            return r3
        La1:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
            if (r0 == 0) goto Lab
            java.lang.String r4 = r0.getAid()
        Lab:
            java.lang.String r0 = r11.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L30
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl.LJJJJIZL(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):X.0UPd");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0032, code lost:
    
        continue;
     */
    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJJJJL(androidx.fragment.app.FragmentActivity r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.140L r0 = X.C140L.LIZ
            r0.getClass()
            r6 = 0
            if (r9 == 0) goto L89
            java.lang.String r0 = "homepage_follow"
            boolean r0 = X.C1020003s3.LIZ(r10, r0)
            if (r0 == 0) goto L89
            boolean r0 = X.C10W6.LJIIL(r9)
            if (r0 == 0) goto L89
            X.13sv r0 = X.C782140UfR.LIZ(r8)
            java.util.List<? extends com.ss.android.ugc.aweme.follow.presenter.FollowFeed> r0 = r0.e
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            java.util.Iterator r5 = r0.iterator()
        L32:
            boolean r0 = r5.hasNext()
            r3 = 0
            if (r0 == 0) goto L81
            java.lang.Object r4 = r5.next()
            r2 = r4
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r2 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            r1 = 1
            if (r0 == 0) goto L8a
            boolean r0 = r0.isStory()
            if (r0 != r1) goto L8a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r0 = r0.getStoryGroup()
            if (r0 == 0) goto L32
            java.util.List r0 = r0.getStoryIdList()
            if (r0 == 0) goto L32
            java.util.Iterator r3 = r0.iterator()
        L63:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.StoryIdStruct r0 = (com.ss.android.ugc.aweme.feed.model.StoryIdStruct) r0
            java.lang.String r1 = r0.getStoryId()
            java.lang.String r0 = r9.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
            if (r2 == 0) goto L32
        L80:
            r3 = r4
        L81:
            com.ss.android.ugc.aweme.follow.presenter.FollowFeed r3 = (com.ss.android.ugc.aweme.follow.presenter.FollowFeed) r3
            if (r3 == 0) goto L89
            int r6 = r3.getQuickCommentType()
        L89:
            return r6
        L8a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.getAweme()
            if (r0 == 0) goto L94
            java.lang.String r3 = r0.getAid()
        L94:
            java.lang.String r0 = r9.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L32
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl.LJJJJJL(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):int");
    }

    @Override // com.ss.android.ugc.aweme.service.IFollowFeedService
    public final void LJJJJL(FragmentActivity activity, int i, int i2, float f, int i3) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof FragmentActivity) {
            FollowFeedRequestViewModel followFeedRequestViewModel = (FollowFeedRequestViewModel) ViewModelProviders.of(activity).get(FollowFeedRequestViewModel.class);
            followFeedRequestViewModel.getClass();
            if (followFeedRequestViewModel.b && AccountProxyService.userService().isLogin()) {
                boolean z2 = true;
                if (i2 == i - 1 && f >= 0.01f && followFeedRequestViewModel.c < f) {
                    z = true;
                } else {
                    z = false;
                }
                if (i2 != i || f > 0.99f || followFeedRequestViewModel.c <= f) {
                    z2 = false;
                }
                followFeedRequestViewModel.c = f;
                if (z || z2) {
                    followFeedRequestViewModel.b = false;
                    String str = followFeedRequestViewModel.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startOptFeed, followIndex=");
                    sb.append(i);
                    sb.append(", prevPositionOffset=");
                    sb.append(followFeedRequestViewModel.c);
                    sb.append(", position=");
                    sb.append(i2);
                    sb.append(", positionOffset=");
                    sb.append(f);
                    CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
                    followFeedRequestViewModel.Zk1(activity);
                }
            }
        }
    }
}
