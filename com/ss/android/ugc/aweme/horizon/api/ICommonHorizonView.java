package com.ss.android.ugc.aweme.horizon.api;

import X.C0B9O;
import X.C1658310t98;
import X.C1660520tCh;
import X.InterfaceC1072160dtj;
import X.InterfaceC1306230jzG;
import X.InterfaceC1657760t8F;
import X.InterfaceC1657780t8H;
import X.InterfaceC1659110tAQ;
import X.InterfaceC1660680tCx;
import X.InterfaceC1660700tCz;
import X.InterfaceC1660710tD0;
import X.InterfaceC1661310tDy;
import X.InterfaceC1662260tFV;
import X.InterfaceC20076613aD;
import X.InterfaceC20181013r3;
import android.view.View;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonLoopState;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.IHorizonContext;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.photos.IPhotosViewPager;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import java.util.Set;
import kotlin.Deprecated;

/* loaded from: classes28.dex */
public interface ICommonHorizonView extends IHorizonView, IHorizonContext, InterfaceC1657780t8H, IPhotosViewPager {
    @Deprecated(message = "勿用，播控逻辑升级中，后续不兼容此接口")
    /* synthetic */ void addHorizonLoopListener(InterfaceC1660700tCz interfaceC1660700tCz);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3);

    void addImageLoadListener(HorizonImageLoadListener horizonImageLoadListener);

    /* synthetic */ void addMusicPlayListener(IPlayListener iPlayListener);

    void bind(CommonHorizonModel commonHorizonModel);

    @Deprecated(message = "后续废除")
    void changeToFullPreview(boolean z);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ boolean enableAutoPlay();

    @Override // com.bytedance.android.horizon.base.IHorizonContext
    /* synthetic */ int getClipCount();

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ int getCurrentItem();

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ HorizonStruct getCurrentStruct();

    @Override // com.bytedance.android.horizon.api.IHorizonView
    CommonHorizonStruct getCurrentStruct();

    /* synthetic */ int getCurrentVideoInitialTimeMs();

    /* synthetic */ long getCurrentVideoPosition();

    HorizonItemViewModel getHorizonItemViewModel();

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ InterfaceC1661310tDy getHorizonListPlayer();

    C1660520tCh getHorizonPlayInfo();

    IHorizonProgressEnable getHorizonProgressEnable();

    /* synthetic */ <VM extends ViewModel> VM getHorizonVM(Class<VM> cls);

    /* synthetic */ HorizonPagerAdapter.Holder getLastSelectedViewHolder();

    /* synthetic */ IHorizonLoopState getLoopState();

    /* synthetic */ InterfaceC1662260tFV getMusicPlayer();

    @Override // X.InterfaceC1657780t8H
    /* synthetic */ <T extends C1658310t98> InterfaceC1657760t8F<T> getPinchController();

    /* synthetic */ Integer getPinchDeltaPivotY();

    /* synthetic */ View getPinchOriginView();

    /* synthetic */ InterfaceC1306230jzG getPlayStateInfo();

    /* synthetic */ View getProgressBar();

    /* synthetic */ int getVideoPlayState();

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ void handleProgressSwitch(boolean z);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void initialLoop();

    @Override // X.InterfaceC1657780t8H
    @Deprecated(message = "废弃方法，二期删除")
    /* synthetic */ boolean isFixScaleAndLooping();

    @Override // com.bytedance.android.horizon.api.IHorizonLoopState
    /* synthetic */ boolean isLooping();

    boolean isMusicBeatsDrive();

    @Override // com.bytedance.android.horizon.api.IHorizonLoopState
    /* synthetic */ boolean isSingleLooping();

    /* synthetic */ boolean isStoppedByDrag();

    /* synthetic */ void onDestroy();

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void onDragByUser();

    /* synthetic */ void pauseMusic();

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3);

    /* synthetic */ void removeMusicPlayListener(IPlayListener iPlayListener);

    /* synthetic */ void removeOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener);

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void reset(int i, long j);

    @Override // com.bytedance.android.horizon.base.IPlayController
    @Deprecated(message = "废弃")
    /* synthetic */ void restartLoop();

    /* synthetic */ void resumeMusic();

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void seek(float f, boolean z);

    /* synthetic */ void seekMusic(float f);

    /* synthetic */ void setClickListener(View.OnClickListener onClickListener);

    void setConfig(CommonHorizonConfig commonHorizonConfig);

    @Override // com.bytedance.android.horizon.api.IHorizonView
    /* synthetic */ void setCurrentPosition(int i, boolean z, long j);

    void setCurrentPosition(int i, boolean z, long j, boolean z2, boolean z3);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void setEnableAutoPlay(boolean z);

    void setExposureGalleryItemSet(Set<Integer> set);

    @Override // X.InterfaceC1657780t8H
    /* synthetic */ void setGestureListener(InterfaceC1659110tAQ interfaceC1659110tAQ);

    /* synthetic */ void setLongClickListener(View.OnLongClickListener onLongClickListener);

    /* synthetic */ void setMusic(InterfaceC20076613aD interfaceC20076613aD);

    /* synthetic */ void setOnLongPressInterceptor(C0B9O c0b9o);

    /* synthetic */ void setOnSwipeListener(InterfaceC1660680tCx interfaceC1660680tCx);

    /* synthetic */ void setPagerTouchInterceptor(InterfaceC1660710tD0 interfaceC1660710tD0);

    @Override // X.InterfaceC1657780t8H
    /* synthetic */ void setPinchCallback(InterfaceC1072160dtj interfaceC1072160dtj);

    @Override // X.InterfaceC1657780t8H
    /* synthetic */ <T extends C1658310t98> void setPinchController(InterfaceC1657760t8F<T> interfaceC1657760t8F);

    void setPlayerContext(IPlayerContext iPlayerContext);

    void setSelectBySeekBar(boolean z);

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void setSingleLoop(boolean z);

    /* synthetic */ void setTouchInterceptor(InterfaceC1660710tD0 interfaceC1660710tD0);

    /* synthetic */ void setVideoMute(boolean z);

    /* synthetic */ void startMusic();

    @Override // com.bytedance.android.horizon.base.IPlayController
    /* synthetic */ void startSingleLoop();

    /* synthetic */ void stopMusic();

    void tryDismissInteractStickerPop();

    void unbind();
}
