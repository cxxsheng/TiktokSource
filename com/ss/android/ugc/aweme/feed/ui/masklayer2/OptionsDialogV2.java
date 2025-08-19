package com.ss.android.ugc.aweme.feed.ui.masklayer2;

import X.AbstractC1083370eBo;
import X.C03GG;
import X.C03HC;
import X.C044R;
import X.C1072650duW;
import X.C1082710eAk;
import X.C1083260eBd;
import X.C1083300eBh;
import X.C1083470eBy;
import X.C1083870eCc;
import X.C1084250eDE;
import X.C1084530eDg;
import X.C1090690eNc;
import X.C1090960eO3;
import X.C1092220eQ5;
import X.C1092260eQ9;
import X.C1092290eQC;
import X.C1092310eQE;
import X.C1092340eQH;
import X.C1092430eQQ;
import X.C1092510eQY;
import X.C1092540eQb;
import X.C1092780eQz;
import X.C1093580eSH;
import X.C10W6;
import X.C1254790ieI;
import X.C151700bI;
import X.C1656390t62;
import X.C16EO;
import X.C1865307Ce;
import X.C1972707hK;
import X.C197V;
import X.C1DE0;
import X.C21337418Vl;
import X.C215293197g;
import X.C21629519e6;
import X.C21692119oC;
import X.C2229408hd;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C405640Fod;
import X.C811450Vlc;
import X.C824810WHc;
import X.C824820WHd;
import X.C882420Ycn;
import X.InterfaceC1092580eQf;
import X.InterfaceC202564147r;
import X.InterfaceC2256521DDr;
import X.InterfaceC928680aAJ;
import X.InterfaceC945000aad;
import X.InterpolatorC836940Wld;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS411S0100000_24;
import Y.AConsumerS111S0100000_24;
import Y.AContinuationS60S0110000_24;
import Y.AObjectS162S0100000_24;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bdp.bdpbase.util.ActivityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdFeedbackManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelCleanModeExp;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.LongPressHorizontalScrollView;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.LiveNotifyAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.feedback.LiveFeedbackManagerImpl;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import t.TimonTransmit;

@Deprecated(message = "老的面板不应再被新业务接入，请使用新面板；有问题可以直接咨询 RD：liaokun.kevin/lijianxiong.ken", replaceWith = @ReplaceWith(expression = "LongPressPanelLauncher.launch", imports = {}))
/* loaded from: classes18.dex */
public final class OptionsDialogV2 extends BottomSheetDialog implements InterfaceC945000aad, InterfaceC2256521DDr {
    public static boolean showing;
    public final String actionPage;
    public final int actionSource;
    public View adCommentLayout;
    public final List<View> adNotInterestedShowViewList;
    public final Aweme aweme;
    public final CompositeDisposable cd;
    public final LongPressDialogConfig config;
    public final String enterFrom;
    public final String enterMethod;
    public Observer<Boolean> externalShareCilckedObserver;
    public final Gson gsonUtils;
    public boolean hasAdFeedback;
    public boolean hasClickedButton;
    public boolean hasDislikeShowLogged;
    public int imContactItemCount;
    public long initTime;
    public boolean isAddSpeedPanel;
    public View liveDanmakuItemView;
    public View liveFollowItemView;
    public ActionsManager mActionsManager;
    public InterfaceC1092580eQf mAdFeedbackManager;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public long mEnterTime;
    public int mExpectHeight;
    public boolean mHasScrolled;
    public LongPressHorizontalScrollView mHorizontalScrollView;
    public final boolean mHotSpotRank;
    public final boolean mIsInteractiveVideo;
    public final boolean mIsLive;
    public final boolean mIsMsgFakeAweme;
    public final boolean mIsPlayable;
    public boolean mIsSendLog;
    public final int mItemHeight;
    public ILiveFeedbackManager mLiveAdFeedbackManager;
    public RecyclerView mLiveExpandAreaRecycler;
    public LiveNotifyAction mLiveNotifyAction;
    public OptionDescItemLayout mLiveNotifyView;
    public long mLivePushStatus;
    public Disposable mLivePushStatusDispose;
    public LinearLayout mLiveSecondOptionItemLayout;
    public final int mMaxHeight;
    public boolean mNeedMobScroll;
    public boolean mNeedMoreFriendCell;
    public final int mOffsetHeight;
    public List<AbstractC1083370eBo> mOptionItems;
    public int mOptionLineNum;
    public LinearLayout mOptionsItemTargetLayout;
    public LinearLayout mOptionsView;
    public View mRootView;
    public final int mScreenHeight;
    public LinkedHashSet<IMContact> mSendMessageTargets;
    public Set<IMContact> mShownContactItems;
    public float mSlide;
    public C1092510eQY mToMoreFriendItem;
    public View mTopTips;
    public final Lazy mViewModel$delegate;
    public boolean needNormalInit;
    public final boolean needOptionItem;
    public Observer<Pair<Boolean, Float>> observer;
    public final Function3<Room, String, String, Unit> onLiveReportClickListener;
    public View optRecommendView;
    public final String panelType;
    public final String previousPage;
    public final String scene;
    public int shareLiveDailyHeight;
    public Observer<C21337418Vl> topViewObserver;
    public static final C1090960eO3 Companion = new C1090960eO3();
    public static final int CONTACT_ITEM_SIDE_MARGIN = UnitUtils.dp2px(12.0d);

    @Deprecated(message = "老的面板不应再被新业务接入，请使用新面板；有问题可以直接咨询PM：周润华、林伊一；RD：何作耿", replaceWith = @ReplaceWith(expression = "LongPressPanelLauncher.launch", imports = {}))
    @JvmStatic
    public static final OptionsDialogV2 newInstance(Context context, LongPressDialogConfig longPressDialogConfig) {
        Companion.getClass();
        return C1090960eO3.LIZIZ(context, longPressDialogConfig);
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        return true;
    }

    public final LongPressDialogConfig getConfig() {
        return this.config;
    }

    public final ActionsManager getMActionsManager() {
        return this.mActionsManager;
    }

    public final int getMOffsetHeight() {
        return this.mOffsetHeight;
    }

    public final LinearLayout getMOptionsView() {
        return this.mOptionsView;
    }

    public final View getMRootView() {
        return this.mRootView;
    }

    public final View getMTopTips() {
        return this.mTopTips;
    }

    public final boolean getNeedNormalInit() {
        return this.needNormalInit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x083f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x09d0  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0a32  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0aa5  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0b11  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x030b  */
    /* JADX WARN: Type inference failed for: r12v16, types: [X.0eBg] */
    /* JADX WARN: Type inference failed for: r12v18, types: [X.0eQZ] */
    /* JADX WARN: Type inference failed for: r12v19, types: [android.os.Bundle, com.ss.android.ugc.aweme.im.service.model.IMContact] */
    /* JADX WARN: Type inference failed for: r15v16, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r16v14, types: [com.ss.android.ugc.aweme.base.model.UrlModel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void addOptionItemView() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2.addOptionItemView():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0239  */
    /* JADX WARN: Type inference failed for: r10v38, types: [X.0eBe, android.view.View, com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.IMContactLayout] */
    /* JADX WARN: Type inference failed for: r11v13, types: [X.08hd, android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void doAddOptionItemViewWithHorizontalScroll(java.util.List<X.AbstractC1083370eBo> r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2.doAddOptionItemViewWithHorizontalScroll(java.util.List):void");
    }

    private final IUserActiveViewModel getMViewModel() {
        return (IUserActiveViewModel) this.mViewModel$delegate.getValue();
    }

    private final boolean isAd() {
        Aweme aweme = this.aweme;
        if (aweme != null && aweme.isAd()) {
            return true;
        }
        return false;
    }

    private final void tryToFixNPEWhenCallingOnTouch() {
        CoordinatorLayout coordinatorLayoutFindParentCoordinatorLayout = findParentCoordinatorLayout(this.mRootView);
        if (coordinatorLayoutFindParentCoordinatorLayout != null) {
            coordinatorLayoutFindParentCoordinatorLayout.setMotionEventSplittingEnabled(false);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View view = this.mTopTips;
        if (view != null) {
            view.setVisibility(8);
        }
        this.mTopTips = null;
    }

    private final void configureBottomSheetBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        this.mBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0eQP
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.mSlide = f;
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 2) {
                        if (i == 5) {
                            View mRootView = this.LIZ.getMRootView();
                            if (mRootView != null) {
                                final OptionsDialogV2 optionsDialogV2 = this.LIZ;
                                TimonTransmit.android_view_View_post(mRootView, new Runnable() { // from class: X.0eQg
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        optionsDialogV2.dismiss("direct_exit");
                                    }
                                });
                            }
                            this.LIZ.logExitTransLayer("slide_down");
                            return;
                        }
                        return;
                    }
                    OptionsDialogV2 optionsDialogV22 = this.LIZ;
                    float f = optionsDialogV22.mSlide;
                    if ((f <= 0.0f || f >= 0.5f) && (f >= 0.0f || f <= -0.5f)) {
                        return;
                    }
                    View mRootView2 = optionsDialogV22.getMRootView();
                    if (mRootView2 != null) {
                        TimonTransmit.android_view_View_post(mRootView2, new Runnable() { // from class: X.0eQo
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                            }
                        });
                    }
                    this.LIZ.logExitTransLayer("slide_down");
                }
            });
        }
    }

    private final int getExpandGridAreaHeight() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.mLiveExpandAreaRecycler;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            int itemCount = adapter.getItemCount();
            int i = C1092310eQE.LIZ;
            return (itemCount * this.mItemHeight) + UnitUtils.dp2px(8.0d);
        }
        return 0;
    }

    private final boolean shouldShowAdFeedback() {
        InterfaceC1092580eQf interfaceC1092580eQf;
        Aweme aweme;
        if (!isAd() || (interfaceC1092580eQf = this.mAdFeedbackManager) == null || !interfaceC1092580eQf.T0() || (aweme = this.aweme) == null || aweme.isLive()) {
            return false;
        }
        return true;
    }

    public final IUserActiveViewModel getViewModel() {
        IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
        if (userActiveStatusService != null) {
            return userActiveStatusService.LIZJ(getContext(), UserActiveFetchScene.LONG_PRESS_PULL);
        }
        return null;
    }

    public final void mobEnterMenuIfNeeded() {
        C1090960eO3 c1090960eO3 = Companion;
        String str = this.enterMethod;
        String str2 = this.enterFrom;
        Aweme aweme = this.aweme;
        Bundle bundleLJIILIIL = this.config.LJIILIIL();
        Float fValueOf = Float.valueOf(0.0f);
        c1090960eO3.getClass();
        C1090960eO3.LIZ(str, str2, aweme, bundleLJIILIIL, null, fValueOf, fValueOf);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        EventBusWrapper.unregister(this);
        Observer<C21337418Vl> observer = this.topViewObserver;
        if (observer != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(observer);
        }
        this.topViewObserver = null;
    }

    private final void addAndSortOptionsIfLiveWatchLater() {
        long roomId;
        Room roomLIZ;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService != null) {
            Aweme aweme = this.aweme;
            if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
                roomId = roomLIZ.getRoomId();
            } else {
                roomId = 0;
            }
            iLiveService.requestLLPanelIfWatchLater(roomId, this.cd, "OptionsDialogV2", new ALambdaS908S0100000_24(this, 490));
        }
    }

    private final void sendMessageOnDismiss() {
        Lazy lazy = LongPressPanelCleanModeExp.LIZ;
        LongPressPanelCleanModeExp.LIZIZ(AppMonitor.INSTANCE.getCurrentActivity(), this.enterFrom);
        LinkedHashSet<IMContact> linkedHashSet = this.mSendMessageTargets;
        if (linkedHashSet.size() > 0) {
            final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.toList(linkedHashSet));
            IMProxy.get().getShareService().LJJIIJ(getContext(), CollectionsKt___CollectionsKt.toList(linkedHashSet), this.mActionsManager.n, new Callback(this) { // from class: X.0eCK
                public final /* synthetic */ OptionsDialogV2 LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    for (IMContact iMContact : mutableList) {
                        if (bool.booleanValue()) {
                            C1082860eAz c1082860eAz = new C1082860eAz();
                            OptionsDialogV2 optionsDialogV2 = this.LIZIZ;
                            c1082860eAz.LIZ = optionsDialogV2.aweme;
                            c1082860eAz.LIZIZ = iMContact;
                            c1082860eAz.LIZJ = optionsDialogV2.getMActionsManager().c;
                            c1082860eAz.LIZLLL = optionsDialogV2.getMActionsManager().e;
                            c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(optionsDialogV2.getContext(), optionsDialogV2.getMActionsManager().c, optionsDialogV2.aweme));
                            Map<String, String> mapLIZIZ = C21621719cq.LIZIZ(c1082860eAz);
                            mapLIZIZ.put("panel_type", "long_press");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_video_success", mapLIZIZ, "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$sendMessageOnDismiss$2$1", "run", "(Ljava/lang/Boolean;)V", "0");
                        } else {
                            IMProxy.get().getShareService().LJLLLLLL(this.LIZIZ.getMActionsManager().n, CollectionsKt__CollectionsKt.arrayListOf(iMContact));
                        }
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.opt4", "dis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        this.shareLiveDailyHeight = 0;
        Disposable disposable = this.mLivePushStatusDispose;
        if (disposable != null) {
            disposable.dispose();
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        if (iLiveService != null) {
            iLiveService.setLiveNotificationLogParams(null);
        }
        this.cd.clear();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.ConstTextInverse, true, new C1DE0(4.0f, 16.0f, 4.0f, 0.0f), new ALambdaS855S0100000_24(this, 555), false, true, false, false, true, false, 3792);
    }

    public final void mobScrollEventIfNeeded() {
        if (!this.mIsLive && this.mNeedMobScroll) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.mActionsManager.c);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("scroll_cell", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "mobScrollEventIfNeeded", "()V", "0");
            this.mNeedMobScroll = false;
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        Function2<LongPressPanelClickEvent, Bundle, Unit> function2LJJIIJ = this.config.LJJIIJ();
        if (function2LJJIIJ != null) {
            LongPressPanelClickEvent longPressPanelClickEvent = LongPressPanelClickEvent.DISMISS_DIALOG;
            Bundle bundle = new Bundle();
            bundle.putLong("duration", System.currentTimeMillis() - this.mEnterTime);
            bundle.putInt("extra_im_share_panel_type", 1);
            function2LJJIIJ.invoke(longPressPanelClickEvent, bundle);
        }
        sendMessageOnDismiss();
        logExitTransLayer("click_fade");
        logExitTransLayerFromAllMethods("direct_exit");
    }

    private final void insertSpeedSwitchPanelAlwaysShow() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View view;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == this.mHorizontalScrollView) {
            if (!this.mNeedMoreFriendCell && (view = this.mRootView) != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height += (int) UIUtils.dip2Px(getContext(), 80.0f);
            }
            IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            insertOptionItem(C1072650duW.LIZ(context, this.mActionsManager, this.aweme, this.enterFrom), 1);
        }
    }

    private final void mobDanmakuIfNeeded() {
        String aid;
        String requestId;
        String authorUid;
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (!iDanmakuServiceLIZ.v0(this.aweme)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mActionsManager.c);
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        Aweme aweme = this.aweme;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.aweme;
        if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = this.aweme;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_switch_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "mobDanmakuIfNeeded", "()V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        if (!Intrinsics.areEqual(this.enterFrom, "camera")) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.enterFrom);
            eventMapBuilderNewBuilder.appendParam("stackTrace", stackTraceString);
            Aweme aweme = this.aweme;
            boolean z = false;
            if (aweme != null && aweme.isLive()) {
                z = true;
            }
            eventMapBuilderNewBuilder.appendParam("is_live", Boolean.valueOf(z));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("old_lpp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "show", "()V", "0");
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public final void showLiveAdDislikeOptionsPanel() {
        ViewGroup.LayoutParams layoutParams;
        if (this.hasAdFeedback && this.imContactItemCount <= 1) {
            View view = this.mRootView;
            if (view != null) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                }
            } else {
                layoutParams = null;
            }
            View view2 = this.mRootView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            Iterator it = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(ViewGroupKt.getChildren(linearLayout), new ALambdaS908S0100000_24(this, 494))).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, (View) it.next());
            }
        }
        ILiveFeedbackManager iLiveFeedbackManager = this.mLiveAdFeedbackManager;
        if (iLiveFeedbackManager != null) {
            iLiveFeedbackManager.showFeedbackView();
        }
    }

    private final void initAdManagerAndLayout() {
        View view;
        AwemeRawAd awemeRawAdLIZIZ;
        LiveFeedbackManagerImpl liveFeedbackManagerImplCreateFeedbackManager;
        String str;
        User author;
        if (!isAd() || (view = this.mRootView) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.aweme)) == null) {
            return;
        }
        LiveFeedbackParams liveFeedbackParams = new LiveFeedbackParams(this.enterMethod, awemeRawAdLIZIZ.getCreativeIdStr(), String.valueOf(awemeRawAdLIZIZ.getAdId()), awemeRawAdLIZIZ.getLogExtra(), "draw_ad");
        ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (iLiveAdOuterServiceLJIIL != null) {
            liveFeedbackManagerImplCreateFeedbackManager = iLiveAdOuterServiceLJIIL.createFeedbackManager(liveFeedbackParams);
        } else {
            liveFeedbackManagerImplCreateFeedbackManager = null;
        }
        this.mLiveAdFeedbackManager = liveFeedbackManagerImplCreateFeedbackManager;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4q4_res_0x7f0ac758);
        if (viewStub == null) {
            return;
        }
        Aweme aweme = this.aweme;
        if (aweme != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            str = "aweme_webcast";
        } else {
            str = "aweme_video";
        }
        Aweme aweme2 = this.aweme;
        if (aweme2 != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
        }
        AdFeedbackManager adFeedbackManagerLIZIZ = C215293197g.LIZIZ.LJIILLIIL().LIZIZ(new C197V(view, viewStub, awemeRawAdLIZIZ2, str));
        this.mAdFeedbackManager = adFeedbackManagerLIZIZ;
        if (adFeedbackManagerLIZIZ != null) {
            adFeedbackManagerLIZIZ.LJIIJJI(this.mActionsManager.e);
        }
    }

    private final void initView() throws Resources.NotFoundException {
        this.mRootView = findViewById(R.id.root);
        this.mOptionsView = (LinearLayout) findViewById(R.id.sov);
        this.mTopTips = findViewById(R.id._01h_res_0x7f0aafcd);
        NestedScrollView nestedScrollView = (NestedScrollView) findViewById(R.id.fn);
        if (nestedScrollView != null) {
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0eQc
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView2, int i, int i2, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(nestedScrollView2, "<unused var>");
                    this.a.mobScrollEventIfNeeded();
                    this.a.mHasScrolled = true;
                }
            });
        }
        this.mEnterTime = System.currentTimeMillis();
        initAdManagerAndLayout();
        addAndSortOptionsIfLiveWatchLater();
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        C811450Vlc.LIZ(this, view, false, false);
        configureBottomSheetBehavior();
        addOptionItemView();
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2144));
            viewFindViewById.setContentDescription("关闭");
            viewFindViewById.setImportantForAccessibility(1);
        }
        View viewFindViewById2 = findViewById(R.id.ehu);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(1);
            viewFindViewById2.setFocusable(true);
            viewFindViewById2.setClickable(true);
            viewFindViewById2.setBackgroundResource(R.drawable.__res_0x7f0812f1);
        }
        Lazy lazy = LongPressPanelCleanModeExp.LIZ;
        LongPressPanelCleanModeExp.LIZ(AppMonitor.INSTANCE.getCurrentActivity(), this.enterFrom);
        mobLiveIfNeeded();
        mobEnterMenuIfNeeded();
        mobDanmakuIfNeeded();
    }

    private final void mobLiveIfNeeded() {
        Aweme aweme;
        Room roomLIZ;
        String requestId;
        if (this.mIsLive && (aweme = this.mActionsManager.b) != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && roomLIZ.getLiveRoomMode() != 5) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.mActionsManager.c);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("anchor_id", roomLIZ.getOwnerUserIdString());
            eventMapBuilderNewBuilder.appendParam("room_id", roomLIZ.getId());
            Aweme aweme2 = this.mActionsManager.b;
            String aid = null;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            eventMapBuilderNewBuilder.appendParam("action_type", "draw");
            Aweme aweme3 = this.mActionsManager.b;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", C16EO.LJIJ(aid));
            eventMapBuilderNewBuilder.appendParam("layer_show_page", "live_view");
            eventMapBuilderNewBuilder.appendParam("event_page", "live");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_click_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "mobLiveIfNeeded", "()V", "0");
        }
    }

    private final void queryLivePushStatus() {
        boolean zIsFollowing;
        Room roomLIZ;
        String idStr;
        String secUid;
        Long lValueOf;
        String secUid2;
        Single<Long> singleQueryLivePushStatus;
        com.bytedance.android.live.base.model.user.User owner;
        com.bytedance.android.live.base.model.user.User owner2;
        String idStr2;
        com.bytedance.android.live.base.model.user.User owner3;
        com.bytedance.android.live.base.model.user.User owner4;
        Room roomLIZ2;
        com.bytedance.android.live.base.model.user.User owner5;
        Aweme aweme = this.aweme;
        if (aweme != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme)) != null && (owner5 = roomLIZ2.getOwner()) != null) {
            zIsFollowing = owner5.isFollowing();
        } else {
            zIsFollowing = false;
        }
        String enterFrom = this.enterFrom;
        boolean z = this.mIsLive;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (zIsFollowing) {
            int iLIZ = C1092430eQQ.LIZ();
            if ((iLIZ == 1 || iLIZ == 2) && C1092430eQQ.LIZIZ(enterFrom) && z) {
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
                Aweme aweme2 = this.aweme;
                Disposable disposableSubscribe = null;
                if (aweme2 != null) {
                    roomLIZ = AwemeUtilsKt.LIZ(aweme2);
                } else {
                    roomLIZ = null;
                }
                HashMap<String, String> map = new HashMap<>();
                String str = "";
                if (roomLIZ == null || (owner4 = roomLIZ.getOwner()) == null || (idStr = owner4.getIdStr()) == null) {
                    idStr = "";
                }
                map.put("target_uid", idStr);
                if (roomLIZ != null && (owner3 = roomLIZ.getOwner()) != null) {
                    secUid = owner3.getSecUid();
                } else {
                    secUid = null;
                }
                map.put("sec_target_uid", String.valueOf(secUid));
                map.put("packed_level", "2");
                map.put("request_from", "live_push_settings");
                if (roomLIZ != null) {
                    lValueOf = Long.valueOf(roomLIZ.getId());
                } else {
                    lValueOf = null;
                }
                map.put("current_room_id", String.valueOf(lValueOf));
                if (roomLIZ != null && (owner2 = roomLIZ.getOwner()) != null && (idStr2 = owner2.getIdStr()) != null) {
                    str = idStr2;
                }
                map.put("anchor_id", str);
                if (roomLIZ != null && (owner = roomLIZ.getOwner()) != null) {
                    secUid2 = owner.getSecUid();
                } else {
                    secUid2 = null;
                }
                map.put("sec_anchor_id", String.valueOf(secUid2));
                if (iLiveService != null && (singleQueryLivePushStatus = iLiveService.queryLivePushStatus(map)) != null) {
                    disposableSubscribe = singleQueryLivePushStatus.subscribe(new AConsumerS111S0100000_24(new ALambdaS247S0300000_24(iLiveService, this, roomLIZ, 38), 44), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 493), 44));
                }
                this.mLivePushStatusDispose = disposableSubscribe;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.AbstractC1083370eBo> getLiveFeedOptionItems() {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2.getLiveFeedOptionItems():java.util.List");
    }

    public final void setMOptionsView(LinearLayout linearLayout) {
        this.mOptionsView = linearLayout;
    }

    public final void setMRootView(View view) {
        this.mRootView = view;
    }

    public final void setMTopTips(View view) {
        this.mTopTips = view;
    }

    public final void setNeedNormalInit(boolean z) {
        this.needNormalInit = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return -1;
    }

    public final void setMActionsManager(ActionsManager actionsManager) {
        Intrinsics.checkNotNullParameter(actionsManager, "<set-?>");
        this.mActionsManager = actionsManager;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4", f = "OptionsDialogV2.kt", i = {}, l = {929, 933, 937}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1084250eDE $callBack;
        public final /* synthetic */ List<String> $filterUid;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(List<String> list, C1084250eDE c1084250eDE, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$filterUid = list;
            this.$callBack = c1084250eDE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OptionsDialogV2.this.new AnonymousClass4(this.$filterUid, this.$callBack, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4$2", f = "OptionsDialogV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C1084250eDE $callBack;
            public final /* synthetic */ Throwable $t;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(C1084250eDE c1084250eDE, Throwable th, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$callBack = c1084250eDE;
                this.$t = th;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$callBack, this.$t, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$callBack.onLoadError(this.$t);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4$1", f = "OptionsDialogV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2$addOptionItemView$4$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ C1084250eDE $callBack;
            public final /* synthetic */ List<List<IMContact>> $loadResult;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(C1084250eDE c1084250eDE, List<? extends List<IMContact>> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$callBack = c1084250eDE;
                this.$loadResult = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$callBack, this.$loadResult, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$callBack.onLoadSuccess(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__IterablesKt.flatten(this.$loadResult)));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.OptionsDialogV2$addOptionItemView$4", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$callBack, th, null);
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                IExternalContactSelectPanelService contactSelectPanelService = IMProxy.get().getContactSelectPanelService();
                C1082710eAk c1082710eAk = new C1082710eAk();
                OptionsDialogV2 optionsDialogV2 = OptionsDialogV2.this;
                List<String> list = this.$filterUid;
                c1082710eAk.LIZIZ = optionsDialogV2.getConfig().LJIILJJIL();
                c1082710eAk.LJII = list;
                this.label = 1;
                obj = contactSelectPanelService.loadShareIMContact(c1082710eAk, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$callBack, (List) obj, null);
            this.label = 2;
            if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    private final void configLiveExpandArea(List<C1092540eQb> list) {
        RecyclerView recyclerView = this.mLiveExpandAreaRecycler;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C1092260eQ9 c1092260eQ9 = new C1092260eQ9(list);
            C1092260eQ9.b = false;
            recyclerView.setAdapter(c1092260eQ9);
        }
    }

    private final CoordinatorLayout findParentCoordinatorLayout(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view instanceof CoordinatorLayout) {
            return (CoordinatorLayout) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        return findParentCoordinatorLayout(view2);
    }

    private final boolean isPositiveExit(String str) {
        if (!this.mHasScrolled && Intrinsics.areEqual(str, "direct_exit") && !this.hasClickedButton) {
            return false;
        }
        return true;
    }

    public final void fetchActiveStatus(List<? extends IMContact> list) {
        IUserActiveViewModel mViewModel;
        if (list != null && (mViewModel = getMViewModel()) != null) {
            mViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.LONG_PRESS_PULL, 0);
        }
    }

    public final void removeOptionItem(int i) {
        LinearLayout linearLayout;
        if (i >= 0 && (linearLayout = this.mOptionsView) != null) {
            layoutTransition(linearLayout);
            linearLayout.getLayoutTransition().setDuration(200L);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, i);
        }
    }

    public final void submit(boolean z) {
        if (this.mAdFeedbackManager == null) {
            return;
        }
        Task.callInBackground(new ACallableS411S0100000_24(this, 18)).continueWith(new AContinuationS60S0110000_24(this, z, 0), Task.UI_THREAD_EXECUTOR);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    private final void layoutTransition(LinearLayout linearLayout) {
        if (linearLayout.getLayoutTransition() == null) {
            LayoutTransition layoutTransition = new LayoutTransition();
            InterpolatorC836940Wld interpolatorC836940Wld = new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f);
            layoutTransition.setInterpolator(0, interpolatorC836940Wld);
            layoutTransition.setInterpolator(1, interpolatorC836940Wld);
            layoutTransition.setAnimateParentHierarchy(false);
            linearLayout.setLayoutTransition(layoutTransition);
        }
    }

    private final void removeDuetItem(List<AbstractC1083370eBo> list) {
        for (AbstractC1083370eBo abstractC1083370eBo : list) {
            if ((abstractC1083370eBo instanceof C1092510eQY) && (((C1092510eQY) abstractC1083370eBo).b instanceof C1092290eQC)) {
                list.remove(abstractC1083370eBo);
                return;
            }
        }
    }

    private final void removeNotInterestItem(List<AbstractC1083370eBo> list) {
        if (list != null && !list.isEmpty()) {
            for (AbstractC1083370eBo abstractC1083370eBo : list) {
                if ((abstractC1083370eBo instanceof C1092510eQY) && (((C1092510eQY) abstractC1083370eBo).b instanceof C1084530eDg)) {
                    list.remove(abstractC1083370eBo);
                    return;
                }
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionsDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    private final InterfaceC202564147r findFsFrgt(Object obj) {
        List<Fragment> fragments;
        if (obj instanceof InterfaceC202564147r) {
            return (InterfaceC202564147r) obj;
        }
        if (obj instanceof FragmentActivity) {
            fragments = ((FragmentActivity) obj).getSupportFragmentManager().getFragments();
        } else {
            if (obj instanceof Fragment) {
                fragments = ((Fragment) obj).getChildFragmentManager().getFragments();
            }
            return null;
        }
        if (fragments != null && !fragments.isEmpty()) {
            Iterator<T> it = fragments.iterator();
            while (it.hasNext()) {
                InterfaceC202564147r interfaceC202564147rFindFsFrgt = findFsFrgt(it.next());
                if (interfaceC202564147rFindFsFrgt != null) {
                    return interfaceC202564147rFindFsFrgt;
                }
            }
            return null;
        }
        return null;
    }

    public final void logExitTransLayerFromAllMethods(String exitMethod) {
        LongPressHorizontalScrollView longPressHorizontalScrollView;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        if (this.mIsLive) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("exit_method", exitMethod);
        int i = 1;
        if (!this.mHasScrolled && ((longPressHorizontalScrollView = this.mHorizontalScrollView) == null || !longPressHorizontalScrollView.getHasScrolled())) {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("has_scrolled", i);
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.mEnterTime);
        MusicCardExtKt.appendMusicCardParams(eventMapBuilderNewBuilder, this.mActionsManager.b);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_trans_layer_all_methods", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "logExitTransLayerFromAllMethods", "(Ljava/lang/String;)V", "0");
    }

    public final int replaceOptionItemsNotInHorizontalScrollViewWithNotInterestingReasonItems(LongPressNotInterestingReason reason) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinearLayout linearLayout = this.mOptionsView;
        int i = 0;
        if (linearLayout != null) {
            layoutTransition(linearLayout);
            int i2 = 0;
            for (View view : ViewGroupKt.getChildren(linearLayout)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view2 = view;
                if (i2 > 0) {
                    if (!(view2 instanceof C2229408hd)) {
                        view2.setVisibility(8);
                    } else {
                        view2.setVisibility(0);
                    }
                }
                i2 = i3;
            }
            linearLayout.requestLayout();
        }
        View view3 = this.mRootView;
        if (view3 != null && (layoutParams2 = view3.getLayoutParams()) != null) {
            i = layoutParams2.height;
        }
        View view4 = this.mRootView;
        if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
            layoutParams.height = getHeightForNotInterestingReasonDisplay(reason, i);
        }
        View view5 = this.mRootView;
        if (view5 != null) {
            view5.requestLayout();
        }
        tryToFixNPEWhenCallingOnTouch();
        return i;
    }

    public final void restoreOptionItemsNotInHorizontalScrollView(int i) {
        ViewGroup.LayoutParams layoutParams;
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            layoutTransition(linearLayout);
            int i2 = 0;
            for (View view : ViewGroupKt.getChildren(linearLayout)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view2 = view;
                if (i2 > 0) {
                    if (!(view2 instanceof C2229408hd)) {
                        view2.setVisibility(0);
                    } else {
                        view2.setVisibility(8);
                    }
                }
                i2 = i3;
            }
            linearLayout.requestLayout();
        }
        View view3 = this.mRootView;
        if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        View view4 = this.mRootView;
        if (view4 != null) {
            view4.requestLayout();
        }
        tryToFixNPEWhenCallingOnTouch();
    }

    private final boolean addLiveAdFeedbackOptionsViewIfNeed(ViewGroup viewGroup) {
        Object objCreateFailure;
        ILiveFeedbackManager iLiveFeedbackManager;
        List<AdFeedbackCategoryTag> adFeedbackCategoryTags;
        List<AdFeedbackCategoryTag> adNewFeedbackTags;
        Aweme aweme = this.aweme;
        if (aweme == null || !aweme.isAd() || !this.aweme.isLive()) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        Object objCreateFailure2 = null;
        try {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.aweme);
            if (awemeRawAdLIZIZ != null && (adNewFeedbackTags = awemeRawAdLIZIZ.getAdNewFeedbackTags()) != null) {
                Iterator<T> it = adNewFeedbackTags.iterator();
                while (it.hasNext()) {
                    jSONArray.put(FastJSONObject.anyToJSONObject(this.gsonUtils, (AdFeedbackCategoryTag) it.next()));
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.opt4", "alivadfeeopt5vifnee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return false;
        }
        JSONArray jSONArray2 = new JSONArray();
        try {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.aweme);
            if (awemeRawAdLIZIZ2 != null && (adFeedbackCategoryTags = awemeRawAdLIZIZ2.getAdFeedbackCategoryTags()) != null) {
                Iterator<T> it2 = adFeedbackCategoryTags.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(FastJSONObject.anyToJSONObject(this.gsonUtils, (AdFeedbackCategoryTag) it2.next()));
                }
                objCreateFailure2 = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ui.mas1.opt4", "alivadfeeopt5vifnee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null || (iLiveFeedbackManager = this.mLiveAdFeedbackManager) == null) {
            return false;
        }
        return iLiveFeedbackManager.addFeedbackView(this.mRootView, viewGroup, this.adNotInterestedShowViewList, jSONArray2, jSONArray, new ILiveFeedbackManager.Callback() { // from class: X.0eQN
            @Override // com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager.Callback
            public final void onFeedbackSubmitted() {
                this.LIZ.dismiss("direct_exit");
                DmtToast.makePositiveToast(this.LIZ.getContext(), R.string.__res_0x7f1122e0).show();
                OptionsDialogV2 optionsDialogV2 = this.LIZ;
                EventBusWrapper.post(new DeleteAwemeEvent(optionsDialogV2.aweme, optionsDialogV2.enterFrom, "OptionsDialogV2.submit"));
            }
        });
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Pair<Boolean, Float>> nextLiveData2;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Function2<LongPressPanelClickEvent, Bundle, Unit> function2LJJIIJ = this.config.LJJIIJ();
        if (function2LJJIIJ != null) {
            LongPressPanelClickEvent longPressPanelClickEvent = LongPressPanelClickEvent.DISMISS_DIALOG;
            Bundle bundle = new Bundle();
            bundle.putLong("duration", System.currentTimeMillis() - this.mEnterTime);
            bundle.putInt("extra_im_share_panel_type", 1);
            function2LJJIIJ.invoke(longPressPanelClickEvent, bundle);
        }
        showing = false;
        dismiss();
        sendMessageOnDismiss();
        IUserActiveViewModel mViewModel = getMViewModel();
        if (mViewModel != null) {
            mViewModel.onDialogDismiss();
        }
        logExitTransLayerFromAllMethods(exitMethod);
        EventBusWrapper.unregister(this);
        IMProxy.get().getContactService().LJIILL(this.mActionsManager.n, this.mShownContactItems);
        C1656390t62 c1656390t62LJJJJIZL = this.mActionsManager.LJJJJIZL();
        if (c1656390t62LJJJJIZL != null && (nextLiveData2 = c1656390t62LJJJJIZL.b) != null) {
            nextLiveData2.removeObserver(this.observer);
            nextLiveData2.setValue(new Pair<>(Boolean.FALSE, Float.valueOf(0.0f)));
        }
        C1656390t62 c1656390t62LJJJJIZL2 = this.mActionsManager.LJJJJIZL();
        if (c1656390t62LJJJJIZL2 != null && (nextLiveData = c1656390t62LJJJJIZL2.d) != null) {
            nextLiveData.removeObserver(this.externalShareCilckedObserver);
        }
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).setLongPressLayerShowing(false);
        Observer<C21337418Vl> observer = this.topViewObserver;
        if (observer != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(observer);
        }
        this.topViewObserver = null;
    }

    public final void insertShareToDairyToFirst(List<AbstractC1083370eBo> list) {
        Object next;
        OptionAction optionActionLIZ;
        if (list == null || list.isEmpty() || C10W6.LIZJ() == null || this.aweme == null || !AccountProxyService.userService().isLogin() || C21629519e6.LJIJI(this.aweme)) {
            return;
        }
        Iterator<AbstractC1083370eBo> it = list.iterator();
        while (it.hasNext() && !(it.next() instanceof C1083470eBy)) {
        }
        boolean zLJFF = C1093580eSH.LIZIZ.getCommonService().LJFF(this.aweme);
        final ActionsManager actionsManager = this.mActionsManager;
        actionsManager.getClass();
        UrlModel urlModelLJ = C10W6.LJ(C10W6.LIZJ());
        String string = BrandService.INSTANCE.getString("分享到{social_brand}");
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            string = orNull.abTestService().shareToDailyText();
        }
        OptionAction optionAction = new OptionAction(actionsManager) { // from class: X.0eQl
            @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }
        };
        C1083870eCc c1083870eCc = new C1083870eCc();
        c1083870eCc.LIZ = actionsManager;
        c1083870eCc.LIZIZ = zLJFF;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension = MonsterSingleTon.com_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension, "getServices(...)");
        Iterator it2 = setCom_ss_android_ugc_aweme_feed_ui_masklayer2_OptionActionExtension.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((OptionActionExtension) next).actionType() == 100) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        OptionActionExtension optionActionExtension = (OptionActionExtension) next;
        if (optionActionExtension != null && (optionActionLIZ = optionActionExtension.LIZ(c1083870eCc)) != null) {
            optionAction = optionActionLIZ;
        }
        list.add(new C1083300eBh(new C1083260eBd(urlModelLJ, string, 0, 0), optionAction, true));
    }

    public final void insertSpeedSwitchPanel(Pair<Boolean, Float> pair) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        ViewGroup.LayoutParams layoutParams;
        View view2 = null;
        if (removeSpeedSwitchPanel(pair.getFirst().booleanValue(), false)) {
            return;
        }
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == this.mHorizontalScrollView) {
            if (!this.mNeedMoreFriendCell && (view = this.mRootView) != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.height += (int) UIUtils.dip2Px(getContext(), 80.0f);
            }
            IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZIZ = C1072650duW.LIZIZ(context, this.mActionsManager, this.aweme, this.enterFrom);
            if (viewLIZIZ instanceof ViewGroup) {
                view2 = viewLIZIZ;
            }
            insertOptionItem(view2, 1);
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a3__res_0x7f0a0b51)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(pair.getSecond().floatValue() - UIUtils.dip2Px(view2.getContext(), 4.0f));
            }
        }
    }

    public final void logExitTransLayer(String enterMethod) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (this.mIsLive) {
            return;
        }
        String str = this.mActionsManager.e;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mEnterTime;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.mActionsManager.c);
        if (!Intrinsics.areEqual(str, "")) {
            enterMethod = str;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        Aweme aweme = this.mActionsManager.b;
        String requestId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.mActionsManager.b;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = this.mActionsManager.b;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_trans_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "logExitTransLayer", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ComponentActivity componentActivity;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Pair<Boolean, Float>> nextLiveData2;
        ComponentActivity componentActivity2;
        Observer<C21337418Vl> observer;
        super.onCreate(bundle);
        if (!this.needNormalInit) {
            return;
        }
        setContentView(R.layout.__res_0x7f0d083b);
        initView();
        if (this.topViewObserver == null) {
            this.topViewObserver = new AObjectS162S0100000_24(this, 74);
        }
        Activity activityIfNecessary = ActivityUtil.getActivityIfNecessary(getContext());
        String aid = null;
        if ((activityIfNecessary instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) activityIfNecessary) != null && (observer = this.topViewObserver) != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.observe(componentActivity2, observer, false);
        }
        EventBusWrapper.register(this);
        showing = true;
        Activity activityIfNecessary2 = ActivityUtil.getActivityIfNecessary(getContext());
        if ((activityIfNecessary2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityIfNecessary2) != null) {
            C1656390t62 c1656390t62LJJJJIZL = this.mActionsManager.LJJJJIZL();
            if (c1656390t62LJJJJIZL != null && (nextLiveData2 = c1656390t62LJJJJIZL.b) != null) {
                nextLiveData2.observe(componentActivity, this.observer);
            }
            C1656390t62 c1656390t62LJJJJIZL2 = this.mActionsManager.LJJJJIZL();
            if (c1656390t62LJJJJIZL2 != null && (nextLiveData = c1656390t62LJJJJIZL2.d) != null) {
                nextLiveData.observe(componentActivity, this.externalShareCilckedObserver);
            }
            MutableLiveData<Boolean> mutableLiveDataLJII = this.config.LJII();
            if (mutableLiveDataLJII != null) {
                mutableLiveDataLJII.observe(componentActivity, new C03GG(new ALambdaS908S0100000_24(this, 492)));
            }
        }
        CollectionSuccessSnackBarManager.a.LIZJ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C21692119oC c21692119oC = C21692119oC.LIZIZ;
        SnapshotAction snapshotAction = SnapshotAction.LONG_PRESS_PANEL;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        c21692119oC.LIZ(snapshotAction, aid);
        queryLivePushStatus();
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        companion.getInstance(context).setLongPressLayerShowing(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScanQrCodeResultEvent(C405640Fod event) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.aweme;
        if (aweme == null) {
            IMLog.LIZJ("aweme null");
            return;
        }
        if (!C21629519e6.LJJIZ(aweme)) {
            IMLog.LIZJ("isMsgFakeAweme false");
            return;
        }
        if (!Intrinsics.areEqual(this.aweme.getAid(), String.valueOf(event.LIZ))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid ");
            sb.append(this.aweme.getAid());
            sb.append(", msgIndex ");
            sb.append(event.LIZ);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        List<AbstractC1083370eBo> list = this.mOptionItems;
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                AbstractC1083370eBo abstractC1083370eBo = (AbstractC1083370eBo) it.next();
                if ((abstractC1083370eBo instanceof C1092510eQY) && (((C1092510eQY) abstractC1083370eBo).b instanceof C1090690eNc)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        list.add(i + 1, this.mActionsManager.z.getValue());
        doAddOptionItemViewWithHorizontalScroll(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addOptionItemView(java.util.List<X.AbstractC1083370eBo> r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2.addOptionItemView(java.util.List):void");
    }

    private final void insertOptionItem(View view, int i) {
        LinearLayout linearLayout;
        if (i >= -1 && view != null && (linearLayout = this.mOptionsView) != null) {
            layoutTransition(linearLayout);
            linearLayout.getLayoutTransition().setDuration(300L);
            linearLayout.addView(view, i);
        }
    }

    private final void addNotInterestingReasonItems(LongPressNotInterestingReason longPressNotInterestingReason, List<AbstractC1083370eBo> list) {
        ArrayList arrayList = new ArrayList();
        if (C1092340eQH.LIZ[longPressNotInterestingReason.ordinal()] == 1) {
            arrayList.add(this.mActionsManager.LJJII(LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_MENU));
            arrayList.add(this.mActionsManager.LJJII(LongPressNotInterestingReason.DISLIKE_MUSIC_IN_MENU));
            arrayList.add(this.mActionsManager.LJJII(LongPressNotInterestingReason.DISLIKE_TAG_IN_MENU));
            arrayList.add(this.mActionsManager.LJJII(LongPressNotInterestingReason.DISLIKE_NO_REASON_IN_MENU));
            list.addAll(arrayList);
        }
    }

    public final void insertOptionItem(int i, AbstractC1083370eBo item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (i < -1 || !(item instanceof C1092780eQz)) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C044R c044r = new C044R(context);
        item.getClass();
        Intrinsics.checkNotNullParameter(null, "desc");
        c044r.a.getClass();
        c044r.getContext();
        throw null;
    }

    private final int getHeightForNotInterestingReasonDisplay(LongPressNotInterestingReason longPressNotInterestingReason, int i) {
        int i2;
        int i3 = C1092340eQH.LIZ[longPressNotInterestingReason.ordinal()];
        int i4 = 0;
        if (i3 != 1 && i3 != 2) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        int i5 = C1092310eQE.LIZ;
        int iDip2Px = C1092310eQE.LJFF + ((int) UIUtils.dip2Px(getContext(), 12.0f));
        int i6 = this.mOffsetHeight;
        int i7 = this.mItemHeight;
        int i8 = i6 + (i2 * i7) + iDip2Px;
        if (this.mNeedMoreFriendCell) {
            i4 = i7;
        }
        int iDip2Px2 = i8 + i4;
        if (this.isAddSpeedPanel) {
            iDip2Px2 += (int) UIUtils.dip2Px(getContext(), 74.0f);
        }
        return RangesKt___RangesKt.coerceAtLeast(Math.max(iDip2Px2, this.mExpectHeight), i);
    }

    private final void mobCellCountDetail(int i, int i2) {
        float fMin = Math.min(i, 5.5f);
        String str = this.actionPage;
        String str2 = "search_result_all_cover";
        if (!Intrinsics.areEqual(str, "search_result_all_cover")) {
            str2 = "search_result_video_cover";
            if (!Intrinsics.areEqual(str, "search_result_video_cover")) {
                str2 = this.mActionsManager.c;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("cell_cnt", Float.valueOf(fMin));
        eventMapBuilderNewBuilder.appendParam("cell_height", Float.valueOf(fMin * 56.0f));
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_layer_cell_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2", "mobCellCountDetail", "(II)V", "0");
    }

    private final void processLiveNotify(C1092510eQY c1092510eQY, OptionDescItemLayout optionDescItemLayout) {
        int notificationIconResId;
        String ownerUserIdString;
        Room roomLIZ;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        ILiveService iLiveService = (ILiveService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class));
        OptionAction optionAction = c1092510eQY.b;
        if (optionAction instanceof LiveNotifyAction) {
            long j = this.mLivePushStatus;
            if (j != 0) {
                ((LiveNotifyAction) optionAction).i = j;
                if (iLiveService != null) {
                    notificationIconResId = iLiveService.getNotificationIconResId(j);
                } else {
                    notificationIconResId = R.drawable.__res_0x7f081512;
                }
                if (!this.mIsSendLog) {
                    if (iLiveService != null) {
                        long j2 = this.mLivePushStatus;
                        Aweme aweme = this.aweme;
                        if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || (ownerUserIdString = roomLIZ.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "0";
                        }
                        iLiveService.logNotificationShow(j2, ownerUserIdString, "long_press");
                    }
                    this.mIsSendLog = true;
                }
                C1092220eQ5 c1092220eQ5 = c1092510eQY.a;
                optionDescItemLayout.LIZJ(new C1092220eQ5(notificationIconResId, c1092220eQ5.LIZIZ, c1092220eQ5.LJ));
            }
            this.mLiveNotifyView = optionDescItemLayout;
            this.mLiveNotifyAction = (LiveNotifyAction) c1092510eQY.b;
        }
    }

    public final boolean removeSpeedSwitchPanel(boolean z, boolean z2) {
        Object tag;
        NextLiveData<Pair<Boolean, Float>> nextLiveData;
        View view;
        ViewGroup.LayoutParams layoutParams;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 1)) != null) {
            tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
        } else {
            tag = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(tag, "speed_panel");
        if (!z) {
            if (zAreEqual) {
                if (!this.mNeedMoreFriendCell && (view = this.mRootView) != null && (layoutParams = view.getLayoutParams()) != null) {
                    layoutParams.height -= (int) UIUtils.dip2Px(getContext(), 80.0f);
                }
                removeOptionItem(1);
                if (z2) {
                    LinearLayout linearLayout2 = this.mOptionsItemTargetLayout;
                    if (linearLayout2 != null) {
                        Iterator<View> it = new C824820WHd(linearLayout2).iterator();
                        while (true) {
                            C824810WHc c824810WHc = (C824810WHc) it;
                            if (!c824810WHc.hasNext()) {
                                break;
                            }
                            ((View) c824810WHc.next()).setSelected(false);
                        }
                    }
                    C1656390t62 c1656390t62LJJJJIZL = this.mActionsManager.LJJJJIZL();
                    if (c1656390t62LJJJJIZL != null && (nextLiveData = c1656390t62LJJJJIZL.b) != null) {
                        nextLiveData.setValue(new Pair<>(Boolean.FALSE, Float.valueOf(0.0f)));
                    }
                }
            }
            return true;
        }
        return false;
    }

    private final void configTwoLineItems(List<C1092510eQY> list, int i) {
        LinearLayout linearLayout;
        if (this.mOptionsItemTargetLayout == null || this.mLiveSecondOptionItemLayout == null) {
            return;
        }
        int i2 = C1092310eQE.LIZ;
        C1092310eQE.LJIIIIZZ = list.size();
        int i3 = 0;
        if (list.size() <= 6) {
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1092510eQY c1092510eQY = (C1092510eQY) obj;
                int i5 = C1092310eQE.LIZ;
                LinearLayout.LayoutParams layoutParamsLIZIZ = C1092310eQE.LIZIZ(i, list.size(), i3);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                insertItemIntoHorizontalScroll(c1092510eQY, layoutParamsLIZIZ, context, this.mOptionsItemTargetLayout, -1);
                if (!this.hasDislikeShowLogged) {
                    OptionAction optionAction = c1092510eQY.b;
                    if (optionAction instanceof InterfaceC928680aAJ) {
                        optionAction.LIZJ(AFLambdaS356S0000000_4.get$arr$(320));
                        this.hasDislikeShowLogged = true;
                    }
                }
                i3 = i4;
            }
            return;
        }
        LinearLayout linearLayout2 = this.mLiveSecondOptionItemLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        int i6 = 0;
        for (Object obj2 : CollectionsKt___CollectionsKt.chunked(list, (int) Math.ceil(list.size() / 2.0d))) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List list2 = (List) obj2;
            int i8 = 0;
            for (Object obj3 : list2) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1092510eQY c1092510eQY2 = (C1092510eQY) obj3;
                int i10 = C1092310eQE.LIZ;
                LinearLayout.LayoutParams layoutParamsLIZIZ2 = C1092310eQE.LIZIZ(i, list2.size(), i8);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (i6 % 2 == 0) {
                    linearLayout = this.mOptionsItemTargetLayout;
                } else {
                    linearLayout = this.mLiveSecondOptionItemLayout;
                }
                insertItemIntoHorizontalScroll(c1092510eQY2, layoutParamsLIZIZ2, context2, linearLayout, -1);
                if (!this.hasDislikeShowLogged) {
                    OptionAction optionAction2 = c1092510eQY2.b;
                    if (optionAction2 instanceof InterfaceC928680aAJ) {
                        optionAction2.LIZJ(AFLambdaS356S0000000_4.get$arr$(320));
                        this.hasDislikeShowLogged = true;
                    }
                }
                i8 = i9;
            }
            i6 = i7;
        }
    }

    public final void replaceHorizontalOptionItem(View replaceView, List<? extends C1092510eQY> items) {
        int iIndexOfChild;
        Intrinsics.checkNotNullParameter(replaceView, "replaceView");
        Intrinsics.checkNotNullParameter(items, "items");
        LinearLayout linearLayout = this.mOptionsItemTargetLayout;
        if (linearLayout == null || (iIndexOfChild = linearLayout.indexOfChild(replaceView)) < 0) {
            return;
        }
        LayoutTransition layoutTransition = new LayoutTransition();
        InterpolatorC836940Wld interpolatorC836940Wld = new InterpolatorC836940Wld(19);
        int i = 2;
        layoutTransition.setInterpolator(2, interpolatorC836940Wld);
        char c = 0;
        layoutTransition.setInterpolator(0, interpolatorC836940Wld);
        layoutTransition.setDuration(400L);
        layoutTransition.setAnimateParentHierarchy(false);
        linearLayout.setLayoutTransition(layoutTransition);
        int left = replaceView.getLeft();
        int top = replaceView.getTop();
        int bottom = replaceView.getBottom();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(linearLayout, iIndexOfChild);
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(getContext()));
        int childCount = linearLayout.getChildCount() + items.size();
        C1092310eQE.LIZ(iPx2dp, childCount);
        int i2 = left + C1092310eQE.LJ;
        int i3 = 0;
        for (Object obj : items) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            LinearLayout.LayoutParams layoutParamsLIZIZ = C1092310eQE.LIZIZ(iPx2dp, childCount, iIndexOfChild);
            int[] iArr = new int[i];
            iArr[c] = left;
            iArr[1] = ((C1092310eQE.LJ + layoutParamsLIZIZ.leftMargin + layoutParamsLIZIZ.rightMargin) * i3) + left;
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("left", iArr);
            int[] iArr2 = new int[i];
            iArr2[0] = top;
            iArr2[1] = top;
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt("top", iArr2);
            int[] iArr3 = new int[i];
            iArr3[0] = i2;
            iArr3[1] = i2 + ((C1092310eQE.LJ + layoutParamsLIZIZ.leftMargin + layoutParamsLIZIZ.rightMargin) * i3);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(null, propertyValuesHolderOfInt, propertyValuesHolderOfInt2, PropertyValuesHolder.ofInt("right", iArr3), PropertyValuesHolder.ofInt("bottom", bottom, bottom), PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f));
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
            linearLayout.getLayoutTransition().setAnimator(2, objectAnimatorOfPropertyValuesHolder);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            i = 2;
            insertItemIntoHorizontalScroll((C1092510eQY) obj, layoutParamsLIZIZ, context, this.mOptionsItemTargetLayout, iIndexOfChild);
            iIndexOfChild++;
            i3 = i4;
            c = 0;
        }
        int childCount2 = linearLayout.getChildCount();
        while (iIndexOfChild < childCount2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, iIndexOfChild), C1092310eQE.LIZIZ(iPx2dp, childCount, iIndexOfChild));
            iIndexOfChild++;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OptionsDialogV2(Context context, LongPressDialogConfig config) {
        int iIntValue;
        String str;
        int iIntValue2;
        boolean zBooleanValue;
        boolean zIsLive;
        boolean zIsHotSpotRankCard;
        boolean zIsFeedPlayable;
        boolean zIsInteractiveVideo;
        int screenHeight;
        boolean z;
        long pushStatus;
        Room roomLIZ;
        com.bytedance.android.live.base.model.user.User owner;
        FollowInfo followInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        String strLIZ = config.LIZ();
        if (!Intrinsics.areEqual(strLIZ, "search_result_all_cover") && !Intrinsics.areEqual(strLIZ, "search_result_video_cover")) {
            Integer numLJ = config.LJ();
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = R.style.__res_0x7f120732;
            }
        } else {
            iIntValue = R.style.__res_0x7f120718;
        }
        super(context, iPadCustomViewServiceLIZIZ.LJIIIIZZ(iIntValue, false));
        this.config = config;
        Aweme awemeLIZLLL = config.LIZLLL();
        this.aweme = awemeLIZLLL;
        String strLJIIIZ = config.LJIIIZ();
        strLJIIIZ = strLJIIIZ == null ? "" : strLJIIIZ;
        this.enterFrom = strLJIIIZ;
        Boolean boolLJJIII = config.LJJIII();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLJJIII, bool)) {
            str = "click_download_icon";
        } else {
            str = "click_share_icon";
        }
        this.panelType = str;
        String strLJJIIZ = config.LJJIIZ();
        strLJJIIZ = strLJJIIZ == null ? "" : strLJJIIZ;
        this.previousPage = strLJJIIZ;
        String strLJIIJ = config.LJIIJ();
        strLJIIJ = strLJIIJ == null ? "" : strLJIIJ;
        this.enterMethod = strLJIIJ;
        String strLJJIIZI = config.LJJIIZI();
        strLJJIIZI = strLJJIIZI == null ? "" : strLJJIIZI;
        this.scene = strLJJIIZI;
        this.onLiveReportClickListener = config.LJJIIJZLJL();
        Integer numLIZIZ = config.LIZIZ();
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.actionSource = iIntValue2;
        String strLIZ2 = config.LIZ();
        String str2 = strLIZ2 != null ? strLIZ2 : "";
        this.actionPage = str2;
        Boolean boolLJIL = config.LJIL();
        if (boolLJIL != null) {
            zBooleanValue = boolLJIL.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.needOptionItem = zBooleanValue;
        if (awemeLIZLLL != null) {
            zIsLive = awemeLIZLLL.isLive();
        } else {
            zIsLive = false;
        }
        this.mIsLive = zIsLive;
        if (awemeLIZLLL != null) {
            zIsHotSpotRankCard = awemeLIZLLL.isHotSpotRankCard();
        } else {
            zIsHotSpotRankCard = false;
        }
        this.mHotSpotRank = zIsHotSpotRankCard;
        this.mIsMsgFakeAweme = C21629519e6.LJJIZ(awemeLIZLLL);
        if (awemeLIZLLL != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
            zIsFeedPlayable = awemeRawAdLIZIZ2.isFeedPlayable();
        } else {
            zIsFeedPlayable = false;
        }
        this.mIsPlayable = zIsFeedPlayable;
        if (awemeLIZLLL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
            zIsInteractiveVideo = awemeRawAdLIZIZ.isInteractiveVideo();
        } else {
            zIsInteractiveVideo = false;
        }
        this.mIsInteractiveVideo = zIsInteractiveVideo;
        if (C151700bI.LIZ) {
            screenHeight = (UIUtils.getScreenHeight(context) * 3) / 5;
        } else {
            screenHeight = (UIUtils.getScreenHeight(context) * 2) / 3;
        }
        this.mMaxHeight = screenHeight;
        this.mItemHeight = (int) UIUtils.dip2Px(context, 56.0f);
        this.mOffsetHeight = (int) UIUtils.dip2Px(context, 24.0f);
        if (awemeLIZLLL == null && !Intrinsics.areEqual(config.LJIJJ(), bool)) {
            z = false;
        } else {
            z = true;
        }
        this.mNeedMoreFriendCell = z;
        this.mNeedMobScroll = true;
        this.gsonUtils = GsonProvider.CC.get().getGson();
        this.adNotInterestedShowViewList = new ArrayList();
        this.mOptionItems = new ArrayList();
        ActionsManager actionsManager = new ActionsManager(this, awemeLIZLLL, strLJIIIZ, strLJJIIZ, strLJIIJ.length() == 0 ? "long_press" : strLJIIJ, context, strLJJIIZI, str2, config.LJJIJIIJI(), str, null, null, 3072);
        actionsManager.f10109t = config.LJIJI().LIZJ();
        if (actionsManager.LJJJJLL()) {
            actionsManager.n.getExtras().putString("search_id", actionsManager.f10109t);
        }
        String strLJ = config.LJIJI().LJ();
        if (actionsManager.LJJJJLL()) {
            actionsManager.n.getExtras().putString("search_result_id", strLJ);
        }
        String strLIZLLL = config.LJIJI().LIZLLL();
        if (actionsManager.LJJJJLL()) {
            actionsManager.n.getExtras().putString("search_keyword", strLIZLLL);
        }
        actionsManager.LJJJLL(config.LJIJI().LIZIZ());
        Bundle bundleLJIILIIL = config.LJIILIIL();
        if (bundleLJIILIIL != null) {
            actionsManager.n.getExtras().putAll(bundleLJIILIIL);
        }
        actionsManager.u = config.LJIJI().LIZ();
        actionsManager.x = config.LJJIJ();
        actionsManager.y = config.LJIIZILJ();
        this.mActionsManager = actionsManager;
        this.mShownContactItems = new LinkedHashSet();
        this.mViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 556));
        this.mSendMessageTargets = new LinkedHashSet<>();
        this.mScreenHeight = ScreenUtils.getScreenHeight(context);
        this.observer = new AObjectS162S0100000_24(this, 73);
        this.externalShareCilckedObserver = new AObjectS162S0100000_24(this, 72);
        this.needNormalInit = true;
        this.mOptionLineNum = 1 ^ (config.LJI() ? 1 : 0);
        if (awemeLIZLLL != null && (roomLIZ = AwemeUtilsKt.LIZ(awemeLIZLLL)) != null && (owner = roomLIZ.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 2;
        }
        this.mLivePushStatus = pushStatus;
        this.cd = new CompositeDisposable();
        this.initTime = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void insertItemIntoHorizontalScroll(X.C1092510eQY r6, android.widget.LinearLayout.LayoutParams r7, android.content.Context r8, android.widget.LinearLayout r9, int r10) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r6.b
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DanMakuSwitchAction
            r4 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L14
            boolean r0 = r6 instanceof X.C1092570eQe
            if (r0 != 0) goto L7f
            int r0 = X.C224100my.LIZ
            int r1 = X.C224100my.LIZ
            r0 = 1
            if (r1 != r0) goto L7f
        L14:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout r2 = new com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout
            r0 = 6
            r2.<init>(r8, r4, r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2145(0x861, float:3.006E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r1 = r6.b
            boolean r0 = r1 instanceof X.C1092290eQC
            if (r0 == 0) goto L35
            X.0eQC r1 = (X.C1092290eQC) r1
            boolean r0 = r1.j
            if (r0 != 0) goto L32
            r3 = 1056964608(0x3f000000, float:0.5)
        L32:
            r2.setAlpha(r3)
        L35:
            X.0eQ5 r0 = r6.a
            r2.LIZJ(r0)
            r0 = 2131235514(0x7f0812ba, float:1.8087224E38)
            r2.setBackgroundResource(r0)
            r5.processLiveNotify(r6, r2)
            if (r9 == 0) goto L48
            r9.addView(r2, r10, r7)
        L48:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r3 = r6.b
            boolean r0 = r3 instanceof X.C1092110ePu
            if (r0 == 0) goto L50
            r5.adCommentLayout = r2
        L50:
            boolean r0 = r6 instanceof X.C1092490eQW
            if (r0 == 0) goto L7e
            r0 = r6
            X.0eQW r0 = (X.C1092490eQW) r0
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r1 = r0.c
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.UNFOLLOW
            if (r1 == r0) goto L61
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.FOLLOW
            if (r1 != r0) goto L63
        L61:
            r5.liveFollowItemView = r2
        L63:
            X.0eQW r6 = (X.C1092490eQW) r6
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r1 = r6.c
            com.bytedance.android.live.base.model.longpresspanel.ItemIdentity r0 = com.bytedance.android.live.base.model.longpresspanel.ItemIdentity.DANMAKU_SETTING
            if (r1 != r0) goto L7e
            r5.liveDanmakuItemView = r2
            boolean r0 = r3 instanceof X.C1092270eQA
            if (r0 == 0) goto L7e
            X.0eQA r3 = (X.C1092270eQA) r3
            if (r3 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r0 = r3.h
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r0.o
            java.lang.String r0 = "livesdk_preview_bullet_comment_icon_show"
            r3.LJ(r1, r0)
        L7e:
            return
        L7f:
            X.05Ei r2 = new X.05Ei
            r2.<init>(r8)
            Y.ACListenerS16S0200000_2 r1 = new Y.ACListenerS16S0200000_2
            r0 = 550(0x226, float:7.71E-43)
            r1.<init>(r6, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r1 = r6.b
            boolean r0 = r1 instanceof X.C1092290eQC
            if (r0 == 0) goto L9f
            X.0eQC r1 = (X.C1092290eQC) r1
            boolean r0 = r1.j
            if (r0 != 0) goto L9c
            r3 = 1056964608(0x3f000000, float:0.5)
        L9c:
            r2.setAlpha(r3)
        L9f:
            X.0eQ5 r0 = r6.a
            r2.LIZJ(r0)
            r0 = 2131235517(0x7f0812bd, float:1.808723E38)
            r2.setBackgroundResource(r0)
            r5.processLiveNotify(r6, r2)
            if (r9 == 0) goto L48
            r9.addView(r2, r10, r7)
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2.insertItemIntoHorizontalScroll(X.0eQY, android.widget.LinearLayout$LayoutParams, android.content.Context, android.widget.LinearLayout, int):void");
    }
}
