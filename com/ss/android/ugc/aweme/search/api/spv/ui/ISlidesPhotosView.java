package com.ss.android.ugc.aweme.search.api.spv.ui;

import X.C0B9O;
import X.C1660520tCh;
import X.InterfaceC1661190tDm;
import X.InterfaceC1661200tDn;
import X.InterfaceC1661250tDs;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661730tEe;
import X.InterfaceC1965107g6;
import X.InterfaceC20181113r4;
import X.InterfaceC872530Y4q;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.ui.ScrollInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "仅搜索使用，新增场景勿用", replaceWith = @ReplaceWith(expression = "ICommonHorizonView", imports = {}))
/* loaded from: classes28.dex */
public interface ISlidesPhotosView extends ISlidesContext, InterfaceC872530Y4q, IPhotosViewPager {
    /* synthetic */ void addIPlayListener(InterfaceC20181113r4 interfaceC20181113r4);

    void addImageLoadListener(HorizonImageLoadListener horizonImageLoadListener);

    void bind(SlidesPhotosModel slidesPhotosModel);

    /* synthetic */ boolean enableAutoPlay();

    int getCurrentClipType();

    ImageUrlStruct getCurrentImageUrlStruct();

    int getCurrentItem();

    int getCurrentPosition();

    long getCurrentVideoPosition();

    ISimPlayer getInnerISimPlayer();

    C1660520tCh getSlidesPhotosPlayInfo();

    @Override // com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext, X.InterfaceC1661490tEG
    /* synthetic */ String getUniqueKey();

    InterfaceC1965107g6 getViewPagerForFakeDrag();

    void handleProgressSwitch(boolean z);

    /* synthetic */ void initialLoop();

    boolean isFixScaleAndLooping();

    boolean isLooping();

    boolean isMusicBeatsDrive();

    boolean isPaused();

    boolean isSelectedByGallery();

    boolean isSingleLooping();

    boolean isStoppedByDrag();

    void onDestroy();

    /* synthetic */ void onDragByUser();

    /* synthetic */ void pauseLoop();

    /* synthetic */ void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    /* synthetic */ void reset(int i, long j);

    /* synthetic */ void restartLoop();

    /* synthetic */ void resumeLoop();

    /* synthetic */ void seek(float f);

    void setClickListener(View.OnClickListener onClickListener);

    void setCurrentPosition(int i, boolean z, long j, boolean z2);

    /* synthetic */ void setCurrentPositionFullProgress(int i, boolean z);

    void setCustomProgressCallback(InterfaceC1661730tEe interfaceC1661730tEe);

    /* synthetic */ void setEnableAutoPlay(boolean z);

    void setExposureGalleryItemSet(Set<Integer> set);

    void setHolderRootView(View view);

    void setImageGestureListener(InterfaceC1661200tDn interfaceC1661200tDn);

    void setIsSelected(boolean z);

    void setIsSelectedByGallery(boolean z);

    void setLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnLongPressInterceptor(C0B9O c0b9o);

    void setPlayerContext(InterfaceC1661720tEd interfaceC1661720tEd);

    void setProgressVisible(boolean z);

    void setRealLoopListener(InterfaceC1661190tDm interfaceC1661190tDm);

    void setRefreshInFirstPosition(boolean z);

    void setScrollInterceptor(ScrollInterceptor scrollInterceptor);

    void setSelectBySeekBar(boolean z);

    @Deprecated(message = "可以被移除，用音乐是否播放代替")
    /* synthetic */ void setShouldFillEmptyProgressOnPageSelected(boolean z);

    void setSlidesLoopListener(InterfaceC1661190tDm interfaceC1661190tDm);

    void setSlidesPhotosConfig(SlidesPhotosConfig slidesPhotosConfig);

    void setSlidesPhotosViewPagerInterceptor(ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor);

    void setSlidesProgressCallback(InterfaceC1661730tEe interfaceC1661730tEe);

    void setTouchInterceptor(InterfaceC1661250tDs interfaceC1661250tDs);

    void setVideoMute(boolean z);

    /* synthetic */ void startLoop(boolean z, boolean z2);

    /* synthetic */ void startSingleLoop(boolean z);

    /* synthetic */ void stopLoop();

    void tryDismissInteractStickerPop();

    void unbind();

    /* synthetic */ void updateSpeed(float f);
}
