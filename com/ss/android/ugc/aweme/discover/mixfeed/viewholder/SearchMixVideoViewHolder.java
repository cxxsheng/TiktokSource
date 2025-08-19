package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.C085A;
import X.C098S;
import X.C09CR;
import X.C0G0D;
import X.C0Y1E;
import X.C0Y1L;
import X.C0Y1R;
import X.C0Y1T;
import X.C0Y1Z;
import X.C0Y4Z;
import X.C0Y9S;
import X.C0YHO;
import X.C0YHP;
import X.C0YR2;
import X.C0YT9;
import X.C0YWY;
import X.C1163630gHG;
import X.C1181120gjT;
import X.C1184410gom;
import X.C1192970h2a;
import X.C1213540hZl;
import X.C14HI;
import X.C1660070tBy;
import X.C1675830tbO;
import X.C1693360u3f;
import X.C16DV;
import X.C1IUN;
import X.C21629519e6;
import X.C227400nV;
import X.C2380391I0c;
import X.C405220Fnx;
import X.C468020IGv;
import X.C792870Uwk;
import X.C8398039t;
import X.C850710XIs;
import X.C859920Xhb;
import X.C859990Xhi;
import X.C860070Xhq;
import X.C860160Xhz;
import X.C860170Xi0;
import X.C860200Xi3;
import X.C860210Xi4;
import X.C860260Xi9;
import X.C860300XiD;
import X.C860320XiF;
import X.C860360XiJ;
import X.C860710Xis;
import X.C860970XjI;
import X.C860980XjJ;
import X.C861260Xjl;
import X.C861320Xjr;
import X.C861330Xjs;
import X.C861580XkH;
import X.C861680XkR;
import X.C862480Xlj;
import X.C862750XmA;
import X.C863290Xn2;
import X.C864690XpI;
import X.C864950Xpi;
import X.C865210Xq8;
import X.C865370XqO;
import X.C865590Xqk;
import X.C865740Xqz;
import X.C865800Xr5;
import X.C866530XsG;
import X.C869560Xx9;
import X.C870700Xyz;
import X.C870840XzD;
import X.C871780Y1t;
import X.C871860Y2b;
import X.C871920Y2h;
import X.C871930Y2i;
import X.C874000YAh;
import X.C876050YIe;
import X.C877410YNk;
import X.C884030YfO;
import X.C894790Ywk;
import X.C899050Z8q;
import X.C921650Zyy;
import X.C950850ak4;
import X.InterfaceC1992507kW;
import X.InterfaceC859950Xhe;
import X.InterfaceC860180Xi1;
import X.InterfaceC860190Xi2;
import X.InterfaceC860220Xi5;
import X.InterfaceC868510XvS;
import X.InterfaceC871420Y0j;
import X.InterfaceC872300Y3t;
import X.InterfaceC872350Y3y;
import X.InterfaceC872790Y5q;
import X.InterfaceC887500Ykz;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS58S0100000_21;
import Y.ACallableS0S5400000_21;
import Y.ACallableS116S0200000_21;
import Y.ACallableS19S0301000_21;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Message;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Strings;
import com.google.gson.GsonKt;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesVideoPlayFinishFix;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchWeakAnchorComponentModule;
import com.ss.android.ugc.aweme.base.module.hangarea.poi.PoiWordsPresenter;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.vm.SearchDescAreaClick;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.chapter.SearchChapterView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumJumpStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumOuterSilence;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayConfig;
import com.ss.android.ugc.aweme.discover.absettings.SearchCardDelayExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixLightModeUiUpdateExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixVideoCardUiStyleExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchVideoAutoPlayFixExperiment;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.module.SearchNormalAnchorUIModule;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.component.AbstractFeedTagLayout;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.discover.widget.EdgeOverScrollEventDispatchView;
import com.ss.android.ugc.aweme.discover.widget.LongPressLayoutForSlidesPhotos;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBar;
import com.ss.android.ugc.aweme.discover.widget.SearchProgressBarItem;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.live.vs.RoomData;
import com.ss.android.ugc.aweme.feed.model.search.CardBtm;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.PoiWords;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchLifeStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchShopStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.d;
import com.ss.android.ugc.aweme.flowfeed.utils.m;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.flowfeed.utils.r;
import com.ss.android.ugc.aweme.flowfeed.vh.quick.FeedBottomVideoGroupModuleForSearch;
import com.ss.android.ugc.aweme.follow.statistics.IFollowStatisticsService;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDoubleTapIntervalExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMixSlidePerfOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPhotoAlbumDisableAutoPlayAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoBusinessDataPlayOptExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterAllDataExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoPlayWayWithAutoAfterPatchExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractAutoOpenPanelExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSummaryAutoOpenPanelAB;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayMobEvent;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchMixVideoViewHolder extends SearchMixCommonVideoViewHolder implements InterfaceC887500Ykz, C0YHP {
    public static final /* synthetic */ int f7 = 0;
    public boolean A6;
    public ViewGroup B6;
    public ViewGroup C6;
    public PoiWordsPresenter D6;
    public SearchChapterView E6;
    public TextView F6;
    public AObjectS159S0100000_21 G6;
    public int H6;
    public int I6;
    public int J6;
    public final FollowFeedLayout K5;
    public boolean K6;
    public final SearchRecomWordModel L5;
    public boolean L6;
    public final Lazy M5;
    public boolean M6;
    public final Lazy N5;
    public DmtToast N6;
    public Fragment O5;
    public boolean O6;
    public final Lazy P5;
    public boolean P6;
    public SearchLynxViewHolder Q5;
    public TextView Q6;
    public SearchLynxViewHolder R5;
    public QUIManager R6;
    public AbstractFeedTagLayout S5;
    public QUIManager S6;
    public SearchLynxViewHolder T5;
    public final Lazy T6;
    public final Lazy U5;
    public final Lazy U6;
    public C865800Xr5 V5;
    public final Lazy V6;
    public C865740Xqz W5;
    public C861330Xjs W6;
    public final Lazy X5;
    public final C860200Xi3 X6;
    public final Lazy Y5;
    public final C861260Xjl Y6;
    public final Lazy Z5;
    public Integer Z6;
    public final Lazy a6;
    public Observer<SearchDescAreaClick> a7;
    public final Lazy b6;
    public final C1163630gHG<Integer> b7;
    public final Lazy c6;
    public ViewOutlineProvider c7;
    public final Lazy d6;
    public final C859920Xhb d7;
    public final View e6;
    public final C859990Xhi e7;
    public final ViewStub f6;
    public View g6;
    public TextView h6;
    public final ViewStub i6;
    public ViewGroup j6;
    public SearchSlidesPhotosAlbum k6;
    public C1660070tBy l6;
    public final ViewStub m6;
    public HorizontalScrollView n6;
    public SearchProgressBar o6;
    public boolean p6;
    public long q6;
    public final ViewStub r6;
    public ViewGroup s6;
    public int t6;
    public final MutableLiveData<MusicProgressParams> u6;
    public boolean v6;
    public InterfaceC859950Xhe w6;
    public boolean x6;
    public String y6;
    public boolean z6;

    public boolean B5() {
        return true;
    }

    public boolean C5() {
        return true;
    }

    @Override // X.C868340XvB
    public final boolean Y4() {
        return true;
    }

    public int a6() {
        return R.id.zba;
    }

    @Override // X.C868340XvB
    public final String n4() {
        throw null;
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    @Override // X.C868340XvB
    public final int p4() {
        throw null;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void s3() {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void z3() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public void I4() {
        super.I4();
    }

    public int V5() {
        return this.t6;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x064e  */
    /* JADX WARN: Type inference failed for: r1v159 */
    /* JADX WARN: Type inference failed for: r1v32, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r29v0, types: [X.0XvB, X.0XvD, X.0Y9b, X.0Yiy, androidx.recyclerview.widget.RecyclerView$ViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v215 */
    /* JADX WARN: Type inference failed for: r2v216 */
    /* JADX WARN: Type inference failed for: r2v217 */
    /* JADX WARN: Type inference failed for: r2v218 */
    /* JADX WARN: Type inference failed for: r2v219 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.ss.android.ugc.aweme.flowfeed.utils.m] */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97, types: [android.view.ViewGroup$LayoutParams] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.View, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void L2() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2775
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.L2():void");
    }

    private final String r6() {
        return C874000YAh.LIZJ(this.b);
    }

    @Override // X.C868340XvB
    public final /* bridge */ /* synthetic */ Unit X4() {
        u6();
        return Unit.INSTANCE;
    }

    @Override // X.C868340XvB
    public final FeedBottomVideoGroupModuleForSearch h4() {
        return new FeedBottomVideoGroupModuleForSearch(null);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void x2() {
        q6(4);
    }

    private final boolean h6() {
        Integer num = this.Z6;
        if (num != null && num.intValue() == 16) {
            return true;
        }
        return false;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void P2() {
        super.P2();
        C1213540hZl c1213540hZlX5 = X5();
        if (c1213540hZlX5 != null) {
            c1213540hZlX5.Zk1();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final boolean Q3() {
        if (v6()) {
            return false;
        }
        return super.Q3();
    }

    public final FrameLayout R5() {
        return (FrameLayout) this.c6.getValue();
    }

    public final boolean S5() {
        return PhotosService.LIZIZ.needFillProgressBarDirectly(this.b);
    }

    public final FrameLayout T5() {
        return (FrameLayout) this.b6.getValue();
    }

    public ImageView U5() {
        return (ImageView) this.d6.getValue();
    }

    public final SearchSwipeBackViewModel Y5() {
        return (SearchSwipeBackViewModel) this.V6.getValue();
    }

    public final boolean J5() {
        SearchExtraStruct searchExtraStruct;
        Aweme aweme = this.b;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null) {
            return searchExtraStruct.getDisableSearchOuterAnchorShow();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.InterfaceC886250Yiy
    public final void LLLIIL() {
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.hide();
        }
        this.w6 = null;
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.RENDER_FIRST_FRAME, null);
        }
    }

    public final void e6() {
        ViewGroup viewGroup = (ViewGroup) this.a6.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.o);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.Z5.getValue();
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.o);
        }
    }

    public final boolean f6() {
        C884030YfO c884030YfO = (C884030YfO) this.T6.getValue();
        if (c884030YfO == null || c884030YfO.d.getValue() == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public void g3() {
        if (C21629519e6.LJJJIL(this.b)) {
            RemoteImageView remoteImageView = this.g;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(0);
            }
            RemoteImageView remoteImageView2 = this.g;
            if (remoteImageView2 != null) {
                remoteImageView2.setImportantForAccessibility(2);
                return;
            }
            return;
        }
        super.g3();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final Bitmap g5() {
        Bitmap bitmapLJFF;
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum == null || (bitmapLJFF = searchSlidesPhotosAlbum.LJFF()) == null) {
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy != null) {
                return c1660070tBy.LJFF();
            }
            return null;
        }
        return bitmapLJFF;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final Integer i5() {
        if (C21629519e6.LJJJIL(this.b)) {
            return Integer.valueOf(V5());
        }
        return super.i5();
    }

    public void n6() {
        this.y6 = "textinfo";
        if (f6() && C21629519e6.LJJJIL(this.b)) {
            K5(false, false);
        } else {
            J3("click_text");
            k4();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD, com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void resumePlayAfterPatch() {
        if (SearchVideoPlayWayWithAutoAfterPatchExp.isEnable()) {
            super.resumePlayAfterPatch();
        } else {
            if (V2() != 0) {
                return;
            }
            O4(this.b);
        }
    }

    private final C1213540hZl X5() {
        Fragment fragment = this.O5;
        if (fragment != null) {
            Intrinsics.checkNotNull(fragment);
            if (fragment.getActivity() != null) {
                Fragment fragment2 = this.O5;
                Intrinsics.checkNotNull(fragment2);
                return (C1213540hZl) ViewModelProviders.of(fragment2).get(C1213540hZl.class);
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void B3() {
        super.B3();
        this.Y6.LIZ(ObjectExtKt.tryAsFragmentActivity(getContext()));
        SearchPhotoAlbumDisableAutoPlayAB searchPhotoAlbumDisableAutoPlayAB = SearchPhotoAlbumDisableAutoPlayAB.LIZ;
        Aweme aweme = this.b;
        searchPhotoAlbumDisableAutoPlayAB.getClass();
        this.E5 = new C864690XpI(true, !SearchPhotoAlbumDisableAutoPlayAB.LIZ(aweme), Q5());
    }

    public void H5() {
        List<VideoTag> videoTags;
        Video video;
        C865800Xr5 c865800Xr5 = this.V5;
        if (c865800Xr5 != null) {
            Aweme aweme = this.b;
            if (aweme != null && (video = aweme.getVideo()) != null) {
                videoTags = video.getVideoTags();
            } else {
                videoTags = null;
            }
            c865800Xr5.LIZ(this.b, videoTags);
        }
        C865800Xr5 c865800Xr52 = this.V5;
        if (c865800Xr52 != null) {
            c865800Xr52.LIZLLL();
        }
    }

    public final int Q5() {
        Aweme aweme = this.b;
        if (aweme == null || !aweme.isAd()) {
            return 0;
        }
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy == null) {
                return 0;
            }
            return c1660070tBy.LJIILL;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum == null) {
            return 0;
        }
        return searchSlidesPhotosAlbum.LJIILLIIL;
    }

    @Override // X.C868340XvB
    public final void S4() {
        if (C21629519e6.LJJJIL(this.b)) {
            this.w4.setVisibility(8);
            this.u4.setVisibility(8);
            this.x4.setVisibility(8);
            VideoPlayerProgressbar videoPlayerProgressbar = this.t4;
            if (videoPlayerProgressbar != null) {
                videoPlayerProgressbar.setVisibility(8);
                return;
            }
            return;
        }
        super.S4();
    }

    public final void d6() {
        View view = this.g6;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup = this.j6;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        HorizontalScrollView horizontalScrollView = this.n6;
        if (horizontalScrollView != null) {
            horizontalScrollView.setVisibility(8);
        }
        SearchProgressBar searchProgressBar = this.o6;
        if (searchProgressBar != null) {
            searchProgressBar.setVisibility(8);
        }
        ImageView imageViewU5 = U5();
        if (imageViewU5 != null) {
            imageViewU5.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.s6;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final p f3() {
        MixStruct mixInfo;
        p pVar;
        boolean z = SearchMixSlidePerfOpt.isEnable;
        if (z && (pVar = this.C5) != null) {
            return pVar;
        }
        p pVarF3 = super.f3();
        Aweme aweme = this.b;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1 && w6()) {
            q.a.LIZ.LIZLLL(pVarF3, p.LIZ("key_container_dig_mix", aweme.getAid()));
        }
        if (z) {
            this.C5 = pVarF3;
        }
        return pVarF3;
    }

    public final Boolean g6() {
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy == null) {
                return null;
            }
            return Boolean.valueOf(c1660070tBy.LJIIIIZZ());
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum == null) {
            return null;
        }
        return Boolean.valueOf(searchSlidesPhotosAlbum.LJII());
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.o4, this.T1);
        Rect rect = this.P1;
        int[] iArr = this.T1;
        int i = iArr[0];
        rect.set(i, iArr[1], this.o4.getWidth() + i, this.T1[1] + this.o4.getHeight());
        Rect mItemViewRect = this.P1;
        Intrinsics.checkNotNullExpressionValue(mItemViewRect, "mItemViewRect");
        return mItemViewRect;
    }

    public final Boolean i6() {
        SlidesPhotosView slidesPhotosView;
        CommonHorizonView commonHorizonView;
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy == null || (commonHorizonView = c1660070tBy.LIZLLL) == null) {
                return null;
            }
            return Boolean.valueOf(commonHorizonView.isStoppedByDrag());
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum == null || (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) == null) {
            return null;
        }
        return Boolean.valueOf(slidesPhotosView.isStoppedByDrag());
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void k4() {
        DetailFeedManager.LIZ.getClass();
        DetailFeedManager.LIZ().trackDetailPageLaunch("search");
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.LIZIZ();
        }
        i4();
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
        }
    }

    @Override // X.C868340XvB
    public final boolean m4() {
        FragmentActivity fragmentActivity;
        if (getContext() != null) {
            C1IUN c1iun = C1IUN.LIZJ;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!c1iun.LJLLJ((Activity) context)) {
                return false;
            }
        }
        String str = this.p1;
        Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        Context context2 = getContext();
        if (!(context2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context2) == null) {
            return false;
        }
        return C865590Xqk.LIZ(fragmentActivity, str).a;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public IPlayerManager q4() {
        MixStruct mixInfo;
        ViewGroup viewGroup;
        IPlayerManager iPlayerManagerQ4 = super.q4();
        Aweme aweme = this.b;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && mixInfo.mixType == 1 && w6()) {
            p pVarF3 = f3();
            if (pVarF3 != null) {
                pVarF3.LJI = iPlayerManagerQ4;
            }
            if (f3() != null && (viewGroup = this.n4) != null) {
                new WeakReference(viewGroup);
            }
        }
        return iPlayerManagerQ4;
    }

    public final void u6() {
        if (C5()) {
            C0Y1L.LIZIZ().LIZLLL(q4());
            p pVarF3 = f3();
            C0Y1L.LIZIZ().LIZJ = -1L;
            C0Y1L.LIZIZ().LJII = true;
            if (pVarF3 != null) {
                wI();
                pVarF3.LJI = null;
            }
        }
    }

    public final boolean v6() {
        SearchExtraStruct searchExtraStruct;
        SearchViewControlStruct searchViewControlStruct;
        Aweme aweme = this.b;
        if ((aweme == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (searchViewControlStruct = searchExtraStruct.getSearchViewControlStruct()) == null || !searchViewControlStruct.getHideAllAnchor()) && !J5()) {
            return false;
        }
        return true;
    }

    public final boolean w6() {
        SearchExtraStruct searchExtraStruct;
        SearchViewControlStruct searchViewControlStruct;
        SearchExtraStruct searchExtraStruct2;
        Aweme aweme = this.b;
        SearchAnchorStruct searchAnchorStruct = null;
        if (aweme != null && (searchExtraStruct2 = aweme.getSearchExtraStruct()) != null) {
            searchAnchorStruct = searchExtraStruct2.getSearchAnchorStruct();
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null && (searchViewControlStruct = searchExtraStruct.getSearchViewControlStruct()) != null && searchViewControlStruct.getHideAllAnchor() && searchAnchorStruct != null && searchAnchorStruct.getDelayShowTime() >= 0.0f) {
            return true;
        }
        return false;
    }

    private final String b6() {
        User author;
        String str;
        User author2;
        User author3;
        Aweme aweme = this.b;
        String str2 = null;
        if (aweme != null && (author = aweme.getAuthor()) != null && author.roomData != null) {
            Aweme aweme2 = this.b;
            if (aweme2 != null && (author3 = aweme2.getAuthor()) != null) {
                str = author3.roomData;
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, "")) {
                Aweme aweme3 = this.b;
                if (aweme3 != null && (author2 = aweme3.getAuthor()) != null) {
                    str2 = author2.roomData;
                }
                try {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(str2).optJSONObject("paid_live_data"), "view_right");
                    if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                        if (Intrinsics.areEqual(string, "2")) {
                            return "regular";
                        }
                        return "try";
                    }
                    return "regular";
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sea45", "gvrim", "java/lang/Throwable", ProfileManager.VERSION);
                    return "try";
                }
            }
            return "try";
        }
        return "try";
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void E3() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<TextExtraStruct> textExtra;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onScroll] isPhoto:");
        sb.append(C21629519e6.LJJJIL(this.b));
        sb.append(" itemView:");
        sb.append(this.itemView.hashCode());
        sb.append(" isChallengeTitleShow:");
        sb.append(this.A6);
        sb.append(" aweme:");
        Aweme aweme = this.b;
        String desc = null;
        if (aweme != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        View view = this.itemView;
        if (view != null && !this.A6 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLocalVisibleRect(new Rect())) {
            this.A6 = true;
            Aweme aweme2 = this.b;
            if (aweme2 != null && (textExtra = aweme2.getTextExtra()) != null && textExtra.size() > 0) {
                Task.call(new ACallableS116S0200000_21(textExtra, this, 10), MobClickHelper.getExecutorService());
            }
        }
    }

    public final void I5() throws JSONException {
        Aweme aweme = this.b;
        if (aweme != null && SettingsManager.getInstance().getIntValue("add_album_share_video_event_params", 0) == 0 && C21629519e6.LJJJIL(aweme) && !aweme.isAd()) {
            try {
                ItemMobParam itemMobParamLJJJIL = LJJJIL();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", itemMobParamLJJJIL.LJIIL);
                jSONObject.put("search_result_id", W5(aweme));
                jSONObject.put("search_keyword", itemMobParamLJJJIL.LJFF);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                itemMobParamLJJJIL.LJIJJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sea45", "bualbitmseap", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final boolean c6() {
        ViewGroup viewGroup;
        String anchorMessage;
        AnchorInfo anchorInfo;
        ViewGroup viewGroup2 = this.z4;
        if (viewGroup2 == null || viewGroup2.getVisibility() != 0) {
            C16DV c16dv = C16DV.LIZ;
            Aweme mAweme = this.b;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = this.p1;
            Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
            c16dv.getClass();
            if (!C16DV.LJII(context, mAweme, str)) {
                Aweme mAweme2 = this.b;
                Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (C16DV.LJ(context2, mAweme2, true) || ((viewGroup = this.A4) != null && viewGroup.getVisibility() == 0)) {
                    return true;
                }
                ViewGroup viewGroup3 = this.K4;
                if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                    return true;
                }
                Aweme aweme = this.b;
                if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
                    anchorMessage = anchorInfo.getAnchorMessage();
                } else {
                    anchorMessage = null;
                }
                if (TextUtils.isEmpty(anchorMessage)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void onViewRecycled() {
        EdgeOverScrollEventDispatchView edgeOverScrollEventDispatchView;
        SearchLynxViewHolder searchLynxViewHolder = this.R5;
        if (searchLynxViewHolder != null) {
            searchLynxViewHolder.onViewRecycled();
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.T5;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.onViewRecycled();
        }
        SearchLynxViewHolder searchLynxViewHolder3 = this.Q5;
        if (searchLynxViewHolder3 != null) {
            searchLynxViewHolder3.onViewRecycled();
        }
        List<String> list = SearchBackGestureOptAB.LIZ;
        Lazy lazy = SearchTools.LIZ;
        if (SearchBackGestureOptAB.LIZLLL(SearchTools.LJIIIIZZ(getContext()))) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lk0);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EdgeOverScrollEventDispatchView) && (edgeOverScrollEventDispatchView = (EdgeOverScrollEventDispatchView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null && C21629519e6.LJJJIL(this.b)) {
                edgeOverScrollEventDispatchView.setEnabledDispatch(false);
                edgeOverScrollEventDispatchView.setGestureMappingEnabled(false);
                edgeOverScrollEventDispatchView.setTargetView(null);
                edgeOverScrollEventDispatchView.setEdgeSwipeCallback(null);
                SearchSwipeBackViewModel searchSwipeBackViewModelY5 = Y5();
                if (searchSwipeBackViewModelY5 != null) {
                    searchSwipeBackViewModelY5.al1(this.b7);
                }
            }
        }
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy != null) {
                c1660070tBy.LJIIZILJ();
            }
            this.l6 = null;
            return;
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIILIIL();
        }
        this.k6 = null;
    }

    public final boolean x6() {
        SearchExtraStruct searchExtraStruct;
        String schema;
        SearchExtraStruct searchExtraStruct2;
        SearchAnchorStruct searchAnchorStruct;
        SearchExtraStruct searchExtraStruct3;
        SearchAnchorStruct searchAnchorStruct2;
        Aweme aweme = this.b;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getSearchAnchorStruct() != null && !v6() && !J5()) {
            Aweme aweme2 = this.b;
            String rawData = null;
            if (aweme2 != null && (searchExtraStruct3 = aweme2.getSearchExtraStruct()) != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null) {
                schema = searchAnchorStruct2.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema)) {
                Aweme aweme3 = this.b;
                if (aweme3 != null && (searchExtraStruct2 = aweme3.getSearchExtraStruct()) != null && (searchAnchorStruct = searchExtraStruct2.getSearchAnchorStruct()) != null) {
                    rawData = searchAnchorStruct.getRawData();
                }
                if (!TextUtils.isEmpty(rawData)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void G5() {
        SearchExtraStruct searchExtraStruct;
        SearchAnchorStruct searchAnchorStruct;
        ViewStub viewStub;
        QmiHandler.removeMessages2(this.L1, 48);
        SearchLynxViewHolder searchLynxViewHolder = this.T5;
        if (searchLynxViewHolder != null) {
            searchLynxViewHolder.hide();
        }
        if (!x6()) {
            z6(false);
        }
        if (w6()) {
            LJJJIL().LJIIJJI(AFLambdaS353S0000000_1.get$arr$(137));
            if (this.T5 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.za5)) != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d30e5);
                View viewInflate = viewStub.inflate();
                if (viewInflate instanceof ViewGroup) {
                    this.T5 = new SearchLynxViewHolder(viewInflate);
                }
            }
            SearchExtraStruct searchExtraStruct2 = this.b.getSearchExtraStruct();
            if (searchExtraStruct2 != null && searchExtraStruct2.getSearchAnchorStruct() != null) {
                SearchLynxViewHolder searchLynxViewHolder2 = this.T5;
                if (searchLynxViewHolder2 != null) {
                    searchLynxViewHolder2.b = new C0YT9() { // from class: X.0Xhg
                        @Override // X.C0YT9
                        public final void LIZIZ(int i) {
                        }

                        @Override // X.C0YT9
                        public final void LIZ() {
                            this.LIZ.z6(false);
                        }

                        @Override // X.C0YT9
                        public final void onLoadSuccess() {
                            this.LIZ.z6(true);
                        }
                    };
                }
                Aweme aweme = this.b;
                if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null) {
                    float delayShowTime = searchAnchorStruct.getDelayShowTime();
                    QmiHandler.removeMessages2(this.L1, 48);
                    Message messageObtainMessage = this.L1.obtainMessage(48);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    messageObtainMessage.what = 48;
                    messageObtainMessage.obj = this.b;
                    this.L1.sendMessageDelayed(messageObtainMessage, (long) (delayShowTime * 1000));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I3() throws org.json.JSONException {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r3.b
            if (r1 == 0) goto L84
            boolean r0 = r1.isBrief
            if (r0 == 0) goto L4e
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = r3.N6
            if (r0 == 0) goto Lf
            r0.cancel()
        Lf:
            android.content.Context r2 = r3.getContext()
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131845674(0x7f11622a, float:1.9324776E38)
            java.lang.CharSequence r0 = r1.getText(r0)
            java.lang.String r0 = r0.toString()
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r2, r0)
            r3.N6 = r0
            if (r0 == 0) goto L31
            r0.show()
        L31:
            X.C883480YeV.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "fp: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.b
            java.lang.String r0 = r0.fp
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CommonVideo"
            X.C1181120gjT.LIZLLL(r0, r1)
            return
        L4e:
            java.lang.String r2 = "mAweme"
            boolean r0 = r3.f6()
            if (r0 == 0) goto L65
            boolean r0 = X.C21629519e6.LJJJIL(r1)
            if (r0 == 0) goto L65
        L5c:
            android.view.ViewGroup r0 = r3.n4
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
            if (r0 == 0) goto L8c
            return
        L65:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction.LIZIZ()
            if (r0 == 0) goto L84
            boolean r0 = X.C21629519e6.LJJJIL(r1)
            if (r0 == 0) goto L84
            boolean r0 = X.C21629519e6.LJJJLL(r1)
            if (r0 != 0) goto L84
            boolean r0 = r1.isAd()
            if (r0 != 0) goto L84
            com.ss.android.ugc.aweme.feed.model.MixStruct r0 = r1.getMixInfo()
            if (r0 != 0) goto L84
            goto L5c
        L84:
            java.lang.String r0 = "videoinfo"
            r3.y6 = r0
            super.I3()
            goto Lb4
        L8c:
            boolean r1 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumGridDetailSilence.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumDetailAutoPlay.LIZ()
            r0 = r0 ^ 1
            r3.K5(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB.LIZJ()
            if (r0 == 0) goto Laf
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumTitleAction.LIZ(r0)
            if (r0 == 0) goto Laf
            r3.c5()
        Laf:
            java.lang.String r0 = "click_photo"
            r3.y4(r0)
        Lb4:
            android.view.View r1 = r3.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r0 = com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper.LIZ
            r0 = 2131400532(0x7f0a9754, float:1.842192E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto Ld1
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Ld1
            r0 = 8
            r1.setVisibility(r0)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.I3():void");
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void J2() {
        SearchExtraStruct searchExtraStruct;
        String scheme;
        SearchExtraStruct searchExtraStruct2;
        SearchShopStruct searchShopStruct;
        SearchLynxViewHolder searchLynxViewHolder;
        ViewStub viewStub;
        SearchExtraStruct searchExtraStruct3;
        SearchShopStruct searchShopStruct2;
        SearchExtraStruct searchExtraStruct4;
        SearchShopStruct searchShopStruct3;
        Aweme aweme = this.b;
        if (aweme != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getSearchShopStruct() != null && !v6()) {
            Aweme aweme2 = this.b;
            String rawData = null;
            if (aweme2 != null && (searchExtraStruct4 = aweme2.getSearchExtraStruct()) != null && (searchShopStruct3 = searchExtraStruct4.getSearchShopStruct()) != null) {
                scheme = searchShopStruct3.getScheme();
            } else {
                scheme = null;
            }
            if (!TextUtils.isEmpty(scheme)) {
                Aweme aweme3 = this.b;
                if (aweme3 != null && (searchExtraStruct3 = aweme3.getSearchExtraStruct()) != null && (searchShopStruct2 = searchExtraStruct3.getSearchShopStruct()) != null) {
                    rawData = searchShopStruct2.getRawData();
                }
                if (!TextUtils.isEmpty(rawData)) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    if (this.Q5 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_1_res_0x7f0aa4ee)) != null) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d30e5);
                        View viewInflate = viewStub.inflate();
                        if (viewInflate instanceof ViewGroup) {
                            this.Q5 = C860070Xhq.LIZ((ViewGroup) viewInflate);
                        }
                        o2(4.0f, 0.0f, viewInflate);
                    }
                    Aweme aweme4 = this.b;
                    if (aweme4 != null && (searchExtraStruct2 = aweme4.getSearchExtraStruct()) != null && (searchShopStruct = searchExtraStruct2.getSearchShopStruct()) != null && (searchLynxViewHolder = this.Q5) != null) {
                        String scheme2 = searchShopStruct.getScheme();
                        if (scheme2 == null) {
                            scheme2 = "";
                        }
                        String rawData2 = searchShopStruct.getRawData();
                        if (rawData2 == null) {
                            rawData2 = "";
                        }
                        searchLynxViewHolder.LIZ(new C894790Ywk(scheme2, rawData2, this.u5, l5(), this.b, 0, 0, 0L, null, null, 2016));
                    }
                    TextView textView = this.C;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    View view = this.D;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
            }
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.Q5;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.hide();
        }
        super.J2();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final Map<String, String> R2() throws JSONException {
        String aid;
        Pair[] pairArr = new Pair[1];
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        Aweme aweme = this.b;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("search_result_id", aid);
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        jSONObject.put("enter_from", LJJJIL().LJII);
        jSONObject.put("is_fullscreen", 0);
        if (C21629519e6.LJJJIL(this.b)) {
            jSONObject.put("token_type", SearchCardMobHelper.LIZLLL(this.b));
            jSONObject.put("outer_search_id", LJJJIL().LJIIL);
            jSONObject.put("outer_search_keyword", LJJJIL().LJFF);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            jSONObject.put("outer_search_result_id", aid2);
        }
        pairArr[0] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D5() {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.D5():void");
    }

    @Override // X.C868340XvB
    public void U4() {
        ShortAnswer shortAnswer;
        String answerText;
        int i;
        int i2;
        Integer numValueOf;
        VideoAbstract videoAbstract;
        String contentText;
        Aweme aweme = this.b;
        if (aweme != null && !C21629519e6.LJJJIL(aweme)) {
            if (this.b.isAd() && C861680XkR.LIZ()) {
                LJJJIL().LJIJJLI(AFLambdaS378S0000000_20.get$arr$(83));
                LJJJIL().LJIIJJI(AFLambdaS378S0000000_20.get$arr$(84));
            }
            VideoAbstract videoAbstract2 = this.b.videoAbstract;
            String str = null;
            if (videoAbstract2 != null) {
                shortAnswer = videoAbstract2.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
            videoPlayFinishMobEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(this.b.getAid());
            videoPlayFinishMobEvent.LIZJ = this.p1;
            videoPlayFinishMobEvent.LJJLIIIIJ = this.x1;
            videoPlayFinishMobEvent.LJJJJJ(this.b);
            videoPlayFinishMobEvent.LJJL = this.C2;
            videoPlayFinishMobEvent.LJIJJLI = this.v2;
            videoPlayFinishMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.b);
            videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
            videoPlayFinishMobEvent.LJLJL = LJJJIL().LJFF;
            videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(this.b, "video_play_finish", this.p1));
            String strR6 = r6();
            videoPlayFinishMobEvent.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayFinishMobEvent.LJ("mix_pic_type", strR6, c8398039t);
            videoPlayFinishMobEvent.LJ("is_aladdin", "0", c8398039t);
            videoPlayFinishMobEvent.LJ("has_abstract", C863290Xn2.LIZ(this.b), c8398039t);
            if (shortAnswer != null) {
                answerText = shortAnswer.getAnswerText();
            } else {
                answerText = null;
            }
            int i3 = 1;
            if (answerText != null && answerText.length() != 0) {
                i = 0;
            } else {
                i = 1;
            }
            videoPlayFinishMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            videoPlayFinishMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
            if (shortAnswer == null) {
                i3 = 0;
            }
            videoPlayFinishMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
            Aweme aweme2 = this.b;
            if (aweme2 != null && (videoAbstract = aweme2.videoAbstract) != null) {
                numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
            } else {
                numValueOf = null;
            }
            videoPlayFinishMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
            videoPlayFinishMobEvent.LJ("chapter_type", C874000YAh.LIZ(this.b), c8398039t);
            videoPlayFinishMobEvent.LJ("has_summary", C874000YAh.LJII(this.b), c8398039t);
            videoPlayFinishMobEvent.LJ("has_fullsummary", C874000YAh.LJFF(this.b), c8398039t);
            Aweme aweme3 = this.b;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            videoPlayFinishMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
            Map<String, String> mapR2 = R2();
            if (mapR2 != null) {
                str = mapR2.get("search_params");
            }
            videoPlayFinishMobEvent.getClass();
            videoPlayFinishMobEvent.LJ("search_params", str, c8398039t);
            if (this.b.isAd() && C861680XkR.LIZ()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
                Intrinsics.checkNotNull(videoPlayFinishMobEvent);
                C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayFinishMobEvent, false);
            }
            videoPlayFinishMobEvent.post();
        }
    }

    public void F5() {
        NormalAnchorInfo normalAnchorInfo;
        Boolean boolValueOf;
        ViewStub viewStub;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        SearchExtraStruct searchExtraStruct2;
        SearchExtraStruct searchExtraStruct3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchMixVideoViewHolder bindVideoAnchorLynxView() normalAnchorInfo: ");
        Aweme aweme2 = this.b;
        SearchAnchorStruct searchAnchorStruct = null;
        if (aweme2 != null && (searchExtraStruct3 = aweme2.getSearchExtraStruct()) != null) {
            normalAnchorInfo = searchExtraStruct3.getNormalAnchorInfo();
        } else {
            normalAnchorInfo = null;
        }
        sb.append(normalAnchorInfo);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SearchMixVideoViewHolder bindVideoAnchorLynxView() disableSearchOuterAnchorShow: ");
        Aweme aweme3 = this.b;
        if (aweme3 != null && (searchExtraStruct2 = aweme3.getSearchExtraStruct()) != null) {
            boolValueOf = Boolean.valueOf(searchExtraStruct2.getDisableSearchOuterAnchorShow());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        StringBuilderCache.release(sb2);
        C0Y1Z c0y1zLIZ = C0Y1T.LIZ(this.b, LJJJIL(), null);
        if (c0y1zLIZ != null && !v6() && R5() != null) {
            this.R6 = new QUIManager();
            FrameLayout frameLayoutR5 = R5();
            if (frameLayoutR5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutR5);
            }
            if (c0y1zLIZ instanceof C865210Xq8) {
                QUIManager qUIManager = this.R6;
                if (qUIManager != null) {
                    SearchWeakAnchorComponentModule searchWeakAnchorComponentModule = new SearchWeakAnchorComponentModule(R5());
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    qUIManager.init((QUIModule) searchWeakAnchorComponentModule, context, true);
                }
                QUIManager qUIManager2 = this.R6;
                if (qUIManager2 != null) {
                    qUIManager2.bind(SearchWeakAnchorComponentModule.class, new C862480Xlj(c0y1zLIZ));
                }
            } else {
                QUIManager qUIManager3 = this.R6;
                if (qUIManager3 != null) {
                    SearchStrongAnchorComponentModule searchStrongAnchorComponentModule = new SearchStrongAnchorComponentModule(R5(), false, 2);
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    qUIManager3.init((QUIModule) searchStrongAnchorComponentModule, context2, true);
                }
                QUIManager qUIManager4 = this.R6;
                if (qUIManager4 != null) {
                    qUIManager4.bind(SearchStrongAnchorComponentModule.class, new C862480Xlj(c0y1zLIZ));
                }
            }
            FrameLayout frameLayoutT5 = T5();
            if (frameLayoutT5 != null) {
                frameLayoutT5.setVisibility(8);
            }
            SearchLynxViewHolder searchLynxViewHolder = this.R5;
            if (searchLynxViewHolder != null) {
                searchLynxViewHolder.hide();
            }
            AbstractFeedTagLayout abstractFeedTagLayout = this.S5;
            if (abstractFeedTagLayout != null) {
                abstractFeedTagLayout.LJIIJ();
                return;
            }
            return;
        }
        if (!v6() && (aweme = this.b) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && searchExtraStruct.getNormalAnchorInfo() != null && T5() != null) {
            this.R6 = new QUIManager();
            FrameLayout frameLayoutT52 = T5();
            if (frameLayoutT52 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutT52);
            }
            QUIManager qUIManager5 = this.R6;
            if (qUIManager5 != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                FrameLayout frameLayoutT53 = T5();
                Intrinsics.checkNotNull(frameLayoutT53);
                SearchNormalAnchorUIModule searchNormalAnchorUIModule = new SearchNormalAnchorUIModule(itemView, frameLayoutT53, this.b);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                qUIManager5.init((QUIModule) searchNormalAnchorUIModule, context3, true);
            }
            QUIManager qUIManager6 = this.R6;
            if (qUIManager6 != null) {
                qUIManager6.bind(SearchNormalAnchorUIModule.class, new C871780Y1t(this.b, LJJJIL()));
            }
            FrameLayout frameLayoutR52 = R5();
            if (frameLayoutR52 != null) {
                frameLayoutR52.setVisibility(8);
            }
            SearchLynxViewHolder searchLynxViewHolder2 = this.R5;
            if (searchLynxViewHolder2 != null) {
                searchLynxViewHolder2.hide();
            }
            AbstractFeedTagLayout abstractFeedTagLayout2 = this.S5;
            if (abstractFeedTagLayout2 == null) {
                return;
            }
            abstractFeedTagLayout2.LJIIJ();
            return;
        }
        if (x6()) {
            FrameLayout frameLayoutT54 = T5();
            if (frameLayoutT54 != null) {
                frameLayoutT54.setVisibility(8);
            }
            FrameLayout frameLayoutR53 = R5();
            if (frameLayoutR53 != null) {
                frameLayoutR53.setVisibility(8);
            }
            QUIManager qUIManager7 = this.R6;
            if (qUIManager7 != null) {
                qUIManager7.unbind(SearchNormalAnchorUIModule.class);
            }
            QUIManager qUIManager8 = this.R6;
            if (qUIManager8 != null) {
                qUIManager8.unbind(SearchStrongAnchorComponentModule.class);
            }
            QUIManager qUIManager9 = this.R6;
            if (qUIManager9 != null) {
                qUIManager9.unbind(SearchWeakAnchorComponentModule.class);
            }
            Aweme aweme4 = this.b;
            Intrinsics.checkNotNullParameter(aweme4, "aweme");
            if (C0Y1E.LIZ(aweme4)) {
                C860710Xis c860710Xis = (C860710Xis) this.P5.getValue();
                Aweme aweme5 = this.b;
                View itemView2 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                AbstractFeedTagLayout abstractFeedTagLayoutLIZ = c860710Xis.LIZ(itemView2, aweme5);
                this.S5 = abstractFeedTagLayoutLIZ;
                if (abstractFeedTagLayoutLIZ != null) {
                    z6(true);
                }
                SearchLynxViewHolder searchLynxViewHolder3 = this.R5;
                if (searchLynxViewHolder3 != null) {
                    searchLynxViewHolder3.hide();
                }
                AbstractFeedTagLayout abstractFeedTagLayout3 = this.S5;
                if (abstractFeedTagLayout3 != null) {
                    Aweme aweme6 = this.b;
                    ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    int i = AbstractFeedTagLayout.LJIIJ;
                    abstractFeedTagLayout3.LIZ(aweme6, itemMobParamLJJJIL, null);
                    return;
                }
                return;
            }
            AbstractFeedTagLayout abstractFeedTagLayout4 = this.S5;
            if (abstractFeedTagLayout4 != null) {
                abstractFeedTagLayout4.LJIIJ();
            }
            if (this.R5 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, a6())) != null) {
                viewStub.setLayoutResource(R.layout.__res_0x7f0d30e5);
                View viewInflate = viewStub.inflate();
                if (viewInflate instanceof ViewGroup) {
                    this.R5 = C860070Xhq.LIZ((ViewGroup) viewInflate);
                }
            }
            SearchExtraStruct searchExtraStruct4 = this.b.getSearchExtraStruct();
            if (searchExtraStruct4 != null) {
                searchAnchorStruct = searchExtraStruct4.getSearchAnchorStruct();
            }
            Intrinsics.checkNotNull(searchAnchorStruct);
            if (searchAnchorStruct == null) {
                return;
            }
            SearchLynxViewHolder searchLynxViewHolder4 = this.R5;
            if (searchLynxViewHolder4 != null) {
                searchLynxViewHolder4.b = new C0YT9() { // from class: X.0Xhf
                    @Override // X.C0YT9
                    public final void LIZIZ(int i2) {
                    }

                    @Override // X.C0YT9
                    public final void LIZ() {
                        this.LIZ.z6(false);
                    }

                    @Override // X.C0YT9
                    public final void onLoadSuccess() {
                        this.LIZ.z6(true);
                    }
                };
            }
            SearchLynxViewHolder searchLynxViewHolder5 = this.R5;
            Intrinsics.checkNotNull(searchLynxViewHolder5);
            String schema = searchAnchorStruct.getSchema();
            if (schema == null) {
                schema = "";
            }
            String rawData = searchAnchorStruct.getRawData();
            if (rawData == null) {
                rawData = "";
            }
            searchLynxViewHolder5.LIZ(new C894790Ywk(schema, rawData, this.u5, l5(), this.b, this.n4.getLayoutParams().width, 0, 0L, null, null, 1984));
            return;
        }
        SearchLynxViewHolder searchLynxViewHolder6 = this.R5;
        if (searchLynxViewHolder6 != null) {
            searchLynxViewHolder6.hide();
        }
        AbstractFeedTagLayout abstractFeedTagLayout5 = this.S5;
        if (abstractFeedTagLayout5 != null) {
            abstractFeedTagLayout5.LJIIJ();
        }
        FrameLayout frameLayoutT55 = T5();
        if (frameLayoutT55 != null) {
            frameLayoutT55.setVisibility(8);
        }
        FrameLayout frameLayoutR54 = R5();
        if (frameLayoutR54 != null) {
            frameLayoutR54.setVisibility(8);
        }
        QUIManager qUIManager10 = this.R6;
        if (qUIManager10 != null) {
            qUIManager10.unbind(SearchNormalAnchorUIModule.class);
        }
        QUIManager qUIManager11 = this.R6;
        if (qUIManager11 != null) {
            qUIManager11.unbind(SearchStrongAnchorComponentModule.class);
        }
        QUIManager qUIManager12 = this.R6;
        if (qUIManager12 != null) {
            qUIManager12.unbind(SearchWeakAnchorComponentModule.class);
        }
        z6(false);
    }

    @Override // X.C868340XvB
    public void T4() {
        ShortAnswer shortAnswer;
        String str;
        int followStatus;
        int i;
        int i2;
        Integer numValueOf;
        String str2;
        long currentPosition;
        String string;
        PlayProgressStruct playProgressStruct;
        IPlayerManager iPlayerManager;
        VideoAbstract videoAbstract;
        String contentText;
        String answerText;
        User author;
        p pVarF3 = f3();
        if (pVarF3 != null && !pVarF3.LJ) {
            pVarF3.LJ = true;
            if (this.b == null) {
                return;
            }
            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            if (this.b.isAd() && C861680XkR.LIZ()) {
                itemMobParamLJJJIL.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(81));
                itemMobParamLJJJIL.LJIIJJI(AFLambdaS378S0000000_20.get$arr$(82));
            }
            if (C227400nV.LIZ) {
                Aweme awemeM838clone = this.b.m838clone();
                Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                Task.callInBackground(new ACallableS0S5400000_21(this, this.p1, this.x1, itemMobParamLJJJIL, this.v2, this.C2, r6(), awemeM838clone, iNearbyServiceLIZIZ, 1));
                return;
            }
            VideoAbstract videoAbstract2 = this.b.videoAbstract;
            String str3 = null;
            if (videoAbstract2 != null) {
                shortAnswer = videoAbstract2.getShortAnswer();
            } else {
                shortAnswer = null;
            }
            VideoPlayMobEvent videoPlayMobEvent = new VideoPlayMobEvent(itemMobParamLJJJIL);
            videoPlayMobEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(this.b.getAid());
            videoPlayMobEvent.LIZJ = this.p1;
            videoPlayMobEvent.LJJLIIIJJIZ = this.x1;
            videoPlayMobEvent.LJJJJJ(this.b);
            videoPlayMobEvent.LJJLIIIJLLLLLLLZ = itemMobParamLJJJIL.LJFF;
            videoPlayMobEvent.LJIJJLI = this.v2;
            if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(this.b)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            videoPlayMobEvent.LJJJJLI = str;
            videoPlayMobEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(this.b, TokenCert.Companion.with("bpea-nearby_search_mix_video_vh_auto_video_play_get_mob_distance_from_cache"));
            videoPlayMobEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
            videoPlayMobEvent.LJJIJIIJIL = itemMobParamLJJJIL.LJJIFFI.invoke(this.b);
            videoPlayMobEvent.LJJLJLI = this.C2;
            int i3 = 0;
            videoPlayMobEvent.LJJLIIJ = 0;
            videoPlayMobEvent.appendExtraParams(C0YR2.LIZLLL(this.b, "video_play", this.p1));
            Aweme aweme = this.b;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                followStatus = author.getFollowStatus();
            } else {
                followStatus = 0;
            }
            String strValueOf = String.valueOf(followStatus);
            videoPlayMobEvent.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            videoPlayMobEvent.LJ("relation_tag", strValueOf, c8398039t);
            videoPlayMobEvent.LJ("mix_pic_type", r6(), c8398039t);
            videoPlayMobEvent.LJ("is_aladdin", "0", c8398039t);
            videoPlayMobEvent.LJ("has_abstract", C863290Xn2.LIZ(this.b), c8398039t);
            if (shortAnswer != null && (answerText = shortAnswer.getAnswerText()) != null && answerText.length() != 0) {
                i = 0;
            } else {
                i = 1;
            }
            videoPlayMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            videoPlayMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
            if (shortAnswer != null) {
                i3 = 1;
            }
            videoPlayMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
            Aweme aweme2 = this.b;
            if (aweme2 != null && (videoAbstract = aweme2.videoAbstract) != null) {
                numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
            } else {
                numValueOf = null;
            }
            videoPlayMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
            videoPlayMobEvent.LJ("chapter_type", C874000YAh.LIZ(this.b), c8398039t);
            videoPlayMobEvent.LJ("has_summary", C874000YAh.LJII(this.b), c8398039t);
            videoPlayMobEvent.LJ("has_fullsummary", C874000YAh.LJFF(this.b), c8398039t);
            Aweme aweme3 = this.b;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            videoPlayMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
            Map<String, String> mapR2 = R2();
            if (mapR2 != null) {
                str3 = mapR2.get("search_params");
            }
            videoPlayMobEvent.getClass();
            videoPlayMobEvent.LJ("search_params", str3, c8398039t);
            if (this.b.isAwemeFromXiGua()) {
                str2 = "xigua_unauth";
            } else {
                str2 = "douyin";
            }
            videoPlayMobEvent.LJ("video_source", str2, c8398039t);
            if (this.b.isAd() && C861680XkR.LIZ()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
                Intrinsics.checkNotNull(videoPlayMobEvent);
                C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayMobEvent, true);
            }
            if (ContinuePlayTimeMobExp.LIZ()) {
                C0YWY c0ywy = this.U4;
                if (c0ywy != null && (iPlayerManager = c0ywy.LJI) != null) {
                    currentPosition = iPlayerManager.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                videoPlayMobEvent.LIZLLL("start_moment", String.valueOf(currentPosition));
                Aweme aweme4 = this.b;
                if (aweme4 == null || (playProgressStruct = aweme4.playProgress) == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                    string = "";
                }
                videoPlayMobEvent.LIZLLL("server_progress_moment", string);
            }
            videoPlayMobEvent.post();
        }
    }

    @Override // X.C868340XvB
    public void c5() {
        ShortAnswer shortAnswer;
        String requestId;
        int followStatus;
        String answerText;
        int i;
        int i2;
        Integer numValueOf;
        C0YWY c0ywy;
        IPlayerManager iPlayerManager;
        VideoAbstract videoAbstract;
        String contentText;
        User author;
        VideoAbstract videoAbstract2;
        C405220Fnx.LIZLLL(this.b);
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJ();
            if (pVarF3.LIZLLL != -1) {
                final long jCurrentTimeMillis = System.currentTimeMillis() - pVarF3.LIZLLL;
                pVarF3.LIZLLL = -1L;
                if (this.b != null && jCurrentTimeMillis >= 0) {
                    C1213540hZl c1213540hZlX5 = X5();
                    if (c1213540hZlX5 != null) {
                        c1213540hZlX5.bl1(jCurrentTimeMillis, this.b.getAid());
                    }
                    final ItemMobParam itemMobParamLJJJIL = LJJJIL();
                    if (this.b.isAd() && C861680XkR.LIZ()) {
                        itemMobParamLJJJIL.LJIJJLI(AFLambdaS378S0000000_20.get$arr$(86));
                    }
                    if (C227400nV.LIZ) {
                        final Aweme awemeM838clone = this.b.m838clone();
                        Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                        final String strLIZ = C405220Fnx.LIZ(awemeM838clone);
                        final String strR6 = r6();
                        final String str = this.x1;
                        final String str2 = this.p1;
                        final String str3 = this.C2;
                        Task.callInBackground(new Callable() { // from class: X.0XhO
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                ShortAnswer shortAnswer2;
                                int followStatus2;
                                String answerText2;
                                int i3;
                                int i4;
                                Integer numValueOf2;
                                C0YWY c0ywy2;
                                IPlayerManager iPlayerManager2;
                                VideoAbstract videoAbstract3;
                                String contentText2;
                                User author2;
                                VideoAbstract videoAbstract4 = this.a.b.videoAbstract;
                                String str4 = null;
                                if (videoAbstract4 != null) {
                                    shortAnswer2 = videoAbstract4.getShortAnswer();
                                } else {
                                    shortAnswer2 = null;
                                }
                                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(itemMobParamLJJJIL);
                                videoPlayTimeMobEvent.LIZJ = str2;
                                videoPlayTimeMobEvent.LJJLIIJ = str;
                                videoPlayTimeMobEvent.LJJJJL(awemeM838clone);
                                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                                videoPlayTimeMobEvent.LJJLIIIJJI = str3;
                                videoPlayTimeMobEvent.LJIJJLI = this.a.v2;
                                videoPlayTimeMobEvent.LJJIJIIJIL = itemMobParamLJJJIL.LJJIFFI.invoke(awemeM838clone);
                                int i5 = 0;
                                videoPlayTimeMobEvent.LJJL = 0;
                                videoPlayTimeMobEvent.LJJLIIIJ = awemeM838clone.getRequestId();
                                videoPlayTimeMobEvent.LJLL = itemMobParamLJJJIL.LJFF;
                                videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(awemeM838clone, "play_time", this.a.p1));
                                Aweme aweme = awemeM838clone;
                                if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                                    followStatus2 = author2.getFollowStatus();
                                } else {
                                    followStatus2 = 0;
                                }
                                String strValueOf = String.valueOf(followStatus2);
                                videoPlayTimeMobEvent.getClass();
                                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                                videoPlayTimeMobEvent.LJ("relation_tag", strValueOf, c8398039t);
                                videoPlayTimeMobEvent.LJ("mix_pic_type", strR6, c8398039t);
                                videoPlayTimeMobEvent.LJ("is_aladdin", "0", c8398039t);
                                videoPlayTimeMobEvent.LJ("postseek_duration", strLIZ, c8398039t);
                                videoPlayTimeMobEvent.LJ("has_abstract", C863290Xn2.LIZ(awemeM838clone), c8398039t);
                                if (shortAnswer2 != null) {
                                    answerText2 = shortAnswer2.getAnswerText();
                                } else {
                                    answerText2 = null;
                                }
                                if (answerText2 != null && answerText2.length() != 0) {
                                    i3 = 0;
                                } else {
                                    i3 = 1;
                                }
                                videoPlayTimeMobEvent.LJ("has_summary_answer", String.valueOf(i3 ^ 1), c8398039t);
                                if (shortAnswer2 != null && (contentText2 = shortAnswer2.getContentText()) != null && contentText2.length() != 0) {
                                    i4 = 0;
                                } else {
                                    i4 = 1;
                                }
                                videoPlayTimeMobEvent.LJ("has_topic_sentence", String.valueOf(i4 ^ 1), c8398039t);
                                if (shortAnswer2 != null) {
                                    i5 = 1;
                                }
                                videoPlayTimeMobEvent.LJ("is_search_selected", String.valueOf(i5), c8398039t);
                                Aweme aweme2 = awemeM838clone;
                                if (aweme2 != null && (videoAbstract3 = aweme2.videoAbstract) != null) {
                                    numValueOf2 = Integer.valueOf(videoAbstract3.getSectionsType());
                                } else {
                                    numValueOf2 = null;
                                }
                                videoPlayTimeMobEvent.LJ("has_part", String.valueOf(numValueOf2), c8398039t);
                                videoPlayTimeMobEvent.LJ("chapter_type", C874000YAh.LIZ(awemeM838clone), c8398039t);
                                videoPlayTimeMobEvent.LJ("has_summary", C874000YAh.LJII(awemeM838clone), c8398039t);
                                videoPlayTimeMobEvent.LJ("has_fullsummary", C874000YAh.LJFF(awemeM838clone), c8398039t);
                                SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
                                Aweme aweme3 = searchMixVideoViewHolder.b;
                                View itemView = searchMixVideoViewHolder.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                videoPlayTimeMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
                                Map<String, String> mapR2 = this.a.R2();
                                if (mapR2 != null) {
                                    str4 = mapR2.get("search_params");
                                }
                                videoPlayTimeMobEvent.getClass();
                                videoPlayTimeMobEvent.LJ("search_params", str4, c8398039t);
                                Aweme aweme4 = awemeM838clone;
                                SearchMixVideoViewHolder searchMixVideoViewHolder2 = this.a;
                                if (aweme4.isAd() && C861680XkR.LIZ()) {
                                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
                                    Intrinsics.checkNotNull(videoPlayTimeMobEvent);
                                    C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayTimeMobEvent, true);
                                }
                                if (ContinuePlayTimeMobExp.LIZ() && (c0ywy2 = searchMixVideoViewHolder2.U4) != null && (iPlayerManager2 = c0ywy2.LJI) != null) {
                                    long currentPosition = iPlayerManager2.getCurrentPosition();
                                    if (currentPosition > 0) {
                                        videoPlayTimeMobEvent.LIZLLL("end_moment", String.valueOf(currentPosition));
                                    }
                                }
                                videoPlayTimeMobEvent.post();
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    Aweme aweme = this.b;
                    String str4 = null;
                    if (aweme != null && (videoAbstract2 = aweme.videoAbstract) != null) {
                        shortAnswer = videoAbstract2.getShortAnswer();
                    } else {
                        shortAnswer = null;
                    }
                    VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(itemMobParamLJJJIL);
                    videoPlayTimeMobEvent.LIZJ = this.p1;
                    videoPlayTimeMobEvent.LJJLIIJ = this.x1;
                    videoPlayTimeMobEvent.LJJJJL(this.b);
                    videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                    videoPlayTimeMobEvent.LJJLIIIJJI = this.C2;
                    videoPlayTimeMobEvent.LJIJJLI = this.v2;
                    videoPlayTimeMobEvent.LJJIJIIJIL = itemMobParamLJJJIL.LJJIFFI.invoke(this.b);
                    int i3 = 0;
                    videoPlayTimeMobEvent.LJJL = 0;
                    Aweme aweme2 = this.b;
                    if (aweme2 != null) {
                        requestId = aweme2.getRequestId();
                    } else {
                        requestId = null;
                    }
                    videoPlayTimeMobEvent.LJJLIIIJ = requestId;
                    videoPlayTimeMobEvent.LJLL = itemMobParamLJJJIL.LJFF;
                    videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(this.b, "play_time", this.p1));
                    Aweme aweme3 = this.b;
                    if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                        followStatus = author.getFollowStatus();
                    } else {
                        followStatus = 0;
                    }
                    String strValueOf = String.valueOf(followStatus);
                    videoPlayTimeMobEvent.getClass();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    videoPlayTimeMobEvent.LJ("relation_tag", strValueOf, c8398039t);
                    videoPlayTimeMobEvent.LJ("mix_pic_type", r6(), c8398039t);
                    videoPlayTimeMobEvent.LJ("is_aladdin", "0", c8398039t);
                    videoPlayTimeMobEvent.LJ("postseek_duration", C405220Fnx.LIZ(this.b), c8398039t);
                    videoPlayTimeMobEvent.LJ("has_abstract", C863290Xn2.LIZ(this.b), c8398039t);
                    if (shortAnswer != null) {
                        answerText = shortAnswer.getAnswerText();
                    } else {
                        answerText = null;
                    }
                    if (answerText != null && answerText.length() != 0) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                    videoPlayTimeMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
                    if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    videoPlayTimeMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                    if (shortAnswer != null) {
                        i3 = 1;
                    }
                    videoPlayTimeMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                    Aweme aweme4 = this.b;
                    if (aweme4 != null && (videoAbstract = aweme4.videoAbstract) != null) {
                        numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
                    } else {
                        numValueOf = null;
                    }
                    videoPlayTimeMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
                    videoPlayTimeMobEvent.LJ("chapter_type", C874000YAh.LIZ(this.b), c8398039t);
                    videoPlayTimeMobEvent.LJ("has_summary", C874000YAh.LJII(this.b), c8398039t);
                    videoPlayTimeMobEvent.LJ("has_fullsummary", C874000YAh.LJFF(this.b), c8398039t);
                    Aweme aweme5 = this.b;
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    videoPlayTimeMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme5));
                    Map<String, String> mapR2 = R2();
                    if (mapR2 != null) {
                        str4 = mapR2.get("search_params");
                    }
                    videoPlayTimeMobEvent.getClass();
                    videoPlayTimeMobEvent.LJ("search_params", str4, c8398039t);
                    if (this.b.isAd() && C861680XkR.LIZ()) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
                        Intrinsics.checkNotNull(videoPlayTimeMobEvent);
                        C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayTimeMobEvent, true);
                    }
                    if (ContinuePlayTimeMobExp.LIZ() && (c0ywy = this.U4) != null && (iPlayerManager = c0ywy.LJI) != null) {
                        long currentPosition = iPlayerManager.getCurrentPosition();
                        if (currentPosition > 0) {
                            videoPlayTimeMobEvent.LIZLLL("end_moment", String.valueOf(currentPosition));
                        }
                    }
                    videoPlayTimeMobEvent.post();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z5() {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.z5():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:242:0x060b  */
    @Override // X.C868340XvB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i4() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1842
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.i4():void");
    }

    public final void j6() throws JSONException {
        boolean z;
        String uid;
        String uid2;
        Room roomLIZ;
        Object obj;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchExtraStruct searchExtraStruct;
        SearchLifeStruct lifeStruct;
        SearchExtraStruct searchExtraStruct2;
        CardBtm cardBtm;
        String btm;
        Room roomLIZ2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Aweme aweme2 = this.b;
        if (aweme2 != null && aweme2.getAuthor() != null) {
            User author = this.b.getAuthor();
            Intrinsics.checkNotNull(author);
            if (author.isLive()) {
                User author2 = this.b.getAuthor();
                Intrinsics.checkNotNull(author2);
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(itemView);
                Aweme aweme3 = this.b;
                String str = this.p1;
                Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
                String searchLiveEnterFromMerge = SearchAdDataUtils.getSearchLiveEnterFromMerge(aweme3, str);
                String uid3 = author2.getUid();
                if (author2.liveStatus == 2) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = ProfileManager.VERSION;
                String str3 = "";
                if (!z) {
                    uid = "";
                } else {
                    uid = author2.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    if (!author2.getRoomDataResolved()) {
                        try {
                            author2.setRoomDataStruct((RoomData) GsonUtil.fromJson(author2.roomData, RoomData.class));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.sea45", "llivsds", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    RoomData roomDataStruct = author2.getRoomDataStruct();
                    if (roomDataStruct != null) {
                        long ownerUserId = roomDataStruct.getOwnerUserId();
                        if (ownerUserId > 0) {
                            uid3 = String.valueOf(ownerUserId);
                        }
                    }
                }
                Aweme aweme4 = this.b;
                if (aweme4 == null || (roomLIZ2 = AwemeUtilsKt.LIZ(aweme4)) == null || (roomSpecificSceneTypeInfo = roomLIZ2.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                    uid2 = "";
                } else {
                    uid2 = author2.getUid();
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    if (!author2.getRoomDataResolved()) {
                        try {
                            author2.setRoomDataStruct((RoomData) GsonUtil.fromJson(author2.roomData, RoomData.class));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.vie.sea45", "llivsds", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    RoomData roomDataStruct2 = author2.getRoomDataStruct();
                    if (roomDataStruct2 != null) {
                        long ownerUserId2 = roomDataStruct2.getOwnerUserId();
                        if (ownerUserId2 > 0) {
                            uid3 = String.valueOf(ownerUserId2);
                        }
                    }
                }
                String str4 = "0";
                String logExtra = null;
                if (C860360XiJ.LIZ) {
                    Aweme mAweme = this.b;
                    Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
                    LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(mAweme);
                    liveLogParamLJFF.LIZJ("enter_from", LJJJIL().LJII);
                    liveLogParamLJFF.LIZ = searchLiveEnterFromMerge;
                    liveLogParamLJFF.LIZJ("link_user_id", uid);
                    if (!Strings.isNullOrEmpty(uid2)) {
                        liveLogParamLJFF.LIZJ("joint_anchor_id", uid2);
                        liveLogParamLJFF.LIZJ("is_joint_room", ProfileManager.VERSION);
                    }
                    liveLogParamLJFF.LIZIZ = "video_head";
                    liveLogParamLJFF.LIZJ("anchor_id", uid3);
                    liveLogParamLJFF.LIZJ("room_id", String.valueOf(author2.roomId));
                    liveLogParamLJFF.LIZJ("search_keyword", LJJJIL().LJFF);
                    liveLogParamLJFF.LJ = "click";
                    liveLogParamLJFF.LIZJ("account_type", "click");
                    liveLogParamLJFF.LIZJ("search_id", LJJJIL().LJIIL);
                    liveLogParamLJFF.LIZJ("search_type", LJJJIL().LIZLLL);
                    liveLogParamLJFF.LIZJ("request_id", itemMobParamLIZ.LJIILJJIL);
                    liveLogParamLJFF.LIZJ("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.b));
                    liveLogParamLJFF.LIZJ("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.b));
                    Aweme aweme5 = this.b;
                    if (aweme5 == null || !aweme5.isAd()) {
                        str2 = "0";
                    }
                    liveLogParamLJFF.LIZJ("is_ad", str2);
                    JSONObject jSONObject = new JSONObject();
                    String str5 = LJJJIL().LJIIL;
                    if (str5 == null) {
                        str5 = "";
                    }
                    jSONObject.put("search_id", str5);
                    Aweme mAweme2 = this.b;
                    Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
                    jSONObject.put("search_result_id", W5(mAweme2));
                    jSONObject.put("search_keyword", LJJJIL().LJFF);
                    jSONObject.put("enter_from", LJJJIL().LJII);
                    jSONObject.put("token_type", "aweme_video");
                    liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(this.b));
                    liveLogParamLJFF.LIZJ("watch_paidlive_status", b6());
                    HashMap map = new HashMap();
                    String aid = this.b.getAid();
                    if (aid != null) {
                        str3 = aid;
                    }
                    map.put("video_id", str3);
                    map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                    map.put("previous_page", this.x1);
                    map.put("_param_live_platform", "live");
                    map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                    liveLogParamLJFF.LIZLLL(map);
                    Aweme aweme6 = this.b;
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    liveLogParamLJFF.LIZLLL(SearchCardMobHelper.LIZ(itemView2, aweme6));
                    Aweme aweme7 = this.b;
                    if (aweme7 != null && (searchExtraStruct2 = aweme7.getSearchExtraStruct()) != null && (cardBtm = searchExtraStruct2.getCardBtm()) != null && (btm = cardBtm.getBtm()) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via(this.itemView);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                        if (mapCreateReportParams != null) {
                            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                                liveLogParamLJFF.LIZJ(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                    }
                    LiveOuterService.LLLLLLIL().LLIIIJ();
                    C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
                    return;
                }
                LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
                livesdkLiveShowMobEvent.LJJIJIIJI(LJJJIL().LJII);
                livesdkLiveShowMobEvent.LJLJLJ(searchLiveEnterFromMerge);
                livesdkLiveShowMobEvent.LJJZ(LJJJIL().LJFF);
                livesdkLiveShowMobEvent.LJJIJLIJ(uid);
                livesdkLiveShowMobEvent.LJJIJL(uid2);
                livesdkLiveShowMobEvent.LJJJLZIJ("video_head");
                livesdkLiveShowMobEvent.LJJJJIZL(uid3);
                livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(author2.roomId));
                livesdkLiveShowMobEvent.LJLJL();
                livesdkLiveShowMobEvent.LJJJJI("click");
                livesdkLiveShowMobEvent.LJJLL(LJJJIL().LJIIL);
                Aweme aweme8 = this.b;
                if (aweme8 != null) {
                    roomLIZ = AwemeUtilsKt.LIZ(aweme8);
                } else {
                    roomLIZ = null;
                }
                livesdkLiveShowMobEvent.LJLL(roomLIZ);
                livesdkLiveShowMobEvent.LJLIIIL(LJJJIL().LIZLLL);
                livesdkLiveShowMobEvent.LJJJI(itemMobParamLIZ.LJIILJJIL);
                livesdkLiveShowMobEvent.LJJI("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(this.b));
                Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
                livesdkLiveShowMobEvent.LJJI("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.b));
                Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
                if (this.b.isAd() && C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(this.b))) {
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.b);
                    if (awemeRawAdLIZIZ2 != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    }
                    livesdkLiveShowMobEvent.LJLILLLLZI(logExtra);
                    livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C876050YIe.LJ(LJJJIL(), AwemeRawAdExtensions.LIZIZ(this.b))));
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    String str6 = LJJJIL().LJIIL;
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject2.put("search_id", str6);
                    Aweme mAweme3 = this.b;
                    Intrinsics.checkNotNullExpressionValue(mAweme3, "mAweme");
                    jSONObject2.put("search_result_id", W5(mAweme3));
                    jSONObject2.put("search_keyword", LJJJIL().LJFF);
                    jSONObject2.put("enter_from", LJJJIL().LJII);
                    jSONObject2.put("token_type", "aweme_video");
                    livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                livesdkLiveShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(this.b));
                livesdkLiveShowMobEvent.LJLJJLL(b6());
                HashMap map2 = new HashMap();
                String aid2 = this.b.getAid();
                if (aid2 != null) {
                    str3 = aid2;
                }
                map2.put("video_id", str3);
                map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                map2.put("previous_page", this.x1);
                map2.put("_param_live_platform", "live");
                Aweme aweme9 = this.b;
                if (aweme9 == null || !aweme9.isAd()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map2.put("is_ad", obj);
                map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                Aweme aweme10 = this.b;
                if (aweme10 != null && (searchExtraStruct = aweme10.getSearchExtraStruct()) != null && (lifeStruct = searchExtraStruct.getLifeStruct()) != null && lifeStruct.getIfLifeLive()) {
                    str4 = ProfileManager.VERSION;
                }
                map2.put("is_life", str4);
                Aweme aweme11 = this.b;
                if (aweme11 != null && aweme11.isAd() && (aweme = this.b) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSystemOrigin() == 72) {
                    map2.put("is_life", ProfileManager.VERSION);
                }
                livesdkLiveShowMobEvent.appendExtraParams(map2);
                Aweme aweme12 = this.b;
                View itemView3 = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                livesdkLiveShowMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView3, aweme12));
                livesdkLiveShowMobEvent.post();
            }
        }
    }

    public final void m6(Aweme aweme) {
        super.O4(aweme);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void D3(int i) {
        super.D3(i);
        this.Y6.LIZJ = true;
    }

    @Override // X.C868340XvB
    public void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        if (!C21629519e6.LJJJIL(this.b)) {
            super.LLJJIJIIJIL(c871930Y2i);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void U3(View view) {
        super.U3(view);
        C1213540hZl c1213540hZlX5 = X5();
        if (c1213540hZlX5 != null) {
            c1213540hZlX5.al1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final void s5(PlayerFirstFrameEvent playerFirstFrameEvent) {
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.onRenderFirstFrame();
        } else {
            super.s5(playerFirstFrameEvent);
        }
    }

    public static String W5(Aweme aweme) {
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getCreativeIdStr();
            }
            return null;
        }
        return aweme.getAid();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void A3(FollowFeedCommentLayout followFeedCommentLayout) {
        if (followFeedCommentLayout != null && C860170Xi0.LIZ) {
            followFeedCommentLayout.measure(View.MeasureSpec.makeMeasureSpec(SearchPerformanceHelper.LIZ(followFeedCommentLayout), 1073741824), 0);
        } else {
            super.A3(followFeedCommentLayout);
        }
    }

    @Override // X.C868340XvB
    public void LJJLJLI(int i) {
        if (C21629519e6.LJJJIL(this.b)) {
            this.w4.setVisibility(8);
            this.u4.setVisibility(8);
            this.x4.setVisibility(8);
            return;
        }
        super.LJJLJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public void O4(final Aweme aweme) {
        C2380391I0c c2380391I0c;
        Runnable runnable = new Runnable() { // from class: X.0Xhn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0Y9S c0y9s;
                Aweme aweme2 = aweme;
                if (aweme2 != null && aweme2.isBrief) {
                    SearchMixVideoViewHolder searchMixVideoViewHolder = this;
                    searchMixVideoViewHolder.x6 = true;
                    C861320Xjr c861320Xjr = (C861320Xjr) searchMixVideoViewHolder.U6.getValue();
                    if (c861320Xjr != null && (c0y9s = c861320Xjr.a) != null) {
                        View itemView = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        String str = aweme.fp;
                        final SearchMixVideoViewHolder searchMixVideoViewHolder2 = this;
                        c0y9s.LIZJ(itemView, new InterfaceC872350Y3y<Aweme>() { // from class: X.0Xho
                            @Override // X.InterfaceC872350Y3y
                            public final void LJI(Aweme aweme3) {
                                Aweme data = aweme3;
                                Intrinsics.checkNotNullParameter(data, "data");
                                SearchMixVideoViewHolder searchMixVideoViewHolder3 = searchMixVideoViewHolder2;
                                searchMixVideoViewHolder3.b = data;
                                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchMixVideoViewHolder3.k6;
                                if (searchSlidesPhotosAlbum != null) {
                                    searchSlidesPhotosAlbum.LJIILJJIL(data);
                                }
                                C1660070tBy c1660070tBy = searchMixVideoViewHolder2.l6;
                                if (c1660070tBy != null) {
                                    c1660070tBy.LJIJ(data);
                                }
                                searchMixVideoViewHolder2.U4.LJIILIIL(data);
                                searchMixVideoViewHolder2.x6 = false;
                                if (SearchVideoBusinessDataPlayOptExp.isEnable()) {
                                    if (SearchVideoPlayWayWithAutoAfterAllDataExp.isEnable()) {
                                        searchMixVideoViewHolder2.H1.LJI(true);
                                        return;
                                    } else {
                                        if (searchMixVideoViewHolder2.V2() != 0) {
                                            return;
                                        }
                                        searchMixVideoViewHolder2.m6(data);
                                        return;
                                    }
                                }
                                searchMixVideoViewHolder2.m6(data);
                            }
                        }, str);
                    }
                    if (!this.b.isBrief && ((Boolean) SearchVideoAutoPlayFixExperiment.LIZ.getValue()).booleanValue()) {
                        SearchMixVideoViewHolder searchMixVideoViewHolder3 = this;
                        searchMixVideoViewHolder3.m6(searchMixVideoViewHolder3.b);
                        return;
                    } else {
                        this.J4(aweme, "UI分离返回");
                        return;
                    }
                }
                this.m6(aweme2);
            }
        };
        SearchRecomWordModel searchRecomWordModel = this.L5;
        if (searchRecomWordModel != null && (c2380391I0c = searchRecomWordModel.n) != null) {
            c2380391I0c.Zk1(TraceType.PLAY_VIDEO, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPausePlay(final String str) {
        C2380391I0c c2380391I0c;
        Runnable runnable = new Runnable() { // from class: X.0XhQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder*/.onPausePlay(str);
                Lazy lazy = SearchTools.LIZ;
                C950850ak4.LIZ(SearchTools.LJIIIIZZ(this.a.getContext()), this.a.b);
                KeepSurfaceTextureView keepSurfaceTextureView = this.a.o4;
                if (keepSurfaceTextureView != null) {
                    keepSurfaceTextureView.setKeepScreenOn(false);
                }
                if (C0G0D.LIZLLL(this.a.g6())) {
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.a.k6;
                    if (searchSlidesPhotosAlbum != null) {
                        searchSlidesPhotosAlbum.LJIIIIZZ();
                    }
                    C1660070tBy c1660070tBy = this.a.l6;
                    if (c1660070tBy != null) {
                        c1660070tBy.LJIIIZ();
                    }
                }
                InterfaceC859950Xhe interfaceC859950Xhe = this.a.w6;
                if (interfaceC859950Xhe != null) {
                    interfaceC859950Xhe.LIZ();
                }
                QmiHandler.removeMessages2(this.a.L1, 49);
            }
        };
        SearchRecomWordModel searchRecomWordModel = this.L5;
        if (searchRecomWordModel != null && (c2380391I0c = searchRecomWordModel.n) != null) {
            c2380391I0c.Zk1(TraceType.PAUSE_VIDEO, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayCompleted(String str) {
        super.onPlayCompleted(str);
        C405220Fnx.LIZLLL(this.b);
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.onPlayCompleted();
        }
        SearchChapterView searchChapterView = this.E6;
        if (searchChapterView != null) {
            searchChapterView.getLayoutManager().scrollToPositionWithOffset(0, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderFirstFrame(final PlayerFirstFrameEvent playerFirstFrameEvent) {
        C2380391I0c c2380391I0c;
        SearchRecomWordModel searchRecomWordModel = this.L5;
        if (searchRecomWordModel != null) {
            c2380391I0c = searchRecomWordModel.n;
        } else {
            c2380391I0c = null;
        }
        Runnable runnable = new Runnable() { // from class: X.0XhX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder*/.onRenderFirstFrame(playerFirstFrameEvent);
                Fragment fragment = this.a.O5;
                if (fragment != null) {
                    C860970XjI.LIZ(fragment);
                }
            }
        };
        if (c2380391I0c != null) {
            c2380391I0c.Zk1(TraceType.CALLBACK_ON_VIDEO_FIRST_FRAME, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onRenderReady(final PlayerEvent playerEvent) {
        C2380391I0c c2380391I0c;
        Runnable runnable = new Runnable() { // from class: X.0XhP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SlidesPhotosView slidesPhotosView;
                super/*X.0XvB*/.onRenderReady(playerEvent);
                KeepSurfaceTextureView keepSurfaceTextureView = this.a.o4;
                if (keepSurfaceTextureView != null) {
                    keepSurfaceTextureView.setKeepScreenOn(true);
                    Lazy lazy = SearchAlbumOuterSilence.LIZ;
                    if (!SearchAlbumOuterSilence.LIZ(this.a.b)) {
                        this.a.U4.LJII();
                    }
                }
                SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
                if (searchMixVideoViewHolder.E5 != null && (!r0.LIZIZ)) {
                    if (SearchSlidesVideoPlayFinishFix.LIZ()) {
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.a.k6;
                        if (searchSlidesPhotosAlbum != null && (slidesPhotosView = searchSlidesPhotosAlbum.LIZLLL) != null) {
                            slidesPhotosView.startPlayMob(true);
                        }
                        C1660070tBy c1660070tBy = this.a.l6;
                        if (c1660070tBy != null) {
                            c1660070tBy.LJIIJ();
                        }
                    }
                } else {
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = searchMixVideoViewHolder.k6;
                    if (searchSlidesPhotosAlbum2 != null) {
                        searchSlidesPhotosAlbum2.LJIIL(true);
                    }
                    C1660070tBy c1660070tBy2 = this.a.l6;
                    if (c1660070tBy2 != null) {
                        c1660070tBy2.LJIILLIIL(true);
                    }
                }
                int iQ5 = this.a.Q5();
                this.a.y6(Integer.valueOf(iQ5));
                C861330Xjs c861330Xjs = this.a.W6;
                if (c861330Xjs != null) {
                    c861330Xjs.LIZJ(iQ5);
                }
                if (C21629519e6.LJJJIL(this.a.b)) {
                    SearchMixVideoViewHolder searchMixVideoViewHolder2 = this.a;
                    searchMixVideoViewHolder2.p6 = false;
                    if (C0G0D.LIZIZ(searchMixVideoViewHolder2.b.images).size() == 1) {
                        this.a.q6 = System.currentTimeMillis();
                    }
                }
            }
        };
        SearchRecomWordModel searchRecomWordModel = this.L5;
        if (searchRecomWordModel != null && (c2380391I0c = searchRecomWordModel.n) != null) {
            c2380391I0c.Zk1(TraceType.CALLBACK_ON_VIDEO_FIRST_FRAME, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final long M2(MotionEvent motionEvent) {
        if (this.P6) {
            if (SearchDoubleTapIntervalExperiment.INSTANCE.getEnable() && motionEvent != null) {
                return (r1.getValue() - motionEvent.getEventTime()) + this.k4.getEventTime();
            }
        }
        return super.M2(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void P3(int i) {
        this.Z6 = Integer.valueOf(i);
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIJ = h6();
        }
        C1660070tBy c1660070tBy = this.l6;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIIIZZ = h6();
        }
        this.Y4 = false;
        if (f3() != null && i == 48) {
            p pVarF3 = f3();
            Intrinsics.checkNotNull(pVarF3);
            pVarF3.LIZIZ = 0;
        }
    }

    @Override // X.C868340XvB
    public final void V4(boolean z) {
        Activity activity;
        FragmentActivity fragmentActivity;
        C1IUN c1iun = C1IUN.LIZJ;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (!c1iun.LJLLJ(activity)) {
            return;
        }
        String str = this.p1;
        Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        Context context2 = getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            C865590Xqk.LIZ(fragmentActivity, str).a = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onResumePlay(String str) {
        super.onResumePlay(str);
        Fragment fragment = this.O5;
        if (fragment != null) {
            C860970XjI.LIZ(fragment);
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.o4;
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setKeepScreenOn(true);
        }
        if (this.E5 == null || !(!r0.LIZIZ)) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
            if (searchSlidesPhotosAlbum != null) {
                searchSlidesPhotosAlbum.LJIIJ();
            }
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy != null) {
                c1660070tBy.LJIIL();
            }
        }
        SearchProgressBar searchProgressBar = this.o6;
        if (searchProgressBar != null && searchProgressBar.getCurrentPosition() == 0) {
            y6(null);
        }
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.LIZJ();
        }
    }

    public final void y6(Integer num) {
        int iIntValue;
        C864690XpI c864690XpI;
        SearchProgressBar searchProgressBar = this.o6;
        if (searchProgressBar != null) {
            if (num != null || ((c864690XpI = this.E5) != null && (num = Integer.valueOf(c864690XpI.LIZJ)) != null)) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            searchProgressBar.LIZLLL(iIntValue, !S5(), !PhotosService.LIZIZ.LJJJ().isSlides(this.b));
        }
    }

    public void o6(Bundle bundle) {
        C1660070tBy c1660070tBy;
        int iIntValue;
        Integer numLJI;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (C21629519e6.LJJJIL(this.b)) {
            if (C0G0D.LIZLLL(g6())) {
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
                if (searchSlidesPhotosAlbum != null) {
                    searchSlidesPhotosAlbum.LJIIIIZZ();
                }
                C1660070tBy c1660070tBy2 = this.l6;
                if (c1660070tBy2 != null) {
                    c1660070tBy2.LJIIIZ();
                }
            }
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.k6;
            if ((searchSlidesPhotosAlbum2 != null && (numLJI = searchSlidesPhotosAlbum2.LJI()) != null) || ((c1660070tBy = this.l6) != null && (numLJI = c1660070tBy.LJI()) != null)) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            bundle.putInt("photos_position", iIntValue);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlaying(String str) {
        Video video;
        SearchChapterView searchChapterView;
        super.onPlaying(str);
        Lazy lazy = SearchTools.LIZ;
        C950850ak4.LIZIZ(SearchTools.LJIIIIZZ(getContext()), this.b);
        if (C870700Xyz.LJIIZILJ(this.b) && (searchChapterView = this.E6) != null) {
            searchChapterView.LIZJ(q4());
        }
        int duration = 0;
        if (C21629519e6.LJJJLIIL(this.b) && System.currentTimeMillis() - this.q6 >= 7000) {
            s6(false);
        }
        QmiHandler.removeMessages2(this.L1, 49);
        Aweme aweme = this.b;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        }
        if (duration > PageSessionHandleDelay.DEFAULT || C21629519e6.LJJJIL(this.b)) {
            Message messageObtainMessage = this.L1.obtainMessage(49);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            messageObtainMessage.obj = this.b;
            this.L1.sendMessageDelayed(messageObtainMessage, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchExperienceOptForAlbumCardExperiment.LIZ;
        if (SearchExperienceOptForAlbumCardExperiment.LIZJ(this.b)) {
            String str = event.LIZIZ;
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                Aweme aweme2 = this.b;
                boolean z = false;
                if (aweme2 != null && event.LIZLLL == aweme2.getSearchPosition()) {
                    if (!h6() && MixSearchReRankExperiment.LIZ()) {
                        return;
                    }
                    Boolean bool = event.LJ;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2) || Intrinsics.areEqual(event.LJFF, Boolean.FALSE) || (event.LJFF == null && Intrinsics.areEqual(i6(), bool2))) {
                        z = true;
                    }
                    this.E5 = new C864690XpI(C098S.LIZ(event.LJ), true ^ z, event.LIZJ);
                }
            }
        }
    }

    public final void z6(boolean z) {
        ViewOutlineProvider viewOutlineProvider;
        if (z && !this.O6) {
            this.c7 = this.n4.getOutlineProvider();
            this.n4.setOutlineProvider(new C869560Xx9(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fc)));
            this.v6 = true;
        } else if ((this.n4.getOutlineProvider() instanceof C869560Xx9) && (viewOutlineProvider = this.c7) != null) {
            this.n4.setOutlineProvider(viewOutlineProvider);
            this.v6 = false;
        }
        this.n4.setClipToOutline(true);
    }

    private final void C6(String str) {
        String relationLabel;
        GradientDrawable gradientDrawable;
        TextView textView;
        LinearLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = (ViewGroup) this.a6.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.o);
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.Z5.getValue();
        String relationLabel2 = null;
        if (viewGroup2 != null && (textView = this.o) != null) {
            textView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("· ");
            sb.append(str);
            textView.setText(StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._12h_res_0x7f0ab63c) == null) {
                viewGroup2.addView(textView);
            }
        }
        Context context = getContext();
        if (context != null) {
            this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            Drawable background = this.M.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            }
        }
        User author = this.b.getAuthor();
        if (author != null && (relationLabel = author.getRelationLabel()) != null && relationLabel.length() != 0) {
            this.M.setVisibility(0);
            TextView textView2 = this.M;
            User author2 = this.b.getAuthor();
            if (author2 != null) {
                relationLabel2 = author2.getRelationLabel();
            }
            textView2.setText(relationLabel2);
            return;
        }
        this.M.setVisibility(8);
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        boolean z;
        Aweme aweme;
        String aid;
        String aid2;
        String aid3;
        SearchAnchorStruct searchAnchorStruct;
        super.handleMsg(message);
        if (message.what == 48) {
            z = true;
        } else {
            z = false;
        }
        String strLIZLLL = null;
        if (z) {
            Aweme aweme2 = (Aweme) message.obj;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            Aweme aweme3 = this.b;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            } else {
                aid3 = null;
            }
            if (Intrinsics.areEqual(aid2, aid3) && w6()) {
                SearchExtraStruct searchExtraStruct = this.b.getSearchExtraStruct();
                if (searchExtraStruct != null && (searchAnchorStruct = searchExtraStruct.getSearchAnchorStruct()) != null) {
                    SearchLynxViewHolder searchLynxViewHolder = this.T5;
                    if (searchLynxViewHolder != null) {
                        String schema = searchAnchorStruct.getSchema();
                        if (schema == null) {
                            schema = "";
                        }
                        String rawData = searchAnchorStruct.getRawData();
                        if (rawData == null) {
                            rawData = "";
                        }
                        searchLynxViewHolder.LIZ(new C894790Ywk(schema, rawData, this.u5, l5(), this.b, this.n4.getLayoutParams().width, 0, 0L, null, null, 1984));
                    }
                    SearchLynxViewHolder searchLynxViewHolder2 = this.T5;
                    if (searchLynxViewHolder2 != null) {
                        searchLynxViewHolder2.LJI("video_footer_show_lynx", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (message.what != 49) {
            return;
        }
        Object obj = message.obj;
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return;
        }
        String aid4 = aweme.getAid();
        Aweme aweme4 = this.b;
        if (aweme4 != null) {
            aid = aweme4.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid4, aid) || aweme.isAd() || C0Y4Z.LJFF(aweme) != 0) {
            return;
        }
        Aweme aweme5 = this.b;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        if (aweme5 == null) {
            return;
        }
        if (C21629519e6.LJJJIL(aweme5)) {
            strLIZLLL = SearchCardMobHelper.LIZLLL(aweme5);
        }
        C871920Y2h c871920Y2hLIZ = C0Y1R.LIZ(aweme5, itemMobParamLJJJIL, this.y6, strLIZLLL);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        ViewGroup viewGroupLIZIZ = DoubleSpeedPlaybackHelper.LIZIZ(aweme5, c871920Y2hLIZ, itemView, this.K);
        if (viewGroupLIZIZ == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(viewGroupLIZIZ);
        TimonTransmit.android_view_View_postDelayed(viewGroupLIZIZ, new Runnable() { // from class: X.03iP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = weakReference.get();
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }, PageSessionHandleDelay.DEFAULT);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void n3(FollowFeedLayout followFeedLayout) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.n3(followFeedLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (followFeedLayout != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.lk0);
            if (viewGroup != null) {
                this.V5 = new C865800Xr5(viewGroup, null, null, null);
                this.W5 = new C865740Xqz(viewGroup);
            }
        } else {
            viewGroup = null;
        }
        if (SearchMixLightModeUiUpdateExperiment.LIZ()) {
            ViewOnAttachStateChangeListenerC868360XvD.q2(10.0f, this.u);
            if (viewGroup != null) {
                ViewOnAttachStateChangeListenerC868360XvD.q2(10.0f, viewGroup);
            }
            if (followFeedLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.eyw);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft(), (int) 0.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ViewOnAttachStateChangeListenerC868360XvD.q2(14.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                marginLayoutParams.bottomMargin = (int) C085A.LIZ(1.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
            }
            Typeface typefaceCreate = Typeface.create("sans-serif-medium", 0);
            TextView textView = this.w;
            if (textView != null) {
                textView.setTypeface(typefaceCreate);
                this.w.setTextSize(14);
            }
            TextView textView2 = this.y;
            if (textView2 != null) {
                textView2.setTypeface(typefaceCreate);
                this.y.setTextSize(14);
            }
            TextView textView3 = this.A;
            if (textView3 != null) {
                textView3.setTypeface(typefaceCreate);
                this.A.setTextSize(14);
            }
            if (followFeedLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.otl);
            }
            ViewOnAttachStateChangeListenerC868360XvD.q2(12.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Context context;
        Context context2;
        int iD3;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        A6(this.b, newConfig);
        if (C860160Xhz.LIZ && C899050Z8q.LIZ && (context = getContext()) != null) {
            int iDip2Px = (int) UIUtils.dip2Px(context, newConfig.screenWidthDp);
            View view = this.Z;
            Integer numValueOf = Integer.valueOf(iDip2Px);
            if (view != null) {
                m2(0.0f, 0.0f, view);
                view.setPadding(view.getPaddingLeft(), (int) d.LIZ, view.getPaddingRight(), view.getPaddingBottom());
                context2 = view.getContext();
            } else {
                context2 = null;
            }
            if (context2 != null) {
                int i = SearchUiQualityUpgradeHelper.LIZ;
                iD3 = SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(context2, numValueOf, null)) / 4;
            } else {
                iD3 = d3() / 4;
            }
            View view2 = this.S;
            ImageView imageView = this.v;
            float f = d.LIZIZ;
            TextView textView = this.w;
            Boolean bool = Boolean.TRUE;
            j2(view2, iD3, imageView, f, textView, 6.0f, bool);
            j2(this.V, iD3, this.f2483X, f, this.f2484Y, 6.0f, bool);
            j2(this.R, iD3, this.x, f, this.y, 6.0f, bool);
            j2(this.T, iD3, this.z, f, this.A, 6.0f, bool);
            j2(this.f2482O, iD3, this.L, f, this.N, 6.0f, bool);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(final View v) {
        String str;
        CardLifeCycle cardLifeCycle;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        C861320Xjr c861320Xjr;
        C0Y9S c0y9s;
        String str2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme2 = this.b;
        if (aweme2 != null && aweme2.fp != null && aweme2.isBrief && (c861320Xjr = (C861320Xjr) this.U6.getValue()) != null && (c0y9s = c861320Xjr.a) != null && (str2 = this.b.fp) != null && (aweme = (Aweme) ((HashMap) c0y9s.LIZIZ).remove(str2)) != null) {
            this.b = aweme;
            this.U4.LJIILIIL(aweme);
        }
        Runnable runnable = new Runnable() { // from class: X.0XhR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                PoiWordsPresenter poiWordsPresenter;
                PoiWords poiWords;
                super/*com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder*/.onViewAttachedToWindow(v);
                this.a.J2();
                SearchLynxViewHolder searchLynxViewHolder = this.a.Q5;
                if (searchLynxViewHolder != null) {
                    searchLynxViewHolder.onViewAttachedToWindow();
                }
                SearchLynxViewHolder searchLynxViewHolder2 = this.a.R5;
                if (searchLynxViewHolder2 != null) {
                    searchLynxViewHolder2.onViewAttachedToWindow();
                }
                AbstractFeedTagLayout abstractFeedTagLayout = this.a.S5;
                if (abstractFeedTagLayout != null) {
                    abstractFeedTagLayout.LJIIIIZZ();
                }
                SearchLynxViewHolder searchLynxViewHolder3 = this.a.T5;
                if (searchLynxViewHolder3 != null) {
                    searchLynxViewHolder3.onViewAttachedToWindow();
                }
                this.a.j6();
                SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
                ViewGroup viewGroup = searchMixVideoViewHolder.C6;
                if ((viewGroup != null && viewGroup.getVisibility() == 8) || (poiWordsPresenter = searchMixVideoViewHolder.D6) == null) {
                    return;
                }
                Aweme aweme3 = searchMixVideoViewHolder.b;
                SearchExtraStruct searchExtraStruct = aweme3.getSearchExtraStruct();
                if (searchExtraStruct != null) {
                    poiWords = searchExtraStruct.getPoiWords();
                } else {
                    poiWords = null;
                }
                ItemMobParam itemMobParamLJJJIL = searchMixVideoViewHolder.LJJJIL();
                int iL5 = searchMixVideoViewHolder.l5();
                if (iL5 < 0) {
                    return;
                }
                Task.callInBackground(new ACallableS19S0301000_21(iL5, aweme3, poiWords, itemMobParamLJJJIL, 1));
                if (poiWordsPresenter.i == null || poiWords == null) {
                    return;
                }
                Task.callInBackground(new ACallableS19S0301000_21(iL5, aweme3, poiWords, itemMobParamLJJJIL, 0));
            }
        };
        Aweme aweme3 = this.b;
        if (aweme3 == null || (str = aweme3.fp) == null) {
            str = "";
        }
        C1192970h2a.LIZIZ(v, runnable, str, Boolean.TRUE);
        if (this.G6 == null) {
            this.G6 = new AObjectS159S0100000_21(this, 202);
        }
        AObjectS159S0100000_21 aObjectS159S0100000_21 = this.G6;
        if (aObjectS159S0100000_21 != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJIZL(this.O5, aObjectS159S0100000_21);
        }
        View view = (View) this.Y5.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, v, 427));
        }
        QUIManager qUIManager = this.R6;
        if (qUIManager != null && (cardLifeCycle = (CardLifeCycle) C09CR.LIZ(qUIManager, CardLifeCycle.class)) != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
    }

    public final void s6(boolean z) {
        String str;
        User author;
        if (!z && (this.p6 || PhotosService.LIZIZ.LJJIZ())) {
            return;
        }
        this.p6 = true;
        Aweme aweme = this.b;
        if (aweme == null) {
            return;
        }
        if (aweme.isAd() && C861680XkR.LIZ()) {
            LJJJIL().LJIJJLI(AFLambdaS378S0000000_20.get$arr$(85));
        }
        VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
        videoPlayFinishMobEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(this.b.getAid());
        videoPlayFinishMobEvent.LIZJ = this.p1;
        videoPlayFinishMobEvent.LJJLIIIIJ = this.x1;
        videoPlayFinishMobEvent.LJJJJJ(this.b);
        videoPlayFinishMobEvent.LJJL = this.C2;
        videoPlayFinishMobEvent.LJIJJLI = this.v2;
        videoPlayFinishMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.b);
        int followStatus = 0;
        videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
        videoPlayFinishMobEvent.LJLJL = LJJJIL().LJFF;
        videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(this.b, "video_play_finish", this.p1));
        Aweme aweme2 = this.b;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        }
        String strValueOf = String.valueOf(followStatus);
        videoPlayFinishMobEvent.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayFinishMobEvent.LJ("relation_tag", strValueOf, c8398039t);
        videoPlayFinishMobEvent.LJ("mix_pic_type", r6(), c8398039t);
        videoPlayFinishMobEvent.LJ("is_aladdin", "0", c8398039t);
        Aweme aweme3 = this.b;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        videoPlayFinishMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
        if (this.b.isAd() && C861680XkR.LIZ()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
            Intrinsics.checkNotNull(videoPlayFinishMobEvent);
            C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayFinishMobEvent, true);
        }
        if (C21629519e6.LJJJIL(this.b)) {
            Map<String, String> mapR2 = R2();
            if (mapR2 != null) {
                str = mapR2.get("search_params");
            } else {
                str = null;
            }
            videoPlayFinishMobEvent.LIZLLL("search_params", str);
        }
        videoPlayFinishMobEvent.post();
    }

    public static void D6(SearchMixVideoViewHolder searchMixVideoViewHolder) {
        boolean z;
        boolean z2;
        Aweme aweme;
        Video video;
        Video video2;
        C405220Fnx.LJ(searchMixVideoViewHolder.b);
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            Context context = searchMixVideoViewHolder.getContext();
            if (context != null) {
                DmtToast dmtToast = searchMixVideoViewHolder.N6;
                if (dmtToast != null) {
                    dmtToast.cancel();
                }
                DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, context.getResources().getText(R.string.network_unavailable).toString());
                searchMixVideoViewHolder.N6 = dmtToastMakeNeutralToast;
                if (dmtToastMakeNeutralToast != null) {
                    dmtToastMakeNeutralToast.show();
                    return;
                }
                return;
            }
            return;
        }
        Aweme aweme2 = searchMixVideoViewHolder.b;
        boolean z3 = true;
        if (aweme2 != null && aweme2.getVideo() != null) {
            PlayStatusHelper playStatusHelper = searchMixVideoViewHolder.V4;
            if (playStatusHelper != null && playStatusHelper.LIZ == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || (playStatusHelper != null && playStatusHelper.LIZ == 1)) {
                E6(searchMixVideoViewHolder, -1L);
                return;
            }
            C0YWY c0ywy = searchMixVideoViewHolder.U4;
            if (c0ywy != null && c0ywy.LJI == null && c0ywy != null) {
                c0ywy.LJIILJJIL(searchMixVideoViewHolder.q4());
            }
            if (searchMixVideoViewHolder.C1) {
                C1181120gjT.LIZ("CommonVideo", "handleVideoAbstractJump: container is paused, abort play");
                return;
            }
            PlayStatusHelper playStatusHelper2 = searchMixVideoViewHolder.V4;
            if (playStatusHelper2 == null) {
                return;
            }
            if ((playStatusHelper2.LIZ != 3 && playStatusHelper2.LIZ != 0) || (aweme = searchMixVideoViewHolder.b) == null || (video = aweme.getVideo()) == null || video.getProperPlayAddr() == null) {
                return;
            }
            searchMixVideoViewHolder.Y4 = false;
            IFollowStatisticsService iFollowStatisticsServiceLJJI = FollowStatisticsServiceImpl.LJJI();
            if (iFollowStatisticsServiceLJJI != null) {
                iFollowStatisticsServiceLJJI.LJIIJJI(searchMixVideoViewHolder.b);
            }
            Aweme aweme3 = searchMixVideoViewHolder.b;
            if (aweme3 != null && (video2 = aweme3.getVideo()) != null) {
                video2.setRationAndSourceId(searchMixVideoViewHolder.b.getAid());
            }
            C0YWY c0ywy2 = searchMixVideoViewHolder.U4;
            if (c0ywy2 != null) {
                c0ywy2.LJIILJJIL(searchMixVideoViewHolder.q4());
            }
            E6(searchMixVideoViewHolder, -1L);
            C0YWY c0ywy3 = searchMixVideoViewHolder.U4;
            if (c0ywy3 != null) {
                c0ywy3.LJIIJ();
            }
            searchMixVideoViewHolder.I4();
            p pVarF3 = searchMixVideoViewHolder.f3();
            if (pVarF3 == null) {
                return;
            }
            pVarF3.LIZIZ = 4;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleVideoAbstractJump: aweme is null = ");
        if (searchMixVideoViewHolder.b == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", video is null = ");
        Aweme aweme4 = searchMixVideoViewHolder.b;
        if (aweme4 != null && aweme4.getVideo() != null) {
            z3 = false;
        }
        sb.append(z3);
        C1181120gjT.LIZ("CommonVideo", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        boolean z;
        CardLifeCycle cardLifeCycle;
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        FragmentActivity fragmentActivity;
        C0Y9S c0y9s;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        f3();
        SearchLynxViewHolder searchLynxViewHolder = this.Q5;
        if (searchLynxViewHolder != null) {
            searchLynxViewHolder.onViewDetachedFromWindow();
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.R5;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.onViewDetachedFromWindow();
        }
        AbstractFeedTagLayout abstractFeedTagLayout = this.S5;
        if (abstractFeedTagLayout != null) {
            abstractFeedTagLayout.LJIIIZ();
        }
        SearchLynxViewHolder searchLynxViewHolder3 = this.T5;
        if (searchLynxViewHolder3 != null) {
            searchLynxViewHolder3.onViewDetachedFromWindow();
        }
        QmiHandler.removeMessages2(this.L1, 48);
        QmiHandler.removeMessages2(this.L1, 49);
        if (C0G0D.LIZLLL(g6())) {
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
            if (searchSlidesPhotosAlbum != null) {
                searchSlidesPhotosAlbum.LJIIIIZZ();
            }
            C1660070tBy c1660070tBy = this.l6;
            if (c1660070tBy != null) {
                c1660070tBy.LJIIIZ();
            }
        }
        C864690XpI c864690XpI = this.E5;
        boolean z2 = true;
        if (c864690XpI != null) {
            z = c864690XpI.LIZIZ;
        } else {
            z = true;
        }
        if (!z) {
            SearchProgressBar searchProgressBar = this.o6;
            if (searchProgressBar != null) {
                int childCount = searchProgressBar.getChildCount();
                for (int i = 1; i < childCount; i++) {
                    SearchProgressBarItem searchProgressBarItemLIZ = searchProgressBar.LIZ(i);
                    if (searchProgressBarItemLIZ != null) {
                        searchProgressBarItemLIZ.LIZIZ(0.0f, false, false);
                    }
                }
            }
        } else {
            SearchProgressBar searchProgressBar2 = this.o6;
            if (searchProgressBar2 != null) {
                searchProgressBar2.LIZJ();
            }
        }
        AObjectS159S0100000_21 aObjectS159S0100000_21 = this.G6;
        if (aObjectS159S0100000_21 != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJJZI(aObjectS159S0100000_21);
        }
        if (this.x6) {
            C861320Xjr c861320Xjr = (C861320Xjr) this.U6.getValue();
            if (c861320Xjr != null && (c0y9s = c861320Xjr.a) != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                c0y9s.LIZIZ(itemView);
            }
            this.x6 = false;
        }
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.hide();
        }
        if (TextUtils.equals(this.p1, "general_search")) {
            Context context = getContext();
            Aweme aweme = this.b;
            m mVar = this.j5;
            if (aweme == null || !aweme.isSeriesAweme()) {
                z2 = false;
            }
            if (z2 && SearchPlayletOptExperiment.INSTANCE.getConfig().getNeedContinuePlay() && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragmentActivity).get(FeedItemFragmentVM.class);
                if (mVar != null) {
                    feedItemFragmentVM.getPlayletBarClickLiveData().removeObserver(mVar);
                }
            }
            this.j5 = null;
        }
        QUIManager qUIManager = this.R6;
        if (qUIManager != null && (cardLifeCycle = (CardLifeCycle) C09CR.LIZ(qUIManager, CardLifeCycle.class)) != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    @Override // X.C868340XvB
    public final void y4(String buttonType) {
        int i;
        int i2;
        int size;
        String str;
        int i3;
        String contentText;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        int iLIZ = C860320XiF.LIZ(this.b);
        int i4 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (C21629519e6.LJJJJI(this.b)) {
            VideoAbstract videoAbstract = this.b.videoAbstract;
            ShortAnswer shortAnswer = null;
            if (videoAbstract != null) {
                shortAnswer = videoAbstract.getShortAnswer();
            }
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(l5()));
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJZ(SearchCardMobHelper.LIZLLL(this.b));
            if (this.z6) {
                buttonType = "click_container";
            }
            searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
            List<ImageUrlStruct> list = this.b.images;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(this.b, "search_result_click", LJJJIL().LJII, LJJJIL()));
            SearchResultClickMobEvent searchResultClickMobEvent = searchResultClickMobEventLIZIZ;
            searchResultClickMobEvent.LJJIJIL(this.b.getAid());
            String authorUid = this.b.getAuthorUid();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEvent.LJ("author_id", authorUid, c8398039t);
            MentionTextView mentionTextView = this.u;
            Intrinsics.checkNotNull(mentionTextView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView");
            if (((MaxLinesEllipsizeEndTextView) mentionTextView).getMisLongDesc()) {
                str = "long_text";
            } else {
                str = "short_text";
            }
            searchResultClickMobEvent.LJ("with_feature", str, c8398039t);
            searchResultClickMobEvent.LJ("mix_pic_type", r6(), c8398039t);
            searchResultClickMobEvent.LJ("is_red", String.valueOf(i2), c8398039t);
            searchResultClickMobEvent.LJ("is_bold", String.valueOf(i), c8398039t);
            searchResultClickMobEvent.LJ("video_tag", C874000YAh.LJ(this.b), c8398039t);
            Aweme aweme = this.b;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            searchResultClickMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme));
            if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            String strValueOf = String.valueOf(i3 ^ 1);
            searchResultClickMobEvent.getClass();
            searchResultClickMobEvent.LJ("has_topic_sentence", strValueOf, c8398039t);
            if (shortAnswer == null) {
                i4 = 0;
            }
            searchResultClickMobEvent.LJ("is_search_selected", String.valueOf(i4), c8398039t);
            searchResultClickMobEvent.post();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013b  */
    /* JADX WARN: Type inference failed for: r0v265 */
    /* JADX WARN: Type inference failed for: r0v266, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v293 */
    /* JADX WARN: Type inference failed for: r1v24, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v52, types: [android.widget.TextView, com.ss.android.ugc.aweme.views.MentionTextView] */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, android.widget.TextView, com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q6(int r24) {
        /*
            Method dump skipped, instructions count: 1970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.q6(int):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayStop(String str, JSONObject playinfo) {
        Intrinsics.checkNotNullParameter(playinfo, "playinfo");
        super.onPlayStop(str, playinfo);
        InterfaceC859950Xhe interfaceC859950Xhe = this.w6;
        if (interfaceC859950Xhe != null) {
            interfaceC859950Xhe.LIZ();
        }
    }

    public final void M5(boolean z, boolean z2) {
        if (C21629519e6.LJJJIL(this.b)) {
            this.H6 = 0;
        } else if (VideoAbstractAutoOpenPanelExperiment.LIZ(z) || z2) {
            this.H6 = 1;
        }
        n6();
    }

    public final void N5(boolean z, boolean z2) {
        boolean z3 = false;
        if (C21629519e6.LJJJIL(this.b)) {
            this.L6 = false;
        } else if (C870840XzD.LIZ(this.b)) {
            if (VideoSummaryAutoOpenPanelAB.LIZ(z) || z2) {
                z3 = true;
            }
            this.L6 = z3;
        }
        n6();
    }

    public final void O5(boolean z, boolean z2) {
        boolean z3 = false;
        if (C21629519e6.LJJJIL(this.b)) {
            this.K6 = false;
        } else if (C860300XiD.LIZ(this.b)) {
            if (VideoSummaryAutoOpenPanelAB.LIZ(z) || z2) {
                z3 = true;
            }
            this.K6 = z3;
        }
        n6();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public void y3(View view, TextExtraStruct textExtraStruct) {
        if (textExtraStruct != null && textExtraStruct.getType() == 65289) {
            D6(this);
            MentionTextView mentionTextView = this.u;
            Intrinsics.checkNotNull(mentionTextView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView");
            l6("click_time", ((MaxLinesEllipsizeEndTextView) mentionTextView).getMisLongDesc());
            return;
        }
        super.y3(view, textExtraStruct);
    }

    public static void t6(TextView textView, Integer num) {
        boolean z;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.white));
        if (num != null && num.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C866530XsG.LIZ(textView, true);
            Drawable background = textView.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618ac));
                gradientDrawable2.setCornerRadius(C850710XIs.LIZIZ(3));
                return;
            }
            return;
        }
        Drawable background2 = textView.getBackground();
        if (!(background2 instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background2) == null) {
            return;
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0618ab));
    }

    public static final void E6(SearchMixVideoViewHolder searchMixVideoViewHolder, long j) {
        VideoAbstract videoAbstract;
        int duration;
        long jumpTime = j;
        Aweme aweme = searchMixVideoViewHolder.b;
        if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (jumpTime == -1) {
                jumpTime = videoAbstract.getJumpTime();
            }
            if (duration > 0) {
                long j2 = duration;
                if (jumpTime < j2) {
                    float f = (jumpTime * 100.0f) / duration;
                    C0YWY c0ywy = searchMixVideoViewHolder.U4;
                    if (c0ywy != null) {
                        c0ywy.LJIIL(f);
                    }
                    VideoPlayerProgressbar videoPlayerProgressbar = searchMixVideoViewHolder.t4;
                    if (videoPlayerProgressbar != null) {
                        videoPlayerProgressbar.setProgress((int) ((f * videoPlayerProgressbar.getMax()) / 100));
                    }
                    searchMixVideoViewHolder.LLJJIJIIJIL(new C871930Y2i(11, j2, jumpTime));
                }
            }
            Context context = searchMixVideoViewHolder.getContext();
            if (context != null) {
                DmtToast dmtToast = searchMixVideoViewHolder.N6;
                if (dmtToast != null) {
                    dmtToast.cancel();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) context.getResources().getText(R.string.__res_0x7f111c79));
                sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) jumpTime), false));
                DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb));
                searchMixVideoViewHolder.N6 = dmtToastMakeNeutralToast;
                if (dmtToastMakeNeutralToast != null) {
                    dmtToastMakeNeutralToast.show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A6(com.ss.android.ugc.aweme.feed.model.Aweme r10, android.content.res.Configuration r11) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder.A6(com.ss.android.ugc.aweme.feed.model.Aweme, android.content.res.Configuration):void");
    }

    public final void K5(boolean z, boolean z2) throws JSONException {
        boolean z3;
        boolean z4;
        KeepSurfaceTextureView keepSurfaceTextureView;
        C1675830tbO c1675830tbOLIZ = C860260Xi9.LIZ(getContext());
        if (c1675830tbOLIZ != null) {
            c1675830tbOLIZ.LIZIZ = this.b;
            String str = LJJJIL().LJIIL;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_id", LJJJIL().LJIIL);
            jSONObject.put("search_result_id", this.b.getAid());
            jSONObject.put("search_keyword", LJJJIL().LJFF);
            jSONObject.put("enter_from", "general_search");
            jSONObject.put("is_fullscreen", ProfileManager.VERSION);
            Surface surface = null;
            C1675830tbO.LJFF(c1675830tbOLIZ, "general_search", "click", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 1424, str, null, BalanceExecutionNormalLow.ID);
            Boolean bool = Boolean.TRUE;
            C1675830tbO.LJ(c1675830tbOLIZ, bool, bool, null, bool, null, null, null, null, 244);
            int iV5 = V5();
            IPlayerManager iPlayerManagerQ4 = null;
            if (this.b.isAd() && (keepSurfaceTextureView = this.o4) != null) {
                surface = keepSurfaceTextureView.getSurface();
            }
            if (B5()) {
                iPlayerManagerQ4 = q4();
            }
            c1675830tbOLIZ.LJIILLIIL = iV5;
            c1675830tbOLIZ.LJIJI = iPlayerManagerQ4;
            c1675830tbOLIZ.LJIJJ = surface;
            String str2 = this.p1;
            if (Intrinsics.areEqual(str2, "general_search") && z) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (Intrinsics.areEqual(this.p1, "general_search") && z2) {
                z4 = true;
            } else {
                z4 = false;
            }
            C1675830tbO.LIZIZ(c1675830tbOLIZ, str2, z3, z4, false, null, 24);
        }
        if (SearchAlbumStyleAB.LIZJ()) {
            Lazy lazy = SearchAlbumOuterSilence.LIZ;
            if (SearchAlbumOuterSilence.LIZ(this.b) && SearchAlbumTitleAction.LIZIZ() && SearchAlbumJumpStyleAB.LIZ()) {
                SearchAlbumOuterSilence.LIZIZ = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder
    public final boolean q5(float f, float f2) {
        Integer num;
        IPlayerManager iPlayerManager = this.U4.LJI;
        if (iPlayerManager != null && iPlayerManager.isPlaying()) {
            String strLIZLLL = null;
            if (this instanceof C864950Xpi) {
                num = 24;
            } else if (C21629519e6.LJJJIL(this.b)) {
                num = 17;
            } else if (this.P6) {
                num = 16;
            } else {
                num = null;
            }
            Aweme aweme = this.b;
            LongPressLayout longPressLayout = this.K;
            C0YWY c0ywy = this.U4;
            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.k6;
            C1660070tBy c1660070tBy = this.l6;
            ItemMobParam itemMobParamLJJJIL = LJJJIL();
            if (C21629519e6.LJJJIL(aweme)) {
                strLIZLLL = SearchCardMobHelper.LIZLLL(aweme);
            }
            if (aweme != null && longPressLayout != null && num != null && c0ywy != null) {
                C871920Y2h c871920Y2hLIZ = C0Y1R.LIZ(aweme, itemMobParamLJJJIL, this.y6, strLIZLLL);
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                if (!DoubleSpeedPlaybackHelper.LJIIIIZZ(f, f2, c0ywy, searchSlidesPhotosAlbum, c1660070tBy, aweme, c871920Y2hLIZ, longPressLayout, itemView, num.intValue(), new InterfaceC860180Xi1() { // from class: X.0Xhs
                    @Override // X.InterfaceC860180Xi1
                    public final void LIZ(boolean z) {
                        LongPressLayoutForSlidesPhotos longPressLayoutForSlidesPhotos;
                        LongPressLayout longPressLayout2 = this.LIZ.K;
                        Boolean boolValueOf = null;
                        if (longPressLayout2 instanceof LongPressLayoutForSlidesPhotos) {
                            longPressLayoutForSlidesPhotos = (LongPressLayoutForSlidesPhotos) longPressLayout2;
                            if (longPressLayoutForSlidesPhotos != null) {
                                longPressLayoutForSlidesPhotos.setDispatchTouchEventToTargetView(!z);
                            }
                        } else {
                            longPressLayoutForSlidesPhotos = null;
                        }
                        if (z && longPressLayoutForSlidesPhotos != null) {
                            longPressLayoutForSlidesPhotos.LIZIZ();
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[speedOn] dispatchTouchEventToTargetView:");
                        if (longPressLayoutForSlidesPhotos != null) {
                            boolValueOf = Boolean.valueOf(longPressLayoutForSlidesPhotos.getDispatchTouchEventToTargetView());
                        }
                        sb.append(boolValueOf);
                        StringBuilderCache.release(sb);
                    }
                })) {
                    C871920Y2h c871920Y2hLIZ2 = C0Y1R.LIZ(aweme, itemMobParamLJJJIL, this.y6, strLIZLLL);
                    View itemView2 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    if (C871860Y2b.LIZJ(f, f2, c0ywy, aweme, c871920Y2hLIZ2, longPressLayout, itemView2, num.intValue(), new InterfaceC860190Xi2() { // from class: X.0Xht
                        @Override // X.InterfaceC860190Xi2
                        public final void LIZ(boolean z) {
                            LongPressLayoutForSlidesPhotos longPressLayoutForSlidesPhotos;
                            LongPressLayout longPressLayout2 = this.LIZ.K;
                            Boolean boolValueOf = null;
                            if (longPressLayout2 instanceof LongPressLayoutForSlidesPhotos) {
                                longPressLayoutForSlidesPhotos = (LongPressLayoutForSlidesPhotos) longPressLayout2;
                                if (longPressLayoutForSlidesPhotos != null) {
                                    longPressLayoutForSlidesPhotos.setDispatchTouchEventToTargetView(!z);
                                }
                            } else {
                                longPressLayoutForSlidesPhotos = null;
                            }
                            if (z && longPressLayoutForSlidesPhotos != null) {
                                longPressLayoutForSlidesPhotos.LIZIZ();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[speedOn] dispatchTouchEventToTargetView:");
                            if (longPressLayoutForSlidesPhotos != null) {
                                boolValueOf = Boolean.valueOf(longPressLayoutForSlidesPhotos.getDispatchTouchEventToTargetView());
                            }
                            sb.append(boolValueOf);
                            StringBuilderCache.release(sb);
                        }
                    })) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l6(String buttonType, boolean z) {
        int i;
        int i2;
        ShortAnswer shortAnswer;
        int i3;
        int i4;
        int i5;
        Integer numValueOf;
        String contentText;
        String answerText;
        int size;
        int i6;
        int i7;
        String contentText2;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        int iLIZ = C860320XiF.LIZ(this.b);
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        VideoAbstract videoAbstract = this.b.videoAbstract;
        if (videoAbstract != null) {
            shortAnswer = videoAbstract.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        String str = "long_text";
        if (C21629519e6.LJJJIL(this.b)) {
            SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
            searchResultClickMobEventLIZIZ.LJJIFFI(this.b.getAuthorUid());
            searchResultClickMobEventLIZIZ.LJLLI("0");
            searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(l5()));
            searchResultClickMobEventLIZIZ.LJJIJIL(this.b.getAid());
            searchResultClickMobEventLIZIZ.LJZ(SearchCardMobHelper.LIZLLL(this.b));
            List<ImageUrlStruct> list = this.b.images;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
            searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
            searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(this.b, "search_result_click", LJJJIL().LJII, LJJJIL()));
            if (!z) {
                str = "short_text";
            }
            searchResultClickMobEventLIZIZ.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchResultClickMobEventLIZIZ.LJ("with_feature", str, c8398039t);
            searchResultClickMobEventLIZIZ.LJ("author_id", this.b.getAuthorUid(), c8398039t);
            searchResultClickMobEventLIZIZ.LJ("mix_pic_type", r6(), c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_red", String.valueOf(i2), c8398039t);
            searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
            if (shortAnswer != null && (contentText2 = shortAnswer.getContentText()) != null && contentText2.length() != 0) {
                i6 = 0;
            } else {
                i6 = 1;
            }
            searchResultClickMobEventLIZIZ.LJ("has_topic_sentence", String.valueOf(i6 ^ 1), c8398039t);
            if (shortAnswer == null) {
                i7 = 0;
            } else {
                i7 = 1;
            }
            searchResultClickMobEventLIZIZ.LJ("is_search_selected", String.valueOf(i7), c8398039t);
            searchResultClickMobEventLIZIZ.LJ("video_tag", C874000YAh.LJ(this.b), c8398039t);
            Aweme aweme = this.b;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            searchResultClickMobEventLIZIZ.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme));
            searchResultClickMobEventLIZIZ.post();
            return;
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ2 = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ2.LJJIFFI(this.b.getAuthorUid());
        searchResultClickMobEventLIZIZ2.LJLLI("0");
        searchResultClickMobEventLIZIZ2.LJJLIIJ(Integer.valueOf(l5()));
        searchResultClickMobEventLIZIZ2.LJJIJIL(this.b.getAid());
        searchResultClickMobEventLIZIZ2.LJJI("button_type", buttonType);
        searchResultClickMobEventLIZIZ2.appendExtraParams(C0YR2.LJ(this.b, "search_result_click", LJJJIL().LJII, LJJJIL()));
        if (!z) {
            str = "short_text";
        }
        searchResultClickMobEventLIZIZ2.getClass();
        C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
        searchResultClickMobEventLIZIZ2.LJ("with_feature", str, c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("author_id", this.b.getAuthorUid(), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("mix_pic_type", r6(), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("has_abstract", C863290Xn2.LIZ(this.b), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("has_summary", C874000YAh.LJII(this.b), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("has_fullsummary", C874000YAh.LJFF(this.b), c8398039t2);
        if (shortAnswer != null && (answerText = shortAnswer.getAnswerText()) != null && answerText.length() != 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        searchResultClickMobEventLIZIZ2.LJ("has_summary_answer", String.valueOf(i3 ^ 1), c8398039t2);
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i4 = 1;
            i5 = 0;
        } else {
            i4 = 1;
            i5 = 1;
        }
        searchResultClickMobEventLIZIZ2.LJ("has_topic_sentence", String.valueOf(i5 ^ 1), c8398039t2);
        if (shortAnswer == null) {
            i4 = 0;
        }
        searchResultClickMobEventLIZIZ2.LJ("is_search_selected", String.valueOf(i4), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("is_red", String.valueOf(i2), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("is_bold", String.valueOf(i), c8398039t2);
        VideoAbstract videoAbstract2 = this.b.videoAbstract;
        if (videoAbstract2 != null) {
            numValueOf = Integer.valueOf(videoAbstract2.getSectionsType());
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ2.LJ("has_part", String.valueOf(numValueOf), c8398039t2);
        searchResultClickMobEventLIZIZ2.LJ("video_tag", C874000YAh.LJ(this.b), c8398039t2);
        Aweme aweme2 = this.b;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        searchResultClickMobEventLIZIZ2.appendExtraParams(SearchCardMobHelper.LIZ(itemView2, aweme2));
        searchResultClickMobEventLIZIZ2.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayProgressChange(String str, long j, long j2) {
        C865370XqO c865370XqO;
        QLiveData<C860980XjJ> qLiveData;
        super.onPlayProgressChange(str, j, j2);
        this.u6.setValue(new MusicProgressParams(str, j, j2));
        SearchChapterView searchChapterView = this.E6;
        if (searchChapterView != null) {
            searchChapterView.getRepository().LIZJ(j);
        }
        C1693360u3f.LJIIJ(this.p1, this.b, null, j);
        QUIManager qUIManager = this.c5;
        if (qUIManager != null && (c865370XqO = (C865370XqO) C09CR.LIZ(qUIManager, C865370XqO.class)) != null && (qLiveData = c865370XqO.g) != null) {
            qLiveData.postValue(new C860980XjJ(str, j, j2));
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLILL(int i, BaseFlowFeed data, Map<Object, Set<String>> dirtyFields) {
        Video video;
        SearchExtraStruct searchExtraStruct;
        Video video2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        System.currentTimeMillis();
        GsonKt gsonKt = GsonKt.INSTANCE;
        if (gsonKt.isFieldDirty(dirtyFields, data.getAweme(), AFLambdaS356S0000000_4.get$arr$(227))) {
            this.b = data.getAweme();
            r2();
            L2();
            return;
        }
        super.LLILL(i, data, dirtyFields);
        Aweme aweme = data.getAweme();
        if (aweme != null) {
            video = aweme.getVideo();
        } else {
            video = null;
        }
        if (gsonKt.isFieldDirty(dirtyFields, video, (SearchMixVideoViewHolder$patchUpdateVideo$1) new Function1<Set<? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder$patchUpdateVideo$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Set<? extends String> set) {
                Set<? extends String> it = set;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.contains("tags"));
            }
        })) {
            H5();
        }
        Aweme aweme2 = data.getAweme();
        if (aweme2 != null) {
            searchExtraStruct = aweme2.getSearchExtraStruct();
        } else {
            searchExtraStruct = null;
        }
        boolean zIsFieldDirty = gsonKt.isFieldDirty(dirtyFields, searchExtraStruct, AFLambdaS360S0000000_8.get$arr$(189));
        Aweme aweme3 = data.getAweme();
        if (aweme3 != null) {
            video2 = aweme3.getVideo();
        } else {
            video2 = null;
        }
        boolean zIsFieldDirty2 = gsonKt.isFieldDirty(dirtyFields, video2, (SearchMixVideoViewHolder$patchUpdateAnchorView$videoSizeDirty$1) new Function1<Set<? extends String>, Boolean>() { // from class: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder$patchUpdateAnchorView$videoSizeDirty$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Set<? extends String> set) {
                boolean z;
                Set<? extends String> it = set;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!it.contains("width") && !it.contains("height")) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        if (zIsFieldDirty) {
            F5();
            if (!SearchVideoCardPerformanceOptimize.LIZ()) {
                G5();
            }
        }
        if (zIsFieldDirty2) {
            A6(this.b, null);
        }
    }

    public static CharSequence Z5(CharSequence charSequence, TextPaint textPaint, int i, int i2) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, ((SpannableStringBuilder) charSequence).length(), textPaint, i);
        Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
        builderObtain.setMaxLines(i2);
        builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL);
        builderObtain.setEllipsize(TextUtils.TruncateAt.END);
        StaticLayout staticLayoutBuild = builderObtain.build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        CharSequence text = staticLayoutBuild.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        return text;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final boolean p3(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3, Context context) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C21629519e6.LJJJIL(this.b)) {
            if (motionEvent == null || motionEvent2 == null || motionEvent3 == null) {
                return false;
            }
            int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
            int i = scaledDoubleTapSlop * scaledDoubleTapSlop;
            long eventTime = motionEvent3.getEventTime() - motionEvent2.getEventTime();
            if (eventTime > ViewConfiguration.getDoubleTapTimeout() || eventTime < 40 || r.LIZIZ(motionEvent, motionEvent2, context)) {
                return false;
            }
            if (SearchExperienceOptForAlbumCardExperiment.LIZIZ() && (aweme = this.b) != null) {
                boolean zLJJJIL = C21629519e6.LJJJIL(aweme);
                boolean zIsAd = aweme.isAd();
                if (zLJJJIL && !zIsAd) {
                    return false;
                }
            }
            int x = ((int) motionEvent.getX()) - ((int) motionEvent3.getX());
            int y = ((int) motionEvent.getY()) - ((int) motionEvent3.getY());
            if ((x * x) + (y * y) >= i) {
                return false;
            }
            return true;
        }
        return r.LIZ(motionEvent, motionEvent2, motionEvent3, context);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        String str;
        BtmPageInfo btmPageInfo;
        String pageId;
        boolean z;
        System.currentTimeMillis();
        if (aweme != null) {
            if (SearchMixVideoCardUiStyleExperiment.LIZLLL && ((SearchUiQualityNativeCardExperiment.LIZ() || !C21629519e6.LJJJIL(aweme)) && !(this instanceof C864950Xpi) && !PadCommonServiceImpl.LIZJ().isPad())) {
                z = true;
            } else {
                z = false;
            }
            this.O6 = z;
            this.P6 = !C21629519e6.LJJJIL(aweme);
        }
        if (!SearchVideoCardPerformanceOptimize.LIZ()) {
            Lazy lazy = SearchCardDelayExperiment.LIZIZ;
            if (((SearchCardDelayConfig) lazy.getValue()).getVideoCardDelay() > 0) {
                Thread.sleep(((SearchCardDelayConfig) lazy.getValue()).getVideoCardDelay());
            }
        }
        super.t2(aweme, list, list2, interfaceC868510XvS);
        LJJJIL().LJIJJLI(AFLambdaS377S0000000_19.get$arr$(303));
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        Fragment fragment = this.O5;
        Map<String, String> mapLIZIZ = null;
        if (fragment != null && (btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(PageFinder.via(fragment))) != null && (pageId = btmPageInfo.getPageId()) != null) {
            mapLIZIZ = SearchCardMobHelper.LIZIZ(aweme, pageId);
        }
        itemMobParamLJJJIL.LJJLJ = mapLIZIZ;
        Map<String, String> mapR2 = R2();
        if (mapR2 != null && (str = mapR2.get("search_params")) != null) {
            LJJJIL().LJIILIIL = str;
        }
        H5();
        C865740Xqz c865740Xqz = this.W5;
        if (c865740Xqz != null) {
            c865740Xqz.LIZLLL();
            c865740Xqz.LIZ(this.b, this.V5, new ACListenerS58S0100000_21(this, 42));
        }
        this.A6 = false;
        C860200Xi3 c860200Xi3 = this.X6;
        if (c860200Xi3 != null) {
            c860200Xi3.LIZ((C861320Xjr) this.U6.getValue(), aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v54, types: [X.0Xhb] */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.0Xhi] */
    public SearchMixVideoViewHolder(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q, SearchRecomWordModel searchRecomWordModel) {
        super(view, interfaceC872300Y3t, a0Var, interfaceC872790Y5q);
        Intrinsics.checkNotNullParameter(view, "view");
        this.K5 = view;
        this.L5 = searchRecomWordModel;
        this.M5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 421));
        this.N5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 427));
        this.P5 = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(272));
        this.U5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 420));
        this.X5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 419));
        this.Y5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 418));
        this.Z5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 417));
        this.a6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 416));
        this.b6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 422));
        this.c6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 415));
        this.d6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 424));
        this.e6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.oe4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xdx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f6 = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4g2_res_0x7f0ac5c5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i6 = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s_1_res_0x7f0a7f1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.m6 = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.r6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s_z_res_0x7f0a7f1c);
        this.u6 = new MutableLiveData<>();
        this.y6 = "videoinfo";
        this.T6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 414));
        this.U6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 423));
        this.V6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 428));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.X6 = C860210Xi4.LIZ(itemView, new InterfaceC860220Xi5() { // from class: X.0Xhh
            @Override // X.InterfaceC860220Xi5
            public final void LIZ() {
                this.LIZ.x6 = true;
            }
        }, new InterfaceC872350Y3y<Aweme>() { // from class: X.0XhS
            @Override // X.InterfaceC872350Y3y
            public final void LJI(Aweme aweme) {
                Aweme data = aweme;
                Intrinsics.checkNotNullParameter(data, "data");
                SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
                searchMixVideoViewHolder.b = data;
                searchMixVideoViewHolder.U4.LJIILIIL(data);
                SearchMixVideoViewHolder searchMixVideoViewHolder2 = this.a;
                searchMixVideoViewHolder2.x6 = false;
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = searchMixVideoViewHolder2.k6;
                if (searchSlidesPhotosAlbum != null) {
                    searchSlidesPhotosAlbum.LJIILJJIL(data);
                }
                C1660070tBy c1660070tBy = this.a.l6;
                if (c1660070tBy != null) {
                    c1660070tBy.LJIJ(data);
                }
            }
        });
        this.Y6 = new C861260Xjl();
        this.a7 = new Observer() { // from class: X.03C4
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        };
        this.b7 = new C1163630gHG<>(new ALambdaS958S0100000_21(this, 15));
        C0YHO.d.LIZ(this);
        this.d7 = new IProgressCallback() { // from class: X.0Xhb
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
            }

            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
                boolean z2;
                SearchMixVideoViewHolder searchMixVideoViewHolder = this.a;
                SearchProgressBar searchProgressBar = searchMixVideoViewHolder.o6;
                if (searchProgressBar != null) {
                    float f3 = f2 / 100;
                    if (!z && !searchMixVideoViewHolder.S5()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    searchProgressBar.LIZIZ(i, f3, j, z2);
                }
            }
        };
        this.e7 = new IHorizonProgressEnable() { // from class: X.0Xhi
            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkRepeatEnabled() {
                return true;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final boolean checkTaskEnable() {
                return true;
            }

            @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
            public final Boolean checkNextEnabled() {
                return Boolean.TRUE;
            }
        };
    }
}
