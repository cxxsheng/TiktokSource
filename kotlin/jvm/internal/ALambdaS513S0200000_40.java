package kotlin.jvm.internal;

import X.AbstractC20195513tO;
import X.AbstractC20274714Es;
import X.AnonymousClass1419;
import X.AnonymousClass1428;
import X.AnonymousClass1477;
import X.AnonymousClass1487;
import X.C02TX;
import X.C0INK;
import X.C0UZY;
import X.C1319110kK2;
import X.C13GA;
import X.C13GK;
import X.C13GW;
import X.C13GY;
import X.C13H0;
import X.C13TW;
import X.C13ZW;
import X.C1400400mR9;
import X.C141A;
import X.C141B;
import X.C141G;
import X.C141I;
import X.C141J;
import X.C141R;
import X.C141T;
import X.C141Y;
import X.C142A;
import X.C147P;
import X.C14AO;
import X.C14CZ;
import X.C14EW;
import X.C14EZ;
import X.C14G2;
import X.C14KG;
import X.C1693080u3D;
import X.C16EO;
import X.C1703300uJh;
import X.C1791600wc7;
import X.C1900440zRf;
import X.C19273010Ll;
import X.C1972707hK;
import X.C19914312p8;
import X.C1BCM;
import X.C20108113fI;
import X.C20108213fJ;
import X.C20140813kZ;
import X.C20186113rs;
import X.C20188813sJ;
import X.C20193613t5;
import X.C20195313tM;
import X.C20231413zB;
import X.C202522146b;
import X.C202557147k;
import X.C20264114Aq;
import X.C20274014El;
import X.C20274214En;
import X.C20274414Ep;
import X.C20275014Ev;
import X.C2255108lm;
import X.C405370FoC;
import X.C469520IMp;
import X.C554370Lhw;
import X.C781140Udp;
import X.C941030aUE;
import X.InterfaceC1685040tqF;
import X.InterfaceC19717711yW;
import X.InterfaceC19928012rL;
import X.InterfaceC20076613aD;
import X.InterfaceC20099213dr;
import X.InterfaceC20110013fb;
import X.InterfaceC20190913se;
import X.InterfaceC20267714Ca;
import X.InterfaceC2241121Cgt;
import X.InterfaceC2264641Ddj;
import X.InterfaceC410620Fwf;
import Y.AObjectS163S0100000_25;
import Y.AObjectS177S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.strategy.player.AwemeDetailDataExtension;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.android.livesdk.service.UserSearchServiceV2;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.CardExposePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.FeedPreloadPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.player.video.VideoPlayerPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.luna.AddSongToListenLaterUtils;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.TriggerStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.template.module.FeedBottomBtnTemplatePresenter;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.CacheLoaderV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.panel.ab.StopPlayerWhenPageStop;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedLVideoResolutionComponent;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.quimodule.ui.TabLandGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.viewholder.TabLandGuideVideoViewHolder;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import com.ss.android.ugc.aweme.feed.skylight.SkyLightReq;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.biz.unread.FollowSkyLightUnreadBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.FooterListContainer;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareHostRecommendModel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import com.ss.android.ugc.aweme.listen.datasource.ListenFeedCompilationItem;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.adpter.LACompilationAdapter;
import com.ss.android.ugc.aweme.listen.v2.components.base.ListenComponentRoot;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter;
import com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationSeekBarPresenter;
import com.ss.android.ugc.aweme.listen.v2.settings.ListenStatusViewAnimLeakFix;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.listen.v2.widget.ListenAwemeRefreshLayout;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppGuidancePopupInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageUtil;
import com.ss.android.ugc.aweme.miniluna.idl.listenlater.AppendLaterListenDisplayInfo;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthSilentViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.psmv3.control.PlayControl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCacheMemSizeOptExp;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ugc.aweme.LabelData;
import com.ugc.android.clientai.lang.forward.ByteLangDeviceExecution;
import com.ugc.android.clientai.lang.model.engine.LangEnginePerfCallback;
import com.ugc.android.clientai.lang.request.ChatCompletionRequest;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ALambdaS513S0200000_40 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C1400400mR9 c1400400mR9, C20195313tM c20195313tM, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1400400mR9;
        this.l0 = c20195313tM;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C13GK c13gk, C13GA c13ga, int i) {
        super(1);
        this.$t = i;
        this.l1 = c13gk;
        this.l0 = c13ga;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(C13GY c13gy, C13GY<C13GW<C13H0>> c13gy2, C13GW<C13H0> c13gw) {
        super(1);
        this.$t = c13gw;
        this.l0 = c13gy;
        this.l1 = c13gy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(InterfaceC20076613aD interfaceC20076613aD, VideoSurfaceHolderImpl videoSurfaceHolderImpl, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC20076613aD;
        this.l1 = videoSurfaceHolderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C20140813kZ c20140813kZ, LACompilationBaseScrollPresenter lACompilationBaseScrollPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20140813kZ;
        this.l1 = lACompilationBaseScrollPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C20188813sJ c20188813sJ, InterfaceC19928012rL interfaceC19928012rL, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20188813sJ;
        this.l0 = interfaceC19928012rL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(InterfaceC20190913se interfaceC20190913se, TabLandGuideModule tabLandGuideModule, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC20190913se;
        this.l1 = tabLandGuideModule;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(InterfaceC20190913se interfaceC20190913se, TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC20190913se;
        this.l1 = tabLandGuideVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C141I c141i, C141A c141a, int i) {
        super(1);
        this.$t = i;
        this.l1 = c141i;
        this.l0 = c141a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(C141I c141i, C141I c141i2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = c141i;
        this.l0 = c141i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C141Y c141y, FooterListContainer footerListContainer, int i) {
        super(1);
        this.$t = i;
        this.l0 = c141y;
        this.l1 = footerListContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C202522146b c202522146b, ILivePlayerClient iLivePlayerClient, int i) {
        super(1);
        this.$t = i;
        this.l1 = c202522146b;
        this.l0 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C20274214En c20274214En, C20274014El c20274014El, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20274214En;
        this.l0 = c20274014El;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(AbstractC20274714Es abstractC20274714Es, AbstractC20274714Es<Object, Object> abstractC20274714Es2, Object obj) {
        super(1);
        this.$t = obj;
        this.l1 = abstractC20274714Es;
        this.l0 = abstractC20274714Es2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C14G2 c14g2, C14G2 c14g22, int i) {
        super(1);
        this.$t = i;
        this.l1 = c14g2;
        this.l0 = c14g22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(InterfaceC2241121Cgt interfaceC2241121Cgt, InterfaceC2241121Cgt interfaceC2241121Cgt2, SingleEmitter<NoticeResponse> singleEmitter) {
        super(1);
        this.$t = singleEmitter;
        this.l0 = interfaceC2241121Cgt;
        this.l1 = interfaceC2241121Cgt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(Activity activity, Activity activity2, Function2<? super C14KG, ? super AppendLaterListenDisplayInfo, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = activity;
        this.l1 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(RecyclerView recyclerView, CardExposePresenter cardExposePresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = cardExposePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(ViewPager2 viewPager2, ViewPager2 viewPager22, int i) {
        super(1);
        this.$t = i;
        this.l1 = viewPager2;
        this.l0 = viewPager22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(AwemeDetailDataExtension awemeDetailDataExtension, InterfaceC19717711yW interfaceC19717711yW, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDetailDataExtension;
        this.l0 = interfaceC19717711yW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(LiveStatusPushEvent liveStatusPushEvent, LiveStatusPushEvent liveStatusPushEvent2, ConcurrentHashSet<C14CZ> concurrentHashSet) {
        super(1);
        this.$t = concurrentHashSet;
        this.l0 = liveStatusPushEvent;
        this.l1 = liveStatusPushEvent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(Quality quality, IPlayable iPlayable, int i) {
        super(1);
        this.$t = i;
        this.l1 = quality;
        this.l0 = iPlayable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(CacheLoaderV2 cacheLoaderV2, C0UZY c0uzy, int i) {
        super(1);
        this.$t = i;
        this.l1 = cacheLoaderV2;
        this.l0 = c0uzy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(Aweme aweme, VideoPlayerPresenter videoPlayerPresenter, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = videoPlayerPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FeedLVideoResolutionComponent feedLVideoResolutionComponent, IResolution iResolution, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedLVideoResolutionComponent;
        this.l0 = iResolution;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FeedBottomMaskPresenter feedBottomMaskPresenter, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedBottomMaskPresenter;
        this.l0 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(BaseDataFlowViewModel.EnableReserveStatusSet enableReserveStatusSet, BaseDataFlowViewModel<T, K>.EnableReserveStatusSet enableReserveStatusSet2, BaseDataFlowViewModel<T, K> baseDataFlowViewModel) {
        super(1);
        this.$t = baseDataFlowViewModel;
        this.l0 = enableReserveStatusSet;
        this.l1 = enableReserveStatusSet2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(BaseDataFlowViewModel.a aVar, BaseDataFlowViewModel<Aweme, C02TX>.a aVar2, FeedPreloadPresenter feedPreloadPresenter) {
        super(1);
        this.$t = feedPreloadPresenter;
        this.l0 = aVar;
        this.l1 = aVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FeedShareHostRecommendModel feedShareHostRecommendModel, C202557147k c202557147k, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedShareHostRecommendModel;
        this.l0 = c202557147k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FeedVoipShareFragment feedVoipShareFragment, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVoipShareFragment;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(LACompilationAdapter lACompilationAdapter, LACompilationAdapter<T> lACompilationAdapter2, CompilationFlow compilationFlow) {
        super(1);
        this.$t = compilationFlow;
        this.l1 = lACompilationAdapter;
        this.l0 = lACompilationAdapter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(ListenComponentRoot listenComponentRoot, C20193613t5 c20193613t5, int i) {
        super(1);
        this.$t = i;
        this.l1 = listenComponentRoot;
        this.l0 = c20193613t5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(LACompilationSeekBarPresenter lACompilationSeekBarPresenter, C20140813kZ c20140813kZ, int i) {
        super(1);
        this.$t = i;
        this.l1 = lACompilationSeekBarPresenter;
        this.l0 = c20140813kZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2, MiniAppGuidancePopupInfo miniAppGuidancePopupInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniAppLandingPageActivityV2;
        this.l0 = miniAppGuidancePopupInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(AuthLevelViewModel authLevelViewModel, AuthLevelViewModel authLevelViewModel2, Function1<? super AuthInfoV4Response, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = authLevelViewModel;
        this.l0 = authLevelViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(AuthSilentViewModel authSilentViewModel, AuthSilentViewModel authSilentViewModel2, Function1<? super AuthInfoV4Response, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = authSilentViewModel;
        this.l0 = authSilentViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(PlayControl playControl, PlaySessionV3 playSessionV3, int i) {
        super(1);
        this.$t = i;
        this.l1 = playControl;
        this.l0 = playSessionV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(PrepareData prepareData, InterfaceC20099213dr interfaceC20099213dr, int i) {
        super(1);
        this.$t = i;
        this.l0 = prepareData;
        this.l1 = interfaceC20099213dr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(ByteLangDeviceExecution byteLangDeviceExecution, ChatCompletionRequest chatCompletionRequest, int i) {
        super(1);
        this.$t = i;
        this.l1 = byteLangDeviceExecution;
        this.l0 = chatCompletionRequest;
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
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        ((CacheLoaderV2) aLambdaS513S0200000_40.l1).LJJIIZI((C0UZY) aLambdaS513S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        FollowSkyLightLiveBiz.LJJIFFI((FollowSkyLightLiveBiz) aLambdaS513S0200000_40.l1, (C141A) aLambdaS513S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        C141G.LIZ("request other biz data success");
        ((C141I) aLambdaS513S0200000_40.l1).LJ = false;
        ((Function1) aLambdaS513S0200000_40.l0).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ArrayList) ((ListenComponentRoot) aLambdaS513S0200000_40.l1).b).remove((C20193613t5) aLambdaS513S0200000_40.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        C20193613t5 forEach = (C20193613t5) obj;
        Intrinsics.checkNotNullParameter(forEach, "$this$forEach");
        forEach.LJFF((View) aLambdaS513S0200000_40.l1, (Bundle) aLambdaS513S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        final ViewPager2 viewPager2 = (ViewPager2) aLambdaS513S0200000_40.l1;
        TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.13td
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                viewPager2.requestTransform();
            }
        });
        final ViewPager2 viewPager22 = (ViewPager2) aLambdaS513S0200000_40.l0;
        TimonTransmit.android_view_View_post(viewPager22, new Runnable() { // from class: X.13te
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                viewPager22.requestTransform();
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        Aweme aweme;
        LACompilationSeekBarPresenter lACompilationSeekBarPresenter = (LACompilationSeekBarPresenter) aLambdaS513S0200000_40.l1;
        C20140813kZ c20140813kZ = (C20140813kZ) aLambdaS513S0200000_40.l0;
        if (c20140813kZ != null) {
            aweme = c20140813kZ.getAweme();
        } else {
            aweme = null;
        }
        lACompilationSeekBarPresenter.p0(aweme);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        AudioPlayMode mode = (AudioPlayMode) obj;
        Intrinsics.checkNotNullParameter(mode, "mode");
        C1400400mR9 c1400400mR9 = (C1400400mR9) aLambdaS513S0200000_40.l1;
        if (c1400400mR9 == null || c1400400mR9.e) {
            ((C20195313tM) aLambdaS513S0200000_40.l0).LJFF(mode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        if (!Intrinsics.areEqual(BaseDataFlowViewModel.this.c.getValue(), Boolean.TRUE)) {
            ((FeedPreloadPresenter) aLambdaS513S0200000_40.l1).LLLFF();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        AuthInfoV4Response it = (AuthInfoV4Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AuthLevelViewModel) aLambdaS513S0200000_40.l1).dl1().LJ("request_authInfo");
        ((Function1) aLambdaS513S0200000_40.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        AuthInfoV4Response it = (AuthInfoV4Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AuthSilentViewModel) aLambdaS513S0200000_40.l1).dl1().LJ("requestAuthInfo");
        ((Function1) aLambdaS513S0200000_40.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        ((PlayControl) aLambdaS513S0200000_40.l1).LIZ.LIZ((PlaySessionV3) aLambdaS513S0200000_40.l0);
        C20108113fI.LIZ("PlayControl", new ALambdaS870S0100000_39((PlaySessionV3) obj, 521));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C13GY c13gy = (C13GY) aLambdaS513S0200000_40.l0;
        if (c13gy != null) {
            Intrinsics.checkNotNull(th);
            c13gy.LIZ((C13GW) aLambdaS513S0200000_40.l1, th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        NoticeResponse noticeResponse = (NoticeResponse) obj;
        ((InterfaceC2241121Cgt) aLambdaS513S0200000_40.l0).stop(true);
        if (noticeResponse != null) {
            ((SingleEmitter) aLambdaS513S0200000_40.l1).onSuccess(noticeResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        NoticeResponse noticeResponse = (NoticeResponse) obj;
        ((InterfaceC2241121Cgt) aLambdaS513S0200000_40.l0).stop(true);
        if (noticeResponse != null) {
            ((SingleEmitter) aLambdaS513S0200000_40.l1).onSuccess(noticeResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        LangEnginePerfCallback callback = (LangEnginePerfCallback) obj;
        Intrinsics.checkNotNullParameter(callback, "callback");
        return ((ByteLangDeviceExecution) aLambdaS513S0200000_40.l1).LIZIZ().genText(((ChatCompletionRequest) aLambdaS513S0200000_40.l0).convert(), callback);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            ((C14EZ) aLambdaS513S0200000_40.l1).LJFF.add((C14EW) aLambdaS513S0200000_40.l0);
        } else {
            C14EW c14ew = (C14EW) aLambdaS513S0200000_40.l0;
            c14ew.getClass();
            c14ew.LIZJ = "5";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        C1791600wc7 result = (C1791600wc7) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == 0) {
            ((ArrayList) ((C20274214En) aLambdaS513S0200000_40.l1).LJ).add((C20274014El) aLambdaS513S0200000_40.l0);
        } else {
            C20274014El c20274014El = (C20274014El) aLambdaS513S0200000_40.l0;
            c20274014El.getClass();
            c20274014El.LIZJ = "5";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC20190913se interfaceC20190913se = (InterfaceC20190913se) aLambdaS513S0200000_40.l0;
        if (interfaceC20190913se != null) {
            TabLandGuideModule tabLandGuideModule = (TabLandGuideModule) aLambdaS513S0200000_40.l1;
            if (zBooleanValue) {
                tabLandGuideModule.nc1(false, null);
                interfaceC20190913se.onSuccess();
            } else {
                interfaceC20190913se.onFail();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        InterfaceC20190913se interfaceC20190913se = (InterfaceC20190913se) aLambdaS513S0200000_40.l0;
        if (interfaceC20190913se != null) {
            TabLandGuideVideoViewHolder tabLandGuideVideoViewHolder = (TabLandGuideVideoViewHolder) aLambdaS513S0200000_40.l1;
            if (zBooleanValue) {
                tabLandGuideVideoViewHolder.LJLLILLLL(false, null);
                interfaceC20190913se.onSuccess();
            } else {
                interfaceC20190913se.onFail();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) throws JSONException {
        C20275014Ev c20275014Ev = C20275014Ev.LIZIZ;
        String strLIZIZ = ((AbstractC20274714Es) aLambdaS513S0200000_40.l1).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Preload task for ");
        sb.append(aLambdaS513S0200000_40.l0);
        sb.append(" failed");
        c20275014Ev.LJ(strLIZIZ, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ((C141I) aLambdaS513S0200000_40.l1).LJ = false;
        ((Function1) aLambdaS513S0200000_40.l0).invoke(Boolean.FALSE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request other biz data failed, reason is ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C141G.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        ((C141I) aLambdaS513S0200000_40.l1).LJ = false;
        ((Function0) aLambdaS513S0200000_40.l0).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request loadMore failed, reason is ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        C141G.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        Integer num = (Integer) obj;
        C1703300uJh.LIZIZ(String.valueOf(((RecyclerView) aLambdaS513S0200000_40.l0).hashCode()));
        if (num != null && num.intValue() == 1) {
            RecyclerView recyclerView = (RecyclerView) aLambdaS513S0200000_40.l0;
            final CardExposePresenter cardExposePresenter = (CardExposePresenter) aLambdaS513S0200000_40.l1;
            TimonTransmit.android_view_View_postDelayed(recyclerView, new Runnable() { // from class: X.14N4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    cardExposePresenter.c.LJIIIIZZ.LJ.onNext("force");
                }
            }, 150L);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        ((C13TW) ((InterfaceC20076613aD) aLambdaS513S0200000_40.l0)).LJIIIZ(build);
        C13ZW c13zw = ((C13TW) ((InterfaceC20076613aD) aLambdaS513S0200000_40.l0)).d;
        if (c13zw != null) {
            build.LJJJJL(c13zw.LJIILL);
            build.setLoop(c13zw.LIZIZ);
            build.setMute(c13zw.LJJIJL);
        }
        build.LJIILJJIL(true);
        build.setSurface(((VideoSurfaceHolderImpl) aLambdaS513S0200000_40.l1).getSurface());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        PlayingItemInfo playingItemInfo = (PlayingItemInfo) obj;
        if (Intrinsics.areEqual(playingItemInfo.LIZ, (C20140813kZ) aLambdaS513S0200000_40.l0) && playingItemInfo.LIZJ == PlayingItemInfo.UpdateReason.COMPILATION_CHANGED) {
            ((LACompilationBaseScrollPresenter) aLambdaS513S0200000_40.l1).n0(((ListenFeedCompilationItem) ((C20140813kZ) aLambdaS513S0200000_40.l0)).k, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20231413zB.LJIILJJIL(((MiniAppLandingPageActivity) aLambdaS513S0200000_40.l1).F);
        SmartRouter.buildRoute((MiniAppLandingPageActivity) aLambdaS513S0200000_40.l1, ((MiniAppGuidancePopupInfo) aLambdaS513S0200000_40.l0).getButtonSchema()).open();
        ((MiniAppLandingPageActivity) aLambdaS513S0200000_40.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        DuxPopupNotice it = (DuxPopupNotice) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20231413zB.LJIILJJIL(((MiniAppLandingPageActivityV2) aLambdaS513S0200000_40.l1).L);
        MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2 = (MiniAppLandingPageActivityV2) aLambdaS513S0200000_40.l1;
        String buttonSchema = ((MiniAppGuidancePopupInfo) aLambdaS513S0200000_40.l0).getButtonSchema();
        if (buttonSchema == null) {
            buttonSchema = "";
        }
        MiniAppLandingPageUtil.LJ(miniAppLandingPageActivityV2, "", buttonSchema);
        ((MiniAppLandingPageActivityV2) aLambdaS513S0200000_40.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (NoticeCacheMemSizeOptExp.LIZ() && C19914312p8.LIZ(iIntValue)) {
            ((C14G2) aLambdaS513S0200000_40.l1).LIZ(iIntValue);
        } else {
            NoticeResponse noticeResponseLIZIZ = ((C14G2) aLambdaS513S0200000_40.l1).LIZIZ(iIntValue);
            if (noticeResponseLIZIZ != null) {
                ((C14G2) aLambdaS513S0200000_40.l0).LIZJ(iIntValue, noticeResponseLIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        AddSongToListenLaterUtils addSongToListenLaterUtils = AddSongToListenLaterUtils.LIZ;
        Activity activity = (Activity) aLambdaS513S0200000_40.l0;
        addSongToListenLaterUtils.getClass();
        if (activity != null) {
            DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(C1900440zRf.LJFF(R.string.__res_0x7f115735)), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        ((Function2) aLambdaS513S0200000_40.l1).invoke(null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        VideoModel videoModel = (VideoModel) obj;
        if (videoModel != null) {
            Quality quality = (Quality) aLambdaS513S0200000_40.l1;
            final IPlayable iPlayable = (IPlayable) aLambdaS513S0200000_40.l0;
            PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, C20264114Aq.LIZ(quality), 819200L, false);
            preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.13rF
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    Long lValueOf;
                    Long lValueOf2;
                    if (preLoaderItemCallBackInfo != null && preLoaderItemCallBackInfo.getKey() == 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload -> success, info");
                        sb.append(iPlayable);
                        sb.append("preloadSize(");
                        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                        String str = null;
                        if (dataLoaderTaskProgressInfo != null) {
                            lValueOf = Long.valueOf(dataLoaderTaskProgressInfo.mCacheSizeFromZero);
                        } else {
                            lValueOf = null;
                        }
                        sb.append(lValueOf);
                        sb.append("), mediaSize(");
                        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo2 = preLoaderItemCallBackInfo.preloadDataInfo;
                        if (dataLoaderTaskProgressInfo2 != null) {
                            lValueOf2 = Long.valueOf(dataLoaderTaskProgressInfo2.mMediaSize);
                        } else {
                            lValueOf2 = null;
                        }
                        sb.append(lValueOf2);
                        sb.append("), path(");
                        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo3 = preLoaderItemCallBackInfo.preloadDataInfo;
                        if (dataLoaderTaskProgressInfo3 != null) {
                            str = dataLoaderTaskProgressInfo3.mLocalFilePath;
                        }
                        sb.append(str);
                        sb.append(')');
                        Logger.d("Dsp.LunaPreloadManager", StringBuilderCache.release(sb));
                    }
                }
            });
            TTVideoEngine.addTask(preloaderVideoModelItem);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        BtnShowResult it = (BtnShowResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == BtnShowResult.SUCCESS) {
            ((FeedBottomBtnTemplatePresenter) aLambdaS513S0200000_40.l1).LJJJJLL();
        }
        ((FeedBottomBtnTemplatePresenter) aLambdaS513S0200000_40.l1).LJJJJZ((TriggerStrategy) aLambdaS513S0200000_40.l0, it);
        ((FeedBottomBtnTemplatePresenter) aLambdaS513S0200000_40.l1).f9806t = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        Aweme aweme;
        List result = (List) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC2264641Ddj interfaceC2264641Ddj = null;
        if (!result.isEmpty()) {
            AwemeDetailDataExtension awemeDetailDataExtension = (AwemeDetailDataExtension) aLambdaS513S0200000_40.l1;
            awemeDetailDataExtension.isLoadingMore = false;
            List<Aweme> listV3 = awemeDetailDataExtension.getFeedContext().feedDataContext().v3();
            Iterator it = result.iterator();
            while (it.hasNext()) {
                C405370FoC c405370FoC = (C405370FoC) ModelUtilsKt.LIZ(C405370FoC.class, it.next());
                if (c405370FoC != null && (aweme = c405370FoC.LIZ) != null) {
                    listV3.add(aweme);
                }
            }
            InterfaceC2264641Ddj interfaceC2264641Ddj2 = ((AwemeDetailDataExtension) aLambdaS513S0200000_40.l1).view;
            if (interfaceC2264641Ddj2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                interfaceC2264641Ddj = interfaceC2264641Ddj2;
            }
            interfaceC2264641Ddj.onLoadMoreResult(listV3, ((InterfaceC19717711yW) aLambdaS513S0200000_40.l0).hasMore());
        } else {
            InterfaceC2264641Ddj interfaceC2264641Ddj3 = ((AwemeDetailDataExtension) aLambdaS513S0200000_40.l1).view;
            if (interfaceC2264641Ddj3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                interfaceC2264641Ddj = interfaceC2264641Ddj3;
            }
            interfaceC2264641Ddj.showLoadEmpty();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) throws JSONException {
        JSONObject mobParam = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        C13GK c13gk = (C13GK) aLambdaS513S0200000_40.l1;
        mobParam.put("trigger_source", ((C13GA) aLambdaS513S0200000_40.l0).LJ.LIZJ.LIZJ);
        mobParam.put("status", "start_request");
        mobParam.put(Scene.SCENE_SERVICE, ((C13GA) aLambdaS513S0200000_40.l0).LIZIZ);
        mobParam.put(Constants.APP_ID, ((C13GA) aLambdaS513S0200000_40.l0).LJFF.LJII);
        c13gk.onEventV3("ad_client_ai_async_trace", mobParam);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        String desc;
        C14AO result = (C14AO) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        Log log = Log.INSTANCE;
        String str = ((FeedBottomMaskPresenter) aLambdaS513S0200000_40.l1).w;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("desc = ");
        Aweme awemeLJJIJLIJ = ((FeedBottomMaskPresenter) aLambdaS513S0200000_40.l1).LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            desc = awemeLJJIJLIJ.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(",start dynamic light check result :");
        sb.append(result);
        log.d(str, StringBuilderCache.release(sb));
        C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
        if (!JXPadCleanModeExp.LIZJ) {
            FeedBottomMaskPresenter feedBottomMaskPresenter = (FeedBottomMaskPresenter) aLambdaS513S0200000_40.l1;
            Fragment fragment = (Fragment) aLambdaS513S0200000_40.l0;
            ((ArrayList) feedBottomMaskPresenter.H).add(result);
            NoticeSessionUtilsKt.runOnMain(feedBottomMaskPresenter, new ALambdaS159S0400000_40(result, feedBottomMaskPresenter, result, fragment, 5));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Context context = it.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnonymousClass1428.LIZ(context, (C141Y) aLambdaS513S0200000_40.l0);
        FollowSkyLightUnreadBiz followSkyLightUnreadBiz = ((FooterListContainer) aLambdaS513S0200000_40.l1).LJ;
        int size = 0;
        if (followSkyLightUnreadBiz != null) {
            followSkyLightUnreadBiz.LJJIFFI(false);
        }
        FooterListContainer footerListContainer = (FooterListContainer) aLambdaS513S0200000_40.l1;
        footerListContainer.LIZ(footerListContainer.LIZLLL, false);
        FooterListContainer footerListContainer2 = (FooterListContainer) aLambdaS513S0200000_40.l1;
        C142A c142aLIZIZ = footerListContainer2.LIZIZ();
        int i = c142aLIZIZ.LIZ;
        int i2 = c142aLIZIZ.LIZIZ;
        String str = c142aLIZIZ.LIZJ;
        long j = c142aLIZIZ.LIZLLL;
        String str2 = c142aLIZIZ.LJ;
        Boolean bool = c142aLIZIZ.LJFF;
        boolean z = c142aLIZIZ.LJI;
        String str3 = c142aLIZIZ.LJII;
        String str4 = c142aLIZIZ.LJIIIIZZ;
        Map<String, Object> map = c142aLIZIZ.LJIIJ;
        Context context2 = footerListContainer2.LIZ.getContext();
        if (context2 instanceof FragmentActivity) {
            size = C2255108lm.LIZ((FragmentActivity) context2).o.size();
        }
        SkyLightLogger.LIZIZ(i, i2, str, j, str2, bool, z, str3, str4, map, size, c142aLIZIZ.LJIIIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        String errorMsg;
        String str;
        Throwable th = (Throwable) obj;
        if (!C147P.c) {
            C147P.g = SystemClock.elapsedRealtime();
        }
        int errorCode = 0;
        ((FeedShareHostRecommendModel) aLambdaS513S0200000_40.l1).mIsLoading = false;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            errorCode = apiServerException.getErrorCode();
            errorMsg = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(errorMsg, "getErrorMsg(...)");
        } else {
            errorMsg = "";
        }
        if (th instanceof Exception) {
            C202557147k c202557147k = (C202557147k) aLambdaS513S0200000_40.l0;
            if (c202557147k != null) {
                str = c202557147k.LIZJ;
            } else {
                str = null;
            }
            c202557147k.getClass();
            C19273010Ll.LIZLLL("fetch_aweme", str, "host", null, String.valueOf(errorCode), errorMsg);
            List<InterfaceC410620Fwf> list = ((FeedShareHostRecommendModel) aLambdaS513S0200000_40.l1).mNotifyListeners;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC410620Fwf) it.next()).onFailed((Exception) th);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS513S0200000_40 r7, java.lang.Object r8) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
            if (r8 == 0) goto L1f
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r0 = (com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment) r0
            r0.getClass()
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r8)
            r5 = 1
            if (r6 == 0) goto L1f
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r6.paidLiveData
            if (r0 == 0) goto L2d
            int r0 = r0.paidType
            long r3 = (long) r0
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L2d
        L1f:
            java.lang.Object r1 = r7.l1
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r1 = (com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment) r1
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            r1.fW(r0)
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            boolean r0 = r6.isPaidSubscribeRoom()
            if (r0 != 0) goto L1f
            boolean r0 = r6.isOfficialChannelRoom
            if (r0 != 0) goto L1f
            long r3 = r6.getLiveRoomMode()
            r1 = 5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L1f
            com.bytedance.android.live.base.model.user.User r0 = r6.getOwner()
            if (r0 == 0) goto L4e
            int r0 = r0.getSecret()
            if (r0 != r5) goto L4e
            goto L1f
        L4e:
            X.146v<?> r0 = X.AnonymousClass1477.l
            if (r0 == 0) goto L1f
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L1f
            boolean r0 = r0.contains(r8)
            if (r0 != 0) goto L1f
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment r2 = (com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment) r2
            r2.Q = r5
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            long r0 = r0.roomId
            java.lang.String.valueOf(r0)
            r2.eW(r8)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS513S0200000_40.invoke$28(kotlin.jvm.internal.ALambdaS513S0200000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C202522146b c202522146b = (C202522146b) aLambdaS513S0200000_40.l1;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS513S0200000_40.l0;
        c202522146b.getClass();
        IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
        if (Intrinsics.areEqual(eventHub.getFirstFrame().getValue(), Boolean.TRUE)) {
            c202522146b.onRenderLiveFirstFrameEvent();
        }
        eventHub.getFirstFrame().observe(it, new AObjectS177S0100000_40(c202522146b, 57));
        eventHub.getPlayPrepared().observe(it, new AObjectS163S0100000_25(c202522146b, 8));
        eventHub.getVideoSizeChanged().observe(it, new AObjectS177S0100000_40(c202522146b, 58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        boolean z;
        List<Runnable> list;
        FlowAwemeSet flowAwemeSet = (FlowAwemeSet) obj;
        Fragment parentFragment = ((LACompilationAdapter) aLambdaS513S0200000_40.l1).e.getParentFragment();
        ListenAwemeFragmentVM listenAwemeFragmentVM = null;
        if (parentFragment != null && parentFragment.isAdded() && (listenAwemeFragmentVM = (ListenAwemeFragmentVM) new ViewModelProvider(parentFragment).get(ListenAwemeFragmentVM.class)) != null) {
            z = listenAwemeFragmentVM.l;
        } else {
            z = false;
        }
        final ALambdaS314S0300000_40 aLambdaS314S0300000_40 = new ALambdaS314S0300000_40(flowAwemeSet, (FlowAwemeSet) aLambdaS513S0200000_40.l1, (CompilationFlow) aLambdaS513S0200000_40.l0, (CompilationFlow) 9);
        if (z && listenAwemeFragmentVM != null && (list = listenAwemeFragmentVM.f10995m) != null) {
            ((ArrayList) list).add(new Runnable(aLambdaS314S0300000_40) { // from class: X.13tl
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS314S0300000_40, "function");
                    this.a = aLambdaS314S0300000_40;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            aLambdaS314S0300000_40.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        boolean z;
        InterfaceC20110013fb action = (InterfaceC20110013fb) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        C20108213fJ c20108213fJLIZLLL = action.LIZLLL((PrepareData) aLambdaS513S0200000_40.l0);
        PrepareData prepareData = (PrepareData) aLambdaS513S0200000_40.l0;
        InterfaceC20099213dr interfaceC20099213dr = (InterfaceC20099213dr) aLambdaS513S0200000_40.l1;
        if (!c20108213fJLIZLLL.LIZ) {
            LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache = C469520IMp.LIZ;
            C469520IMp.LIZIZ(c20108213fJLIZLLL.LIZLLL, prepareData.LJI, String.valueOf(c20108213fJLIZLLL.LJ), prepareData.LJIJ);
            z = false;
        } else {
            if (c20108213fJLIZLLL.LIZIZ == null) {
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache2 = C469520IMp.LIZ;
                C469520IMp.LIZJ(12, prepareData.LJI, prepareData.LJIJ);
            }
            PlaySessionV3 playSessionV3 = c20108213fJLIZLLL.LIZIZ;
            if (playSessionV3 != null) {
                C20108113fI.LIZ("Manager", new ALambdaS564S0200000_39(playSessionV3, action, 92));
                if (!PlayerSettingCenter.INSTANCE.getEnableSpecialSceneSkipSetSurface() || prepareData.LJIILIIL) {
                    playSessionV3.LJIL(prepareData.LJIJI);
                }
                playSessionV3.LJIJJLI(interfaceC20099213dr);
                LruCache<String, CopyOnWriteArrayList<C0INK>> lruCache3 = C469520IMp.LIZ;
                C469520IMp.LIZJ(-1, prepareData.LJI, prepareData.LJIJ);
                playSessionV3.LJIIL(prepareData);
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            View view = ((C20188813sJ) aLambdaS513S0200000_40.l1).LIZLLL;
            if (view == null || view.getParent() == null) {
                C20188813sJ c20188813sJ = (C20188813sJ) aLambdaS513S0200000_40.l1;
                c20188813sJ.LIZ.addView(c20188813sJ.LIZLLL);
            }
            final C20188813sJ c20188813sJ2 = (C20188813sJ) aLambdaS513S0200000_40.l1;
            View view2 = c20188813sJ2.LIZLLL;
            if (view2 != null) {
                view2.setVisibility(0);
                view2.setAlpha(0.0f);
                view2.animate().alpha(1.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.13sL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimationImageView animationImageView = c20188813sJ2.LJFF;
                        if (animationImageView != null) {
                            animationImageView.loop(true);
                        }
                        AnimationImageView animationImageView2 = c20188813sJ2.LJFF;
                        if (animationImageView2 != null) {
                            animationImageView2.setImageAssetDelegate(null);
                        }
                        AnimationImageView animationImageView3 = c20188813sJ2.LJFF;
                        if (animationImageView3 != null) {
                            animationImageView3.playAnimation();
                        }
                    }
                }).start();
            }
            ((InterfaceC19928012rL) aLambdaS513S0200000_40.l0).onSuccess();
        } else {
            ((C20188813sJ) aLambdaS513S0200000_40.l1).LIZ();
            ((InterfaceC19928012rL) aLambdaS513S0200000_40.l0).onFailure();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        if (StopPlayerWhenPageStop.LIZ()) {
            build.LJJJJL(C1BCM.LJIIIZ((Aweme) aLambdaS513S0200000_40.l0));
            C1BCM.LJJI(0, (Aweme) aLambdaS513S0200000_40.l0);
        } else {
            build.LJJJJL(0);
        }
        build.setMute(true);
        build.setSpeed(1.0f);
        build.setLoop(true);
        if (!((VideoPlayerPresenter) aLambdaS513S0200000_40.l1).p) {
            build.LJIILJJIL(true);
        } else {
            build.LJJIIZ(true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) throws Resources.NotFoundException {
        IResolution iResolution = (IResolution) obj;
        if (iResolution != null) {
            FeedLVideoResolutionComponent feedLVideoResolutionComponent = (FeedLVideoResolutionComponent) aLambdaS513S0200000_40.l1;
            IResolution iResolution2 = (IResolution) aLambdaS513S0200000_40.l0;
            feedLVideoResolutionComponent.f9975m = iResolution2;
            feedLVideoResolutionComponent.n = iResolution;
            boolean zIsPlaying = feedLVideoResolutionComponent.a.feedPlayerContext().LJIIJJI().getPlayState().isPlaying();
            if (iResolution2 != iResolution) {
                feedLVideoResolutionComponent.a.feedPlayerContext().LJIIJJI().getConfigSetter().configResolution(iResolution);
                if (zIsPlaying) {
                    feedLVideoResolutionComponent.a.feedPlayerContext().LJIIJJI().resume();
                }
                IRelatedVideoService.Companion.get().LJIL(iResolution);
                if (feedLVideoResolutionComponent.f9975m != null) {
                    if (iResolution == IResolution.Auto) {
                        feedLVideoResolutionComponent.LJJZ(iResolution);
                    } else {
                        FragmentActivity fragmentActivityLJJLIIJ = feedLVideoResolutionComponent.LJJLIIJ();
                        String string = feedLVideoResolutionComponent.LJJLIIJ().getResources().getString(R.string.__res_0x7f111bfe);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{C20186113rs.LIZ(iResolution)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        feedLVideoResolutionComponent.j = C1319110kK2.LIZ(fragmentActivityLJJLIIJ, str);
                    }
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", feedLVideoResolutionComponent.getEventType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click");
            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(feedLVideoResolutionComponent.getCurrentAweme())));
            eventMapBuilderNewBuilder.appendParam("click_btn_name", StringsKt__StringsJVMKt.replace$default(C20186113rs.LIZ(iResolution), " ", "", false, 4, (Object) null));
            Aweme currentAweme = feedLVideoResolutionComponent.getCurrentAweme();
            if (currentAweme != null && C1693080u3D.LJIIJJI(currentAweme)) {
                ILongVideoPlusService.LIZ.getClass();
                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, feedLVideoResolutionComponent.getCurrentAweme(), null));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("scree_resolution_select_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedLVideoResolutionComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.resolution.FeedLVideoResolutionComponent$showResolutionPanel$1", "invoke", "(Lcom/ss/android/ugc/aweme/player/sdk/model/IResolution;)V", "0");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        Object[] respList = (Object[]) obj;
        Intrinsics.checkNotNullParameter(respList, "respList");
        C141I c141i = (C141I) aLambdaS513S0200000_40.l1;
        C141A c141a = (C141A) aLambdaS513S0200000_40.l0;
        c141i.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : respList) {
            if (obj2 instanceof C141T) {
                linkedHashMap.put(((C141T) obj2).LIZ, obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<C141R<Object>> it = c141i.LIZIZ.LIZ().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C141R<Object> next = it.next();
            SkyLightReq skyLightReqLJIILL = next.LJIILL();
            C141T c141t = (C141T) linkedHashMap.get(skyLightReqLJIILL);
            if (C141I.LIZ(next, c141a)) {
                arrayList.addAll(next.currentData());
            } else if (skyLightReqLJIILL != null && c141t != null) {
                C141B c141bLJIILIIL = next.LJIILIIL(skyLightReqLJIILL, c141t.LIZIZ, c141a);
                if (c141bLJIILIIL != null && c141bLJIILIIL.LJ == null && c141bLJIILIIL != null) {
                    arrayList.addAll(c141bLJIILIIL.LIZJ);
                } else {
                    arrayList.addAll(next.currentData());
                    if (c141bLJIILIIL != null) {
                    }
                }
                arrayList2.add(c141bLJIILIIL);
            }
            C141J.LIZ.getClass();
            if (C141J.LIZ() && next.LIZIZ() && next.hasMore()) {
                c141i.LIZIZ.LJFF(next);
                break;
            }
        }
        AnonymousClass1419.LIZ.getClass();
        AnonymousClass1419.LIZ(c141a, arrayList2, arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS513S0200000_40 r7, java.lang.Object r8) {
        /*
            android.view.View r8 = (android.view.View) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r2 = r7.l1
            X.14Ep r2 = (X.C20274414Ep) r2
            java.lang.Object r1 = r7.l0
            com.ss.ugc.aweme.LabelData r1 = (com.ss.ugc.aweme.LabelData) r1
            java.lang.String r0 = "produceParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.feed.settings.BillboardPopupSettings.LIZIZ
            if (r0 == 0) goto L5b
            if (r1 == 0) goto L5b
            java.lang.String r1 = r1.schema
            if (r1 == 0) goto L5b
            android.content.Context r3 = r2.LIZ
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r2.LIZIZ
            java.lang.String r2 = r0.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r1.length()
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r6 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r5 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r5.isFoldDevice()
            r4 = 3
            if (r0 == 0) goto L7c
            int r0 = r5.getFoldStatus()
            if (r0 == r4) goto L65
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14FY r0 = (X.C14FY) r0
            X.08We r0 = r0.LIZ()
            java.lang.String r1 = X.C2172008Wd.LIZ(r1, r2, r0)
        L54:
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r3, r1)
            r0.open()
        L5b:
            java.lang.Object r0 = r7.l1
            X.14Ep r0 = (X.C20274414Ep) r0
            X.C20274314Eo.LIZJ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L65:
            int r0 = r5.getFoldStatus()
            if (r0 != r4) goto L7c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14FY r0 = (X.C14FY) r0
            X.08We r0 = r0.LIZIZ()
            java.lang.String r1 = X.C2172008Wd.LIZ(r1, r2, r0)
            goto L54
        L7c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            boolean r0 = r6.LIZIZ()
            if (r0 != 0) goto L9c
            boolean r0 = r6.isPad()
            if (r0 == 0) goto L9c
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14FY r0 = (X.C14FY) r0
            X.08We r0 = r0.LJFF()
            java.lang.String r1 = X.C2172008Wd.LIZ(r1, r2, r0)
            goto L54
        L9c:
            boolean r0 = r6.isInPadLandscapeMode()
            if (r0 == 0) goto Lb3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14FY r0 = (X.C14FY) r0
            X.08We r0 = r0.LJ()
            java.lang.String r1 = X.C2172008Wd.LIZ(r1, r2, r0)
            goto L54
        Lb3:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.settings.WeeklyRecommendPopupConfigSettings.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14FY r0 = (X.C14FY) r0
            X.08We r0 = r0.LIZJ()
            java.lang.String r1 = X.C2172008Wd.LIZ(r1, r2, r0)
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS513S0200000_40.invoke$24(kotlin.jvm.internal.ALambdaS513S0200000_40, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        String str;
        LogPbBean logPb;
        Integer numValueOf;
        List<Aweme> items;
        Aweme aweme;
        FeedItemList feedItemList = (FeedItemList) obj;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1487 anonymousClass1487 = AnonymousClass1477.r;
        String imprId = null;
        if (anonymousClass1487 != null) {
            FeedItemList data = ((FeedShareHostRecommendModel) aLambdaS513S0200000_40.l1).getData();
            if (data != null && (items = data.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
                numValueOf = Integer.valueOf(aweme.getAwemeType());
            } else {
                numValueOf = null;
            }
            anonymousClass1487.LIZIZ(numValueOf);
        }
        if (!C147P.c) {
            C147P.g = SystemClock.elapsedRealtime();
        }
        FeedShareHostRecommendModel feedShareHostRecommendModel = (FeedShareHostRecommendModel) aLambdaS513S0200000_40.l1;
        feedShareHostRecommendModel.mIsLoading = false;
        feedShareHostRecommendModel.handleData(feedItemList);
        C202557147k c202557147k = (C202557147k) aLambdaS513S0200000_40.l0;
        if (c202557147k != null) {
            str = c202557147k.LIZJ;
        } else {
            str = null;
        }
        c202557147k.getClass();
        if (feedItemList != null && (logPb = feedItemList.getLogPb()) != null) {
            imprId = logPb.getImprId();
        }
        C19273010Ll.LJ("fetch_aweme", str, "host", null, imprId, null);
        List<InterfaceC410620Fwf> list = ((FeedShareHostRecommendModel) aLambdaS513S0200000_40.l1).mNotifyListeners;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC410620Fwf) it.next()).onSuccess();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        DmtStatusView dmtStatusView;
        boolean z = true;
        if (!((ArrayList) ((C554370Lhw) obj).LIZIZ).isEmpty()) {
            ListenAwemeRefreshLayout listenAwemeRefreshLayout = ((ListenAwemeFragment) aLambdaS513S0200000_40.l1).f;
            if (listenAwemeRefreshLayout != null) {
                listenAwemeRefreshLayout.setVisibility(0);
            }
            if (((AbstractC20195513tO) aLambdaS513S0200000_40.l0).a.LIZ && Intrinsics.areEqual(((ListenAwemeFragment) aLambdaS513S0200000_40.l1).zV().a.a, "homepage_hot")) {
                ((AbstractC20195513tO) aLambdaS513S0200000_40.l0).a.LIZ = false;
            }
            if (((Boolean) ListenStatusViewAnimLeakFix.LIZ.getValue()).booleanValue() && (dmtStatusView = ((ListenAwemeFragment) aLambdaS513S0200000_40.l1).h) != null) {
                dmtStatusView.reset();
            }
        }
        ((ListenAwemeFragment) aLambdaS513S0200000_40.l1).vV();
        ListenAwemeRefreshLayout listenAwemeRefreshLayout2 = ((ListenAwemeFragment) aLambdaS513S0200000_40.l1).f;
        if (listenAwemeRefreshLayout2 != null) {
            AbstractC20195513tO abstractC20195513tO = (AbstractC20195513tO) aLambdaS513S0200000_40.l0;
            if (!abstractC20195513tO.a.LIZ && !abstractC20195513tO.w.LIZIZ()) {
                z = false;
            }
            listenAwemeRefreshLayout2.setEnableRefresh(z);
        }
        ListenAwemeRefreshLayout listenAwemeRefreshLayout3 = ((ListenAwemeFragment) aLambdaS513S0200000_40.l1).f;
        if (listenAwemeRefreshLayout3 != null) {
            listenAwemeRefreshLayout3.LIZIZ(((AbstractC20195513tO) aLambdaS513S0200000_40.l0).w.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) throws JSONException {
        Room room;
        InterfaceC20267714Ca interfaceC20267714Ca;
        InterfaceC20267714Ca interfaceC20267714Ca2;
        JSONObject jSONObjectOptJSONObject;
        ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap;
        InterfaceC20267714Ca interfaceC20267714Ca3;
        Map map = (Map) ((C941030aUE) obj).data;
        if (map != null && (room = (Room) map.get(String.valueOf(((LiveStatusPushEvent) aLambdaS513S0200000_40.l0).a))) != null) {
            UserSearchServiceV2 userSearchServiceV2 = UserSearchServiceV2.LIZ;
            UserSearchServiceV2.LIZLLL().put(Long.valueOf(((LiveStatusPushEvent) aLambdaS513S0200000_40.l0).a), room);
            ConcurrentHashSet concurrentHashSet = (ConcurrentHashSet) aLambdaS513S0200000_40.l1;
            LiveStatusPushEvent liveStatusPushEvent = (LiveStatusPushEvent) aLambdaS513S0200000_40.l0;
            Iterator it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                C14CZ c14cz = (C14CZ) it.next();
                long j = liveStatusPushEvent.a;
                if (j != c14cz.LIZJ && j > 0) {
                    c14cz.LIZJ = j;
                    JSONObject jSONObject = c14cz.LIZ;
                    try {
                        if (jSONObject.has("user_info")) {
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_info");
                            if (jSONObjectOptJSONObject2 != null) {
                                jSONObjectOptJSONObject2.put("room_id", liveStatusPushEvent.a);
                                jSONObjectOptJSONObject2.put("room_id_str", String.valueOf(liveStatusPushEvent.a));
                                jSONObject.put("user_info", jSONObjectOptJSONObject2);
                                ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap2 = UserSearchServiceV2.LIZLLL;
                                if (concurrentHashMap2 != null && (interfaceC20267714Ca = concurrentHashMap2.get(c14cz.LIZIZ.LIZ)) != null) {
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                    interfaceC20267714Ca.LLLLIIL(1, room, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, c14cz.LIZIZ);
                                }
                            }
                        } else {
                            if (jSONObject.has("user_list")) {
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_list");
                                if (jSONArrayOptJSONArray != null) {
                                    int length = jSONArrayOptJSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                        if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("user_info")) != null) {
                                            jSONObjectOptJSONObject.put("room_id", liveStatusPushEvent.a);
                                            jSONObjectOptJSONObject.put("room_id_str", String.valueOf(liveStatusPushEvent.a));
                                            jSONObject2.put("user_info", jSONObjectOptJSONObject);
                                        }
                                    }
                                    jSONObject.put("user_list", jSONArrayOptJSONArray);
                                    ConcurrentHashMap<String, InterfaceC20267714Ca> concurrentHashMap3 = UserSearchServiceV2.LIZLLL;
                                    if (concurrentHashMap3 != null && (interfaceC20267714Ca2 = concurrentHashMap3.get(c14cz.LIZIZ.LIZ)) != null) {
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                                        interfaceC20267714Ca2.LLLLIIL(1, room, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, c14cz.LIZIZ);
                                    }
                                }
                            } else {
                                String json = SerializeUtilKt.toJson(room);
                                if (json != null && json.length() != 0 && (concurrentHashMap = UserSearchServiceV2.LIZLLL) != null && (interfaceC20267714Ca3 = concurrentHashMap.get(c14cz.LIZIZ.LIZ)) != null) {
                                    interfaceC20267714Ca3.LLLLIIL(1, room, json, c14cz.LIZIZ);
                                }
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.se.UserSearchServiceV2$UserCheckLiveCallbackWrapper$onReceiveMsg$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReceiveMsg_Error +e=");
                        sb.append(e);
                        ALogger.d("UserSearchServiceV2", StringBuilderCache.release(sb));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS513S0200000_40 aLambdaS513S0200000_40, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MutableLiveData<Boolean> mutableLiveData = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZIZ;
            Boolean value = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).f.getValue();
            if (value == null) {
                value = Boolean.FALSE;
            }
            mutableLiveData.setValue(value);
            NextLiveData<Boolean> nextLiveData = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZLLL;
            Boolean value2 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).p.getValue();
            if (value2 == null) {
                value2 = Boolean.FALSE;
            }
            nextLiveData.setValue(value2);
            NextLiveData<Boolean> nextLiveData2 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJ;
            Boolean value3 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).o.getValue();
            if (value3 == null) {
                value3 = Boolean.FALSE;
            }
            nextLiveData2.setValue(value3);
            MutableLiveData<Boolean> mutableLiveData2 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZJ;
            Boolean value4 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).e.getValue();
            if (value4 == null) {
                value4 = Boolean.FALSE;
            }
            mutableLiveData2.setValue(value4);
            NextLiveData<Boolean> nextLiveData3 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJFF;
            Boolean value5 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).f10125m.getValue();
            if (value5 == null) {
                value5 = Boolean.FALSE;
            }
            nextLiveData3.setValue(value5);
            NextLiveData<Boolean> nextLiveData4 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJI;
            Boolean value6 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).n.getValue();
            if (value6 == null) {
                value6 = Boolean.FALSE;
            }
            nextLiveData4.setValue(value6);
        } else {
            MutableLiveData<Boolean> mutableLiveData3 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZIZ;
            Boolean value7 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).e.getValue();
            if (value7 == null) {
                value7 = Boolean.FALSE;
            }
            mutableLiveData3.setValue(value7);
            NextLiveData<Boolean> nextLiveData5 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZLLL;
            Boolean value8 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).f10125m.getValue();
            if (value8 == null) {
                value8 = Boolean.FALSE;
            }
            nextLiveData5.setValue(value8);
            NextLiveData<Boolean> nextLiveData6 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJ;
            Boolean value9 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).n.getValue();
            if (value9 == null) {
                value9 = Boolean.FALSE;
            }
            nextLiveData6.setValue(value9);
            MutableLiveData<Boolean> mutableLiveData4 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LIZJ;
            Boolean value10 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).f.getValue();
            if (value10 == null) {
                value10 = Boolean.FALSE;
            }
            mutableLiveData4.setValue(value10);
            NextLiveData<Boolean> nextLiveData7 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJFF;
            Boolean value11 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).p.getValue();
            if (value11 == null) {
                value11 = Boolean.FALSE;
            }
            nextLiveData7.setValue(value11);
            NextLiveData<Boolean> nextLiveData8 = ((BaseDataFlowViewModel.EnableReserveStatusSet) aLambdaS513S0200000_40.l0).LJI;
            Boolean value12 = ((BaseDataFlowViewModel) aLambdaS513S0200000_40.l1).o.getValue();
            if (value12 == null) {
                value12 = Boolean.FALSE;
            }
            nextLiveData8.setValue(value12);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(ListenAwemeFragment listenAwemeFragment, AbstractC20195513tO abstractC20195513tO, int i) {
        super(1);
        this.$t = i;
        this.l1 = listenAwemeFragment;
        this.l0 = abstractC20195513tO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(MiniAppLandingPageActivity miniAppLandingPageActivity, MiniAppGuidancePopupInfo miniAppGuidancePopupInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = miniAppLandingPageActivity;
        this.l0 = miniAppGuidancePopupInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FeedBottomBtnTemplatePresenter feedBottomBtnTemplatePresenter, TriggerStrategy triggerStrategy, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedBottomBtnTemplatePresenter;
        this.l0 = triggerStrategy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C14EZ c14ez, C14EW c14ew, int i) {
        super(1);
        this.$t = i;
        this.l1 = c14ez;
        this.l0 = c14ew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS513S0200000_40(C141I c141i, C141I c141i2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c141i;
        this.l0 = c141i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(View view, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(FollowSkyLightLiveBiz followSkyLightLiveBiz, C141A c141a, int i) {
        super(1);
        this.$t = i;
        this.l1 = followSkyLightLiveBiz;
        this.l0 = c141a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS513S0200000_40(C20274414Ep c20274414Ep, LabelData labelData, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20274414Ep;
        this.l0 = labelData;
    }
}
