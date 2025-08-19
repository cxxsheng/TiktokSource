package com.ss.android.ugc.aweme.musiccard.basedialog;

import X.AbstractC2194971Aoe;
import X.AnonymousClass0206;
import X.C05C6;
import X.C1098904Bk;
import X.C12PS;
import X.C12XE;
import X.C12Y1;
import X.C1337660knx;
import X.C1900440zRf;
import X.C2189431Afi;
import X.C2191661AjJ;
import X.C2193291Alw;
import X.C2196161AqZ;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196531ArA;
import X.C2196591ArG;
import X.C2196941Arp;
import X.C2199171AvQ;
import X.C510310Jt4;
import X.C564520LyJ;
import X.C846950X4g;
import X.InterfaceC1512505pI;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195491ApU;
import Y.AConsumerS133S0100000_46;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext;
import com.ss.android.ugc.aweme.dsp.luna.ProgressLayout;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.PageParam;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.musiclist.player.MusicServicePlayerControllerProvider;
import com.ss.android.ugc.aweme.musiclist.player.playerservice.MusicPlayerServiceController;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseMusicCardExtensionDialogFragment extends BottomSheetDialogFragment implements C05C6, InterfaceC2195491ApU, InterfaceC2188361Adz, SceneInterface {
    public static final C2196941Arp Companion = new Object() { // from class: X.1Arp
    };
    public C2196161AqZ adapter;
    public LunaComplianceView complianceView;
    public View container;
    public LinearLayout diversionArea;
    public View diversionAreaPlaceholder;
    public LunaDownloadButton downloadButton;
    public MDErrorView errorView;
    public DuxImageView gradientMask;
    public MusicLoadingDialog loadingDialog;
    public C2196311Aqo logDownloadParams;
    public MusicCardExtensionDialogContext pageContext;
    public IMusicListPlayerController playerController;
    public ProgressLayout progressLayout;
    public RecyclerView recyclerView;
    public AbstractC2194971Aoe viewModel;
    public boolean enableListScroll = true;
    public final ShowFeedDiversionBottomBarScene showFeedDiversionBottomBarScene = ShowFeedDiversionBottomBarScene.RECOMMEND;
    public final Lazy guideExecutor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 923));

    public abstract C12PS getBackgroundListener();

    public abstract /* synthetic */ GuideUseLunaScene getDiversionScene();

    public abstract C2196531ArA getEventParams();

    public double getPageHeightRatio() {
        return 0.73d;
    }

    public abstract String getPlayerTitle();

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/musiccard/basedialog/BaseMusicCardExtensionDialogFragment";
    }

    public String getSceneSimpleName() {
        return "BaseMusicCardExtensionDialogFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    public HashMap<String, String> getToLunaEventParams() {
        return null;
    }

    public List<String> getTrackIdList() {
        return null;
    }

    public abstract void initViewModel();

    public int layoutId() {
        return R.layout.__res_0x7f0d2434;
    }

    @Override // X.InterfaceC2195491ApU
    public void onCompletion() {
    }

    public abstract /* synthetic */ void onDiversion(boolean z);

    @Override // X.InterfaceC2195491ApU
    public void onPlaybackState(PlaybackStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC2195491ApU
    public void onPlaybackTimeChanged(long j, long j2) {
    }

    @Override // X.InterfaceC2195491ApU
    public void onPlaybackTimeChangedFast(long j) {
    }

    public void onStartDownload(boolean z) {
    }

    public final C2196161AqZ getAdapter() {
        return this.adapter;
    }

    public final LunaComplianceView getComplianceView() {
        return this.complianceView;
    }

    public final View getContainer() {
        return this.container;
    }

    public final LinearLayout getDiversionArea() {
        return this.diversionArea;
    }

    public final View getDiversionAreaPlaceholder() {
        return this.diversionAreaPlaceholder;
    }

    public final boolean getEnableListScroll() {
        return this.enableListScroll;
    }

    public final MDErrorView getErrorView() {
        return this.errorView;
    }

    public final MusicCardExtensionDialogContext getPageContext() {
        return this.pageContext;
    }

    public final IMusicListPlayerController getPlayerController() {
        return this.playerController;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public ShowFeedDiversionBottomBarScene getShowFeedDiversionBottomBarScene() {
        return this.showFeedDiversionBottomBarScene;
    }

    public final AbstractC2194971Aoe getViewModel() {
        return this.viewModel;
    }

    private final C2196591ArG getGuideExecutor() {
        return (C2196591ArG) this.guideExecutor$delegate.getValue();
    }

    private final void resetControllers() {
        IMusicListPlayerController iMusicListPlayerController = this.playerController;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.stop();
            iMusicListPlayerController.detach();
        }
        this.playerController = null;
    }

    @Override // X.C05C6
    public void onClickOnlyBeSeenSong() {
        Context context = getContext();
        if (context != null) {
            DuxToast.showText(context, R.string.__res_0x7f116304);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        resetControllers();
        logDirectToLunaClick$default(this, DirectToLunaClickArea.CANCEL, null, 2, null);
    }

    public C12Y1 getGuideUseLunaDialogDownLoadButtonConfig() {
        return new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f115fae), C1900440zRf.LJFF(R.string.__res_0x7f115fae), 12);
    }

    private final void updateContainerHeight() {
        View view = this.container;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) (UIUtils.getScreenHeight(getContext()) * getPageHeightRatio());
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public C2196161AqZ createAdapter() {
        C2196161AqZ c2196161AqZ = new C2196161AqZ(this);
        c2196161AqZ.o = new InterfaceC1512505pI() { // from class: X.1ArY
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                AbstractC2194971Aoe viewModel = this.a.getViewModel();
                if (viewModel != null) {
                    viewModel.loadMore();
                }
            }
        };
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060192);
        c2196161AqZ.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c2196161AqZ.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(c2196161AqZ);
        }
        return c2196161AqZ;
    }

    public void initPlayController() {
        String str;
        MusicPlayerServiceController musicPlayerServiceControllerLIZJ = MusicServicePlayerControllerProvider.LIZLLL().LIZJ(true, false);
        C1337660knx c1337660knx = new C1337660knx(12, getEventParams().LIZ);
        c1337660knx.LIZJ = c1337660knx.LIZIZ;
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.pageContext;
        if (musicCardExtensionDialogContext == null || (str = musicCardExtensionDialogContext.b) == null) {
            str = "";
        }
        c1337660knx.LIZLLL = str;
        IMusicListPlayerController.DefaultImpls.attach$default(musicPlayerServiceControllerLIZJ, c1337660knx, null, 2, null);
        musicPlayerServiceControllerLIZJ.LJIJJ(this);
        musicPlayerServiceControllerLIZJ.c = this;
        this.playerController = musicPlayerServiceControllerLIZJ;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Function0<Unit> onDestroyAction;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIZILJ(getBackgroundListener());
        Dialog dialog = getDialog();
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        LunaDownloadButton lunaDownloadButton = this.downloadButton;
        if (lunaDownloadButton != null && (onDestroyAction = lunaDownloadButton.getOnDestroyAction()) != null) {
            onDestroyAction.invoke();
        }
        super.onDestroy();
    }

    @Override // X.C05C6
    public void onPlayAllClick() {
        String nameSpace;
        IMusicListPlayerController iMusicListPlayerController = this.playerController;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.LJIJJLI();
        }
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IMusicListPlayerController iMusicListPlayerController2 = this.playerController;
        if (iMusicListPlayerController2 != null) {
            nameSpace = iMusicListPlayerController2.getNameSpace();
        } else {
            nameSpace = null;
        }
        iDspHelperLJIIJ.openDspPlayPage(contextRequireContext, nameSpace, null, this, buildDspParams(null), true);
        logDirectToLunaClick$default(this, DirectToLunaClickArea.PLAY_ALL_SONGS, null, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initData() {
        String str;
        String str2;
        String str3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.pageContext = (MusicCardExtensionDialogContext) arguments.getParcelable("page_context");
        }
        String str4 = getEventParams().LIZ;
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.pageContext;
        String str5 = null;
        if (musicCardExtensionDialogContext != null) {
            str5 = musicCardExtensionDialogContext.b;
            str = musicCardExtensionDialogContext.d;
            str2 = musicCardExtensionDialogContext.e;
            str3 = musicCardExtensionDialogContext.c;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        C2196321Aqp c2196321Aqp = new C2196321Aqp(str5, null, str4, null, null, str3, str, str2, null, null, null, null, 7962);
        GuideUseLunaDialogScene.Companion.getClass();
        this.logDownloadParams = new C2196311Aqo(c2196321Aqp, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, GuideUseLunaDialogScene.MUSIC_CARD_PLAYLIST, 0 == true ? 1 : 0, 1790);
    }

    public void observeLiveData() {
        AbstractC2194971Aoe abstractC2194971Aoe = this.viewModel;
        if (abstractC2194971Aoe != null) {
            abstractC2194971Aoe.g.observe(this, new C510310Jt4(new ALambdaS930S0100000_46(this, 671)));
            abstractC2194971Aoe.e.observe(this, new C510310Jt4(new ALambdaS930S0100000_46(this, 672)));
            abstractC2194971Aoe.i.observe(this, new C510310Jt4(new ALambdaS930S0100000_46(this, 673)));
            abstractC2194971Aoe.l.observe(this, new C510310Jt4(new ALambdaS930S0100000_46(this, 674)));
            abstractC2194971Aoe.n.observe(this, new C510310Jt4(new ALambdaS930S0100000_46(this, 675)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015 A[PHI: r8
      0x0015: PHI (r8v6 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:7:0x000f, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[PHI: r7 r8
      0x0018: PHI (r7v0 java.lang.String) = (r7v5 java.lang.String), (r7v6 java.lang.String) binds: [B:11:0x0016, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]
      0x0018: PHI (r8v1 java.lang.String) = (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:11:0x0016, B:9:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c A[PHI: r7 r8
      0x001c: PHI (r7v4 java.lang.String) = (r7v0 java.lang.String), (r7v5 java.lang.String) binds: [B:13:0x001a, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:13:0x001a, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001f A[PHI: r5 r7 r8
      0x001f: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x001a, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:13:0x001a, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:13:0x001a, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0 A[PHI: r5 r6 r7 r8
      0x00a0: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:20:0x0026, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r6v1 java.lang.String) = (r6v3 java.lang.String), (r6v0 java.lang.String) binds: [B:20:0x0026, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r7v1 java.lang.String) = (r7v3 java.lang.String), (r7v4 java.lang.String) binds: [B:20:0x0026, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r8v2 java.lang.String) = (r8v4 java.lang.String), (r8v5 java.lang.String) binds: [B:20:0x0026, B:15:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011 A[PHI: r8
      0x0011: PHI (r8v7 java.lang.String) = (r8v0 java.lang.String), (r8v8 java.lang.String) binds: [B:7:0x000f, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logDirectToLunaShow() {
        /*
            r17 = this;
            r3 = r17
            X.1Aqo r9 = r3.logDownloadParams
            com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext r1 = r3.pageContext
            java.lang.String r6 = ""
            if (r1 == 0) goto Le
            java.lang.String r8 = r1.b
            if (r8 != 0) goto L11
        Le:
            r8 = r6
            if (r1 == 0) goto L15
        L11:
            java.lang.String r7 = r1.d
            if (r7 != 0) goto L18
        L15:
            r7 = r6
            if (r1 == 0) goto L1c
        L18:
            java.lang.String r5 = r1.e
            if (r5 != 0) goto L1f
        L1c:
            r5 = r6
            if (r1 == 0) goto La0
        L1f:
            java.lang.String r0 = r1.a
            if (r0 == 0) goto L24
            r6 = r0
        L24:
            java.lang.Long r0 = r1.j
            if (r0 == 0) goto La0
            long r1 = r0.longValue()
            int r0 = (int) r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L31:
            java.util.HashMap r2 = r3.getToLunaEventParams()
            java.lang.String r1 = "page"
            java.lang.String r10 = "direct_to_luna_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r9 == 0) goto L46
            java.util.HashMap r0 = X.C2196301Aqn.LIZIZ(r9)
            r3.appendParam(r0)
        L46:
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r8)
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r7)
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r5)
            r3.appendParam(r1, r6)
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r0)
            if (r0 == 0) goto L9d
            java.lang.String r1 = "1"
        L61:
            java.lang.String r0 = "is_install_luna"
            r3.appendParam(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZIZ(r3)
            if (r4 == 0) goto L77
            int r1 = r4.intValue()
            java.lang.String r0 = "added_song_cnt"
            r3.appendParam(r0, r1)
        L77:
            if (r2 == 0) goto La2
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L81:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendParam(r1, r0)
            goto L81
        L9d:
            java.lang.String r1 = "0"
            goto L61
        La0:
            r4 = 0
            goto L31
        La2:
            java.util.Map r11 = r3.builder()
            java.lang.String r12 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r13 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r14 = "logMusicCardPlaylistDialogShow"
            java.lang.String r15 = "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/HashMap;)V"
            java.lang.String r16 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r10, r11, r12, r13, r14, r15, r16)
            com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZ
            r0.LJJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment.logDirectToLunaShow():void");
    }

    private final void setupDownloadViews() {
        LunaComplianceView lunaComplianceView;
        LunaDownloadButton lunaDownloadButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C12Y1 guideUseLunaDialogDownLoadButtonConfig = getGuideUseLunaDialogDownLoadButtonConfig();
        LunaDownloadButton lunaDownloadButton2 = this.downloadButton;
        if (lunaDownloadButton2 != null) {
            lunaDownloadButton2.LJII(ILunaDownloadButton.GuideSceneStyle.DIALOG_V2, guideUseLunaDialogDownLoadButtonConfig, null, Boolean.TRUE);
        }
        LunaDownloadButton lunaDownloadButton3 = this.downloadButton;
        LunaDownloadButton lunaDownloadButton4 = null;
        if (lunaDownloadButton3 != null) {
            lunaDownloadButton3.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
        }
        LunaDownloadButton lunaDownloadButton5 = this.downloadButton;
        if (lunaDownloadButton5 != null) {
            lunaDownloadButton5.setGuideZlinkParams(C12XE.LIZLLL(getDiversionScene()));
        }
        ProgressLayout progressLayout = this.progressLayout;
        if (progressLayout != null) {
            progressLayout.setupGuideSceneStyle(ILunaDownloadButton.GuideSceneStyle.DIALOG_V2);
        }
        LunaDownloadButton lunaDownloadButton6 = this.downloadButton;
        if (lunaDownloadButton6 != null) {
            lunaDownloadButton6.setLunaGuideAction(new ALambdaS877S0100000_46(this, 924));
        }
        if (GuideUseLunaUtils.LJIL(false)) {
            ProgressLayout progressLayout2 = this.progressLayout;
            if (progressLayout2 != null) {
                progressLayout2.setShowProgressInBg(false);
            }
            LunaComplianceView lunaComplianceView2 = this.complianceView;
            if (lunaComplianceView2 != null) {
                lunaComplianceView2.setVisibility(8);
                return;
            }
            return;
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dp__res_0x7f0a1c61)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        LunaDownloadButton lunaDownloadButton7 = this.downloadButton;
        if (lunaDownloadButton7 instanceof View) {
            lunaDownloadButton4 = lunaDownloadButton7;
        }
        C564520LyJ.LIZ(lunaDownloadButton4);
        ProgressLayout progressLayout3 = this.progressLayout;
        if (progressLayout3 != null) {
            progressLayout3.setLifecycleOwner(this);
        }
        LunaDownloadButton lunaDownloadButton8 = this.downloadButton;
        if (lunaDownloadButton8 != null) {
            lunaDownloadButton8.setLifecycleOwner(this);
        }
        LunaComplianceView lunaComplianceView3 = this.complianceView;
        if (lunaComplianceView3 != null) {
            lunaComplianceView3.setLifecycleOwner(this);
        }
        C2196311Aqo c2196311Aqo = this.logDownloadParams;
        if (c2196311Aqo != null && (lunaDownloadButton = this.downloadButton) != null) {
            lunaDownloadButton.setLogParams(c2196311Aqo);
        }
        LunaDownloadButton lunaDownloadButton9 = this.downloadButton;
        if (lunaDownloadButton9 != null) {
            lunaDownloadButton9.setLunaGuideExecutor(getGuideExecutor());
        }
        ProgressLayout progressLayout4 = this.progressLayout;
        if (progressLayout4 != null) {
            progressLayout4.LIZLLL();
        }
        ProgressLayout progressLayout5 = this.progressLayout;
        if (progressLayout5 != null) {
            progressLayout5.LJFF(this.downloadButton);
        }
        LunaDownloadButton lunaDownloadButton10 = this.downloadButton;
        if (lunaDownloadButton10 != null && (lunaComplianceView = this.complianceView) != null) {
            lunaComplianceView.LIZIZ(lunaDownloadButton10, C2199171AvQ.LIZ(getDiversionScene()), AFLambdaS405S0000000_46.get$arr$(119));
        }
    }

    public final void setAdapter(C2196161AqZ c2196161AqZ) {
        this.adapter = c2196161AqZ;
    }

    public final void setComplianceView(LunaComplianceView lunaComplianceView) {
        this.complianceView = lunaComplianceView;
    }

    public final void setContainer(View view) {
        this.container = view;
    }

    public final void setDiversionArea(LinearLayout linearLayout) {
        this.diversionArea = linearLayout;
    }

    public final void setDiversionAreaPlaceholder(View view) {
        this.diversionAreaPlaceholder = view;
    }

    public final void setEnableListScroll(boolean z) {
        this.enableListScroll = z;
    }

    public final void setErrorView(MDErrorView mDErrorView) {
        this.errorView = mDErrorView;
    }

    public final void setPlayerController(IMusicListPlayerController iMusicListPlayerController) {
        this.playerController = iMusicListPlayerController;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setViewModel(AbstractC2194971Aoe abstractC2194971Aoe) {
        this.viewModel = abstractC2194971Aoe;
    }

    public void onArtistClick(List<NetArtistLink> artistList) {
        Intrinsics.checkNotNullParameter(artistList, "artistList");
    }

    public final void fillCoverLunaAnchorScene(Track track) {
        Intrinsics.checkNotNullParameter(track, "<this>");
        track.setShowCoverLunaAnchorScene("music_card");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        updateContainerHeight();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        IMusicListPlayerController iMusicListPlayerController = this.playerController;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.detach();
        }
        super.onDismiss(dialog);
    }

    public final void handleLoadMoreStateChange(int i) {
        if (i != -1) {
            if (i != 1) {
                C2196161AqZ c2196161AqZ = this.adapter;
                if (c2196161AqZ != null) {
                    c2196161AqZ.resetLoadMoreState();
                    return;
                }
                return;
            }
            C2196161AqZ c2196161AqZ2 = this.adapter;
            if (c2196161AqZ2 == null) {
                return;
            }
            c2196161AqZ2.showLoadMoreLoading();
            return;
        }
        C2196161AqZ c2196161AqZ3 = this.adapter;
        if (c2196161AqZ3 == null) {
            return;
        }
        c2196161AqZ3.LLLLLLLZIL(this.recyclerView, true);
    }

    private final void openDspPlayPage(String str) {
        String nameSpace;
        IMusicListPlayerController iMusicListPlayerController = this.playerController;
        if (iMusicListPlayerController != null) {
            iMusicListPlayerController.LJIIJJI(str);
        }
        IDspHelper iDspHelperLJIIJ = DspHelper.LJIIJ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        IMusicListPlayerController iMusicListPlayerController2 = this.playerController;
        if (iMusicListPlayerController2 != null) {
            nameSpace = iMusicListPlayerController2.getNameSpace();
        } else {
            nameSpace = null;
        }
        iDspHelperLJIIJ.openDspPlayPage(contextRequireContext, nameSpace, null, this, buildDspParams(str), true);
    }

    public void handleLoadMoreStateChange(boolean z) {
        if (!z) {
            AbstractC2194971Aoe abstractC2194971Aoe = this.viewModel;
            if (abstractC2194971Aoe != null && abstractC2194971Aoe.Yk1()) {
                C2196161AqZ c2196161AqZ = this.adapter;
                if (c2196161AqZ != null) {
                    c2196161AqZ.LLLLLJIL(R.string.__res_0x7f11226e);
                    c2196161AqZ.LLLLLLLLLL();
                    return;
                }
                return;
            }
            C2196161AqZ c2196161AqZ2 = this.adapter;
            if (c2196161AqZ2 == null) {
                return;
            }
            c2196161AqZ2.setShowFooter(false);
        }
    }

    public final void handleLoadingStateChange(boolean z) {
        if (z) {
            MusicLoadingDialog musicLoadingDialog = this.loadingDialog;
            if (musicLoadingDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(musicLoadingDialog);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            LinearLayout linearLayout = this.diversionArea;
            if (linearLayout != null) {
                linearLayout.setVisibility(4);
            }
            View view = this.diversionAreaPlaceholder;
            if (view != null) {
                view.setVisibility(4);
                return;
            }
            return;
        }
        MusicLoadingDialog musicLoadingDialog2 = this.loadingDialog;
        if (musicLoadingDialog2 == null) {
            return;
        }
        musicLoadingDialog2.dismiss();
    }

    public final void handleRetryStateChange(boolean z) {
        if (z) {
            MDErrorView mDErrorView = this.errorView;
            if (mDErrorView != null) {
                mDErrorView.setVisibility(0);
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView != null) {
                recyclerView.setVisibility(4);
            }
            LinearLayout linearLayout = this.diversionArea;
            if (linearLayout != null) {
                linearLayout.setVisibility(4);
            }
            View view = this.diversionAreaPlaceholder;
            if (view != null) {
                view.setVisibility(4);
                return;
            }
            return;
        }
        MDErrorView mDErrorView2 = this.errorView;
        if (mDErrorView2 == null) {
            return;
        }
        mDErrorView2.setVisibility(8);
    }

    @Override // X.InterfaceC2188361Adz
    public void loadMore(Object... args) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(args, "args");
        AbstractC2194971Aoe abstractC2194971Aoe = this.viewModel;
        if (abstractC2194971Aoe != null && (mutableLiveData = abstractC2194971Aoe.l) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
            IMusicListPlayerController iMusicListPlayerController = this.playerController;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.LJFF(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        AbstractC2194971Aoe abstractC2194971Aoe2 = this.viewModel;
        if (abstractC2194971Aoe2 != null) {
            abstractC2194971Aoe2.loadMore();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initData();
        initPlayController();
        try {
            initViewModel();
            AbstractC2194971Aoe abstractC2194971Aoe = this.viewModel;
            if (abstractC2194971Aoe != null) {
                abstractC2194971Aoe.d = this.pageContext;
                abstractC2194971Aoe.refresh();
            }
            logDirectToLunaShow();
            Lazy<VipRefresher> lazy = VipRefresher.f;
            C2191661AjJ.LIZ().LJIIIZ();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mus4.bas168.bas169", "oc", "java/lang/IllegalStateException", ProfileManager.VERSION);
            dismiss();
        }
    }

    @Override // X.InterfaceC2195491ApU
    public void onCurrentPlayItemChanged(String id) {
        AbstractC2194971Aoe abstractC2194971Aoe;
        MutableLiveData mutableLiveData;
        AbstractC2194971Aoe abstractC2194971Aoe2;
        Intrinsics.checkNotNullParameter(id, "id");
        C2196161AqZ c2196161AqZ = this.adapter;
        if (c2196161AqZ != null) {
            Integer numValueOf = Integer.valueOf(c2196161AqZ.LLLLZIL(id));
            if (numValueOf.intValue() >= 0) {
                if (c2196161AqZ.getItemCount() - numValueOf.intValue() < 3 && (abstractC2194971Aoe = this.viewModel) != null && (mutableLiveData = abstractC2194971Aoe.l) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) && (abstractC2194971Aoe2 = this.viewModel) != null) {
                    abstractC2194971Aoe2.loadMore();
                }
            }
        }
    }

    public final void showGradientMaskView(int[] colors) {
        AbstractC2194971Aoe abstractC2194971Aoe;
        Intrinsics.checkNotNullParameter(colors, "colors");
        DuxImageView duxImageView = this.gradientMask;
        if (duxImageView != null && (abstractC2194971Aoe = this.viewModel) != null) {
            Context context = duxImageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Disposable disposableSubscribe = C846950X4g.LIZ(C1098904Bk.LIZIZ(20), ScreenUtils.getScreenWidth(context), C1900440zRf.LIZLLL(R.dimen.__res_0x7f070873), 50, context, colors).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(abstractC2194971Aoe, 676), 109), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(abstractC2194971Aoe, 677), 109));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, abstractC2194971Aoe);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DspParam buildDspParams(String str) {
        String str2;
        String str3;
        MobParam mobParam = new MobParam();
        mobParam.buildPageName(getEventParams().LIZ);
        String str4 = "homepage_hot";
        mobParam.buildEnterFrom("homepage_hot");
        mobParam.buildQueueName("homepage_hot");
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.pageContext;
        if (musicCardExtensionDialogContext != null && (str3 = musicCardExtensionDialogContext.b) != null) {
            str4 = str3;
        }
        EnterMiniMethod enterMiniMethod = getEventParams().LIZIZ;
        MusicCardExtensionDialogContext musicCardExtensionDialogContext2 = this.pageContext;
        if (musicCardExtensionDialogContext2 != null) {
            str2 = musicCardExtensionDialogContext2.d;
        } else {
            str2 = null;
        }
        mobParam.buildMiniLunaEnterData(new MiniLunaEnterData(str4, enterMiniMethod, str, str2));
        PageParam pageParam = new PageParam();
        pageParam.buildPageTitle(getPlayerTitle());
        pageParam.buildEnablePreload(false);
        pageParam.buildReleaseWhenExit(false);
        pageParam.buildStopWhenExit(true);
        pageParam.buildPlayWhenEnter(true);
        DiversionEntranceParam diversionEntranceParam = new DiversionEntranceParam(null, getTrackIdList(), getShowFeedDiversionBottomBarScene(), 0 == true ? 1 : 0, false, AnonymousClass0206.LIZ(getEventParams().LIZIZ), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 3957);
        DspParam.CREATOR.getClass();
        C2193291Alw c2193291Alw = new C2193291Alw();
        c2193291Alw.LIZ(mobParam);
        c2193291Alw.LIZIZ(pageParam);
        c2193291Alw.LIZJ = diversionEntranceParam;
        c2193291Alw.LJFF = new AggregatedParams(null, null, true, true);
        return new DspParam(c2193291Alw);
    }

    public void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.container = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cp8);
        this.gradientMask = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7__res_0x7f0a452e);
        updateContainerHeight();
        Context context = getContext();
        if (context != null) {
            this.loadingDialog = new MusicLoadingDialog(context, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        }
        MDErrorView mDErrorView = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qmr);
        this.errorView = mDErrorView;
        if (mDErrorView != null) {
            mDErrorView.LIZIZ();
        }
        MDErrorView mDErrorView2 = this.errorView;
        if (mDErrorView2 != null) {
            mDErrorView2.setRetryClickListener(new DebounceOnClickListener() { // from class: X.1ArR
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    AbstractC2194971Aoe viewModel = this.a.getViewModel();
                    if (viewModel != null) {
                        viewModel.refresh();
                    }
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo9);
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            final FragmentActivity activity = getActivity();
            recyclerView.setLayoutManager(new LinearLayoutManager(activity) { // from class: com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment$initView$3$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return this.a.getEnableListScroll();
                }
            });
        }
        this.adapter = createAdapter();
        this.diversionArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_6_res_0x7f0a2c8c);
        this.diversionAreaPlaceholder = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_7_res_0x7f0a2c8d);
        this.progressLayout = (ProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i15);
        this.downloadButton = (LunaDownloadButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl2);
        this.complianceView = (LunaComplianceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evs);
        setupDownloadViews();
    }

    @Override // X.C05C6
    public Pair<DmtStatusView, TextView> getStatusViewForFooter(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        observeLiveData();
    }

    @Override // X.C05C6
    public void onMusicClick(String id, Integer num) {
        Intrinsics.checkNotNullParameter(id, "id");
        MusicCardExtensionDialogContext musicCardExtensionDialogContext = this.pageContext;
        if (musicCardExtensionDialogContext != null && !musicCardExtensionDialogContext.l) {
            return;
        }
        openDspPlayPage(id);
        logDirectToLunaClick(DirectToLunaClickArea.PLAY_SINGLE_SONG, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r9
      0x001c: PHI (r9v6 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String) binds: [B:7:0x0016, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f A[PHI: r8 r9
      0x001f: PHI (r8v0 java.lang.String) = (r8v5 java.lang.String), (r8v6 java.lang.String) binds: [B:11:0x001d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x001f: PHI (r9v1 java.lang.String) = (r9v6 java.lang.String), (r9v7 java.lang.String) binds: [B:11:0x001d, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r8 r9
      0x0023: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:13:0x0021, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r9v5 java.lang.String) = (r9v1 java.lang.String), (r9v6 java.lang.String) binds: [B:13:0x0021, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[PHI: r5 r8 r9
      0x0026: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x0021, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r8v3 java.lang.String) = (r8v0 java.lang.String), (r8v4 java.lang.String) binds: [B:13:0x0021, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:13:0x0021, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be A[PHI: r5 r7 r8 r9
      0x00be: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:20:0x002d, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r7v1 java.lang.String) = (r7v3 java.lang.String), (r7v0 java.lang.String) binds: [B:20:0x002d, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r8v1 java.lang.String) = (r8v3 java.lang.String), (r8v4 java.lang.String) binds: [B:20:0x002d, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x00be: PHI (r9v2 java.lang.String) = (r9v4 java.lang.String), (r9v5 java.lang.String) binds: [B:20:0x002d, B:15:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018 A[PHI: r9
      0x0018: PHI (r9v7 java.lang.String) = (r9v0 java.lang.String), (r9v8 java.lang.String) binds: [B:7:0x0016, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logDirectToLunaClick(com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea r19, java.lang.Integer r20) {
        /*
            r18 = this;
            java.lang.String r0 = "clickArea"
            r6 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = r18
            X.1Aqo r10 = r3.logDownloadParams
            com.ss.android.ugc.aweme.dsp.luna.MusicCardExtensionDialogContext r1 = r3.pageContext
            java.lang.String r7 = ""
            if (r1 == 0) goto L15
            java.lang.String r9 = r1.b
            if (r9 != 0) goto L18
        L15:
            r9 = r7
            if (r1 == 0) goto L1c
        L18:
            java.lang.String r8 = r1.d
            if (r8 != 0) goto L1f
        L1c:
            r8 = r7
            if (r1 == 0) goto L23
        L1f:
            java.lang.String r5 = r1.e
            if (r5 != 0) goto L26
        L23:
            r5 = r7
            if (r1 == 0) goto Lbe
        L26:
            java.lang.String r0 = r1.a
            if (r0 == 0) goto L2b
            r7 = r0
        L2b:
            java.lang.Long r0 = r1.j
            if (r0 == 0) goto Lbe
            long r1 = r0.longValue()
            int r0 = (int) r1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L38:
            java.util.HashMap r2 = r3.getToLunaEventParams()
            java.lang.String r1 = "page"
            java.lang.String r11 = "direct_to_luna_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            if (r10 == 0) goto L4d
            java.util.HashMap r0 = X.C2196301Aqn.LIZIZ(r10)
            r3.appendParam(r0)
        L4d:
            java.lang.String r0 = "enter_from"
            r3.appendParam(r0, r9)
            java.lang.String r0 = "group_id"
            r3.appendParam(r0, r8)
            java.lang.String r0 = "author_id"
            r3.appendParam(r0, r5)
            r3.appendParam(r1, r7)
            java.lang.String r1 = "click_area"
            java.lang.String r0 = r6.getValue()
            r3.appendParam(r1, r0)
            r0 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r0)
            if (r0 == 0) goto Lbb
            java.lang.String r1 = "1"
        L71:
            java.lang.String r0 = "is_install_luna"
            r3.appendParam(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LIZIZ(r3)
            if (r20 == 0) goto L8a
            r20.intValue()
            java.lang.String r1 = "rank"
            int r0 = r20.intValue()
            r3.appendParam(r1, r0)
        L8a:
            if (r4 == 0) goto L95
            int r1 = r4.intValue()
            java.lang.String r0 = "added_song_cnt"
            r3.appendParam(r0, r1)
        L95:
            if (r2 == 0) goto Lc1
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L9f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc1
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendParam(r1, r0)
            goto L9f
        Lbb:
            java.lang.String r1 = "0"
            goto L71
        Lbe:
            r4 = 0
            goto L38
        Lc1:
            java.util.Map r12 = r3.builder()
            java.lang.String r13 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r14 = "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil"
            java.lang.String r15 = "logMusicCardPlaylistDialogClick"
            java.lang.String r16 = "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaClickArea;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;)V"
            java.lang.String r17 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r11, r12, r13, r14, r15, r16, r17)
            com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LIZ
            r0.LJJ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.musiccard.basedialog.BaseMusicCardExtensionDialogFragment.logDirectToLunaClick(com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea, java.lang.Integer):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }

    public static /* synthetic */ void logDirectToLunaClick$default(BaseMusicCardExtensionDialogFragment baseMusicCardExtensionDialogFragment, DirectToLunaClickArea directToLunaClickArea, Integer num, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                num = null;
            }
            baseMusicCardExtensionDialogFragment.logDirectToLunaClick(directToLunaClickArea, num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logDirectToLunaClick");
    }
}
