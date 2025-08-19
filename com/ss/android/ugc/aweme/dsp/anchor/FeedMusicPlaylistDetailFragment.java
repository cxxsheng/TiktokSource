package com.ss.android.ugc.aweme.dsp.anchor;

import X.AbstractC2194381Anh;
import X.C1098904Bk;
import X.C12OC;
import X.C12XE;
import X.C12Y1;
import X.C12YJ;
import X.C14R6;
import X.C1690690tzM;
import X.C18RH;
import X.C1900440zRf;
import X.C19883912kE;
import X.C21292918Ei;
import X.C2187991AdO;
import X.C2188001AdP;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2191631AjG;
import X.C2191701AjN;
import X.C2191821AjZ;
import X.C2192701Akz;
import X.C2192711Al0;
import X.C2192761Al5;
import X.C2192811AlA;
import X.C2192871AlG;
import X.C2193201Aln;
import X.C2193221Alp;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2199171AvQ;
import X.C2278508pY;
import X.C508970Jqu;
import X.C564520LyJ;
import X.C835840Wjr;
import X.C840570WrU;
import X.InterfaceC1512505pI;
import X.InterfaceC2191751AjS;
import X.InterfaceC2192861AlF;
import X.InterfaceC2192951AlO;
import X.InterfaceC2195061Aon;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import X.InterfaceC840590WrW;
import Y.AActionS604S0100000_46;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS131S0100000_44;
import Y.AConsumerS133S0100000_46;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailAdapter;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragmentViewModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspDataLoader;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playpage.widget.MDErrorView;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.external.FeedAnchorPlaylistVideoCreatePageReportData;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.music.model.LunaUserInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.IMusicQueueListener;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.ui.DspLargeFontUtils;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS12S0120000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS75S0110000_4;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public class FeedMusicPlaylistDetailFragment extends BottomSheetDialogFragment implements InterfaceC2191751AjS, InterfaceC2199991Awk, IMusicQueueListener, InterfaceC2199061AvF, SceneInterface {
    public static final C2191631AjG Companion = new C2191631AjG();
    public static final int OFFSET_CREATE_PLAYLIST_GUIDE_POP = C1098904Bk.LIZIZ(-7);
    public static ClickArea lastGuideClickArea;
    public static String lastMappingSongId;
    public static String lastMusicId;
    public ImageView gotoLunaIcon;
    public ConstraintLayout guideButtonArea;
    public boolean hasLoggedPlaylistVideoButtonShow;
    public ClickArea lastClickArea;
    public ClickArea lastCloseClickArea;
    public C2196311Aqo logDownloadParams;
    public LottieComposition lottieComposition;
    public FeedMusicPlaylistDetailAdapter mAdapter;
    public View mCloseButton;
    public C12YJ mComplianceView;
    public ConstraintLayout mContainer;
    public ILunaDownloadButton mDownloadButton;
    public MDErrorView mErrorView;
    public LinearLayout mGotoLunaButton;
    public AppCompatTextView mGotoLunaText;
    public boolean mIsLogMusicPlaylistButtonShow;
    public MusicLoadingDialog mLoadingDialog;
    public View mMoreBtn;
    public LinearLayout mPlaylistBottomArea;
    public RecyclerView mPlaylistDetail;
    public InterfaceC2192861AlF mProgressLayout;
    public C2192871AlG mRecyclerViewVisibilityLogHelper;
    public View mRootView;
    public DiversionDialogTechData mTechData;
    public FeedMusicPlaylistDetailFragmentViewModel mViewModel;
    public int showContributePromotion;
    public DuxTextView tvPlaylistVideoBadge;
    public DuxTextView tvUploadVideoBtn;
    public C21292918Ei uploadVideoVM;
    public AbstractC2194381Anh mPlayerController = new AbstractC2194381Anh() { // from class: X.1Al8
        @Override // X.AbstractC2194381Anh
        public final void LJIJI() {
            super.LJIJI();
            IMusicPlayerServiceProvider iMusicPlayerServiceProvider = (IMusicPlayerServiceProvider) C2199881AwZ.LIZ(Reflection.getOrCreateKotlinClass(IMusicPlayerServiceProvider.class));
            if (iMusicPlayerServiceProvider == null) {
                return;
            }
            ServiceCenter.LIZ.LIZIZ(this.a, InterfaceC2191971Ajo.class, iMusicPlayerServiceProvider.LJII());
        }
    };
    public final Lazy mGuideExecutor$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 344));
    public final Lazy backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 342));
    public boolean mIsBgFeedPlayingWhenCreated = true;
    public String mPlaylistId = "";
    public String mPage = "";
    public String mEnterFrom = "";
    public String mPreviousPage = "";
    public String mQueueName = "";
    public String mEnterMethod = "";
    public String mGroupId = "";
    public String mAuthorId = "";
    public String mMusicId = "";
    public String isFromShootGuide = "0";
    public String mShowSource = "";
    public String mIsMusicTarget = "0";
    public final C2191701AjN mFeedPlaylistAnchorReportData = new C2191701AjN();
    public boolean isFirstScreen = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/anchor/FeedMusicPlaylistDetailFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FeedMusicPlaylistDetailFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f1204bf;
    }

    @Override // X.InterfaceC2191751AjS
    public boolean isCreatePlaylistEntranceShow(boolean z) {
        return z;
    }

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

    @Override // X.InterfaceC2199991Awk
    public boolean seek() {
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ClickArea {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ClickArea[] $VALUES;
        public static final ClickArea BLANK;
        public static final ClickArea CLOSE;
        public static final ClickArea DOWNLOAD;
        public static final ClickArea FAVOURITE;
        public static final ClickArea GUIDE_LUNA;
        public static final ClickArea INSTALL;
        public static final ClickArea SONG;
        public static final ClickArea TOAST;
        public final String clickType;

        public static EnumEntries<ClickArea> getEntries() {
            return $ENTRIES;
        }

        public final String getClickType() {
            return this.clickType;
        }

        public static ClickArea[] values() {
            return (ClickArea[]) $VALUES.clone();
        }

        static {
            ClickArea clickArea = new ClickArea("CLOSE", 0, "close_button");
            CLOSE = clickArea;
            ClickArea clickArea2 = new ClickArea("BLANK", 1, "blank");
            BLANK = clickArea2;
            ClickArea clickArea3 = new ClickArea("DOWNLOAD", 2, "playlist_guide");
            DOWNLOAD = clickArea3;
            ClickArea clickArea4 = new ClickArea("FAVOURITE", 3, "playlist_collect");
            FAVOURITE = clickArea4;
            ClickArea clickArea5 = new ClickArea("GUIDE_LUNA", 4, "playlist_guide");
            GUIDE_LUNA = clickArea5;
            ClickArea clickArea6 = new ClickArea("SONG", 5, "playlist_song");
            SONG = clickArea6;
            ClickArea clickArea7 = new ClickArea("INSTALL", 6, "install");
            INSTALL = clickArea7;
            ClickArea clickArea8 = new ClickArea("TOAST", 7, "playlist_guide");
            TOAST = clickArea8;
            ClickArea[] clickAreaArr = {clickArea, clickArea2, clickArea3, clickArea4, clickArea5, clickArea6, clickArea7, clickArea8};
            $VALUES = clickAreaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(clickAreaArr);
        }

        public static ClickArea valueOf(String str) {
            return (ClickArea) Enum.valueOf(ClickArea.class, str);
        }

        public ClickArea(String str, int i, String str2) {
            this.clickType = str2;
        }
    }

    public String getAuthorId() {
        return this.mAuthorId;
    }

    @Override // X.InterfaceC2191751AjS
    public String getAwemeMusicId() {
        return this.mMusicId;
    }

    @Override // X.InterfaceC2191751AjS
    public String getEnterFrom() {
        return this.mEnterFrom;
    }

    @Override // X.InterfaceC2191751AjS
    public String getEnterMethod() {
        return this.mEnterMethod;
    }

    @Override // X.InterfaceC2191751AjS
    public C2191701AjN getFeedPlaylistAnchorReportData() {
        return this.mFeedPlaylistAnchorReportData;
    }

    @Override // X.InterfaceC2191751AjS
    public String getGroupId() {
        return this.mGroupId;
    }

    @Override // X.InterfaceC2191751AjS
    public boolean getIsFirstScreen() {
        return this.isFirstScreen;
    }

    @Override // X.InterfaceC2191751AjS
    public String getIsShootGuide() {
        return this.isFromShootGuide;
    }

    public String getPreviousPage() {
        return this.mPreviousPage;
    }

    @Override // X.InterfaceC2191751AjS
    public String getShowSource() {
        return this.mShowSource;
    }

    private final boolean needShowBottomPlaylistVideoButtons() {
        if (this.showContributePromotion == 1) {
            return true;
        }
        return false;
    }

    private final void bindButtonData() {
        LinearLayout linearLayout = this.mGotoLunaButton;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 241));
        }
    }

    private final C2192701Akz getBackgroundListener() {
        return (C2192701Akz) this.backgroundListener$delegate.getValue();
    }

    private final String getLogValuePage() {
        if (needShowBottomPlaylistVideoButtons()) {
            return "playlist_author_anchor";
        }
        return "anchor_playlist";
    }

    private final C2192711Al0 getMGuideExecutor() {
        return (C2192711Al0) this.mGuideExecutor$delegate.getValue();
    }

    @Override // X.InterfaceC2191751AjS
    public int getPublishShootGuide() {
        int i = this.showContributePromotion;
        if (i != 1) {
            if (i != 2) {
                return 1;
            }
            return 2;
        }
        return 3;
    }

    public boolean isFeedVideoPlaying() {
        return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    }

    public void tryPauseFeedVideo() {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
    }

    public void tryResumeFeedVideo() {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
    }

    private final int getPageHeight() {
        return (int) (UIUtils.getScreenHeight(getContext()) * 0.73d);
    }

    private final void updateContainerHeight() {
        ConstraintLayout constraintLayout = this.mContainer;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = getPageHeight();
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams);
        }
    }

    public final void fetchComplianceInfo() {
        C12YJ c12yj;
        ILunaDownloadButton iLunaDownloadButton = this.mDownloadButton;
        if (iLunaDownloadButton != null && (c12yj = this.mComplianceView) != null) {
            c12yj.LIZIZ(iLunaDownloadButton, C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST), AFLambdaS405S0000000_46.get$arr$(119));
        }
    }

    @Override // X.InterfaceC2191751AjS
    public boolean getCollectState() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel != null && (mutableLiveData = feedMusicPlaylistDetailFragmentViewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC2191751AjS
    public void onCollectClick() {
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(getContext(), "video_anchor_music_playlist_detail_fragment", this.mEnterMethod, null, new AccountProxyService.OnLoginCallback() { // from class: X.1AlI
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.headerCollectButtonClick();
                }
            });
        } else {
            headerCollectButtonClick();
        }
    }

    private final void setupGoToLunaStyle() {
        if (needShowBottomPlaylistVideoButtons()) {
            LinearLayout linearLayout = this.mGotoLunaButton;
            if (linearLayout != null) {
                linearLayout.setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f0844fe, null));
            }
            AppCompatTextView appCompatTextView = this.mGotoLunaText;
            if (appCompatTextView != null) {
                appCompatTextView.setTextColor(C1900440zRf.LIZ(R.color.__res_0x7f0601ae, null));
            }
            ImageView imageView = this.gotoLunaIcon;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC2191751AjS
    public void onCreatePlaylistEntranceClick() {
        C2191701AjN c2191701AjN = this.mFeedPlaylistAnchorReportData;
        c2191701AjN.LJIIIZ = "shoot_guide";
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c2191701AjN.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_detail_to_shoot_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistDetailToShootClick", "(Lcom/ss/android/ugc/aweme/external/FeedPlaylistAnchorReportData;)V", "0");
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
        ILunaDownloadButton iLunaDownloadButton = this.mDownloadButton;
        if (iLunaDownloadButton != null && (onDestroyAction = iLunaDownloadButton.getOnDestroyAction()) != null) {
            onDestroyAction.invoke();
        }
        super.onDestroy();
    }

    public final void onOtherMoreBtnClick() {
        String title;
        SongListInfo songListInfo;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C840570WrU c840570WrU = C840570WrU.LIZ;
            WeakReference weakReference = new WeakReference(activity);
            FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
            if (feedMusicPlaylistDetailFragmentViewModel == null || (songListInfo = feedMusicPlaylistDetailFragmentViewModel.l) == null || (title = songListInfo.getTitle()) == null) {
                title = "";
            }
            InterfaceC840590WrW interfaceC840590WrW = new InterfaceC840590WrW() { // from class: X.1Aee
                @Override // X.InterfaceC840590WrW
                public final boolean LIZ(DuxSelectionPanelItemView view) {
                    String uid;
                    SongListOwnerInfo ownerInfo;
                    Intrinsics.checkNotNullParameter(view, "view");
                    final WeakReference weakReference2 = new WeakReference(this.LIZ.mViewModel);
                    if (Intrinsics.areEqual(view.getTextView().getText(), "举报歌单")) {
                        if (!AccountProxyService.userService().isLogin()) {
                            AccountProxyService.showLogin(this.LIZ.getActivity(), "personal_homepage_list", "personal_list", null, new AccountProxyService.OnLoginCallback() { // from class: X.1Aeh
                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                                }

                                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                public final void onResultOK() {
                                    FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = weakReference2.get();
                                    if (feedMusicPlaylistDetailFragmentViewModel2 != null) {
                                        feedMusicPlaylistDetailFragmentViewModel2.Zk1();
                                    }
                                }
                            });
                            return true;
                        }
                        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = (FeedMusicPlaylistDetailFragmentViewModel) weakReference2.get();
                        if (feedMusicPlaylistDetailFragmentViewModel2 != null) {
                            WeakReference weakReference3 = new WeakReference(this.LIZ.getActivity());
                            C840570WrU c840570WrU2 = C840570WrU.LIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("pipeline_id", "108");
                            linkedHashMap.put("object_id", feedMusicPlaylistDetailFragmentViewModel2.d);
                            SongListInfo songListInfo2 = feedMusicPlaylistDetailFragmentViewModel2.l;
                            if (songListInfo2 == null || (ownerInfo = songListInfo2.getOwnerInfo()) == null || (uid = ownerInfo.getUid()) == null) {
                                uid = "";
                            }
                            linkedHashMap.put("owner_id", uid);
                            c840570WrU2.getClass();
                            C840570WrU.LIZIZ(weakReference3, linkedHashMap);
                        }
                        AbstractC2194381Anh abstractC2194381Anh = this.LIZ.mPlayerController;
                        if (abstractC2194381Anh == null) {
                            return true;
                        }
                        abstractC2194381Anh.pause(null);
                        return true;
                    }
                    return false;
                }
            };
            c840570WrU.getClass();
            C840570WrU.LIZ(weakReference, title, interfaceC840590WrW);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void showUploadVideoButton() {
        /*
            r4 = this;
            r3 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r3)
            r2 = 0
            if (r0 == 0) goto L3b
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto L4b
            r0 = 2131408840(0x7f0ab7c8, float:1.8438771E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
        L17:
            r4.tvUploadVideoBtn = r0
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto L28
            r0 = 2131408838(0x7f0ab7c6, float:1.8438767E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.text.DuxTextView r2 = (com.bytedance.dux.text.DuxTextView) r2
        L28:
            r4.tvPlaylistVideoBadge = r2
            com.bytedance.dux.text.DuxTextView r2 = r4.tvUploadVideoBtn
            if (r2 == 0) goto L3a
            r2.setVisibility(r3)
            Y.ACListenerS42S0300000_46 r1 = new Y.ACListenerS42S0300000_46
            r0 = 3
            r1.<init>(r2, r4, r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L3a:
            return
        L3b:
            android.view.View r1 = r4.getView()
            if (r1 == 0) goto L4b
            r0 = 2131408839(0x7f0ab7c7, float:1.843877E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
            goto L17
        L4b:
            r0 = r2
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment.showUploadVideoButton():void");
    }

    private final void updateCollectState() {
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel != null) {
            Disposable disposableSubscribe = DspRepository.LJIIIZ(true, 0L, feedMusicPlaylistDetailFragmentViewModel.d, false, 0, 201).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(feedMusicPlaylistDetailFragmentViewModel, 218), 36)).doFinally(new AActionS604S0100000_46(feedMusicPlaylistDetailFragmentViewModel, 2)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(feedMusicPlaylistDetailFragmentViewModel, 219), 36), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(298), 36));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, feedMusicPlaylistDetailFragmentViewModel);
        }
    }

    private final void updateGotoLunaButtonState() {
        String strLJ;
        String strLJFF;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (needShowBottomPlaylistVideoButtons()) {
            strLJ = C1900440zRf.LJFF(R.string.__res_0x7f116088);
            strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f116089);
        } else {
            strLJ = C2191821AjZ.LIZ().LJ();
            strLJFF = C2191821AjZ.LIZ().LJFF();
        }
        if (!GuideUseLunaUtils.LJIL(false)) {
            strLJ = strLJFF;
        }
        AppCompatTextView appCompatTextView = this.mGotoLunaText;
        if (appCompatTextView != null) {
            appCompatTextView.setText(strLJ);
        }
        LinearLayout linearLayout = this.mGotoLunaButton;
        if (linearLayout != null) {
            String string = applicationContext.getString(R.string.__res_0x7f115704);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{strLJ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            linearLayout.setContentDescription(str);
        }
    }

    public final void exportLunaFromButton() {
        String str;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST);
        String str2 = this.mPlaylistId;
        String str3 = this.mGroupId;
        GuideUseLunaDialogScene.Companion.getClass();
        String value = GuideUseLunaDialogScene.PLAYLIST.getValue();
        DiversionDialogTechData diversionDialogTechData = this.mTechData;
        if (diversionDialogTechData == null || (str = diversionDialogTechData.a) == null) {
            str = "";
        }
        GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str2, new C2193221Alp(str2, 0, str3, null, str, value, this.isFromShootGuide, 68), null, false, new ALambdaS930S0100000_46(this, 201), false, AFLambdaS356S0000000_4.get$arr$(244), 88);
    }

    public final void exportLunaFromCollect() {
        String str;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE);
        String str2 = this.mPlaylistId;
        String str3 = this.mGroupId;
        GuideUseLunaDialogScene.Companion.getClass();
        String value = GuideUseLunaDialogScene.PLAYLIST.getValue();
        DiversionDialogTechData diversionDialogTechData = this.mTechData;
        if (diversionDialogTechData == null || (str = diversionDialogTechData.a) == null) {
            str = "";
        }
        GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str2, new C2193221Alp(str2, 0, str3, null, str, value, this.isFromShootGuide, 68), null, true, new ALambdaS930S0100000_46(this, 202), false, AFLambdaS356S0000000_4.get$arr$(245), 72);
    }

    public final void exportLunaFromSong() {
        String str;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_SONG);
        String str2 = this.mPlaylistId;
        String str3 = this.mGroupId;
        String str4 = lastMusicId;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        GuideUseLunaDialogScene.Companion.getClass();
        String value = GuideUseLunaDialogScene.PLAYLIST.getValue();
        DiversionDialogTechData diversionDialogTechData = this.mTechData;
        if (diversionDialogTechData != null && (str = diversionDialogTechData.a) != null) {
            str5 = str;
        }
        GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str2, new C2193221Alp(str2, 0, str3, str4, str5, value, this.isFromShootGuide, 64), lastMappingSongId, false, new ALambdaS930S0100000_46(this, 203), false, AFLambdaS356S0000000_4.get$arr$(246), 80);
    }

    public final void firstRefresh() {
        if (needShowBottomPlaylistVideoButtons()) {
            FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
            if (feedMusicPlaylistDetailFragmentViewModel != null) {
                feedMusicPlaylistDetailFragmentViewModel.al1(false, true);
            }
            C21292918Ei c21292918Ei = this.uploadVideoVM;
            if (c21292918Ei != null) {
                RxExtKt.io2main(C19883912kE.LIZ.getMixedSongList(AccountProxyService.userService().getCurSecUserId(), 50, 0L, 0, 0L, CameraPositionSearchWaitTime.DEFAULT)).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(c21292918Ei, 86), 35), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(c21292918Ei, 87), 35));
                return;
            }
            return;
        }
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel2 == null) {
            return;
        }
        feedMusicPlaylistDetailFragmentViewModel2.al1(false, false);
    }

    public final void jumpToLunaThroughMask() {
        String str;
        GuideUseLunaScene guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_MORE);
        String str2 = this.mPlaylistId;
        String str3 = this.mGroupId;
        GuideUseLunaDialogScene.Companion.getClass();
        String value = GuideUseLunaDialogScene.PLAYLIST.getValue();
        DiversionDialogTechData diversionDialogTechData = this.mTechData;
        if (diversionDialogTechData == null || (str = diversionDialogTechData.a) == null) {
            str = "";
        }
        GuideUseLunaUtils.LJIIIZ(guideUseLunaSceneLIZ, str2, new C2193221Alp(str2, 0, str3, null, str, value, this.isFromShootGuide, 68), null, false, new ALambdaS930S0100000_46(this, 204), false, null, 216);
    }

    @Override // X.InterfaceC2191751AjS
    public void onProfileClick() {
        String uid;
        String secUid;
        SongListInfo songListInfo;
        SongListOwnerInfo ownerInfo;
        SongListInfo songListInfo2;
        SongListOwnerInfo ownerInfo2;
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel != null && (songListInfo2 = feedMusicPlaylistDetailFragmentViewModel.l) != null && (ownerInfo2 = songListInfo2.getOwnerInfo()) != null) {
            uid = ownerInfo2.getUid();
        } else {
            uid = null;
        }
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel2 != null && (songListInfo = feedMusicPlaylistDetailFragmentViewModel2.l) != null && (ownerInfo = songListInfo.getOwnerInfo()) != null) {
            secUid = ownerInfo.getSecUid();
        } else {
            secUid = null;
        }
        if (!TextUtils.isEmpty(uid) && !TextUtils.isEmpty(secUid)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "aweme://user/profile/");
            smartRouteBuildRoute.withParam("uid", uid);
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            smartRouteBuildRoute.withParam("enter_from", "feed_anchor_song_list");
            smartRouteBuildRoute.open();
            AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
            if (abstractC2194381Anh != null) {
                abstractC2194381Anh.pause(null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        MutableLiveData<ArrayList<MusicPlaylistWrapper>> mutableLiveData;
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel;
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
        }
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel2 != null && (mutableLiveData = feedMusicPlaylistDetailFragmentViewModel2.f) != null && mutableLiveData.getValue() != null && (feedMusicPlaylistDetailFragmentViewModel = this.mViewModel) != null) {
            feedMusicPlaylistDetailFragmentViewModel.Yk1();
        }
        updateCollectState();
        updateGotoLunaButtonState();
    }

    private final void observeLiveData() {
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel != null) {
            feedMusicPlaylistDetailFragmentViewModel.u.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 210)));
            feedMusicPlaylistDetailFragmentViewModel.f9575t.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 211)));
            feedMusicPlaylistDetailFragmentViewModel.n.observe(this, new C2278508pY(new ALambdaS904S0100000_20(this, 113)));
            feedMusicPlaylistDetailFragmentViewModel.h.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 212)));
            feedMusicPlaylistDetailFragmentViewModel.g.observe(this, new C2278508pY(new ALambdaS518S0200000_46(this, feedMusicPlaylistDetailFragmentViewModel, 36)));
            feedMusicPlaylistDetailFragmentViewModel.i.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 213)));
            feedMusicPlaylistDetailFragmentViewModel.f.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 214)));
            feedMusicPlaylistDetailFragmentViewModel.k.observe(this, new C2278508pY(new ALambdaS518S0200000_46(feedMusicPlaylistDetailFragmentViewModel, this, 37)));
            feedMusicPlaylistDetailFragmentViewModel.f9574m.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 215)));
            feedMusicPlaylistDetailFragmentViewModel.r.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 205)));
            feedMusicPlaylistDetailFragmentViewModel.s.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 206)));
            feedMusicPlaylistDetailFragmentViewModel.v.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 207)));
            feedMusicPlaylistDetailFragmentViewModel.z.observe(this, new C2278508pY(new ALambdaS930S0100000_46(this, 208)));
            feedMusicPlaylistDetailFragmentViewModel.w.observe(this, new Observer() { // from class: com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment$observeLiveData$1$14
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (GuideUseLunaUtils.LJIL(false)) {
                        FeedMusicPlaylistDetailFragment.updateClickArea$default(this.a, FeedMusicPlaylistDetailFragment.ClickArea.FAVOURITE, false, 2, null);
                        this.a.exportLunaFromCollect();
                        return;
                    }
                    FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.a;
                    ILunaDownloadButton iLunaDownloadButton = feedMusicPlaylistDetailFragment.mDownloadButton;
                    if (iLunaDownloadButton == null) {
                        return;
                    }
                    iLunaDownloadButton.LIZJ(new ALambdaS930S0100000_46(feedMusicPlaylistDetailFragment, 209));
                }
            });
        }
        C21292918Ei c21292918Ei = this.uploadVideoVM;
        if (c21292918Ei != null) {
            C508970Jqu.LIZ(this, c21292918Ei.d, new ALambdaS930S0100000_46(this, 216));
        }
    }

    public final void headerCollectButtonClick() {
        boolean zBooleanValue;
        String secUid;
        String secUid2;
        String str;
        SongListOwnerInfo ownerInfo;
        SongListOwnerInfo ownerInfo2;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel != null && (mutableLiveData = feedMusicPlaylistDetailFragmentViewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel2 = this.mViewModel;
        if (feedMusicPlaylistDetailFragmentViewModel2 != null) {
            boolean z = !zBooleanValue;
            SongListInfo songListInfo = feedMusicPlaylistDetailFragmentViewModel2.l;
            if (songListInfo != null && (ownerInfo2 = songListInfo.getOwnerInfo()) != null) {
                secUid = ownerInfo2.getSecUid();
            } else {
                secUid = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(secUid, AccountProxyService.userService().getCurSecUserId(), false, 2, null)) {
                SongListInfo songListInfo2 = feedMusicPlaylistDetailFragmentViewModel2.l;
                if (songListInfo2 != null && (ownerInfo = songListInfo2.getOwnerInfo()) != null) {
                    secUid2 = ownerInfo.getSecUid();
                } else {
                    secUid2 = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(secUid2, AccountProxyService.userService().getCurSecUserId(), false, 2, null)) {
                    str = "playlist_detail";
                } else {
                    str = "others_playlist_detail";
                }
                feedMusicPlaylistDetailFragmentViewModel2.p = str;
                if (z) {
                    feedMusicPlaylistDetailFragmentViewModel2.w.postValue(null);
                    return;
                }
                Disposable disposableSubscribe = DspRepository.LIZLLL(CollectStatus.UNCOLLECTED.getStatusValue(), feedMusicPlaylistDetailFragmentViewModel2.d, false).subscribeOn(Schedulers.io()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(feedMusicPlaylistDetailFragmentViewModel2, z, 3), 36)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS12S0120000_46(feedMusicPlaylistDetailFragmentViewModel2, zBooleanValue, z, 1), 36), new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(feedMusicPlaylistDetailFragmentViewModel2, zBooleanValue, 4), 36));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, feedMusicPlaylistDetailFragmentViewModel2);
            }
        }
    }

    private final void setupDownloadViews() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view;
        ViewGroup viewGroup;
        C12YJ c12yj;
        ILunaDownloadButton.GuideSceneStyle guideSceneStyle;
        ILunaDownloadButton.GuideSceneStyle guideSceneStyle2;
        C12Y1 c12y1;
        ILunaDownloadButton iLunaDownloadButton;
        LunaDownloadUtils.LJII().LIZIZ = Integer.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0);
        if (!GuideUseLunaUtils.LJIL(false) && MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicGuideLunaAfterInstallAbTestValue() != 0) {
            ConstraintLayout constraintLayout = this.guideButtonArea;
            View view2 = getView();
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gdj);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            View view3 = getView();
            if (view3 != null) {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i15);
            } else {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.mProgressLayout = (InterfaceC2192861AlF) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view4 = getView();
            if (view4 != null) {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pl2);
            } else {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.mDownloadButton = (ILunaDownloadButton) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View view5 = getView();
            if (view5 != null) {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.pod);
            } else {
                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.mComplianceView = (C12YJ) objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            Object obj = this.mDownloadButton;
            if (obj instanceof View) {
                view = (View) obj;
            } else {
                view = null;
            }
            C564520LyJ.LIZ(view);
            InterfaceC2192861AlF interfaceC2192861AlF = this.mProgressLayout;
            if (interfaceC2192861AlF != null) {
                interfaceC2192861AlF.setLifecycleOwner(this);
            }
            ILunaDownloadButton iLunaDownloadButton2 = this.mDownloadButton;
            if (iLunaDownloadButton2 != null) {
                iLunaDownloadButton2.setLifecycleOwner(this);
            }
            C12YJ c12yj2 = this.mComplianceView;
            if (c12yj2 != null) {
                c12yj2.setLifecycleOwner(this);
            }
            View view6 = getView();
            if (view6 != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.i12);
            } else {
                viewGroup = null;
            }
            ILunaDownloadButton iLunaDownloadButton3 = this.mDownloadButton;
            if (iLunaDownloadButton3 != null) {
                iLunaDownloadButton3.LIZIZ(viewGroup, new ALambdaS930S0100000_46(this, 217));
            }
            C2196311Aqo c2196311Aqo = this.logDownloadParams;
            if (c2196311Aqo != null && (iLunaDownloadButton = this.mDownloadButton) != null) {
                iLunaDownloadButton.setLogParams(c2196311Aqo);
            }
            ILunaDownloadButton iLunaDownloadButton4 = this.mDownloadButton;
            if (iLunaDownloadButton4 != null) {
                if (needShowBottomPlaylistVideoButtons()) {
                    guideSceneStyle2 = ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST_WITH_UPLOAD;
                } else {
                    guideSceneStyle2 = ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST;
                }
                int i = 12;
                if (needShowBottomPlaylistVideoButtons()) {
                    c12y1 = new C12Y1(C1900440zRf.LJFF(R.string.__res_0x7f116088), C1900440zRf.LJFF(R.string.__res_0x7f116089), i);
                } else {
                    c12y1 = new C12Y1(C2191821AjZ.LIZ().LJ(), C2191821AjZ.LIZ().LJFF(), i);
                }
                iLunaDownloadButton4.LJII(guideSceneStyle2, c12y1, null, null);
            }
            ILunaDownloadButton iLunaDownloadButton5 = this.mDownloadButton;
            if (iLunaDownloadButton5 != null) {
                iLunaDownloadButton5.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
            }
            ILunaDownloadButton iLunaDownloadButton6 = this.mDownloadButton;
            if (iLunaDownloadButton6 != null) {
                iLunaDownloadButton6.setGuideZlinkParams(C12XE.LIZLLL(C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST)));
            }
            ILunaDownloadButton iLunaDownloadButton7 = this.mDownloadButton;
            if (iLunaDownloadButton7 != null) {
                iLunaDownloadButton7.setLunaGuideExecutor(getMGuideExecutor());
            }
            ILunaDownloadButton iLunaDownloadButton8 = this.mDownloadButton;
            if (iLunaDownloadButton8 != null) {
                iLunaDownloadButton8.setLunaGuideAction(new ALambdaS877S0100000_46(this, 345));
            }
            InterfaceC2192861AlF interfaceC2192861AlF2 = this.mProgressLayout;
            if (interfaceC2192861AlF2 != null) {
                if (needShowBottomPlaylistVideoButtons()) {
                    guideSceneStyle = ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST_WITH_UPLOAD;
                } else {
                    guideSceneStyle = ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST;
                }
                interfaceC2192861AlF2.setupGuideSceneStyle(guideSceneStyle);
            }
            InterfaceC2192861AlF interfaceC2192861AlF3 = this.mProgressLayout;
            if (interfaceC2192861AlF3 != null) {
                interfaceC2192861AlF3.LIZLLL();
            }
            InterfaceC2192861AlF interfaceC2192861AlF4 = this.mProgressLayout;
            if (interfaceC2192861AlF4 != null) {
                interfaceC2192861AlF4.LJFF(this.mDownloadButton);
            }
            ILunaDownloadButton iLunaDownloadButton9 = this.mDownloadButton;
            if (iLunaDownloadButton9 != null && (c12yj = this.mComplianceView) != null) {
                c12yj.LIZIZ(iLunaDownloadButton9, C2199171AvQ.LIZ(GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST), AFLambdaS405S0000000_46.get$arr$(119));
            }
            LinearLayout linearLayout = this.mPlaylistBottomArea;
            if (linearLayout != null) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
                layoutParams.bottomToBottom = 0;
                layoutParams.startToStart = 0;
                layoutParams.endToEnd = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onPlayModeChanged(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2199991Awk
    public boolean pause(C18RH c18rh) {
        onPlayStateChange(false);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199991Awk
    public boolean stop(C18RH c18rh) {
        onPlayStateChange(false);
        return false;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        updateContainerHeight();
    }

    @Override // X.InterfaceC2191751AjS
    public void onTouchAreaClick(DialogTouchArea area) {
        Intrinsics.checkNotNullParameter(area, "area");
        updateTouchAreaThenLog$default(this, this.mTechData, area, null, 2, null);
    }

    @Override // X.InterfaceC2199991Awk
    public boolean play(C18RH c18rh) {
        if (isFeedVideoPlaying()) {
            tryPauseFeedVideo();
        }
        onPlayStateChange(true);
        return false;
    }

    @Override // X.InterfaceC2199991Awk
    public boolean resume(C18RH c18rh) {
        if (isFeedVideoPlaying()) {
            tryPauseFeedVideo();
        }
        onPlayStateChange(true);
        return false;
    }

    private final void registerObserver(boolean z) {
        if (z) {
            AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
            if (abstractC2194381Anh != null) {
                abstractC2194381Anh.addMusicQueueListener(this);
            }
            AbstractC2194381Anh abstractC2194381Anh2 = this.mPlayerController;
            if (abstractC2194381Anh2 != null) {
                abstractC2194381Anh2.LIZIZ(this);
                return;
            }
            return;
        }
        AbstractC2194381Anh abstractC2194381Anh3 = this.mPlayerController;
        if (abstractC2194381Anh3 != null) {
            abstractC2194381Anh3.removeMusicQueueListener(this);
        }
        AbstractC2194381Anh abstractC2194381Anh4 = this.mPlayerController;
        if (abstractC2194381Anh4 == null) {
            return;
        }
        abstractC2194381Anh4.LJJIII(this);
    }

    public final boolean isGuideArea(ClickArea clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "<this>");
        int i = C2192761Al5.LIZIZ[clickArea.ordinal()];
        if (i != 2 && i != 3 && i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    private final void adaptForLargeFont(ViewGroup viewGroup) {
        LunaComplianceView lunaComplianceView;
        if (viewGroup != null) {
            Lazy lazy = DspLargeFontUtils.LIZ;
            C12YJ c12yj = this.mComplianceView;
            if (c12yj instanceof LunaComplianceView) {
                lunaComplianceView = (LunaComplianceView) c12yj;
            } else {
                lunaComplianceView = null;
            }
            DspLargeFontUtils.LIZ(viewGroup, lunaComplianceView);
        }
        View view = this.mMoreBtn;
        if (view != null) {
            Lazy lazy2 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(view, null);
        }
        View view2 = this.mCloseButton;
        if (view2 != null) {
            Lazy lazy3 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(view2, null);
        }
        MDErrorView mDErrorView = this.mErrorView;
        if (mDErrorView != null) {
            mDErrorView.LIZ();
        }
        ImageView imageView = this.gotoLunaIcon;
        if (imageView != null) {
            Lazy lazy4 = DspLargeFontUtils.LIZ;
            DspLargeFontUtils.LIZIZ(imageView, null);
        }
    }

    public final void loadMore(boolean z) {
        DspPlaylist dspPlaylistLJIILIIL;
        DspDataLoader dspDataLoaderLJI;
        AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
        if (abstractC2194381Anh != null && (dspPlaylistLJIILIIL = abstractC2194381Anh.LJIILIIL()) != null && (dspDataLoaderLJI = dspPlaylistLJIILIIL.LJI()) != null) {
            dspDataLoaderLJI.LIZJ(new C2188001AdP(new C2187991AdO())).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(109), 35), new AConsumerS133S0100000_46((Function1) new ALambdaS75S0110000_4(z, this, 3), 35));
        }
    }

    public final void logDownloadCancelButtonClick(String str) {
        C2196311Aqo c2196311AqoLIZ;
        C2196311Aqo c2196311Aqo = this.logDownloadParams;
        if (c2196311Aqo != null) {
            c2196311AqoLIZ = C2196311Aqo.LIZ(c2196311Aqo);
            C2196321Aqp c2196321Aqp = c2196311AqoLIZ.LIZ;
            if (c2196321Aqp != null) {
                c2196321Aqp.LJIIJ = c2196311AqoLIZ.LJIIIIZZ;
            }
            C12OC.LIZIZ(c2196311AqoLIZ, str);
        } else {
            c2196311AqoLIZ = null;
        }
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311AqoLIZ, "confirm_cancel_download", 0, null, null, this.mTechData);
        updateTouchAreaThenLog$default(this, this.mTechData, DialogTouchArea.DownloadCancel, null, 2, null);
    }

    public final void onFirstCreatePlaylistBackPressed(FeedAnchorPlaylistVideoCreatePageReportData feedAnchorPlaylistVideoCreatePageReportData) {
        LottieComposition lottieComposition;
        Context context = getContext();
        if (context != null && (lottieComposition = this.lottieComposition) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FirstCreatePlaylistRetainDialog(context, lottieComposition));
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Boolean.TRUE, "FirstCreatePlaylistRetainDialogHasShow");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (feedAnchorPlaylistVideoCreatePageReportData != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) feedAnchorPlaylistVideoCreatePageReportData.LIZ());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_detail_shoot_remind_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistDetailShootRemindDialogShow", "(Lcom/ss/android/ugc/aweme/external/FeedAnchorPlaylistVideoCreatePageReportData;)V", "0");
        }
    }

    public final void onPlayListCollected(int i) {
        if (i == CollectStatus.COLLECTED.getStatusValue()) {
            Context context = getContext();
            if (context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(C835840Wjr.LIZ(R.string.__res_0x7f116070, context));
                return;
            }
            return;
        }
        Context context2 = getContext();
        if (context2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(C835840Wjr.LIZ(R.string.__res_0x7f11606d, context2));
    }

    private final void onPlayStateChange(boolean z) {
        String str;
        C2194581Ao1 c2194581Ao1;
        DspPlaylist dspPlaylistLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        DspPlaylist dspPlaylistLJIILIIL2;
        C2189241AfP c2189241AfPLJIIJJI;
        AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
        String id = null;
        if (abstractC2194381Anh != null && (dspPlaylistLJIILIIL2 = abstractC2194381Anh.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL2.LJIIJJI()) != null) {
            str = c2189241AfPLJIIJJI.LIZ;
        } else {
            str = null;
        }
        C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
        if (TextUtils.equals(C2189241AfP.LJI.LIZ, str)) {
            AbstractC2194381Anh abstractC2194381Anh2 = this.mPlayerController;
            if (abstractC2194381Anh2 != null && (dspPlaylistLJIILIIL = abstractC2194381Anh2.LJIILIIL()) != null && (listLIZIZ = dspPlaylistLJIILIIL.LIZIZ()) != null) {
                c2194581Ao1 = listLIZIZ.get(dspPlaylistLJIILIIL.getCurrentIndex());
            } else {
                c2194581Ao1 = null;
            }
            FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter = this.mAdapter;
            if (feedMusicPlaylistDetailAdapter != null) {
                if (c2194581Ao1 != null) {
                    id = c2194581Ao1.getId();
                }
                int iLLLLZIL = feedMusicPlaylistDetailAdapter.LLLLZIL(id);
                if (iLLLLZIL == -1) {
                    FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter2 = this.mAdapter;
                    if (feedMusicPlaylistDetailAdapter2 != null) {
                        feedMusicPlaylistDetailAdapter2.LLLLZLL(-1);
                        return;
                    }
                    return;
                }
                feedMusicPlaylistDetailAdapter.z = z;
                feedMusicPlaylistDetailAdapter.LLLLZLL(iLLLLZIL);
                return;
            }
            return;
        }
        FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter3 = this.mAdapter;
        if (feedMusicPlaylistDetailAdapter3 == null) {
            return;
        }
        feedMusicPlaylistDetailAdapter3.LLLLZLL(-1);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DirectToLunaClickArea directToLunaClickAreaLJIIIIZZ;
        String clickType;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        registerObserver(false);
        AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
        if (abstractC2194381Anh != null) {
            abstractC2194381Anh.LJJ();
        }
        if (this.mIsBgFeedPlayingWhenCreated) {
            tryResumeFeedVideo();
        }
        if (this.lastCloseClickArea == null) {
            ClickArea clickArea = ClickArea.BLANK;
            updateClickArea(clickArea, true);
            MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.logDownloadParams, clickArea.getClickType(), 0, null, null, this.mTechData);
        }
        ClickArea clickArea2 = this.lastCloseClickArea;
        if (clickArea2 == null || (clickType = clickArea2.getClickType()) == null || (directToLunaClickAreaLJIIIIZZ = MusicLoggerUtil.LJIIIIZZ(clickType)) == null) {
            directToLunaClickAreaLJIIIIZZ = DirectToLunaClickArea.BLANK;
        }
        logDialogDismiss(directToLunaClickAreaLJIIIIZZ, this.mFeedPlaylistAnchorReportData);
        super.onDismiss(dialog);
    }

    public final void updateClickedSong(C2194521Anv c2194521Anv) {
        String mid;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        LunaUserInfo lunaUserInfo;
        MDMusic music2;
        String mappingSongIdStr = null;
        if (c2194521Anv != null) {
            if (c2194521Anv instanceof MDLunaDataSource) {
                ((MDLunaDataSource) c2194521Anv).getLunaOriginData();
                mid = C2193201Aln.LIZJ(c2194521Anv);
                if (mid == null) {
                    EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                    mid = null;
                }
            } else {
                MDMediaStruct mDMediaStruct2 = c2194521Anv.LIZ;
                if (mDMediaStruct2 == null || (music2 = mDMediaStruct2.getMusic()) == null || (mid = music2.getMid()) == null) {
                    if (c2194521Anv.getReallyPlayable()) {
                        EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                    }
                    mid = null;
                }
            }
        } else {
            mid = null;
        }
        lastMusicId = mid;
        if (c2194521Anv != null && (mDMediaStruct = c2194521Anv.LIZ) != null && (music = mDMediaStruct.getMusic()) != null && (lunaUserInfo = music.getLunaUserInfo()) != null) {
            mappingSongIdStr = lunaUserInfo.getMappingSongIdStr();
        }
        lastMappingSongId = mappingSongIdStr;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    @Override // X.InterfaceC2191751AjS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onGuide2Luna(final X.C2194521Anv r6) {
        /*
            r5 = this;
            r1 = 0
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r1)
            java.lang.String r3 = "取消"
            java.lang.String r4 = "确认"
            if (r0 != 0) goto L6b
            com.ss.android.ugc.aweme.abtest.IMusicABTest r0 = com.ss.android.ugc.aweme.dsp.abtest.MusicABTest.createIMusicABTestbyMonsterPlugin(r1)
            int r0 = r0.getMusicGuideLunaAfterInstallAbTestValue()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton r0 = r5.mDownloadButton
            if (r0 == 0) goto L68
            com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton$DownloadState r0 = r0.getButtonState()
            if (r0 == 0) goto L68
            int[] r1 = X.C2192761Al5.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L65
            r0 = 2
            if (r1 == r0) goto L62
            r0 = 3
            if (r1 != r0) goto L68
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType r1 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType.DURATION_DOWNLOAD
        L32:
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r2 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0)
            java.lang.String r0 = "是否要下载并安装汽水音乐"
            r2.setMessage(r0)
            com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment$onGuide2Luna$1 r0 = new com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment$onGuide2Luna$1
            r0.<init>()
            r2.setPositiveButton(r4, r0)
            Y.ACListenerS565S0100000_46 r1 = new Y.ACListenerS565S0100000_46
            r0 = 0
            r1.<init>(r5, r0)
            r2.setNegativeButton(r3, r1)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r2.create()
            r0.showDmtDialog()
            java.lang.String r2 = r5.mGroupId
            java.lang.String r1 = r5.mPlaylistId
            java.lang.String r0 = r5.isFromShootGuide
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJIJIL(r2, r1, r0)
            return
        L62:
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType r1 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType.DOWNLOAD_PAUSE
            goto L32
        L65:
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType r1 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType.DOWNLOAD
            goto L32
        L68:
            com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType r1 = com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType.CONFIRM
            goto L32
        L6b:
            com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder r2 = new com.bytedance.ies.dmt.ui.dialog.DmtDialog$Builder
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0)
            X.1AlC r0 = X.C2191821AjZ.LIZ()
            java.lang.String r0 = r0.LIZJ()
            r2.setTitle(r0)
            boolean r0 = com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils.LJIL(r1)
            if (r0 == 0) goto Lb3
            X.1AlC r0 = X.C2191821AjZ.LIZ()
            java.lang.String r0 = r0.LIZ()
            r2.setMessage(r0)
        L90:
            Y.ACListenerS264S0200000_46 r1 = new Y.ACListenerS264S0200000_46
            r0 = 0
            r1.<init>(r5, r6, r0)
            r2.setPositiveButton(r4, r1)
            Y.ACListenerS565S0100000_46 r1 = new Y.ACListenerS565S0100000_46
            r0 = 1
            r1.<init>(r5, r0)
            r2.setNegativeButton(r3, r1)
            com.bytedance.ies.dmt.ui.dialog.DmtDialog r0 = r2.create()
            r0.showDmtDialog()
            java.lang.String r2 = r5.mGroupId
            java.lang.String r1 = r5.mPlaylistId
            java.lang.String r0 = r5.isFromShootGuide
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJIJIL(r2, r1, r0)
            return
        Lb3:
            X.1AlC r0 = X.C2191821AjZ.LIZ()
            java.lang.String r0 = r0.LIZIZ()
            r2.setMessage(r0)
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment.onGuide2Luna(X.1Anv):void");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.1AlD] */
    private final void initView(View view) {
        ViewGroup viewGroup;
        this.mCloseButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ji1);
        this.mContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ije);
        updateContainerHeight();
        MDErrorView mDErrorView = (MDErrorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijg);
        this.mErrorView = mDErrorView;
        if (mDErrorView != null) {
            mDErrorView.LIZIZ();
        }
        MDErrorView mDErrorView2 = this.mErrorView;
        if (mDErrorView2 != null) {
            mDErrorView2.setRetryClickListener(new DebounceOnClickListener() { // from class: X.1AlJ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    this.a.firstRefresh();
                    this.a.fetchComplianceInfo();
                }
            });
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijf);
        this.mPlaylistDetail = recyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity()));
            if (this.mRecyclerViewVisibilityLogHelper == null) {
                C2192871AlG c2192871AlG = new C2192871AlG(new ALambdaS877S0100000_46(this, 343));
                this.mRecyclerViewVisibilityLogHelper = c2192871AlG;
                ?? r2 = new InterfaceC2192951AlO() { // from class: X.1AlD
                    @Override // X.InterfaceC2192951AlO
                    public final MusicPlaylistWrapper LIZ(int i) {
                        List<T> list;
                        FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter = this.LIZ.mAdapter;
                        if (feedMusicPlaylistDetailAdapter == null || (list = feedMusicPlaylistDetailAdapter.mItems) == 0 || i < 0 || i >= list.size()) {
                            return null;
                        }
                        return (MusicPlaylistWrapper) list.get(i);
                    }
                };
                if (!(recyclerView.getTag(R.id.rt3) instanceof C2192811AlA)) {
                    recyclerView.addOnScrollListener(c2192871AlG.LIZ);
                    recyclerView.setTag(R.id.rt3, new C2192811AlA(r2));
                }
            }
        }
        FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter = new FeedMusicPlaylistDetailAdapter(this);
        feedMusicPlaylistDetailAdapter.o = new InterfaceC1512505pI() { // from class: X.1Afo
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = this.a.mViewModel;
                if (feedMusicPlaylistDetailFragmentViewModel != null) {
                    feedMusicPlaylistDetailFragmentViewModel.al1(true, false);
                }
            }
        };
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        feedMusicPlaylistDetailAdapter.b = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        feedMusicPlaylistDetailAdapter.c = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.mAdapter = feedMusicPlaylistDetailAdapter;
        RecyclerView recyclerView2 = this.mPlaylistDetail;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(feedMusicPlaylistDetailAdapter);
        }
        this.mPlaylistBottomArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijd);
        Context context2 = getContext();
        if (context2 != null) {
            this.mLoadingDialog = new MusicLoadingDialog(context2, R.style.__res_0x7f1204c3, R.string.__res_0x7f1160a1);
        }
        View view2 = this.mCloseButton;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.1AlB
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = this.a;
                    FeedMusicPlaylistDetailFragment.ClickArea clickArea = FeedMusicPlaylistDetailFragment.ClickArea.CLOSE;
                    feedMusicPlaylistDetailFragment.updateClickArea(clickArea, true);
                    MusicLoggerUtil.LJJLIIIJLLLLLLLZ(this.a.logDownloadParams, clickArea.getClickType(), 0, null, null, this.a.mTechData);
                    this.a.dismiss();
                }
            });
        }
        this.guideButtonArea = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijh);
        this.gotoLunaIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mzm);
        this.mGotoLunaButton = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ph_);
        this.mGotoLunaText = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1___res_0x7f0ab7c5);
        if (this.mGotoLunaButton != null) {
            setupGoToLunaStyle();
        }
        bindButtonData();
        setupDownloadViews();
        if (needShowBottomPlaylistVideoButtons()) {
            showUploadVideoButton();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jjc);
        this.mMoreBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.1AlL
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view3) {
                    this.a.onOtherMoreBtnClick();
                }
            });
        }
        GuideUseLunaUtils.LIZJ = System.currentTimeMillis();
        MusicLoggerUtil.LJJIZ(this.logDownloadParams, this.mTechData);
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        adaptForLargeFont(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LottieCompositionFactory.fromUrl(getContext(), DspMusicSettings.LJIIJ().LJIIIZ().LIZ()).addListener(new LottieListener() { // from class: X.1AlH
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                this.LIZ.lottieComposition = (LottieComposition) obj;
            }
        });
        this.mIsBgFeedPlayingWhenCreated = isFeedVideoPlaying();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("playlist_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.mPlaylistId = string;
            String string2 = arguments.getString("page", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.mPage = string2;
            String string3 = arguments.getString("enter_from", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.mEnterFrom = string3;
            String string4 = arguments.getString("previous_page", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.mPreviousPage = string4;
            String string5 = arguments.getString("queue_name", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.mQueueName = string5;
            String string6 = arguments.getString("enter_method", "");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            this.mEnterMethod = string6;
            String string7 = arguments.getString("group_id", "");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            this.mGroupId = string7;
            String string8 = arguments.getString("author_id", "");
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            this.mAuthorId = string8;
            String string9 = arguments.getString("music_id", "");
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            this.mMusicId = string9;
            String string10 = arguments.getString("is_from_shoot_guide", "");
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            this.isFromShootGuide = string10;
            String string11 = arguments.getString("show_source", "");
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            this.mShowSource = string11;
            String string12 = arguments.getString("is_music_target", "");
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            this.mIsMusicTarget = string12;
            DiversionDialogTechData diversionDialogTechData = (DiversionDialogTechData) arguments.getParcelable("guide_use_luna_info");
            if (diversionDialogTechData != null) {
                diversionDialogTechData.c = System.currentTimeMillis();
            } else {
                diversionDialogTechData = null;
            }
            this.mTechData = diversionDialogTechData;
            this.showContributePromotion = arguments.getInt("show_contribute_promotion", 0);
            C2191701AjN c2191701AjN = this.mFeedPlaylistAnchorReportData;
            c2191701AjN.LIZ = this.mGroupId;
            c2191701AjN.LIZJ = this.mAuthorId;
            c2191701AjN.LIZIZ = this.mPlaylistId;
            c2191701AjN.LJ = this.mPreviousPage;
            c2191701AjN.LJIIIIZZ = getLogValuePage();
            String str = this.mIsMusicTarget;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2191701AjN.LJIIJJI = str;
        }
        String logValuePage = getLogValuePage();
        String str2 = this.mEnterFrom;
        String str3 = this.mEnterMethod;
        String str4 = this.mGroupId;
        C2196321Aqp c2196321Aqp = new C2196321Aqp(str2, str3, logValuePage, this.mMusicId, this.mPlaylistId, null, str4, this.mAuthorId, null, null, null, this.isFromShootGuide, 5920);
        GuideUseLunaDialogScene.Companion.getClass();
        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.PLAYLIST;
        HashMap map = new HashMap();
        map.put("show_source", this.mShowSource);
        this.logDownloadParams = new C2196311Aqo(c2196321Aqp, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, guideUseLunaDialogScene, map, 766);
        this.uploadVideoVM = (C21292918Ei) ViewModelProviders.of(this).get(C21292918Ei.class);
        FeedMusicPlaylistDetailFragmentViewModel feedMusicPlaylistDetailFragmentViewModel = (FeedMusicPlaylistDetailFragmentViewModel) ViewModelProviders.of(this).get(FeedMusicPlaylistDetailFragmentViewModel.class);
        String str5 = this.mPlaylistId;
        feedMusicPlaylistDetailFragmentViewModel.getClass();
        Intrinsics.checkNotNullParameter(str5, "<set-?>");
        feedMusicPlaylistDetailFragmentViewModel.d = str5;
        String str6 = this.mQueueName;
        Intrinsics.checkNotNullParameter(str6, "<set-?>");
        feedMusicPlaylistDetailFragmentViewModel.q = str6;
        feedMusicPlaylistDetailFragmentViewModel.c = this.mPlayerController;
        String str7 = this.mEnterFrom;
        Intrinsics.checkNotNullParameter(str7, "<set-?>");
        feedMusicPlaylistDetailFragmentViewModel.o = str7;
        String str8 = this.mEnterMethod;
        Intrinsics.checkNotNullParameter(str8, "<set-?>");
        feedMusicPlaylistDetailFragmentViewModel.x = str8;
        String str9 = this.mGroupId;
        Intrinsics.checkNotNullParameter(str9, "<set-?>");
        feedMusicPlaylistDetailFragmentViewModel.y = str9;
        Intrinsics.checkNotNullParameter(this.mAuthorId, "<set-?>");
        this.mViewModel = feedMusicPlaylistDetailFragmentViewModel;
        firstRefresh();
        AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
        if (abstractC2194381Anh != null) {
            PageContext pageContext = new PageContext(C14R6.LIZ(hashCode(), this.mPage), this.mPage);
            MobParam mobParam = new MobParam();
            mobParam.setPageName(this.mPage);
            mobParam.setEnterFrom(this.mEnterFrom);
            mobParam.setQueueName(this.mQueueName);
            mobParam.setPreviousPage(this.mPreviousPage);
            mobParam.setEnterMethod(this.mEnterMethod);
            pageContext.c = mobParam;
            abstractC2194381Anh.LJIL(pageContext);
        }
        List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
        MusicPlaylistDetailDataSource.LIZIZ();
        registerObserver(true);
    }

    private final void logDialogDismiss(DirectToLunaClickArea directToLunaClickArea, C2191701AjN c2191701AjN) {
        MusicLoggerUtil.LJJIJLIJ(this.logDownloadParams, this.mTechData, directToLunaClickArea.getValue(), c2191701AjN.LIZ());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        observeLiveData();
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListener
    public void onCurrentDataSourceChanged(C2194581Ao1 c2194581Ao1, C18RH c18rh) {
        String str;
        DspPlaylist dspPlaylistLJIILIIL;
        DspPlaylist dspPlaylistLJIILIIL2;
        C2189241AfP c2189241AfPLJIIJJI;
        if (c2194581Ao1 != null) {
            AbstractC2194381Anh abstractC2194381Anh = this.mPlayerController;
            if (abstractC2194381Anh != null && (dspPlaylistLJIILIIL2 = abstractC2194381Anh.LJIILIIL()) != null && (c2189241AfPLJIIJJI = dspPlaylistLJIILIIL2.LJIIJJI()) != null) {
                str = c2189241AfPLJIIJJI.LIZ;
            } else {
                str = null;
            }
            C2189241AfP c2189241AfP = C2189241AfP.LIZJ;
            if (TextUtils.equals(C2189241AfP.LJI.LIZ, str)) {
                FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter = this.mAdapter;
                if (feedMusicPlaylistDetailAdapter != null) {
                    int iLLLLZIL = feedMusicPlaylistDetailAdapter.LLLLZIL(c2194581Ao1.getId());
                    feedMusicPlaylistDetailAdapter.z = true;
                    feedMusicPlaylistDetailAdapter.LLLLZLL(iLLLLZIL);
                }
            } else {
                FeedMusicPlaylistDetailAdapter feedMusicPlaylistDetailAdapter2 = this.mAdapter;
                if (feedMusicPlaylistDetailAdapter2 != null) {
                    feedMusicPlaylistDetailAdapter2.LLLLZLL(-1);
                }
            }
            AbstractC2194381Anh abstractC2194381Anh2 = this.mPlayerController;
            if (abstractC2194381Anh2 == null || (dspPlaylistLJIILIIL = abstractC2194381Anh2.LJIILIIL()) == null || dspPlaylistLJIILIIL.LJIILJJIL(c2194581Ao1)) {
                loadMore(false);
            }
        }
    }

    public final void updateClickArea(ClickArea area, boolean z) {
        DialogTouchArea dialogTouchArea;
        C2196321Aqp c2196321Aqp;
        C2196311Aqo c2196311Aqo = this.logDownloadParams;
        String clickType = null;
        if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
            if (area != null) {
                clickType = area.getClickType();
            }
            c2196321Aqp.LJIIJ = MusicLoggerUtil.LJIIIZ(clickType);
        }
        this.lastClickArea = area;
        if (area != null && isGuideArea(area)) {
            Companion.getClass();
            Intrinsics.checkNotNullParameter(area, "area");
            lastGuideClickArea = area;
        }
        if (z) {
            this.lastCloseClickArea = area;
        }
        if (area != null) {
            int i = C2192761Al5.LIZIZ[area.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    dialogTouchArea = DialogTouchArea.ConfirmBtn;
                } else {
                    return;
                }
            } else {
                dialogTouchArea = DialogTouchArea.CloseBtn;
            }
            if (dialogTouchArea != null) {
                updateTouchAreaThenLog$default(this, this.mTechData, dialogTouchArea, null, 2, null);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2408, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void updateTouchAreaThenLog(DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap<String, String> map) {
        String value;
        if (diversionDialogTechData != null) {
            if (dialogTouchArea != null) {
                value = dialogTouchArea.getValue();
            } else {
                value = null;
            }
            diversionDialogTechData.b = value;
        }
        MusicLoggerUtil.LJJJ(this.logDownloadParams, diversionDialogTechData, map);
    }

    public static /* synthetic */ void updateClickArea$default(FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment, ClickArea clickArea, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            feedMusicPlaylistDetailFragment.updateClickArea(clickArea, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateClickArea");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateTouchAreaThenLog$default(FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment, DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            feedMusicPlaylistDetailFragment.updateTouchAreaThenLog(diversionDialogTechData, dialogTouchArea, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateTouchAreaThenLog");
    }
}
