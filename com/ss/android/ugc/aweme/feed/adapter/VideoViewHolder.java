package com.ss.android.ugc.aweme.feed.adapter;

import X.C028G;
import X.C02Q0;
import X.C03VX;
import X.C09EF;
import X.C0I7C;
import X.C1007540cDV;
import X.C1021150cZS;
import X.C1025120cfr;
import X.C1025420cgL;
import X.C1046100dDh;
import X.C1073000dv5;
import X.C1081320e8V;
import X.C10XR;
import X.C1232430i4E;
import X.C1233220i5V;
import X.C1256280igh;
import X.C1263390isA;
import X.C1275350jBS;
import X.C1278390jGM;
import X.C1288880jXH;
import X.C1288900jXJ;
import X.C1288910jXK;
import X.C1289160jXj;
import X.C1289190jXm;
import X.C1289510jYI;
import X.C1289590jYQ;
import X.C1318760kJT;
import X.C1328480kZ9;
import X.C1339200kqR;
import X.C1343770kxo;
import X.C1347510l3q;
import X.C1349370l6q;
import X.C1365010lW4;
import X.C1399860mQH;
import X.C1404830mYI;
import X.C1405240mYx;
import X.C14BS;
import X.C1652710t06;
import X.C1652770t0C;
import X.C1652880t0N;
import X.C1652910t0Q;
import X.C1652920t0R;
import X.C1652980t0X;
import X.C1652990t0Y;
import X.C1653010t0a;
import X.C1653020t0b;
import X.C1653030t0c;
import X.C1653150t0o;
import X.C1653190t0s;
import X.C1653210t0u;
import X.C1653500t1N;
import X.C1653930t24;
import X.C1653940t25;
import X.C1653950t26;
import X.C1654600t39;
import X.C1655100t3x;
import X.C1655150t42;
import X.C1655810t56;
import X.C1666620tMX;
import X.C1667410tNo;
import X.C1669240tQl;
import X.C1670050tS4;
import X.C1670170tSG;
import X.C1670260tSP;
import X.C1672530tW4;
import X.C1672810tWW;
import X.C1690660tzJ;
import X.C1700920uFr;
import X.C1965407g9;
import X.C1965507gA;
import X.C1975207hj;
import X.C1975607hn;
import X.C1FOT;
import X.C1ISK;
import X.C20058113Tk;
import X.C20210913vs;
import X.C20279914Gs;
import X.C2081007yn;
import X.C2138308Je;
import X.C21621719cq;
import X.C21629419e5;
import X.C21629519e6;
import X.C2224308go;
import X.C2253641D2p;
import X.C2397141Ilx;
import X.C335101Bq;
import X.C462270Hxm;
import X.C551790Ldm;
import X.C780160UcF;
import X.C780180UcH;
import X.C791790Uv0;
import X.C807040VeV;
import X.C832690Wem;
import X.C832710Weo;
import X.C927780a8r;
import X.C927850a8y;
import X.C927860a8z;
import X.C943920aYt;
import X.C962470b2o;
import X.InterfaceC1384330m1E;
import X.InterfaceC1652660t01;
import X.InterfaceC1652670t02;
import X.InterfaceC1652680t03;
import X.InterfaceC1652700t05;
import X.InterfaceC1652750t0A;
import X.InterfaceC1652900t0P;
import X.InterfaceC1653220t0v;
import X.InterfaceC1653480t1L;
import X.InterfaceC1653550t1S;
import X.InterfaceC1653790t1q;
import X.InterfaceC1658650t9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1668730tPw;
import X.InterfaceC1970007gt;
import X.InterfaceC20176913qO;
import X.InterfaceC202564147r;
import X.InterfaceC2195308c8;
import X.InterfaceC2238708j8;
import X.InterfaceC816100Vt7;
import X.InterfaceC816400Vtb;
import X.InterfaceC860803Hv;
import X.InterfaceC928600aAB;
import X.RunnableC1013340cMr;
import X.RunnableC780560Uct;
import X.ViewOnLayoutChangeListenerC832880Wf5;
import Y.ACallableS415S0100000_28;
import Y.AObjectS331S0200000_19;
import Y.AObjectS40S0000000_33;
import Y.AObjectS487S0100000_4;
import Y.AObjectS499S0100000_19;
import Y.AObjectS512S0100000_33;
import Y.ARunnableS165S0200000_33;
import Y.ARunnableS369S0100000_33;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.FeedSlideSource;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeQuickModuleDegradeExp;
import com.ss.android.ugc.aweme.entertainment.ab.PlayletStartOptExp;
import com.ss.android.ugc.aweme.experiment.VideoSnapshotExp;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.common.DynamicVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.adapter.playable.PlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatisticsBackup;
import com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams;
import com.ss.android.ugc.aweme.feed.model.CommentSlidesPhotosParams;
import com.ss.android.ugc.aweme.feed.model.CommentVideoCaptionParams;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.pick.DefaultRootModulePicker;
import com.ss.android.ugc.aweme.feed.pick.HolderObserver;
import com.ss.android.ugc.aweme.feed.pick.IHolderObserver;
import com.ss.android.ugc.aweme.feed.pick.IRootModulePicker;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.RegularAlphaOverlappingRenderOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideMobEvent;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPostRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.StoryRootModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extension.FeedConfigExt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.ModulePreferenceExp;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.utils.SlidePhase;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.slo.VideoClientShowAndroidAB;
import com.ss.android.ugc.aweme.feed.slo.VideoClientShowFixAb;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.feed.ui.AwemeIntroInfoLayout;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.feed.widget.VideoPinchViewContainer;
import com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder;
import com.ss.android.ugc.aweme.flux.core.data.FluxComponentIntent;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.fps.DropFrameSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.main.screenburn.ScreenInBurnManageServiceImpl;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.service.PlayMessageScheduler;
import com.ss.android.ugc.aweme.service.ScreenInBurnManageService;
import com.ss.android.ugc.aweme.services.SurfaceSnapShotService;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.specact.interactVideo.InteractVideoService;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class VideoViewHolder extends BaseFeedVideoViewHolder {
    public static final WeakHashMap<Context, WeakContainer<VideoViewHolder>> V3 = new WeakHashMap<>();
    public static boolean b4 = false;
    public LinearLayout A;
    public ViewGroup B;
    public FrameLayout C;
    public FeedPlayerPresenter C1;
    public boolean C2;
    public final C1652920t0R C3;
    public VideoPinchViewContainer D;
    public VideoPinchViewContainer E;
    public View F;
    public C10XR G;
    public QPlayVM G2;
    public final C1653210t0u G3;
    public Runnable H;
    public FeedItemFragmentVM H0;
    public final VideoViewHolderProducerParams H1;
    public final VideoItemParams H2;
    public final C927850a8y H3;
    public final Context I;

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC2238708j8<C21629419e5> f9779J;
    public boolean K;
    public JSONObject L;
    public C1655810t56 L0;
    public FeedRootModule L1;
    public final Fragment M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f9780O;
    public final C20279914Gs P;
    public IFeedSlidesPhotosVM P0;
    public int P1;
    public final C1652880t0N P2;
    public final Map<Class<? extends InterfaceC1970007gt>, InterfaceC1970007gt> P3;
    public boolean Q;
    public int R;
    public final InterfaceC928600aAB S;
    public String T;
    public boolean T1;
    public final C1652990t0Y T2;
    public final BaseFeedPageParams U;
    public final int V;
    public C1025420cgL V0;
    public long V1;
    public final C1653030t0c V2;
    public final InterfaceC816400Vtb W;

    /* renamed from: X, reason: collision with root package name */
    public final AsyncQUIManager f9781X;

    /* renamed from: Y, reason: collision with root package name */
    public final QUIManager f9782Y;
    public FluxComponentBuilder Z;
    public QGroupPresenter b1;
    public final C1655150t42 b2;
    public String eventType;
    public final View g1;
    public final C1652910t0Q g2;
    public Aweme mAweme;
    public LegacyParams mLegacyParams;
    public final C1653020t0b o3;
    public final InterfaceC1652700t05 p1;
    public final int p2;
    public final FeedConfigExt q;
    public final List<InterfaceC1652660t01> r;
    public final InterfaceC1652670t02 s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC1652680t03 f9783t;
    public Disposable u;
    public boolean u1;
    public final IRootModulePicker u2;
    public C1670050tS4 v;
    public boolean v1;
    public final IHolderObserver v2;
    public FrameLayout w;
    public PenetrateTouchRelativeLayout x;
    public boolean x1;
    public final QUIManager x2;
    public FrameLayout y;
    public boolean y1;
    public C2224308go y2;
    public MultiSegmentMaskView z;

    public void LJJJJJ(ViewGroup viewGroup) {
    }

    public void LJJJJZ() {
    }

    public boolean LJJLIIIJL() {
        return false;
    }

    public List<QUIModule> getDynamicModules() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final List<InterfaceC1652660t01> LJIJJLI() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final View LJJ() {
        return this.F;
    }

    public Aweme LJJJLIIL() {
        return this.mAweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public Aweme getAweme() {
        return this.mAweme;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        return this.I;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final C1655810t56 getFeedFamiliarVM() {
        return this.L0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedSlidesPhotosVM getFeedSlidesPhotosVM() {
        return this.P0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC2195308c8 getFeedUGView() {
        return this.C3;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final FeedItemFragmentVM getFeedVM() {
        return this.H0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public VideoItemParams getVideoItemParams() {
        return this.H2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1653220t0v getVideoPlayerView() {
        return this.G3;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onStop() {
        C1289590jYQ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final BaseFeedPlayerView LJIILIIL() {
        return super.LJIILIIL();
    }

    public AsyncQUIManager LJJJJIZL() {
        return new AsyncQUIManager();
    }

    public C20279914Gs LJJLIIIJILLIZJL() {
        return new C20279914Gs();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final InterfaceC1668730tPw getCommerceDelegate() {
        return this.H2.commerceDelegate;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handlePageResume() {
        this.s.handlePageResume();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final boolean isInDislikeMode() {
        return this.H2.LJJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            return aweme.getAwemeType();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final String hashOfVideoView() {
        BaseFeedPlayerView baseFeedPlayerView = this.k;
        if (baseFeedPlayerView != null) {
            return String.valueOf(baseFeedPlayerView.hashCode());
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPreScrolled() {
        this.H0.x5.postValue(Boolean.TRUE);
    }

    private QPlayVM LJJJLL() {
        if (this.M.getActivity() == null) {
            return null;
        }
        QPlayVM qPlayVM = this.G2;
        if (qPlayVM != null) {
            return qPlayVM;
        }
        QPlayVM qPlayVM2 = (QPlayVM) ViewModelProviders.of(this.M).get(QPlayVM.class);
        this.G2 = qPlayVM2;
        return qPlayVM2;
    }

    public static boolean LJJLIIJ() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final String LJIILJJIL() {
        if (this.U.LIZIZ() == null) {
            return "";
        }
        return this.U.LIZIZ();
    }

    public final void LJJJJL() {
        C1653940t25.LIZ(this.A);
        LJJIJ(false, new int[]{R.id.ikv, R.id.nv7, R.id._4lb_res_0x7f0ac672, R.id._4le_res_0x7f0ac675, R.id._4ld_res_0x7f0ac674});
    }

    public final void LJL() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "stopPlayAnimation");
            this.H0.f10066m.setValue("stopPlayAnimation");
        }
    }

    public final void LJLIIL() {
        this.C3.tryDismissInteractStickerPop();
        Runnable runnable = this.H;
        if (runnable != null) {
            Worker.cancelMain(runnable);
            this.H = null;
            return;
        }
        C10XR c10xr = this.G;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
            this.G = null;
        }
    }

    public void LJLIL() throws JSONException {
        this.W.LJ(new AObjectS499S0100000_19(this, 7));
        this.f9782Y.unbind(StoryRootModule.class);
        QUIManager qUIManager = this.x2;
        if (qUIManager != null) {
            qUIManager.unbind(FeedPostRootModule.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedViewHolder getCurrentViewHolder() {
        Iterator<InterfaceC1652660t01> it = this.r.iterator();
        while (it.hasNext()) {
            IFeedViewHolder iFeedViewHolderLJIJJ = it.next().LJIJJ();
            if (iFeedViewHolderLJIJJ != null) {
                return iFeedViewHolderLJIJJ;
            }
        }
        return this.s.getCurrentViewHolder();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        if (!AggregatedPlayerRefactorExperiment.LIZJ(this)) {
            if (this.s.LJFF()) {
                return this.s.getFeedPlayerView();
            }
            return this.H3;
        }
        return super.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getFromAweme() {
        Aweme aweme = getAweme();
        if (TextUtils.equals(LJIILJJIL(), "homepage_hot") && aweme != null) {
            return aweme.getFromAweme();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final String getOriginRequestId() {
        if (TextUtils.equals(LJIILJJIL(), "homepage_follow")) {
            return this.T;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onInstantiateItem() {
        this.s.onInstantiateItem();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onInstantiateItem();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPanelHandlePageResume() {
        this.a.bl1(null, "on_panel_handle_page_resume");
        this.H0.W.postValue(Boolean.TRUE);
    }

    public void onResume() {
        this.s.onResume();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onResume();
        }
    }

    public void LJJIJLIJ() {
        if (this.x2 == null || !C791790Uv0.LIZ(getVideoItemParams(), this)) {
            return;
        }
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_post_time_degrade", new AObjectS487S0100000_4(this, 2));
        } else {
            C1233220i5V.LIZ("enable_post_time_degrade", new AObjectS487S0100000_4(this, 4));
        }
    }

    public void LJJIZ() {
        if (!this.u1) {
            LJJIJIIJIL();
        }
        if (this.s.LJFF()) {
            this.s.LJI(this.a, this.b);
            this.s.LIZ();
        }
        Iterator<InterfaceC1652660t01> it = this.r.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ()) {
                return;
            }
        }
        LJJIJLIJ();
    }

    public FrameLayout LJJJLZIJ() {
        if (this instanceof AntiAddictionViewHolder) {
            if (this.E == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.ius);
                this.E = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.tko);
            }
            return this.E;
        }
        return this.D;
    }

    public final void LJJLIIIJ() {
        if (this.z != null) {
            if (this.eventType.equals("inside_flashback") || this.eventType.equals("comment_board") || "record_inspire_detail".equals(this.eventType) || this.e) {
                this.z.setVisibility(8);
            }
        }
    }

    public final boolean LJJLIIIJJI() {
        C1655810t56 c1655810t56 = this.L0;
        if (c1655810t56 == null) {
            return false;
        }
        Aweme value = c1655810t56.C.getValue();
        Aweme wrappedOriginalAweme = getWrappedOriginalAweme();
        if (value == null || wrappedOriginalAweme == null) {
            return false;
        }
        return TextUtils.equals(value.getAid(), wrappedOriginalAweme.getAid());
    }

    public final void LJJZ() {
        Aweme wrappedOriginalAweme;
        C1318760kJT c1318760kJT = this.a;
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Boolean.TRUE, "startPlayAnimation");
            feedItemFragmentVM.f10066m.postValue("startPlayAnimation");
        }
        if (!C1670170tSG.LJ(this.mAweme) && (wrappedOriginalAweme = getWrappedOriginalAweme()) != null) {
            int i = this.V;
            boolean zLJJJJLL = this.H2.LJJJJLL();
            LJIILJJIL();
            VideoItemParams videoItemParams = this.H2;
            wrappedOriginalAweme.getAid();
            C1670170tSG.LJI(i, zLJJJJLL, C1670170tSG.LIZLLL(videoItemParams), this.H0);
        }
    }

    public FrameLayout getPlayViewContainer() {
        if (this instanceof AntiAddictionViewHolder) {
            if (this.E == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.ius);
                this.E = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.tko);
            }
            return this.E;
        }
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public int getViewHolderType() {
        int i = this.p2;
        if (i == 43) {
            return i;
        }
        if (this.s.LJFF()) {
            return this.s.getViewHolderType();
        }
        if (!this.f9783t.LIZLLL()) {
            return 0;
        }
        return this.f9783t.getViewHolderType();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getWrappedOriginalAweme() {
        Iterator<InterfaceC1652660t01> it = this.r.iterator();
        while (it.hasNext()) {
            Aweme awemeLJIJI = it.next().LJIJI();
            if (awemeLJIJI != null) {
                return awemeLJIJI;
            }
        }
        if (this.s.LJFF()) {
            return this.s.getWrappedOriginalAweme();
        }
        if (this.f9783t.LIZLLL()) {
            return this.f9783t.getWrappedOriginalAweme();
        }
        return getOriginalAweme();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPageSelected() {
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "on_viewpager_page_selected");
            this.H0.s.setValue(Boolean.TRUE);
        }
        if (!VideoViewHolderExtendAb.LIZ()) {
            if (NunkiOptAB.LIZ()) {
                NunkiKt.LIZJ("enable_poi_card_degrade", new AObjectS512S0100000_33(this, 0));
            } else {
                C1233220i5V.LIZ("enable_poi_card_degrade", new AObjectS512S0100000_33(this, 1));
            }
        }
        this.s.onPageSelected();
        this.f9783t.onPageSelected();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onPause() {
        this.C3.tryDismissInteractStickerPop();
        this.a.bl1(null, "video_on_pause");
        this.H0.S.setValue(Boolean.TRUE);
        this.s.onPause();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public boolean stopSamplePlayProgressWhenPlayCompleted() {
        if (this instanceof AntiAddictionViewHolder) {
            return false;
        }
        if (this.f9783t.LIZLLL()) {
            return this.f9783t.stopSamplePlayProgressWhenPlayCompleted();
        }
        if (FeedPinchService.INSTANCE.getSpeedService().LJIIJJI(this.mAweme, getWrappedOriginalAweme(), LJIILJJIL())) {
            return false;
        }
        return IFeedViewHolder.CC.$default$stopSamplePlayProgressWhenPlayCompleted(this);
    }

    public void LJJIJIL() {
        StoryRootModule storyRootModule = new StoryRootModule(this.C, this.F, this.mLegacyParams);
        LJJIFFI(storyRootModule, getPlayViewContainer(), this.H2, this.C);
        this.b1 = this.j.LJIIJJI();
        this.s.LJ(this.k);
        this.f9783t.LJ(this.a);
        this.f9783t.LIZ();
        this.f9782Y.init(storyRootModule, this.I);
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.al1("feed_internal_event", this, false);
        }
    }

    public final int LJJJJLI() {
        if (this.U.LIZ() == 2) {
            String strLJIILJJIL = LJIILJJIL();
            if (!TextUtils.isEmpty(strLJIILJJIL) && (strLJIILJJIL.equals("personal_homepage") || strLJIILJJIL.equals("trends") || strLJIILJJIL.equals("collection_video") || strLJIILJJIL.equals("privacy_album") || strLJIILJJIL.equals("message"))) {
                return 4;
            }
        }
        if (!(this instanceof AntiAddictionViewHolder)) {
            return 0;
        }
        return 4;
    }

    public void LJJLJ() {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1652660t01) it.next()).LJIJJLI(this.H3.getVideoView())) {
                return;
            }
        }
        int iLJJJZ = LJJJZ(this.H2);
        if (C03VX.LIZ(this.mAweme)) {
            this.P.LJIIL(this.I, this.mAweme, this.H3.getVideoView(), LJJJZ(this.H2), LJIILJJIL());
        } else {
            this.P.LJIJJ(this.I, this.mAweme, this.H3.getVideoView(), null, iLJJJZ, LJJLIIIIJ(this.H2), LJIILJJIL());
        }
    }

    public final void LJLILLLLZI() {
        Aweme aweme = this.mAweme;
        BaseFeedPageParams baseFeedPageParams = this.U;
        this.L = C09EF.LIZ(this.d, baseFeedPageParams.LIZLLL(), aweme, baseFeedPageParams.LIZIZ());
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS369S0100000_33(this, 2), true));
        this.H2.LJLLLL(this.L);
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJIIZILJ(this.L);
        }
    }

    public void doAdaptation() {
        if (this.x != null && this.mAweme != null) {
            this.H0.r5.setValue(Boolean.TRUE);
            this.H0.getDoAdaptation().postValue(1);
            if (C03VX.LIZ(this.mAweme)) {
                this.P.LJIIL(this.I, this.mAweme, this.H3.getVideoView(), LJJJZ(this.H2), LJIILJJIL());
            } else {
                this.H0.q5.setValue(1);
            }
        }
        this.s.doAdaptation();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJIJ(this.P);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onDestroyView() {
        super.onDestroyView();
        if (this.M.getActivity() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.M.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.c);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        unBind();
        Runnable runnable = this.H;
        if (runnable != null) {
            Worker.cancelMain(runnable);
            this.H = null;
        }
        C10XR c10xr = this.G;
        if (c10xr != null) {
            c10xr.LJIIJ();
            this.G = null;
        }
        this.mLegacyParams.LIZ();
        this.s.onDestroyView();
        this.f9783t.onDestroyView();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onDestroy();
        }
        this.v2.onDestroy();
        FluxComponentBuilder fluxComponentBuilder = this.Z;
        if (fluxComponentBuilder != null) {
            fluxComponentBuilder.LIZ().Zk1(FluxComponentIntent.VideoViewHolderDestroy.INSTANCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onExitGuestMode() {
        this.H2.LJLIIL(true);
        this.H2.isBasicMode = false;
        C1278390jGM.LIZJ("VideoViewHolder", "onExitGuestMode unbind FeedRootModule");
        this.f9781X.LJI(this.u2.LIZJ(this.H2));
        FluxComponentBuilder fluxComponentBuilder = this.Z;
        if (fluxComponentBuilder != null) {
            fluxComponentBuilder.LIZ().Zk1(new FluxComponentIntent.ViewHolderUnBind(fluxComponentBuilder.LIZJ));
        }
        LJJIZ();
        this.v1 = true;
        bind(getAweme());
        QLiveData<Boolean> qLiveData = this.H0.a;
        Boolean bool = Boolean.TRUE;
        qLiveData.setValue(bool);
        this.H0.b.setValue(bool);
        this.v1 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewHolderDataChanged() {
        /*
            r2 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt r1 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LIZ
            java.lang.String r0 = r0.getAid()
            r1.getClass()
            boolean r0 = com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt.LIZJ(r0)
            if (r0 != 0) goto L31
        L13:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onViewHolderSelected: 触发兜底封面："
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            if (r0 != 0) goto L53
            java.lang.String r0 = ""
        L22:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r2.H0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.s5
            java.lang.String r0 = "onViewHolderSelected"
            r1.postValue(r0)
        L31:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.search.MixFlowParam r0 = r0.mixFlowParam
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.mix.service.IMixHelperService r1 = X.C1698990uCk.LIZ()
            androidx.fragment.app.Fragment r0 = r2.M
            boolean r0 = r1.LIZIZ(r0)
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.model.BaseFeedPageParams r1 = r2.U
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.mAweme
            com.ss.android.ugc.aweme.search.MixFlowParam r0 = r0.mixFlowParam
            java.lang.String r0 = r0.getEventType()
            r1.LJIIL(r0)
        L52:
            return
        L53:
            java.lang.CharSequence r0 = X.C1667410tNo.LIZ(r0)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.onViewHolderDataChanged():void");
    }

    public final void LJJIJIIJIL() {
        C1288910jXK c1288910jXKLIZ;
        FeedRootModule feedRootModuleLIZ = this.u2.LIZ(this.F, LJJJJLI(), LJJJIL(), this.mLegacyParams, this.C, this.U, this.H2);
        this.L1 = feedRootModuleLIZ;
        feedRootModuleLIZ.q = this.U.LIZ();
        feedRootModuleLIZ.r = LJIILJJIL();
        feedRootModuleLIZ.p = feedRootModuleLIZ.i.LJJJ;
        feedRootModuleLIZ.k = getDynamicModules();
        ARunnableS369S0100000_33 aRunnableS369S0100000_33 = new ARunnableS369S0100000_33(this, 1);
        if (PhotosService.LIZIZ.LJJIIZ(this.H1.LJIIL.getId()) && PhotoFirstLaunchOptAB2.LIZ().getMusicDelay()) {
            ThreadUtils.getMainThreadHandler().post(aRunnableS369S0100000_33);
        } else {
            aRunnableS369S0100000_33.run();
        }
        this.b1 = this.j.LJIIJJI();
        InterfaceC816100Vt7 interfaceC816100Vt7 = new InterfaceC816100Vt7() { // from class: X.0t09
            @Override // X.InterfaceC816100Vt7
            public final View getVideoView() {
                return VideoViewHolder.LJJIIJZLJL(this.LIZ);
            }
        };
        FrameLayout frameLayout = this.w;
        feedRootModuleLIZ.n = interfaceC816100Vt7;
        feedRootModuleLIZ.o = frameLayout;
        this.W.LIZJ(new AObjectS331S0200000_19(this, feedRootModuleLIZ, 0));
        if (!C1653500t1N.LIZIZ) {
            C1288900jXJ c1288900jXJLIZ = C1288880jXH.LIZ();
            if (c1288900jXJLIZ != null && c1288900jXJLIZ.LIZIZ() && (c1288910jXKLIZ = c1288900jXJLIZ.LIZ()) != null) {
                int iLIZIZ = c1288910jXKLIZ.LIZIZ();
                int iLIZ = c1288910jXKLIZ.LIZ();
                int iLIZJ = c1288910jXKLIZ.LIZJ();
                int iLIZLLL = c1288910jXKLIZ.LIZLLL();
                C1653500t1N.LIZJ = iLIZ;
                C1653500t1N.LIZLLL = iLIZJ;
                C1653500t1N.LJ = iLIZLLL;
                C1653500t1N.LIZ(iLIZIZ);
                C1653500t1N.LJFF.sendEmptyMessageDelayed(1000, iLIZ);
            }
            C1653500t1N.LIZIZ = true;
        }
        C1318760kJT c1318760kJT = this.a;
        c1318760kJT.al1("feed_internal_event", this, false);
        c1318760kJT.al1("to_profile", this, false);
        c1318760kJT.al1("dismiss_dou_pop", this, false);
        c1318760kJT.al1("update_diig_view", this, false);
        c1318760kJT.al1("video_comment_list", this, false);
        c1318760kJT.al1("video_share_click", this, false);
        c1318760kJT.al1("video_digg", this, false);
        c1318760kJT.al1("social_tag_show_or_hide", this, false);
        c1318760kJT.al1("show_poi_distance", this, false);
        c1318760kJT.al1("VIDEO_CANCEL_REPORT_SKIP_BEHAVIOR", this, false);
        c1318760kJT.al1("key_last_read_view_dismiss", this, false);
        c1318760kJT.al1("click_user_name", this, false);
        c1318760kJT.al1("click_user_name", this, false);
        this.u1 = true;
    }

    public final void LJJJJLL() {
        String scene;
        if (this.C == null || !((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0tMb
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CallScope callScope = (CallScope) obj;
                callScope.on(6, new AObjectS40S0000000_33(0));
                return callScope.onDefault(new AObjectS40S0000000_33(1));
            }
        })).booleanValue()) {
            return;
        }
        if (!"homepage_fresh".equalsIgnoreCase(LJIILJJIL()) && !"homepage_fresh_search".equalsIgnoreCase(LJIILJJIL()) && !"homepage_fresh_feed".equalsIgnoreCase(LJIILJJIL())) {
            C1670050tS4 c1670050tS4 = this.v;
            if (c1670050tS4 != null) {
                c1670050tS4.setVisibility(8);
                return;
            }
            return;
        }
        if (this.v == null) {
            C1670050tS4 c1670050tS42 = new C1670050tS4(this.I);
            this.v = c1670050tS42;
            this.B.addView(c1670050tS42, 0);
        }
        this.v.setDistance(this.mAweme.getDistance());
        if ((!SimpleLocationHelper.isLocationEnabled() && this.mAweme.getDistanceType() == 0) || TextUtils.isEmpty(this.mAweme.getDistance()) || (CollectionUtils.isEmpty(this.mAweme.relationLabels) && C2253641D2p.LIZIZ.LJJJJJ(this.mAweme))) {
            this.v.setVisibility(8);
        } else if ((this.mAweme.getAnchorShowDistanceTag() != 1 || !this.x1) && this.x1) {
            this.v.setVisibility(8);
        } else {
            this.v.setVisibility(0);
        }
        if (this.v != null && NearbyServiceImpl.LIZIZ().LLIIII()) {
            this.v.setPoiDistanceIconVisibility(8);
        }
        if (this.y1) {
            C1670050tS4 c1670050tS43 = this.v;
            Aweme aweme = getAweme();
            String strLJIILJJIL = LJIILJJIL();
            if (this.U.LJ() == null) {
                scene = "";
            } else {
                scene = this.U.LJ().getScene();
            }
            c1670050tS43.getClass();
            Schedulers.io().scheduleDirect(new RunnableC1013340cMr(strLJIILJJIL, scene, c1670050tS43, aweme));
            this.y1 = false;
        }
    }

    public void bindView() {
        this.H2.forwardOriginAweme = getOriginalAweme();
        this.H2.LJLLJ(C2397141Ilx.LIZIZ.LJJIJLIJ(this.c));
        this.H0.H0.setValue(C1666620tMX.LIZ(this.H2));
        this.H0.k4.setValue(Boolean.valueOf(this.mAweme.isNeedMarkFriend()));
        this.s.LIZIZ(this.H2);
        this.f9783t.LIZIZ(this.H2);
        if (this.f9783t.LIZLLL()) {
            this.f9782Y.bind(StoryRootModule.class, this.H2);
        }
        ViewGroup viewGroup = this.B;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        Video video = this.mAweme.getVideo();
        QUIManager qUIManager = this.x2;
        if (qUIManager != null) {
            qUIManager.bind(FeedPostRootModule.class, this.H2);
        }
        if (!this.v1) {
            LJJIJL(video);
        }
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(this.H2, "video_params");
        }
        if (C551790Ldm.LIZ(this.U.LJ())) {
            this.A.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onRecycle() {
        C1025120cfr c1025120cfr;
        IFeedViewHolder.CC.$default$onRecycle(this);
        if (ViewLeakFixV3.LIZ()) {
            FeedItemFragmentVM feedItemFragmentVM = this.H0;
            if (feedItemFragmentVM != null) {
                feedItemFragmentVM.Yk1().setValue(Boolean.TRUE);
                this.H0.H0.getValue().LJJLIIIIJ();
            }
            ((HashMap) this.P3).clear();
            this.a.dl1(this);
            getViewModelStore().clear();
            if (this.M != null && (c1025120cfr = this.c) != null && c1025120cfr.getActivity() != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.M.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(this.c);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            }
            Iterator it = ((ArrayList) this.r).iterator();
            while (it.hasNext()) {
                ((InterfaceC1652660t01) it.next()).onRecycle();
            }
            if (SurfaceSnapShotAB.LIZIZ()) {
                SnapShotManager.LIZ().getClass();
            }
            this.H2.LJJLIIIIJ();
            C927780a8r.LIZ(this.b, this.M);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRecycle: ");
            sb.append(hashCode());
            C1278390jGM.LIZJ("VideoViewHolder", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig LJJJIL() {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.LJJJIL():com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig");
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderUnSelected() {
        CharSequence charSequenceLIZ;
        C1021150cZS c1021150cZS;
        String aid;
        C1655150t42 c1655150t42 = this.b2;
        if (c1655150t42 != null) {
            c1655150t42.LIZLLL(SlidePhase.UNSELECT_SYNC, SlidePhase.UNSELECT_ASYNC);
        }
        FluxComponentBuilder fluxComponentBuilder = this.Z;
        if (fluxComponentBuilder != null) {
            fluxComponentBuilder.LIZ().Zk1(FluxComponentIntent.ViewHolderUnSelect.INSTANCE);
        }
        if (!VideoViewHolderExtendAb.LIZ()) {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            Aweme aweme = this.mAweme;
            if (aweme == null) {
                aid = "";
            } else {
                aid = aweme.getAid();
            }
            iPoiServiceLLJJJJLIIL.LJLLLLLL(aid);
        }
        SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.VIEW_HOLDER_UNSELECTED);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewHolder.onViewHolderUnSelected:");
        Aweme aweme2 = this.mAweme;
        if (aweme2 == null) {
            charSequenceLIZ = "";
        } else {
            charSequenceLIZ = C1667410tNo.LIZ(aweme2);
        }
        sb.append((Object) charSequenceLIZ);
        sb.append(", position = ");
        sb.append(this.N);
        FeedCommonLogger.LIZ.d("preRender_cover", StringBuilderCache.release(sb));
        Fragment fragment = this.M;
        if (fragment != null && fragment.getActivity() != null && this.M.getActivity().getIntent() != null) {
            this.M.getActivity().getIntent().putExtra("original_url", "");
        }
        super.onViewHolderUnSelected();
        if (C1652770t0C.LIZ) {
            CollectionSuccessSnackBarManager.a.LIZJ();
        } else {
            C1652770t0C.LIZ = true;
        }
        IMProxy.get().getShareService().LJJLIIIJL();
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJLI();
        this.a.bl1(Boolean.TRUE, "on_page_unselected");
        QLiveData<Boolean> qLiveData = this.H0.a;
        Boolean bool = Boolean.FALSE;
        qLiveData.setValue(bool);
        this.H0.b.setValue(bool);
        this.H0.C3.setValue(bool);
        Aweme aweme3 = this.mAweme;
        if (aweme3 != null) {
            EventBusWrapper.post(new C1046100dDh(aweme3.getAid()));
        }
        this.G3.stopSamplePlayProgress();
        ScreenInBurnManageServiceImpl.LIZLLL().LIZ(this.A, ScreenInBurnManageService.ShiftLayoutType.ACTION);
        Disposable disposable = this.u;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Aweme aweme4 = this.mAweme;
        if (aweme4 != null) {
            C1ISK c1isk = C1ISK.LIZIZ;
            if (c1isk.LJIILLIIL(aweme4)) {
                c1isk.LJ();
            }
        }
        C1343770kxo c1343770kxo = C1343770kxo.LIZIZ;
        if (c1343770kxo.LIZIZ()) {
            c1343770kxo.LIZJ(getAweme(), LJIILJJIL());
        }
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_music_creation_guide_degrade", new AObjectS512S0100000_33(this, 5));
        } else {
            C1233220i5V.LIZ("enable_music_creation_guide_degrade", new AObjectS512S0100000_33(this, 6));
        }
        this.s.onViewHolderUnSelected();
        C1289590jYQ.LIZIZ();
        if (C1965407g9.LIZ(LJIILJJIL())) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            Aweme aweme5 = this.mAweme;
            recommendFeedAIHelper.getClass();
            if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
                if (aweme5 != null && !TextUtils.isEmpty(aweme5.getAid())) {
                    String aid2 = aweme5.getAid();
                    if (aid2 != null && (c1021150cZS = RecommendFeedAIHelper.LJII.get(aid2)) != null) {
                        c1021150cZS.LIZIZ++;
                    }
                } else {
                    System.out.print((Object) "SmartClientHelper - recommendItemUnSelect：aweme == null || TextUtils.isEmpty(aweme.aid)");
                }
            }
        }
        C1670260tSP.LIZIZ.LIZJ(getAweme(), LJIILJJIL());
        c1343770kxo.LIZJ(getAweme(), LJIILJJIL());
        if (c1343770kxo.LJIIJJI()) {
            C1278390jGM.LIZJ("VideoViewHolder", "propAnchorIsShowGoldIconAndText is called");
            c1343770kxo.LJII(LJIILJJIL());
        }
        if (c1343770kxo.LJIIIZ()) {
            c1343770kxo.LJIIIIZZ(LJIILJJIL());
        }
        this.p1.onViewHolderUnSelected();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onViewHolderUnSelected();
        }
        C1655150t42 c1655150t422 = this.b2;
        if (c1655150t422 != null) {
            c1655150t422.LIZJ(SlidePhase.UNSELECT_SYNC);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStopAnimationWhenScrollStart() {
        boolean z;
        Queue<Pair<String, List<SoftReference<TextView>>>> queue;
        LinkedList linkedList;
        this.H0.Q5.setValue(Boolean.TRUE);
        if (C1256280igh.LIZ() != 2 && C1256280igh.LIZ() != 3) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LegoExecutor legoExecutor = LegoExecutor.INSTANCE;
            legoExecutor.getLegoHandler().post(C1256280igh.LIZJ);
            legoExecutor.getLegoHandler().postDelayed(C1256280igh.LIZLLL, 1500L);
        }
        C20210913vs.LIZIZ(1500L);
        if (this.H1.LIZLLL.feedPlayerContext().LJIJJ()) {
            LJL();
        }
        if (C1653940t25.LJ()) {
            C1653940t25.LIZ(this.x);
            C1653940t25.LIZIZ(this.A);
            LJJIJ(true, new int[]{R.id.ikv, R.id.nv7, R.id._4lb_res_0x7f0ac672, R.id._4le_res_0x7f0ac675, R.id._4ld_res_0x7f0ac674});
        }
        C1652980t0X c1652980t0X = C1653930t24.LIZ;
        if (c1652980t0X.LIZLLL() && c1652980t0X.LIZIZ()) {
            C1653940t25.LIZ(this.x);
            LJJIJIIJI(true);
        }
        View view = this.g1;
        if (view != null) {
            C1289190jXm c1289190jXm = C1289160jXj.LIZIZ;
            if (c1289190jXm != null) {
                Intrinsics.checkNotNull(c1289190jXm, "null cannot be cast to non-null type com.ss.android.ugc.aweme.text.ViewShadowConfig");
            } else {
                c1289190jXm = C1289160jXj.LIZ;
            }
            if (c1289190jXm.LIZ()) {
                System.nanoTime();
                ArrayList arrayList = new ArrayList();
                C943920aYt.LIZ(view, arrayList);
                while (true) {
                    queue = C943920aYt.LIZIZ;
                    linkedList = (LinkedList) queue;
                    if (linkedList.size() < 3) {
                        break;
                    } else {
                        linkedList.poll();
                    }
                }
                linkedList.offer(new Pair(Integer.toHexString(view.hashCode()), arrayList));
                Iterator<Pair<String, List<SoftReference<TextView>>>> it = queue.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next().second).iterator();
                    while (it2.hasNext()) {
                        TextView textView = (TextView) ((SoftReference) it2.next()).get();
                        if (textView != null && textView.getShadowRadius() != 0.0f) {
                            ((HashMap) C943920aYt.LIZ).put(textView, new C1652710t06(textView));
                            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                        }
                    }
                }
            }
        }
        this.W.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void unBind() throws JSONException {
        if (this.H0 == null && ((Number) VideoSnapshotExp.LIZ.getValue()).intValue() > 0) {
            return;
        }
        C1655150t42 c1655150t42 = this.b2;
        if (c1655150t42 != null) {
            c1655150t42.LIZLLL(SlidePhase.UNBIND);
        }
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LIZJ();
        }
        C1263390isA.LIZ("page_unbind");
        this.p1.LIZLLL();
        if (this.a != null && this.H0 != null && !C21621719cq.LJIJJLI(getViewHolderType())) {
            this.a.bl1(Boolean.TRUE, "stopPlayAnimation");
            this.H0.f10066m.setValue("stopPlayAnimation");
        }
        if (this.s.LJFF()) {
            C1318760kJT c1318760kJT = this.a;
            Boolean bool = Boolean.TRUE;
            c1318760kJT.bl1(bool, "holder_on_unbind");
            this.L0.h.setValue(bool);
        }
        if (!VideoViewHolderExtendAb.LIZ()) {
            PoiServiceImpl.LLJJJJLIIL().LLIIZ(this.mAweme);
        }
        this.s.unBind();
        this.f9783t.unBind();
        LJLIL();
        Fragment fragment = this.M;
        VideoItemParams videoItemParams = this.H2;
        if (C14BS.LIZIZ.LJII().LLLILZ(fragment) && videoItemParams.getAweme() != null && (fragment instanceof InterfaceC202564147r)) {
            ((InterfaceC202564147r) fragment).hv(videoItemParams.getAweme().getAid());
        }
        if (C1653940t25.LIZLLL()) {
            C1653940t25.LIZ(this.A);
        }
        if (C1653940t25.LJ()) {
            LJJJJL();
        }
        C1652980t0X c1652980t0X = C1653930t24.LIZ;
        if (c1652980t0X.LIZLLL() && c1652980t0X.LIZ()) {
            LJJIJIIJI(false);
        }
        C1263390isA.LIZIZ("page_unbind");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoViewHolder");
            sb.append(hashCode());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VideoViewHolder.unbind() called with: aweme id = ");
            sb2.append(aweme.getAid());
            sb2.append(", position = ");
            sb2.append(this.N);
            C1278390jGM.LIZJ(strRelease, StringBuilderCache.release(sb2));
        }
        super.unBind();
        this.H0.u6.setValue(Boolean.FALSE);
    }

    public void LJJIJL(Video video) {
        LJJLJ();
    }

    public void LJJIL(View view) {
        new VideoViewHolder_ViewBinding(this, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public boolean blockCommonCleanModeEvent(boolean z) {
        return IFeedViewHolder.CC.$default$blockCommonCleanModeEvent(this, z);
    }

    public VideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams) {
        this(videoViewHolderProducerParams, 0, new ArrayList(), new DefaultFeedPlayerAbilityProvider());
    }

    public static View LJJIIJZLJL(VideoViewHolder videoViewHolder) {
        return super.LJIILIIL().getVideoView();
    }

    public final <T extends View> T LJJJJZI(int i) {
        FrameLayout frameLayout;
        if (i != -1 && (frameLayout = this.C) != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, i);
        }
        return null;
    }

    public final void LJJLL(boolean z) {
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.i5.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void scrollStateForNextViewHolder(int i) {
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.W5) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void scrollStateForPreviousViewHolder(int i) {
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.V5) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder
    public final <T extends InterfaceC1652660t01> InterfaceC1652660t01 LJIIZILJ(Class<T> cls) {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            InterfaceC1652660t01 interfaceC1652660t01 = (InterfaceC1652660t01) it.next();
            if (interfaceC1652660t01.getClass() == cls) {
                return interfaceC1652660t01;
            }
        }
        return null;
    }

    public final void LJJIIZI(InterfaceC1652660t01 interfaceC1652660t01) {
        if (interfaceC1652660t01 == null) {
            return;
        }
        ((ArrayList) this.r).add(interfaceC1652660t01);
        interfaceC1652660t01.LJIILL(this.c, this.H2, this.g2, this);
    }

    public final void LJJJJI(int i) {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LIZIZ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final <T extends InterfaceC1970007gt> T getDelegateP(Class<T> cls) {
        Object obj = ((HashMap) this.P3).get(cls);
        if (obj != null && (obj instanceof InterfaceC1970007gt)) {
            return (T) obj;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleDoubleClick(Aweme aweme) {
        if (this.I != null && aweme != null) {
            C1318760kJT c1318760kJT = this.a;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(aweme, "handle_double_click");
            }
            this.H0.B.setValue(aweme);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handlePauseP(C1690660tzJ c1690660tzJ) {
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.L4.postValue(c1690660tzJ);
            this.H0.M4.setValue(c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.K4.postValue(c1690660tzJ);
            this.H0.N4.setValue(c1690660tzJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResumePlayInContinue(String str) {
        C1318760kJT c1318760kJT = this.a;
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        CrashlyticsWrapper.log(3, "VideoViewHolder", "onResumePlayInContinue");
        c1318760kJT.bl1(str, "video_on_resume_play_in_continue");
        feedItemFragmentVM.l.postValue(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void setEnterMethodValue(final String str) {
        this.d = str;
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.0t08
            @Override // java.lang.Runnable
            public final void run() {
                VideoViewHolder videoViewHolder = this.a;
                videoViewHolder.H2.LJJZZIII(str);
            }
        }, true));
        this.H2.LJL(str);
        LJLILLLLZI();
    }

    public static int LJJJZ(VideoItemParams videoItemParams) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VerticalViewPager verticalViewPagerLJFF;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && interfaceC1659530tB6.feedViewPagerContext() != null && videoItemParams.mFeedContext.feedViewPagerContext().LJFF() != null && (verticalViewPagerLJFF = videoItemParams.mFeedContext.feedViewPagerContext().LJFF()) != null) {
            int height = verticalViewPagerLJFF.getHeight();
            if (height == 0) {
                return verticalViewPagerLJFF.getMeasuredHeight();
            }
            return height;
        }
        return -1;
    }

    public static int LJJLIIIIJ(VideoItemParams videoItemParams) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VerticalViewPager verticalViewPagerLJFF;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && interfaceC1659530tB6.feedViewPagerContext() != null && videoItemParams.mFeedContext.feedViewPagerContext().LJFF() != null && (verticalViewPagerLJFF = videoItemParams.mFeedContext.feedViewPagerContext().LJFF()) != null) {
            int width = verticalViewPagerLJFF.getWidth();
            if (width == 0) {
                return verticalViewPagerLJFF.getMeasuredWidth();
            }
            return width;
        }
        return -1;
    }

    public final void LJJIJIIJI(boolean z) {
        LJJIJ(z, new int[]{R.id.f6p, R.id.comment_layout, R.id.d6d, R.id.w6m, R.id.ikv, R.id.nv7, R.id._4lb_res_0x7f0ac672, R.id._4le_res_0x7f0ac675, R.id._4ld_res_0x7f0ac674});
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedViewHolder getViewHolderByAwemeId(String str) {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            IFeedViewHolder viewHolderByAwemeId = ((InterfaceC1652660t01) it.next()).getViewHolderByAwemeId(str);
            if (viewHolderByAwemeId != null) {
                return viewHolderByAwemeId;
            }
        }
        return this.s.getViewHolderByAwemeId(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onHolderResume(int i) {
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).onHolderResume(i);
        }
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(i), "holder_on_resume");
            this.H0.e.setValue(Integer.valueOf(i));
        }
        this.s.onHolderResume(i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onStoryAwemeExchangeEvent(C2081007yn c2081007yn) {
        if (c2081007yn.LIZIZ != null && TextUtils.equals(this.mAweme.getAid(), c2081007yn.LIZIZ.getAid())) {
            this.mAweme.update(c2081007yn.LIZIZ);
            C1655810t56 c1655810t56 = this.L0;
            if (c1655810t56 != null) {
                c1655810t56.f.postValue(c2081007yn);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderStartToSettle(int i) {
        if (!this.H2.mFeedContext.feedViewPagerContext().a.ignorePageSelectedForPlayer()) {
            ViewPagerOnPageSelectedOpt viewPagerOnPageSelectedOpt = ViewPagerOnPageSelectedOpt.LIZ;
            String aid = this.mAweme.getAid();
            viewPagerOnPageSelectedOpt.getClass();
            if (ViewPagerOnPageSelectedOpt.LIZJ(aid)) {
                this.H0.s5.postValue("vp2 onViewHolderSelected");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void privateFeedSuccess(C1672530tW4 c1672530tW4) {
        if (!this.mAweme.getAid().equals(c1672530tW4.LIZIZ.getAid())) {
            return;
        }
        UrlModel urlModelLJJLIIIJLJLI = c1672530tW4.LIZ.LJJLIIIJLJLI();
        this.mAweme.setLabelPrivate(urlModelLJJLIIIJLJLI);
        C21621719cq.LIZ(this.mAweme, urlModelLJJLIIIJLJLI, c1672530tW4.LJ);
        this.s.privateFeedSuccess(c1672530tW4);
        this.a.bl1(c1672530tW4, "private_mode_change");
        this.L0.e.setValue(c1672530tW4);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void shareComplete(ShareCompleteEvent shareCompleteEvent) {
        if (TextUtils.equals(shareCompleteEvent.enterFrom, "close_friends_moment")) {
            return;
        }
        if (TextUtils.equals(shareCompleteEvent.enterFrom, "compilation_play") && !TextUtils.equals(shareCompleteEvent.enterFrom, this.eventType)) {
            return;
        }
        this.H0.u1.setValue(shareCompleteEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder
    public final void LJIIL(boolean z) {
        this.a.bl1(Boolean.valueOf(z), "key_on_refresh");
        this.L0.f3556m.setValue(Boolean.valueOf(z));
        C1653190t0s.LIZIZ.LJFF(this.eventType);
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJFF(LJIILJJIL());
        this.s.LIZLLL(z);
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LIZLLL(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void enterDislikeMode(boolean z) {
        Iterator<InterfaceC1652660t01> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(z);
        }
        this.H0.Q4.setValue(new kotlin.Pair<>(Boolean.valueOf(z), 0));
        this.s.enterDislikeMode(z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onProgressBarStateChanged(boolean z) {
        C1ISK c1isk;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        Aweme aweme = getAweme();
        String strLJIILJJIL = LJIILJJIL();
        if (aweme == null || strLJIILJJIL == null || ((C1975207hj.LIZ(aweme) && (!CommonAdDataBaseUtils.LJJJJL(aweme) || CommonAdDataBaseUtils.LJJJJLI(aweme))) || (((interfaceC1658650t9gLJIILIIL = (c1isk = C1ISK.LIZIZ).LJIILIIL()) == null || !interfaceC1658650t9gLJIILIIL.LJFF(aweme)) && !c1isk.LJIILLIIL(aweme)))) {
            this.a.bl1(Boolean.valueOf(z), "load_progress_bar");
            this.H0.U.setValue(Boolean.valueOf(z));
            if (LJJJLL() != null) {
                LJJJLL().z.setValue(Boolean.valueOf(z));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void postEvent(Object obj) {
        JSONObject jSONObject = this.L;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("request_id", "");
            if (!TextUtils.isEmpty(strOptString)) {
                this.mAweme.setRequestId(strOptString);
            }
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.f9779J;
        if (interfaceC2238708j8 != null && this.mAweme != null) {
            if (obj instanceof Integer) {
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                num.intValue();
                interfaceC2238708j8.onInternalEvent(new C21629419e5(iIntValue, LJJJLIIL()));
                return;
            }
            if (obj instanceof CommentSlidesPhotosParams) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(((CommentSlidesPhotosParams) obj).LIZJ().intValue(), obj));
            } else if (obj instanceof CommentVideoCaptionParams) {
                interfaceC2238708j8.onInternalEvent(new C21629419e5(((CommentVideoCaptionParams) obj).LIZJ(), obj));
            } else {
                if (!(obj instanceof C21629419e5)) {
                    return;
                }
                interfaceC2238708j8.onInternalEvent(obj);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if ((r1 instanceof com.bytedance.android.shopping.api.IShoppingAnchorActivity) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void LJLI(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r3 = "FeedAvatarView"
            java.lang.String r0 = "VideoViewHolder rev liveData!"
            X.C1278390jGM.LIZJ(r3, r0)
            X.0kJT r2 = r6.a
            if (r2 == 0) goto L12
            java.lang.String r1 = "dismiss_dou_pop"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.bl1(r0, r1)
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            if (r0 == 0) goto L8e
            X.14BS r0 = X.C14BS.LIZIZ
            X.0tPE r1 = r0.LJII()
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.H2
            int r0 = r0.LJJIFFI()
            boolean r0 = r1.LLLF(r0)
            if (r0 != 0) goto L44
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.H2
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJ()
            java.lang.String r1 = r0.getFrom()
            java.lang.String r0 = "forward_merge_page"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L44
            android.content.Context r1 = r6.I
            boolean r0 = r1 instanceof X.InterfaceC1969107gk
            if (r0 != 0) goto L44
            boolean r0 = r1 instanceof com.bytedance.android.shopping.api.IShoppingAnchorActivity
            if (r0 == 0) goto L8e
        L44:
            android.content.Context r1 = r6.I
            java.lang.String r0 = "aweme://user/profile/"
            com.bytedance.router.SmartRoute r2 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            java.lang.String r1 = r0.getAuthorUid()
            java.lang.String r0 = "uid"
            r2.withParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            java.lang.String r1 = r0.getSecAuthorUid()
            java.lang.String r0 = "sec_user_id"
            r2.withParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = "video_id"
            r2.withParam(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r6.LJIILJJIL()
            r2.withParam(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.mAweme
            int r1 = r0.getAwemeType()
            java.lang.String r0 = "extra_aweme_type"
            r2.withParam(r0, r1)
            java.lang.String r1 = "last_previous_page"
            java.lang.String r0 = r6.LJIILJJIL()
            r2.withParam(r1, r0)
            r2.open()
            return
        L8e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "send scroll event "
            r1.append(r0)
            android.content.Context r0 = r6.I
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger r1 = com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger.LIZ
            r0 = 0
            r1.error(r3, r2, r0)
            X.0tVH r5 = new X.0tVH
            android.content.Context r0 = r6.I
            int r0 = r0.hashCode()
            r4 = 0
            r5.<init>(r0, r4)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lba
            r5.LIZJ = r7
        Lba:
            X.0mYI r3 = new X.0mYI
            java.lang.String r2 = r6.LJIILJJIL()
            int r1 = r6.V
            r0 = 1
            if (r1 != r0) goto Lc6
            r4 = 1
        Lc6:
            r3.<init>(r2, r4)
            r6.LJIILJJIL()
            X.C923530a20.LIZ(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.LJLI(java.lang.String):void");
    }

    public final void LJJLIL(String str) {
        BaseFeedPlayerView baseFeedPlayerView;
        if (this.C != null && (baseFeedPlayerView = this.k) != null && baseFeedPlayerView.LJ() != null && this.k.getVideoView() != null && this.k.getSurface() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoViewHolder_");
            sb.append(str);
            sb.append(" rootview = ");
            sb.append(this.C.hashCode());
            sb.append(" videoView = ");
            sb.append(this.k.getVideoView().hashCode());
            sb.append(" surface  = ");
            sb.append(this.k.getSurface().hashCode());
            sb.append(" videoViewWidth = ");
            sb.append(this.k.getVideoView().getWidth());
            sb.append(" videoViewHeight = ");
            sb.append(this.k.getVideoView().getHeight());
            sb.append(" aweme desc=");
            sb.append((Object) C1667410tNo.LIZ(getOriginalAweme()));
            C1700920uFr.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void LJLIIIL(Object obj) {
        int i;
        LJLIIL();
        C1975607hn c1975607hn = C1975607hn.LIZ;
        Aweme aweme = this.mAweme;
        c1975607hn.getClass();
        if (C1975607hn.LIZIZ(aweme) && !this.mAweme.isCollected()) {
            String strLIZ = C1347510l3q.LIZ(this.mAweme);
            if (strLIZ != null) {
                DmtToast.makeNegativeToast(this.I, strLIZ).show();
                return;
            } else {
                DmtToast.makeNegativeToast(this.I, R.string.__res_0x7f11b8d6).show();
                return;
            }
        }
        if (this.K) {
            i = 37;
        } else {
            i = 3;
        }
        JSONObject jSONObject = this.L;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("request_id");
            if (!TextUtils.isEmpty(strOptString)) {
                this.mAweme.setRequestId(strOptString);
            }
        }
        if (this.f9779J == null || this.mAweme == null) {
            return;
        }
        C1965507gA c1965507gA = new C1965507gA(i, LJJJLIIL());
        if (obj != null) {
            C1653150t0o c1653150t0o = (C1653150t0o) obj;
            c1965507gA.LJIIL = c1653150t0o.LIZIZ;
            c1965507gA.LJII = c1653150t0o.LIZ;
            c1965507gA.LJJIJIL = c1653150t0o.LIZJ;
            IMContact iMContact = c1653150t0o.LIZLLL;
            if (iMContact != null) {
                c1965507gA.LJJIJ = iMContact.getSingleId();
            }
        }
        this.f9779J.onInternalEvent(c1965507gA);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onHolderPause(int r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger r0 = com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LIZ
            java.lang.String r1 = "VideoViewHolder"
            java.lang.String r2 = "onHolderPause"
            java.lang.String r3 = ""
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            if (r0 == 0) goto L30
            java.lang.String r4 = r0.getAid()
        L10:
            java.lang.String r5 = r7.LJIILJJIL()
            r6 = 0
            com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger.LJIIIZ(r1, r2, r3, r4, r5, r6)
            java.util.List<X.0t01> r0 = r7.r
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L20:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r1.next()
            X.0t01 r0 = (X.InterfaceC1652660t01) r0
            r0.onHolderPause(r8)
            goto L20
        L30:
            java.lang.String r4 = ""
            goto L10
        L33:
            X.0t02 r0 = r7.s
            r0.onHolderPause(r8)
            r0 = 6
            if (r8 != r0) goto L3c
            return
        L3c:
            r0 = 5
            r2 = 1
            if (r8 != r0) goto L78
            r7.LJL()
        L43:
            r1 = 0
        L44:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            boolean r0 = X.C21629519e6.LJJLIIIJLLLLLLLZ(r0)
            if (r0 == 0) goto L6c
            int r0 = r7.P1
            if (r0 <= 0) goto L6e
            int r0 = r0 - r2
            r7.P1 = r0
        L55:
            X.0kJT r2 = r7.a
            java.lang.String r1 = "holder_on_pause"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r2.bl1(r0, r1)
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r7.H0
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r1 = r0.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r1.setValue(r0)
            return
        L6c:
            if (r1 != 0) goto L55
        L6e:
            r0 = 44
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.postEvent(r0)
            goto L55
        L78:
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r7.H0
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.String> r1 = r0.f10066m
            java.lang.String r0 = "stopPlayAnimation"
            r1.setValue(r0)
        L83:
            X.0kJT r1 = r7.a
            com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r0 = r7.H0
            X.C1670170tSG.LJIIIZ(r1, r0, r2)
            r0 = 7
            if (r8 != r0) goto L43
            r1 = 1
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.onHolderPause(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void openCleanMode(boolean z) {
        C1318760kJT c1318760kJT;
        if (this.mAweme == null) {
            return;
        }
        if (this.M != null && this.eventType != null && CleanModeServiceImpl.LJJIIJZLJL().isCleanModeOn(this.M, this.eventType)) {
            return;
        }
        boolean zLJJLIIIJL = LJJLIIIJL();
        boolean zLJIJJLI = C21621719cq.LJIJJLI(getViewHolderType());
        boolean z2 = this.H2.isRevoicableDislike;
        boolean zLIZIZ = C1007540cDV.LIZ().LIZIZ(TabLandGuideMobEvent.CleanMode.getValue());
        if (zLJJLIIIJL || zLJIJJLI || z2 || zLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openCleanMode: ");
            sb.append(zLJJLIIIJL);
            sb.append(", ");
            sb.append(zLJIJJLI);
            sb.append(", ");
            sb.append(z2);
            sb.append(", ");
            sb.append(zLIZIZ);
            C1278390jGM.LIZJ("enter_clean_mode_tag", StringBuilderCache.release(sb));
            z = true;
        }
        this.e = z;
        this.H0.v6.setValue(Boolean.valueOf(z));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openCleanMode->VideoViewHolder#isCleanMode open = ");
        sb2.append(z);
        C1278390jGM.LIZJ("enter_clean_mode_tag", StringBuilderCache.release(sb2));
        isCleanMode(this.x, z);
        isCleanMode(this.z, z);
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJII(null, z);
        }
        if (z && (c1318760kJT = this.a) != null) {
            c1318760kJT.bl1(Boolean.TRUE, "dismiss_dou_pop");
        }
        if (TextUtils.equals(LJIILJJIL(), "homepage_follow")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("openCleanMode in position ");
            sb3.append(this.N);
            sb3.append(", clean is");
            sb3.append(z);
            C1278390jGM.LIZJ("VideoViewHolder", StringBuilderCache.release(sb3));
        }
        this.s.openCleanMode(z);
        LJJLIIIJ();
    }

    public void setAweme(Aweme aweme) {
        this.mAweme = aweme;
        this.H2.LLIFFJFJJ(getWrappedOriginalAweme());
        VideoItemParams videoItemParams = this.H2;
        videoItemParams.mDataCenter = this.a;
        videoItemParams.LJJLIIIJJI(aweme);
        if (getFeedPlayerView() != null) {
            this.H2.LJJLIIJ(getFeedPlayerView().getContentType());
        }
        this.H2.LLI(getViewHolderType());
        this.H2.LLFZ(hashCode());
        C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new ARunnableS165S0200000_33(this, aweme, 0), true));
        LJLILLLLZI();
        int i = C20058113Tk.LIZLLL;
        if (C1289590jYQ.LJ && i == C1289590jYQ.LIZJ) {
            Lazy lazy = DropFrameSettings.LIZ;
            FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.LIZ("video_play");
            fpsMonitorLIZ.putExtra("next_video", C1289590jYQ.LJFF(aweme));
            C1289510jYI.LJ(fpsMonitorLIZ, "video_play", aweme);
            String strLJ = C1289590jYQ.LJ(aweme);
            if (!TextUtils.isEmpty(strLJ)) {
                fpsMonitorLIZ.putExtra("next_sub_type", strLJ);
            }
            if (C21629519e6.LJJLI(aweme)) {
                fpsMonitorLIZ.LIZ("story", "business_scene");
            }
            if (C21629519e6.LJJJLZIJ(aweme)) {
                fpsMonitorLIZ.LIZ(1, "is_story");
            }
            if (C21629519e6.LJJL(aweme)) {
                fpsMonitorLIZ.LIZ(1, "is_24_story");
            }
        }
        LJJLIIIJ();
        this.H0.u6.setValue(Boolean.FALSE);
        ((AwemeIntroInfoLayout) this.B).setFeedVM(this.H0);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void tryStartAnimationWhenScrolledIdle(int i) {
        FeedItemFragmentVM feedItemFragmentVM = this.H0;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.N5.setValue(new kotlin.Pair<>(Integer.valueOf(this.N), Integer.valueOf(i)));
        }
        if (i == 0) {
            if (this.H1.LIZLLL.feedPlayerContext().LJIJJ()) {
                LJJZ();
            }
            if (C1653940t25.LJ()) {
                LJJJJL();
            }
            C1652980t0X c1652980t0X = C1653930t24.LIZ;
            if (c1652980t0X.LIZLLL() && c1652980t0X.LIZIZ()) {
                LJJIJIIJI(false);
            }
            C1289190jXm c1289190jXm = C1289160jXj.LIZIZ;
            if (c1289190jXm != null) {
                Intrinsics.checkNotNull(c1289190jXm, "null cannot be cast to non-null type com.ss.android.ugc.aweme.text.ViewShadowConfig");
            } else {
                c1289190jXm = C1289160jXj.LIZ;
            }
            if (c1289190jXm.LIZ()) {
                System.nanoTime();
                Map<TextView, C1652710t06> map = C943920aYt.LIZ;
                ((HashMap) map).size();
                if (map != null) {
                    HashMap map2 = (HashMap) map;
                    if (!map2.isEmpty()) {
                        for (TextView textView : map2.keySet()) {
                            C1652710t06 c1652710t06 = (C1652710t06) ((HashMap) C943920aYt.LIZ).get(textView);
                            if (c1652710t06 != null) {
                                textView.setShadowLayer(c1652710t06.LIZ, c1652710t06.LIZIZ, c1652710t06.LIZJ, c1652710t06.LIZLLL);
                            }
                        }
                        ((HashMap) C943920aYt.LIZ).clear();
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStartAnimationWhenScrolledIdle position = ");
            sb.append(this.N);
            sb.append(", isSelected = ");
            sb.append(this.H0.b.getValue());
            C1278390jGM.LIZJ("VideoViewHolder", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173  */
    @Override // androidx.lifecycle.Observer
    /* renamed from: LJJLIIIJLLLLLLLZ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onChanged(X.C09BC r7) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.onChanged(X.09BC):void");
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void onViewHolderSelected(int i) {
        CharSequence charSequenceLIZ;
        String aid;
        C1021150cZS c1021150cZS;
        AwemeStatistics statistics;
        Aweme aweme;
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout;
        Aweme wrappedOriginalAweme;
        StringBuilder sb = new StringBuilder("VideoViewHolder.onViewHolderSelected:");
        Aweme aweme2 = this.mAweme;
        String scene = "";
        if (aweme2 == null) {
            charSequenceLIZ = "";
        } else {
            charSequenceLIZ = C1667410tNo.LIZ(aweme2);
        }
        sb.append((Object) charSequenceLIZ);
        sb.append(", position:");
        sb.append(i);
        C1278390jGM.LIZJ("preRender_cover", sb.toString());
        C1655150t42 c1655150t42 = this.b2;
        boolean z = false;
        if (c1655150t42 != null) {
            c1655150t42.LIZLLL(SlidePhase.SELECT_SYNC, SlidePhase.SELECT_ASYNC);
        }
        if (this.Z != null) {
            String str = this.eventType;
            AObjectS499S0100000_19 aObjectS499S0100000_19 = new AObjectS499S0100000_19(this, 4);
            if (TopViewFeedModuleDelayOpt.LIZ(i, str)) {
                NunkiKt.LIZ(new ALambdaS864S0100000_33(aObjectS499S0100000_19, (Function0<Unit>) 270));
            } else {
                aObjectS499S0100000_19.invoke();
            }
        }
        super.onViewHolderSelected(i);
        FeedSlideSource feedSlideSource = FeedSlideSource.LIZ;
        int pageType = this.H2.getPageType();
        feedSlideSource.getClass();
        FeedSlideSource.LIZIZ(pageType, i);
        this.C.setVisibility(0);
        QLiveData<Boolean> qLiveData = this.H0.a;
        Boolean bool = Boolean.TRUE;
        qLiveData.setValue(bool);
        this.H0.b.setValue(bool);
        this.H0.C3.setValue(bool);
        this.H2.LJJLIIIJL(System.currentTimeMillis());
        C0I7C.a.LJ(this.I);
        if (!C1670170tSG.LJ(this.mAweme)) {
            if (this.V == 1 && (wrappedOriginalAweme = getWrappedOriginalAweme()) != null) {
                VideoItemParams videoItemParams = this.H2;
                wrappedOriginalAweme.getAid();
                boolean zLIZLLL = C1670170tSG.LIZLLL(videoItemParams);
                C1278390jGM.LIZJ("enter_clean_mode_tag", "onViewHolderSelected->VideoViewHolder#isCleanMode open = " + zLIZLLL);
                isCleanMode(this.x, zLIZLLL);
            }
            if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.M.getActivity(), this.H2.getEventType())) {
                LJJLIIIJ();
            }
        }
        boolean zIgnorePageSelectedForPlayer = this.H2.mFeedContext.feedViewPagerContext().a.ignorePageSelectedForPlayer();
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(bool, "on_page_selected");
        }
        HashMap map = new HashMap();
        Iterator it = C1328480kZ9.LIZ(this.M).LIZJ(InterfaceC860803Hv.class).iterator();
        while (it.hasNext()) {
            ((InterfaceC860803Hv) it.next()).LJIIJ(this.mAweme, map);
        }
        map.put("TPSA_biz_video_id", getAweme().getAid());
        map.put("TPSA_version", ProfileManager.VERSION);
        map.putAll(C1073000dv5.LIZIZ(this.mAweme));
        Fragment fragment = this.M;
        if (fragment != null && fragment.getActivity() != null && this.M.getActivity().getIntent() != null) {
            this.M.getActivity().getIntent().putExtra("original_url", C028G.LIZ(map));
        }
        this.a.bl1(null, "hide_poi_record_guide_widget");
        if (!VideoViewHolderExtendAb.LIZ()) {
            if (NunkiOptAB.LIZ()) {
                if (((Set) AwemeQuickModuleDegradeExp.LIZJ.getValue()).isEmpty() && !LJJLIIIJL() && (aweme = this.mAweme) != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && AwemeRawAdExtensions.LIZIZ(this.mAweme).isAdPoiControl() && (penetrateTouchRelativeLayout = this.x) != null) {
                    TimonTransmit.android_view_View_postDelayed(penetrateTouchRelativeLayout, new ARunnableS369S0100000_33(this, 4), AwemeRawAdExtensions.LIZIZ(this.mAweme).getShowPoiMillisecond());
                }
            } else {
                C1233220i5V.LIZ("enable_feed_anchor_degrade", new AObjectS512S0100000_33(this, 2));
            }
        }
        if (this.V == 1 && !zIgnorePageSelectedForPlayer) {
            EventBusWrapper.post(new C1232430i4E(this.mAweme));
        }
        Aweme aweme3 = this.mAweme;
        if (aweme3 != null && aweme3.isAd()) {
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("ad_show");
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("request_id", RequestIdService.LJ().LIZIZ(this.U.LIZLLL(), this.mAweme));
            mobClickObtain.setJsonObject(eventJsonBuilderNewBuilder.build());
            mobClickObtain.setExtValueString(this.mAweme.getAid());
            MobClickHelper.onEvent(mobClickObtain);
        }
        C780180UcH c780180UcH = new C780180UcH(i, this.mAweme, LJIILJJIL());
        if (C335101Bq.LIZ()) {
            Task.callInBackground(new ACallableS415S0100000_28(c780180UcH, 13));
        } else {
            C1339200kqR.LIZ(c780180UcH);
        }
        EventBusWrapper.post(c780180UcH);
        this.p1.LJI(getAweme());
        if (C1365010lW4.LIZ(this.I, LJIILJJIL())) {
            String strLJIILJJIL = LJIILJJIL();
            if (this.V == 1) {
                z = true;
            }
            EventBusWrapper.post(new C1404830mYI(strLJIILJJIL, z));
        }
        C1670260tSP.LIZIZ.LJIIIIZZ(this.mAweme, LJIILJJIL());
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZJ("enable_music_creation_guide_degrade", new AObjectS512S0100000_33(this, 3));
        } else {
            C1233220i5V.LIZ("enable_music_creation_guide_degrade", new AObjectS512S0100000_33(this, 4));
        }
        Aweme aweme4 = this.mAweme;
        if (aweme4 != null && (statistics = aweme4.getStatistics()) != null && statistics.getCommentCount() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.U.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("group_id", this.mAweme.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zero_comment_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder", "com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder", "onViewHolderSelected", "(I)V", "0");
        }
        this.s.onViewHolderSelected(i);
        this.f9783t.onViewHolderSelected(i);
        if (C1965407g9.LIZ(LJIILJJIL())) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            Aweme aweme5 = this.mAweme;
            recommendFeedAIHelper.getClass();
            if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
                if (aweme5 != null && !TextUtils.isEmpty(aweme5.getAid())) {
                    String aid2 = aweme5.getAid();
                    if (aid2 != null && (c1021150cZS = RecommendFeedAIHelper.LJII.get(aid2)) != null) {
                        c1021150cZS.LIZIZ++;
                    }
                } else {
                    System.out.print((Object) "SmartClientHelper - recommendItemSelect：aweme == null || TextUtils.isEmpty(aweme.aid)");
                }
            }
        }
        ScreenInBurnManageServiceImpl.LIZLLL().LIZIZ(this.A, ScreenInBurnManageService.ShiftLayoutType.ACTION);
        C1670050tS4 c1670050tS4 = this.v;
        if (c1670050tS4 != null) {
            Aweme aweme6 = getAweme();
            String strLJIILJJIL2 = LJIILJJIL();
            if (this.U.LJ() != null) {
                scene = this.U.LJ().getScene();
            }
            Schedulers.io().scheduleDirect(new RunnableC1013340cMr(strLJIILJJIL2, scene, c1670050tS4, aweme6));
        } else {
            this.y1 = true;
        }
        String strLJIILJJIL3 = LJIILJJIL();
        Aweme aweme7 = this.mAweme;
        BaseFeedPageParams params = this.U;
        Set<String> set = C2138308Je.LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (aweme7 != null && (aid = aweme7.getAid()) != null && ((!((Boolean) VideoClientShowFixAb.LIZ.getValue()).booleanValue() || !C2138308Je.LIZ.contains(aid)) && ((Boolean) VideoClientShowAndroidAB.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(strLJIILJJIL3, "homepage_hot"))) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("aweme_type", aweme7.getAwemeType());
            eventMapBuilderNewBuilder2.appendParam("event_type", strLJIILJJIL3);
            eventMapBuilderNewBuilder2.appendParam("aid", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_client_show_android", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.adapter.CardShowHelper", "com.ss.android.ugc.aweme.feed.adapter.CardShowHelper", "cardShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/BaseFeedPageParams;)V", ProfileManager.VERSION);
            C2138308Je.LIZ.add(aid);
        }
        Iterator it2 = ((ArrayList) this.r).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1652660t01) it2.next()).onViewHolderSelected(i);
        }
        C1655150t42 c1655150t422 = this.b2;
        if (c1655150t422 != null) {
            c1655150t422.LIZJ(SlidePhase.SELECT_SYNC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x065e  */
    /* JADX WARN: Type inference failed for: r0v155, types: [X.08go] */
    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 1637
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder.bind(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJJIJ(boolean z, int[] iArr) {
        for (int i : iArr) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (z) {
                    C1653940t25.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                } else {
                    C1653940t25.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bindStoryList(Aweme aweme, int i) {
        if (this.s.LJFF() && C21629519e6.LJJLIIIJLJLI(aweme)) {
            this.N = i;
            this.H2.LL(true);
            this.s.bind(aweme, i);
            this.H2.LLIFFJFJJ(getWrappedOriginalAweme());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void enterDislikeMode(boolean z, int i) {
        Iterator<InterfaceC1652660t01> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(z);
        }
        this.H0.Q4.setValue(new kotlin.Pair<>(Boolean.valueOf(z), Integer.valueOf(i)));
        this.s.enterDislikeMode(z);
    }

    public void isCleanMode(View view, boolean z) {
        if (this.M != null && this.eventType != null && CleanModeServiceImpl.LJJIIJZLJL().isCleanModeOn(this.M, this.eventType)) {
            return;
        }
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1652660t01) it.next()).LJIIL(z)) {
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewHolder#isCleanMode open = ");
        sb.append(z);
        C1278390jGM.LIZJ("enter_clean_mode_tag", StringBuilderCache.release(sb));
        int i = 0;
        if (view instanceof PenetrateTouchRelativeLayout) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = (PenetrateTouchRelativeLayout) view;
            if (z) {
                i = 4;
            }
            penetrateTouchRelativeLayout.LJIILIIL(i, "VH.isCleanMode");
        } else {
            if (z) {
                i = 4;
            }
            view.setVisibility(i);
        }
        if (!z) {
            view.setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void updateStatisticInfo(Map<String, AwemeStatisticsBackup> map, int i) {
        if (this.mAweme != null && map != null && map.size() != 0) {
            for (int i2 = 0; i2 < map.size(); i2++) {
                String aid = this.mAweme.getAid();
                if (map.get(aid) != null && this.a != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid:");
                    sb.append(aid);
                    sb.append(".start to update statistics!");
                    C1278390jGM.LIZJ("FeedBackupHelper", StringBuilderCache.release(sb));
                    this.a.bl1(this.H2, "awesome_update_backup_data");
                    this.H0.D.setValue(this.H2);
                }
            }
            return;
        }
        C1278390jGM.LIZIZ("VideoViewHolder", "updateStatisticInfo", new IllegalArgumentException("list is empty,should never happen!"));
    }

    @Override // com.ss.android.ugc.aweme.player.base.BaseFeedVideoViewHolder, com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public void bind(Aweme aweme, int i) {
        Aweme forwardItem;
        String str;
        int i2 = this.f9780O + 1;
        this.f9780O = i2;
        C1655150t42 c1655150t42 = this.b2;
        if (c1655150t42 != null) {
            if (aweme == null) {
                str = null;
            } else {
                str = aweme.configType;
            }
            c1655150t42.LIZLLL = new C962470b2o(i, i2, str);
            c1655150t42.LIZLLL(SlidePhase.BIND_INNER, SlidePhase.TOTAL_BIND);
        }
        VideoItemParams videoItemParams = this.H2;
        C1025120cfr c1025120cfr = this.c;
        videoItemParams.feedItemFragment = c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
        this.H0 = feedItemFragmentVM;
        if (this.b2 != null) {
            feedItemFragmentVM.b.setOnValueSet(new Function1() { // from class: X.0t04
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    VideoViewHolder videoViewHolder = this.a;
                    videoViewHolder.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        videoViewHolder.b2.LIZJ(SlidePhase.SELECT_ASYNC);
                        return null;
                    }
                    videoViewHolder.b2.LIZJ(SlidePhase.UNSELECT_ASYNC);
                    return null;
                }
            });
        }
        super.bind(aweme, i);
        if (i == 0 && SurfaceSnapShotAB.LIZIZ()) {
            SnapShotGestureController snapShotGestureControllerLIZ = SnapShotManager.LIZ();
            View view = this.g1;
            View coverView = getCoverView();
            C927850a8y c927850a8y = this.H3;
            VideoPinchViewContainer videoPinchViewContainer = (VideoPinchViewContainer) getPlayViewContainer();
            FeedItemFragmentVM feedItemFragmentVM2 = this.H0;
            if (!snapShotGestureControllerLIZ.LIZ && SnapShotPlayer.LIZLLL) {
                snapShotGestureControllerLIZ.LJIIIIZZ = coverView;
                snapShotGestureControllerLIZ.LJII = videoPinchViewContainer;
                snapShotGestureControllerLIZ.LJIIJ = c927850a8y;
                snapShotGestureControllerLIZ.LJIIIZ = feedItemFragmentVM2;
                if (view != null) {
                    if (view.getBackground() instanceof ColorDrawable) {
                        Drawable background = view.getBackground();
                        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
                        snapShotGestureControllerLIZ.LJIIL.put(view, Integer.valueOf(((ColorDrawable) background).getColor()));
                    }
                    view.setBackgroundColor(0);
                }
                if (SurfaceSnapShotService.INSTANCE.isV3Enable()) {
                    snapShotGestureControllerLIZ.LIZJ();
                }
            }
        }
        if (this.c.getActivity() == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bind(): FeedItemFragment not add, isPostAdd=");
            sb.append(this.T1);
            C1278390jGM.LIZJ("VideoViewHolder", StringBuilderCache.release(sb));
            return;
        }
        if (C09EF.LIZIZ(LJIILJJIL()) && aweme.isForwardAweme() && "ExtDetailChatOperator".equals(this.U.LJ().getOperatorClzName())) {
            forwardItem = aweme.getForwardItem();
        } else {
            forwardItem = aweme;
        }
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJIILIIL(forwardItem);
        }
        this.N = i;
        this.H2.selectPosition = i;
        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.x;
        if (penetrateTouchRelativeLayout != null) {
            penetrateTouchRelativeLayout.setPosition(i);
        }
        C1025120cfr c1025120cfr2 = this.c;
        this.L0 = (C1655810t56) ViewModelProviders.of(c1025120cfr2, c1025120cfr2.getFactory()).get(C1655810t56.class);
        this.P0 = PhotosService.LIZIZ.getFeedSlidesPhotosVM(this.c);
        C1025120cfr c1025120cfr3 = this.c;
        this.V0 = (C1025420cgL) ViewModelProviders.of(c1025120cfr3, c1025120cfr3.getFactory()).get(C1025420cgL.class);
        this.s.LIZJ(this.c);
        this.f9783t.LIZJ(this.c);
        this.H2.isPoiExclusiveViewHolder = LJJLIIIJL();
        VideoItemParams videoItemParams2 = this.H2;
        videoItemParams2.isAntiAddictionMode = this instanceof AntiAddictionViewHolder;
        videoItemParams2.LJJZ(i);
        if (this.s.LJFF()) {
            ShareDependService.LIZ.getClass();
            Aweme awemeLJJLI = C1081320e8V.LIZ().LJJLI(aweme);
            if (C21629519e6.LJJLIIIJLJLI(awemeLJJLI)) {
                this.N = i;
                bindStoryList(awemeLJJLI, i);
                return;
            }
            return;
        }
        AsyncQUIManager asyncQUIManager = this.f9781X;
        asyncQUIManager.LJI = i;
        asyncQUIManager.LJII = this.H1.LIZIZ;
        bind(aweme);
        if (C1653940t25.LIZLLL()) {
            C1653940t25.LIZIZ(this.A);
            return;
        }
        C1652980t0X c1652980t0X = C1653930t24.LIZ;
        if (c1652980t0X.LIZLLL() && c1652980t0X.LIZ()) {
            LJJIJIIJI(true);
        } else {
            C1653940t25.LIZ(this.A);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0t0N] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0t0Y] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0t0c] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0t0b] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0t0Q] */
    public VideoViewHolder(VideoViewHolderProducerParams videoViewHolderProducerParams, int i, ArrayList<InterfaceC1653790t1q> arrayList, InterfaceC1653550t1S interfaceC1653550t1S) {
        IHolderObserver iHolderObserverLIZJ;
        InterfaceC816400Vtb c1672810tWW;
        View videoView;
        BaseFeedPlayerView baseFeedPlayerViewLJIILIIL;
        String from;
        int videoType;
        super(videoViewHolderProducerParams, arrayList, interfaceC1653550t1S);
        this.r = new ArrayList();
        this.f9780O = 0;
        this.P = LJJLIIIJILLIZJL();
        this.Q = false;
        this.R = 0;
        this.f9781X = LJJJJIZL();
        this.f9782Y = new QUIManager();
        this.Z = null;
        this.u1 = false;
        this.v1 = false;
        this.x1 = false;
        this.y1 = false;
        this.mLegacyParams = new LegacyParams();
        this.P1 = 0;
        this.T1 = false;
        this.V1 = 0L;
        this.eventType = "";
        this.g2 = new InterfaceC1384330m1E() { // from class: X.0t0Q
            @Override // X.InterfaceC1384330m1E
            public final Aweme getOriginalAweme() {
                return this.LIZ.getOriginalAweme();
            }

            @Override // X.InterfaceC1384330m1E
            public final void LIZ(Aweme aweme) {
                this.LIZ.bind(aweme);
            }

            @Override // X.InterfaceC1384330m1E
            public final void LIZIZ(C1384270m18 listener) {
                AsyncQUIManager asyncQUIManager = this.LIZ.f9781X;
                asyncQUIManager.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                asyncQUIManager.LIZ.addBindFinishListener(listener);
            }

            @Override // X.InterfaceC1384330m1E
            public final void LIZJ(Class moduleClass) {
                AsyncQUIManager asyncQUIManager = this.LIZ.f9781X;
                asyncQUIManager.getClass();
                Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
                asyncQUIManager.LJ();
                asyncQUIManager.LIZ.setVisibility(moduleClass, 8);
            }
        };
        this.u2 = DefaultRootModulePicker.LIZLLL();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHolderObserver.class, false);
        if (serviceFromMap != null) {
            iHolderObserverLIZJ = (IHolderObserver) serviceFromMap;
        } else {
            iHolderObserverLIZJ = HolderObserver.LIZJ();
        }
        this.v2 = iHolderObserverLIZJ;
        this.C2 = false;
        this.P2 = new InterfaceC1652900t0P() { // from class: X.0t0N
            @Override // X.InterfaceC1652900t0P
            public final void LIZ(C1652890t0O c1652890t0O) {
                C1384260m17 c1384260m17;
                VideoViewHolder videoViewHolder = this.LIZ;
                videoViewHolder.getClass();
                String str = c1652890t0O.LIZ;
                str.getClass();
                if (!str.equals("bind_aweme")) {
                    if (str.equals("is_clean_mode") && (c1384260m17 = (C1384260m17) c1652890t0O.LIZIZ) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("storyListOperatorListener#isCleanMode open = ");
                        sb.append(c1384260m17.LIZIZ);
                        C1278390jGM.LIZJ("enter_clean_mode_tag", StringBuilderCache.release(sb));
                        videoViewHolder.isCleanMode(c1384260m17.LIZ, c1384260m17.LIZIZ);
                        return;
                    }
                    return;
                }
                Aweme aweme = (Aweme) c1652890t0O.LIZIZ;
                if (aweme == null) {
                    return;
                }
                videoViewHolder.bind(aweme);
            }
        };
        this.T2 = new InterfaceC1653480t1L() { // from class: X.0t0Y
            @Override // X.InterfaceC1653480t1L
            public final void LJIIJ(C1653000t0Z c1653000t0Z) {
                FeedItemFragmentVM feedItemFragmentVM;
                VideoViewHolder videoViewHolder = this.a;
                videoViewHolder.getClass();
                String str = c1653000t0Z.LIZ;
                str.getClass();
                if (!str.equals("enable_long_press")) {
                    if (str.equals("cancel_long_press_timer") && (feedItemFragmentVM = videoViewHolder.H0) != null) {
                        feedItemFragmentVM.l5.postValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                Object obj = c1653000t0Z.LIZIZ;
                if (obj == null) {
                    return;
                }
                videoViewHolder.LJJLL(((Boolean) obj).booleanValue());
            }
        };
        this.V2 = new InterfaceC20176913qO() { // from class: X.0t0c
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                C662302bS.LIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                C662302bS.LIZIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                C662302bS.LIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                C662302bS.LIZIZ();
            }
        };
        this.o3 = new InterfaceC20176913qO() { // from class: X.0t0b
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                VideoViewHolder videoViewHolder = this.a;
                if (!videoViewHolder.Q) {
                    return;
                }
                videoViewHolder.Q = false;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
                Boolean value;
                this.a.LJJLIL("onSurfaceAvailable");
                VideoViewHolder videoViewHolder = this.a;
                videoViewHolder.Q = true;
                if ((videoViewHolder instanceof PlayableVideoViewHolder) && (value = ((PlayableVideoViewHolder) videoViewHolder).LJLJJLL().f.getValue()) != null && value.booleanValue()) {
                    return;
                }
                VideoViewHolder videoViewHolder2 = this.a;
                Object obj = videoViewHolder2.I;
                if (obj instanceof InterfaceC942810aX6) {
                    ((InterfaceC942810aX6) obj).g1();
                    return;
                }
                C20123413hl.LJII(videoViewHolder2.U.LIZIZ());
                this.a.postEvent(0);
                FeedItemFragmentVM feedItemFragmentVM = this.a.H0;
                if (feedItemFragmentVM == null) {
                    return;
                }
                feedItemFragmentVM.y5.postValue(1);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i2, int i3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VideoViewHolder_onSurfaceTextureSizeChanged called with: width  = ");
                sb.append(i2);
                sb.append(", height = ");
                sb.append(i3);
                sb.append(" aweme id =");
                sb.append(this.a.getOriginalAweme().getAid());
                sb.append(" aweme desc=");
                sb.append((Object) C1667410tNo.LIZ(this.a.getOriginalAweme()));
                C1278390jGM.LIZJ("VideoViewHolder", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceAvailable(i2, i3);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceTextureSizeChanged(i2, i3);
            }
        };
        this.C3 = new C1652920t0R(this);
        this.G3 = new C1653210t0u(this);
        this.H3 = new C927850a8y(this, (C927860a8z) this.o.getValue());
        this.P3 = new HashMap();
        C1278390jGM.LIZJ("FeedPlayletPaymentDelegate videoviewholder", "0 VideoViewHolder()");
        this.H1 = videoViewHolderProducerParams;
        this.p2 = i;
        View view = videoViewHolderProducerParams.LIZ;
        if (view.getTag(R.id.yb__res_0x7f0a9f22) != null) {
            view.setBackgroundColor(0);
        }
        this.I = view.getContext();
        this.g1 = view;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = videoViewHolderProducerParams.LIZJ;
        View.OnTouchListener onTouchListener = videoViewHolderProducerParams.LJFF;
        Fragment lifecycleOwner = videoViewHolderProducerParams.LJ;
        BaseFeedPageParams baseFeedPageParams = videoViewHolderProducerParams.LJI;
        InterfaceC928600aAB interfaceC928600aAB = videoViewHolderProducerParams.LJII;
        this.mLegacyParams.setIHandlePlay(interfaceC928600aAB);
        this.U = baseFeedPageParams;
        this.q = videoViewHolderProducerParams.LJIIL;
        this.V = baseFeedPageParams.LIZ();
        this.S = interfaceC928600aAB;
        try {
            LJJIL(view);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.vid53", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
            if (view instanceof ViewGroup) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("viewId=");
                sb.append(view.getId());
                sb.append(", viewChildCount=");
                sb.append(((ViewGroup) view).getChildCount());
                C1278390jGM.LIZIZ("VideoViewHolder", StringBuilderCache.release(sb), null);
            }
            C1278390jGM.LIZIZ("VideoViewHolder", "init bindView", e);
            C462270Hxm.LIZ(getClass().getName(), view, this.I, 0);
        }
        C20279914Gs c20279914Gs = this.P;
        FrameLayout frameLayout = this.C;
        c20279914Gs.getClass();
        c20279914Gs.LIZJ = new WeakReference<>(frameLayout);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FrameLayout frameLayout2 = this.C;
        c807040VeV.getClass();
        C807040VeV.LJ(frameLayout2, lifecycleOwner);
        this.H2 = VideoItemParams.LJJLI(baseFeedPageParams, lifecycleOwner, this.d);
        ServiceManager.get();
        for (FeedViewHolderExtendFactory feedViewHolderExtendFactory : MonsterSingleTon.com_ss_android_ugc_aweme_feed_adapter_extend_FeedViewHolderExtendFactory(false)) {
            if (feedViewHolderExtendFactory.LIZ(i, videoViewHolderProducerParams)) {
                ((ArrayList) this.r).add(feedViewHolderExtendFactory.LIZIZ(videoViewHolderProducerParams));
            }
        }
        C1654600t39 c1654600t39 = C1654600t39.LIZ;
        C1652880t0N c1652880t0N = this.P2;
        c1654600t39.getClass();
        InterfaceC1652670t02 interfaceC1652670t02LJIIL = C1349370l6q.LIZ().LJIIL(videoViewHolderProducerParams, c1652880t0N);
        Intrinsics.checkNotNullExpressionValue(interfaceC1652670t02LJIIL, "createStoryListComponent(...)");
        this.s = interfaceC1652670t02LJIIL;
        C832690Wem c832690Wem = C832690Wem.LIZ;
        FrameLayout view2 = LJJJLZIJ();
        c832690Wem.getClass();
        Intrinsics.checkNotNullParameter(view2, "view");
        if (lifecycleOwner != null) {
            view2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC832880Wf5(lifecycleOwner, view2));
            lifecycleOwner.getLifecycle().addObserver(new C832710Weo(lifecycleOwner));
        }
        InterfaceC1652680t03 interfaceC1652680t03LJIIJJI = C1349370l6q.LIZ().LJIIJJI(videoViewHolderProducerParams, this.T2, false);
        Intrinsics.checkNotNullExpressionValue(interfaceC1652680t03LJIIJJI, "createStoryItemComponent(...)");
        this.f9783t = interfaceC1652680t03LJIIJJI;
        String str = videoViewHolderProducerParams.LJIIIIZZ;
        this.eventType = str;
        this.f9781X.LIZJ = str;
        LJJLIIIJ();
        this.M = lifecycleOwner;
        if (!FluxExp.LJ()) {
            this.x2 = new QUIManager();
        }
        if (((Boolean) ModulePreferenceExp.LIZJ.getValue()).booleanValue()) {
            C1655150t42 c1655150t42 = new C1655150t42(new C780160UcF(hashCode(), Integer.valueOf(i), videoViewHolderProducerParams.LJIIIIZZ, getClass().getSimpleName()));
            this.b2 = c1655150t42;
            AsyncQUIManager asyncQUIManager = this.f9781X;
            C1655100t3x c1655100t3x = new C1655100t3x(c1655150t42);
            asyncQUIManager.getClass();
            asyncQUIManager.LIZ.setPrefMonitor(c1655100t3x);
        }
        this.f9779J = interfaceC2238708j8;
        this.mLegacyParams.setLongPressLayoutTouchListener(onTouchListener);
        this.H2.isBasicMode = LJJLIIJ();
        this.H2.mFeedContext = videoViewHolderProducerParams.LIZLLL;
        this.c = new C1025120cfr();
        FragmentManager childFragmentManager = lifecycleOwner.getChildFragmentManager();
        this.T1 = false;
        if (C02Q0.LIZ(childFragmentManager)) {
            this.T1 = true;
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this.c, "VideoViewHolder");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(this.c, "VideoViewHolder");
            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        }
        if (ViewLeakFixV3.LIZ()) {
            C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(C1669240tQl.LIZ(this.c, this), this.c);
            this.a = c1318760kJTYk1;
            c1318760kJTYk1.f = true;
        } else {
            this.a = C1318760kJT.Yk1(C1669240tQl.LIZ(lifecycleOwner, this), lifecycleOwner);
        }
        this.H2.mDataCenter = this.a;
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((InterfaceC1652660t01) it.next()).LJIILL(this.c, this.H2, this.g2, this);
        }
        lifecycleOwner = ViewLeakFixV3.LIZ() ? this.c : lifecycleOwner;
        int i2 = C1672810tWW.LJIIIZ;
        C1025120cfr c1025120cfr = this.c;
        VideoItemParams videoItemParams = this.H2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (Intrinsics.areEqual(videoItemParams.getEventType(), "playlet") && ((Boolean) PlayletStartOptExp.LJFF.getValue()).booleanValue()) {
            Object objLIZIZ = PlayletServiceProvider.INSTANCE.getPlayletHelper().LIZIZ(lifecycleOwner, c1025120cfr, videoItemParams);
            if (!(objLIZIZ instanceof InterfaceC816400Vtb) || (c1672810tWW = (InterfaceC816400Vtb) objLIZIZ) == null) {
                if (C1672810tWW.LJIIJ) {
                    c1672810tWW = new C1672810tWW(lifecycleOwner, c1025120cfr, videoItemParams);
                } else {
                    c1672810tWW = InterfaceC816400Vtb.LIZ;
                }
            }
        } else if (C1672810tWW.LJIIJ) {
            c1672810tWW = new C1672810tWW(lifecycleOwner, c1025120cfr, videoItemParams);
        } else {
            c1672810tWW = InterfaceC816400Vtb.LIZ;
        }
        this.W = c1672810tWW;
        this.H2.LLFFF(c1672810tWW);
        this.H2.LLFII(c1672810tWW.LJFF());
        WidgetManager widgetManagerOf = WidgetManager.of(this.M, this.C);
        this.b = widgetManagerOf;
        widgetManagerOf.isDebug = false;
        if (this.x != null) {
            widgetManagerOf.setDataCenter(this.a);
        }
        Iterator it2 = ((ArrayList) this.r).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1652660t01) it2.next()).LJIIJJI(this.a);
        }
        if (LJJLIIJ()) {
            C1278390jGM.LIZJ("VideoViewHolder", "bindBasicWidget");
            LJJIJIIJIL();
        } else if (!this.f9783t.LIZLLL() && !(this instanceof DynamicVideoViewHolder) && !(this instanceof PlayableVideoViewHolder)) {
            C1278390jGM.LIZJ("VideoViewHolder", "bindWidget");
            LJJIZ();
        } else {
            C1278390jGM.LIZJ("VideoViewHolder", "bindCleanModeWidget");
            LJJIJIL();
        }
        this.k = super.LJIILIIL();
        LJJJJJ(this.C);
        WeakHashMap<Context, WeakContainer<VideoViewHolder>> weakHashMap = V3;
        if (weakHashMap.get(this.I) == null) {
            weakHashMap.put(this.I, new WeakContainer<>());
        }
        if (this.a != null) {
            FeedParam feedParamLJ = this.U.LJ();
            if (feedParamLJ == null) {
                from = "";
            } else {
                from = feedParamLJ.getFrom();
            }
            if (TextUtils.isEmpty(from)) {
                if (feedParamLJ == null) {
                    from = "";
                } else {
                    from = feedParamLJ.getEventType();
                }
            }
            this.a.bl1(from, "video_from");
            C1318760kJT c1318760kJT = this.a;
            if (feedParamLJ == null) {
                videoType = 0;
            } else {
                videoType = feedParamLJ.getVideoType();
            }
            c1318760kJT.bl1(Integer.valueOf(videoType), "video_type");
        }
        weakHashMap.get(this.I).add(this);
        this.H2.mOnInternalEventListener = interfaceC2238708j8;
        FeedParam feedParamLJ2 = this.U.LJ();
        VideoItemParams videoItemParams2 = this.H2;
        videoItemParams2.mFeedAllScreenHelper = this.P;
        videoItemParams2.videoPlayerView = this.G3;
        videoItemParams2.LJZL(this.f9783t.LIZLLL());
        this.H2.LJLLI(feedParamLJ2 != null ? feedParamLJ2.getPoiFTask() : "");
        VideoItemParams videoItemParams3 = this.H2;
        videoItemParams3.mFeedUGView = this.C3;
        videoItemParams3.mBaseFeedPlayerView = super.LJIILIIL();
        this.H2.LJLJI(getFeedPlayerAbility());
        this.H2.mStoryItemComponent = this.f9783t;
        C1FOT c1fotLIZJ = InteractVideoService.LIZLLL().LIZJ();
        this.p1 = c1fotLIZJ;
        this.H2.mUniversalActivityEntranceView = c1fotLIZJ;
        if (getFeedPlayerView() != null) {
            videoView = getFeedPlayerView().getVideoView();
        } else {
            videoView = null;
        }
        ((HashMap) this.P3).put(ContentConsumptionViewHolderDelegate.class, new ContentConsumptionViewHolderDelegate(this.H2, videoView, this.C));
        ((HashMap) this.P3).put(C1405240mYx.class, new C1405240mYx(this.F));
        ((HashMap) this.P3).put(C1399860mQH.class, new C1399860mQH(this.F));
        this.H2.mContentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) getDelegateP(ContentConsumptionViewHolderDelegate.class);
        if (((Boolean) RegularAlphaOverlappingRenderOpt.LIZ.getValue()).booleanValue()) {
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.f6p);
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof InterfaceC1652750t0A) {
                ((InterfaceC1652750t0A) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LIZJ();
            }
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.comment_layout);
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof InterfaceC1652750t0A) {
                ((InterfaceC1652750t0A) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).LIZJ();
            }
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g1, R.id.d6d);
            if (callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof InterfaceC1652750t0A) {
                ((InterfaceC1652750t0A) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3).LIZJ();
            }
        }
        C1653950t26 c1653950t26 = C1653940t25.LIZ;
        if (c1653950t26.LIZJ() && c1653950t26.LIZIZ()) {
            this.x.setOverlappingRendering(false);
        }
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_video_view_holder_bg") && this.C.getBackground() != null) {
            this.C.setBackground(null);
        }
        IHolderObserver iHolderObserver = this.v2;
        FrameLayout frameLayout3 = this.C;
        VideoItemParams videoItemParams4 = this.H2;
        LJJJIL();
        iHolderObserver.LIZIZ(frameLayout3, videoItemParams4);
        AsyncQUIManager asyncQUIManager2 = this.f9781X;
        QIManagerBindListener qIManagerBindListener = new QIManagerBindListener() { // from class: X.0t07
            @Override // com.ss.android.ugc.aweme.kiwi.extension.QIManagerBindListener
            public final void onBindInnerFinish() {
                VideoViewHolder videoViewHolder = this.LIZ;
                videoViewHolder.v2.LIZ(videoViewHolder.H2);
            }
        };
        asyncQUIManager2.getClass();
        asyncQUIManager2.LIZ.setBindListener(qIManagerBindListener);
        PlayMessageScheduler.LIZ.getClass();
        if (PlayMessageScheduler.Companion.LIZ().isPrepared() && (baseFeedPlayerViewLJIILIIL = super.LJIILIIL()) != null && baseFeedPlayerViewLJIILIIL.LJ() != null && baseFeedPlayerViewLJIILIIL.LJ().LIZIZ() != 1) {
            PlayMessageScheduler.Companion.LIZ().LIZIZ();
        }
    }
}
