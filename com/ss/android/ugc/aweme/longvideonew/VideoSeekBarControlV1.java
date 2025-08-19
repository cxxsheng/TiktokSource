package com.ss.android.ugc.aweme.longvideonew;

import X.AbstractC1366260lY5;
import X.AbstractC1630430sQA;
import X.AbstractC1681660tkn;
import X.AbstractC21647719h2;
import X.AnonymousClass1454;
import X.AnonymousClass1463;
import X.C03GP;
import X.C094F;
import X.C0LPM;
import X.C0W41;
import X.C0XUJ;
import X.C0YB1;
import X.C0YR2;
import X.C1025120cfr;
import X.C1028270ckw;
import X.C1078920e4d;
import X.C1229170hyy;
import X.C1229180hyz;
import X.C1303030ju6;
import X.C1365930lXY;
import X.C1366200lXz;
import X.C1366210lY0;
import X.C138E;
import X.C1397910mN8;
import X.C1399520mPj;
import X.C1399540mPl;
import X.C1399550mPm;
import X.C1399560mPn;
import X.C14HE;
import X.C1656390t62;
import X.C1657890t8S;
import X.C1671620tUb;
import X.C1675870tbS;
import X.C1679340th3;
import X.C1679660thZ;
import X.C1679780thl;
import X.C1681290tkC;
import X.C1681330tkG;
import X.C1681410tkO;
import X.C1681420tkP;
import X.C1681480tkV;
import X.C1681540tkb;
import X.C1681590tkg;
import X.C1681750tkw;
import X.C1681970tlI;
import X.C1692520u2J;
import X.C1693080u3D;
import X.C1693260u3V;
import X.C1693360u3f;
import X.C1697090u9g;
import X.C16EO;
import X.C1974607hd;
import X.C19818112Zc;
import X.C19UD;
import X.C1ISK;
import X.C1IUN;
import X.C20081113aw;
import X.C2049607tj;
import X.C20848816bT;
import X.C21298018Gh;
import X.C21629519e6;
import X.C217700lw;
import X.C23573095k;
import X.C545980LMr;
import X.C565630M0g;
import X.C792870Uwk;
import X.C920003bv;
import X.C951690alQ;
import X.InterfaceC1036180cxh;
import X.InterfaceC1657860t8P;
import X.InterfaceC1658650t9g;
import X.InterfaceC1659530tB6;
import X.InterfaceC1671600tUZ;
import X.InterfaceC1681470tkU;
import X.InterfaceC544290LGe;
import X.InterpolatorC836940Wld;
import X.RunnableC1681460tkT;
import Y.AConsumerS120S0100000_33;
import Y.AObjectS170S0100000_33;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.ttnet.TTNetExceptionStorage;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayOptConfig;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.SeekBarDragHideBottomTabAB;
import com.ss.android.ugc.aweme.experiment.SeekBarResetDragSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.BottomTabScrollExperiment;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarCleanModeStateResetExp;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbPreviewMode;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarThumbRequestAb;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.SeekBarTrackingPlayProgressAb;
import com.ss.android.ugc.aweme.feed.ui.seekbar.exp.VideoChapterExperimentKt;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ext.ChapterSeekBarDrawer;
import com.ss.android.ugc.aweme.feed.ui.seekbar.ui.RoundImageView;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDataService;
import com.ss.android.ugc.aweme.playlet.service.PlayletDataService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.ChapterBarColorInfo;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.MusicCardInfo;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public class VideoSeekBarControlV1 extends AbstractC1681660tkn implements InterfaceC1671600tUZ {
    public static final /* synthetic */ int o3 = 0;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean C1;
    public final C1399520mPj C2;
    public boolean D;
    public Aweme E;
    public final Lazy F;
    public final View G;
    public final C1399540mPl G2;
    public final Lazy H;
    public int H0;
    public final C1681330tkG H1;
    public final Lazy H2;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11120J;
    public boolean K;
    public int L;
    public boolean L0;
    public final C1681420tkP L1;
    public long M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public long f11121O;
    public long P;
    public AbstractC21647719h2 P0;
    public final Function0<Unit> P1;
    public boolean P2;
    public boolean Q;
    public final AObjectS170S0100000_33 R;
    public final AObjectS170S0100000_33 S;
    public IBaseListFragmentPanel T;
    public final AObjectS170S0100000_33 T1;
    public final RunnableC1681460tkT T2;
    public C1681290tkC U;
    public C1657890t8S V;
    public final C21298018Gh V0;
    public final AObjectS170S0100000_33 V1;
    public Pair<String, ? extends Runnable> V2;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public int f11122X;

    /* renamed from: Y, reason: collision with root package name */
    public int f11123Y;
    public boolean Z;
    public final CustomizedUISeekBar a;
    public final LinearLayout b;
    public LambdaSubscriber b1;
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> b2;
    public final RoundImageView c;
    public final View d;
    public final ViewGroup e;
    public final View f;
    public final TextView g;
    public FlowableEmitter<Float> g1;
    public boolean g2;
    public boolean h;
    public DuxPopover i;
    public boolean j;
    public final boolean k;
    public AbstractC1630430sQA<Bitmap> l;

    /* renamed from: m, reason: collision with root package name */
    public DataSource<CloseableReference<CloseableImage>> f11124m;
    public CloseableReference<CloseableImage> n;
    public int o;
    public Rect p;
    public int p1;
    public final C1366200lXz p2;
    public Rect q;
    public final C1399560mPn r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f11125t;
    public final RecyclerView u;
    public int u1;
    public final C0YB1 u2;
    public final C1365930lXY v;
    public final Lazy v1;
    public final AbstractC1366260lY5 v2;
    public final InterfaceC1681470tkU w;
    public final FrameLayout x;
    public final Lazy x1;
    public final Lazy x2;
    public final SeekBarThumbPreviewPresenter y;
    public IPlayerManager y1;
    public final ChapterSeekBarDrawer y2;
    public final C094F z;

    public boolean LJIJJLI() {
        return true;
    }

    public Pair<Boolean, Boolean> LJIL() {
        return null;
    }

    public void onFullFeedFragmentLifeCycleEvent(C1679660thZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final C0XUJ LJIIJJI() {
        return (C0XUJ) this.v1.getValue();
    }

    public final LayoutInfo LJIIL() {
        return (LayoutInfo) this.H2.getValue();
    }

    public final TextView LJIILIIL() {
        return (TextView) this.F.getValue();
    }

    public final boolean LJIILJJIL() {
        C1679780thl c1679780thlLJIJ = LJIJ();
        if (c1679780thlLJIJ != null && c1679780thlLJIJ.p != null) {
            return true;
        }
        return false;
    }

    public final TextView LJIIZILJ() {
        return (TextView) this.H.getValue();
    }

    public final C1679780thl LJIJ() {
        return (C1679780thl) this.x2.getValue();
    }

    public final class LayoutInfo {
        public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
        public final int LIZ;
        public final C1078920e4d LIZIZ;
        public final C1078920e4d LIZJ;
        public final C1078920e4d LIZLLL;
        public final C1078920e4d LJ;
        public final C1078920e4d LJFF;
        public boolean LJI;

        /* JADX WARN: Multi-variable type inference failed */
        public final int LIZ() {
            return ((Number) this.LJFF.getValue(this, LJIIIIZZ[4])).intValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean LIZIZ() {
            return ((Boolean) this.LJ.getValue(this, LJIIIIZZ[3])).booleanValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean LIZJ() {
            return ((Boolean) this.LIZJ.getValue(this, LJIIIIZZ[1])).booleanValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean LIZLLL() {
            return ((Boolean) this.LIZLLL.getValue(this, LJIIIIZZ[2])).booleanValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean LJ() {
            return ((Boolean) this.LIZIZ.getValue(this, LJIIIIZZ[0])).booleanValue();
        }

        static {
            MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LayoutInfo.class, "showThumb", "getShowThumb()Z", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl);
            MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(LayoutInfo.class, "showChapter", "getShowChapter()Z", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl2);
            MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(LayoutInfo.class, "showHighlight", "getShowHighlight()Z", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl3);
            MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(LayoutInfo.class, "enablePreciselyAdjust", "getEnablePreciselyAdjust()Z", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl4);
            MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(LayoutInfo.class, "baseLine", "getBaseLine()I", 0);
            Reflection.mutableProperty1(mutablePropertyReference1Impl5);
            LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5};
        }

        public LayoutInfo() {
            int iLJIIJ = VideoSeekBarControlV1.this.LJIIJ();
            this.LIZ = iLJIIJ;
            Boolean bool = Boolean.FALSE;
            this.LIZIZ = new C1078920e4d(bool, new ALambdaS970S0100000_33(this, 48));
            this.LIZJ = new C1078920e4d(bool, new ALambdaS970S0100000_33(this, 46));
            this.LIZLLL = new C1078920e4d(bool, new ALambdaS970S0100000_33(this, 47));
            this.LJ = new C1078920e4d(bool, new ALambdaS970S0100000_33(this, 45));
            this.LJFF = new C1078920e4d(Integer.valueOf(iLJIIJ), new ALambdaS970S0100000_33(this, 44));
            this.LJI = true;
        }
    }

    private final InterfaceC1657860t8P LJIILLIIL() {
        Fragment fragment;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        if (iBaseListFragmentPanel == null || (fragment = iBaseListFragmentPanel.getFragment()) == null || fragment.getActivity() == null) {
            return null;
        }
        return FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.W);
    }

    @Override // X.AbstractC1681660tkn
    public final void LJ() {
        C1681540tkb c1681540tkb = SeekBarThumbPreviewMode.LIZ;
        if (!SeekBarThumbPreviewMode.LIZ(this.E)) {
            LJJII(1.1f, false);
            C138E.LIZLLL("precisely_seek_end");
        }
    }

    public final boolean LJI() {
        if (LJIIL().LIZIZ() && !FeedPinchService.INSTANCE.getSpeedService().LIZ() && !LJIILJJIL()) {
            return true;
        }
        return false;
    }

    public int LJIIJ() {
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context = this.a.getContext();
        c14he.getClass();
        return C14HE.LJIIJ(context);
    }

    public final IPinchViewModel LJIILL() {
        Fragment fragment;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        if (iBaseListFragmentPanel == null || (fragment = iBaseListFragmentPanel.getFragment()) == null || fragment.getActivity() == null) {
            return null;
        }
        return FeedPinchService.INSTANCE.getPinchViewModel(fragment.getActivity(), this.W);
    }

    public final boolean LJJIIZI() {
        Aweme aweme = this.E;
        if (aweme == null || !C1675870tbS.LIZ(aweme, aweme.duration) || this.a.getAlpha() != 0.0f) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1671600tUZ
    public final void LIZ() {
        C138E.LIZLLL("precisely_seek_end");
        this.K = false;
        this.a.setThumbPreviewMode(false);
        C1679780thl c1679780thlLJIJ = LJIJ();
        if (c1679780thlLJIJ != null) {
            c1679780thlLJIJ.q = false;
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        TimonTransmit.android_view_View_postDelayed(this.a, this.T2, 2000L);
        LJIIIIZZ(this.T, false);
        LJII();
    }

    @Override // X.InterfaceC1671600tUZ
    public final void LIZIZ() {
        if (this.H1.c.bottom != this.a.getBottom()) {
            C1681410tkO c1681410tkO = C1681410tkO.LIZ;
            C1681330tkG c1681330tkG = this.H1;
            c1681410tkO.getClass();
            C1681410tkO.LIZ(c1681330tkG);
            C1681290tkC c1681290tkC = this.U;
            if (c1681290tkC != null) {
                c1681290tkC.Yk1();
            }
            C1681420tkP c1681420tkP = this.L1;
            if (c1681420tkP != null) {
                c1681420tkP.LIZ();
            }
        }
    }

    public final void LJJIZ() {
        IFeedViewHolder curFeedViewHolder;
        VideoViewHolder videoViewHolder;
        FrameLayout frameLayout;
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (iBaseListFragmentPanel != null) {
            curFeedViewHolder = iBaseListFragmentPanel.getCurFeedViewHolder();
        } else {
            curFeedViewHolder = null;
        }
        if ((curFeedViewHolder instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) curFeedViewHolder) != null && (frameLayout = videoViewHolder.C) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rqu);
        }
        if (this.p == null) {
            this.p = new Rect();
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getGlobalVisibleRect(this.p);
        }
    }

    public void onDestroy() {
        Application application;
        C21298018Gh c21298018Gh = this.V0;
        if (c21298018Gh != null) {
            Activity activityLIZ = C21298018Gh.LIZ(this.a.getContext());
            if ((activityLIZ instanceof FragmentActivity) && activityLIZ != null && (application = activityLIZ.getApplication()) != null) {
                application.unregisterActivityLifecycleCallbacks(c21298018Gh.LJIIIIZZ);
            }
        }
        LambdaSubscriber lambdaSubscriber = this.b1;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
        if (((Number) SeekBarMemoryOpt.LIZ.getValue()).intValue() != 0) {
            ActivityStack.removeAppBackGroundListener(this.a.getAppStatusListener());
        }
    }

    public final void LJII() {
        C1681420tkP c1681420tkP;
        C1229180hyz c1229180hyzLIZ;
        QArchLiveData<Aweme> qArchLiveData;
        if (!BottomTabScrollExperiment.LIZ() || this.f11120J || this.K || this.H1.LIZ()) {
            return;
        }
        Activity activityLJIIIZ = LJIIIZ(this.a.getContext());
        if ((activityLJIIIZ instanceof FragmentActivity) && activityLJIIIZ != null && (c1229180hyzLIZ = C1229170hyy.LIZ(activityLJIIIZ)) != null && (qArchLiveData = c1229180hyzLIZ.c) != null && qArchLiveData.getValue() != null) {
            return;
        }
        IPinchViewModel iPinchViewModelLJIILL = LJIILL();
        if ((iPinchViewModelLJIILL == null || !iPinchViewModelLJIILL.s30()) && (c1681420tkP = this.L1) != null) {
            c1681420tkP.LIZIZ = true;
        }
    }

    public final boolean LJFF() {
        Integer numValueOf;
        if (!this.f11120J || !((Boolean) SeekBarResetDragSettings.LIZ.getValue()).booleanValue() || !(AppMonitor.INSTANCE.getCurrentActivity() instanceof AmeSSActivity) || C1303030ju6.LIZ || System.currentTimeMillis() - C1303030ju6.LIZIZ < 500) {
            return false;
        }
        this.a.LJIIL(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetDragState");
        sb.append(",eT: ");
        sb.append(this.W);
        sb.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        String aid = null;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",id:");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(",pl:");
        sb.append(this.T);
        sb.append(",hs:");
        sb.append(hashCode());
        sb.append(",tc:");
        sb.append(this.f11120J);
        sb.append(",st:");
        sb.append(this.a.getState());
        sb.append(",v:");
        sb.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb));
        return true;
    }

    public final Pair<Boolean, Boolean> LJJJIL() {
        boolean z;
        boolean z2;
        Integer numValueOf;
        VideoControl videoControl;
        VideoControl videoControl2;
        IPlayletDataService iPlayletDataServiceLJFF;
        FragmentActivity activity;
        String previousPage;
        FeedParam feedParam;
        Fragment fragment;
        if (this.Q) {
            if (SeekBarCleanModeStateResetExp.LIZ()) {
                this.a.LJIIJJI(this.E);
            }
            Boolean bool = Boolean.FALSE;
            return TuplesKt.to(bool, bool);
        }
        if (FeedC2RecommendService.INSTANCE.isPinchingToC2Feed()) {
            Boolean bool2 = Boolean.FALSE;
            return TuplesKt.to(bool2, bool2);
        }
        Pair<Boolean, Boolean> pairLJIL = LJIL();
        if (pairLJIL != null) {
            return pairLJIL;
        }
        if (LJIJJ(this.E)) {
            Boolean bool3 = Boolean.FALSE;
            return TuplesKt.to(bool3, bool3);
        }
        Aweme aweme = this.E;
        boolean z3 = true;
        boolean z4 = false;
        if (aweme != null && aweme.playletCardType == 1) {
            z = true;
        } else {
            z = false;
        }
        String aid = null;
        if (z && (iPlayletDataServiceLJFF = PlayletDataService.LJFF()) != null) {
            IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
            if (iBaseListFragmentPanel != null && (fragment = iBaseListFragmentPanel.getFragment()) != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            C1679780thl c1679780thlLJIJ = LJIJ();
            if (c1679780thlLJIJ != null && (feedParam = c1679780thlLJIJ.j) != null) {
                previousPage = feedParam.getPreviousPage();
            } else {
                previousPage = null;
            }
            if (iPlayletDataServiceLJFF.LIZLLL(activity, this.E, previousPage)) {
                Boolean bool4 = Boolean.FALSE;
                return TuplesKt.to(bool4, bool4);
            }
        }
        Aweme aweme2 = this.E;
        if (aweme2 != null && (videoControl2 = aweme2.getVideoControl()) != null && videoControl2.showProgressBar != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Aweme aweme3 = this.E;
        if (aweme3 != null && (videoControl = aweme3.getVideoControl()) != null && videoControl.draftProgressBar != 0) {
            z4 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ui result:");
        sb.append(z2);
        sb.append(',');
        sb.append(z4);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (!z4 && z2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[VideoSeekBarControlV1: updateSeekBarUI] ControlByAweme: can show: ");
            sb3.append(z2);
            sb3.append(" , can drag: ");
            sb3.append(z4);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(",eT: ");
            sb4.append(this.W);
            sb4.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel2 = this.T;
            if (iBaseListFragmentPanel2 != null) {
                numValueOf = Integer.valueOf(iBaseListFragmentPanel2.getCurIndex());
            } else {
                numValueOf = null;
            }
            sb4.append(numValueOf);
            sb4.append(",id:");
            Aweme aweme4 = this.E;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            sb4.append(aid);
            sb4.append(",pl:");
            sb4.append(this.T);
            sb4.append(",hs:");
            sb4.append(hashCode());
            sb4.append(",tc:");
            sb4.append(this.f11120J);
            sb4.append(",st:");
            sb4.append(this.a.getState());
            sb4.append(",v:");
            sb4.append(this.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb4));
        }
        if (C1675870tbS.LIZIZ(this.E)) {
            Aweme aweme5 = this.E;
            if (aweme5 != null) {
                aweme5.getAid();
            }
            z4 = true;
        } else {
            z3 = z2;
            if (!z3) {
                Boolean bool5 = Boolean.FALSE;
                return TuplesKt.to(bool5, bool5);
            }
        }
        this.a.LJIIJJI(this.E);
        this.a.setTriggerCancellationMinHeight(-1);
        return TuplesKt.to(Boolean.valueOf(z3), Boolean.valueOf(z4));
    }

    @Override // X.AbstractC1681660tkn
    public final void LIZLLL() {
        Activity activityP;
        FragmentActivity fragmentActivity;
        Fragment fragmentP;
        String eventType;
        int i;
        Activity activityP2;
        FragmentActivity fragmentActivity2;
        String eventType2;
        int iIntValue;
        int iIntValue2;
        String eventType3;
        String aid;
        FeedParam feedParamP;
        Integer num;
        C1365930lXY c1365930lXY;
        List<ChapterInfo> list;
        List<ChapterInfo> list2;
        Integer num2;
        FeedParam feedParamP2;
        FeedPlayerContext feedPlayerContext;
        C20081113aw c20081113awLJIIL;
        FeedParam feedParamP3;
        FeedPlayerContext feedPlayerContext2;
        FeedPlayerContext feedPlayerContext3;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext4;
        if (!LJI()) {
            return;
        }
        C138E.LIZLLL("precisely_seek_start");
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText("精准调节进度中");
        }
        this.a.performHapticFeedback(0, 1);
        C1681540tkb c1681540tkb = SeekBarThumbPreviewMode.LIZ;
        if (SeekBarThumbPreviewMode.LIZ(this.E)) {
            this.K = true;
            this.a.setThumbPreviewMode(true);
            C1679780thl c1679780thlLJIJ = LJIJ();
            if (c1679780thlLJIJ != null) {
                c1679780thlLJIJ.q = true;
            }
            final SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.y;
            if (seekBarThumbPreviewPresenter != null) {
                Aweme aweme = this.E;
                Object parent = seekBarThumbPreviewPresenter.LIZJ.LIZ.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                seekBarThumbPreviewPresenter.LJ = ((View) parent).getWidth() - (SeekBarThumbPreviewPresenter.LJJIIJ * 2);
                InterfaceC1659530tB6 interfaceC1659530tB62 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB62 != null && (feedPlayerContext3 = interfaceC1659530tB62.feedPlayerContext()) != null && feedPlayerContext3.LJIJJ() && (interfaceC1659530tB6 = seekBarThumbPreviewPresenter.LJFF) != null && (feedPlayerContext4 = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    feedPlayerContext4.LJJIII();
                }
                seekBarThumbPreviewPresenter.LJ(true);
                InterfaceC1659530tB6 interfaceC1659530tB63 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB63 != null && (feedPlayerContext2 = interfaceC1659530tB63.feedPlayerContext()) != null) {
                    feedPlayerContext2.observerForever((C1397910mN8) seekBarThumbPreviewPresenter.LJJIII.getValue());
                }
                InterfaceC1659530tB6 interfaceC1659530tB64 = seekBarThumbPreviewPresenter.LJFF;
                String authorUid = null;
                if (interfaceC1659530tB64 != null) {
                    activityP = interfaceC1659530tB64.getActivityP();
                } else {
                    activityP = null;
                }
                if (activityP instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activityP;
                } else {
                    fragmentActivity = null;
                }
                if (fragmentActivity != null) {
                    AbstractC21647719h2.w.getClass();
                    C565630M0g.LIZ(fragmentActivity).Ol1("seek_bar_preview", false);
                }
                CleanModeService cleanModeService = CleanModeService.INSTANCE;
                InterfaceC1659530tB6 interfaceC1659530tB65 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB65 != null) {
                    fragmentP = interfaceC1659530tB65.getFragmentP();
                } else {
                    fragmentP = null;
                }
                InterfaceC1659530tB6 interfaceC1659530tB66 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB66 != null && (feedParamP3 = interfaceC1659530tB66.getFeedParamP()) != null) {
                    eventType = feedParamP3.getEventType();
                } else {
                    eventType = null;
                }
                CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "seek_bar_preview");
                cleanModeCommand.LIZJ();
                cleanModeCommand.LIZIZ();
                cleanModeCommand.LJFF = false;
                cleanModeService.toggleCleanMode(fragmentP, eventType, cleanModeCommand);
                InterfaceC1659530tB6 interfaceC1659530tB67 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB67 != null && (feedPlayerContext = interfaceC1659530tB67.feedPlayerContext()) != null && (c20081113awLJIIL = feedPlayerContext.LJIIL()) != null) {
                    i = c20081113awLJIIL.LIZ;
                } else {
                    i = 0;
                }
                AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
                InterfaceC1659530tB6 interfaceC1659530tB68 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB68 != null) {
                    activityP2 = interfaceC1659530tB68.getActivityP();
                } else {
                    activityP2 = null;
                }
                if (activityP2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) activityP2;
                } else {
                    fragmentActivity2 = null;
                }
                InterfaceC1659530tB6 interfaceC1659530tB69 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB69 != null && (feedParamP2 = interfaceC1659530tB69.getFeedParamP()) != null) {
                    eventType2 = feedParamP2.getEventType();
                } else {
                    eventType2 = null;
                }
                seekBarThumbPreviewPresenter.LJJ = i + anonymousClass1454.LJIILIIL(fragmentActivity2, eventType2, seekBarThumbPreviewPresenter.LJIIJJI, i);
                seekBarThumbPreviewPresenter.LJJIFFI.notifyDataSetChanged();
                if (aweme != null && (num2 = aweme.duration) != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                seekBarThumbPreviewPresenter.LJIIIIZZ.clear();
                if (iIntValue != 0 && (c1365930lXY = seekBarThumbPreviewPresenter.LIZLLL) != null && (list = c1365930lXY.LIZLLL) != null && !list.isEmpty() && (list2 = seekBarThumbPreviewPresenter.LIZLLL.LIZLLL) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        if (!TextUtils.isEmpty(((ChapterInfo) obj).desc)) {
                            arrayList.add(obj);
                        }
                    }
                    int size = (arrayList.size() * SeekBarThumbPreviewPresenter.LJJIIJZLJL) + ((seekBarThumbPreviewPresenter.LJJ - arrayList.size()) * SeekBarThumbPreviewPresenter.LJJIIZ);
                    Iterator it = arrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        ChapterInfo chapterInfo = (ChapterInfo) it.next();
                        int iCeil = (int) Math.ceil(((((chapterInfo.timestamp / iIntValue) * size) - (SeekBarThumbPreviewPresenter.LJJIIJZLJL * i2)) / SeekBarThumbPreviewPresenter.LJJIIZ) + i2);
                        if (iCeil == 0) {
                            seekBarThumbPreviewPresenter.LJIIIIZZ.put(1, chapterInfo.desc);
                        } else {
                            seekBarThumbPreviewPresenter.LJIIIIZZ.put(Integer.valueOf(iCeil), chapterInfo.desc);
                        }
                        i2++;
                    }
                }
                seekBarThumbPreviewPresenter.LJII(seekBarThumbPreviewPresenter.LIZJ.LIZ.getProgress(), false);
                View view2 = seekBarThumbPreviewPresenter.LJIJI;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                seekBarThumbPreviewPresenter.LJIIJ = true;
                ArrayList arrayList2 = new ArrayList();
                FrameLayout frameLayout = seekBarThumbPreviewPresenter.LIZ;
                frameLayout.setTranslationY(frameLayout.getTranslationY() + SeekBarThumbPreviewPresenter.LJJIIZI);
                seekBarThumbPreviewPresenter.LIZ.setVisibility(0);
                C1671620tUb c1671620tUb = seekBarThumbPreviewPresenter.LIZJ;
                List<View> listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(new View[]{c1671620tUb.LIZ, c1671620tUb.LIZIZ, c1671620tUb.LIZLLL, seekBarThumbPreviewPresenter.LJIJJ, c1671620tUb.LIZJ, seekBarThumbPreviewPresenter.LIZ});
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                for (View view3 : listFilterNotNull) {
                    arrayList3.add(ObjectAnimator.ofFloat(view3, "translationY", view3.getTranslationY(), view3.getTranslationY() - SeekBarThumbPreviewPresenter.LJJIIZI));
                }
                arrayList2.addAll(arrayList3);
                List listFilterNotNull2 = ArraysKt___ArraysKt.filterNotNull(new View[]{seekBarThumbPreviewPresenter.LJIJJ, seekBarThumbPreviewPresenter.LIZJ.LIZJ});
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull2, 10));
                Iterator it2 = listFilterNotNull2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(ObjectAnimator.ofFloat(it2.next(), "alpha", 1.0f, 0.0f));
                }
                arrayList2.addAll(arrayList4);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList2);
                animatorSet.setDuration(200L);
                animatorSet.start();
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tUU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter2 = seekBarThumbPreviewPresenter;
                        seekBarThumbPreviewPresenter2.LJIIJ = false;
                        RoundImageView roundImageView = seekBarThumbPreviewPresenter2.LIZJ.LIZJ;
                        if (roundImageView != null) {
                            roundImageView.setVisibility(8);
                        }
                        View view4 = seekBarThumbPreviewPresenter.LJIIZILJ;
                        if (view4 != null) {
                            view4.setVisibility(0);
                        }
                        View view5 = seekBarThumbPreviewPresenter.LJIIZILJ;
                        if (view5 != null) {
                            view5.setTranslationY(0.0f);
                        }
                        View view6 = seekBarThumbPreviewPresenter.LJIJ;
                        if (view6 != null) {
                            view6.setVisibility(0);
                        }
                    }
                });
                seekBarThumbPreviewPresenter.LJIIJJI = aweme;
                float progress = seekBarThumbPreviewPresenter.LIZJ.LIZ.getProgress() / 10000;
                if (aweme != null && (num = aweme.duration) != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                seekBarThumbPreviewPresenter.LJIIL = (int) (progress * iIntValue2);
                seekBarThumbPreviewPresenter.LJIILIIL = System.currentTimeMillis();
                int i3 = seekBarThumbPreviewPresenter.LJIIL;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                InterfaceC1659530tB6 interfaceC1659530tB610 = seekBarThumbPreviewPresenter.LJFF;
                if (interfaceC1659530tB610 != null && (feedParamP = interfaceC1659530tB610.getFeedParamP()) != null) {
                    eventType3 = feedParamP.getEventType();
                } else {
                    eventType3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType3);
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("start_moment", i3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_frame_select_mode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter", "com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter", "mobEnterPreviewMode", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            }
        } else {
            LJJII(1.298f, true);
        }
        this.h = true;
        C1681420tkP c1681420tkP = this.L1;
        if (c1681420tkP != null) {
            c1681420tkP.LIZIZ = false;
        }
    }

    public static Activity LJIIIZ(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return null;
            }
        }
        return null;
    }

    public void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if (i != 1) {
            if (i == 2) {
                this.L = 2;
                if (!this.Z) {
                    this.a.LJFF(SeekBarState.Action.RESUME);
                    return;
                }
                return;
            }
            return;
        }
        this.Z = false;
        this.L = 1;
        C1679780thl c1679780thlLJIJ = LJIJ();
        if (c1679780thlLJIJ != null && c1679780thlLJIJ.i) {
            return;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.T2);
        this.a.LJFF(SeekBarState.Action.PAUSE);
    }

    @Subscribe
    public final void onVRDetailExitEvent(C1974607hd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.Z = false;
            this.L = 1;
            this.a.LJFF(SeekBarState.Action.PAUSE);
        } else {
            this.L = 2;
            this.a.LJFF(SeekBarState.Action.RESUME);
        }
        LJJIFFI(event.LIZIZ * 100);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
    public final void LJJIJ(final Runnable runnable) {
        Pair<String, ? extends Runnable> pair;
        String aid;
        if (!this.A && !this.B) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0tkM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr = new int[4];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.a, iArr);
                        if (iArr[0] == 0) {
                            runnable.run();
                        } else {
                            this.a.LJJIJ(runnable);
                        }
                    }
                }));
            }
            callScope.getCallResult();
            return;
        }
        Aweme aweme = this.E;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            pair = TuplesKt.to(aid, runnable);
        } else {
            pair = null;
        }
        this.V2 = pair;
    }

    public final void LJJIJIL(Aweme aweme) {
        List<ChapterInfo> list;
        List<ChapterInfo> moreChapterList;
        C1365930lXY c1365930lXY = this.v;
        List<ChapterInfo> list2 = null;
        if (c1365930lXY != null) {
            c1365930lXY.LIZJ = null;
            c1365930lXY.LIZ(null);
        }
        if (!VideoChapterExperimentKt.LIZ.contains(this.W)) {
            C1365930lXY c1365930lXY2 = this.v;
            if (c1365930lXY2 != null) {
                c1365930lXY2.LIZJ = aweme;
            }
            if (c1365930lXY2 != null) {
                if (aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && (!moreChapterList.isEmpty())) {
                    list2 = moreChapterList;
                }
                c1365930lXY2.LIZ(list2);
            }
            C1365930lXY c1365930lXY3 = this.v;
            if (c1365930lXY3 != null && (list = c1365930lXY3.LIZLLL) != null && (!list.isEmpty())) {
                C1679780thl c1679780thlLJIJ = LJIJ();
                if (c1679780thlLJIJ != null) {
                    c1679780thlLJIJ.d = true;
                }
                LayoutInfo layoutInfoLJIIL = LJIIL();
                layoutInfoLJIIL.LIZJ.setValue(layoutInfoLJIIL, LayoutInfo.LJIIIIZZ[1], Boolean.TRUE);
                return;
            }
            return;
        }
        C1679780thl c1679780thlLJIJ2 = LJIJ();
        if (c1679780thlLJIJ2 == null) {
            return;
        }
        c1679780thlLJIJ2.d = false;
    }

    public void onPlayerControllerRenderFirstFrameEvent(C1681590tkg event) {
        IPlayerManager iPlayerManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.W, "record_inspire_detail") && this.I == 0 && (iPlayerManager = this.y1) != null) {
            long duration = iPlayerManager.getDuration();
            if (!AnonymousClass1454.LIZIZ.LJIIJJI(this.E, this.W)) {
                C792870Uwk c792870Uwk = C792870Uwk.LIZ;
                this.I = C792870Uwk.LIZJ((int) duration);
                TextView textViewLJIIZILJ = LJIIZILJ();
                if (textViewLJIIZILJ != null) {
                    textViewLJIIZILJ.setText(c792870Uwk.LIZ(this.I, false));
                }
            } else {
                LJJIJL(duration);
            }
        }
        if (!this.g2) {
            LJJIZ();
        }
        LJJIJIIJIL(this.E, this.W);
        this.j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r8 = this;
            if (r9 != 0) goto L4
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = r8.E
        L4:
            boolean r0 = X.C0LPM.LIZIZ(r9)
            r7 = 0
            java.lang.String r5 = "VideoSeekBarControlV1-isMultiProgressbarMode"
            r4 = 4
            r6 = 0
            r1 = 1
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r2 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            java.lang.String r0 = r8.W
            boolean r0 = r2.isFeedMixAggregatedEnabled(r0, r9)
            if (r0 == 0) goto L47
            X.0t8P r2 = r8.LJIILLIIL()
            if (r2 == 0) goto L45
            if (r9 == 0) goto L43
            java.lang.String r0 = r9.getStoryWrappedAwemeId()
        L26:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.Y01(r0)
            if (r0 == 0) goto L45
            r3 = 1
        L2d:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isMixMultiBar = "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r5, r0)
            if (r3 == 0) goto L47
            return r1
        L43:
            r0 = r6
            goto L26
        L45:
            r3 = 0
            goto L2d
        L47:
            X.0t8P r0 = r8.LJIILLIIL()
            if (r0 == 0) goto L59
            if (r9 == 0) goto L53
            java.lang.String r6 = r9.getStoryWrappedAwemeId()
        L53:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.Y01(r6)
            if (r0 != 0) goto L67
        L59:
            if (r9 == 0) goto L6d
            boolean r0 = r9.isStory()
            if (r0 != r1) goto L6d
            boolean r0 = X.C21629519e6.LJJJIL(r9)
            if (r0 != 0) goto L6d
        L67:
            java.lang.String r0 = "daily = true"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r5, r0)
            return r1
        L6d:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.LJIILL()
            if (r0 == 0) goto L93
            boolean r0 = r0.Eg1()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.LJIILL()
            if (r0 == 0) goto L9c
            boolean r0 = r0.Eg1()
            if (r0 != r1) goto L9c
        L85:
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r0 = r0.getFamiliarStoryService()
            boolean r0 = r0.showStoryProgressStyleInPinchView(r9)
            if (r0 == 0) goto L92
            r7 = 1
        L92:
            return r7
        L93:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.LJIILL()
            if (r0 == 0) goto L9c
            r0.ft0()
        L9c:
            com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel r0 = r8.LJIILL()
            if (r0 == 0) goto L92
            boolean r0 = r0.XA0()
            if (r0 != r1) goto L92
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1.LJIJJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJJ(String str) {
        Integer numValueOf;
        if (this.C) {
            this.C = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("progress return by ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(",eT: ");
            sb2.append(this.W);
            sb2.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
            String aid = null;
            if (iBaseListFragmentPanel != null) {
                numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(",id:");
            Aweme aweme = this.E;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb2.append(aid);
            sb2.append(",pl:");
            sb2.append(this.T);
            sb2.append(",hs:");
            sb2.append(hashCode());
            sb2.append(",tc:");
            sb2.append(this.f11120J);
            sb2.append(",st:");
            sb2.append(this.a.getState());
            sb2.append(",v:");
            sb2.append(this.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        }
    }

    public final void LJJIJL(long j) {
        FragmentActivity fragmentActivity;
        int iIntValue;
        C1679780thl c1679780thlLJIJ;
        MutableLiveData<Pair<String, Long>> mutableLiveData;
        String aid;
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        Context context = this.a.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        long jLJIJJLI = anonymousClass1454.LJIJJLI(fragmentActivity, this.E, this.W);
        if (jLJIJJLI > 0) {
            j = jLJIJJLI;
        }
        int i = (int) j;
        int i2 = i / 1000;
        Integer videoDuration = this.a.getVideoDuration();
        if (videoDuration != null) {
            iIntValue = videoDuration.intValue();
        } else {
            iIntValue = 0;
        }
        int i3 = iIntValue / 1000;
        if (i2 > 0 && (i3 != i2 || this.I != i2)) {
            this.a.setVideoDuration(Integer.valueOf(i));
            C792870Uwk c792870Uwk = C792870Uwk.LIZ;
            this.I = C792870Uwk.LIZJ(i);
            TextView textViewLJIIZILJ = LJIIZILJ();
            if (textViewLJIIZILJ != null) {
                textViewLJIIZILJ.setText(c792870Uwk.LIZ(this.I, false));
            }
            C1399520mPj c1399520mPj = this.C2;
            if (c1399520mPj != null) {
                c1399520mPj.LJFF = Integer.valueOf(i);
            }
            C1399540mPl c1399540mPl = this.G2;
            if (c1399540mPl != null) {
                c1399540mPl.LIZJ = Integer.valueOf(i);
            }
        }
        if (j > 0 && (c1679780thlLJIJ = LJIJ()) != null && (mutableLiveData = c1679780thlLJIJ.v) != null) {
            Aweme aweme = this.E;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            mutableLiveData.setValue(new Pair<>(aid, Long.valueOf(j)));
        }
    }

    public final void LJJIJLIJ(Aweme aweme) {
        List<EpisodeHighlight> listLIZ;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        C1679780thl c1679780thlLJIJ = LJIJ();
        if (c1679780thlLJIJ != null) {
            c1679780thlLJIJ.f = false;
        }
        InterfaceC1681470tkU interfaceC1681470tkU = this.w;
        List<EpisodeHighlight> list2 = null;
        if (interfaceC1681470tkU != null) {
            interfaceC1681470tkU.setAweme(null);
        }
        InterfaceC1681470tkU interfaceC1681470tkU2 = this.w;
        if (interfaceC1681470tkU2 != null) {
            interfaceC1681470tkU2.LIZIZ(null);
        }
        LayoutInfo layoutInfoLJIIL = LJIIL();
        C1078920e4d c1078920e4d = layoutInfoLJIIL.LIZLLL;
        KProperty<?>[] kPropertyArr = LayoutInfo.LJIIIIZZ;
        c1078920e4d.setValue(layoutInfoLJIIL, kPropertyArr[2], Boolean.FALSE);
        if (aweme != null && aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJJIL() && !C1692520u2J.LIZIZ.LJ(aweme)) {
                InterfaceC1681470tkU interfaceC1681470tkU3 = this.w;
                if (interfaceC1681470tkU3 != null) {
                    interfaceC1681470tkU3.setAweme(aweme);
                }
                InterfaceC1681470tkU interfaceC1681470tkU4 = this.w;
                if (interfaceC1681470tkU4 != null) {
                    long jCoerceAtLeast = 0;
                    if (aweme.getVideo() != null) {
                        jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(r0.getDuration(), 0L);
                    }
                    interfaceC1681470tkU4.LIZJ(jCoerceAtLeast);
                }
                InterfaceC1681470tkU interfaceC1681470tkU5 = this.w;
                if (interfaceC1681470tkU5 != null) {
                    if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (list = episodeInfoStructNew.highlights) != null && (!list.isEmpty())) {
                        list2 = list;
                    }
                    interfaceC1681470tkU5.LIZIZ(list2);
                }
                InterfaceC1681470tkU interfaceC1681470tkU6 = this.w;
                if (interfaceC1681470tkU6 != null && (listLIZ = interfaceC1681470tkU6.LIZ()) != null && (!listLIZ.isEmpty())) {
                    C1679780thl c1679780thlLJIJ2 = LJIJ();
                    if (c1679780thlLJIJ2 != null) {
                        c1679780thlLJIJ2.f = true;
                    }
                    LayoutInfo layoutInfoLJIIL2 = LJIIL();
                    layoutInfoLJIIL2.LIZLLL.setValue(layoutInfoLJIIL2, kPropertyArr[2], Boolean.TRUE);
                }
            }
        }
    }

    public static void LJIJI(VideoSeekBarControlV1 videoSeekBarControlV1) {
        long currentPosition;
        long duration;
        Integer numValueOf;
        String aid;
        videoSeekBarControlV1.getClass();
        if ((BgPlayOptConfig.LIZ() && AppMonitor.INSTANCE.isAppBackground()) || videoSeekBarControlV1.LJJIIZI()) {
            return;
        }
        if (!videoSeekBarControlV1.a.isShown()) {
            videoSeekBarControlV1.B = true;
            return;
        }
        if (videoSeekBarControlV1.A) {
            return;
        }
        IPlayerManager iPlayerManager = videoSeekBarControlV1.y1;
        if (iPlayerManager != null) {
            currentPosition = iPlayerManager.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        IPlayerManager iPlayerManager2 = videoSeekBarControlV1.y1;
        if (iPlayerManager2 != null) {
            duration = iPlayerManager2.getDuration();
        } else {
            duration = 0;
        }
        if (currentPosition <= 0 || duration <= 0 || currentPosition >= duration) {
            return;
        }
        final float f = (currentPosition / duration) * 100;
        if (f < 10.0f) {
            return;
        }
        videoSeekBarControlV1.A = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init progress ");
        sb.append(f);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(videoSeekBarControlV1.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = videoSeekBarControlV1.T;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme = videoSeekBarControlV1.E;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(videoSeekBarControlV1.T);
        sb2.append(",hs:");
        sb2.append(videoSeekBarControlV1.hashCode());
        sb2.append(",tc:");
        sb2.append(videoSeekBarControlV1.f11120J);
        sb2.append(",st:");
        sb2.append(videoSeekBarControlV1.a.getState());
        sb2.append(",v:");
        sb2.append(videoSeekBarControlV1.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        final CustomizedUISeekBar customizedUISeekBar = videoSeekBarControlV1.a;
        final ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(videoSeekBarControlV1, 507);
        if (customizedUISeekBar.z == 0.0f) {
            customizedUISeekBar.setProgress(0);
            ValueAnimator valueAnimator = customizedUISeekBar.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            customizedUISeekBar.L = null;
            ValueAnimator valueAnimator2 = customizedUISeekBar.M;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            customizedUISeekBar.M = null;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(450L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.17f, 0.69f, 0.45f, 1.03f));
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0k9U
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    customizedUISeekBar.setProgress((int) (((Float) animatedValue).floatValue() * f * 100.0f));
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03Zj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = aLambdaS864S0100000_33;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function0 = aLambdaS864S0100000_33;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
            customizedUISeekBar.M = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            customizedUISeekBar.z = f;
            return;
        }
        aLambdaS864S0100000_33.invoke();
    }

    public final void LJJIFFI(float f) {
        String aid;
        Integer numValueOf;
        C1399520mPj c1399520mPj;
        if (BgPlayOptConfig.LIZ() && AppMonitor.INSTANCE.isAppBackground()) {
            LJJ("background");
            return;
        }
        this.a.setCachedProgress(Float.valueOf(f));
        if (!this.a.isShown()) {
            LJJ("not show");
            return;
        }
        if (LJJIIZI()) {
            LJJ("avoid update");
            return;
        }
        if (this.f11120J) {
            if (SeekBarTrackingPlayProgressAb.LIZJ && (c1399520mPj = this.C2) != null) {
                c1399520mPj.LJ(f / 100, true);
            }
            LJJ("touch");
            return;
        }
        if (!this.A && !this.B) {
            if (this.j) {
                String str = C1693360u3f.LIZ;
                String str2 = this.W;
                if (!Intrinsics.areEqual(str2, "general_search") && !Intrinsics.areEqual(str2, "trending_page")) {
                    LJJIJIIJIL(this.E, this.W);
                    this.j = false;
                }
            }
            if (this.M == 0 || SystemClock.elapsedRealtime() > this.M + 600) {
                ICastService companion = ICastService.LIZ.getInstance();
                Aweme aweme = this.E;
                String aid2 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid)) {
                    LJJ("casting");
                    return;
                }
                this.a.setProgressWithAnim(f);
                if (this.D) {
                    this.D = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("progress change = ");
                    sb.append(f);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(",eT: ");
                    sb2.append(this.W);
                    sb2.append(",ps:");
                    IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
                    if (iBaseListFragmentPanel != null) {
                        numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(",id:");
                    Aweme aweme2 = this.E;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    }
                    sb2.append(aid2);
                    sb2.append(",pl:");
                    sb2.append(this.T);
                    sb2.append(",hs:");
                    sb2.append(hashCode());
                    sb2.append(",tc:");
                    sb2.append(this.f11120J);
                    sb2.append(",st:");
                    sb2.append(this.a.getState());
                    sb2.append(",v:");
                    sb2.append(this.a.getVisibility());
                    CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            return;
        }
        LJJ("initializing");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114 A[LOOP:0: B:44:0x010e->B:46:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0161 A[LOOP:1: B:67:0x015b->B:69:0x0161, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1.LJJIII(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LJJIIJZLJL(String value) {
        Integer numValueOf;
        String aid;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(this.W, value)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new eT:");
            sb.append(value);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(",eT: ");
            sb2.append(this.W);
            sb2.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
            if (iBaseListFragmentPanel != null) {
                numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
            } else {
                numValueOf = null;
            }
            sb2.append(numValueOf);
            sb2.append(",id:");
            Aweme aweme = this.E;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            sb2.append(",pl:");
            sb2.append(this.T);
            sb2.append(",hs:");
            sb2.append(hashCode());
            sb2.append(",tc:");
            sb2.append(this.f11120J);
            sb2.append(",st:");
            sb2.append(this.a.getState());
            sb2.append(",v:");
            sb2.append(this.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
            this.W = value;
            LJJIL(this.E, value);
            System.nanoTime();
            final CustomizedUISeekBar seekBarView = this.a;
            String eventType = this.W;
            Intrinsics.checkNotNullParameter(seekBarView, "seekBarView");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            C1681750tkw c1681750tkw = SeekBarSystemExclusionAb.LIZ;
            Context context = seekBarView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!SeekBarSystemExclusionAb.LIZ(context, eventType)) {
                Context context2 = seekBarView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (!SeekBarSystemExclusionAb.LIZ(context2, eventType)) {
                    Rect rect = new Rect(0, 0, 0, 0);
                    if (Build.VERSION.SDK_INT >= 29) {
                        seekBarView.setSystemGestureExclusionRects(CollectionsKt__CollectionsJVMKt.listOf(rect));
                    }
                }
            } else if (Build.VERSION.SDK_INT >= 29) {
                TimonTransmit.android_view_View_post(seekBarView, new Runnable() { // from class: X.0tkv
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r10 = this;
                            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r4 = r1
                            android.graphics.Rect r3 = new android.graphics.Rect
                            int r0 = r4.getWidth()
                            r8 = 0
                            r3.<init>(r8, r8, r0, r8)
                            kotlin.Lazy r9 = com.ss.android.ugc.aweme.longvideonew.SeekBarSystemExclusionAb.LIZIZ
                            java.lang.Object r5 = r9.getValue()
                            X.0tkw r5 = (X.C1681750tkw) r5
                            android.view.ViewParent r1 = r4.getParent()
                            boolean r0 = r1 instanceof X.InterfaceC285530B0y
                            if (r0 == 0) goto Lb1
                            X.0B0y r1 = (X.InterfaceC285530B0y) r1
                            X.0B0z r1 = r1.getSeekBarTouchDelegate()
                            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate
                            if (r0 == 0) goto Lb1
                            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate r1 = (com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarTouchDelegate) r1
                            if (r1 == 0) goto Lb1
                            X.0tks r7 = r1.LIZ
                            if (r7 == 0) goto Lb1
                            int r0 = r5.LIZJ()
                            if (r0 <= 0) goto Lb1
                            android.graphics.Rect r6 = new android.graphics.Rect
                            android.graphics.Rect r0 = r7.LJII()
                            int r2 = r0.top
                            android.graphics.Rect r0 = r7.LJFF()
                            int r0 = r0.top
                            int r2 = r2 - r0
                            android.graphics.Rect r0 = r7.LJFF()
                            int r1 = r0.bottom
                            android.graphics.Rect r0 = r7.LJII()
                            int r0 = r0.bottom
                            int r1 = r1 - r0
                            r6.<init>(r8, r2, r8, r1)
                            int r1 = r3.top
                            int r0 = r6.top
                            int r1 = r1 - r0
                            r3.top = r1
                            int r1 = r3.bottom
                            int r0 = r6.bottom
                            int r1 = r1 + r0
                            r3.bottom = r1
                        L61:
                            java.lang.Object r0 = r9.getValue()
                            X.0tkw r0 = (X.C1681750tkw) r0
                            boolean r0 = r0.LIZIZ()
                            if (r0 == 0) goto L8f
                            com.ss.android.ugc.aweme.ml.api.SmartOHRService r0 = X.C1212510hY6.LIZ
                            X.0b2S r0 = r0.LIZ()
                            if (r0 == 0) goto L9d
                            int r1 = r0.LIZ()
                            r0 = 1
                            if (r1 != r0) goto L9d
                            int r2 = r3.left
                            android.content.Context r1 = r4.getContext()
                            int r0 = r5.LIZLLL()
                            float r0 = (float) r0
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            int r2 = r2 + r0
                            r3.left = r2
                        L8f:
                            java.lang.System.nanoTime()
                            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r3)
                            r4.setSystemGestureExclusionRects(r0)
                            java.lang.System.nanoTime()
                            return
                        L9d:
                            int r2 = r3.right
                            android.content.Context r1 = r4.getContext()
                            int r0 = r5.LIZLLL()
                            float r0 = (float) r0
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            int r2 = r2 - r0
                            r3.right = r2
                            goto L8f
                        Lb1:
                            int r2 = r3.top
                            android.content.Context r1 = r4.getContext()
                            int r0 = r5.LJI()
                            float r0 = (float) r0
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            int r2 = r2 - r0
                            r3.top = r2
                            int r2 = r3.bottom
                            android.content.Context r1 = r4.getContext()
                            int r0 = r5.LIZ()
                            float r0 = (float) r0
                            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                            int r0 = (int) r0
                            int r2 = r2 + r0
                            r3.bottom = r2
                            goto L61
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1681740tkv.run():void");
                    }
                });
            }
            System.nanoTime();
            LJJIJIL(this.E);
            LJJIJLIJ(this.E);
            C1679340th3.LIZIZ = null;
            C1679340th3.LIZLLL = null;
            C1679340th3.LJFF = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v60, types: [T, kotlin.Unit] */
    public void LJJJI(boolean z) {
        Integer numValueOf;
        int iLJII;
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL;
        Video video;
        Float cachedProgress;
        LJFF();
        if (!this.L0) {
            ComponentCallbacks2 componentCallbacks2LJIIIZ = LJIIIZ(this.a.getContext());
            if (componentCallbacks2LJIIIZ instanceof FragmentActivity) {
                AbstractC21647719h2.w.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) componentCallbacks2LJIIIZ);
                this.P0 = abstractC21647719h2LIZ;
                this.L0 = true;
                if (abstractC21647719h2LIZ != null) {
                    abstractC21647719h2LIZ.rl1((LifecycleOwner) componentCallbacks2LJIIIZ, new Observer() { // from class: X.0tkQ
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            CommonPageFragment commonPageFragmentGl1;
                            VerticalViewPager viewPager;
                            Integer num = (Integer) obj;
                            AbstractC21647719h2 abstractC21647719h2 = this.a.P0;
                            if (abstractC21647719h2 != null) {
                                commonPageFragmentGl1 = abstractC21647719h2.gl1();
                            } else {
                                commonPageFragmentGl1 = null;
                            }
                            if (commonPageFragmentGl1 instanceof InterfaceC1688750twE) {
                                VideoSeekBarControlV1 videoSeekBarControlV1 = this.a;
                                Aweme aweme = videoSeekBarControlV1.E;
                                Intrinsics.checkNotNull(num);
                                videoSeekBarControlV1.LJJJ(num.intValue(), aweme, true);
                            }
                            IBaseListFragmentPanel iBaseListFragmentPanel = this.a.T;
                            if (iBaseListFragmentPanel != null && (viewPager = iBaseListFragmentPanel.getViewPager()) != null) {
                                viewPager.setCanTouch(true);
                            }
                        }
                    });
                }
                AbstractC21647719h2 abstractC21647719h2 = this.P0;
                if (abstractC21647719h2 != null) {
                    abstractC21647719h2.Al1((LifecycleOwner) componentCallbacks2LJIIIZ, new Observer() { // from class: X.0tkR
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            Fragment fragmentRl1;
                            VerticalViewPager viewPager;
                            Integer num = (Integer) obj;
                            AbstractC21647719h2 abstractC21647719h22 = this.a.P0;
                            if (abstractC21647719h22 != null && (fragmentRl1 = abstractC21647719h22.Rl1()) != null) {
                                VideoSeekBarControlV1 videoSeekBarControlV1 = this.a;
                                boolean zLIZIZ = C1013600cNH.LIZIZ(fragmentRl1);
                                Aweme aweme = videoSeekBarControlV1.E;
                                Intrinsics.checkNotNull(num);
                                videoSeekBarControlV1.LJJJ(num.intValue(), aweme, zLIZIZ);
                                IBaseListFragmentPanel iBaseListFragmentPanel = videoSeekBarControlV1.T;
                                if (iBaseListFragmentPanel != null && (viewPager = iBaseListFragmentPanel.getViewPager()) != null) {
                                    viewPager.setCanTouch(true);
                                }
                            }
                        }
                    });
                }
            }
        }
        Pair<Boolean, Boolean> pairLJJJIL = LJJJIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update status,result:");
        sb.append(pairLJJJIL.getFirst().booleanValue());
        sb.append(',');
        sb.append(pairLJJJIL.getSecond().booleanValue());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        String aid = null;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (z) {
            this.a.LJFF(SeekBarState.Action.VIDEO_CHANGE);
        }
        this.b.setVisibility(8);
        RecyclerView recyclerView = this.f11125t;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        RoundImageView roundImageView = this.c;
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
        FrameLayout frameLayout = this.x;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        if (!pairLJJJIL.getFirst().booleanValue()) {
            LJJIIZ(4, "update not qualified");
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!z && (cachedProgress = this.a.getCachedProgress()) != null && cachedProgress.floatValue() > 0.0f) {
                this.a.setProgress(cachedProgress.floatValue());
            }
            LJJIIZ(0, "update status qualified");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (pairLJJJIL.getSecond().booleanValue()) {
            Aweme aweme2 = this.E;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                iLJII = video.getDuration();
            } else {
                iLJII = 0;
            }
            if (C21629519e6.LJIL(this.E) && (interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL()) != null) {
                iLJII = interfaceC1658650t9gLJIILIIL.LJII(this.E);
            }
            if (!AnonymousClass1454.LIZIZ.LJIIJJI(this.E, this.W)) {
                C792870Uwk c792870Uwk = C792870Uwk.LIZ;
                this.I = C792870Uwk.LIZJ(iLJII);
                TextView textViewLJIIZILJ = LJIIZILJ();
                if (textViewLJIIZILJ != null) {
                    textViewLJIIZILJ.setText(c792870Uwk.LIZ(this.I, false));
                }
            } else {
                LJJIJL(iLJII);
            }
            TextView textViewLJIILIIL = LJIILIIL();
            if (textViewLJIILIIL != null) {
                textViewLJIILIIL.setText(C792870Uwk.LIZ.LIZ(0, false));
                return;
            }
            return;
        }
        this.a.LJFF(SeekBarState.Action.FREEZE);
        this.s = false;
    }

    public void onFullFeedVideoChangeEvent(C1681480tkV event) {
        String aid;
        Integer numValueOf;
        int i;
        boolean z;
        IBaseListFragmentPanel iBaseListFragmentPanel;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        IPinchViewModel iPinchViewModelLJIILL;
        IBaseListFragmentPanel iBaseListFragmentPanel2;
        IFeedViewHolder curFeedViewHolder2;
        VideoItemParams videoItemParams2;
        C1025120cfr c1025120cfr2;
        IPinchViewModel iPinchViewModelLJIILL2;
        C21298018Gh c21298018Gh;
        VideoControl videoControl;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("super video change,aid:");
        Aweme aweme = event.LIZ;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel3 = this.T;
        if (iBaseListFragmentPanel3 != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel3.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme2 = this.E;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        sb2.append(aid2);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (this.f11120J) {
            this.a.LJIIL(false);
        }
        String str = event.LIZIZ;
        if (str == null) {
            str = "";
        }
        LJJIIJZLJL(str);
        LJJIII(event.LIZ);
        this.f11122X = event.LIZJ;
        this.L = 0;
        Aweme aweme3 = this.E;
        if (aweme3 != null && (videoControl = aweme3.getVideoControl()) != null) {
            i = videoControl.showProgressBar;
        } else {
            i = 0;
        }
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(this.W, "homepage_hot") && (c21298018Gh = this.V0) != null) {
            c21298018Gh.LIZ = z;
        }
        if (!Intrinsics.areEqual(this.T, event.LIZLLL)) {
            LJJIIJ(event.LIZLLL);
        }
        if (((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LJIIL().LIZ && (iBaseListFragmentPanel2 = this.T) != null && (curFeedViewHolder2 = iBaseListFragmentPanel2.getCurFeedViewHolder()) != null && (videoItemParams2 = curFeedViewHolder2.getVideoItemParams()) != null && (c1025120cfr2 = videoItemParams2.feedItemFragment) != null && (iPinchViewModelLJIILL2 = LJIILL()) != null) {
            iPinchViewModelLJIILL2.V30(c1025120cfr2, new AObjectS170S0100000_33(this, 261));
        }
        LJJJI(true);
        this.A = false;
        if (this.B) {
            this.B = false;
            if (C217700lw.LIZ) {
                LJIJI(this);
            }
        }
        if (BottomTabScrollExperiment.LIZ() && C21629519e6.LJJJIL(this.E) && (iBaseListFragmentPanel = this.T) != null && (curFeedViewHolder = iBaseListFragmentPanel.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (iPinchViewModelLJIILL = LJIILL()) != null) {
            iPinchViewModelLJIILL.ta0(c1025120cfr, this.S);
        }
    }

    public final void LJJIIJ(final IBaseListFragmentPanel iBaseListFragmentPanel) {
        VerticalViewPager verticalViewPagerLJFF;
        InterfaceC1659530tB6 feedContext;
        FeedViewPagerContext feedViewPagerContext;
        Integer numValueOf;
        String aid;
        InterfaceC1659530tB6 feedContext2;
        FeedParam feedParamP;
        InterfaceC1659530tB6 feedContext3;
        String canonicalName;
        String eventType;
        Integer numValueOf2;
        String aid2;
        final Fragment fragment;
        C20848816bT c20848816bTLJIIJ;
        Fragment fragment2;
        if (!Intrinsics.areEqual(this.T, iBaseListFragmentPanel)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new panel:");
            if (iBaseListFragmentPanel != null) {
                canonicalName = iBaseListFragmentPanel.getClass().getCanonicalName();
            } else {
                canonicalName = null;
            }
            sb.append(canonicalName);
            sb.append(",new ET:");
            if (iBaseListFragmentPanel != null) {
                eventType = iBaseListFragmentPanel.getEventType();
            } else {
                eventType = null;
            }
            sb.append(eventType);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(",eT: ");
            sb2.append(this.W);
            sb2.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel2 = this.T;
            if (iBaseListFragmentPanel2 != null) {
                numValueOf2 = Integer.valueOf(iBaseListFragmentPanel2.getCurIndex());
            } else {
                numValueOf2 = null;
            }
            sb2.append(numValueOf2);
            sb2.append(",id:");
            Aweme aweme = this.E;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            sb2.append(aid2);
            sb2.append(",pl:");
            sb2.append(this.T);
            sb2.append(",hs:");
            sb2.append(hashCode());
            sb2.append(",tc:");
            sb2.append(this.f11120J);
            sb2.append(",st:");
            sb2.append(this.a.getState());
            sb2.append(",v:");
            sb2.append(this.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
            IBaseListFragmentPanel iBaseListFragmentPanel3 = this.T;
            if (iBaseListFragmentPanel3 != null && (fragment2 = iBaseListFragmentPanel3.getFragment()) != null && fragment2.getActivity() != null) {
                ((QPlayVM) ViewModelProviders.of(fragment2).get(QPlayVM.class)).h.removeObserver(this.T1);
                ((QPlayVM) ViewModelProviders.of(fragment2).get(QPlayVM.class)).c.removeObserver(this.V1);
            }
            if (iBaseListFragmentPanel != null && (fragment = iBaseListFragmentPanel.getFragment()) != null && fragment.getActivity() != null) {
                ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).c.observe(fragment, this.V1, true);
                ((QPlayVM) ViewModelProviders.of(fragment).get(QPlayVM.class)).h.observe(fragment, this.T1);
                this.V = (C1657890t8S) ViewModelProviders.of(fragment).get(C1657890t8S.class);
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    ViewModelProviders.of(activity).get(C1656390t62.class);
                    this.U = (C1681290tkC) ViewModelProviders.of(activity).get(C1681290tkC.class);
                }
                C094F c094f = this.z;
                if (c094f != null && (c20848816bTLJIIJ = c094f.LJIIJ()) != null) {
                    c20848816bTLJIIJ.observe(fragment, new C03GP(new ALambdaS917S0100000_33(this, 358)));
                }
                final ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
                if (iCleanModeExecutorLJJIIJ != null) {
                    IBaseListFragmentPanel iBaseListFragmentPanel4 = this.T;
                    if (iBaseListFragmentPanel4 != null) {
                        iCleanModeExecutorLJJIIJ.removeHolderCleanObserver(iBaseListFragmentPanel4.getFragment(), iBaseListFragmentPanel4.getEventType(), this.R);
                    }
                    TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0th6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Fragment fragment3;
                            Fragment fragment4 = fragment;
                            IBaseListFragmentPanel iBaseListFragmentPanel5 = this.T;
                            if (iBaseListFragmentPanel5 != null) {
                                fragment3 = iBaseListFragmentPanel5.getFragment();
                            } else {
                                fragment3 = null;
                            }
                            if (Intrinsics.areEqual(fragment4, fragment3)) {
                                iCleanModeExecutorLJJIIJ.observeHolderClean(fragment, iBaseListFragmentPanel.getEventType(), this.R);
                            }
                        }
                    });
                }
            }
        }
        this.T = iBaseListFragmentPanel;
        C1679780thl c1679780thlLJIJ = LJIJ();
        if (c1679780thlLJIJ != null) {
            if (iBaseListFragmentPanel != null && (feedContext3 = iBaseListFragmentPanel.getFeedContext()) != null) {
                feedParamP = feedContext3.getFeedParamP();
            } else {
                feedParamP = null;
            }
            c1679780thlLJIJ.j = feedParamP;
        }
        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.y;
        if (seekBarThumbPreviewPresenter != null) {
            if (iBaseListFragmentPanel != null) {
                feedContext2 = iBaseListFragmentPanel.getFeedContext();
            } else {
                feedContext2 = null;
            }
            seekBarThumbPreviewPresenter.LJFF = feedContext2;
        }
        if (!this.a.getHasTouchDelegate()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("initTouchDelegate fix");
            sb3.append(",eT: ");
            sb3.append(this.W);
            sb3.append(",ps:");
            IBaseListFragmentPanel iBaseListFragmentPanel5 = this.T;
            if (iBaseListFragmentPanel5 != null) {
                numValueOf = Integer.valueOf(iBaseListFragmentPanel5.getCurIndex());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            sb3.append(",id:");
            Aweme aweme2 = this.E;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            sb3.append(aid);
            sb3.append(",pl:");
            sb3.append(this.T);
            sb3.append(",hs:");
            sb3.append(hashCode());
            sb3.append(",tc:");
            sb3.append(this.f11120J);
            sb3.append(",st:");
            sb3.append(this.a.getState());
            sb3.append(",v:");
            sb3.append(this.a.getVisibility());
            CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb3));
            C1681410tkO c1681410tkO = C1681410tkO.LIZ;
            C1681330tkG c1681330tkG = this.H1;
            c1681410tkO.getClass();
            C1681410tkO.LIZ(c1681330tkG);
        }
        C1681420tkP c1681420tkP = this.L1;
        if (c1681420tkP != null) {
            if (iBaseListFragmentPanel != null && (feedContext = iBaseListFragmentPanel.getFeedContext()) != null && (feedViewPagerContext = feedContext.feedViewPagerContext()) != null) {
                verticalViewPagerLJFF = feedViewPagerContext.LJFF();
            } else {
                verticalViewPagerLJFF = null;
            }
            c1681420tkP.LIZJ = verticalViewPagerLJFF;
        }
    }

    /* JADX WARN: Type inference failed for: r0v74, types: [T, kotlin.Unit] */
    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        Integer numValueOf;
        FragmentActivity fragmentActivity;
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
        C1681970tlI value;
        String aid;
        String authorUid;
        IPinchViewModel iPinchViewModelLJIILL;
        C1679780thl c1679780thlLJIJ;
        C1679780thl c1679780thlLJIJ2;
        IBaseListFragmentPanel iBaseListFragmentPanel;
        Aweme aweme;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        this.a.setTracking(true);
        this.h = false;
        this.a.setEnablePreciselyAdjust(LJI());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.N = jElapsedRealtime;
        long j = this.M;
        long j2 = 0;
        if (j != 0) {
            j2 = jElapsedRealtime - j;
        }
        this.f11121O = j2;
        C1399520mPj c1399520mPj = this.C2;
        if (c1399520mPj != null) {
            c1399520mPj.LJ(this.a.getProgress() / this.a.getMax(), false);
        }
        if (MomentService.INSTANCE.LJJJI().LJI(this.E)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!LJIIL().LJ() && C1693080u3D.LJIIJ(this.E) && (aweme = this.E) != null && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null && lVideoAdChargeInfo.unlockType == 1) {
            LJJI(aweme);
        }
        this.f11120J = true;
        EventBusWrapper.post(new C545980LMr(true, this.E, this.T));
        this.o = PadCommonServiceImpl.LIZJ().LJJII();
        LJIIIIZZ(this.T, true);
        if (!LJIILJJIL() && this.L == 1 && (iBaseListFragmentPanel = this.T) != null) {
            iBaseListFragmentPanel.hideIvPlay();
        }
        if (seekBar != null) {
            int progress = seekBar.getProgress();
            this.f11123Y = progress;
            this.H0 = progress;
        }
        TimonTransmit.android_view_View_removeCallbacks(this.a, this.T2);
        this.a.LJFF(SeekBarState.Action.DRAG);
        TextView textViewLJIILIIL = LJIILIIL();
        if (textViewLJIILIIL != null) {
            textViewLJIILIIL.setText(C792870Uwk.LIZ.LIZLLL(this.H0 / 100.0f, this.I));
        }
        String aid2 = null;
        float f = 0.0f;
        if (!this.K && !LJIILJJIL()) {
            LinearLayout linearLayout = this.b;
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationX(0.0f);
            linearLayout.setTranslationY(C23573095k.LIZIZ(12));
            linearLayout.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorTranslationY = linearLayout.animate().alpha(1.0f).setDuration(200L).setInterpolator(LJIIJJI()).translationY(C23573095k.LIZIZ(0));
            if (viewPropertyAnimatorTranslationY != null) {
                viewPropertyAnimatorTranslationY.start();
            }
            RecyclerView recyclerView = this.f11125t;
            if (recyclerView != null && (c1679780thlLJIJ2 = LJIJ()) != null && c1679780thlLJIJ2.d) {
                recyclerView.setAlpha(0.0f);
                recyclerView.setVisibility(0);
                recyclerView.setTranslationY(C23573095k.LIZIZ(12));
                recyclerView.animate().alpha(1.0f).translationY(0.0f).setDuration(200L).setInterpolator(LJIIJJI()).start();
            }
            RecyclerView recyclerView2 = this.u;
            if (recyclerView2 != null && (c1679780thlLJIJ = LJIJ()) != null && c1679780thlLJIJ.f) {
                recyclerView2.setAlpha(0.0f);
                recyclerView2.setVisibility(0);
                recyclerView2.setTranslationY(C23573095k.LIZIZ(12));
                recyclerView2.animate().alpha(1.0f).translationY(0.0f).setDuration(200L).setInterpolator(LJIIJJI()).start();
            }
            if (LJIIL().LJ() && !SeekBarThumbRequestAb.LIZ()) {
                IPlayerManager iPlayerManager = this.y1;
                if (iPlayerManager != null) {
                    iPlayerManager.LJIJJ();
                }
                if (this.b1 == null) {
                    this.b1 = (LambdaSubscriber) Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0tkS
                        @Override // X.InterfaceC544290LGe
                        public final void LIZ(FlowableEmitter<Float> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            this.LIZ.g1 = emitter;
                        }
                    }, BackpressureStrategy.LATEST).LJJIIJZLJL(PlayerSettingCenter.getObtainThumbBitmapTime(), TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 357), 51));
                }
            }
            View view = this.d;
            if (view != null && ((iPinchViewModelLJIILL = LJIILL()) == null || (true ^ iPinchViewModelLJIILL.Eg1()))) {
                view.setAlpha(0.0f);
                view.setVisibility(0);
                view.setTranslationY(C23573095k.LIZIZ(12));
                view.animate().alpha(0.8f).translationY(0.0f).setDuration(200L).setInterpolator(LJIIJJI()).start();
            }
            ViewGroup viewGroup = this.e;
            if (viewGroup != null && LJI()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.W);
                Aweme aweme2 = this.E;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                Aweme aweme3 = this.E;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("progress_slide_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1", "com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "0");
                viewGroup.setVisibility(0);
                viewGroup.setTranslationY(0.0f);
                View view2 = this.f;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText("上滑可精准调节进度");
                }
            }
        }
        if (LJIILJJIL()) {
            LinearLayout linearLayout2 = this.b;
            linearLayout2.setAlpha(0.0f);
            linearLayout2.setTranslationX(0.0f);
            linearLayout2.setTranslationY(C23573095k.LIZIZ(12));
            linearLayout2.setVisibility(0);
            ViewPropertyAnimator viewPropertyAnimatorTranslationY2 = linearLayout2.animate().alpha(1.0f).setDuration(200L).setInterpolator(LJIIJJI()).translationY(C23573095k.LIZIZ(0));
            if (viewPropertyAnimatorTranslationY2 != null) {
                viewPropertyAnimatorTranslationY2.start();
            }
        }
        C1681420tkP c1681420tkP = this.L1;
        if (c1681420tkP != null) {
            c1681420tkP.LIZIZ = false;
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJIIJJI() && !iPadMultiScreenDelegate.LJJIFFI()) {
            Activity activityLJIIIZ = LJIIIZ(this.a.getContext());
            if ((activityLJIIIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLJIIIZ) != null && iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity) && (mutableLiveDataLJJIII = iPadMultiScreenDelegate.LJJIII(fragmentActivity)) != null && (value = mutableLiveDataLJJIII.getValue()) != null) {
                f = (-value.LIZJ) / 2.0f;
            }
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 != null) {
                linearLayout3.setTranslationX(f);
            }
            RoundImageView roundImageView = this.c;
            if (roundImageView != null) {
                roundImageView.setTranslationX(f);
            }
            FrameLayout frameLayout = this.x;
            if (frameLayout != null) {
                frameLayout.setTranslationX(f);
            }
            ViewGroup viewGroup2 = this.e;
            if (viewGroup2 != null) {
                viewGroup2.setTranslationX(f);
            }
            RecyclerView recyclerView3 = this.f11125t;
            if (recyclerView3 != null) {
                recyclerView3.setTranslationX(f);
            }
            RecyclerView recyclerView4 = this.u;
            if (recyclerView4 != null) {
                recyclerView4.setTranslationX(f);
            }
        }
        StringBuilder sb = new StringBuilder("start tracking touch,eT: ");
        sb.append(this.W);
        sb.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel2 = this.T;
        if (iBaseListFragmentPanel2 != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel2.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",id:");
        Aweme aweme4 = this.E;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        }
        sb.append(aid2);
        sb.append(",pl:");
        sb.append(this.T);
        sb.append(",hs:");
        sb.append(hashCode());
        sb.append(",tc:");
        sb.append(this.f11120J);
        sb.append(",st:");
        sb.append(this.a.getState());
        sb.append(",v:");
        sb.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0323  */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.0tkT] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoSeekBarControlV1(X.C1671620tUb r13) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1.<init>(X.0tUb):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0496 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(com.ss.android.ugc.aweme.feed.model.Aweme r23) {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1.LJJI(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.AbstractC1681660tkn
    public final void LJL(SeekBar seekBar, int i) {
        IBaseListFragmentPanel iBaseListFragmentPanel;
        CustomizedUISeekBar customizedUISeekBar = this.a;
        customizedUISeekBar.setProgress(customizedUISeekBar.getProgress() + i);
        if (this.k) {
            IPlayerManager iPlayerManager = this.y1;
            if (iPlayerManager != null) {
                iPlayerManager.simSeek(this.a.getProgress() / 100.0f);
            }
        } else {
            IPlayerManager iPlayerManager2 = this.y1;
            if (iPlayerManager2 != null) {
                iPlayerManager2.seek(this.a.getProgress() / 100.0f);
            }
        }
        if (this.L == 1 && (iBaseListFragmentPanel = this.T) != null) {
            iBaseListFragmentPanel.handlePlay(iBaseListFragmentPanel.getCurrentAweme());
        }
    }

    public final void LJIIIIZZ(IBaseListFragmentPanel iBaseListFragmentPanel, boolean z) {
        Fragment fragment;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "seekBarDrag");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZJ();
        if (!((Boolean) SeekBarDragHideBottomTabAB.LIZ.getValue()).booleanValue() || !(this.a.getContext() instanceof AnonymousClass1463)) {
            cleanModeCommand.LIZ();
        }
        if (ChapterSeekBarOptExperiment.LIZ()) {
            List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(R.id.dd9));
            Intrinsics.checkNotNullParameter(listMutableListOf, "<set-?>");
            cleanModeCommand.LJIIIIZZ = listMutableListOf;
        }
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        String eventType = null;
        if (iBaseListFragmentPanel != null) {
            fragment = iBaseListFragmentPanel.getFragment();
            eventType = iBaseListFragmentPanel.getEventType();
        } else {
            fragment = null;
        }
        cleanModeService.toggleCleanMode(fragment, eventType, cleanModeCommand);
    }

    public final void LJJII(float f, boolean z) {
        RoundImageView roundImageView = this.c;
        if (roundImageView == null || roundImageView.getLayoutParams() == null) {
            return;
        }
        roundImageView.setPivotX(roundImageView.getLayoutParams().width / 2.0f);
        roundImageView.setPivotY(roundImageView.getLayoutParams().height);
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorScaleY = roundImageView.animate().scaleX(f).scaleY(f);
            viewPropertyAnimatorScaleY.setDuration(200L);
            viewPropertyAnimatorScaleY.setInterpolator((InterpolatorC836940Wld) this.x1.getValue());
            viewPropertyAnimatorScaleY.start();
            Intrinsics.checkNotNull(viewPropertyAnimatorScaleY);
            return;
        }
        roundImageView.setScaleX(f);
        roundImageView.setScaleY(f);
    }

    public final void LJJIIZ(int i, String str) {
        String aid;
        C1679780thl c1679780thlLJIJ;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value;
        C1657890t8S c1657890t8S;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSeekBarVisibility ");
        Aweme aweme = this.E;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("  v=");
        sb.append(i);
        sb.append(", source=");
        sb.append(str);
        StringBuilderCache.release(sb);
        if (i == 0) {
            if (!LJIJJ(null) && (c1657890t8S = this.V) != null) {
                c1657890t8S.Yk1(this.a);
            }
            if (this.H1.b.bottom < this.a.getTop()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("expanded_bound:");
                sb2.append(this.H1.b);
                sb2.append(",seek_bar_bound:");
                sb2.append(this.a.getTop());
                sb2.append('-');
                sb2.append(this.a.getBottom());
                CrashlyticsWrapper.log(4, "VideoSeekBarControlV1", StringBuilderCache.release(sb2));
            }
        }
        this.a.LJIILIIL(i, str);
        C1679780thl c1679780thlLJIJ2 = LJIJ();
        if ((c1679780thlLJIJ2 != null && (mutableLiveData2 = c1679780thlLJIJ2.u) != null && (value = mutableLiveData2.getValue()) != null && value.intValue() == i) || (c1679780thlLJIJ = LJIJ()) == null || (mutableLiveData = c1679780thlLJIJ.u) == null) {
            return;
        }
        mutableLiveData.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme r10, java.lang.String r11) {
        /*
            r9 = this;
            kotlin.Pair r5 = X.C1693360u3f.LJ(r10, r11)
            java.lang.Object r0 = r5.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r4 = 1
            r8 = 0
            r7 = 0
            if (r0 <= 0) goto La2
            java.lang.Object r0 = r5.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto La2
            java.lang.Object r0 = r5.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            long r2 = r0.longValue()
            com.ss.aweme.paas.CallScope r6 = new com.ss.aweme.paas.CallScope
            r6.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r6.getHasMatched()
            if (r0 != 0) goto L5a
            com.ss.aweme.paas.CallResult r5 = r6.getCallResult()
            java.lang.String r1 = X.C1693360u3f.LJ
            X.C1693360u3f.LJ = r8
            if (r1 == 0) goto La0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.E
            if (r0 == 0) goto L4e
            java.lang.String r8 = r0.getAid()
        L4e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r0 == 0) goto La0
        L54:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r5.value = r0
        L5a:
            com.ss.aweme.paas.CallResult r0 = r6.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r1 = r9.a
            X.0tkL r0 = new X.0tkL
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L72:
            boolean r0 = r9.P2
            if (r0 != 0) goto L9f
            r9.P2 = r4
            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r0 = r9.a
            android.content.Context r3 = r0.getContext()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L9f
            androidx.core.app.ComponentActivity r3 = (androidx.core.app.ComponentActivity) r3
            if (r3 == 0) goto L9f
            X.0thl r0 = r9.LJIJ()
            if (r0 == 0) goto L9f
            androidx.lifecycle.MutableLiveData<X.0mPr> r2 = r0.k
            if (r2 == 0) goto L9f
            kotlin.jvm.internal.ALambdaS917S0100000_33 r1 = new kotlin.jvm.internal.ALambdaS917S0100000_33
            r0 = 359(0x167, float:5.03E-43)
            r1.<init>(r9, r0)
            X.03GP r0 = new X.03GP
            r0.<init>(r1)
            r2.observe(r3, r0)
        L9f:
            return
        La0:
            r7 = 1
            goto L54
        La2:
            com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar r1 = r9.a
            com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState$Action r0 = com.ss.android.ugc.aweme.feed.ui.seekbar.SeekBarState.Action.RENDER_FIRST
            r1.LJFF(r0)
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto Lc1
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.value = r0
        Lc1:
            r2.getCallResult()
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public final void LJJIL(Aweme aweme, String str) {
        if (aweme != null && aweme.isCopyRightLongVideo() && this.v2 != null && !C1692520u2J.LIZIZ.LJ(aweme)) {
            AbstractC1366260lY5 abstractC1366260lY5 = this.v2;
            C1399550mPm c1399550mPm = SeekBarTrackingPlayProgressAb.LIZ;
            if (SeekBarTrackingPlayProgressAb.LIZJ) {
                this.a.getMappers().add(abstractC1366260lY5);
                return;
            } else {
                this.a.setMapper(new VideoSeekBarControlV1$updateMapper$1$1(abstractC1366260lY5));
                return;
            }
        }
        if (this.u2 != null && C0W41.LIZ(aweme) && C1IUN.LIZJ.d(str)) {
            C0YB1 c0yb1 = this.u2;
            if (c0yb1 != null) {
                C1399550mPm c1399550mPm2 = SeekBarTrackingPlayProgressAb.LIZ;
                if (SeekBarTrackingPlayProgressAb.LIZJ) {
                    this.a.getMappers().add(c0yb1);
                    return;
                } else {
                    this.a.setMapper(new VideoSeekBarControlV1$updateMapper$2$1(c0yb1));
                    return;
                }
            }
            return;
        }
        C1366200lXz c1366200lXz = this.p2;
        if (c1366200lXz == null) {
            return;
        }
        C1399550mPm c1399550mPm3 = SeekBarTrackingPlayProgressAb.LIZ;
        if (SeekBarTrackingPlayProgressAb.LIZJ) {
            this.a.getMappers().add(c1366200lXz);
        } else {
            this.a.setMapper(new VideoSeekBarControlV1$updateMapper$3$1(c1366200lXz));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v303, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1681660tkn
    public void LIZJ(SeekBar seekBar, boolean z) throws JSONException {
        boolean z2;
        Object objValueOf;
        IBaseListFragmentPanel iBaseListFragmentPanel;
        String aid;
        int iAreEqual;
        C1025120cfr c1025120cfr;
        QLiveData<Integer> qLiveData;
        String simpleName;
        int iIntValue;
        Integer num;
        int iIntValue2;
        Integer num2;
        FeedItemFragmentVM feedItemFragmentVM;
        IFeedViewHolder curFeedViewHolder;
        VideoItemParams videoItemParams;
        String str;
        int i;
        int i2;
        Integer numValueOf;
        String str2;
        String aid2;
        Object objValueOf2;
        int iIntValue3;
        Object obj;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        CharSequence charSequence;
        String seriesId;
        String mixId;
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, String> mapLJII;
        String str8;
        Long lValueOf;
        IFeedViewHolder curFeedViewHolder2;
        FeedItemFragmentVM feedVM;
        QLiveData<Boolean> qLiveData2;
        String mixId2;
        String seriesId2;
        IFeedViewHolder curFeedViewHolder3;
        FeedItemFragmentVM feedVM2;
        QLiveData<Boolean> qLiveData3;
        String str9;
        List<ChapterBarColorInfo> list;
        List<ChapterInfo> moreChapterList;
        Integer num3;
        List<ChapterInfo> moreChapterList2;
        C1366200lXz c1366200lXz;
        int i3;
        Aweme aweme;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct;
        Integer chapterListRepack;
        C20848816bT c20848816bTLJFF;
        C20848816bT c20848816bTLJIIJ;
        this.a.setTracking(false);
        if (MomentService.INSTANCE.LJJJI().LJI(this.E)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Integer numValueOf2 = Integer.valueOf(this.a.getMax());
        if (numValueOf2.intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        String aid3 = null;
        if (z2 && numValueOf2 != null) {
            int iIntValue4 = numValueOf2.intValue();
            this.a.setLastProgress((r3.getProgress() / iIntValue4) * 100);
        }
        this.M = SystemClock.elapsedRealtime();
        this.f11120J = false;
        this.Z = true;
        if (!this.K) {
            TimonTransmit.android_view_View_postDelayed(this.a, this.T2, 2000L);
        }
        this.a.LJFF(SeekBarState.Action.RELEASE);
        this.C = true;
        this.D = true;
        if (seekBar != null) {
            int iIntValue5 = Integer.valueOf(seekBar.getProgress()).intValue();
            if (z) {
                if (this.y1 != null) {
                    this.a.setProgress((r3.getCurrentPosition() / r3.getDuration()) * 100.0f);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("seek return by cancel");
                sb.append(",eT: ");
                sb.append(this.W);
                CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb));
            } else {
                ICastService companion = ICastService.LIZ.getInstance();
                Aweme aweme3 = this.E;
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                if (companion.LJIIL(aid)) {
                    C094F c094f = this.z;
                    if (c094f != null && (c20848816bTLJIIJ = c094f.LJIIJ()) != null) {
                        c20848816bTLJIIJ.setValue(Float.valueOf(iIntValue5 / 100.0f));
                    }
                    C094F c094f2 = this.z;
                    if (c094f2 != null && (c20848816bTLJFF = c094f2.LJFF()) != null) {
                        c20848816bTLJFF.setValue(new C2049607tj(1, 6));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("seek return by cast");
                    sb2.append(",eT: ");
                    sb2.append(this.W);
                    CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
                } else {
                    C1399540mPl c1399540mPl = this.G2;
                    if (c1399540mPl != null) {
                        iAreEqual = Intrinsics.areEqual(c1399540mPl.LJI, Boolean.TRUE);
                    } else {
                        iAreEqual = 0;
                    }
                    if (iAreEqual != 0) {
                        if (this.y1 != null) {
                            this.a.setProgress((r5.getCurrentPosition() / r5.getDuration()) * 100.0f);
                        }
                    } else {
                        float f = iIntValue5;
                        IBaseListFragmentPanel iBaseListFragmentPanel2 = this.T;
                        if (iBaseListFragmentPanel2 != null && (curFeedViewHolder = iBaseListFragmentPanel2.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
                            c1025120cfr = videoItemParams.feedItemFragment;
                        } else {
                            c1025120cfr = null;
                        }
                        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
                        if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null) {
                            qLiveData = feedItemFragmentVM.R5;
                        } else {
                            qLiveData = null;
                        }
                        int iLJIL = C1693260u3V.LIZIZ.LJIL(this.E, seekBar, this.W, qLiveData);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("seek, player: ");
                        IPlayerManager iPlayerManager = this.y1;
                        if (iPlayerManager != null) {
                            simpleName = iPlayerManager.getClass().getSimpleName();
                        } else {
                            simpleName = null;
                        }
                        sb3.append(simpleName);
                        String strRelease = StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append(",eT: ");
                        sb4.append(this.W);
                        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb4));
                        if (iLJIL > -1) {
                            if (!this.K) {
                                if (this.k) {
                                    IPlayerManager iPlayerManager2 = this.y1;
                                    if (iPlayerManager2 != null) {
                                        iPlayerManager2.simSeek(iLJIL / 100.0f);
                                    }
                                } else {
                                    IPlayerManager iPlayerManager3 = this.y1;
                                    if (iPlayerManager3 != null) {
                                        iPlayerManager3.seek(iLJIL / 100.0f);
                                    }
                                }
                            }
                            Aweme aweme4 = this.E;
                            String str10 = this.W;
                            float f2 = iLJIL / 10000.0f;
                            if (aweme4 != null && (num2 = aweme4.duration) != null) {
                                iIntValue2 = num2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            C1693360u3f.LJIIJ(str10, aweme4, null, (long) (f2 * iIntValue2));
                        } else {
                            float f3 = f / 100.0f;
                            if (!this.K) {
                                ChapterService.Companion companion2 = ChapterService.Companion;
                                if (!companion2.get().LJIIJ(f3 / 100.0f)) {
                                    companion2.get().LIZJ("drag_bar");
                                }
                                if (this.k) {
                                    IPlayerManager iPlayerManager4 = this.y1;
                                    if (iPlayerManager4 != null) {
                                        iPlayerManager4.simSeek(f3);
                                    }
                                } else {
                                    IPlayerManager iPlayerManager5 = this.y1;
                                    if (iPlayerManager5 != null) {
                                        iPlayerManager5.seek(f3);
                                    }
                                }
                            }
                            Aweme aweme5 = this.E;
                            String str11 = this.W;
                            float f4 = f / 10000.0f;
                            if (aweme5 != null && (num = aweme5.duration) != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            C1693360u3f.LJIIJ(str11, aweme5, null, (long) (f4 * iIntValue));
                        }
                    }
                    double d = iIntValue5;
                    EventBusWrapper.post(new C1028270ckw(d / 100.0f, this.E));
                    if (this.f11123Y < iIntValue5) {
                        str = "front";
                    } else {
                        str = "back";
                    }
                    if (this.L == 1) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (this.h) {
                        i2 = 2;
                    } else if (LJIIL().LJ()) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    Aweme aweme6 = this.E;
                    if (aweme6 != null && (moreChapterList2 = aweme6.getMoreChapterList()) != null && !moreChapterList2.isEmpty() && (c1366200lXz = this.p2) != null) {
                        int progress = c1366200lXz.LIZ.getProgress();
                        if (progress < 0 || progress > c1366200lXz.LIZ.getMax() || (c1366200lXz.LJ && progress == 0)) {
                            i3 = -1;
                            aweme = this.E;
                            if (((aweme == null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (chapterListRepack = searchExtraStruct.getChapterListRepack()) != null && chapterListRepack.intValue() == 1) || (ChapterListFilterExperiment.LIZ() && (aweme2 = this.E) != null && aweme2.removedIntroduction)) && i3 != -1) {
                                i3++;
                            }
                            numValueOf = Integer.valueOf(i3);
                        } else {
                            Iterator<C1366210lY0> it = c1366200lXz.LJFF.iterator();
                            i3 = 0;
                            while (it.hasNext()) {
                                C1366210lY0 next = it.next();
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1366210lY0 c1366210lY0 = next;
                                if (!c1366200lXz.LJ || progress != c1366210lY0.LIZJ) {
                                    if (progress == c1366210lY0.LIZJ) {
                                        i3 = i4;
                                        break;
                                    } else if (progress < c1366210lY0.LIZLLL) {
                                        break;
                                    } else {
                                        i3 = i4;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i3 = -1;
                            aweme = this.E;
                            if (aweme == null) {
                                i3++;
                                numValueOf = Integer.valueOf(i3);
                            } else {
                                i3++;
                                numValueOf = Integer.valueOf(i3);
                            }
                        }
                    } else {
                        numValueOf = null;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.W);
                    eventMapBuilderNewBuilder.appendParam("enter_method", LiveAudienceAvatarConfig.DEFAULT);
                    eventMapBuilderNewBuilder.appendParam("impr_type", C16EO.LJIIJ(this.E));
                    eventMapBuilderNewBuilder.appendParam("action_type", str);
                    eventMapBuilderNewBuilder.appendParam("slide_start_progress", Float.valueOf(this.f11123Y / 100.0f));
                    float f5 = iIntValue5;
                    eventMapBuilderNewBuilder.appendParam("slide_end_progress", Float.valueOf(f5 / 100.0f));
                    eventMapBuilderNewBuilder.appendParam("slide_duration", Float.valueOf(Math.abs(iIntValue5 - this.f11123Y) / 100.0f));
                    eventMapBuilderNewBuilder.appendParam("is_pause", i);
                    if (this.a.F) {
                        str2 = "dragpoint";
                    } else {
                        str2 = "slider";
                    }
                    eventMapBuilderNewBuilder.appendParam("position", str2);
                    eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(this.E));
                    eventMapBuilderNewBuilder.appendParam("page_type", this.f11122X);
                    Aweme aweme7 = this.E;
                    if (aweme7 != null) {
                        aid2 = aweme7.getAid();
                    } else {
                        aid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                    Aweme aweme8 = this.E;
                    String str12 = "";
                    if (aweme8 == null) {
                        objValueOf2 = "";
                    } else {
                        objValueOf2 = Integer.valueOf(aweme8.getAwemeType());
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf2);
                    String str13 = "0";
                    eventMapBuilderNewBuilder.appendParam("is_multi", "0");
                    if (numValueOf == null) {
                        iIntValue3 = -1;
                        obj = numValueOf;
                    } else {
                        int iIntValue6 = numValueOf.intValue();
                        iIntValue3 = -1;
                        obj = numValueOf;
                        if (iIntValue6 == -1) {
                            obj = "";
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("chapter_index", obj);
                    eventMapBuilderNewBuilder.appendParam("is_landscape_status", "0");
                    Aweme aweme9 = this.E;
                    if (aweme9 != null && (num3 = aweme9.duration) != null) {
                        iIntValue3 = num3.intValue() / 1000;
                    }
                    eventMapBuilderNewBuilder.appendParam("item_duration", iIntValue3);
                    eventMapBuilderNewBuilder.appendParam("x_slide_distance", UIUtils.px2dip(UGFileUtilsKt.getContext(), this.a.getAngleDetector().LJI));
                    eventMapBuilderNewBuilder.appendParam("y_slide_distance", UIUtils.px2dip(UGFileUtilsKt.getContext(), -this.a.getAngleDetector().LJII));
                    eventMapBuilderNewBuilder.appendParam("scroll_angle", (int) this.a.getAngleDetector().LJIIIIZZ);
                    eventMapBuilderNewBuilder.appendParam("keyframe_type", i2);
                    eventMapBuilderNewBuilder.appendParam("is_adsorbing", iAreEqual);
                    if (!LJIILJJIL()) {
                        str3 = "";
                    } else {
                        str3 = "key_progress";
                    }
                    eventMapBuilderNewBuilder.appendParam("progress_bar_type", str3);
                    C19UD c19ud = C19UD.LIZ;
                    Aweme aweme10 = this.E;
                    c19ud.getClass();
                    if (!C19UD.LJI(aweme10)) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str4);
                    Aweme aweme11 = this.E;
                    if (aweme11 == null || (moreChapterList = aweme11.getMoreChapterList()) == null || moreChapterList.isEmpty()) {
                        str5 = "0";
                    } else {
                        str5 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_chapter_bar", str5);
                    if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable()) {
                        Aweme aweme12 = this.E;
                        if (aweme12 == null || (list = aweme12.chapterBarColor) == null || list.isEmpty()) {
                            str9 = "0";
                        } else {
                            str9 = ProfileManager.VERSION;
                        }
                        eventMapBuilderNewBuilder.appendParam("is_color_filled", str9);
                    }
                    long j = this.f11121O;
                    if (j != 0) {
                        eventMapBuilderNewBuilder.appendParam("last_slide_interval", j);
                    }
                    IBaseListFragmentPanel iBaseListFragmentPanel3 = this.T;
                    if (iBaseListFragmentPanel3 == null || (curFeedViewHolder3 = iBaseListFragmentPanel3.getCurFeedViewHolder()) == null || (feedVM2 = curFeedViewHolder3.getFeedVM()) == null || (qLiveData3 = feedVM2.s6) == null || !Intrinsics.areEqual(qLiveData3.getValue(), Boolean.TRUE)) {
                        str6 = "0";
                    } else {
                        str6 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_show_chapter_bar", str6);
                    if (!C19UD.LJI(this.E)) {
                        str7 = "0";
                    } else {
                        str7 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_auto_chapter", str7);
                    IPinchViewModel iPinchViewModelLJIILL = LJIILL();
                    if (iPinchViewModelLJIILL != null && iPinchViewModelLJIILL.Eg1()) {
                        eventMapBuilderNewBuilder.appendParam("pinch_zoom", 1);
                    }
                    eventMapBuilderNewBuilder.appendParam("bar_type", "main_seekbar");
                    if (!C0LPM.LIZIZ(this.E) || !FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(this.W, this.E)) {
                        charSequence = "";
                    } else {
                        charSequence = "compilation";
                    }
                    if (!TextUtils.isEmpty(charSequence)) {
                        if (C0LPM.LIZIZ(this.E) && FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled(this.W, this.E)) {
                            str12 = "compilation";
                        }
                        eventMapBuilderNewBuilder.appendParam("content_type", str12);
                    }
                    Aweme aweme13 = this.E;
                    if (aweme13 != null) {
                        seriesId = aweme13.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    if (!TextUtils.isEmpty(seriesId)) {
                        Aweme aweme14 = this.E;
                        if (aweme14 != null) {
                            seriesId2 = aweme14.getSeriesId();
                        } else {
                            seriesId2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId2);
                    }
                    Aweme aweme15 = this.E;
                    if (aweme15 != null) {
                        mixId = aweme15.getMixId();
                    } else {
                        mixId = null;
                    }
                    if (!TextUtils.isEmpty(mixId)) {
                        Aweme aweme16 = this.E;
                        if (aweme16 != null) {
                            mixId2 = aweme16.getMixId();
                        } else {
                            mixId2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId2);
                    }
                    try {
                        String str14 = this.W;
                        if (Intrinsics.areEqual(str14, "compilation_play")) {
                            str14 = "general_search";
                        }
                        JSONObject jSONObject = new JSONObject((String) ((HashMap) C0YR2.LIZLLL(this.E, "click_progress_bar", str14)).get("search_params"));
                        jSONObject.putOpt("enter_from", str14);
                        double d2 = 10000;
                        jSONObject.putOpt("slide_start_time", Double.valueOf(Math.floor(((this.I * 1000) * this.f11123Y) / d2)));
                        jSONObject.putOpt("slide_end_time", Double.valueOf(Math.floor(((this.I * 1000) * d) / d2)));
                        eventMapBuilderNewBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon8.vid86", "gseap", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    eventMapBuilderNewBuilder.appendParam("from_moment", (this.f11123Y * this.I) / 10);
                    eventMapBuilderNewBuilder.appendParam("to_moment", (this.I * iIntValue5) / 10);
                    eventMapBuilderNewBuilder.appendParam("touch_type", this.a.getTouchType());
                    eventMapBuilderNewBuilder.appendParam("is_pause_mode", "0");
                    IBaseListFragmentPanel iBaseListFragmentPanel4 = this.T;
                    if (iBaseListFragmentPanel4 != null && (curFeedViewHolder2 = iBaseListFragmentPanel4.getCurFeedViewHolder()) != null && (feedVM = curFeedViewHolder2.getFeedVM()) != null && (qLiveData2 = feedVM.s6) != null && Intrinsics.areEqual(qLiveData2.getValue(), Boolean.TRUE)) {
                        str13 = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("chapter_showtype", str13);
                    Aweme aweme17 = this.E;
                    if (aweme17 != null && MusicCardExtKt.LIZIZ(aweme17)) {
                        MusicCardInfo musicCardInfo = aweme17.musicCardInfo;
                        if (musicCardInfo != null) {
                            str8 = musicCardInfo.songId;
                        } else {
                            str8 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("meta_song_id", str8);
                        Music music = aweme17.getMusic();
                        if (music != null) {
                            lValueOf = Long.valueOf(music.getId());
                        } else {
                            lValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
                    }
                    IPadCommonService iPadCommonServiceLIZJ = PadCommonServiceImpl.LIZJ();
                    if (iPadCommonServiceLIZJ != null && iPadCommonServiceLIZJ.isPad()) {
                        eventMapBuilderNewBuilder.appendParam("hotzone_dismiss", this.o);
                    }
                    Aweme aweme18 = this.E;
                    if (aweme18 != null && aweme18.isCopyRightLongVideo() && (mapLJII = C1697090u9g.LJII(this.W, "click_progress_bar", null, this.E, null, Boolean.FALSE)) != null) {
                        eventMapBuilderNewBuilder.appendParam(mapLJII);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_progress_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1", "com.ss.android.ugc.aweme.longvideonew.VideoSeekBarControlV1", "mobClickProgressBar", "(IZ)V", "0");
                    Aweme aweme19 = this.E;
                    if (aweme19 != null && AwemeAdRankUtilsKt.LIZ(aweme19) && CommonAdDataBaseUtils.LJI(this.E)) {
                        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                        Aweme aweme20 = this.E;
                        if (aweme20 != null) {
                            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme20);
                        } else {
                            awemeRawAdLIZIZ = null;
                        }
                        aid3 = null;
                        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "progress_drag", null);
                        c19818112ZcLJ.LIZJ(Long.valueOf(this.N - this.P), "drag_time");
                        float f6 = 100;
                        c19818112ZcLJ.LIZJ(Float.valueOf(this.f11123Y / f6), "drag_begin");
                        c19818112ZcLJ.LIZJ(Float.valueOf(f5 / f6), "drag_end");
                        c19818112ZcLJ.LJIIIZ();
                    } else {
                        aid3 = null;
                    }
                }
            }
        }
        if (!this.K && !LJIILJJIL() && this.L == 1 && (iBaseListFragmentPanel = this.T) != null) {
            iBaseListFragmentPanel.handlePlay(iBaseListFragmentPanel.getCurrentAweme());
        }
        if (!this.K) {
            this.b.setVisibility(8);
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            final View view = this.d;
            if (view != null && view.getVisibility() == 0) {
                view.animate().alpha(0.0f).setDuration(400L).setInterpolator(LJIIJJI()).withEndAction(new Runnable() { // from class: X.0lBj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setVisibility(8);
                    }
                }).start();
            }
        }
        RecyclerView recyclerView = this.f11125t;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            recyclerView.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2 != null && recyclerView2.getVisibility() == 0) {
            recyclerView2.setVisibility(8);
        }
        RoundImageView roundImageView = this.c;
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
        EventBusWrapper.post(new C545980LMr(false, this.E, this.T));
        if (!this.K) {
            LJIIIIZZ(this.T, false);
        }
        LJII();
        StringBuilder sb5 = new StringBuilder("stop tracking,eT: ");
        sb5.append(this.W);
        sb5.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel5 = this.T;
        if (iBaseListFragmentPanel5 != null) {
            objValueOf = Integer.valueOf(iBaseListFragmentPanel5.getCurIndex());
        } else {
            objValueOf = aid3;
        }
        sb5.append(objValueOf);
        sb5.append(",id:");
        Aweme aweme21 = this.E;
        if (aweme21 != null) {
            aid3 = aweme21.getAid();
        }
        sb5.append(aid3);
        sb5.append(",pl:");
        sb5.append(this.T);
        sb5.append(",hs:");
        sb5.append(hashCode());
        sb5.append(",tc:");
        sb5.append(this.f11120J);
        sb5.append(",st:");
        sb5.append(this.a.getState());
        sb5.append(",v:");
        sb5.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", sb5.toString());
    }

    public final void LJJJ(int i, Aweme aweme, boolean z) {
        Integer numValueOf;
        String aid;
        boolean z2;
        String aid2;
        String aid3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vp slide status:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",eT: ");
        sb2.append(this.W);
        sb2.append(",ps:");
        IBaseListFragmentPanel iBaseListFragmentPanel = this.T;
        String aid4 = null;
        if (iBaseListFragmentPanel != null) {
            numValueOf = Integer.valueOf(iBaseListFragmentPanel.getCurIndex());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(",id:");
        Aweme aweme2 = this.E;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb2.append(aid);
        sb2.append(",pl:");
        sb2.append(this.T);
        sb2.append(",hs:");
        sb2.append(hashCode());
        sb2.append(",tc:");
        sb2.append(this.f11120J);
        sb2.append(",st:");
        sb2.append(this.a.getState());
        sb2.append(",v:");
        sb2.append(this.a.getVisibility());
        CrashlyticsWrapper.log(4, "SeekBarMonitor", StringBuilderCache.release(sb2));
        if (i != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g2 = z2;
        if (!z2) {
            LJJIZ();
        }
        if (this.f11120J) {
            return;
        }
        if (this.Q) {
            if (SeekBarCleanModeStateResetExp.LIZ()) {
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                Aweme aweme3 = this.E;
                if (aweme3 != null) {
                    aid4 = aweme3.getAid();
                }
                if (!Intrinsics.areEqual(aid3, aid4) && i == 2) {
                    this.a.setProgress(0.0f);
                    this.a.setCachedProgress(Float.valueOf(0.0f));
                    return;
                }
                return;
            }
            return;
        }
        if (!z) {
            LJJIIZ(4, "page change not support");
            return;
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        Aweme aweme4 = this.E;
        if (aweme4 != null) {
            aid4 = aweme4.getAid();
        }
        if (!Intrinsics.areEqual(aid2, aid4) && i == 2) {
            this.a.setProgress(0.0f);
            this.a.setCachedProgress(Float.valueOf(0.0f));
        }
        Pair<Boolean, Boolean> pairLJJJIL = LJJJIL();
        Pair<Boolean, Boolean> pairLJIL = LJIL();
        if ((pairLJIL != null && !pairLJIL.getFirst().booleanValue()) || i != 0 || !pairLJJJIL.getFirst().booleanValue()) {
            LJJIIZ(4, "page change incorrect");
            return;
        }
        LJJIIZ(0, "page change correct");
        if (!this.B) {
            return;
        }
        this.B = false;
        if (!C217700lw.LIZ) {
            return;
        }
        LJIJI(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        IBaseListFragmentPanel iBaseListFragmentPanel;
        InterfaceC1659530tB6 feedContext;
        FeedPlayerContext feedPlayerContext;
        final C20081113aw c20081113awLJIIL;
        String aid;
        String authorUid;
        Integer numValueOf;
        QArchLiveData<Float> qArchLiveData;
        float f = i / 100.0f;
        float f2 = f * 100.0f;
        if (this.f11120J) {
            if (LJFF()) {
                return;
            }
            Integer numValueOf2 = null;
            if (LJIILJJIL()) {
                C1679780thl c1679780thlLJIJ = LJIJ();
                if (c1679780thlLJIJ != null && (qArchLiveData = c1679780thlLJIJ.f3634m) != null) {
                    qArchLiveData.setValue(Float.valueOf(f2));
                }
            } else if (this.K) {
                SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = this.y;
                if (seekBarThumbPreviewPresenter != null) {
                    seekBarThumbPreviewPresenter.LJII(f2, true);
                }
            } else if (SeekBarThumbRequestAb.LIZ()) {
                if (LJIIL().LJ() && (iBaseListFragmentPanel = this.T) != null && (feedContext = iBaseListFragmentPanel.getFeedContext()) != null && (feedPlayerContext = feedContext.feedPlayerContext()) != null && (c20081113awLJIIL = feedPlayerContext.LJIIL()) != null) {
                    final float f3 = f2 / 100.0f;
                    AbstractC1630430sQA<Bitmap> abstractC1630430sQA = this.l;
                    if (abstractC1630430sQA != null) {
                        abstractC1630430sQA.dispose();
                    }
                    DataSource<CloseableReference<CloseableImage>> dataSource = this.f11124m;
                    if (dataSource != null) {
                        dataSource.close();
                    }
                    CloseableReference.closeSafely(this.n);
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    Aweme aweme = this.E;
                    String eventType = this.W;
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                    if (aweme != null && (!Intrinsics.areEqual(C1679340th3.LIZ, aweme.getAid()) || !Intrinsics.areEqual(C1679340th3.LIZIZ, eventType))) {
                        C1679340th3.LIZ = aweme.getAid();
                        C1679340th3.LIZIZ = eventType;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        if (aweme != null) {
                            authorUid = aweme.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                        if (aweme != null) {
                            numValueOf = Integer.valueOf(aweme.getAwemeType());
                        } else {
                            numValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("request_progress_thumbnail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "mobRequestThumbnail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                    }
                    Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0th1
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Bitmap> emitter) {
                            FragmentActivity fragmentActivity;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            VideoSeekBarControlV1 videoSeekBarControlV1 = this.LIZ;
                            float f4 = f3;
                            C20081113aw c20081113aw = c20081113awLJIIL;
                            Context context = videoSeekBarControlV1.a.getContext();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context;
                            } else {
                                fragmentActivity = null;
                            }
                            VideoSeekBarControlV1 videoSeekBarControlV12 = this.LIZ;
                            videoSeekBarControlV1.f11124m = C20207513vK.LIZ(f4, c20081113aw, fragmentActivity, videoSeekBarControlV12.W, videoSeekBarControlV12.E);
                            final VideoSeekBarControlV1 videoSeekBarControlV13 = this.LIZ;
                            DataSource<CloseableReference<CloseableImage>> dataSource2 = videoSeekBarControlV13.f11124m;
                            if (dataSource2 != null) {
                                final long j = jCurrentTimeMillis;
                                dataSource2.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0th2
                                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                                    public final void onNewResultImpl(Bitmap bitmap) {
                                    }

                                    @Override // com.facebook.datasource.BaseDataSubscriber
                                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource3) {
                                        Throwable failureCause;
                                        int statusCode;
                                        Throwable failureCause2;
                                        TTNetExceptionStorage tTNetExceptionStorage;
                                        CronetIOException cronetIOException;
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                                        String str = null;
                                        if (dataSource3 != null) {
                                            failureCause = dataSource3.getFailureCause();
                                        } else {
                                            failureCause = null;
                                        }
                                        if ((failureCause instanceof CronetIOException) && (cronetIOException = (CronetIOException) failureCause) != null) {
                                            statusCode = cronetIOException.getStatusCode();
                                        } else {
                                            statusCode = -1;
                                        }
                                        if (dataSource3 != null) {
                                            failureCause2 = dataSource3.getFailureCause();
                                        } else {
                                            failureCause2 = null;
                                        }
                                        if ((failureCause2 instanceof CronetIOException) && (tTNetExceptionStorage = (TTNetExceptionStorage) failureCause2) != null) {
                                            str = tTNetExceptionStorage.url;
                                        }
                                        VideoSeekBarControlV1 videoSeekBarControlV14 = videoSeekBarControlV13;
                                        C1679340th3.LIZIZ(jCurrentTimeMillis2, videoSeekBarControlV14.E, Integer.valueOf(statusCode), videoSeekBarControlV14.W, str, false);
                                    }

                                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber, com.facebook.datasource.BaseDataSubscriber
                                    public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource3) {
                                        boolean z2;
                                        CloseableImage closeableImage;
                                        CloseableBitmap closeableBitmap;
                                        String aid2;
                                        String authorUid2;
                                        CloseableImage closeableImage2;
                                        if (dataSource3 != null && dataSource3.isFinished()) {
                                            CloseableReference<CloseableImage> result = dataSource3.getResult();
                                            if (result != null && (closeableImage2 = result.get()) != null && closeableImage2.isRequestInternet()) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                                            VideoSeekBarControlV1 videoSeekBarControlV14 = videoSeekBarControlV13;
                                            C1679340th3.LIZIZ(jCurrentTimeMillis2, videoSeekBarControlV14.E, null, videoSeekBarControlV14.W, null, true);
                                            videoSeekBarControlV13.n = dataSource3.getResult();
                                            CloseableReference<CloseableImage> closeableReference = videoSeekBarControlV13.n;
                                            Integer numValueOf3 = null;
                                            if (closeableReference != null) {
                                                closeableImage = closeableReference.get();
                                            } else {
                                                closeableImage = null;
                                            }
                                            if ((closeableImage instanceof CloseableBitmap) && (closeableBitmap = (CloseableBitmap) closeableImage) != null) {
                                                Bitmap underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                                                boolean z3 = !z2;
                                                if (underlyingBitmap != null) {
                                                    emitter.onNext(underlyingBitmap);
                                                    if (!z3) {
                                                        VideoSeekBarControlV1 videoSeekBarControlV15 = videoSeekBarControlV13;
                                                        Aweme aweme2 = videoSeekBarControlV15.E;
                                                        String eventType2 = videoSeekBarControlV15.W;
                                                        Intrinsics.checkNotNullParameter(eventType2, "eventType");
                                                        if (aweme2 != null) {
                                                            if (!Intrinsics.areEqual(C1679340th3.LJ, aweme2.getAid()) || !Intrinsics.areEqual(C1679340th3.LJFF, eventType2)) {
                                                                C1679340th3.LJ = aweme2.getAid();
                                                                C1679340th3.LJFF = eventType2;
                                                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                                                eventMapBuilderNewBuilder2.appendParam("enter_from", eventType2);
                                                                if (aweme2 != null) {
                                                                    aid2 = aweme2.getAid();
                                                                } else {
                                                                    aid2 = null;
                                                                }
                                                                eventMapBuilderNewBuilder2.appendParam("group_id", aid2);
                                                                if (aweme2 != null) {
                                                                    authorUid2 = aweme2.getAuthorUid();
                                                                } else {
                                                                    authorUid2 = null;
                                                                }
                                                                eventMapBuilderNewBuilder2.appendParam("author_id", authorUid2);
                                                                if (aweme2 != null) {
                                                                    numValueOf3 = Integer.valueOf(aweme2.getAwemeType());
                                                                }
                                                                eventMapBuilderNewBuilder2.appendParam("aweme_type", numValueOf3);
                                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_progress_thumbnail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "mobShowThumbnail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                            }
                                            emitter.onComplete();
                                        }
                                    }
                                }, CallerThreadExecutor.getInstance());
                            }
                        }
                    }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.computation());
                    AbstractC1630430sQA<Bitmap> abstractC1630430sQA2 = new AbstractC1630430sQA<Bitmap>() { // from class: X.0tkK
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(Object obj) {
                            VideoSeekBarControlV1 videoSeekBarControlV1;
                            RoundImageView roundImageView;
                            Bitmap t2 = (Bitmap) obj;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            VideoSeekBarControlV1 videoSeekBarControlV12 = this.b;
                            if (!videoSeekBarControlV12.K && !videoSeekBarControlV12.LJIILJJIL()) {
                                RoundImageView roundImageView2 = this.b.c;
                                if (roundImageView2 != null) {
                                    roundImageView2.setImageBitmap(t2);
                                }
                                if (ChapterSeekBarOptExperiment.LIZJ()) {
                                    RoundImageView roundImageView3 = this.b.c;
                                    if (roundImageView3 != null) {
                                        roundImageView3.setProgress(r0.H0 / 100.0f);
                                    }
                                    RoundImageView roundImageView4 = this.b.c;
                                    if (roundImageView4 != null) {
                                        roundImageView4.setUseThumbSeekBar(true);
                                    }
                                }
                                VideoSeekBarControlV1 videoSeekBarControlV13 = this.b;
                                if (videoSeekBarControlV13.f11120J && videoSeekBarControlV13.LJIIL().LJ()) {
                                    RoundImageView roundImageView5 = this.b.c;
                                    if ((roundImageView5 != null && roundImageView5.getVisibility() == 0) || (roundImageView = (videoSeekBarControlV1 = this.b).c) == null) {
                                        return;
                                    }
                                    roundImageView.setAlpha(0.0f);
                                    roundImageView.setVisibility(0);
                                    roundImageView.setTranslationY(C23573095k.LIZIZ(12));
                                    roundImageView.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setInterpolator(videoSeekBarControlV1.LJIIJJI()).start();
                                }
                            }
                        }
                    };
                    observableSubscribeOn.subscribeWith(abstractC1630430sQA2);
                    this.l = abstractC1630430sQA2;
                }
            } else {
                FlowableEmitter<Float> flowableEmitter = this.g1;
                if (flowableEmitter != null) {
                    flowableEmitter.onNext(Float.valueOf(f2 / 10000.0f));
                }
            }
            TextView textViewLJIILIIL = LJIILIIL();
            if (textViewLJIILIIL != null) {
                textViewLJIILIIL.setText(C792870Uwk.LIZ.LIZLLL(f, this.I));
            }
            this.H0 = (int) f2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressChanged progress: ");
            if (seekBar != null) {
                numValueOf2 = Integer.valueOf(seekBar.getProgress());
            }
            sb.append(numValueOf2);
            StringBuilderCache.release(sb);
            return;
        }
        if (this.K) {
            TextView textViewLJIILIIL2 = LJIILIIL();
            if (textViewLJIILIIL2 != null) {
                textViewLJIILIIL2.setText(C792870Uwk.LIZ.LIZLLL(f, this.I));
            }
            this.H0 = (int) f2;
        }
    }

    public static boolean LJJIJIIJI(VideoSeekBarControlV1 videoSeekBarControlV1, String text, long j, InterfaceC1036180cxh interfaceC1036180cxh, DuxPopover.OnBubbleDismissListener onBubbleDismissListener, int i) {
        DuxPopover duxPopoverBuild;
        DuxPopoverLayout duxPopoverLayoutLJIIJJI;
        int iLIZLLL;
        int iLIZLLL2;
        Fragment fragment;
        FragmentActivity activity;
        DuxPopover.OnBubbleDismissListener onBubbleDismissListener2 = onBubbleDismissListener;
        InterfaceC1036180cxh interfaceC1036180cxh2 = interfaceC1036180cxh;
        DuxPopoverLayout duxPopoverLayoutLJIIJJI2 = null;
        if ((i & 8) != 0) {
            interfaceC1036180cxh2 = null;
        }
        if ((i & 16) != 0) {
            onBubbleDismissListener2 = null;
        }
        videoSeekBarControlV1.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        if (videoSeekBarControlV1.a.getVisibility() != 0 || videoSeekBarControlV1.a.getAlpha() == 0.0f) {
            return false;
        }
        IBaseListFragmentPanel iBaseListFragmentPanel = videoSeekBarControlV1.T;
        if (iBaseListFragmentPanel != null && (fragment = iBaseListFragmentPanel.getFragment()) != null && (activity = fragment.getActivity()) != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setBubbleText(text);
            builder.setAutoDismissDelayMillis(j);
            builder.showAsDropDown(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.__res_0x7f0601d2));
            builder.LJJIJIIJI = C23573095k.LIZIZ(8);
            builder.setTextSize(13.0f);
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(UGFileUtilsKt.getContext().getResources(), R.color.ConstTextInverse);
            if (interfaceC1036180cxh2 != null) {
                builder.LJIJJLI = interfaceC1036180cxh2;
            }
            if (onBubbleDismissListener2 != null) {
                builder.setOnDismissListener(onBubbleDismissListener2);
            }
            duxPopoverBuild = builder.build();
        } else {
            duxPopoverBuild = null;
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        if (duxPopoverBuild != null) {
            duxPopoverLayoutLJIIJJI = duxPopoverBuild.LJIIJJI();
        } else {
            duxPopoverLayoutLJIIJJI = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxPopoverLayoutLJIIJJI, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat.setDuration(90L);
        if (duxPopoverBuild != null) {
            duxPopoverLayoutLJIIJJI2 = duxPopoverBuild.LJIIJJI();
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxPopoverLayoutLJIIJJI2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat2.setDuration(90L);
        if (duxPopoverBuild != null) {
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            duxPopoverBuild.LJJJ = objectAnimatorOfFloat;
            duxPopoverBuild.LJJJI = objectAnimatorOfFloat2;
        }
        int paddingLeft = videoSeekBarControlV1.a.getThumb().getBounds().left + videoSeekBarControlV1.a.getPaddingLeft();
        if (duxPopoverBuild != null) {
            iLIZLLL = duxPopoverBuild.getBubbledWidth();
            iLIZLLL2 = duxPopoverBuild.getMeasuredWidth();
        } else {
            iLIZLLL = C23573095k.LIZLLL(114);
            iLIZLLL2 = C23573095k.LIZLLL(134);
        }
        int screenWidth = ScreenUtils.getScreenWidth(UGFileUtilsKt.getContext());
        int measuredWidth = videoSeekBarControlV1.a.getMeasuredWidth();
        float f = paddingLeft;
        float f2 = f - (iLIZLLL2 / 2.0f);
        int i2 = screenWidth - iLIZLLL2;
        if (f2 >= 0.0f && f2 <= i2) {
            if (duxPopoverBuild != null) {
                duxPopoverBuild.show(videoSeekBarControlV1.a, 48, true, 0.0f, (int) (f - (measuredWidth / 2.0f)), 0);
            }
        } else if (f2 < 0.0f) {
            float f3 = (iLIZLLL / 2.0f) - (-f2);
            if (duxPopoverBuild != null) {
                duxPopoverBuild.show(videoSeekBarControlV1.a, 48, false, f3, 0, 0);
            }
        } else {
            float f4 = (iLIZLLL / 2.0f) + (f2 - i2);
            if (duxPopoverBuild != null) {
                duxPopoverBuild.show(videoSeekBarControlV1.a, 48, false, f4, i2, 0);
            }
        }
        videoSeekBarControlV1.i = duxPopoverBuild;
        return true;
    }
}
