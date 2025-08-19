package com.ss.android.ugc.aweme.dsp.playpage.queuedialog;

import X.C0B9H;
import X.C0BKU;
import X.C0NMP;
import X.C1254790ieI;
import X.C1363550lTi;
import X.C1865307Ce;
import X.C18RH;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2193201Aln;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2197901AtN;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC2188581AeL;
import X.InterfaceC2195061Aon;
import X.InterfaceC2197641Asx;
import X.InterfaceC2197911AtO;
import X.InterfaceC2199061AvF;
import Y.ACListenerS264S0200000_46;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS133S0100000_46;
import Y.ADListenerS725S0100000_46;
import Y.AObjectS166S0100000_29;
import Y.AObjectS182S0100000_46;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.PlayQueueCellView;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.PlayQueueDialogViewModel;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MDPlayQueueDialog extends BottomSheetDialog implements InterfaceC2199061AvF, IMusicQueueListener, C0B9H {
    public static final C2197901AtN Companion = new Object() { // from class: X.1AtN
    };
    public final FragmentActivity host;
    public final LinearLayoutManager layoutManager;
    public int loadMoreSize;
    public final C0BKU mAdapter;
    public View mCancelButton;
    public InterfaceC2197911AtO mCleanListener;
    public String mDisableDeleteBteQueueName;
    public boolean mEnablePlayModeSwitch;
    public boolean mEnableSplit;
    public TextView mLeftTitle;
    public ImageView mPlayModeIcon;
    public RecyclerView mRecyclerView;
    public SmartRefreshLayout mRefreshLayout;
    public TextView mRightTitle;
    public MDQueueDialogContainer mRootView;
    public final PlayQueueDialogViewModel mViewModel;
    public final InterfaceC2197641Asx playController;
    public final DspScene scene;

    @Override // X.InterfaceC2199061AvF
    public void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackTimeChangedFast(long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onPlaylistChanged(InterfaceC2195061Aon interfaceC2195061Aon) {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public void onVideoSizeChanged(int i, int i2) {
    }

    public final FragmentActivity getHost() {
        return this.host;
    }

    public final int getLoadMoreSize() {
        return this.loadMoreSize;
    }

    public final DspScene getScene() {
        return this.scene;
    }

    private final void updatePlayMode() {
        PlayMode playMode;
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null && (playMode = interfaceC2197641Asx.getPlayMode()) != null) {
            onPlayModeChanged(playMode);
        }
    }

    private final void initPlayMode() {
        ACListenerS66S0100000_29 aCListenerS66S0100000_29 = new ACListenerS66S0100000_29(this, 26);
        ImageView imageView = this.mPlayModeIcon;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, aCListenerS66S0100000_29);
        }
        TextView textView = this.mRightTitle;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, aCListenerS66S0100000_29);
        }
    }

    public final C2189241AfP getPlaylistType() {
        DspPlaylist dspPlaylist;
        C2189241AfP c2189241AfPLJIIJJI;
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL = null;
        if (interfaceC2197641Asx != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2197641Asx.LJIILIIL();
        }
        if (!(interfaceC2195061AonLJIILIIL instanceof DspPlaylist) || (dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL) == null || (c2189241AfPLJIIJJI = dspPlaylist.LJIIJJI()) == null) {
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            return C2189241AfP.LIZJ;
        }
        return c2189241AfPLJIIJJI;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null) {
            interfaceC2197641Asx.LJIJ(this);
        }
        InterfaceC2197641Asx interfaceC2197641Asx2 = this.playController;
        if (interfaceC2197641Asx2 != null) {
            interfaceC2197641Asx2.addMusicQueueListener(this);
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null) {
            interfaceC2197641Asx.LJII(this);
        }
        InterfaceC2197641Asx interfaceC2197641Asx2 = this.playController;
        if (interfaceC2197641Asx2 != null) {
            interfaceC2197641Asx2.removeMusicQueueListener(this);
        }
        EventBusWrapper.unregister(this);
        this.mViewModel.onCleared();
        super.onDetachedFromWindow();
    }

    private final void setDialogStyle() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.host.getResources(), R.color.transparent));
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    private final void initWindow() {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
        } else {
            attributes = null;
        }
        int screenWidth = DeviceUtils.getScreenWidth(getContext());
        if (attributes != null) {
            attributes.width = PadCommonServiceImpl.LIZJ().LJIL(screenWidth, getContext());
            attributes.height = -1;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setSoftInputMode(32);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.__res_0x7f1209e0);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        C2194581Ao1 current;
        C2194521Anv c2194521Anv;
        String strLIZLLL;
        MobParam mobParam;
        initViewModel();
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        updatePlayMode();
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        String strLIZLLL2 = null;
        if (interfaceC2197641Asx != null) {
            current = interfaceC2197641Asx.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) current) != null) {
            PageContext pageContextLJJIIJ = this.playController.LJJIIJ();
            if (!(pageContextLJJIIJ instanceof PageContext)) {
                pageContextLJJIIJ = null;
            }
            HashMap mapLJ = MusicLoggerUtil.LJ(pageContextLJJIIJ, c2194521Anv);
            C2189241AfP c2189241AfP = c2194521Anv.LIZIZ;
            if (pageContextLJJIIJ != null && (mobParam = pageContextLJJIIJ.c) != null) {
                strLIZLLL2 = mobParam.getActionSheetName();
            }
            if ((strLIZLLL2 == null || strLIZLLL2.length() == 0) && ((strLIZLLL = C2193201Aln.LIZLLL(c2194521Anv)) == null || strLIZLLL.length() == 0 ? c2189241AfP == null || (strLIZLLL2 = c2189241AfP.LIZIZ) == null : (strLIZLLL2 = C2193201Aln.LIZLLL(c2194521Anv)) == null)) {
                strLIZLLL2 = "";
            }
            mapLJ.put("action_sheet_name", strLIZLLL2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("action_sheet_show", mapLJ, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspPlayQueueDialogShow", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
        }
    }

    private final void initView() {
        this.mRootView = (MDQueueDialogContainer) findViewById(R.id.dialog_root);
        this.mLeftTitle = (TextView) findViewById(R.id._0pc_res_0x7f0aadd0);
        this.mRightTitle = (TextView) findViewById(R.id._0p7_res_0x7f0aadef);
        this.mPlayModeIcon = (ImageView) findViewById(R.id.til);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mCancelButton = findViewById(R.id.b_g_res_0x7f0a12ae);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.f35);
        this.mRefreshLayout = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.LJJIII(new C0NMP(this.host), -2);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.mRefreshLayout;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.LJJIFFI(new OnLoadMoreListener() { // from class: X.1Ast
                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public final void onLoadMore(RefreshLayout it) {
                    PageContext pageContextLJJIIJ;
                    MDPageKey mDPageKey;
                    Intrinsics.checkNotNullParameter(it, "it");
                    InterfaceC2197641Asx interfaceC2197641Asx = this.a.playController;
                    String str = null;
                    if (interfaceC2197641Asx != null) {
                        pageContextLJJIIJ = interfaceC2197641Asx.LJJIIJ();
                    } else {
                        pageContextLJJIIJ = null;
                    }
                    if ((pageContextLJJIIJ instanceof PageContext) && pageContextLJJIIJ != null && (mDPageKey = pageContextLJJIIJ.b) != null) {
                        str = C2191621AjF.LIZJ(mDPageKey).LJ;
                    }
                    MDPlayQueueDialog mDPlayQueueDialog = this.a;
                    PlayQueueDialogViewModel playQueueDialogViewModel = mDPlayQueueDialog.mViewModel;
                    C2187991AdO c2187991AdO = new C2187991AdO();
                    c2187991AdO.LIZ = mDPlayQueueDialog.getLoadMoreSize();
                    c2187991AdO.LIZIZ = this.a.getScene();
                    c2187991AdO.LIZLLL = str;
                    playQueueDialogViewModel.Zk1(new C2188001AdP(c2187991AdO));
                }
            });
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.mAdapter);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.layoutManager);
        }
        View view = this.mCancelButton;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1932));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS725S0100000_46(this, 2));
        initPlayMode();
        View view2 = this.mCancelButton;
        if (view2 != null) {
            C2189431Afi.LIZLLL(R.color.BGPrimary, view2);
        }
        MDQueueDialogContainer mDQueueDialogContainer = this.mRootView;
        if (mDQueueDialogContainer != null) {
            C2189431Afi.LIZLLL(R.color.BGPrimary, mDQueueDialogContainer);
        }
    }

    private final void initViewModel() {
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        DspPlaylist dspPlaylist;
        boolean hasMore;
        DspDataLoader dspDataLoaderLJI;
        PublishSubject<Collection<C2194581Ao1>> publishSubjectLIZ;
        Disposable disposableSubscribe;
        PlayQueueDialogViewModel playQueueDialogViewModel = this.mViewModel;
        playQueueDialogViewModel.getClass();
        playQueueDialogViewModel.d = new MutableLiveData<>();
        playQueueDialogViewModel.e = new MutableLiveData<>();
        playQueueDialogViewModel.f = new MutableLiveData<>();
        playQueueDialogViewModel.g = new MutableLiveData<>();
        playQueueDialogViewModel.h = new MutableLiveData<>();
        playQueueDialogViewModel.i = new MutableLiveData<>();
        playQueueDialogViewModel.j = new MutableLiveData<>();
        final PlayQueueDialogViewModel playQueueDialogViewModel2 = this.mViewModel;
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null) {
            interfaceC2195061AonLJIILIIL = interfaceC2197641Asx.LJIILIIL();
        } else {
            interfaceC2195061AonLJIILIIL = null;
        }
        if (interfaceC2195061AonLJIILIIL instanceof DspPlaylist) {
            dspPlaylist = (DspPlaylist) interfaceC2195061AonLJIILIIL;
        } else {
            dspPlaylist = null;
        }
        playQueueDialogViewModel2.c = dspPlaylist;
        if (dspPlaylist != null && (dspDataLoaderLJI = dspPlaylist.LJI()) != null && (publishSubjectLIZ = dspDataLoaderLJI.LIZ()) != null && (disposableSubscribe = publishSubjectLIZ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(playQueueDialogViewModel2, 368), 62), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(playQueueDialogViewModel2, 39), 62))) != null) {
            C2189431Afi.LIZ(disposableSubscribe, playQueueDialogViewModel2);
        }
        MutableLiveData<Boolean> mutableLiveData = playQueueDialogViewModel2.h;
        DspPlaylist dspPlaylist2 = playQueueDialogViewModel2.c;
        if (dspPlaylist2 != null) {
            hasMore = dspPlaylist2.getHasMore();
        } else {
            hasMore = true;
        }
        mutableLiveData.postValue(Boolean.valueOf(hasMore));
        DspPlaylist dspPlaylist3 = playQueueDialogViewModel2.c;
        if (dspPlaylist3 != null) {
            dspPlaylist3.LJIIIZ = new InterfaceC2188581AeL() { // from class: X.1AtC
                @Override // X.InterfaceC2188581AeL
                public final void LIZ(boolean z) {
                    playQueueDialogViewModel2.h.postValue(Boolean.valueOf(z));
                }
            };
        }
        PlayQueueDialogViewModel playQueueDialogViewModel3 = this.mViewModel;
        DspPlaylist dspPlaylist4 = playQueueDialogViewModel3.c;
        if (dspPlaylist4 != null) {
            playQueueDialogViewModel3.d.postValue(dspPlaylist4.LJII());
        }
        this.mViewModel.d.observe(this.host, new AObjectS182S0100000_46(this, 103));
        this.mViewModel.f.observe(this.host, new AObjectS182S0100000_46(this, 104));
        this.mViewModel.h.observe(this.host, new AObjectS182S0100000_46(this, 105));
        this.mViewModel.e.observe(this.host, new AObjectS166S0100000_29(this, BuildConfig.VERSION_CODE));
        this.mViewModel.g.observe(this.host, new AObjectS182S0100000_46(this, 106));
        this.mViewModel.i.observe(this.host, new AObjectS182S0100000_46(this, 107));
        this.mViewModel.j.observe(this.host, new AObjectS166S0100000_29(this, 122));
    }

    public final void setEnablePlayModeSwitch(boolean z) {
        this.mEnablePlayModeSwitch = z;
    }

    public final void setEnableSplit(boolean z) {
        this.mEnableSplit = z;
    }

    public final void setLoadMoreSize(int i) {
        this.loadMoreSize = i;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // X.InterfaceC2199061AvF
    public void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    public final void setDisableDeleteBtnQueueName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mDisableDeleteBteQueueName = name;
    }

    public final void setOnCleanListener(InterfaceC2197911AtO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mCleanListener = listener;
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        this.mAdapter.notifyDataSetChanged();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initWindow();
        EventBusWrapper.register(this);
        setContentView(R.layout.__res_0x7f0d23f5);
        setDialogStyle();
        initView();
    }

    @Override // X.C0B9H
    public void onTrackClick(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null) {
            interfaceC2197641Asx.LJIIIZ(dataSource, new C18RH("FROM_CLICK_QUEUE"));
        }
        this.mAdapter.notifyDataSetChanged();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public final boolean getDeleteEnable(C2194581Ao1 c2194581Ao1) {
        String strLIZLLL;
        PageContext pageContextLJJIIJ;
        MobParam mobParam;
        C2194521Anv c2194521Anv;
        String str = this.mDisableDeleteBteQueueName;
        String enterFrom = null;
        if ((c2194581Ao1 instanceof C2194521Anv) && (c2194521Anv = (C2194521Anv) c2194581Ao1) != null) {
            strLIZLLL = C2193201Aln.LIZLLL(c2194521Anv);
        } else {
            strLIZLLL = null;
        }
        if (!TextUtils.equals(str, strLIZLLL)) {
            InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
            if (interfaceC2197641Asx != null) {
                pageContextLJJIIJ = interfaceC2197641Asx.LJJIIJ();
            } else {
                pageContextLJJIIJ = null;
            }
            if ((pageContextLJJIIJ instanceof PageContext) && pageContextLJJIIJ != null && (mobParam = pageContextLJJIIJ.c) != null) {
                enterFrom = mobParam.getEnterFrom();
            }
            if (!Intrinsics.areEqual(enterFrom, "general_search")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final PlayQueueCellView.PlayStatus getPlayStatus(C2194581Ao1 c2194581Ao1) {
        String id;
        C2194581Ao1 current;
        String id2 = c2194581Ao1.getId();
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null && (current = interfaceC2197641Asx.getCurrent()) != null) {
            id = current.getId();
        } else {
            id = null;
        }
        if (!Intrinsics.areEqual(id2, id)) {
            return PlayQueueCellView.PlayStatus.NO_PLAYING;
        }
        PlaybackState playbackStateLIZ = this.playController.LIZ();
        if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
            return PlayQueueCellView.PlayStatus.PLAYING;
        }
        return PlayQueueCellView.PlayStatus.PAUSE;
    }

    @Override // X.C0B9H
    public void onDeleteClick(C2194581Ao1 dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        if (this.mAdapter.getItemCount() == 1) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setMessage(R.string.__res_0x7f115746);
            builder.setNegativeButton(R.string.__res_0x7f1156e6, (DialogInterface.OnClickListener) null);
            builder.setPositiveButton(R.string.__res_0x7f1156f3, new ACListenerS264S0200000_46(this, dataSource, 9));
            builder.create().showDmtDialog();
            return;
        }
        realDeleteTrack(dataSource);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onPlayModeChanged(PlayMode playMode) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        int i3 = C1363550lTi.LIZ[playMode.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                i = R.drawable.__res_0x7f084570;
                i2 = R.string.__res_0x7f11574d;
            } else {
                i = R.drawable.__res_0x7f08457c;
                i2 = R.string.__res_0x7f11574e;
            }
        } else {
            i = R.drawable.__res_0x7f08458f;
            i2 = R.string.__res_0x7f11574c;
        }
        ImageView imageView = this.mPlayModeIcon;
        if (imageView != null) {
            imageView.setImageResource(i);
            imageView.setContentDescription(imageView.getResources().getString(i2));
        }
        TextView textView = this.mRightTitle;
        if (textView != null) {
            textView.setText(i2);
        }
    }

    public final void mergePlaylistData(List<? extends C2194581Ao1> data) {
        String sourceQueue;
        if (!this.mEnableSplit) {
            C0BKU c0bku = this.mAdapter;
            c0bku.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            c0bku.a.clear();
            c0bku.a.addAll(data);
            c0bku.notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = data.size();
        int i = 0;
        while (i < size) {
            arrayList.add(data.get(i));
            int i2 = i + 1;
            if (i2 <= CollectionsKt__CollectionsKt.getLastIndex(data)) {
                C2194581Ao1 c2194581Ao1 = data.get(i);
                Intrinsics.checkNotNull(c2194581Ao1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                MDMediaStruct mDMediaStruct = ((C2194521Anv) c2194581Ao1).LIZ;
                String sourceQueue2 = null;
                if (mDMediaStruct != null) {
                    sourceQueue = mDMediaStruct.getSourceQueue();
                } else {
                    sourceQueue = null;
                }
                C2194581Ao1 c2194581Ao12 = data.get(i2);
                Intrinsics.checkNotNull(c2194581Ao12, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
                MDMediaStruct mDMediaStruct2 = ((C2194521Anv) c2194581Ao12).LIZ;
                if (mDMediaStruct2 != null) {
                    sourceQueue2 = mDMediaStruct2.getSourceQueue();
                }
                if (!Intrinsics.areEqual(sourceQueue, sourceQueue2)) {
                    arrayList.add(2);
                    arrayList.add(1);
                }
            }
            i = i2;
        }
        C0BKU c0bku2 = this.mAdapter;
        c0bku2.getClass();
        c0bku2.a.clear();
        c0bku2.a.addAll(arrayList);
        c0bku2.notifyDataSetChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realDeleteTrack(X.C2194581Ao1 r7) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog.realDeleteTrack(X.1Ao1):void");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        PlayMode playMode;
        this.mAdapter.notifyDataSetChanged();
        InterfaceC2197641Asx interfaceC2197641Asx = this.playController;
        if (interfaceC2197641Asx != null) {
            playMode = interfaceC2197641Asx.getPlayMode();
        } else {
            playMode = null;
        }
        if (playMode == PlayMode.SHUFFLE) {
            this.mViewModel.j.postValue(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDPlayQueueDialog(FragmentActivity host, InterfaceC2197641Asx interfaceC2197641Asx, DspScene scene) {
        super(host);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.host = host;
        this.playController = interfaceC2197641Asx;
        this.scene = scene;
        this.mViewModel = (PlayQueueDialogViewModel) ViewModelProviders.of(host).get(PlayQueueDialogViewModel.class);
        this.layoutManager = new LinearLayoutManager(host);
        this.mEnablePlayModeSwitch = true;
        this.mDisableDeleteBteQueueName = "single";
        this.loadMoreSize = 6;
        this.mAdapter = new C0BKU(this);
    }
}
