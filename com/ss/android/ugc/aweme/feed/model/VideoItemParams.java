package com.ss.android.ugc.aweme.feed.model;

import X.AbstractC1658080t8l;
import X.C09CC;
import X.C1025120cfr;
import X.C114G;
import X.C1221190hm6;
import X.C1221200hm7;
import X.C1318760kJT;
import X.C14C6;
import X.C14FQ;
import X.C1653430t1G;
import X.C1653810t1s;
import X.C1679350th4;
import X.C1684680tpf;
import X.C1695730u7U;
import X.C19452010wl;
import X.C1BMP;
import X.C1IEV;
import X.C20279914Gs;
import X.C21615119bm;
import X.C21629419e5;
import X.C2327008xN;
import X.C8244033v;
import X.C8339037m;
import X.InterfaceC1038170d0u;
import X.InterfaceC1319840kLD;
import X.InterfaceC1319850kLE;
import X.InterfaceC1399020mOv;
import X.InterfaceC1564960qiZ;
import X.InterfaceC1652680t03;
import X.InterfaceC1652700t05;
import X.InterfaceC1653220t0v;
import X.InterfaceC1653680t1f;
import X.InterfaceC1659530tB6;
import X.InterfaceC1666610tMW;
import X.InterfaceC1666630tMY;
import X.InterfaceC1666680tMd;
import X.InterfaceC1666690tMe;
import X.InterfaceC1666790tMo;
import X.InterfaceC1668730tPw;
import X.InterfaceC1668770tQ0;
import X.InterfaceC1684690tpg;
import X.InterfaceC2178708Ys;
import X.InterfaceC2178808Yt;
import X.InterfaceC2195308c8;
import X.InterfaceC2238708j8;
import X.InterfaceC816400Vtb;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.comment.model.CommentVideoDescStruct;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxVideoHolderDiffStructExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.ml.video.player.experiment.MLPlayerPublishTimeShowConfigExp;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class VideoItemParams implements QModel, InterfaceC2178808Yt, C09CC, IDanDataProvider, InterfaceC1653680t1f {
    public long backStartPlayTime;
    public CommentRoot commentRoot;
    public InterfaceC1668730tPw commerceDelegate;
    public InterfaceC1666790tMo commonVideoDelegate;
    public volatile String curPoiId;
    public volatile String curPoiLat;
    public volatile String curPoiLng;
    public int currentPosition;
    public Object danmakuRef;
    public InterfaceC1038170d0u diggActionTriggerListener;
    public boolean enableBindTagAnimation;
    public C1025120cfr feedItemFragment;
    public FeedParam feedParam;
    public FeedParam feedParams;
    public IFeedPlayerAbility feedPlayerAbility;
    public FeedQuickModuleStruct feedQuickModuleStruct;
    public InterfaceC1666610tMW feedShareComponent;
    public Aweme forwardOriginAweme;
    public Fragment fragment;
    public boolean hasInitFromBarragePlayer;
    public int infoAreaHeight;
    public boolean isAntiAddictionMode;
    public boolean isBarrageMode;
    public boolean isFromBarragePlayer;
    public volatile boolean isFromPoiCityAweme;
    public boolean isFromPostList;
    public boolean isMyProfile;
    public boolean isPoiExclusiveViewHolder;
    public boolean isStoryItemMode;
    public boolean isStoryListPlayer;
    public volatile String launchEventType;
    public InterfaceC1666630tMY longPressAwemeProvider;
    public InterfaceC1564960qiZ mAdOpenCallBack;
    public C21615119bm mAdViewController;
    public Aweme mAweme;
    public int mAwemeFromPage;
    public BaseFeedPlayerView mBaseFeedPlayerView;
    public ContentConsumptionViewHolderDelegate mContentConsumptionViewHolderDelegate;
    public int mContentType;
    public C1318760kJT mDataCenter;
    public InterfaceC1668770tQ0 mECVideoViewHolder;
    public volatile String mEnterMethodValue;
    public volatile String mEnterMethodValueSync;
    public volatile String mEventType;
    public boolean mExitGuestModeForCover;
    public C20279914Gs mFeedAllScreenHelper;
    public InterfaceC1659530tB6 mFeedContext;
    public int mFeedShareRoomType;
    public InterfaceC2195308c8 mFeedUGView;
    public boolean mIsCoverEnabled;
    public boolean mIsFromPostList;
    public boolean mIsInDislikeMode;
    public boolean mIsJustPublishedByUser;
    public InterfaceC1666680tMd mLiteShoppingGoodsCard;
    public C2327008xN mOSeekbarMobInfo;
    public InterfaceC2238708j8<C21629419e5> mOnInternalEventListener;
    public volatile int mPageType;
    public BaseFeedPlayerView mProductFeedPlayerView;
    public String mPublishedRecordedAwemeId;
    public volatile JSONObject mRequestId;
    public volatile JSONObject mRequestIdSync;
    public InterfaceC1652680t03 mStoryItemComponent;
    public InterfaceC1652700t05 mUniversalActivityEntranceView;
    public C1653430t1G mVideoUIConfig;
    public Aweme mWidgetAweme;
    public Aweme mWrappedOriginalAweme;
    public String multiAnchorPanelPageType;
    public boolean needEnterProfile;
    public C1684680tpf oSeekbarPlayListenerProxy;
    public volatile String poiPageType;
    public int selectPosition;
    public boolean showVote;
    public String slidesLynxFontColor;
    public long startStayTime;
    public boolean stopPlayProgressWhenCompleted;
    public C14FQ tagAbility;
    public List<TextExtraStruct> textExtraStructs;
    public String trackerData;
    public InterfaceC1653220t0v videoPlayerView;
    public InterfaceC816400Vtb viewHolderDelayManager;
    public int viewHolderHashCode;
    public int viewHolderType;
    public String fTask = "";
    public FeedAvatarEntranceIdentify avatarEntranceIdentify = FeedAvatarEntranceIdentify.NOT_INIT;
    public long optionId = -1;
    public C1653810t1s entryContext = new C1653810t1s();
    public boolean isButtonRootVisible = false;
    public boolean isBarRootVisible = false;
    public C1221190hm6 showLeftBottomBarMsg = new C1221190hm6();
    public boolean isInFlowFeed = false;
    public boolean isFromCommentAtMsgVideo = false;
    public int nearbySubEnterFrom = 0;
    public boolean isDouPlusForFollow = false;
    public boolean isBasicMode = false;
    public boolean forceDismissCover = false;
    public boolean isVideoCoverLoaded = false;
    public CommentVideoDescStruct commentVideoDescStruct = null;
    public VideoCommentPageParam videoCommentPageParam = null;
    public boolean canShowAnchorInfoInDesc = false;
    public Fragment commentFragment = null;
    public Fragment layerFragment = null;
    public boolean isRevoicableDislike = false;
    public boolean isVisualSpeechShow = false;
    public boolean isDetailPagePanelShow = false;
    public boolean isDetailPagePausePanelShow = false;
    public FeedOComponentParams componentParams = new FeedOComponentParams();
    public boolean isFeedLongVideoCardInLandscape = false;
    public boolean isFeedLongVideoCardCanOperate = false;
    public boolean isFirstRelatedVideo = true;
    public String relatedVideoAncestorEnterMethod = "";
    public boolean commentFeedShowUIModule = false;
    public boolean commentFeedSupportMultipleImages = false;
    public String commentFeedPageId = "";
    public int canDragSeekBarBeforeEnterCleanMode = -1;
    public FeedInteractionContext feedInteractionContext = new FeedInteractionContext(this);
    public ConcurrentHashMap<String, Boolean> bottomBarVisibility = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Boolean> bottomButtonVisibility = new ConcurrentHashMap<>();
    public boolean isViewHolderDelayed = false;

    public final void LJJLIIIJLLLLLLLZ() {
        this.commentFragment = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final InterfaceC1564960qiZ LIZJ() {
        return this.mAdOpenCallBack;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.componentParams;
    }

    public final C21615119bm LJ() {
        return this.mAdViewController;
    }

    public final int LJI() {
        return this.mAwemeFromPage;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final Aweme LJII() {
        return this.mAweme;
    }

    public final long LJIIIIZZ() {
        return this.backStartPlayTime;
    }

    public final String LJIIJ() {
        return this.commentFeedPageId;
    }

    public final boolean LJIIJJI() {
        return this.commentFeedShowUIModule;
    }

    public final boolean LJIIL() {
        return this.commentFeedSupportMultipleImages;
    }

    public final Fragment LJIILIIL() {
        return this.commentFragment;
    }

    public final int LJIILJJIL() {
        return this.mContentType;
    }

    public final String LJIILL() {
        return this.curPoiId;
    }

    public final String LJIILLIIL() {
        return this.curPoiLat;
    }

    public final String LJIIZILJ() {
        return this.curPoiLng;
    }

    public final int LJIJ() {
        return this.currentPosition;
    }

    public final String LJIJI() {
        return this.mEnterMethodValue;
    }

    public final String LJIJJ() {
        return this.mEnterMethodValueSync;
    }

    public final C1653810t1s LJIJJLI() {
        return this.entryContext;
    }

    public final FeedInteractionContext LJIL() {
        return this.feedInteractionContext;
    }

    public final FeedParam LJJ() {
        return this.feedParam;
    }

    public final FeedQuickModuleStruct LJJI() {
        return this.feedQuickModuleStruct;
    }

    public final int LJJIFFI() {
        return this.mFeedShareRoomType;
    }

    public final String LJJII() {
        return this.launchEventType;
    }

    public final Fragment LJJIII() {
        return this.layerFragment;
    }

    public final long LJJIIJZLJL() {
        return this.optionId;
    }

    public final String LJJIIZ() {
        return this.poiPageType;
    }

    public final String LJJIIZI() {
        return this.mPublishedRecordedAwemeId;
    }

    public final JSONObject LJJIJIIJIL() {
        return this.mRequestId;
    }

    public final JSONObject LJJIJIL() {
        return this.mRequestIdSync;
    }

    public final C1221190hm6 LJJIJL() {
        return this.showLeftBottomBarMsg;
    }

    public final long LJJIJLIJ() {
        return this.startStayTime;
    }

    public final List<TextExtraStruct> LJJIL() {
        return this.textExtraStructs;
    }

    public final String LJJIZ() {
        return this.trackerData;
    }

    public final InterfaceC816400Vtb LJJJ() {
        return this.viewHolderDelayManager;
    }

    public final int LJJJI() {
        return this.viewHolderHashCode;
    }

    public final int LJJJIL() {
        return this.viewHolderType;
    }

    public final Aweme LJJJJ() {
        return this.mWidgetAweme;
    }

    public final Aweme LJJJJI() {
        return this.mWrappedOriginalAweme;
    }

    public final boolean LJJJJJ() {
        return this.enableBindTagAnimation;
    }

    public final boolean LJJJJJL() {
        return this.mExitGuestModeForCover;
    }

    public final boolean LJJJJLI() {
        return this.isFromPoiCityAweme;
    }

    public final boolean LJJJJLL() {
        return this.mIsInDislikeMode;
    }

    public final boolean LJJJJZ() {
        return this.isMyProfile;
    }

    public final boolean LJJJJZI() {
        return this.showVote;
    }

    public final boolean LJJJLIIL() {
        return this.isStoryItemMode;
    }

    public final boolean LJJJLL() {
        return this.isStoryListPlayer;
    }

    public final boolean LJJJZ() {
        return this.isViewHolderDelayed;
    }

    public final Aweme getAweme() {
        return this.mAweme;
    }

    public final String getEventType() {
        return this.mEventType;
    }

    public IFeedPlayerAbility getFeedPlayerAbility() {
        return this.feedPlayerAbility;
    }

    public final int getPageType() {
        return this.mPageType;
    }

    public class FeedOComponentParams implements InterfaceC1666690tMe, C14C6, InterfaceC1319840kLD, InterfaceC1319850kLE {
        @Override // X.C14C6
        public final CommentListScene LIZ() {
            return null;
        }

        @Override // X.InterfaceC2178708Ys
        public final int getPageType() {
            return VideoItemParams.this.mPageType;
        }

        @Override // X.InterfaceC2178708Ys
        public final Aweme getAweme() {
            Aweme aweme = VideoItemParams.this.mAweme;
            if (aweme == null) {
                return new Aweme();
            }
            return aweme;
        }

        @Override // X.InterfaceC2178708Ys
        public final String getEnterFrom() {
            String str = VideoItemParams.this.mEventType;
            if (str == null) {
                return "";
            }
            return str;
        }

        public FeedOComponentParams() {
        }
    }

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        return new C1IEV(this.mAweme) { // from class: com.ss.android.ugc.aweme.feed.model.VideoItemParams.1
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                return this.mOSeekbarMobInfo;
            }

            @Override // X.InterfaceC1366030lXi
            public final long LIZIZ() {
                return C1695730u7U.LJJJ(LJIIIZ());
            }

            @Override // X.InterfaceC1366030lXi, com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                Aweme awemeLJIIIZ;
                if ("chat".equals(this.mEventType)) {
                    awemeLJIIIZ = this.forwardOriginAweme;
                } else {
                    awemeLJIIIZ = LJIIIZ();
                }
                return awemeLJIIIZ.aid;
            }
        };
    }

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        return new AbstractC1658080t8l() { // from class: com.ss.android.ugc.aweme.feed.model.VideoItemParams.2
            @Override // X.InterfaceC1399020mOv
            public final IPlayerManager getPlayer() {
                return VideoItemParams.this.mFeedContext.feedPlayerContext().LJIIJ();
            }

            @Override // X.InterfaceC1399020mOv
            public final void LIZ(InterfaceC1684690tpg interfaceC1684690tpg) {
                VideoItemParams.this.oSeekbarPlayListenerProxy = new C1684680tpf(interfaceC1684690tpg);
                FeedPlayerContext feedPlayerContext = VideoItemParams.this.mFeedContext.feedPlayerContext();
                VideoItemParams videoItemParams = VideoItemParams.this;
                feedPlayerContext.observer(videoItemParams.feedItemFragment, videoItemParams.oSeekbarPlayListenerProxy);
            }

            @Override // X.InterfaceC1399020mOv
            public final void LIZJ(InterfaceC1684690tpg interfaceC1684690tpg) {
                VideoItemParams videoItemParams = VideoItemParams.this;
                if (videoItemParams.oSeekbarPlayListenerProxy != null) {
                    videoItemParams.mFeedContext.feedPlayerContext().removeObserverForever(VideoItemParams.this.oSeekbarPlayListenerProxy);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.model.IDanDataProvider
    public final String LIZIZ() {
        if (this.mEventType != null) {
            return this.mEventType;
        }
        return "";
    }

    public final Aweme LJJIIJ() {
        InterfaceC1666630tMY interfaceC1666630tMY = this.longPressAwemeProvider;
        if (interfaceC1666630tMY != null) {
            return interfaceC1666630tMY.LIZ();
        }
        return this.mAweme;
    }

    public final boolean LLIIIILZ() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0tMa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final VideoItemParams videoItemParams = this.a;
                CallScope callScope = (CallScope) obj;
                videoItemParams.getClass();
                callScope.on(4, new Function0() { // from class: X.0tMZ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VideoItemParams.LIZ(videoItemParams);
                    }
                });
                return callScope.onDefault(new Function0() { // from class: X.0tMc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.FALSE;
                    }
                });
            }
        })).booleanValue();
    }

    public final FeedAvatarEntranceIdentify LJFF() {
        if (this.avatarEntranceIdentify == FeedAvatarEntranceIdentify.NOT_INIT && !this.mEventType.isEmpty()) {
            this.avatarEntranceIdentify = C1BMP.LIZIZ.LIZLLL(this);
        }
        return this.avatarEntranceIdentify;
    }

    public final boolean LJJJJIZL() {
        if (C8244033v.LIZ()) {
            if (C19452010wl.LIZIZ.LIZLLL().LJFF() && C8339037m.LIZ(this)) {
                return true;
            }
            return false;
        }
        return this.isBarrageMode;
    }

    public final boolean LJJJLZIJ() {
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.teenAlbumInfo != null && aweme.awemeType == 128) {
            return true;
        }
        return false;
    }

    public final void LJJLIIIIJ() {
        this.videoPlayerView = null;
        this.mFeedUGView = null;
        this.mECVideoViewHolder = null;
        this.mProductFeedPlayerView = null;
        this.mUniversalActivityEntranceView = null;
        this.mContentConsumptionViewHolderDelegate = null;
        this.commerceDelegate = null;
        this.commonVideoDelegate = null;
        this.longPressAwemeProvider = null;
    }

    public final C1679350th4 LJJIJ() {
        C1679350th4 c1679350th4 = this.showLeftBottomBarMsg.LIZ;
        if (c1679350th4 == null) {
            return null;
        }
        int i = c1679350th4.LIZJ;
        C1653810t1s c1653810t1s = this.entryContext;
        QEntry entry = QEntry.ENTRY_BOTTOM_BAR;
        c1653810t1s.getClass();
        Intrinsics.checkNotNullParameter(entry, "entry");
        ArrayList<Integer> arrayList = c1653810t1s.LIZIZ.get(entry);
        if (arrayList != null) {
            if (new ArrayList(arrayList).contains(Integer.valueOf(i))) {
                return null;
            }
            return this.showLeftBottomBarMsg.LIZ;
        }
        return this.showLeftBottomBarMsg.LIZ;
    }

    public final C1221200hm7 LJJIJIIJI() {
        C1221200hm7 c1221200hm7 = this.showLeftBottomBarMsg.LIZIZ;
        if (c1221200hm7 == null) {
            return null;
        }
        int i = c1221200hm7.LIZJ;
        C1653810t1s c1653810t1s = this.entryContext;
        QEntry entry = QEntry.ENTRY_ACTION_BUTTON;
        c1653810t1s.getClass();
        Intrinsics.checkNotNullParameter(entry, "entry");
        ArrayList<Integer> arrayList = c1653810t1s.LIZIZ.get(entry);
        if (arrayList != null) {
            if (new ArrayList(arrayList).contains(Integer.valueOf(i))) {
                return null;
            }
            return this.showLeftBottomBarMsg.LIZIZ;
        }
        return this.showLeftBottomBarMsg.LIZIZ;
    }

    public final boolean LJJJJL() {
        if (!this.hasInitFromBarragePlayer) {
            FeedBottomBaseModule.c.getClass();
            this.isFromBarragePlayer = C114G.LIZIZ.LJI(getAweme(), Integer.valueOf(LJI()), getEventType());
            this.hasInitFromBarragePlayer = true;
        }
        return this.isFromBarragePlayer;
    }

    public final boolean LJJL() {
        Lazy lazy = MLPlayerPublishTimeShowConfigExp.LIZ;
        if (Intrinsics.areEqual(this.mEventType, "homepage_mediumvideo")) {
            Lazy lazy2 = MLPlayerPublishTimeShowConfigExp.LIZ;
            if (((Number) lazy2.getValue()).intValue() == 1 || ((Number) lazy2.getValue()).intValue() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LLIIII() {
        BootHomeStyleService.LIZ.getClass();
        if (!BootHomeStyleService.Companion.LIZ().LJFF(1) && !BootHomeStyleService.Companion.LIZ().LJFF(2) && this.isViewHolderDelayed && this.currentPosition == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1653680t1f
    public final void Jb1(boolean z) {
        this.forceDismissCover = z;
    }

    public final void LJJLIIIJ(InterfaceC1564960qiZ interfaceC1564960qiZ) {
        this.mAdOpenCallBack = interfaceC1564960qiZ;
    }

    public final void LJJLIIIJILLIZJL(C21615119bm c21615119bm) {
        this.mAdViewController = c21615119bm;
    }

    public final void LJJLIIIJJI(Aweme aweme) {
        this.mAweme = aweme;
    }

    public final void LJJLIIIJJIZ(int i) {
        this.mAwemeFromPage = i;
    }

    public final void LJJLIIIJL(long j) {
        this.backStartPlayTime = j;
    }

    public final void LJJLIIIJLJLI(boolean z) {
        this.isBarrageMode = z;
    }

    public final void LJJLIIJ(int i) {
        this.mContentType = i;
    }

    public final void LJJLJ(String str) {
        this.curPoiId = str;
    }

    public final void LJJLJLI(String str) {
        this.curPoiLat = str;
    }

    public final void LJJLL(String str) {
        this.curPoiLng = str;
    }

    public final void LJJZ(int i) {
        this.currentPosition = i;
    }

    public final void LJJZZI(boolean z) {
        this.enableBindTagAnimation = z;
    }

    public final void LJJZZIII(String str) {
        this.mEnterMethodValue = str;
    }

    public final void LJL(String str) {
        this.mEnterMethodValueSync = str;
    }

    public final void LJLI(C1653810t1s c1653810t1s) {
        this.entryContext = c1653810t1s;
    }

    public final void LJLIIL(boolean z) {
        this.mExitGuestModeForCover = z;
    }

    public final void LJLIL(FeedInteractionContext feedInteractionContext) {
        this.feedInteractionContext = feedInteractionContext;
    }

    public final void LJLILLLLZI(FeedParam feedParam) {
        this.feedParam = feedParam;
    }

    public final void LJLJI(IFeedPlayerAbility iFeedPlayerAbility) {
        this.feedPlayerAbility = iFeedPlayerAbility;
    }

    public final void LJLJJI(FeedQuickModuleStruct feedQuickModuleStruct) {
        this.feedQuickModuleStruct = feedQuickModuleStruct;
    }

    public final void LJLJJL(int i) {
        this.mFeedShareRoomType = i;
    }

    public final void LJLJJLL(boolean z) {
        this.mIsInDislikeMode = z;
    }

    public final void LJLJL(boolean z) {
        this.isFromPoiCityAweme = z;
    }

    public final void LJLJLJ(Fragment fragment) {
        this.layerFragment = fragment;
    }

    public final void LJLJLLL(boolean z) {
        this.isMyProfile = z;
    }

    public final void LJLL(int i) {
        this.mPageType = i;
    }

    public final void LJLLI(String str) {
        this.fTask = str;
    }

    public final void LJLLILLLL(String str) {
        this.poiPageType = str;
    }

    public final void LJLLJ(String str) {
        this.mPublishedRecordedAwemeId = str;
    }

    public final void LJLLL(JSONObject jSONObject) {
        this.mRequestId = jSONObject;
    }

    public final void LJLLLL(JSONObject jSONObject) {
        this.mRequestIdSync = jSONObject;
    }

    public final void LJLZ(C1221190hm6 c1221190hm6) {
        this.showLeftBottomBarMsg = c1221190hm6;
    }

    public final void LJZI(long j) {
        this.startStayTime = j;
    }

    public final void LJZL(boolean z) {
        this.isStoryItemMode = z;
    }

    public final void LL(boolean z) {
        this.isStoryListPlayer = z;
    }

    public final void LLD(CommonFeedTagManager commonFeedTagManager) {
        this.tagAbility = commonFeedTagManager;
    }

    public final void LLF(List<TextExtraStruct> list) {
        this.textExtraStructs = list;
    }

    public final void LLFF(String str) {
        this.trackerData = str;
    }

    public final void LLFFF(InterfaceC816400Vtb interfaceC816400Vtb) {
        this.viewHolderDelayManager = interfaceC816400Vtb;
    }

    public final void LLFII(boolean z) {
        this.isViewHolderDelayed = z;
    }

    public final void LLFZ(int i) {
        this.viewHolderHashCode = i;
    }

    public final void LLI(int i) {
        this.viewHolderType = i;
    }

    public final void LLIFFJFJJ(Aweme aweme) {
        this.mWrappedOriginalAweme = aweme;
    }

    public final void LLII(Aweme aweme) {
        this.mWidgetAweme = aweme;
    }

    public final void LJLIIIL(String str) {
        this.mEventType = str;
        if (TextUtils.isEmpty(this.launchEventType) && !TextUtils.isEmpty(str)) {
            this.launchEventType = str;
        }
    }

    public final void LJLLLLLL(C1679350th4 c1679350th4) {
        C1221190hm6 c1221190hm6 = this.showLeftBottomBarMsg;
        C1679350th4 c1679350th42 = c1221190hm6.LIZ;
        if (c1679350th42 == null || c1679350th4 == null || c1679350th42.LIZJ < c1679350th4.LIZJ) {
            c1221190hm6.LIZ = c1679350th4;
        }
    }

    public final void LJZ(C1221200hm7 c1221200hm7) {
        C1221190hm6 c1221190hm6 = this.showLeftBottomBarMsg;
        C1221200hm7 c1221200hm72 = c1221190hm6.LIZIZ;
        if (c1221200hm72 == null || c1221200hm7 == null || c1221200hm72.LIZJ < c1221200hm7.LIZJ) {
            c1221190hm6.LIZIZ = c1221200hm7;
        }
    }

    public static Boolean LIZ(VideoItemParams videoItemParams) {
        boolean z;
        String tabName;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(videoItemParams.mAweme);
        String str = videoItemParams.mEventType;
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isHardAd()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        FeedParam feedParam = videoItemParams.feedParam;
        String gdLabel = "";
        if (feedParam == null) {
            tabName = "";
        } else {
            tabName = feedParam.getTabName();
        }
        FeedParam feedParam2 = videoItemParams.feedParam;
        if (feedParam2 != null) {
            gdLabel = feedParam2.getGdLabel();
        }
        return Boolean.valueOf(JxVideoHolderDiffStructExp.LIZ(boolValueOf, str, tabName, gdLabel));
    }

    public static VideoItemParams LJJLI(BaseFeedPageParams baseFeedPageParams, Fragment fragment, String str) {
        VideoItemParams videoItemParams = new VideoItemParams();
        videoItemParams.LJLIIIL(baseFeedPageParams.LIZIZ());
        videoItemParams.isMyProfile = baseFeedPageParams.LJIIIIZZ();
        videoItemParams.mPageType = baseFeedPageParams.LIZLLL();
        videoItemParams.isFromPostList = baseFeedPageParams.LJII();
        videoItemParams.fragment = fragment;
        videoItemParams.mEnterMethodValue = str;
        videoItemParams.showVote = baseFeedPageParams.LJIIIZ();
        videoItemParams.optionId = baseFeedPageParams.LIZJ();
        videoItemParams.mAwemeFromPage = baseFeedPageParams.LIZ();
        if (baseFeedPageParams.LIZIZ() == null) {
            EnsureManager.ensureNotReachHere("event type null ");
        }
        if (baseFeedPageParams.LJ() != null) {
            videoItemParams.feedParam = baseFeedPageParams.LJ();
            videoItemParams.curPoiLat = baseFeedPageParams.LJ().getCurPoiLat();
            videoItemParams.curPoiLng = baseFeedPageParams.LJ().getCurPoiLng();
            videoItemParams.curPoiId = baseFeedPageParams.LJ().getPagePoiId();
            videoItemParams.poiPageType = baseFeedPageParams.LJFF();
            videoItemParams.trackerData = baseFeedPageParams.LJ().getTracker();
            if (baseFeedPageParams.LJ() != null && baseFeedPageParams.LJ().getPoiFeedParam() != null) {
                videoItemParams.isFromPoiCityAweme = baseFeedPageParams.LJ().getPoiFeedParam().getFromPoiCityAweme();
            }
        }
        return videoItemParams;
    }
}
