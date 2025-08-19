package kotlin.jvm.internal;

import X.AbstractC1388270m7a;
import X.C0R3E;
import X.C0R65;
import X.C0R66;
import X.C0S1H;
import X.C0T3C;
import X.C0TFJ;
import X.C1113820eyv;
import X.C1149180ftx;
import X.C1361190lPu;
import X.C1365340lWb;
import X.C1368830lcE;
import X.C1369030lcY;
import X.C1371290lgC;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1375900lnd;
import X.C1375910lne;
import X.C1375920lnf;
import X.C1375960lnj;
import X.C1375970lnk;
import X.C1378210lrM;
import X.C1378240lrP;
import X.C1379580ltZ;
import X.C1385760m3X;
import X.C1385790m3a;
import X.C1385800m3b;
import X.C1385820m3d;
import X.C1385830m3e;
import X.C1387210m5s;
import X.C1388290m7c;
import X.C1388460m7t;
import X.C1394930mIK;
import X.C1394970mIO;
import X.C1406180maT;
import X.C1ATL;
import X.C734060Sk5;
import X.InterfaceC1369020lcX;
import X.InterfaceC1378410lrg;
import X.InterfaceC1379550ltW;
import X.InterfaceC1400690mRc;
import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.Build;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.alligator.tools.now.camera.NowCameraFragment;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.business.gamegift.GameGiftNewServiceImpl;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.editSticker.timeedit.CustomTimer$1$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.filterbox.FilterBoxListView;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.infoSticker.CustomStickerUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleEditLayout;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextStyleEditLayout$initView$1$2$1;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ShortVideoCommonParams;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.repository.internals.fetcher.EffectWithMusicDownloadListener;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.CoverNewTextStyleEditLayout;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.CoverNewTextStyleEditLayout$initView$1$2;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectTabView;
import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent;
import com.ss.android.ugc.aweme.tools.infini.erase.model.EraseOperateNodeKt;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot;
import com.ss.android.ugc.aweme.videoquality.evaluation.screen.VQEvaluationScreenShot$startScreenShot$1;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import io.reactivex.ObservableEmitter;
import io.reactivex.SingleEmitter;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes24.dex */
public class ALambdaS303S0300000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS303S0300000_29(C1371380lgL c1371380lgL, C1371380lgL c1371380lgL2, Map<String, Typeface> map, ObservableEmitter<Triple<C1371380lgL, Typeface, String>> observableEmitter) {
        super(0);
        this.$t = observableEmitter;
        this.l0 = c1371380lgL;
        this.l2 = c1371380lgL2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(C1378210lrM c1378210lrM, C1378240lrP c1378240lrP, C1113820eyv c1113820eyv, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1378210lrM;
        this.l2 = c1378240lrP;
        this.l0 = c1113820eyv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(C1394930mIK c1394930mIK, C1394970mIO c1394970mIO, AbsToolbarItemConfiguration absToolbarItemConfiguration, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1394930mIK;
        this.l1 = c1394970mIO;
        this.l0 = absToolbarItemConfiguration;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(View view, View view2, InterfaceC1400690mRc interfaceC1400690mRc, int i) {
        super(0);
        this.$t = i;
        this.l2 = view;
        this.l1 = view2;
        this.l0 = interfaceC1400690mRc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(FragmentActivity fragmentActivity, FavoriteGenericEffectTabView favoriteGenericEffectTabView, GenericEffectDependency$Required genericEffectDependency$Required, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = favoriteGenericEffectTabView;
        this.l1 = genericEffectDependency$Required;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(Lifecycle.Event event, C1387210m5s c1387210m5s, CustomTimer$1$1 customTimer$1$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = event;
        this.l1 = c1387210m5s;
        this.l2 = customTimer$1$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(Scene scene, KClass kClass, KClass kClass2, int i) {
        super(0);
        this.$t = i;
        this.l0 = scene;
        this.l1 = kClass;
        this.l2 = kClass2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(GameGiftNewServiceImpl gameGiftNewServiceImpl, GameGiftNewServiceImpl.FloatBallShowingState floatBallShowingState, C1365340lWb c1365340lWb, int i) {
        super(0);
        this.$t = i;
        this.l2 = gameGiftNewServiceImpl;
        this.l1 = floatBallShowingState;
        this.l0 = c1365340lWb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(FeedPlayerContext feedPlayerContext, Aweme aweme, MemoriesPlayerView memoriesPlayerView, int i) {
        super(0);
        this.$t = i;
        this.l1 = feedPlayerContext;
        this.l0 = aweme;
        this.l2 = memoriesPlayerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(FilterBoxListView.DetailAdapter.ViewHolder viewHolder, FilterBoxListView.DetailAdapter detailAdapter, FilterBoxListView filterBoxListView, int i) {
        super(0);
        this.$t = i;
        this.l0 = viewHolder;
        this.l1 = detailAdapter;
        this.l2 = filterBoxListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(FilterView filterView, FilterBean filterBean, FilterState filterState, int i) {
        super(0);
        this.$t = i;
        this.l1 = filterView;
        this.l0 = filterBean;
        this.l2 = filterState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(EffectWithMusicDownloadListener effectWithMusicDownloadListener, Effect effect, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l2 = effectWithMusicDownloadListener;
        this.l1 = effect;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(MyStickerListView myStickerListView, MyStickerListView.CustomStickerEntranceViewHolder customStickerEntranceViewHolder, CustomSticker customSticker, int i) {
        super(0);
        this.$t = i;
        this.l1 = myStickerListView;
        this.l2 = customStickerEntranceViewHolder;
        this.l0 = customSticker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS303S0300000_29(NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent, NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent2, C734060Sk5 c734060Sk5, SingleEmitter<Boolean> singleEmitter) {
        super(0);
        this.$t = singleEmitter;
        this.l2 = newInfiniSubtitleViewComponent;
        this.l1 = newInfiniSubtitleViewComponent2;
        this.l0 = c734060Sk5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, C1379580ltZ c1379580ltZ, CustomSticker customSticker, int i) {
        super(0);
        this.$t = i;
        this.l1 = myStickerRecyclerViewContainer;
        this.l2 = c1379580ltZ;
        this.l0 = customSticker;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        QLiveData<Boolean> qLiveData;
        ((FeedPlayerContext) aLambdaS303S0300000_29.l1).LJJIJIL((Aweme) aLambdaS303S0300000_29.l0, false);
        FeedItemFragmentVM feedItemFragmentVM = ((MemoriesPlayerView) aLambdaS303S0300000_29.l2).y;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.i6) != null) {
            qLiveData.postValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        ((EffectWithMusicDownloadListener) aLambdaS303S0300000_29.l2).LIZIZ.onFail((Effect) aLambdaS303S0300000_29.l1, (ExceptionResult) aLambdaS303S0300000_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        ((AbsToolbarItemConfiguration) aLambdaS303S0300000_29.l0).LJIL((LottieAnimationView) aLambdaS303S0300000_29.l2, (SmartImageView) aLambdaS303S0300000_29.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        ((FilterView) aLambdaS303S0300000_29.l1).LJJIIJZLJL().LJIIIZ((FilterBean) aLambdaS303S0300000_29.l0, (FilterState) aLambdaS303S0300000_29.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        NewInfiniSubtitleViewComponent newInfiniSubtitleViewComponent = (NewInfiniSubtitleViewComponent) aLambdaS303S0300000_29.l2;
        C734060Sk5 c734060Sk5 = (C734060Sk5) aLambdaS303S0300000_29.l1;
        newInfiniSubtitleViewComponent.u0(c734060Sk5.LIZ, c734060Sk5.LIZIZ, c734060Sk5.LIZJ, 0);
        ((SingleEmitter) aLambdaS303S0300000_29.l0).onSuccess(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        if (((Ref.BooleanRef) aLambdaS303S0300000_29.l2).element) {
            C1388460m7t.LIZJ((Continuation) aLambdaS303S0300000_29.l0, (AtomicBoolean) aLambdaS303S0300000_29.l1, new C1388290m7c(-1, "lighten download timed out"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        MomentResizeUtil.LJI((View) aLambdaS303S0300000_29.l2, (View) aLambdaS303S0300000_29.l1, (InterfaceC1400690mRc) aLambdaS303S0300000_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return C1ATL.LIZ((Scene) aLambdaS303S0300000_29.l0, (KClass) aLambdaS303S0300000_29.l1, JvmClassMappingKt.getJavaClass((KClass) aLambdaS303S0300000_29.l2).getCanonicalName());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        C1406180maT.LIZIZ.LJFF(((NowCameraFragment) aLambdaS303S0300000_29.l2).getContext(), C1149180ftx.LIZ(new ALambdaS913S0100000_29((MomentFeedPageParam) aLambdaS303S0300000_29.l1, 10)));
        Activity activity = (Activity) aLambdaS303S0300000_29.l0;
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        return EraseOperateNodeKt.LIZ(((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZ, (C1375920lnf) aLambdaS303S0300000_29.l0, ((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZIZ, ((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZJ, (C1375960lnj) aLambdaS303S0300000_29.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        String id;
        boolean zIsIM;
        Function3<Integer, String, Boolean, Unit> function3 = ((MyStickerListView) aLambdaS303S0300000_29.l1).getUiAction().LJFF;
        Integer numValueOf = Integer.valueOf(((MyStickerListView.CustomStickerEntranceViewHolder) aLambdaS303S0300000_29.l2).getAdapterPosition() - 1);
        CustomSticker customSticker = (CustomSticker) aLambdaS303S0300000_29.l0;
        if (customSticker == null || (id = customSticker.getId()) == null) {
            id = "";
        }
        CustomSticker customSticker2 = (CustomSticker) aLambdaS303S0300000_29.l0;
        if (customSticker2 != null) {
            zIsIM = customSticker2.isIM();
        } else {
            zIsIM = false;
        }
        function3.invoke(numValueOf, id, Boolean.valueOf(zIsIM));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        VQEvaluationScreenShot vQEvaluationScreenShot = (VQEvaluationScreenShot) aLambdaS303S0300000_29.l2;
        C0S1H c0s1h = (C0S1H) aLambdaS303S0300000_29.l0;
        SurfaceView surfaceView = (SurfaceView) aLambdaS303S0300000_29.l1;
        vQEvaluationScreenShot.getClass();
        if (Build.VERSION.SDK_INT >= 24) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            ThreadMethodProxy.start((Thread) vQEvaluationScreenShot.LIZIZ.getValue());
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) vQEvaluationScreenShot.LIZLLL.getValue(), null, null, new VQEvaluationScreenShot$startScreenShot$1(vQEvaluationScreenShot, concurrentHashMap, c0s1h, surfaceView, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        Pair pairLJI = C1371370lgK.LJI((C1371380lgL) aLambdaS303S0300000_29.l0);
        ((ObservableEmitter) aLambdaS303S0300000_29.l1).onNext(new Triple((C1371380lgL) aLambdaS303S0300000_29.l0, pairLJI.getFirst(), pairLJI.getSecond()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        if (((Lifecycle.Event) aLambdaS303S0300000_29.l0) == Lifecycle.Event.ON_DESTROY) {
            C1387210m5s c1387210m5s = (C1387210m5s) aLambdaS303S0300000_29.l1;
            QmiHandler.removeCallbacks2(c1387210m5s.LIZJ, c1387210m5s.LIZLLL);
            ((C1387210m5s) aLambdaS303S0300000_29.l1).LIZ.getLifecycle().removeObserver((CustomTimer$1$1) aLambdaS303S0300000_29.l2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        if (((C1378210lrM) aLambdaS303S0300000_29.l1).c == ((C1378240lrP) aLambdaS303S0300000_29.l2).getAdapterPosition()) {
            InterfaceC1378410lrg interfaceC1378410lrg = ((C1378210lrM) aLambdaS303S0300000_29.l1).a;
            if (interfaceC1378410lrg != null) {
                interfaceC1378410lrg.LIZIZ((C1113820eyv) aLambdaS303S0300000_29.l0, ((C1378240lrP) aLambdaS303S0300000_29.l2).getAdapterPosition());
            }
        } else {
            InterfaceC1378410lrg interfaceC1378410lrg2 = ((C1378210lrM) aLambdaS303S0300000_29.l1).a;
            if (interfaceC1378410lrg2 != null) {
                interfaceC1378410lrg2.LIZ((C1113820eyv) aLambdaS303S0300000_29.l0, ((C1378240lrP) aLambdaS303S0300000_29.l2).getAdapterPosition());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        ComponentActivity componentActivity;
        ((NewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getFontList().clear();
        ArrayList<C1371380lgL> fontList = ((NewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getFontList();
        C0T3C.LIZIZ().getClass();
        fontList.addAll(C0T3C.LIZ());
        FrameLayout frameLayout = (FrameLayout) aLambdaS303S0300000_29.l0;
        if (frameLayout != null) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(100L);
            TransitionManager.beginDelayedTransition(frameLayout, autoTransition);
        }
        NewTextStyleEditLayout newTextStyleEditLayout = (NewTextStyleEditLayout) aLambdaS303S0300000_29.l2;
        C1371290lgC c1371290lgC = newTextStyleEditLayout.j;
        if (c1371290lgC != null) {
            c1371290lgC.LIZJ(newTextStyleEditLayout.getFontList());
        }
        Context context = ((NewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(C0R66.LIZLLL((NewTextStyleEditLayout) aLambdaS303S0300000_29.l2, componentActivity)), null, null, new NewTextStyleEditLayout$initView$1$2$1(null), 3, null);
        }
        LinearLayout linearLayout = (LinearLayout) aLambdaS303S0300000_29.l1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        ((CoverNewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getFontList().clear();
        ArrayList<C1371380lgL> fontList = ((CoverNewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getFontList();
        C0T3C.LIZIZ().getClass();
        fontList.addAll(C0T3C.LIZ());
        FrameLayout frameLayout = (FrameLayout) aLambdaS303S0300000_29.l0;
        if (frameLayout != null) {
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.setDuration(100L);
            TransitionManager.beginDelayedTransition(frameLayout, autoTransition);
        }
        CoverNewTextStyleEditLayout coverNewTextStyleEditLayout = (CoverNewTextStyleEditLayout) aLambdaS303S0300000_29.l2;
        C1371290lgC c1371290lgC = coverNewTextStyleEditLayout.j;
        if (c1371290lgC != null) {
            c1371290lgC.LIZJ(coverNewTextStyleEditLayout.getFontList());
        }
        Object context = ((CoverNewTextStyleEditLayout) aLambdaS303S0300000_29.l2).getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new CoverNewTextStyleEditLayout$initView$1$2(null), 3, null);
        }
        LinearLayout linearLayout = (LinearLayout) aLambdaS303S0300000_29.l1;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        boolean z;
        KeyEventDispatcher.Component component = (FragmentActivity) aLambdaS303S0300000_29.l0;
        FavoriteGenericEffectTabView favoriteGenericEffectTabView = (FavoriteGenericEffectTabView) aLambdaS303S0300000_29.l2;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZJ() && (component instanceof C0R65) && ((C0R65) component).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(favoriteGenericEffectTabView.LIZIZ);
        }
        if (!singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(component);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return new C1361190lPu((LifecycleOwner) value, new C0R3E() { // from class: X.0Kq7
                public static final Keva LIZIZ;

                @Override // X.C0R3E
                public final long getAutoApplyStickerTime(long j) {
                    return 0L;
                }

                @Override // X.C0R3E
                public final void setAutoApplyStickerTime(long j) {
                }

                static {
                    Keva repo = Keva.getRepo("tools_sticker_generic_effect_kv");
                    Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
                    LIZIZ = repo;
                }

                @Override // X.C0R3E
                public final boolean getStickerFirst(boolean z2) {
                    Keva keva = LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first_change_favorite_ui_");
                    sb.append(C2317371Fga.LJIJI.getCurrentUser().getUid());
                    return keva.getBoolean(StringBuilderCache.release(sb), true);
                }

                @Override // X.C0R3E
                public final void setStickerFirst(boolean z2) {
                    Keva keva = LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("first_change_favorite_ui_");
                    sb.append(C2317371Fga.LJIJI.getCurrentUser().getUid());
                    keva.storeBoolean(StringBuilderCache.release(sb), false);
                }
            }, new ALambdaS860S0100000_29((FavoriteGenericEffectTabView) aLambdaS303S0300000_29.l2, 902), new ALambdaS893S0100000_9((GenericEffectDependency$Required) aLambdaS303S0300000_29.l1, 915));
        }
        "single_creation , singleCreationEditPublishMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationEditPublishMerge call value is null !!!");
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        int i = ((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZ;
        C1375920lnf c1375920lnf = (C1375920lnf) aLambdaS303S0300000_29.l0;
        C1375900lnd c1375900lnd = ((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZIZ;
        C1375910lne c1375910lne = ((EditEraseComponent) aLambdaS303S0300000_29.l2).getState().LIZJ;
        C1375960lnj c1375960lnj = (C1375960lnj) aLambdaS303S0300000_29.l1;
        ArrayList arrayList = new ArrayList();
        Path path = new Path();
        C1375970lnk mosaicSelectInfo = c1375960lnj.LIZJ;
        String maskPath = c1375960lnj.LIZLLL;
        c1375960lnj.getClass();
        Intrinsics.checkNotNullParameter(mosaicSelectInfo, "mosaicSelectInfo");
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        return EraseOperateNodeKt.LIZIZ(i, c1375920lnf, c1375900lnd, c1375910lne, new C1375960lnj(arrayList, path, mosaicSelectInfo, maskPath));
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        String str;
        ((Function0) aLambdaS303S0300000_29.l0).invoke();
        CreationData creationDataLIZ = ((C1385790m3a) aLambdaS303S0300000_29.l2).LIZ();
        C1385760m3X c1385760m3X = (C1385760m3X) aLambdaS303S0300000_29.l1;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = c1385760m3X.LIZIZ;
        C1385820m3d c1385820m3d = c1385760m3X.LIZJ;
        if (c1385820m3d == null || (str = c1385820m3d.LIZIZ) == null) {
            str = "";
        }
        C1385830m3e c1385830m3e = new C1385830m3e(str2, str);
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        eventJsonBuilderNewBuilder.addValuePair("descriptor_source", c1385830m3e.LIZ);
        eventJsonBuilderNewBuilder.addValuePair("descriptor_type", c1385830m3e.LIZIZ);
        eventJsonBuilderNewBuilder.addValuePair("action_key", c1385830m3e.LIZJ);
        C1385800m3b.LIZ(creationDataLIZ, eventJsonBuilderNewBuilder);
        CreativeMonitorExperiment.LJII("infini_return_do_action", new ALambdaS893S0100000_9(eventJsonBuilderNewBuilder.build(), 925));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS303S0300000_29 r4) {
        /*
            java.lang.Object r0 = r4.l2
            X.0mIK r0 = (X.C1394930mIK) r0
            X.0UCM r0 = r0.a
            boolean r0 = r0.u6()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r4.l2
            X.0mIK r0 = (X.C1394930mIK) r0
            X.0RE3 r0 = r0.b
            X.0RDV r0 = r0.LJFF
            X.0mIN r0 = r0.LIZ
            if (r0 == 0) goto L2f
            java.util.List r1 = r0.LJ()
            if (r1 == 0) goto L2f
            java.lang.Object r3 = r4.l1
            X.0mIO r3 = (X.C1394970mIO) r3
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L6b
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L6b
        L2f:
            java.lang.Object r0 = r4.l1
            X.0mIO r0 = (X.C1394970mIO) r0
            android.view.View r0 = r0.itemView
            android.view.ViewParent r2 = r0.getParent()
            if (r2 == 0) goto L4c
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L4c
            android.view.View r2 = (android.view.View) r2
            r0 = 500(0x1f4, double:2.47E-321)
            boolean r0 = com.im.infra.utils.NoDoubleClickUtils.LIZ(r2, r0)
            if (r0 == 0) goto L4c
        L49:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4c:
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration r1 = (com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration) r1
            if (r1 == 0) goto L5b
            java.lang.Object r0 = r4.l1
            X.0mIO r0 = (X.C1394970mIO) r0
            android.view.View r0 = r0.itemView
            r1.onClick(r0)
        L5b:
            java.lang.Object r0 = r4.l2
            X.0mIK r0 = (X.C1394930mIK) r0
            X.0RE3 r0 = r0.b
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration> r1 = r0.LJIILJJIL
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration r0 = (com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration) r0
            r1.setValue(r0)
            goto L49
        L6b:
            java.util.Iterator r2 = r1.iterator()
        L6f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2f
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration r1 = (com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration) r1
            android.view.View r0 = r3.itemView
            boolean r0 = r1.LJJIFFI(r0, r1)
            if (r0 == 0) goto L6f
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS303S0300000_29.invoke$31(kotlin.jvm.internal.ALambdaS303S0300000_29):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        if (((FilterBoxListView.DetailAdapter.ViewHolder) aLambdaS303S0300000_29.l0).getAdapterPosition() >= 0) {
            C1369030lcY c1369030lcYLJFF = ((FilterBoxListView.DetailAdapter) aLambdaS303S0300000_29.l1).LJFF(((FilterBoxListView.DetailAdapter.ViewHolder) aLambdaS303S0300000_29.l0).getAdapterPosition());
            EffectCategoryModel effectCategoryModelLJ = ((FilterBoxListView) aLambdaS303S0300000_29.l2).LJ(c1369030lcYLJFF.LIZ);
            boolean z = !c1369030lcYLJFF.LIZIZ;
            C1368830lcE c1368830lcE = c1369030lcYLJFF.LIZ;
            if (c1368830lcE.LIZJ) {
                InterfaceC1369020lcX interfaceC1369020lcX = ((FilterBoxListView) aLambdaS303S0300000_29.l2).i;
                if (interfaceC1369020lcX != null) {
                    interfaceC1369020lcX.LIZJ(effectCategoryModelLJ, c1368830lcE);
                }
            } else {
                FilterBoxListView filterBoxListView = (FilterBoxListView) aLambdaS303S0300000_29.l2;
                List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> list = filterBoxListView.h;
                if (list != null) {
                    FilterBoxListView.DetailAdapter.ViewHolder viewHolder = (FilterBoxListView.DetailAdapter.ViewHolder) aLambdaS303S0300000_29.l0;
                    Iterator<? extends Pair<? extends EffectCategoryModel, ? extends List<C1369030lcY>>> it = list.iterator();
                    while (it.hasNext()) {
                        for (C1369030lcY c1369030lcY : it.next().getSecond()) {
                            if (c1369030lcY.LIZ.LIZ.LIZ == c1369030lcYLJFF.LIZ.LIZ.LIZ) {
                                c1369030lcY.LIZIZ = z;
                                boolean zAreEqual = Intrinsics.areEqual(c1369030lcY, c1369030lcYLJFF);
                                if (zAreEqual) {
                                    viewHolder.h2(c1369030lcY);
                                }
                                viewHolder.getClass();
                                if (c1369030lcY.LIZIZ) {
                                    InterfaceC1369020lcX interfaceC1369020lcX2 = filterBoxListView.i;
                                    if (interfaceC1369020lcX2 != null) {
                                        interfaceC1369020lcX2.LIZIZ(filterBoxListView.LJ(c1369030lcY.LIZ), c1369030lcY.LIZ, zAreEqual);
                                    }
                                } else {
                                    InterfaceC1369020lcX interfaceC1369020lcX3 = filterBoxListView.i;
                                    if (interfaceC1369020lcX3 != null) {
                                        interfaceC1369020lcX3.LIZ(filterBoxListView.LJ(c1369030lcY.LIZ), c1369030lcY.LIZ, zAreEqual);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS303S0300000_29 aLambdaS303S0300000_29) {
        String id;
        boolean zIsIM;
        String id2;
        InterfaceC1379550ltW interfaceC1379550ltW = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c;
        int adapterPosition = ((C1379580ltZ) aLambdaS303S0300000_29.l2).getAdapterPosition() - 1;
        CustomSticker customSticker = (CustomSticker) aLambdaS303S0300000_29.l0;
        if (customSticker != null) {
            id = customSticker.getId();
        } else {
            id = null;
        }
        CustomSticker customSticker2 = (CustomSticker) aLambdaS303S0300000_29.l0;
        if (customSticker2 != null) {
            zIsIM = customSticker2.isIM();
        } else {
            zIsIM = false;
        }
        EditStickerPanelMobHelperKt.LJII(interfaceC1379550ltW, "我的", "custom", "other", id, false, adapterPosition, "我的", "custom_add", zIsIM);
        String shootWay = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        String contentSource = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getContentSource();
        String contentType = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getContentType();
        String creationId = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        CustomStickerMobHelper.LIZLLL(shootWay, contentSource, contentType, creationId, "sticker_panel_mine", C0TFJ.LIZ(((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c));
        Activity topActivity = ActivityStack.getTopActivity();
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        CustomSticker customSticker3 = (CustomSticker) aLambdaS303S0300000_29.l0;
        if (customSticker3 == null || (id2 = customSticker3.getId()) == null) {
            id2 = "";
        }
        effect.setEffectId(id2);
        effect.setTags(CollectionsKt__CollectionsKt.arrayListOf("UploadImageSticker"));
        boolean zLJII = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.LJII();
        String shootWay2 = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getEditReportModel().getShootWay();
        if (shootWay2 == null) {
            shootWay2 = "";
        }
        String contentSource2 = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getContentSource();
        String contentType2 = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getContentType();
        String creationId2 = ((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c.getEditContextModel().getCreationId();
        if (creationId2 != null) {
            str = creationId2;
        }
        CustomStickerUtils.LIZ(topActivity, effect, zLJII, new ShortVideoCommonParams(shootWay2, contentSource2, contentType2, str, null, null, null, "sticker_panel_mine", null, null, null, null, null, Boolean.valueOf(C0TFJ.LIZ(((MyStickerRecyclerViewContainer) aLambdaS303S0300000_29.l1).c).isSocialCamera()), 8048), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS303S0300000_29 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS303S0300000_29.invoke$3(kotlin.jvm.internal.ALambdaS303S0300000_29):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(VQEvaluationScreenShot vQEvaluationScreenShot, C0S1H c0s1h, SurfaceView surfaceView, int i) {
        super(0);
        this.$t = i;
        this.l2 = vQEvaluationScreenShot;
        this.l0 = c0s1h;
        this.l1 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(NewTextStyleEditLayout newTextStyleEditLayout, FrameLayout frameLayout, LinearLayout linearLayout, int i) {
        super(0);
        this.$t = i;
        this.l2 = newTextStyleEditLayout;
        this.l0 = frameLayout;
        this.l1 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS303S0300000_29(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Continuation<? super AbstractC1388270m7a<File>> continuation, AtomicBoolean atomicBoolean) {
        super(0);
        this.$t = atomicBoolean;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.l1 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(CoverNewTextStyleEditLayout coverNewTextStyleEditLayout, FrameLayout frameLayout, LinearLayout linearLayout, int i) {
        super(0);
        this.$t = i;
        this.l2 = coverNewTextStyleEditLayout;
        this.l0 = frameLayout;
        this.l1 = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(EditEraseComponent editEraseComponent, C1375920lnf c1375920lnf, C1375960lnj c1375960lnj, int i) {
        super(0);
        this.$t = i;
        this.l2 = editEraseComponent;
        this.l0 = c1375920lnf;
        this.l1 = c1375960lnj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(NowCameraFragment nowCameraFragment, Activity activity, MomentFeedPageParam momentFeedPageParam, int i) {
        super(0);
        this.$t = i;
        this.l2 = nowCameraFragment;
        this.l0 = activity;
        this.l1 = momentFeedPageParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS303S0300000_29(AbsToolbarItemConfiguration absToolbarItemConfiguration, LottieAnimationView lottieAnimationView, SmartImageView smartImageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = absToolbarItemConfiguration;
        this.l2 = lottieAnimationView;
        this.l1 = smartImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS303S0300000_29(Function0 function0, Function0<Unit> function02, C1385790m3a c1385790m3a, C1385760m3X c1385760m3X) {
        super(0);
        this.$t = c1385760m3X;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c1385790m3a;
    }
}
