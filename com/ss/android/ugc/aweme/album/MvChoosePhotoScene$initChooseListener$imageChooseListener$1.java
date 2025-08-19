package com.ss.android.ugc.aweme.album;

import X.C0QLY;
import X.C672940QKz;
import X.C673070QLm;
import X.InterfaceC528970Ki4;
import X.InterfaceC672920QKx;
import X.InterfaceC672950QLa;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.album.als.eventDispatch.AlbumEventApiComponent;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.settings.PhotoTabLivePhotoStatic;
import com.ss.android.ugc.aweme.album.ui.ChooseLivePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseAllFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseRecommendFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.ChooseVideoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.vesdk.VEUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes9.dex */
public final class MvChoosePhotoScene$initChooseListener$imageChooseListener$1 extends C0QLY {
    public final /* synthetic */ MvChoosePhotoScene LIZIZ;

    @Override // X.C0QLY, X.C0QXV
    public final boolean LJIILIIL() {
        return this.LIZIZ.containImageMediaInCommentScene();
    }

    @Override // X.C0QLY, X.C0QXV
    public final boolean LJIILJJIL() {
        return this.LIZIZ.containVideoMediaInCommentScene();
    }

    @Override // X.C0QLY, X.C0QXV
    public final boolean LIZJ(MyMediaModel myMediaModel) {
        InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
        if (interfaceC672920QKx != null) {
            return interfaceC672920QKx.LIZJ(myMediaModel);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvChoosePhotoScene$initChooseListener$imageChooseListener$1(MvChoosePhotoScene mvChoosePhotoScene, InterfaceC672950QLa interfaceC672950QLa) {
        super(interfaceC672950QLa);
        this.LIZIZ = mvChoosePhotoScene;
    }

    @Override // X.C0QLY, X.C0QXV
    public final void LJIIJ(MyMediaModel myMediaModel, VEUtils.VEVideoFileInfo vEVideoFileInfo) {
        this.LIZIZ.onClickSingleImage(myMediaModel, vEVideoFileInfo);
    }

    @Override // X.C0QXV
    public final void LJ(MyMediaModel myMediaModel, InterfaceC528970Ki4 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.detectContent(myMediaModel, listener);
    }

    @Override // X.C0QLY, X.C0QXV
    public final void LJIILLIIL(MyMediaModel myMediaModel, View view) {
        List<MyMediaModel> listLJIIZILJ;
        if (myMediaModel == null) {
            return;
        }
        InterfaceC672920QKx interfaceC672920QKx = this.LIZIZ.videoImageMixedController;
        if (interfaceC672920QKx != null && (listLJIIZILJ = interfaceC672920QKx.LJIIZILJ()) != null) {
            Iterator<T> it = listLJIIZILJ.iterator();
            while (it.hasNext()) {
                ((MyMediaModel) it.next()).e = -1;
            }
        }
        ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            ALambdaS541S0200000_16 aLambdaS541S0200000_16 = new ALambdaS541S0200000_16(this.LIZIZ, myMediaModel, 10);
            mChooseMediaViewModel.w = 3;
            mChooseMediaViewModel.zl1(mChooseMediaViewModel.b, aLambdaS541S0200000_16);
        }
    }

    @Override // X.C0QLY, X.C0QXV
    public final void LJIIIZ(MyMediaModel myMediaModel, LivePhotoMode livePhotoMode) {
        LivePhotoMode livePhotoMode2;
        LivePhotoMode livePhotoMode3;
        int currentItem;
        if (myMediaModel != null) {
            MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
            int i = C673070QLm.LIZ[myMediaModel.y.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    livePhotoMode2 = LivePhotoMode.UNKNOWN;
                } else {
                    livePhotoMode2 = LivePhotoMode.LIVE;
                }
            } else {
                livePhotoMode2 = LivePhotoMode.STATIC;
            }
            ShortVideoContext shortVideoContext = mvChoosePhotoScene.shortVideoContext;
            LivePhotoMode livePhotoMode4 = myMediaModel.y;
            if (livePhotoMode == null) {
                livePhotoMode3 = livePhotoMode2;
            } else {
                livePhotoMode3 = livePhotoMode;
            }
            C672940QKz c672940QKz = mvChoosePhotoScene.tabData;
            ViewPager viewPager = mvChoosePhotoScene.viewPager;
            if (viewPager != null) {
                currentItem = viewPager.getCurrentItem();
            } else {
                currentItem = 0;
            }
            AvAlbumMobUtilsKt.LJIJ(false, livePhotoMode4, livePhotoMode3, shortVideoContext, c672940QKz.LIZIZ(currentItem), myMediaModel);
            ChooseMediaViewModel mChooseMediaViewModel = mvChoosePhotoScene.getMChooseMediaViewModel();
            if (mChooseMediaViewModel != null) {
                if (livePhotoMode == null) {
                    livePhotoMode = livePhotoMode2;
                }
                mChooseMediaViewModel.nl1(myMediaModel, livePhotoMode);
            }
        }
    }

    @Override // X.C0QXV
    public final int LJI(MyMediaModel myMediaModel, boolean z) {
        ChooseVideoFragment chooseVideoFragment;
        ChooseRecommendFragment chooseRecommendFragment;
        ChooseLivePhotoFragment chooseLivePhotoFragment;
        ChooseAllFragment chooseAllFragment;
        MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
        mvChoosePhotoScene.mediaSelectCntEvent.setValue(Integer.valueOf(mvChoosePhotoScene.calculateMediaSelectCnt(myMediaModel, z)));
        this.LIZIZ.firstSelect();
        ChooseMediaViewModel mChooseMediaViewModel = this.LIZIZ.getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            mChooseMediaViewModel.ql1();
        }
        if (PhotoTabLivePhotoStatic.LIZ() && myMediaModel != null && myMediaModel.isLivePhotoType() && !z && myMediaModel.z) {
            myMediaModel.z = false;
            ChooseMediaViewModel mChooseMediaViewModel2 = this.LIZIZ.getMChooseMediaViewModel();
            if (mChooseMediaViewModel2 != null) {
                mChooseMediaViewModel2.nl1(myMediaModel, LivePhotoMode.LIVE);
            }
        }
        AvAlbumMobUtilsKt.LJJII(this.LIZIZ.getAvAlbumModel(), myMediaModel);
        if (myMediaModel != null) {
            AlbumExtensionKt.LIZ(myMediaModel, z);
        }
        MvChoosePhotoScene mvChoosePhotoScene2 = this.LIZIZ;
        InterfaceC672920QKx interfaceC672920QKx = mvChoosePhotoScene2.videoImageMixedController;
        if (interfaceC672920QKx != null && myMediaModel != null) {
            if (AlbumExtensionKt.LIZLLL(mvChoosePhotoScene2.getAvAlbumModel()) && (chooseAllFragment = mvChoosePhotoScene2.getChooseAllFragment()) != null) {
                chooseAllFragment.KV(myMediaModel, z);
            }
            if (AlbumExtensionKt.LJIJJ(mvChoosePhotoScene2.getAvAlbumModel()) && myMediaModel.isLivePhotoType() && (chooseLivePhotoFragment = mvChoosePhotoScene2.getChooseLivePhotoFragment()) != null) {
                chooseLivePhotoFragment.KV(myMediaModel, z);
            }
            if (AlbumExtensionKt.LJIJJLI(mvChoosePhotoScene2.getAvAlbumModel()) && (chooseRecommendFragment = mvChoosePhotoScene2.getChooseRecommendFragment()) != null) {
                chooseRecommendFragment.KV(myMediaModel, z);
            }
            if ((ExtensionKt.LJIIIIZZ(mvChoosePhotoScene2.chooseScene) || ExtensionKt.LIZLLL(mvChoosePhotoScene2.chooseScene)) && (chooseVideoFragment = mvChoosePhotoScene2.getChooseVideoFragment()) != null) {
                chooseVideoFragment.IV();
            }
            AlbumEventApiComponent albumEventApi = mvChoosePhotoScene2.getAlbumEventApi();
            if (albumEventApi != null) {
                albumEventApi.aq0(myMediaModel, z);
            }
            return interfaceC672920QKx.LJIILIIL(myMediaModel, z);
        }
        AlbumEventApiComponent albumEventApi2 = mvChoosePhotoScene2.getAlbumEventApi();
        if (albumEventApi2 != null) {
            albumEventApi2.aq0(myMediaModel, z);
        }
        List<MyMediaModel> list = this.LIZIZ.selectPhotoList;
        if (list == null || !(!list.isEmpty())) {
            return 1;
        }
        return list.size();
    }

    @Override // X.C0QLY, X.C0QXV
    public final void LJIIJJI(MyMediaModel myMediaModel, List<MyMediaModel> list, MvImageChooseAdapter.ClickFrom clickFrom) {
        int size;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        MvChoosePhotoScene mvChoosePhotoScene = this.LIZIZ;
        if (mvChoosePhotoScene.lastPhotoCount < size) {
            mvChoosePhotoScene.onChoosePhotoUploadContentEvent(myMediaModel, clickFrom);
        }
        MvChoosePhotoScene mvChoosePhotoScene2 = this.LIZIZ;
        mvChoosePhotoScene2.lastPhotoCount = size;
        mvChoosePhotoScene2.selectPhotoList = list;
        ChooseMediaViewModel mChooseMediaViewModel = mvChoosePhotoScene2.getMChooseMediaViewModel();
        if (mChooseMediaViewModel != null) {
            MvChoosePhotoScene mvChoosePhotoScene3 = this.LIZIZ;
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mvChoosePhotoScene3), null, null, new MvChoosePhotoScene$initChooseListener$imageChooseListener$1$onSelectedImageCountChanged$1$1(mChooseMediaViewModel, mvChoosePhotoScene3.lastPhotoCount + mvChoosePhotoScene3.lastVideoCount, null), 3, null);
        }
        Function1<? super Integer, Unit> function1 = this.LIZIZ.onImageCountChanged;
        if (function1 != null) {
            if (list != null) {
                size2 = list.size();
            }
            function1.invoke(Integer.valueOf(size2));
        }
        this.LIZIZ.updatePreviewBtnState();
    }
}
