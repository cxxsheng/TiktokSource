package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui;

import X.AbstractC1662280tFX;
import X.AbstractC1662310tFa;
import X.AbstractC1663970tIG;
import X.C01IM;
import X.C03CW;
import X.C0B9O;
import X.C0XNL;
import X.C1530330poi;
import X.C1659960tBn;
import X.C1659970tBo;
import X.C1660490tCe;
import X.C1660520tCh;
import X.C1661240tDr;
import X.C1661500tEH;
import X.C1661510tEI;
import X.C1661520tEJ;
import X.C1661530tEK;
import X.C1661680tEZ;
import X.C1661820tEn;
import X.C1663460tHR;
import X.C1664210tIe;
import X.C1664360tIt;
import X.C1664620tJJ;
import X.C1665080tK3;
import X.C1665090tK4;
import X.C418520GMl;
import X.InterfaceC1661100tDd;
import X.InterfaceC1661110tDe;
import X.InterfaceC1661190tDm;
import X.InterfaceC1661200tDn;
import X.InterfaceC1661250tDs;
import X.InterfaceC1661560tEN;
import X.InterfaceC1661570tEO;
import X.InterfaceC1661650tEW;
import X.InterfaceC1661710tEc;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661730tEe;
import X.InterfaceC1661750tEg;
import X.InterfaceC1661810tEm;
import X.InterfaceC1661830tEo;
import X.InterfaceC1661880tEt;
import X.InterfaceC1662260tFV;
import X.InterfaceC1965107g6;
import X.InterfaceC20181113r4;
import X.ViewOnAttachStateChangeListenerC1661580tEP;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import android.os.Message;
import android.util.LruCache;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.ui.ScrollInterceptor;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.ui.scale.assemble.AssembleScaleView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.PlayControlPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.SlidesVideoPlayerPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryListProgressBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.StickerUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
import com.ss.ugc.aweme.SpecialImageStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class SlidesPhotosView implements ISlidesPhotosView, View.OnClickListener, View.OnLongClickListener, InterfaceC1661250tDs, HorizonImageLoadListener, WeakHandler.IHandler, ISlidesContext, InterfaceC1661830tEo, InterfaceC1661650tEW, C0B9O {
    public static final C1661820tEn Companion = new Object() { // from class: X.0tEn
    };
    public final String TAG;
    public final ViewGroup container;
    public final View edgeView;
    public final CopyOnWriteArrayList<HorizonImageLoadListener> imageLoadListeners;
    public C0B9O longPressInterceptor;
    public final AbstractC1663970tIG<AbstractC1662280tFX> mAdapter;
    public final ViewOnAttachStateChangeListenerC1661580tEP mAttachStateChangeListener;
    public final CopyOnWriteArrayList<View.OnAttachStateChangeListener> mAttachStateChangeListeners;
    public Aweme mAweme;
    public View.OnClickListener mClickListener;
    public InterfaceC1661200tDn mCommonHorizonGestureListener;
    public final Context mContext;
    public InterfaceC1661730tEe mCustomProgressCallback;
    public final String mEventType;
    public final CopyOnWriteArrayList<ViewPager.OnPageChangeListener> mExtraPageChangedListeners;
    public View mFeedHolderRootView;
    public final FpsMonitor mFpsMonitor;
    public boolean mHasReportFirstLoadDuration;
    public boolean mHasReportFirstVisibleDuration;
    public final Function2<Boolean, Boolean, Unit> mInternalLoopListener;
    public final Function2<Boolean, Boolean, Unit> mInternalRealLoopListener;
    public boolean mIsSelectedByGallery;
    public View.OnLongClickListener mLongClickListener;
    public InterfaceC1661190tDm mLoopListener;
    public InterfaceC1661100tDd mOnSwipeOutListener;
    public final C1661500tEH mPageChangedListener;
    public Integer mPageType;
    public ISlidesPhotosViewPagerInterceptor mPagerInterceptor;
    public boolean mPhotoLoopBeforePinch;
    public ArrayList<PhotoModel> mPhotoModels;
    public PlayControlPresenter mPlayController;
    public int mPreloadPosition;
    public String mPreviousPage;
    public final StoryListProgressBar mProgressBar;
    public final View mProgressBarMask;
    public InterfaceC1661190tDm mRealLoopListener;
    public final View mRootView;
    public ScrollInterceptor mScrollInterceptor;
    public final C1661530tEK mScroller;
    public int mSkipCount;
    public final C1661520tEJ mSlidesGroupPresenter;
    public C1661510tEI mSlidesItemViewModel;
    public InterfaceC1661730tEe mSlidesProgressCallback;
    public SlidesVideoPlayerPresenter mSlidesVideoPlayerPresenter;
    public InterfaceC1661250tDs mTouchInterceptor;
    public final SlidesPhotosViewPager mViewPager;
    public Pair<Integer, Integer> mViewPagerSize;
    public final C1661240tDr params;
    public final InterfaceC1661570tEO playMob;
    public int vpOffsetScreenLimit;

    @Override // X.InterfaceC1661650tEW
    public InterfaceC1661830tEo getProgressCallback() {
        return this;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(this, view);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setImageGestureListener(InterfaceC1661200tDn interfaceC1661200tDn) {
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setRealLoopListener(InterfaceC1661190tDm interfaceC1661190tDm) {
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setSlidesLoopListener(InterfaceC1661190tDm interfaceC1661190tDm) {
    }

    public final ViewGroup getContainer() {
        return this.container;
    }

    @Override // X.InterfaceC1661650tEW
    public InterfaceC1661560tEN getISlidesPhotosViewPresenter() {
        return this.mSlidesGroupPresenter;
    }

    @Override // X.InterfaceC1661650tEW
    public Function2<Boolean, Boolean, Unit> getLoopListener() {
        return this.mInternalLoopListener;
    }

    public final View getMRootView() {
        return this.mRootView;
    }

    public final C1661240tDr getParams() {
        return this.params;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public ViewGroup getParentContainer() {
        return this.container;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public View getProgressBar() {
        return this.mProgressBar;
    }

    @Override // X.InterfaceC1661650tEW
    public Function2<Boolean, Boolean, Unit> getRealLoopListener() {
        return this.mInternalRealLoopListener;
    }

    @Override // X.InterfaceC1661650tEW
    public C1661510tEI getSlidesPhotoItemViewModel() {
        return this.mSlidesItemViewModel;
    }

    @Override // X.InterfaceC1661650tEW
    public InterfaceC1661710tEc getSlidesPlayer() {
        return this.mSlidesVideoPlayerPresenter;
    }

    @Override // X.InterfaceC1661650tEW
    public InterfaceC1661730tEe getSlidesProgressCallback() {
        return this.mSlidesProgressCallback;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public HandyViewPager getSlidesViewPager() {
        return this.mViewPager;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public InterfaceC1965107g6 getViewPagerForFakeDrag() {
        return this.mViewPager;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isSelectedByGallery() {
        return this.mIsSelectedByGallery;
    }

    private final boolean isInVideoClip() {
        return this.mSlidesItemViewModel.al1();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean enableAutoPlay() {
        return this.mPlayController.f.h;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public int getCurrentItem() {
        return this.mSlidesItemViewModel.e;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public int getCurrentPosition() {
        return this.mSlidesItemViewModel.d;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public int getImageCount() {
        return this.mAdapter.LJJI();
    }

    public final SlidesPhotosConfig getMConfig() {
        return this.params.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isStoppedByDrag() {
        return this.mSlidesItemViewModel.dl1();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void onDestroy() {
        this.mSlidesGroupPresenter.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void pauseLoop() {
        this.mPlayController.pauseLoop();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void stopLoop() {
        this.mPlayController.stopLoop();
    }

    private final boolean needSetBackgroundColor() {
        if (getMConfig().getEnterFrom() != 6) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public ImageUrlStruct getCurrentImageUrlStruct() {
        C1661510tEI c1661510tEI = this.mSlidesItemViewModel;
        return c1661510tEI.Zk1(c1661510tEI.d);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public InterfaceC1661750tEg getCurrentViewHolder() {
        return (InterfaceC1661750tEg) this.mAdapter.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public InterfaceC1661750tEg getLastSelectedViewHolder() {
        return (InterfaceC1661750tEg) this.mAdapter.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext
    public View getPinchOriginView() {
        InterfaceC1661750tEg currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            return currentViewHolder.LIZIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public C1660520tCh getSlidesPhotosPlayInfo() {
        Function0<C1660520tCh> function0 = this.mSlidesItemViewModel.I;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView, com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext, X.InterfaceC1661490tEG
    public String getUniqueKey() {
        return String.valueOf(hashCode());
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void tryDismissInteractStickerPop() {
        InterfaceC1661880tEt interfaceC1661880tEt;
        InterfaceC1661750tEg currentViewHolder = getCurrentViewHolder();
        if ((currentViewHolder instanceof InterfaceC1661880tEt) && (interfaceC1661880tEt = (InterfaceC1661880tEt) currentViewHolder) != null) {
            interfaceC1661880tEt.tryDismissInteractStickerPop();
        }
    }

    private final AbstractC1663970tIG<AbstractC1662280tFX> getAdapter() {
        C1661240tDr c1661240tDr = this.params;
        c1661240tDr.LJI = this;
        c1661240tDr.LJFF = this;
        c1661240tDr.LJIIIIZZ = this;
        c1661240tDr.LJ = this;
        c1661240tDr.LJII = this;
        c1661240tDr.LJIIJ = c1661240tDr.LIZJ.getInflater();
        return new C1663460tHR(this.params, this);
    }

    private final ImageUrlStruct getCurrentClip() {
        List<ImageUrlStruct> list;
        Aweme aweme = this.mAweme;
        if (aweme != null && (list = aweme.images) != null) {
            return (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, this.mSlidesItemViewModel.d);
        }
        return null;
    }

    private final void resetOffScPageLimit() {
        int offscreenPageLimit = this.mViewPager.getOffscreenPageLimit();
        int i = this.vpOffsetScreenLimit;
        if (offscreenPageLimit > i) {
            int i2 = C1659970tBo.LIZ;
            if (C1659970tBo.LIZIZ) {
                this.mViewPager.setOffscreenPageLimitNoPopulate(i);
            }
        }
        this.vpOffsetScreenLimit = 1;
    }

    private final void setVpOffScPageLimit() {
        int i = C1659960tBn.LIZ;
        if (C1659960tBn.LIZIZ) {
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(C1659960tBn.LIZ, this.mPhotoModels.size() - 1), 1);
            this.vpOffsetScreenLimit = iCoerceAtLeast;
            this.mViewPager.setOffscreenPageLimitNoPopulate(iCoerceAtLeast);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public int getCurrentClipType() {
        ImageUrlStruct currentClip;
        C1661510tEI c1661510tEI = this.mSlidesItemViewModel;
        c1661510tEI.getClass();
        if (C1660490tCe.LJIIJJI(c1661510tEI.l) && (currentClip = getCurrentClip()) != null) {
            return currentClip.clipType;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public long getCurrentVideoPosition() {
        Function0<Long> function0 = this.mSlidesItemViewModel.s;
        if (function0 != null) {
            return function0.invoke().longValue();
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public ISimPlayer getInnerISimPlayer() {
        InterfaceC1662260tFV interfaceC1662260tFV;
        C1661680tEZ c1661680tEZLJFF = this.mSlidesVideoPlayerPresenter.LJFF();
        if (c1661680tEZLJFF != null && (interfaceC1662260tFV = c1661680tEZLJFF.LIZ) != null) {
            return interfaceC1662260tFV.LLIIJLIL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isFixScaleAndLooping() {
        View viewLIZIZ;
        InterfaceC1661750tEg currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder != null) {
            viewLIZIZ = currentViewHolder.LIZIZ();
        } else {
            viewLIZIZ = null;
        }
        if (!(viewLIZIZ instanceof AssembleScaleView) || !((AssembleScaleView) viewLIZIZ).LJIILIIL() || !this.mPhotoLoopBeforePinch) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isLooping() {
        Function0<Boolean> function0 = this.mSlidesItemViewModel.q;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isMusicBeatsDrive() {
        Function0<Boolean> function0 = this.mSlidesItemViewModel.a;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isPaused() {
        Function0<Boolean> function0 = this.mSlidesItemViewModel.p;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public boolean isSingleLooping() {
        Function0<Boolean> function0 = this.mSlidesItemViewModel.r;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    private final void tryPreloadLynx() {
        String str;
        ImageExtraStruct imageExtraStruct;
        ImageExtraStruct imageExtraStruct2;
        Iterator<PhotoModel> it = this.mPhotoModels.iterator();
        while (it.hasNext()) {
            PhotoModel next = it.next();
            ImageUrlStruct urlStruct = next.getUrlStruct();
            if (urlStruct != null && urlStruct.imageType == 2) {
                ImageUrlStruct urlStruct2 = next.getUrlStruct();
                String str2 = null;
                if (urlStruct2 != null && (imageExtraStruct2 = urlStruct2.imageExtra) != null) {
                    str = imageExtraStruct2.cardSchema;
                } else {
                    str = null;
                }
                ImageUrlStruct urlStruct3 = next.getUrlStruct();
                if (urlStruct3 != null && (imageExtraStruct = urlStruct3.imageExtra) != null) {
                    str2 = imageExtraStruct.cardData;
                }
                tryPreloadLynxItem(str, str2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void initialLoop() {
        PlayControlPresenter playControlPresenter = this.mPlayController;
        C1661510tEI c1661510tEI = playControlPresenter.f;
        int i = c1661510tEI.d;
        c1661510tEI.getClass();
        if (C1660490tCe.LJIIL(c1661510tEI.l, c1661510tEI.d)) {
            playControlPresenter.k.LIZJ(i, 0.0f);
            playControlPresenter.LJIIJJI(0.0f, 0.0f, false, 300L, i);
        } else {
            playControlPresenter.k.LIZJ(i, 100.0f);
            playControlPresenter.LJIIJJI(100.0f, 100.0f, false, 300L, i);
        }
    }

    public final void tryPreload() {
        Context context = this.mContext;
        this.mPreloadPosition = RangesKt___RangesKt.coerceAtLeast(this.mSlidesItemViewModel.d, this.mPreloadPosition);
        int i = this.mSlidesItemViewModel.d;
        PhotosService photosService = PhotosService.LIZIZ;
        int horizontalNextItemCount = i + photosService.LJJIJIIJI().getHorizontalNextItemCount();
        int i2 = this.mPreloadPosition;
        int i3 = horizontalNextItemCount - i2;
        if (this.mAweme != null && i2 < getImageCount() - 1 && i3 > 0) {
            photosService.LJIILJJIL(this.mPreloadPosition + 1, i3, this.mAweme, context);
            this.mPreloadPosition += i3;
        }
    }

    private final void initView() {
        if (needSetBackgroundColor()) {
            this.mRootView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.ConstBGInverse));
        }
        if (this.params.LIZJ.getImportantForAccessibility() != -1) {
            this.mViewPager.setImportantForAccessibility(this.params.LIZJ.getImportantForAccessibility());
        }
        this.mViewPager.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0tDq
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                    this.a.getMConfig().setWidth(i3 - i);
                    this.a.getMConfig().setHeight(i4 - i2);
                    this.a.mViewPagerSize = new Pair<>(Integer.valueOf(this.a.getMConfig().getWidth()), Integer.valueOf(this.a.getMConfig().getHeight()));
                    SlidesPhotosView slidesPhotosView = this.a;
                    slidesPhotosView.resizeViewHolder(slidesPhotosView.mViewPager);
                }
            }
        });
        SlidesPhotosViewPager slidesPhotosViewPager = this.mViewPager;
        slidesPhotosViewPager.setAdapter(this.mAdapter);
        slidesPhotosViewPager.LJII(this.mAdapter);
        slidesPhotosViewPager.LJII(this.mPageChangedListener);
        slidesPhotosViewPager.addOnAttachStateChangeListener(this.mAttachStateChangeListener);
        C1661530tEK c1661530tEK = this.mScroller;
        c1661530tEK.getClass();
        slidesPhotosViewPager.setScroller(c1661530tEK);
        slidesPhotosViewPager.setSwipeOutListener(new InterfaceC1661100tDd() { // from class: X.0tDb
            @Override // X.InterfaceC1661100tDd
            public final void LIZ() {
                InterfaceC1661100tDd interfaceC1661100tDd = this.LIZ.mOnSwipeOutListener;
                if (interfaceC1661100tDd != null) {
                    interfaceC1661100tDd.LIZ();
                }
            }

            @Override // X.InterfaceC1661100tDd
            public final void LIZJ() {
                InterfaceC1661100tDd interfaceC1661100tDd = this.LIZ.mOnSwipeOutListener;
                if (interfaceC1661100tDd != null) {
                    interfaceC1661100tDd.LIZJ();
                }
            }

            @Override // X.InterfaceC1661100tDd
            public final boolean LIZIZ() {
                InterfaceC1661100tDd interfaceC1661100tDd = this.LIZ.mOnSwipeOutListener;
                if ((interfaceC1661100tDd == null || interfaceC1661100tDd.LIZIZ()) && this.LIZ.mSlidesItemViewModel.d == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1661100tDd
            public final boolean LIZLLL() {
                InterfaceC1661100tDd interfaceC1661100tDd = this.LIZ.mOnSwipeOutListener;
                if (interfaceC1661100tDd == null || interfaceC1661100tDd.LIZLLL()) {
                    SlidesPhotosView slidesPhotosView = this.LIZ;
                    if (slidesPhotosView.mSlidesItemViewModel.d == slidesPhotosView.getImageCount() - 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        slidesPhotosViewPager.setScrollListener(new InterfaceC1661110tDe() { // from class: X.0tDk
            @Override // X.InterfaceC1661110tDe
            public final void LIZ() {
                boolean z = C3114012n.LIZ;
                if (!C3114012n.LIZ) {
                    this.LIZ.onDragByUser();
                }
            }
        });
        slidesPhotosViewPager.setISlidesPhotosViewPagerInterceptor(new ISlidesPhotosViewPagerInterceptor() { // from class: X.0tDh
            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
            public final boolean interceptInFirstPage() {
                ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor = this.LIZ.mPagerInterceptor;
                if ((iSlidesPhotosViewPagerInterceptor == null || iSlidesPhotosViewPagerInterceptor.interceptInFirstPage()) && this.LIZ.mSlidesItemViewModel.d == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor
            public final boolean interceptInLastPage() {
                ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor = this.LIZ.mPagerInterceptor;
                if (iSlidesPhotosViewPagerInterceptor == null || iSlidesPhotosViewPagerInterceptor.interceptInLastPage()) {
                    SlidesPhotosView slidesPhotosView = this.LIZ;
                    if (slidesPhotosView.mSlidesItemViewModel.d == slidesPhotosView.getImageCount() - 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        setScrollInterceptor(new ScrollInterceptor() { // from class: X.0tDW
            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean forbidScrollHorizontally() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.forbidScrollHorizontally();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptLastSlideLeft() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptLastSlideLeft();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideLeft() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptSlideLeft();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean interceptSlideRight() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    return scrollInterceptor.interceptSlideRight();
                }
                return false;
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptLastSlideLeft() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptLastSlideLeft();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideLeft() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptSlideLeft();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final void onInterceptSlideRight() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor != null) {
                    scrollInterceptor.onInterceptSlideRight();
                }
            }

            @Override // com.bytedance.android.horizon.ui.ScrollInterceptor
            public final boolean notInterceptFromActionDown() {
                ScrollInterceptor scrollInterceptor = this.LIZ.mScrollInterceptor;
                if (scrollInterceptor == null || scrollInterceptor.notInterceptFromActionDown()) {
                    SlidesPhotosView slidesPhotosView = this.LIZ;
                    int i = slidesPhotosView.mSlidesItemViewModel.d;
                    if (i == 0 || i == slidesPhotosView.getImageCount() - 1) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        });
        applySlidesPhotosConfig();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void onDragByUser() {
        PlayControlPresenter playControlPresenter = this.mPlayController;
        if (playControlPresenter.a.LIZJ.getStopByDrag() && !playControlPresenter.f.dl1()) {
            playControlPresenter.f.fl1(true);
            playControlPresenter.f.el1(true);
            if (!playControlPresenter.LJIILIIL()) {
                playControlPresenter.C.LJFF(false);
                C1661510tEI c1661510tEI = playControlPresenter.f;
                playControlPresenter.LJIIJJI(100.0f, 100.0f, c1661510tEI.dl1(), 300L, c1661510tEI.d);
            }
        }
        playControlPresenter.f.o.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void resumeLoop() {
        String aid;
        InterfaceC1661710tEc slidesPlayer;
        PlayControlPresenter playControlPresenter = this.mPlayController;
        playControlPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV enterFrom:");
        sb.append(playControlPresenter.a.LIZJ.getEnterFrom());
        sb.append(" resumeLoop task resume ");
        Aweme aweme = playControlPresenter.h;
        AbstractC1662310tFa abstractC1662310tFa = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        playControlPresenter.k.start(false);
        if (playControlPresenter.LJIILIIL()) {
            InterfaceC1661650tEW interfaceC1661650tEWLJFF = playControlPresenter.LJFF();
            if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
                InterfaceC1661750tEg currentViewHolder = playControlPresenter.j.getCurrentViewHolder();
                if (currentViewHolder instanceof AbstractC1662310tFa) {
                    abstractC1662310tFa = (AbstractC1662310tFa) currentViewHolder;
                }
                slidesPlayer.LJIIIZ(abstractC1662310tFa, true);
                return;
            }
            return;
        }
        playControlPresenter.C.LJIIJ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void unbind() {
        this.mSlidesItemViewModel.i = true;
        this.mSlidesGroupPresenter.unbind();
        this.mProgressBar.reset();
        ViewExtensionsKt.makeGone(this.mProgressBar);
        this.mExtraPageChangedListeners.clear();
        this.mAttachStateChangeListeners.clear();
        this.imageLoadListeners.clear();
        this.mAdapter.onDestroy();
        this.mPreloadPosition = 0;
        this.mAweme = null;
        C1661510tEI c1661510tEI = this.mSlidesItemViewModel;
        c1661510tEI.l = null;
        c1661510tEI.fl1(false);
        this.mSlidesItemViewModel.el1(false);
        C1661510tEI c1661510tEI2 = this.mSlidesItemViewModel;
        c1661510tEI2.d = 0;
        c1661510tEI2.e = 0;
        this.mHasReportFirstLoadDuration = false;
        this.mHasReportFirstVisibleDuration = false;
        resetOffScPageLimit();
    }

    private final void applySlidesPhotosConfig() {
        Pair<Integer, Integer> pair = this.mViewPagerSize;
        if (pair != null) {
            SlidesPhotosConfig mConfig = getMConfig();
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            mConfig.setWidth(((Number) first).intValue());
            SlidesPhotosConfig mConfig2 = getMConfig();
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            mConfig2.setHeight(((Number) second).intValue());
        }
        this.mViewPager.setDisableScroll(!getMConfig().getDragEnabled());
        this.mViewPager.setDisableOutScroll(!getMConfig().getOutDragEnabled());
        this.mScroller.LIZIZ = (int) getMConfig().getScrollAnimationDuration();
        if (getMConfig().getShowProgressBar()) {
            showOrHideInnerProgress(true);
        } else {
            this.mProgressBarMask.setVisibility(8);
        }
        if (getMConfig().getPlayerContext() != null) {
            this.mSlidesItemViewModel.c = getMConfig().getPlayerContext();
        }
        this.mSlidesGroupPresenter.onConfigChanged();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void restartLoop() {
        String aid;
        String aid2;
        InterfaceC1661710tEc slidesPlayer;
        PlayControlPresenter playControlPresenter = this.mPlayController;
        playControlPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PCPresenter enterFrom:");
        sb.append(playControlPresenter.a.LIZJ.getEnterFrom());
        sb.append(" restartLoop() ");
        Aweme aweme = playControlPresenter.h;
        AbstractC1662310tFa abstractC1662310tFa = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PCPresenter enterFrom:");
        sb2.append(playControlPresenter.a.LIZJ.getEnterFrom());
        sb2.append(" restartLoop() ");
        Aweme aweme2 = playControlPresenter.h;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        sb2.append(aid2);
        StringBuilderCache.release(sb2);
        playControlPresenter.k.start(false);
        if (!playControlPresenter.LJIILIIL() && playControlPresenter.f.h) {
            playControlPresenter.C.LIZJ();
            playControlPresenter.LJIIJJI(0.0f, 0.0f, false, 300L, playControlPresenter.f.d);
            playControlPresenter.startLoop(false, false);
        } else {
            C1661510tEI c1661510tEI = playControlPresenter.f;
            if (c1661510tEI.h) {
                c1661510tEI.fl1(false);
            }
            if (playControlPresenter.C.LJIIJ.g) {
                InterfaceC1661650tEW interfaceC1661650tEWLJFF = playControlPresenter.LJFF();
                if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
                    InterfaceC1661750tEg currentViewHolder = playControlPresenter.j.getCurrentViewHolder();
                    if (currentViewHolder instanceof AbstractC1662310tFa) {
                        abstractC1662310tFa = (AbstractC1662310tFa) currentViewHolder;
                    }
                    slidesPlayer.LJIIIZ(abstractC1662310tFa, true);
                }
            } else {
                playControlPresenter.startLoop(false, false);
            }
        }
        playControlPresenter.f.el1(false);
        if (playControlPresenter.f.h) {
            playControlPresenter.C.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setClickListener(View.OnClickListener onClickListener) {
        this.mClickListener = onClickListener;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setCustomProgressCallback(InterfaceC1661730tEe interfaceC1661730tEe) {
        this.mCustomProgressCallback = interfaceC1661730tEe;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setHolderRootView(View view) {
        this.mFeedHolderRootView = view;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setIsSelectedByGallery(boolean z) {
        this.mIsSelectedByGallery = z;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.mLongClickListener = onLongClickListener;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.mScrollInterceptor = scrollInterceptor;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setSlidesPhotosViewPagerInterceptor(ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor) {
        this.mPagerInterceptor = iSlidesPhotosViewPagerInterceptor;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setSlidesProgressCallback(InterfaceC1661730tEe interfaceC1661730tEe) {
        this.mSlidesProgressCallback = interfaceC1661730tEe;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setTouchInterceptor(InterfaceC1661250tDs interfaceC1661250tDs) {
        this.mTouchInterceptor = interfaceC1661250tDs;
    }

    public void com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView__onClick$___twin___(View view) {
        View.OnClickListener onClickListener = this.mClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setEnableAutoPlay(boolean z) {
        this.mPlayController.f.h = z;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setExposureGalleryItemSet(Set<Integer> set) {
        this.mSlidesItemViewModel.f3587J.setValue(set);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setOnLongPressInterceptor(C0B9O interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.longPressInterceptor = interceptor;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setPlayerContext(InterfaceC1661720tEd interfaceC1661720tEd) {
        this.mSlidesItemViewModel.c = interfaceC1661720tEd;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setShouldFillEmptyProgressOnPageSelected(boolean z) {
        this.mSlidesItemViewModel.j = z;
    }

    public final void startPlayMob(boolean z) {
        this.playMob.start(z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void updateSpeed(float f) {
        this.mPlayController.o = f;
    }

    private final void showOrHideInnerProgress(boolean z) {
        ViewExtentionKt.LIZIZ(this.mProgressBar, z);
        ViewExtentionKt.LIZIZ(this.mProgressBarMask, z);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void addImageLoadListener(HorizonImageLoadListener horizonImageLoadListener) {
        if (horizonImageLoadListener != null && !this.imageLoadListeners.contains(horizonImageLoadListener)) {
            this.imageLoadListeners.add(horizonImageLoadListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.photos.IPhotosViewPager
    public void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        if (onAttachStateChangeListener != null && !this.mAttachStateChangeListeners.contains(onAttachStateChangeListener)) {
            this.mAttachStateChangeListeners.add(onAttachStateChangeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.photos.IPhotosViewPager
    public void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener != null && !this.mExtraPageChangedListeners.contains(onPageChangeListener)) {
            this.mExtraPageChangedListeners.add(onPageChangeListener);
        }
    }

    public boolean com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView__onLongClick$___twin___(View view) {
        View.OnLongClickListener onLongClickListener = this.mLongClickListener;
        if (onLongClickListener != null) {
            return onLongClickListener.onLongClick(view);
        }
        return false;
    }

    public final int getItemPosition(int i) {
        if (getImageCount() > 0) {
            return i % getImageCount();
        }
        return i;
    }

    @Override // X.C0B9O
    public boolean onLongPressIntercept(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C0B9O c0b9o = this.longPressInterceptor;
        if (c0b9o != null) {
            return c0b9o.onLongPressIntercept(view);
        }
        return false;
    }

    @Override // X.InterfaceC1661250tDs
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC1661250tDs interfaceC1661250tDs = this.mTouchInterceptor;
        if (interfaceC1661250tDs != null) {
            return interfaceC1661250tDs.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView, com.ss.android.ugc.aweme.photos.IPhotosViewPager
    public void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        if (onPageChangeListener == null) {
            return;
        }
        this.mExtraPageChangedListeners.remove(onPageChangeListener);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void seek(float f) {
        this.mPlayController.C.LJIIJ.LIZLLL(f);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setProgressVisible(boolean z) {
        int i;
        StoryListProgressBar storyListProgressBar = this.mProgressBar;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        storyListProgressBar.setVisibilityProx(i);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setSelectBySeekBar(boolean z) {
        this.mSlidesItemViewModel.f3589t.setValue(Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setSlidesPhotosConfig(SlidesPhotosConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1661240tDr c1661240tDr = this.params;
        c1661240tDr.getClass();
        c1661240tDr.LIZJ = config;
        applySlidesPhotosConfig();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setVideoMute(boolean z) {
        C1661680tEZ c1661680tEZLJFF = this.mSlidesVideoPlayerPresenter.LJFF();
        if (c1661680tEZLJFF != null) {
            c1661680tEZLJFF.LIZJ(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void addIPlayListener(InterfaceC20181113r4 interfaceC20181113r4) {
        InterfaceC1661710tEc slidesPlayer;
        InterfaceC1661650tEW interfaceC1661650tEWLJFF = this.mPlayController.LJFF();
        if (interfaceC1661650tEWLJFF != null && (slidesPlayer = interfaceC1661650tEWLJFF.getSlidesPlayer()) != null) {
            slidesPlayer.addIPlayListener(interfaceC20181113r4);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public void onBlurHashCompleted(C1664360tIt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<HorizonImageLoadListener> it = this.imageLoadListeners.iterator();
        while (it.hasNext()) {
            it.next().onBlurHashCompleted(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public void onStarted(int i) {
        Iterator<HorizonImageLoadListener> it = this.imageLoadListeners.iterator();
        while (it.hasNext()) {
            it.next().onStarted(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void handleProgressSwitch(boolean z) {
        this.mSlidesItemViewModel.u.setValue(Boolean.TRUE);
        if (z) {
            setCurrentPosition(this.mSlidesItemViewModel.e + 1, true, 0L, false);
        } else {
            int i = this.mSlidesItemViewModel.e;
            if (i >= 1) {
                setCurrentPosition(i - 1, true, 0L, false);
            }
        }
        onDragByUser();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setIsSelected(boolean z) {
        InterfaceC1661750tEg currentViewHolder;
        InterfaceC1661750tEg currentViewHolder2;
        this.mSlidesItemViewModel.g.setValue(Boolean.valueOf(z));
        this.mSlidesGroupPresenter.onSelected(z);
        if (!this.mSlidesItemViewModel.i && (currentViewHolder2 = getCurrentViewHolder()) != null) {
            currentViewHolder2.onViewHolderSelected(this.mSlidesItemViewModel.d);
        }
        if (!z && (currentViewHolder = getCurrentViewHolder()) != null) {
            currentViewHolder.onViewHolderUnSelected();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setRefreshInFirstPosition(boolean z) {
        this.mSlidesItemViewModel.k = z;
        if (z) {
            setCurrentPosition(0, false, 300L, false);
            if (!FamiliarFeedService.INSTANCE.isFeedShareCurrentUserNotOperator(this.params.LIZIZ) && !CommonAdDataBaseUtils.LJL(this.mAweme)) {
                startLoop(false, false);
            }
        }
    }

    private final boolean isSingle(Aweme aweme) {
        List<ImageUrlStruct> list;
        boolean z = false;
        if (aweme == null || (list = aweme.images) == null || list.size() <= 1) {
            z = true;
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesPhotosView#isSingle] sticker position, isSingle=");
        sb.append(z);
        sb.append(", flash text=");
        StickerUtils.INSTANCE.getClass();
        sb.append(StickerUtils.LIZIZ(aweme));
        sb.append(", hashtag text=");
        sb.append(StickerUtils.LJFF(aweme));
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public void onFailed(HorizonImageLoadParams params) {
        int i;
        C1664620tJJ c1664620tJJLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ = this.playMob.LIZIZ();
        if (interfaceC1661810tEmLIZIZ != null && (c1664620tJJLIZ = interfaceC1661810tEmLIZIZ.LIZ(params.LJ)) != null) {
            i = c1664620tJJLIZ.LIZLLL;
        } else {
            i = 1;
        }
        params.LJIIIIZZ = i;
        C1664210tIe.LIZ(params, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(this.mAweme, this.mEventType)));
        Iterator<HorizonImageLoadListener> it = this.imageLoadListeners.iterator();
        while (it.hasNext()) {
            it.next().onFailed(params);
        }
    }

    public final void resizeViewHolder(SlidesPhotosViewPager slidesPhotosViewPager) {
        Object tag;
        int childCount = slidesPhotosViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(slidesPhotosViewPager, i);
            final AbstractC1662280tFX abstractC1662280tFX = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.el__res_0x7f0a2255);
            } else {
                tag = null;
            }
            if (tag instanceof AbstractC1662280tFX) {
                abstractC1662280tFX = (AbstractC1662280tFX) tag;
            }
            if (this.params.LIZJ.getEnterFrom() != 6 && this.params.LIZJ.getEnterFrom() != 1) {
                TimonTransmit.android_view_View_post(slidesPhotosViewPager, new Runnable() { // from class: X.0tEi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1662280tFX abstractC1662280tFX2 = abstractC1662280tFX;
                        if (abstractC1662280tFX2 != null) {
                            abstractC1662280tFX2.LJFF();
                        }
                    }
                });
            } else if (abstractC1662280tFX != null) {
                abstractC1662280tFX.LJFF();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void startSingleLoop(boolean z) {
        String aid;
        PlayControlPresenter playControlPresenter = this.mPlayController;
        playControlPresenter.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV enterFrom:");
        sb.append(playControlPresenter.a.LIZJ.getEnterFrom());
        sb.append(" startSingleLoop() ");
        Aweme aweme = playControlPresenter.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        playControlPresenter.k.start(false);
        playControlPresenter.f.fl1(true);
        playControlPresenter.LJIILLIIL(0L, true, z, false);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public void onCompleted(HorizonImageLoadParams params) throws JSONException {
        int i;
        C1664620tJJ c1664620tJJLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ = this.playMob.LIZIZ();
        if (interfaceC1661810tEmLIZIZ != null && (c1664620tJJLIZ = interfaceC1661810tEmLIZIZ.LIZ(params.LJ)) != null) {
            i = c1664620tJJLIZ.LIZLLL;
        } else {
            i = 1;
        }
        params.LJIIIIZZ = i;
        C1664210tIe.LIZ(params, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(this.mAweme, this.mEventType)));
        boolean z = !this.mHasReportFirstLoadDuration;
        if (params.LIZIZ == 0) {
            LruCache<String, C1665090tK4> lruCache = C1665080tK3.LIZ;
            C1665080tK3.LIZIZ((int) params.getDuration(), Integer.valueOf(params.LJIIIZ), params.getAid(), z);
        }
        if (!this.mHasReportFirstLoadDuration) {
            JSONObject jSONObject = new JSONObject();
            params.LIZ(jSONObject);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_first_image_load_finished", jSONObject, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "reportFirstImageLoad", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;)V", "0");
            this.mHasReportFirstLoadDuration = true;
        }
        if (this.mSlidesItemViewModel.cl1() && !this.mHasReportFirstVisibleDuration) {
            params.LJJIJ = this.mSkipCount;
            this.mSkipCount = 0;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skipped_cnt", params.LJJIJ);
            params.LIZ(jSONObject2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("slides_first_frame_visible", jSONObject2, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.utils.SlidesMonitor", "reportFirstImageFrameVisible", "(Lcom/ss/android/ugc/aweme/horizon/model/HorizonImageLoadParams;)V", "0");
            this.mHasReportFirstVisibleDuration = true;
        }
        Iterator<HorizonImageLoadListener> it = this.imageLoadListeners.iterator();
        while (it.hasNext()) {
            it.next().onCompleted(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void bind(SlidesPhotosModel model) {
        SpecialImageStruct specialImageStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        this.mAweme = model.getAweme();
        this.mSlidesItemViewModel.l = model.getAweme();
        this.mPageType = model.getPageType();
        this.mPreviousPage = model.getPreviousPage();
        this.mPhotoModels.clear();
        this.mPhotoModels.addAll(PhotosService.LIZIZ.LJJL(this.mAweme));
        C1661240tDr c1661240tDr = this.params;
        ArrayList<PhotoModel> arrayList = this.mPhotoModels;
        c1661240tDr.getClass();
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        c1661240tDr.LJIIIZ = arrayList;
        if (getMConfig().getShowProgressBar()) {
            this.mProgressBar.LJII(this.mPhotoModels.size());
            StoryListProgressBar storyListProgressBar = this.mProgressBar;
            int childCount = storyListProgressBar.getChildCount();
            int i = 0;
            while (i < childCount) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(storyListProgressBar, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("图片");
                i++;
                sb.append(i);
                sb.append("，按钮");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setContentDescription(StringBuilderCache.release(sb));
            }
        }
        showOrHideInnerProgress(getMConfig().getShowProgressBar());
        this.mHasReportFirstLoadDuration = false;
        this.mHasReportFirstVisibleDuration = false;
        this.params.LIZLLL = this.mAweme;
        this.mSlidesGroupPresenter.bind(model);
        setVpOffScPageLimit();
        this.mAdapter.LJJIIZ(this.mPhotoModels, true);
        Aweme aweme = this.mAweme;
        if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && specialImageStruct.imageType == 1) {
            tryPreloadLynx();
        }
        if (getMConfig().getInitPlayPosition() > 0 && this.mViewPager.getCurrentItem() != getMConfig().getInitPlayPosition()) {
            setCurrentPosition(getMConfig().getInitPlayPosition(), false, 0L, false);
            this.mSlidesItemViewModel.d = getMConfig().getInitPlayPosition();
            this.mSlidesItemViewModel.e = getMConfig().getInitPlayPosition();
        } else if (model.getReset() && this.mViewPager.getCurrentItem() != 0) {
            setCurrentPosition(0, false, 0L, false);
        }
        this.mSkipCount = 0;
        this.mSlidesItemViewModel.fl1(false);
        this.mSlidesItemViewModel.el1(false);
        Fragment fragment = this.params.LIZIZ;
        if (fragment != null) {
            C1661510tEI c1661510tEI = this.mSlidesItemViewModel;
            AObjectS170S0100000_33 aObjectS170S0100000_33 = new AObjectS170S0100000_33(this, 149);
            c1661510tEI.getClass();
            c1661510tEI.n.observe(fragment, aObjectS170S0100000_33);
        }
        this.mScroller.LIZIZ = (int) this.mPlayController.a.LIZJ.getScrollAnimationDuration();
        tryPreload();
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView, X.InterfaceC872530Y4q
    public void startLoop(boolean z, boolean z2) {
        this.mPlayController.startLoop(z, z2);
    }

    public static void com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SlidesPhotosView slidesPhotosView, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(slidesPhotosView, view);
        } else {
            OperateMonitor.onClick(view, slidesPhotosView.getClass().getName());
            com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(slidesPhotosView, view);
        }
    }

    public static boolean com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onLongClick(SlidesPhotosView slidesPhotosView, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(slidesPhotosView, view);
        }
        OperateMonitor.onLongClick(view, slidesPhotosView.getClass().getName());
        return com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(slidesPhotosView, view);
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView, X.InterfaceC872530Y4q
    public void reset(int i, long j) {
        this.mPlayController.reset(i, j);
        this.mSkipCount = 0;
        this.mScroller.LIZ.LIZ = 0;
        this.mSlidesGroupPresenter.reset();
    }

    private final void tryPreloadLynxItem(String str, String str2) {
        JSONObject jSONObject;
        if (str == null) {
            return;
        }
        if (str2 != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(str2);
        } else {
            jSONObject = null;
        }
        String str3 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreloadLynxItem schema:");
        sb.append(str);
        sb.append(" data:");
        sb.append(str2);
        ALog.i(str3, StringBuilderCache.release(sb));
        C1530330poi.LIZJ(str, jSONObject);
    }

    public static void com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SlidesPhotosView slidesPhotosView, View view) {
        String simpleName;
        slidesPhotosView.com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(slidesPhotosView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.ui.sli13", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick(SlidesPhotosView slidesPhotosView, View view) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(slidesPhotosView.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.ui.sli13", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(slidesPhotosView.com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_ui_SlidesPhotosView__onLongClick$___twin___(view));
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setCurrentPositionFullProgress(int i, boolean z) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV enterFrom:");
        sb.append(getMConfig().getEnterFrom());
        sb.append(" setCurrentPositionFullProgress ");
        sb.append(i);
        sb.append(" currentPosition:");
        sb.append(this.mSlidesItemViewModel.d);
        sb.append(" isInVideoClip():");
        sb.append(isInVideoClip());
        sb.append(" aid:");
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        C1661530tEK c1661530tEK = this.mScroller;
        c1661530tEK.LIZLLL = z;
        c1661530tEK.LIZ.LIZLLL = z;
        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ = this.playMob.LIZIZ();
        if (interfaceC1661810tEmLIZIZ != null) {
            interfaceC1661810tEmLIZIZ.LIZIZ(this.mSlidesItemViewModel.d);
        }
        this.mViewPager.LJJIIJZLJL(i, z);
        PlayControlPresenter playControlPresenter = this.mPlayController;
        playControlPresenter.LJIIJJI(100.0f, 100.0f, playControlPresenter.f.dl1(), 300L, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x00ae  */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0tEH] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0tEP] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SlidesPhotosView(android.view.ViewGroup r11, X.C1661240tDr r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView.<init>(android.view.ViewGroup, X.0tDr):void");
    }

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView
    public void setCurrentPosition(final int i, final boolean z, long j, boolean z2) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV enterFrom:");
        sb.append(getMConfig().getEnterFrom());
        sb.append(" setCurrentPosition ");
        sb.append(i);
        sb.append(" currentPosition:");
        sb.append(this.mSlidesItemViewModel.d);
        sb.append(" isInVideoClip():");
        sb.append(isInVideoClip());
        sb.append(" isGallerySelected:");
        sb.append(z2);
        sb.append(" aid:");
        Aweme aweme = this.mAweme;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        C1661530tEK c1661530tEK = this.mScroller;
        c1661530tEK.LIZLLL = z;
        c1661530tEK.LIZ.LIZLLL = z;
        if (this.mSlidesItemViewModel.d == i && isInVideoClip() && z2) {
            PlayControlPresenter playControlPresenter = this.mPlayController;
            playControlPresenter.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SPV enterFrom:");
            sb2.append(playControlPresenter.a.LIZJ.getEnterFrom());
            sb2.append(" delayStart ");
            Aweme aweme2 = playControlPresenter.h;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            sb2.append(aid2);
            ALog.i("slides_clip", StringBuilderCache.release(sb2));
            playControlPresenter.pauseLoop();
            QmiHandler.removeCallbacks2(playControlPresenter.p, playControlPresenter.q);
            playControlPresenter.p.postDelayed(playControlPresenter.q, C01IM.LIZ());
        }
        try {
            if (j > 0) {
                TimonTransmit.android_view_View_postDelayed(this.mViewPager, new Runnable() { // from class: X.0tEL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1661810tEm interfaceC1661810tEmLIZIZ = this.a.playMob.LIZIZ();
                        if (interfaceC1661810tEmLIZIZ != null) {
                            interfaceC1661810tEmLIZIZ.LIZIZ(this.a.mSlidesItemViewModel.d);
                        }
                        this.a.mViewPager.LJJIIJZLJL(i, z);
                    }
                }, j);
                return;
            }
            InterfaceC1661810tEm interfaceC1661810tEmLIZIZ = this.playMob.LIZIZ();
            if (interfaceC1661810tEmLIZIZ != null) {
                interfaceC1661810tEmLIZIZ.LIZIZ(this.mSlidesItemViewModel.d);
            }
            this.mViewPager.LJJIIJZLJL(i, z);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.ui.sli13", "secupos", "java/lang/NullPointerException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // X.InterfaceC1661830tEo
    public void onProgressChanged(int i, float f, float f2, long j, boolean z, long j2) {
        InterfaceC1661730tEe interfaceC1661730tEe = this.mSlidesProgressCallback;
        if (interfaceC1661730tEe != null) {
            interfaceC1661730tEe.onProgressChanged(i, f, f2, j, z, j2);
        }
        InterfaceC1661730tEe interfaceC1661730tEe2 = this.mCustomProgressCallback;
        if (interfaceC1661730tEe2 != null) {
            interfaceC1661730tEe2.onProgressChanged(i, f, f2, j, z, j2);
        }
    }
}
