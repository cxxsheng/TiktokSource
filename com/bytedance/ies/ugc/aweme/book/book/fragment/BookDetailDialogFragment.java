package com.bytedance.ies.ugc.aweme.book.book.fragment;

import X.C098S;
import X.C104W;
import X.C10EW;
import X.C1690690tzM;
import X.C192272103v;
import X.C19255910Ew;
import X.C19256110Ey;
import X.C1EDE;
import X.C853520XTn;
import X.InterfaceC19255510Es;
import X.InterfaceC19256010Ex;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.book.ab.BookDetailPlayControl;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBehaviorPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookContentContainerPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailBasePresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailFloatEntrancePresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailStatusPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailTabLayoutPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailTitleBarPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailViewPagerPresenter;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookHeaderContainerPresenter;
import com.bytedance.ies.ugc.aweme.book.book.view.NestedCoordinatorLayout;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatform;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.platform.lynx.LynxPlatform;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookDetailDialogFragment extends BaseBookDetailDialogFragment implements InterfaceC19255510Es {
    public static final C19255910Ew Companion = new Object() { // from class: X.10Ew
    };
    public AppBarLayout appBar;
    public final LearningBehaviorPresenter behaviorPresenter;
    public View contentContainer;
    public NestedCoordinatorLayout contentView;
    public long createTime;
    public View drag;
    public LinearLayoutCompat feedContainer;
    public View grabber;
    public View headerContainer;
    public boolean isPageLeave;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public Function1<? super Boolean, Unit> playStateChange;
    public ConstraintLayout titleBarView;
    public boolean isPlay = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    public final Lazy themeContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 16));
    public final List<InterfaceC19256010Ex> themeChangers = new ArrayList();

    @Override // X.InterfaceC19255510Es
    public DuxBasicPanel getPanel() {
        return this;
    }

    @Override // com.bytedance.ies.ugc.aweme.book.book.fragment.BaseBookDetailDialogFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/fragment/BookDetailDialogFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.book.book.fragment.BaseBookDetailDialogFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BookDetailDialogFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.book.book.fragment.BaseBookDetailDialogFragment
    public List<QUIModule> subModules() {
        return null;
    }

    @Override // X.InterfaceC19255510Es
    public AppBarLayout getAppBar() {
        return this.appBar;
    }

    public View getContentView() {
        return this.contentView;
    }

    @Override // X.InterfaceC19255510Es
    public LinearLayoutCompat getFeedContainer() {
        return this.feedContainer;
    }

    @Override // X.InterfaceC19255510Es
    public View getGrabber() {
        return this.grabber;
    }

    @Override // X.InterfaceC19255510Es
    public View getHeaderView() {
        return this.headerContainer;
    }

    public final Function1<Boolean, Unit> getPlayStateChange() {
        return this.playStateChange;
    }

    @Override // X.InterfaceC19255510Es
    public View getTitleBarView() {
        return this.titleBarView;
    }

    @Override // X.InterfaceC19255510Es
    public Dialog getPanelDialog() {
        return getDialog();
    }

    @Override // X.InterfaceC19255510Es
    public boolean isActivityLightStatusBar() {
        return getStatusDarkColor();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        handleExitAnim();
    }

    private final C19256110Ey getThemeContext() {
        return (C19256110Ey) this.themeContext$delegate.getValue();
    }

    private final void initStatics() {
        getBookDetailViewModel().y = System.currentTimeMillis();
    }

    @Override // X.InterfaceC19255510Es
    public void close() {
        onPageLeave("back");
        dismiss();
    }

    @Override // X.InterfaceC19255510Es
    public ImageView getBackIcon() {
        ConstraintLayout constraintLayout = this.titleBarView;
        if (constraintLayout != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.olt);
        }
        return null;
    }

    @Override // X.InterfaceC19255510Es
    public ImageView getShareIcon() {
        ConstraintLayout constraintLayout = this.titleBarView;
        if (constraintLayout != null) {
            return (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.ok7);
        }
        return null;
    }

    @Override // X.InterfaceC19255510Es
    public TextView getTitleView() {
        ConstraintLayout constraintLayout = this.titleBarView;
        if (constraintLayout != null) {
            return (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.oks);
        }
        return null;
    }

    private final void handleVideoPlay() {
        String fromGroupId;
        BookDetailParams bookDetailParamsZk1 = getBookDetailViewModel().Zk1();
        if (bookDetailParamsZk1 != null && (fromGroupId = bookDetailParamsZk1.getFromGroupId()) != null && fromGroupId.length() != 0) {
            onPlayStatusChange(true);
        }
    }

    @Override // X.InterfaceC19255510Es
    public BottomSheetBehavior<FrameLayout> getBehavior() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        Dialog panelDialog = getPanelDialog();
        if (panelDialog != null && (panelDialog instanceof BottomSheetDialog)) {
            BottomSheetBehavior<FrameLayout> behavior = ((BottomSheetDialog) panelDialog).getBehavior();
            this.mBehavior = behavior;
            return behavior;
        }
        return null;
    }

    @Override // X.InterfaceC19255510Es
    public C1EDE getBottomSheetBehaviorCallBack() {
        List<C1EDE> list = getConfig().LJIJJ;
        if (list != null) {
            return (C1EDE) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public BookDetailDialogFragment() {
        LearningBehaviorPresenter learningBehaviorPresenter = new LearningBehaviorPresenter();
        learningBehaviorPresenter.c = this;
        learningBehaviorPresenter.i = this.isPlay;
        this.behaviorPresenter = learningBehaviorPresenter;
    }

    private final void handleExitAnim() {
        Window window;
        Window window2;
        BookDetailParams bookDetailParamsZk1 = getBookDetailViewModel().Zk1();
        if (bookDetailParamsZk1 != null && bookDetailParamsZk1.getFullScreen()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setWindowAnimations(R.style.__res_0x7f1204a9);
                return;
            }
            return;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(R.style.__res_0x7f1204a7);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        getBookDetailViewModel().q.setValue(Boolean.FALSE);
        getBookDetailViewModel().s = !IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing();
    }

    private final void initArguments() {
        Serializable serializable;
        BookDetailParams bookDetailParams;
        String enterFrom;
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("book_detail_params");
        } else {
            serializable = null;
        }
        if (serializable instanceof BookDetailParams) {
            bookDetailParams = (BookDetailParams) serializable;
        } else {
            bookDetailParams = null;
        }
        LearningBookDetailViewModel bookDetailViewModel = getBookDetailViewModel();
        bookDetailViewModel.g.setValue(bookDetailViewModel, LearningBookDetailViewModel.F[0], bookDetailParams);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("book_detail_book_id");
        }
        setBookId(string);
        if (StringUtilsKt.isNonNullOrEmpty(getBookId())) {
            getBookDetailViewModel().d = getBookId();
        } else {
            getBookDetailViewModel().n.setValue(C104W.LIZ);
        }
        if (bookDetailParams == null || (enterFrom = bookDetailParams.getEnterFrom()) == null) {
            enterFrom = "unknow";
        }
        C192272103v.LJ = enterFrom;
    }

    private final void initStatusBar() {
        Boolean boolValueOf;
        FragmentActivity activity;
        Window window;
        BookDetailParams bookDetailParamsZk1 = getBookDetailViewModel().Zk1();
        Window window2 = null;
        if (bookDetailParamsZk1 != null) {
            boolValueOf = Boolean.valueOf(bookDetailParamsZk1.getFullScreen());
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf) || (activity = getActivity()) == null) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        Intrinsics.checkNotNull(window);
        C853520XTn.LJIIIIZZ(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061199));
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window2 = dialog2.getWindow();
        }
        C853520XTn.LJIILLIIL(activity, window2, TiktokSkinHelper.isNightMode());
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.Fragment
    public void onResume() {
        BookDetailParams bookDetailParamsZk1;
        getBookDetailViewModel().q.setValue(Boolean.TRUE);
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing() && getBookDetailViewModel().s && ((bookDetailParamsZk1 = getBookDetailViewModel().Zk1()) == null || !bookDetailParamsZk1.isUseActivity())) {
            dismissAllowingStateLoss();
        }
        getBookDetailViewModel().s = false;
        getBookDetailViewModel().f7602t = false;
        BookDetailParams bookDetailParamsZk12 = getBookDetailViewModel().Zk1();
        if ((bookDetailParamsZk12 == null || !bookDetailParamsZk12.getFullScreen()) && !this.behaviorPresenter.i) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        }
        super.onResume();
    }

    private final void initView() {
        ViewParent parent;
        ViewParent parent2;
        ViewParent parent3;
        ViewParent parent4;
        ViewParent parent5;
        View view = getView();
        Object parent6 = null;
        if (view != null && (parent3 = view.getParent()) != null && (parent4 = parent3.getParent()) != null && (parent5 = parent4.getParent()) != null) {
            parent = parent5.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof CoordinatorLayout) {
            View view2 = getView();
            if (view2 != null && (parent2 = view2.getParent()) != null) {
                parent6 = parent2.getParent();
            }
            Intrinsics.checkNotNull(parent6, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            View view3 = (View) parent6;
            this.titleBarView = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.okj);
            this.contentView = (NestedCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.okd);
            this.grabber = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.olm);
            this.headerContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.okl);
            this.appBar = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.okg);
            this.feedContainer = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ok0);
            this.contentContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.content_container);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hte).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.content_container).getLayoutParams().height = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showEvent() {
        /*
            r13 = this;
            com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel r0 = r13.getBookDetailViewModel()
            com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams r4 = r0.Zk1()
            r5 = 0
            if (r4 == 0) goto L92
            java.lang.String r0 = r4.getPreviousEnterFrom()
        Lf:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L89
            if (r4 == 0) goto L90
            java.lang.String r3 = r4.getPreviousEnterFrom()
        L1b:
            java.lang.String r6 = "book_detail_page_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "book_detail"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "previous_enter_from"
            r2.appendParam(r0, r3)
            if (r4 == 0) goto L87
            java.lang.String r1 = r4.getFromGroupId()
        L33:
            java.lang.String r0 = "from_group_id"
            r2.appendParam(r0, r1)
            if (r4 == 0) goto L85
            java.lang.String r1 = r4.getFromAuthorId()
        L3e:
            java.lang.String r0 = "from_author_id"
            r2.appendParam(r0, r1)
            if (r4 == 0) goto L83
            java.lang.String r1 = r4.getEnterMethod()
        L49:
            java.lang.String r0 = "enter_method"
            r2.appendParam(r0, r1)
            if (r4 == 0) goto L81
            java.lang.String r1 = r4.getBookId()
        L54:
            java.lang.String r0 = "book_id"
            r2.appendParam(r0, r1)
            X.C10EW.LIZ(r2, r4)
            if (r4 == 0) goto L62
            java.lang.Boolean r5 = r4.getShowBookDetail()
        L62:
            boolean r0 = X.C098S.LIZIZ(r5)
            if (r0 == 0) goto L6f
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "auto"
            r2.appendParam(r1, r0)
        L6f:
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r9 = "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob"
            java.lang.String r10 = "bookDetailPageShow"
            java.lang.String r11 = "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        L81:
            r1 = r5
            goto L54
        L83:
            r1 = r5
            goto L49
        L85:
            r1 = r5
            goto L3e
        L87:
            r1 = r5
            goto L33
        L89:
            if (r4 == 0) goto L90
            java.lang.String r3 = r4.getEnterFrom()
            goto L1b
        L90:
            r3 = r5
            goto L1b
        L92:
            r0 = r5
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.book.book.fragment.BookDetailDialogFragment.showEvent():void");
    }

    @Override // com.bytedance.ies.ugc.aweme.book.book.fragment.BaseBookDetailDialogFragment
    public List<Pair<Integer, QPresenter>> subPresenters() {
        ArrayList arrayList = new ArrayList();
        LearningBookDetailTitleBarPresenter learningBookDetailTitleBarPresenter = new LearningBookDetailTitleBarPresenter();
        Intrinsics.checkNotNullParameter(this, "view");
        learningBookDetailTitleBarPresenter.c = this;
        this.themeChangers.add(learningBookDetailTitleBarPresenter);
        arrayList.add(new Pair(0, learningBookDetailTitleBarPresenter));
        Integer numValueOf = Integer.valueOf(R.id.okn);
        LearningBookContentContainerPresenter learningBookContentContainerPresenter = new LearningBookContentContainerPresenter();
        learningBookContentContainerPresenter.c = this;
        arrayList.add(new Pair(numValueOf, learningBookContentContainerPresenter));
        Integer numValueOf2 = Integer.valueOf(R.id.ok2);
        LearningBookHeaderContainerPresenter learningBookHeaderContainerPresenter = new LearningBookHeaderContainerPresenter();
        learningBookHeaderContainerPresenter.c = this;
        arrayList.add(new Pair(numValueOf2, learningBookHeaderContainerPresenter));
        Integer numValueOf3 = Integer.valueOf(R.id.okr);
        LearningBookDetailTabLayoutPresenter learningBookDetailTabLayoutPresenter = new LearningBookDetailTabLayoutPresenter();
        learningBookDetailTabLayoutPresenter.c = this;
        this.themeChangers.add(learningBookDetailTabLayoutPresenter);
        arrayList.add(new Pair(numValueOf3, learningBookDetailTabLayoutPresenter));
        Integer numValueOf4 = Integer.valueOf(R.id.okz);
        LearningBookDetailViewPagerPresenter learningBookDetailViewPagerPresenter = new LearningBookDetailViewPagerPresenter(getDialog());
        this.themeChangers.add(learningBookDetailViewPagerPresenter);
        arrayList.add(new Pair(numValueOf4, learningBookDetailViewPagerPresenter));
        Integer numValueOf5 = Integer.valueOf(R.id.okm);
        getDialog();
        LearningBookDetailStatusPresenter learningBookDetailStatusPresenter = new LearningBookDetailStatusPresenter();
        learningBookDetailStatusPresenter.c = this;
        arrayList.add(new Pair(numValueOf5, learningBookDetailStatusPresenter));
        LearningBookDetailFloatEntrancePresenter learningBookDetailFloatEntrancePresenter = new LearningBookDetailFloatEntrancePresenter();
        learningBookDetailFloatEntrancePresenter.c = this;
        arrayList.add(new Pair(0, learningBookDetailFloatEntrancePresenter));
        LearningBookDetailBasePresenter learningBookDetailBasePresenter = new LearningBookDetailBasePresenter() { // from class: X.10ED
            public final C10EC e = new IAccountUserService.IAccountUserChangeListener() { // from class: X.10EC
                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final String getListenerTag() {
                    return "LearningUserStatePresenter";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
                public final void onUserLogin(User user) throws IllegalAccessException, InstantiationException {
                    XReadableMap xReadableMapCreateXReadableMap;
                    Intrinsics.checkNotNullParameter(user, "user");
                    a0().bl1();
                    getClass();
                    XBridgePlatform platform = XBridge.INSTANCE.getPlatform(LynxPlatform.class);
                    if (platform != null) {
                        xReadableMapCreateXReadableMap = platform.createXReadableMap(new LinkedHashMap());
                    } else {
                        xReadableMapCreateXReadableMap = null;
                    }
                    EventCenter.enqueueEvent(new Event("loginStatusChange", System.currentTimeMillis(), xReadableMapCreateXReadableMap));
                }
            };

            @Override // X.AbstractC19254210Ef
            public final void Z() {
                AccountProxyService.userService().addUserChangeListener(this.e);
            }

            @Override // X.AbstractC19254210Ef, X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                AccountProxyService.userService().removeUserChangeListener(this.e);
            }
        };
        learningBookDetailBasePresenter.c = this;
        arrayList.add(new Pair(0, learningBookDetailBasePresenter));
        arrayList.add(new Pair(0, this.behaviorPresenter));
        Integer numValueOf6 = Integer.valueOf(R.id.okd);
        LearningBookDetailBasePresenter learningBookDetailBasePresenter2 = new LearningBookDetailBasePresenter() { // from class: X.10Er
            @Override // X.C10FX
            public final void W() {
                InterfaceC19255510Es interfaceC19255510Es;
                LinearLayoutCompat feedContainer;
                int iDp2px;
                BookDetailParams bookDetailParamsZk1;
                BookDetailParams bookDetailParamsZk12 = a0().Zk1();
                if ((bookDetailParamsZk12 == null || !bookDetailParamsZk12.isUseActivity() || (bookDetailParamsZk1 = a0().Zk1()) == null || !bookDetailParamsZk1.getFullScreen()) && (interfaceC19255510Es = this.c) != null && (feedContainer = interfaceC19255510Es.getFeedContainer()) != null) {
                    if (DeviceUtils.hasNavBar(getQContext().activity())) {
                        iDp2px = DuxUnitExtensionKt.dp2px(10) + DeviceUtils.getNavigationBarHeight(getQContext().activity());
                    } else {
                        iDp2px = DuxUnitExtensionKt.dp2px(10);
                    }
                    feedContainer.setPadding(0, 0, 0, iDp2px);
                }
            }
        };
        learningBookDetailBasePresenter2.c = this;
        arrayList.add(new Pair(numValueOf6, learningBookDetailBasePresenter2));
        return arrayList;
    }

    public final void setPlayStateChange(Function1<? super Boolean, Unit> function1) {
        this.playStateChange = function1;
    }

    @JvmStatic
    public static final BookDetailDialogFragment newInstance(DuxBasicPanel.Builder builder) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(builder, "builder");
        BookDetailDialogFragment bookDetailDialogFragment = new BookDetailDialogFragment();
        bookDetailDialogFragment.setPanelConfig(builder);
        return bookDetailDialogFragment;
    }

    private final void notifyResetTheme(int i) {
        Iterator<T> it = this.themeChangers.iterator();
        while (it.hasNext()) {
            ((InterfaceC19256010Ex) it.next()).l2(i);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.isPageLeave) {
            onPageLeave("blank");
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.createTime = System.currentTimeMillis();
        setOnDialogBackPressCallback(new ALambdaS869S0100000_38(this, 15));
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        handleVideoPlay();
        if (!this.isPageLeave) {
            onPageLeave("unknown");
        }
    }

    @Override // X.InterfaceC19255510Es
    public void onPlayStatusChange(boolean z) {
        Function1<? super Boolean, Unit> function1;
        if (((Boolean) BookDetailPlayControl.LIZ.getValue()).booleanValue() && (function1 = this.playStateChange) != null) {
            if (this.isPlay == z) {
                return;
            }
            this.isPlay = z;
            function1.invoke(Boolean.valueOf(z));
            return;
        }
        if (z) {
            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
        } else {
            if (!z) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.InterfaceC19255510Es
    public void onResetTheme(int i) {
        boolean z;
        notifyResetTheme(i);
        boolean statusDarkColor = getStatusDarkColor();
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        if (statusDarkColor == z) {
            return;
        }
        Window window = null;
        if (i != 0) {
            FragmentActivity activity = getActivity();
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            }
            C853520XTn.LJIILLIIL(activity, window, false);
            return;
        }
        FragmentActivity activity2 = getActivity();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window = dialog2.getWindow();
        }
        C853520XTn.LJIILLIIL(activity2, window, true);
    }

    public final void onPageLeave(String str) {
        this.isPageLeave = true;
        if (getActivity() == null) {
            C10EW.LIZIZ(null, System.currentTimeMillis() - this.createTime, str, false, false, false, false);
        } else {
            C10EW.LIZIZ(getBookDetailViewModel().Zk1(), System.currentTimeMillis() - this.createTime, str, getBookDetailViewModel().B, getBookDetailViewModel().D, getBookDetailViewModel().E, getBookDetailViewModel().C);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.book.book.fragment.BaseBookDetailDialogFragment, com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initArguments();
        showEvent();
        initStatusBar();
        initStatics();
    }

    @Override // X.InterfaceC19255510Es
    public void onGetBackGroundColor(int i, int i2, int i3, int i4) {
        Boolean boolValueOf;
        Window window;
        if (i2 != 0 && i3 != 0) {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, 300.0f, i3, i2, Shader.TileMode.CLAMP));
            ShapeDrawable shapeDrawable2 = new ShapeDrawable();
            shapeDrawable2.getPaint().setColor(i2);
            LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawable2, shapeDrawable});
            View view = getView();
            if (view != null) {
                view.setBackground(layerDrawable);
            }
            i = i3;
        } else {
            View view2 = getView();
            if (view2 != null) {
                view2.setBackgroundColor(i);
            }
            View view3 = this.headerContainer;
            if (view3 != null) {
                view3.setBackgroundColor(i);
            }
            View view4 = this.contentContainer;
            if (view4 != null) {
                view4.setBackgroundColor(i);
            }
        }
        BookDetailParams bookDetailParamsZk1 = getBookDetailViewModel().Zk1();
        Window window2 = null;
        if (bookDetailParamsZk1 != null) {
            boolValueOf = Boolean.valueOf(bookDetailParamsZk1.getFullScreen());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            Intrinsics.checkNotNull(window);
            C853520XTn.LJIIIIZZ(window, i);
            if (i4 == 0) {
                FragmentActivity activity = getActivity();
                Dialog dialog2 = getDialog();
                if (dialog2 != null) {
                    window2 = dialog2.getWindow();
                }
                C853520XTn.LJIILLIIL(activity, window2, true);
                return;
            }
            FragmentActivity activity2 = getActivity();
            Dialog dialog3 = getDialog();
            if (dialog3 != null) {
                window2 = dialog3.getWindow();
            }
            C853520XTn.LJIILLIIL(activity2, window2, false);
        }
    }
}
