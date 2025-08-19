package com.ss.android.ugc.aweme.follow_shoot;

import X.C098S;
import X.C0WXY;
import X.C1056630dUg;
import X.C1075160dyZ;
import X.C10FK;
import X.C1334640kj5;
import X.C1338760kpj;
import X.C1690690tzM;
import X.C1776250wDM;
import X.C19314910ae;
import X.C1BSL;
import X.C1EDE;
import X.C1EDV;
import X.C21588719Uc;
import X.C21589719Um;
import X.C21629519e6;
import X.C853520XTn;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1217110hfW;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.movie.view.MovieDetailActivity;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.prop.activity.StickerPropDetailActicity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.ALambdaS993S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public class BaseToolsDetailFragment extends DuxBasicPanel implements QViewModelOwner, Disposable {
    public static final C1EDV Companion = new Object() { // from class: X.1EDV
    };
    public AppBarLayout appBar;
    public boolean appbarFullShow;
    public View bottomView;
    public ViewStub challengePopupViewStub;
    public View contentContainer;
    public BaseToolsNestedCoordinatorLayout contentView;
    public float curPanelOffset;
    public int currentOffset;
    public View favouriteBtn;
    public View grabber;
    public boolean halfDetailPageOpt;
    public View halfShareBtn;
    public boolean hasAutoFold;
    public boolean hasMoveUp;
    public View headContainer;
    public View headerContainer;
    public VideoScalingParams initFeedScaleParams;
    public float initialY;
    public boolean isFling;
    public boolean isMoveToFull;
    public boolean isMusicPlay;
    public boolean isScrolling;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public boolean mStatusViewValid;
    public int minOffset;
    public InterfaceC2209508eQ onCommentTransYStartListener;
    public InterfaceC1058130dX6 onPanelHeightChangeListener;
    public InterfaceC1058140dX7 onPanelTransYStartListener;
    public OnShowHeightChangeListener onShowHeightChangeListener;
    public float panelHeight;
    public Pair<Integer, Integer> previousSize;
    public View propTitleView;
    public Query query;
    public boolean setIntercept;
    public View shareBtn;
    public View slotContainer;
    public boolean statusDarkColor;
    public DmtTextView title;
    public FrameLayout titleBarWidgetContainer;
    public View titleCustomize;
    public View underHeaderInteractiveView;
    public DmtTextView useCount;
    public final /* synthetic */ C1075160dyZ $$delegate_0 = new C1075160dyZ();
    public String curDetailPage = "";
    public String mvTypeString = "";
    public String enterFrom = "";
    public String enterMethod = "";
    public boolean initFeedPlay = true;
    public MutableLiveData<Boolean> isHalfScreen = new MutableLiveData<>(Boolean.TRUE);
    public final AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = new AppBarLayout.OnOffsetChangedListener() { // from class: X.1EDS
        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
            boolean z;
            float f;
            Float fValueOf;
            BottomSheetBehavior<FrameLayout> behavior;
            View view;
            if (this.a.isMusicPage()) {
                return;
            }
            BaseToolsDetailFragment baseToolsDetailFragment = this.a;
            baseToolsDetailFragment.minOffset = Math.min(baseToolsDetailFragment.minOffset, i);
            BaseToolsDetailFragment baseToolsDetailFragment2 = this.a;
            baseToolsDetailFragment2.currentOffset = i;
            if (baseToolsDetailFragment2.isExpandable() ? i < 0 : i <= 0) {
                BottomSheetBehavior<FrameLayout> behavior2 = this.a.getBehavior();
                if (behavior2 != null) {
                    behavior2.f7510m = false;
                }
            } else {
                BottomSheetBehavior<FrameLayout> behavior3 = this.a.getBehavior();
                if (behavior3 != null) {
                    behavior3.f7510m = true;
                }
            }
            BaseToolsDetailFragment baseToolsDetailFragment3 = this.a;
            if (i >= 0) {
                z = true;
            } else {
                z = false;
            }
            baseToolsDetailFragment3.setAppbarFullShow(z);
            float fAbs = Math.abs(i) / 255.0f;
            if (fAbs < 0.0f) {
                f = 0.0f;
            } else if (fAbs > 1.0f) {
                f = 1.0f;
            } else {
                f = fAbs;
            }
            DmtTextView dmtTextView = this.a.title;
            if (dmtTextView != null) {
                dmtTextView.setAlpha(f);
            }
            View view2 = this.a.titleCustomize;
            if (view2 != null) {
                view2.setAlpha(1.0f - f);
            }
            View view3 = this.a.favouriteBtn;
            if (view3 != null) {
                view3.setAlpha(f);
            }
            if (!this.a.getHalfDetailPageOpt() && (view = this.a.shareBtn) != null) {
                view.setAlpha(f);
            }
            DmtTextView dmtTextView2 = this.a.useCount;
            if (dmtTextView2 != null) {
                dmtTextView2.setAlpha(f);
            }
            if (this.a.getHalfDetailPageOpt() && (behavior = this.a.getBehavior()) != null && behavior.o == 3) {
                BaseToolsDetailFragment baseToolsDetailFragment4 = this.a;
                if (!baseToolsDetailFragment4.isViewVisibility(baseToolsDetailFragment4.propTitleView)) {
                    DmtTextView dmtTextView3 = this.a.title;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setAlpha(1.0f);
                    }
                    DmtTextView dmtTextView4 = this.a.useCount;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setAlpha(1.0f);
                    }
                } else {
                    DmtTextView dmtTextView5 = this.a.title;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setAlpha(0.0f);
                    }
                    DmtTextView dmtTextView6 = this.a.useCount;
                    if (dmtTextView6 != null) {
                        dmtTextView6.setAlpha(0.0f);
                    }
                }
                BaseToolsDetailFragment baseToolsDetailFragment5 = this.a;
                if (!baseToolsDetailFragment5.isViewVisibility(baseToolsDetailFragment5.underHeaderInteractiveView)) {
                    View view4 = this.a.favouriteBtn;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                } else {
                    View view5 = this.a.favouriteBtn;
                    if (view5 != null) {
                        view5.setAlpha(0.0f);
                    }
                }
            }
            C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BaseToolsDetailFragment.kt OnOffsetChangedListener], tools detail, 处理手势, 设置标题alpha=");
            sb.append(f);
            sb.append(", 实际标题alpha=");
            DmtTextView dmtTextView7 = this.a.title;
            CharSequence text = null;
            if (dmtTextView7 != null) {
                fValueOf = Float.valueOf(dmtTextView7.getAlpha());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", alpha=");
            sb.append(fAbs);
            sb.append(", offset=");
            sb.append(i);
            sb.append(", 标题text=");
            DmtTextView dmtTextView8 = this.a.title;
            if (dmtTextView8 != null) {
                text = dmtTextView8.getText();
            }
            sb.append((Object) text);
            ToolsLogUtil.d(c423330Gc4, StringBuilderCache.release(sb));
        }
    };
    public final Lazy mTouchSlop$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 301));
    public final Lazy mFeedContext$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(339));
    public final Lazy uiManager$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(311));
    public final Lazy factory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(406));

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.$$delegate_0.dispose();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/follow_shoot/BaseToolsDetailFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseToolsDetailFragment";
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.$$delegate_0.isDisposed();
    }

    public QModel qModel() {
        return null;
    }

    public void register(Disposable disposable) {
        this.$$delegate_0.LIZ(disposable);
    }

    public List<Pair<Integer, QPresenter>> subPresenters() {
        return null;
    }

    /* loaded from: classes14.dex */
    public final class RootModule extends QUIModule {
        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final String moduleName() {
            return "BaseToolsDetailFragment$RootModule";
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final View onCreateView(Context context, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(context, "context");
            return null;
        }

        @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
        public final QIPresenter presenter() {
            throw null;
        }
    }

    public AppBarLayout getAppBar() {
        return this.appBar;
    }

    public final boolean getAppbarFullShow() {
        return this.appbarFullShow;
    }

    public String getCurDetailPage() {
        return this.curDetailPage;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public boolean getHalfDetailPageOpt() {
        return this.halfDetailPageOpt;
    }

    public final boolean getHasMoveUp() {
        return this.hasMoveUp;
    }

    public View getHeaderView() {
        return this.headerContainer;
    }

    public final BottomSheetBehavior<FrameLayout> getMBehavior() {
        return this.mBehavior;
    }

    public final boolean getMStatusViewValid() {
        return this.mStatusViewValid;
    }

    public String getMvTypeString() {
        return this.mvTypeString;
    }

    public final InterfaceC2209508eQ getOnCommentTransYStartListener() {
        return this.onCommentTransYStartListener;
    }

    public final AppBarLayout.OnOffsetChangedListener getOnOffsetChangedListener() {
        return this.onOffsetChangedListener;
    }

    public final InterfaceC1058130dX6 getOnPanelHeightChangeListener() {
        return this.onPanelHeightChangeListener;
    }

    public final InterfaceC1058140dX7 getOnPanelTransYStartListener() {
        return this.onPanelTransYStartListener;
    }

    public final OnShowHeightChangeListener getOnShowHeightChangeListener() {
        return this.onShowHeightChangeListener;
    }

    public final boolean getStatusDarkColor() {
        return this.statusDarkColor;
    }

    public View getTitleBarView() {
        return this.title;
    }

    public boolean isActivityLightStatusBar() {
        return this.statusDarkColor;
    }

    public final MutableLiveData<Boolean> isHalfScreen() {
        return this.isHalfScreen;
    }

    public boolean isMusicPlay() {
        return this.isMusicPlay;
    }

    public final boolean isViewValid() {
        return this.mStatusViewValid;
    }

    public Dialog getPanelDialog() {
        return getDialog();
    }

    private final void appBarTouch() {
        AppBarLayout appBar = getAppBar();
        if (appBar != null) {
            appBar.addOnOffsetChangedListener(this.onOffsetChangedListener);
        }
    }

    private final InterfaceC1659530tB6 getMFeedContext() {
        return (InterfaceC1659530tB6) this.mFeedContext$delegate.getValue();
    }

    private final void handleTouchConflict() {
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (behavior != null) {
            behavior.f7508J = new C10FK() { // from class: X.1EDT
                @Override // X.C10FK
                public final /* synthetic */ boolean LIZ(MotionEvent motionEvent) {
                    return false;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x0117  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZJ(int r8, int r9, android.view.MotionEvent r10) {
                    /*
                        Method dump skipped, instructions count: 284
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1EDT.LIZJ(int, int, android.view.MotionEvent):boolean");
                }

                @Override // X.C10FK
                public final boolean LIZIZ(MotionEvent motionEvent, int i, int i2, C775870UOw c775870UOw) {
                    return LIZJ(i, i2, motionEvent);
                }
            };
        }
    }

    private final void onStopNestedScroll() {
        BaseToolsNestedCoordinatorLayout baseToolsNestedCoordinatorLayout = this.contentView;
        if (baseToolsNestedCoordinatorLayout != null) {
            baseToolsNestedCoordinatorLayout.setOnStopNestedScrollListener(new InterfaceC1217110hfW() { // from class: X.1EDU
                @Override // X.InterfaceC1217110hfW
                public final void LIZ() {
                    this.LIZ.isScrolling = true;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onNestedScroll,isScrolling=");
                    sb.append(this.LIZ.isScrolling);
                    sb.append(",isFling=");
                    sb.append(this.LIZ.isFling);
                    log.d("BaseToolsDetailFragment", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1217110hfW
                public final void LIZIZ() {
                    this.LIZ.isFling = true;
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onNestedFling,isScrolling=");
                    sb.append(this.LIZ.isScrolling);
                    sb.append(",isFling=");
                    sb.append(this.LIZ.isFling);
                    log.d("BaseToolsDetailFragment", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1217110hfW
                public final void LIZJ(int i) {
                    BaseToolsDetailFragment baseToolsDetailFragment = this.LIZ;
                    baseToolsDetailFragment.isScrolling = false;
                    if (i == 1) {
                        baseToolsDetailFragment.isFling = false;
                    }
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStopNestedScroll,isScrolling=");
                    sb.append(this.LIZ.isScrolling);
                    sb.append(",isFling=");
                    sb.append(this.LIZ.isFling);
                    log.d("BaseToolsDetailFragment", StringBuilderCache.release(sb));
                    this.LIZ.fullToHalf();
                }
            });
        }
    }

    private final void presenterInitView() {
        appBarTouch();
        handleTouchConflict();
        onStopNestedScroll();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public ViewModelProvider.Factory getFactory() {
        return (ViewModelProvider.Factory) this.factory$delegate.getValue();
    }

    public final int getMTouchSlop() {
        return ((Number) this.mTouchSlop$delegate.getValue()).intValue();
    }

    public final Query getQuery() {
        Query query = this.query;
        if (query != null) {
            return query;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    public final QUIManager getUiManager() {
        return (QUIManager) this.uiManager$delegate.getValue();
    }

    public final boolean isMusicPage() {
        return TextUtils.equals(getCurDetailPage(), "single_song");
    }

    private final void handleStatusBarColor() {
        Window window;
        FragmentActivity activity = getActivity();
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        C853520XTn.LJIILLIIL(activity, window, !this.statusDarkColor);
    }

    private final void setOnKeyListener() {
        Dialog panelDialog;
        if (!isExpandable() && (panelDialog = getPanelDialog()) != null) {
            panelDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0khh
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4 && keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity != null && shouldFinishActivity(validTopActivity)) {
            validTopActivity.finish();
        }
        super.dismissAllowingStateLoss();
    }

    public C1EDE getBottomSheetBehaviorCallBack() {
        List<C1EDE> list;
        if (!configIsInitialized() || (list = getConfig().LJIJJ) == null) {
            return null;
        }
        return (C1EDE) CollectionsKt___CollectionsKt.firstOrNull((List) list);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mStatusViewValid = false;
        AppBarLayout appBar = getAppBar();
        if (appBar != null) {
            appBar.removeOnOffsetChangedListener(this.onOffsetChangedListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        getUiManager().unbind(RootModule.class);
        this.mStatusViewValid = false;
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    private final void autoFoldAppbar() {
        AppBarLayout appBarLayout;
        if (!getHalfDetailPageOpt() && this.appbarFullShow && !this.isScrolling && !this.isFling && this.curPanelOffset == 1.0f && (appBarLayout = this.appBar) != null) {
            appBarLayout.setExpanded(false, false);
        }
    }

    private final void handleBehavior() {
        C1EDE bottomSheetBehaviorCallBack = getBottomSheetBehaviorCallBack();
        if (bottomSheetBehaviorCallBack != null && (bottomSheetBehaviorCallBack instanceof C0WXY)) {
            C0WXY c0wxy = (C0WXY) bottomSheetBehaviorCallBack;
            c0wxy.b = new ALambdaS993S0100000_4(this, 5);
            c0wxy.e = new ALambdaS941S0100000_4(this, 49);
            c0wxy.c = new ALambdaS933S0100000_49(this, BalanceExecutionNormalLow.ID);
            c0wxy.d = new ALambdaS933S0100000_49(this, 161);
        }
    }

    public BottomSheetBehavior<FrameLayout> getBehavior() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        Dialog panelDialog = getPanelDialog();
        if (panelDialog != null && (panelDialog instanceof BottomSheetDialog)) {
            BottomSheetBehavior<FrameLayout> behavior = ((BottomSheetDialog) panelDialog).getBehavior();
            this.mBehavior = behavior;
            if (!isExpandable()) {
                behavior.l = false;
                behavior.setState(3);
                onStateChanged(behavior.o, true);
            }
            return behavior;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        BaseToolsDetailPanelDialog baseToolsDetailPanelDialog;
        Window window;
        super.onStop();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f12033d);
        }
        if (!isExpandable()) {
            Dialog panelDialog = getPanelDialog();
            if ((panelDialog instanceof BaseToolsDetailPanelDialog) && (baseToolsDetailPanelDialog = (BaseToolsDetailPanelDialog) panelDialog) != null) {
                baseToolsDetailPanelDialog.cancelAnimation();
            }
        }
    }

    public final void fullToHalf() {
        BottomSheetBehavior<FrameLayout> behavior;
        if (!getHalfDetailPageOpt() && (behavior = getBehavior()) != null && behavior.o == 3 && !this.isScrolling && !this.isFling && Math.abs(this.currentOffset) <= Math.abs(this.minOffset) * 0.9d) {
            behavior.setState(4);
            AppBarLayout appBarLayout = this.appBar;
            if (appBarLayout != null) {
                appBarLayout.setExpanded(true, false);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x002f  */
    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStart() {
        /*
            r13 = this;
            super.onStart()
            androidx.fragment.app.FragmentActivity r1 = r13.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = X.C853520XTn.LJ(r1)
            r5 = 1
            r0 = r0 ^ 1
            r13.statusDarkColor = r0
            java.lang.String r1 = r13.getCurDetailPage()
            java.lang.String r4 = r13.getEnterFrom()
            java.lang.String r3 = r13.getEnterMethod()
            java.lang.String r0 = "curDetailPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            java.lang.String r2 = ""
            switch(r0) {
                case -2013775461: goto L5a;
                case -1731750228: goto L65;
                case -728228373: goto L70;
                case 249266798: goto L7b;
                default: goto L2f;
            }
        L2f:
            r6 = r2
        L30:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "is_half_screen"
            r1.appendParam(r0, r5)
            java.lang.String r0 = "enter_from"
            r1.appendParam(r0, r4)
            java.lang.String r0 = "enter_method"
            r1.appendParam(r0, r3)
            java.lang.String r0 = "mv_type"
            r1.appendParam(r0, r2)
            java.util.Map r7 = r1.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailMob"
            java.lang.String r9 = "com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailMob"
            java.lang.String r10 = "mobDetailPageShow"
            java.lang.String r11 = "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L5a:
            java.lang.String r0 = "jianying_mv_page"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r6 = "mv_detail_page_show"
            goto L30
        L65:
            java.lang.String r0 = "single_song"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r6 = "music_detail_page_show"
            goto L30
        L70:
            java.lang.String r0 = "prop_page"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r6 = "prop_detail_page_show"
            goto L30
        L7b:
            java.lang.String r0 = "duet_page"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2f
            java.lang.String r6 = "duet_detail_page_show"
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment.onStart():void");
    }

    private final void initView() throws Resources.NotFoundException {
        ViewParent parent;
        Object parent2;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewParent parent3;
        Object parent4;
        View view2;
        ViewParent parent5;
        ViewParent parent6;
        ViewParent parent7;
        ViewParent parent8;
        ViewParent parent9;
        ViewParent parent10;
        View view3 = getView();
        FrameLayout frameLayout = null;
        if (view3 != null && (parent8 = view3.getParent()) != null && (parent9 = parent8.getParent()) != null && (parent10 = parent9.getParent()) != null) {
            parent = parent10.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof CoordinatorLayout) {
            if (getHalfDetailPageOpt() && !isExpandable()) {
                View view4 = getView();
                if (view4 != null && (parent5 = view4.getParent()) != null && (parent6 = parent5.getParent()) != null && (parent7 = parent6.getParent()) != null) {
                    parent4 = parent7.getParent();
                } else {
                    parent4 = null;
                }
                if ((parent4 instanceof CoordinatorLayout) && (view2 = (View) parent4) != null) {
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060121));
                }
            }
            View view5 = getView();
            if (view5 != null && (parent3 = view5.getParent()) != null) {
                parent2 = parent3.getParent();
            } else {
                parent2 = null;
            }
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            View view6 = (View) parent2;
            this.title = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.title);
            this.titleCustomize = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.muf);
            this.favouriteBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ibs);
            this.shareBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.x1q);
            this.grabber = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.olm);
            this.headerContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.okl);
            this.appBar = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0ur_res_0x7f0aaeba);
            this.useCount = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._3ak_res_0x7f0abe70);
            this.headContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ok__res_0x7f0a618e);
            this.contentContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.content_container);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.hte).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.content_container).getLayoutParams().height = -1;
            this.contentView = (BaseToolsNestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.okd);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.bottom_layout);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                View viewLIZ = C1338760kpj.LIZ(view6);
                if ((viewLIZ instanceof ViewGroup) && (viewGroup4 = (ViewGroup) viewLIZ) != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 67, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams.gravity = 80;
                    viewGroup4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.bottomView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.rlq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                View viewLIZ2 = C1338760kpj.LIZ(view6);
                if ((viewLIZ2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewLIZ2) != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.gravity = 80;
                    layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    viewGroup3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams2);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.slotContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fws);
            if (viewStub != null) {
                ViewExtensionsKt.LJIIIZ(viewStub);
                View viewLIZ3 = C1338760kpj.LIZ(view6);
                if ((viewLIZ3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewLIZ3) != null) {
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams3.gravity = 80;
                    viewGroup2.addView(viewStub, layoutParams3);
                }
            } else {
                viewStub = null;
            }
            this.challengePopupViewStub = viewStub;
            FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._0l9_res_0x7f0aad51);
            if (frameLayout2 != null) {
                ViewExtensionsKt.LJIIIZ(frameLayout2);
                int dimensionPixelSize = frameLayout2.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070e86);
                View viewLIZ4 = C1338760kpj.LIZ(view6);
                if ((viewLIZ4 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLIZ4) != null) {
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, dimensionPixelSize);
                    layoutParams4.gravity = 48;
                    viewGroup.addView(frameLayout2, layoutParams4);
                }
                frameLayout = frameLayout2;
            }
            this.titleBarWidgetContainer = frameLayout;
            if (frameLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0n2_res_0x7f0aad9a)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
            }
            FrameLayout frameLayout3 = this.titleBarWidgetContainer;
            if (frameLayout3 != null) {
                frameLayout3.setClickable(false);
            }
            FrameLayout frameLayout4 = this.titleBarWidgetContainer;
            if (frameLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout4, new ACListenerS42S0100000_4(this, 294));
            }
            this.halfShareBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.khc);
            this.propTitleView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.y5b);
            this.underHeaderInteractiveView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.l4k);
            presenterInitView();
            if (!isExpandable() && (view = this.headContainer) != null) {
                view.setVisibility(8);
            }
        }
    }

    public final void setAppbarFullShow(boolean z) {
        this.appbarFullShow = z;
    }

    public void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public void setHalfDetailPageOpt(boolean z) {
        this.halfDetailPageOpt = z;
    }

    public final void setHasMoveUp(boolean z) {
        this.hasMoveUp = z;
    }

    public final void setMBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setMStatusViewValid(boolean z) {
        this.mStatusViewValid = z;
    }

    public void setMusicPlay(boolean z) {
        this.isMusicPlay = z;
    }

    public void setMvTypeString(String str) {
        this.mvTypeString = str;
    }

    public final void setOnCommentTransYStartListener(InterfaceC2209508eQ interfaceC2209508eQ) {
        this.onCommentTransYStartListener = interfaceC2209508eQ;
    }

    public final void setOnPanelHeightChangeListener(InterfaceC1058130dX6 interfaceC1058130dX6) {
        this.onPanelHeightChangeListener = interfaceC1058130dX6;
    }

    public final void setOnPanelTransYStartListener(InterfaceC1058140dX7 interfaceC1058140dX7) {
        this.onPanelTransYStartListener = interfaceC1058140dX7;
    }

    public final void setOnShowHeightChangeListener(OnShowHeightChangeListener onShowHeightChangeListener) {
        this.onShowHeightChangeListener = onShowHeightChangeListener;
    }

    public final void setStatusDarkColor(boolean z) {
        this.statusDarkColor = z;
    }

    public void setCurDetailPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curDetailPage = str;
    }

    public final void setHalfScreen(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isHalfScreen = mutableLiveData;
    }

    public final void setQuery(Query query) {
        Intrinsics.checkNotNullParameter(query, "<set-?>");
        this.query = query;
    }

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        C1075160dyZ c1075160dyZ = this.$$delegate_0;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposable);
    }

    public final boolean isViewVisibility(View view) {
        if (view == null) {
            return false;
        }
        return view.getGlobalVisibleRect(new Rect());
    }

    private final void setIsHideable(int i) {
        BottomSheetBehavior<FrameLayout> behavior;
        if (i == 3) {
            BottomSheetBehavior<FrameLayout> behavior2 = getBehavior();
            if (behavior2 != null) {
                behavior2.l = false;
                return;
            }
            return;
        }
        if (4 != i || (behavior = getBehavior()) == null) {
            return;
        }
        behavior.l = true;
    }

    private final boolean shouldFinishActivity(Activity activity) {
        if (!isExpandable()) {
            if ((activity instanceof StickerPropDetailActicity) || (activity instanceof MovieDetailActivity)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void handleStatusBarColor(int i) {
        Dialog panelDialog = getPanelDialog();
        if (panelDialog == null) {
            return;
        }
        boolean zIsActivityLightStatusBar = isActivityLightStatusBar();
        if (i == 3) {
            if (!TiktokSkinHelper.isNightMode()) {
                C853520XTn.LJIILLIIL(requireActivity(), panelDialog.getWindow(), true);
                return;
            } else {
                C853520XTn.LJIILLIIL(requireActivity(), panelDialog.getWindow(), false);
                return;
            }
        }
        C853520XTn.LJIILLIIL(requireActivity(), panelDialog.getWindow(), !zIsActivityLightStatusBar);
    }

    @JvmStatic
    public static final BaseToolsDetailFragment newInstance(Bundle bundle) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        BaseToolsDetailFragment baseToolsDetailFragment = new BaseToolsDetailFragment();
        DuxBasicPanel.Builder builderLIZIZ = C19314910ae.LIZIZ(baseToolsDetailFragment.getContext(), null, null, null, null);
        baseToolsDetailFragment.setPanelConfig(builderLIZIZ);
        C19314910ae.LIZ(builderLIZIZ, baseToolsDetailFragment);
        baseToolsDetailFragment.setArguments(bundle);
        return baseToolsDetailFragment;
    }

    private final void trySetStatusBarColor(int i) {
        Window window;
        try {
            Dialog panelDialog = getPanelDialog();
            if (panelDialog != null && (window = panelDialog.getWindow()) != null) {
                C853520XTn.LJIIIIZZ(window, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol5.bas16", "trsestabarcol", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C1776250wDM.LIZIZ, "[BaseToolsDetailFragment.kt onStateChanged] tools detail, setStatusBarColor error");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void handleFeedCardVideoPlay(boolean z) {
        if (ABManager.getInstance().getBooleanValue(true, "enter_half_detail_page_stop_feed_video_play", 31744, true)) {
            if (Intrinsics.areEqual(getEnterFrom(), "publish_card") || Intrinsics.areEqual(getEnterFrom(), "prop_card")) {
                if (z) {
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.R61();
                        return;
                    }
                    return;
                }
                C1BSL iMPFPageAbility2 = EzHomePage.getIMPFPageAbility();
                if (iMPFPageAbility2 == null) {
                    return;
                }
                iMPFPageAbility2.Y50();
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (behavior != null && behavior.o == 4) {
            C1334640kj5.LIZ("click_other_area_exit_detail_page", getCurDetailPage(), getMvTypeString(), true);
        }
        if (this.isMoveToFull || isMusicPage() || this.setIntercept) {
            ToolsLogUtil.d(C1776250wDM.LIZIZ, "[BaseToolsDetailFragment.kt onDismiss] tools detail, video play");
            setFeedVideoPlayIntercept(false);
            C1338760kpj.LIZJ(this.initFeedPlay);
        }
    }

    @Subscribe
    public final void onMainActivityNewIntent(C1056630dUg event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intent intent = event.LIZ;
        if (intent != null && intent.hasExtra("multi_publish_id")) {
            try {
                dismissAllowingStateLoss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol5.bas16", "omaiacneint2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final void handleVideoPlay(int i) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseToolsDetailFragment.kt onStateChanged] tools detail, video play, isMusicPlay=");
        sb.append(isMusicPlay());
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        if (i != 3) {
            if (i == 4) {
                if (!this.initFeedPlay) {
                    setFeedVideoPlayIntercept(true);
                    return;
                } else {
                    if (isMusicPlay()) {
                        return;
                    }
                    setFeedVideoPlayIntercept(false);
                    C1338760kpj.LIZJ(true);
                    return;
                }
            }
            return;
        }
        if (!isMusicPlay()) {
            C1338760kpj.LIZJ(false);
        }
        setFeedVideoPlayIntercept(true);
    }

    private final void handleVisibility(int i) {
        DuxBasePanelDialog duxBasePanelDialog;
        DuxBasePanelDialog duxBasePanelDialog2;
        if (i == 3) {
            Dialog panelDialog = getPanelDialog();
            if ((panelDialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog2 = (DuxBasePanelDialog) panelDialog) != null) {
                duxBasePanelDialog2.setRadius(0.0f, 0.0f, 0.0f, 0.0f);
            }
            View titleBarView = getTitleBarView();
            if (titleBarView != null) {
                ViewExtensionsKt.LJIIIIZZ(titleBarView);
            }
            View view = this.grabber;
            if (view != null) {
                view.setVisibility(4);
            }
            autoFoldAppbar();
            Log.INSTANCE.d("BaseToolsNested", "onStateChanged, newState = 全屏 ");
            this.hasAutoFold = true;
            return;
        }
        float fApplyDimension = TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        Dialog panelDialog2 = getPanelDialog();
        if ((panelDialog2 instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) panelDialog2) != null) {
            duxBasePanelDialog.setRadius(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
        }
        View titleBarView2 = getTitleBarView();
        if (titleBarView2 != null) {
            ViewExtensionsKt.makeGone(titleBarView2);
        }
        View view2 = this.grabber;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.hasAutoFold = false;
    }

    private final void setFeedVideoPlayIntercept(boolean z) {
        FragmentActivity fragmentActivity;
        IFeedDataContext iFeedDataContextFeedDataContext;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseToolsDetailFragment.kt setFeedVideoPlayIntercept] tools detail, video play, intercept=");
        sb.append(z);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Aweme currentItem = null;
        if (validTopActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) validTopActivity;
        } else {
            fragmentActivity = null;
        }
        InterfaceC1659530tB6 mFeedContext = getMFeedContext();
        if (mFeedContext != null && (iFeedDataContextFeedDataContext = mFeedContext.feedDataContext()) != null) {
            currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
        }
        iInterceptVideoPlayLIZJ.LIZIZ(z, "BaseToolsDetailFragment", "BaseToolsDetailFragment", fragmentActivity, !C21629519e6.LJJJIL(currentItem), this.initFeedPlay, null);
        this.setIntercept = z;
    }

    private final void startFeedVideoScale(boolean z) {
        this.panelHeight = ScreenUtils.getFullScreenHeight(getContext()) * 0.73f;
        if (z) {
            if (GeneralVideoScalingSettings.LIZ()) {
                C21589719Um c21589719Um = new C21589719Um(this.panelHeight, 0.0f, 0, PanelType.FOLLOW_SHOOT_ANCHOR, true);
                InterfaceC1058140dX7 interfaceC1058140dX7 = this.onPanelTransYStartListener;
                if (interfaceC1058140dX7 != null) {
                    interfaceC1058140dX7.LIZ(c21589719Um);
                }
            } else {
                InterfaceC2209508eQ interfaceC2209508eQ = this.onCommentTransYStartListener;
                if (interfaceC2209508eQ != null) {
                    interfaceC2209508eQ.LIZIZ(this.panelHeight, 0.0f, 0);
                }
            }
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BaseToolsDetailFragment.kt startFeedVideoScale] tools detail, video scale，处理视频缩放, 打开面板 视频缩小，panelHeight=");
            sb.append(this.panelHeight);
            sb.append(", ScreenHeight=");
            sb.append(ScreenUtils.getFullScreenHeight(getContext()));
            ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
            return;
        }
        if (GeneralVideoScalingSettings.LIZ()) {
            C21589719Um c21589719Um2 = new C21589719Um(0.0f, this.panelHeight, 0, PanelType.FOLLOW_SHOOT_ANCHOR, true);
            InterfaceC1058140dX7 interfaceC1058140dX72 = this.onPanelTransYStartListener;
            if (interfaceC1058140dX72 != null) {
                interfaceC1058140dX72.LIZ(c21589719Um2);
            }
        } else {
            InterfaceC2209508eQ interfaceC2209508eQ2 = this.onCommentTransYStartListener;
            if (interfaceC2209508eQ2 != null) {
                interfaceC2209508eQ2.LIZIZ(0.0f, this.panelHeight, 0);
            }
        }
        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[BaseToolsDetailFragment.kt startFeedVideoScale] tools detail, video scale，处理视频缩放, 关闭面板 视频放大，panelHeight=");
        sb2.append(this.panelHeight);
        ToolsLogUtil.d(c1776250wDM2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onConfigurationChanged(android.content.res.Configuration r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.onConfigurationChanged(r6)
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isPad()
            if (r0 != 0) goto L18
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 == 0) goto L86
        L18:
            bytekn.foundation.logger.Log r4 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "newConfig.orientation="
            r1.append(r0)
            int r0 = r6.orientation
            r1.append(r0)
            java.lang.String r0 = ",newConfig.width="
            r1.append(r0)
            int r0 = r6.screenWidthDp
            r1.append(r0)
            java.lang.String r0 = ",newConfig.height="
            r1.append(r0)
            int r0 = r6.screenHeightDp
            r1.append(r0)
            java.lang.String r0 = "previousSize="
            r1.append(r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r5.previousSize
            r3 = 0
            java.lang.String r2 = "previousSize"
            if (r0 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L4c:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseToolsDetailFragment"
            r4.d(r0, r1)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r5.previousSize
            if (r0 != 0) goto L60
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L60:
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = r6.screenWidthDp
            if (r1 != r0) goto L83
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r5.previousSize
            if (r0 != 0) goto L9a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        L75:
            java.lang.Object r0 = r3.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            int r0 = r6.screenHeightDp
            if (r1 == r0) goto L86
        L83:
            r5.dismissAllowingStateLoss()
        L86:
            kotlin.Pair r2 = new kotlin.Pair
            int r0 = r6.screenWidthDp
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r6.screenHeightDp
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            r5.previousSize = r2
            return
        L9a:
            r3 = r0
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailFragment.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        InterfaceC2209508eQ onCommentTransYStartListener;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC1058140dX7 onPanelTransYStartListener;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        FeedItemFragmentVM feedItemVM;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        IFeedViewHolder currentViewHolderP;
        super.onCreate(bundle);
        this.isHalfScreen.setValue(Boolean.TRUE);
        this.mStatusViewValid = false;
        this.initFeedPlay = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
        InterfaceC1659530tB6 mFeedContext = getMFeedContext();
        VideoScalingParams value = null;
        if (mFeedContext != null && (currentViewHolderP = mFeedContext.getCurrentViewHolderP()) != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        if (isExpandable()) {
            if (contentConsumptionViewHolderDelegate != null) {
                onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
            } else {
                onCommentTransYStartListener = null;
            }
            this.onCommentTransYStartListener = onCommentTransYStartListener;
            if (contentConsumptionViewHolderDelegate != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(159));
            } else {
                onShowHeightChangeListener = null;
            }
            this.onShowHeightChangeListener = onShowHeightChangeListener;
            if (contentConsumptionViewHolderDelegate != null) {
                onPanelTransYStartListener = contentConsumptionViewHolderDelegate.getOnPanelTransYStartListener(null);
            } else {
                onPanelTransYStartListener = null;
            }
            this.onPanelTransYStartListener = onPanelTransYStartListener;
            if (contentConsumptionViewHolderDelegate != null) {
                onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(BalanceExecutionNormalLow.ID));
            } else {
                onPanelHeightChangeListener = null;
            }
            this.onPanelHeightChangeListener = onPanelHeightChangeListener;
            if (contentConsumptionViewHolderDelegate != null && (feedItemVM = contentConsumptionViewHolderDelegate.getFeedItemVM()) != null && (mutableLiveData = feedItemVM.d5) != null) {
                value = mutableLiveData.getValue();
            }
            this.initFeedScaleParams = value;
        }
        if (contentConsumptionViewHolderDelegate != null) {
            setBackgroundDimEnable(false);
            if (!this.initFeedPlay) {
                setFeedVideoPlayIntercept(true);
            }
        }
        startFeedVideoScale(true);
        handleBehavior();
        EventBusWrapper.register(this);
        this.previousSize = new Pair<>(Integer.valueOf(getResources().getConfiguration().screenWidthDp), Integer.valueOf(getResources().getConfiguration().screenHeightDp));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        List<C1EDE> bottomSheetCallbacks;
        if (!getHalfDetailPageOpt()) {
            return super.onCreateDialog(bundle);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BaseToolsDetailPanelDialog baseToolsDetailPanelDialog = new BaseToolsDetailPanelDialog(contextRequireContext, getStyleId());
        baseToolsDetailPanelDialog.setMaxPanelHeight(getMaxPanelHeight());
        baseToolsDetailPanelDialog.setUseToneBg(getUseToneBg());
        baseToolsDetailPanelDialog.setExpandable(isExpandable());
        baseToolsDetailPanelDialog.setFloatHeader(getFloatHeader());
        baseToolsDetailPanelDialog.setBackgroundDimEnable(getBackgroundDimEnable());
        baseToolsDetailPanelDialog.setAdaptNavBarColor(getAdaptNavBarColor());
        baseToolsDetailPanelDialog.setPanelHeader(getPanelHeader());
        baseToolsDetailPanelDialog.setNavBarColor(getNavBarColor());
        baseToolsDetailPanelDialog.setOnDialogBackPressCallback(getOnDialogBackPressCallback());
        baseToolsDetailPanelDialog.setClipTopCorner(getClipTopCorner());
        baseToolsDetailPanelDialog.setAutoSwitchDayNight(getAutoSwitchDayNight());
        baseToolsDetailPanelDialog.setDispatchTouchEvent(getDispatchTouchEvent());
        baseToolsDetailPanelDialog.setRemoveMinHeight(getRemoveMinHeight());
        baseToolsDetailPanelDialog.setPadCompatConfig(getPadCompatConfig());
        baseToolsDetailPanelDialog.setFixedHeight(getFixedPanelHeight());
        baseToolsDetailPanelDialog.setOutsideClickListener(getOutsideClickListener());
        baseToolsDetailPanelDialog.setCollapsedHeight(getCollapsedHeight());
        baseToolsDetailPanelDialog.setExpandedHeight(getExpandedHeight());
        baseToolsDetailPanelDialog.setFitsSystemWindows(getFitsSystemWindows());
        baseToolsDetailPanelDialog.setAdaptRLSlide(getAdaptRLSlide());
        baseToolsDetailPanelDialog.setDisableAutoAdaptHeight(getDisableAutoAdaptHeight());
        baseToolsDetailPanelDialog.setInterceptDialogCancelCallback(getInterceptDialogCancelCallback());
        baseToolsDetailPanelDialog.setLocation(getLocation());
        if (getBottomSheetCallbacks() != null && (bottomSheetCallbacks = getBottomSheetCallbacks()) != null) {
            Iterator<T> it = bottomSheetCallbacks.iterator();
            while (it.hasNext()) {
                baseToolsDetailPanelDialog.addBottomSheetCallback((C1EDE) it.next());
            }
        }
        if (isExpandable()) {
            return baseToolsDetailPanelDialog;
        }
        baseToolsDetailPanelDialog.cancelAnimation();
        return baseToolsDetailPanelDialog;
    }

    public final void onSlidePanel(float f) {
        float f2;
        float showHeight;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float f3 = (3.33f * f) - 2.33f;
        if (f3 <= 1.0f && f <= 0.9f) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
        } else {
            f3 = 1.0f;
        }
        FrameLayout frameLayout = this.titleBarWidgetContainer;
        if (frameLayout != null) {
            frameLayout.setAlpha(f3);
        }
        if (this.halfShareBtn == null) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.khc);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.halfShareBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (Float.isNaN(f)) {
            f2 = 0.0f;
        } else {
            f2 = f;
        }
        float f4 = this.panelHeight;
        float f5 = f4 + (f2 * f4);
        VideoScalingParams videoScalingParams = this.initFeedScaleParams;
        if (videoScalingParams != null) {
            showHeight = videoScalingParams.getShowHeight();
        } else {
            showHeight = 0.0f;
        }
        float fMax = Math.max(f5, showHeight);
        if (f < 0.0f) {
            if (GeneralVideoScalingSettings.LIZ()) {
                C21588719Uc c21588719Uc = new C21588719Uc(fMax, this.panelHeight, PanelType.FOLLOW_SHOOT_ANCHOR);
                InterfaceC1058130dX6 interfaceC1058130dX6 = this.onPanelHeightChangeListener;
                if (interfaceC1058130dX6 != null) {
                    interfaceC1058130dX6.LIZ(c21588719Uc);
                }
            } else {
                OnShowHeightChangeListener onShowHeightChangeListener = this.onShowHeightChangeListener;
                if (onShowHeightChangeListener != null) {
                    onShowHeightChangeListener.onShowHeightChange(fMax, this.panelHeight);
                }
            }
            View view2 = this.bottomView;
            if (view2 != null) {
                view2.setTranslationY((-this.panelHeight) * f);
            }
            View view3 = this.slotContainer;
            if (view3 != null) {
                view3.setTranslationY((-this.panelHeight) * f);
            }
        }
        this.curPanelOffset = f;
        ToolsLogUtil.d(C1776250wDM.LIZIZ, "[BaseToolsDetailFragment.kt onSlidePanel] tools detail, video scale, 处理手势, offset=" + f + ", 设置头部返回栏 alpha=" + f3 + " 处理视频缩放 curHeight=" + fMax + ", panelHeight=" + this.panelHeight + "，curPanelOffset=" + this.curPanelOffset);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        View view3;
        View view4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setOnKeyListener();
        this.mStatusViewValid = true;
        initView();
        try {
            Object parent = view.getParent();
            if ((parent instanceof View) && (view4 = (View) parent) != null) {
                view4.setBackgroundColor(getResources().getColor(R.color.transparent, AppContextManager.INSTANCE.getApplicationContext().getTheme()));
            }
        } catch (NoSuchMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol5.bas16", "ovcr", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Object parent2 = view.getParent();
            if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
                view3.setBackgroundColor(-1);
            }
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fol5.bas16", "ovcr", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            Object parent3 = view.getParent();
            if ((parent3 instanceof View) && (view2 = (View) parent3) != null) {
                view2.setBackgroundColor(-1);
            }
        }
    }

    public final boolean onStateChanged(int i, boolean z) {
        boolean z2;
        AppBarLayout appBarLayout;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseToolsDetailFragment.kt onStateChanged] tools detail， newState=");
        sb.append(i);
        ToolsLogUtil.d(c1776250wDM, StringBuilderCache.release(sb));
        if (i == 4 && !isExpandable()) {
            return true;
        }
        if (!z) {
            BottomSheetBehavior<FrameLayout> behavior = getBehavior();
            if (behavior != null) {
                behavior.setState(4);
            }
            return true;
        }
        if (i == 3) {
            try {
                trySetStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060121));
                if (!isExpandable()) {
                    FrameLayout frameLayout = this.titleBarWidgetContainer;
                    if (frameLayout != null) {
                        frameLayout.setAlpha(1.0f);
                    }
                    View view = this.shareBtn;
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                } else if (getHalfDetailPageOpt()) {
                    startAnimation$default(this, this.shareBtn, 0L, 0.0f, 0.0f, 14, null);
                }
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol5.bas16", "osta1cha1", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                ToolsLogUtil.e(C1776250wDM.LIZIZ, "[BaseToolsDetailFragment.kt onStateChanged] tools detail, setStatusBarColor error NoSuchMethodError");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fol5.bas16", "osta1cha1", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                ToolsLogUtil.e(C1776250wDM.LIZIZ, "[BaseToolsDetailFragment.kt onStateChanged] tools detail, setStatusBarColor error NoSuchMethodException");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            this.isHalfScreen.setValue(Boolean.FALSE);
            this.isMoveToFull = true;
            C1334640kj5.LIZ("pull_up_detail_page", getCurDetailPage(), getMvTypeString(), C098S.LIZIZ(this.isHalfScreen.getValue()));
            z2 = false;
        } else {
            if (i == 4 && !this.appbarFullShow && (appBarLayout = this.appBar) != null) {
                z2 = false;
                appBarLayout.setExpanded(true, false);
            } else {
                z2 = false;
            }
            trySetStatusBarColor(z2 ? 1 : 0);
            this.isHalfScreen.setValue(Boolean.TRUE);
        }
        handleVisibility(i);
        handleStatusBarColor(i);
        handleVideoPlay(i);
        setIsHideable(i);
        if (i == 5) {
            C1334640kj5.LIZ("pull_down_detail_page", getCurDetailPage(), getMvTypeString(), true);
        } else if (i == 4) {
            C1334640kj5.LIZ("pull_down_detail_page", getCurDetailPage(), getMvTypeString(), z2);
        }
        if (getHalfDetailPageOpt()) {
            if (i == 3) {
                View view2 = this.halfShareBtn;
                if (view2 != null) {
                    view2.setAlpha(0.0f);
                }
            } else {
                View view3 = this.halfShareBtn;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                View view4 = this.shareBtn;
                if (view4 != null) {
                    view4.setAlpha(0.0f);
                    return true;
                }
            }
        }
        return true;
    }

    private final void startAnimation(View view, long j, float f, float f2) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 162));
        valueAnimatorOfFloat.start();
    }

    public static /* synthetic */ void startAnimation$default(BaseToolsDetailFragment baseToolsDetailFragment, View view, long j, float f, float f2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = 250;
            }
            if ((i & 4) != 0) {
                f = 0.0f;
            }
            if ((i & 8) != 0) {
                f2 = 1.0f;
            }
            baseToolsDetailFragment.startAnimation(view, j, f, f2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startAnimation");
    }
}
