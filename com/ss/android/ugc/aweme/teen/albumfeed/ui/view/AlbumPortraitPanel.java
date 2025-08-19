package com.ss.android.ugc.aweme.teen.albumfeed.ui.view;

import X.C05PQ;
import X.C1254790ieI;
import X.C1295300jhd;
import X.C1305840jyd;
import X.C1306220jzF;
import X.C1306420jzZ;
import X.C1306790k0A;
import X.C1311970k8W;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C817760Vvn;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS165S0100000_28;
import Y.ASListenerS11S0100000_20;
import Y.ATListenerS626S0100000_20;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.presenter.TeenAlbumPresenter;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.fragment.TeenAlbumFeedFragment;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.utils.TeenAlbumCollectHelper;
import com.ss.android.ugc.aweme.teen.albumfeed.utils.TeenAlbumCollectHelper$initView$1;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class AlbumPortraitPanel extends BottomSheetDialog {
    public final int ALBUM_IMAGE_SCALE_WIDTH;
    public final int POINT_MARGIN_WIDTH;
    public FragmentActivity activity;
    public final Lazy albumFeedViewModel$delegate;
    public TeenAlbumInfo albumInfo;
    public C1306790k0A albumListAdapter;
    public LinearLayoutManager albumListLayoutManager;
    public TeenAlbumPresenter albumPresenter;
    public BottomSheetBehavior<FrameLayout> behavior;
    public Disposable bgDisposable;
    public TeenAlbumCollectHelper collectHelper;
    public Observer<Aweme> curPlayedObserver;
    public long dialogShowTime;
    public TeenAlbumFeedFragment fragment;
    public boolean isTouchPointInTitleView;
    public Observer<Integer> loadBeforeObserver;
    public Observer<Integer> loadMoreObserver;
    public final MobParams mobParams;
    public TeenAlbumPlayControlContext playControlContext;
    public Observer<Integer> refreshObserver;
    public final Lazy teenVideoPlayVM$delegate;

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    public final TeenAlbumInfo getAlbumInfo() {
        return this.albumInfo;
    }

    public final TeenAlbumFeedFragment getFragment() {
        return this.fragment;
    }

    public final void updateCollectStatus() {
        TeenAlbumCollectHelper teenAlbumCollectHelper = this.collectHelper;
        if (teenAlbumCollectHelper != null) {
            teenAlbumCollectHelper.LIZIZ();
        }
    }

    private final void setCondition() {
        TimonTransmit.android_view_View_post(findViewById(R.id.ahc), new Runnable() { // from class: X.0WWM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewFindViewById = this.a.findViewById(R.id.ehu);
                if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
                    this.a.behavior = BottomSheetBehavior.from(viewFindViewById);
                    AlbumPortraitPanel albumPortraitPanel = this.a;
                    BottomSheetBehavior<FrameLayout> bottomSheetBehavior = albumPortraitPanel.behavior;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.setPeekHeight(albumPortraitPanel.findViewById(R.id.ahc).getHeight());
                    }
                }
            }
        });
    }

    public final C1306220jzF getAlbumFeedViewModel() {
        return (C1306220jzF) this.albumFeedViewModel$delegate.getValue();
    }

    public final C1305840jyd getTeenVideoPlayVM() {
        return (C1305840jyd) this.teenVideoPlayVM$delegate.getValue();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        C05PQ.LIZ(this);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void addAppBackgroundObserve() {
        this.bgDisposable = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 399), 100));
    }

    public final void onLoadBeforeError() {
        TimonTransmit.android_view_View_postDelayed(findViewById(R.id.ahc), new Runnable() { // from class: X.0k02
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNeutralToast(this.a.getActivity(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
                RecyclerView recyclerView = (RecyclerView) this.a.findViewById(R.id.ah7);
                if (recyclerView != null) {
                    recyclerView.smoothScrollBy(0, UnitUtils.dp2px(60.5d));
                }
            }
        }, 1000L);
    }

    public final void onLoadMoreError() {
        TimonTransmit.android_view_View_postDelayed(findViewById(R.id.ahc), new Runnable() { // from class: X.0k03
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = (RecyclerView) this.a.findViewById(R.id.ah7);
                if (recyclerView != null) {
                    recyclerView.smoothScrollBy(0, -UnitUtils.dp2px(60.5d));
                }
                DmtToast.makeNeutralToast(this.a.getActivity(), UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
            }
        }, 1000L);
    }

    public final void tryLoadBefore() {
        if (!NetworkUtils.isNetworkAvailable(this.activity)) {
            onLoadBeforeError();
            return;
        }
        TeenAlbumPresenter teenAlbumPresenter = this.albumPresenter;
        if (teenAlbumPresenter != null) {
            teenAlbumPresenter.LIZIZ(this.albumInfo);
        }
    }

    public final void tryLoadMore() {
        if (!NetworkUtils.isNetworkAvailable(this.activity)) {
            onLoadMoreError();
            return;
        }
        TeenAlbumPresenter teenAlbumPresenter = this.albumPresenter;
        if (teenAlbumPresenter != null) {
            teenAlbumPresenter.LIZJ(this.albumInfo);
        }
    }

    private final void initEvent() {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(findViewById(R.id.ahc), new ATListenerS626S0100000_20(this, 17));
        ((RecyclerView) findViewById(R.id.ah7)).addOnScrollListener(new ASListenerS11S0100000_20(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, MessageConstant.MessageType.MESSAGE_ALARM));
    }

    private final void init() {
        int screenHeight = UIUtils.getScreenHeight(getContext()) - UIUtils.getStatusBarHeight(getContext());
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            Window window2 = getWindow();
            Intrinsics.checkNotNull(window2);
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.gravity = 80;
            Window window3 = getWindow();
            Intrinsics.checkNotNull(window3);
            window3.setAttributes(attributes);
            window.setWindowAnimations(R.style.__res_0x7f120918);
            setCanceledOnTouchOutside(true);
        }
    }

    private final void initDialogAlbumListView() {
        C1306790k0A c1306790k0A = new C1306790k0A(new ALambdaS965S0100000_28(this, 47));
        this.albumListAdapter = c1306790k0A;
        c1306790k0A.g = new ALambdaS859S0100000_28(this, 678);
        c1306790k0A.f = new ALambdaS859S0100000_28(this, 679);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ah7);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity);
        this.albumListLayoutManager = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        C1306790k0A c1306790k0A2 = this.albumListAdapter;
        if (c1306790k0A2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListAdapter");
            c1306790k0A2 = null;
        }
        recyclerView.setAdapter(c1306790k0A2);
    }

    private final void initVM() {
        MutableLiveData<Aweme> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        TeenAlbumFeedFragment teenAlbumFeedFragment = this.fragment;
        C1306790k0A c1306790k0A = this.albumListAdapter;
        if (c1306790k0A == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumListAdapter");
            c1306790k0A = null;
        }
        C1306220jzF vm = getAlbumFeedViewModel();
        Intrinsics.checkNotNull(vm);
        c1306790k0A.getClass();
        Intrinsics.checkNotNullParameter(vm, "vm");
        c1306790k0A.k = vm;
        this.playControlContext = teenAlbumFeedFragment.TV();
        this.albumPresenter = teenAlbumFeedFragment.RV();
        C1306220jzF albumFeedViewModel = getAlbumFeedViewModel();
        if (albumFeedViewModel != null && (mutableLiveData4 = albumFeedViewModel.d) != null) {
            mutableLiveData4.observeForever(this.refreshObserver);
        }
        C1306220jzF albumFeedViewModel2 = getAlbumFeedViewModel();
        if (albumFeedViewModel2 != null && (mutableLiveData3 = albumFeedViewModel2.f) != null) {
            mutableLiveData3.observeForever(this.loadBeforeObserver);
        }
        C1306220jzF albumFeedViewModel3 = getAlbumFeedViewModel();
        if (albumFeedViewModel3 != null && (mutableLiveData2 = albumFeedViewModel3.e) != null) {
            mutableLiveData2.observeForever(this.loadMoreObserver);
        }
        C1305840jyd teenVideoPlayVM = getTeenVideoPlayVM();
        if (teenVideoPlayVM != null && (mutableLiveData = teenVideoPlayVM.d) != null) {
            mutableLiveData.observeForever(this.curPlayedObserver);
        }
    }

    private final void updateDialogTitle() {
        int screenWidth = (((UIUtils.getScreenWidth(getContext()) - ((int) UIUtils.dip2Px(getContext(), 92.0f))) - calculateTextViewWidth((TextView) findViewById(R.id.ahd))) - this.POINT_MARGIN_WIDTH) - this.ALBUM_IMAGE_SCALE_WIDTH;
        if (calculateTextViewWidth((TextView) findViewById(R.id.afz)) > screenWidth) {
            findViewById(R.id.afz).getLayoutParams().width = screenWidth;
            findViewById(R.id.afy).invalidate();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        MutableLiveData<Aweme> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        super.dismiss();
        this.fragment.onEpisodePanelClose();
        C1306420jzZ.LIZJ(0, Long.valueOf(SystemClock.elapsedRealtime() - this.dialogShowTime));
        C1306220jzF albumFeedViewModel = getAlbumFeedViewModel();
        if (albumFeedViewModel != null && (mutableLiveData4 = albumFeedViewModel.d) != null) {
            mutableLiveData4.removeObserver(this.refreshObserver);
        }
        C1306220jzF albumFeedViewModel2 = getAlbumFeedViewModel();
        if (albumFeedViewModel2 != null && (mutableLiveData3 = albumFeedViewModel2.f) != null) {
            mutableLiveData3.removeObserver(this.loadBeforeObserver);
        }
        C1306220jzF albumFeedViewModel3 = getAlbumFeedViewModel();
        if (albumFeedViewModel3 != null && (mutableLiveData2 = albumFeedViewModel3.e) != null) {
            mutableLiveData2.removeObserver(this.loadMoreObserver);
        }
        C1305840jyd teenVideoPlayVM = getTeenVideoPlayVM();
        if (teenVideoPlayVM != null && (mutableLiveData = teenVideoPlayVM.d) != null) {
            mutableLiveData.removeObserver(this.curPlayedObserver);
        }
        Disposable disposable = this.bgDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        TeenAlbumCollectHelper teenAlbumCollectHelper = this.collectHelper;
        if (teenAlbumCollectHelper != null) {
            DuxPopover duxPopover = teenAlbumCollectHelper.LJII;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
            teenAlbumCollectHelper.LJII = null;
        }
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LJI("album_panel_show");
    }

    private final void initView() {
        int iIntValue;
        Integer totalEpisode;
        ((TextView) findViewById(R.id.afz)).setText(this.albumInfo.getTitle());
        TextView textView = (TextView) findViewById(R.id.ahd);
        Resources resourcesLJ = C817760Vvn.LJ();
        Object[] objArr = new Object[1];
        TeenAlbumStatus status = this.albumInfo.getStatus();
        if (status != null && (totalEpisode = status.getTotalEpisode()) != null) {
            iIntValue = totalEpisode.intValue();
        } else {
            iIntValue = 0;
        }
        objArr[0] = Integer.valueOf(iIntValue);
        UIUtils.setText(textView, resourcesLJ.getString(R.string.__res_0x7f118851, objArr));
        if (C1295300jhd.LIZ() && this.activity.getResources().getConfiguration().orientation == 2) {
            UiExtKt.LIZLLL(findViewById(R.id.ahc), new ALambdaS912S0100000_28(this, 400));
        }
        initDialogAlbumListView();
        setCondition();
        TeenAlbumCollectHelper teenAlbumCollectHelper = new TeenAlbumCollectHelper(this.fragment, findViewById(R.id.d5l), this.albumInfo, this.mobParams);
        View view = teenAlbumCollectHelper.LJI;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new TeenAlbumCollectHelper$initView$1(teenAlbumCollectHelper));
        }
        teenAlbumCollectHelper.LIZIZ();
        this.collectHelper = teenAlbumCollectHelper;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        MutableLiveData<Boolean> mutableLiveData;
        int i;
        MutableLiveData<Boolean> mutableLiveData2;
        RecyclerView.Adapter adapter = ((RecyclerView) findViewById(R.id.ah7)).getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.albumfeed.ui.adapter.TeenPortraitPanelEpisodeChooserAdapter");
        C1306790k0A c1306790k0A = (C1306790k0A) adapter;
        if (c1306790k0A.getBasicItemCount() != 0) {
            findViewById(R.id.t1i).setVisibility(8);
            findViewById(R.id.ah7).setVisibility(0);
        } else {
            findViewById(R.id.t1i).setVisibility(0);
            findViewById(R.id.hd__res_0x7f0a33ed).setVisibility(8);
            findViewById(R.id.ah7).setVisibility(8);
        }
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) findViewById(R.id.ah7)).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        C1306220jzF c1306220jzF = c1306790k0A.k;
        Boolean value = null;
        if (c1306220jzF != null && (mutableLiveData = c1306220jzF.g) != null && mutableLiveData.getValue() != null) {
            C1306220jzF c1306220jzF2 = c1306790k0A.k;
            if (c1306220jzF2 != null && (mutableLiveData2 = c1306220jzF2.g) != null) {
                value = mutableLiveData2.getValue();
            }
            Intrinsics.checkNotNull(value);
            if (value.booleanValue()) {
                i = c1306790k0A.j;
            } else {
                i = c1306790k0A.j - 1;
            }
            if (i >= 0) {
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
            }
        }
        this.dialogShowTime = SystemClock.elapsedRealtime();
        this.fragment.onEpisodePanelShow();
        addAppBackgroundObserve();
        updateDialogTitle();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setActivity(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.activity = fragmentActivity;
    }

    public final void setAlbumInfo(TeenAlbumInfo teenAlbumInfo) {
        Intrinsics.checkNotNullParameter(teenAlbumInfo, "<set-?>");
        this.albumInfo = teenAlbumInfo;
    }

    public final void setFragment(TeenAlbumFeedFragment teenAlbumFeedFragment) {
        Intrinsics.checkNotNullParameter(teenAlbumFeedFragment, "<set-?>");
        this.fragment = teenAlbumFeedFragment;
    }

    private final int calculateTextViewWidth(TextView textView) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        return textView.getMeasuredWidth();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d362b);
        initView();
        initVM();
        initEvent();
        init();
        C1311970k8W c1311970k8W = C1311970k8W.a;
        C1311970k8W.LIZ("album_panel_show");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_teen_albumfeed_ui_view_AlbumPortraitPanel_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    public final boolean isTouchPointInView(RelativeLayout relativeLayout, int i, int i2) {
        if (relativeLayout == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(relativeLayout, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int measuredWidth = relativeLayout.getMeasuredWidth() + i3;
        int measuredHeight = relativeLayout.getMeasuredHeight() + i4;
        if (i4 > i2 || i2 > measuredHeight || i < i3 || i > measuredWidth) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumPortraitPanel(FragmentActivity activity, int i, TeenAlbumFeedFragment fragment, TeenAlbumInfo albumInfo, MobParams mobParams) {
        super(activity, R.style.__res_0x7f120b36);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.activity = activity;
        this.fragment = fragment;
        this.albumInfo = albumInfo;
        this.mobParams = mobParams;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.teenVideoPlayVM$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 680));
        this.albumFeedViewModel$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(this, 677));
        this.ALBUM_IMAGE_SCALE_WIDTH = (int) UIUtils.dip2Px(getContext(), 24.0f);
        this.POINT_MARGIN_WIDTH = (int) UIUtils.dip2Px(getContext(), 15.0f);
        this.refreshObserver = new AObjectS165S0100000_28(this, 123);
        this.loadBeforeObserver = new AObjectS165S0100000_28(this, BuildConfig.VERSION_CODE);
        this.loadMoreObserver = new AObjectS165S0100000_28(this, 122);
        this.curPlayedObserver = new AObjectS165S0100000_28(this, 120);
    }
}
