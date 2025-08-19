package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player;

import X.C1072130dtg;
import X.C1072200dtn;
import X.C1656760t6d;
import X.C1660490tCe;
import X.C1660790tD8;
import X.C1662330tFc;
import X.C1662550tFy;
import X.C1663080tGp;
import X.C1665120tK7;
import X.C506620Jn7;
import X.InterfaceC1306230jzG;
import X.InterfaceC1662920tGZ;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.bytedance.ies.ugc.aweme.photos.ui.SlideLeftFrameLayout;
import com.bytedance.ies.ugc.aweme.slides.minidetail.widget.ContainerSizeCalculator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes28.dex */
public final class HorizonPhotosPlayPresenter extends BasePlayPresenter implements IPlayerContext {
    public static final float B = DuxUnitExtensionKt.dp2px(40.0f);
    public boolean A;
    public final boolean n;
    public ViewGroup o;
    public CommonHorizonView p;
    public SlideLeftFrameLayout q;
    public final Lazy r = CommonUtilsKt.LJJIIZ(new ALambdaS864S0100000_33(this, 74));
    public final OwnerViewModelLazy s = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS864S0100000_33(this, 75), null);

    /* renamed from: t, reason: collision with root package name */
    public final ContainerSizeCalculator f7753t = new ContainerSizeCalculator();
    public Size u = new Size(0, 0);
    public CommonHorizonParams v;
    public CommonHorizonConfig w;
    public boolean x;
    public boolean y;
    public boolean z;

    @Override // X.AbstractC1077990e38
    public final boolean LJJIIJ() {
        return true;
    }

    public final C1072130dtg LJJJJZ() {
        return LJJJJIZL().g;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LifecycleOwner getLifeCycleOwner() {
        return getOwner();
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final LiveData<MusicProgressParams> getProgressLiveData() {
        return LJJJJ().h;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isInFastSpeedMode() {
        return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        this.o = (ViewGroup) LJJII(R.id.tbe);
        LJJJJI().h.LIZLLL(getOwner(), new C506620Jn7(new ALambdaS917S0100000_33(this, 64)));
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
    public final boolean isPlaying() {
        if (LJJIJL().getKeepPause() && C1660490tCe.LJIIJJI(LJJJI())) {
            return Intrinsics.areEqual(LJJJJIZL().a.getValue(), Boolean.FALSE);
        }
        return LJJJJIZL().c;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        View view;
        CommonHorizonView commonHorizonView = null;
        this.f7752m = null;
        CommonHorizonView commonHorizonView2 = this.p;
        if (commonHorizonView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView2 = null;
        }
        commonHorizonView2.stopLoop();
        if (this.y) {
            LJJJLIIL("pause_play");
        }
        LJJJLZIJ();
        CommonHorizonView commonHorizonView3 = this.p;
        if (commonHorizonView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
        } else {
            commonHorizonView = commonHorizonView3;
        }
        commonHorizonView.unbind();
        this.x = false;
        this.y = false;
        LJJJJ().i = 0;
        SlideLeftFrameLayout slideLeftFrameLayout = this.q;
        if (slideLeftFrameLayout != null && (view = slideLeftFrameLayout.a) != null && view.getTranslationX() != 0.0f) {
            view.setTranslationX(0.0f);
        }
    }

    public final void LJJJJZI() {
        CommonHorizonView commonHorizonView = null;
        if (!LJJIJL().getKeepPause()) {
            Aweme awemeLJJJI = LJJJI();
            CommonHorizonView commonHorizonView2 = this.p;
            if (commonHorizonView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
                commonHorizonView2 = null;
            }
            if (C1660490tCe.LJFF(awemeLJJJI, commonHorizonView2.getCurrentPosition())) {
                CommonHorizonView commonHorizonView3 = this.p;
                if (commonHorizonView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photosView");
                    commonHorizonView3 = null;
                }
                commonHorizonView3.startSingleLoop();
            }
        }
        if (this.x) {
            return;
        }
        if (this.n) {
            CommonHorizonView commonHorizonView4 = this.p;
            if (commonHorizonView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
                commonHorizonView4 = null;
            }
            commonHorizonView4.horizonItemViewModel.f = false;
        }
        CommonHorizonView commonHorizonView5 = this.p;
        if (commonHorizonView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
        } else {
            commonHorizonView = commonHorizonView5;
        }
        commonHorizonView.initialLoop();
        this.x = true;
    }

    public final void LJJJLZIJ() {
        String playerKey;
        InterfaceC1662920tGZ interfaceC1662920tGZ;
        ISimPlayer.IVideoInfoProvider iVideoInfoProviderLJI;
        if (this.z && this.A && (playerKey = LJJIJL().getPlayerKey()) != null && playerKey.length() != 0) {
            CommonHorizonView commonHorizonView = null;
            if (0 == 0 && (interfaceC1662920tGZ = C1665120tK7.LJIIIIZZ.get(playerKey)) != null) {
                CommonHorizonView commonHorizonView2 = this.p;
                if (commonHorizonView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photosView");
                    commonHorizonView2 = null;
                }
                long currentVideoPosition = commonHorizonView2.getCurrentVideoPosition();
                CommonHorizonView commonHorizonView3 = this.p;
                if (commonHorizonView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photosView");
                } else {
                    commonHorizonView = commonHorizonView3;
                }
                InterfaceC1306230jzG playStateInfo = commonHorizonView.getPlayStateInfo();
                if (playStateInfo != null && (iVideoInfoProviderLJI = playStateInfo.LJI()) != null) {
                    long duration = iVideoInfoProviderLJI.getDuration();
                    if (duration != 0) {
                        interfaceC1662920tGZ.LIZIZ((currentVideoPosition / duration) * 100);
                    }
                }
            }
        }
    }

    public final void LJJJJLL() {
        CommonHorizonView commonHorizonView = this.p;
        CommonHorizonView commonHorizonView2 = null;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView = null;
        }
        commonHorizonView.horizonItemViewModel.f = true;
        CommonHorizonView commonHorizonView3 = this.p;
        if (commonHorizonView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView3 = null;
        }
        if (commonHorizonView3.isPaused()) {
            Aweme awemeLJJJI = LJJJI();
            CommonHorizonView commonHorizonView4 = this.p;
            if (commonHorizonView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
                commonHorizonView4 = null;
            }
            if (C1660490tCe.LJFF(awemeLJJJI, commonHorizonView4.getCurrentPosition())) {
                CommonHorizonView commonHorizonView5 = this.p;
                if (commonHorizonView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photosView");
                    commonHorizonView5 = null;
                }
                if (commonHorizonView5.isStoppedByDrag()) {
                    if (this.y) {
                        CommonHorizonView commonHorizonView6 = this.p;
                        if (commonHorizonView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("photosView");
                            commonHorizonView6 = null;
                        }
                        if (!commonHorizonView6.isSingleLooping()) {
                            return;
                        }
                    }
                    this.y = true;
                    CommonHorizonView commonHorizonView7 = this.p;
                    if (commonHorizonView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("photosView");
                    } else {
                        commonHorizonView2 = commonHorizonView7;
                    }
                    commonHorizonView2.restartLoop();
                    LJJJLIIL("resume_play");
                    return;
                }
            }
            if (this.y) {
                CommonHorizonView commonHorizonView8 = this.p;
                if (commonHorizonView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("photosView");
                    commonHorizonView8 = null;
                }
                if (!commonHorizonView8.isSingleLooping()) {
                    return;
                }
            }
            this.y = true;
            CommonHorizonView commonHorizonView9 = this.p;
            if (commonHorizonView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
            } else {
                commonHorizonView2 = commonHorizonView9;
            }
            commonHorizonView2.resumeLoop();
            LJJJLIIL("resume_play");
            return;
        }
        if (this.y) {
            CommonHorizonView commonHorizonView10 = this.p;
            if (commonHorizonView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
                commonHorizonView10 = null;
            }
            if (!commonHorizonView10.isSingleLooping()) {
                return;
            }
        }
        this.y = true;
        CommonHorizonView commonHorizonView11 = this.p;
        if (commonHorizonView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView11 = null;
        }
        IPlayController.DefaultImpls.startLoop$default(commonHorizonView11, false, 1, null);
        LJJJLIIL("resume_play");
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x05de  */
    @Override // X.AbstractC1077990e38
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 1522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.HorizonPhotosPlayPresenter.LJJIIJZLJL():void");
    }

    public final void LJJJLIIL(String str) {
        C1072200dtn c1072200dtnLJJJJIZL = LJJJJIZL();
        PlayStateEvent playStateEvent = new PlayStateEvent(LJJJI().getAid(), str);
        c1072200dtnLJJJJIZL.getClass();
        c1072200dtnLJJJJIZL.e = Intrinsics.areEqual(playStateEvent.LIZIZ, "resume_play");
    }

    public HorizonPhotosPlayPresenter(boolean z) {
        this.n = z;
    }

    public static Object LJJJLL(C1662550tFy c1662550tFy) {
        CommonHorizonStruct commonHorizonStruct;
        HorizonStruct horizonStruct = null;
        if (c1662550tFy != null) {
            horizonStruct = c1662550tFy.LIZIZ;
        }
        if ((horizonStruct instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) horizonStruct) != null) {
            C1660790tD8 videoModel = commonHorizonStruct.getVideoModel();
            if (videoModel != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vid: ");
                sb.append(videoModel.LIZIZ.getKey());
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    return strRelease;
                }
            }
            C1662330tFc photoModel = commonHorizonStruct.getPhotoModel();
            if (photoModel != null) {
                return photoModel;
            }
        }
        return "null";
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.BasePlayPresenter
    public final boolean LJJJJL(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!this.y) {
            return false;
        }
        this.y = false;
        CommonHorizonView commonHorizonView = this.p;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView = null;
        }
        commonHorizonView.pauseLoop();
        LJJJLIIL("pause_play");
        if (Intrinsics.areEqual(trigger, "mute_view") || Intrinsics.areEqual(trigger, "pinch_mute_view")) {
            LJJJJIZL().d = Boolean.FALSE;
            return true;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPhotoSelectedEvent(C1656760t6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event.LJFF || event.LJI) && TextUtils.equals(event.LIZIZ, LJJJI().getAid()) && TextUtils.equals(event.LIZ, LJJIJL().getEventType())) {
            CommonHorizonView commonHorizonView = this.p;
            CommonHorizonView commonHorizonView2 = null;
            if (commonHorizonView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
                commonHorizonView = null;
            }
            commonHorizonView.setCurrentPosition(event.LIZJ, false, 0L);
            CommonHorizonView commonHorizonView3 = this.p;
            if (commonHorizonView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
            } else {
                commonHorizonView2 = commonHorizonView3;
            }
            commonHorizonView2.onDragByUser();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.BasePlayPresenter
    public final boolean LJJJJLI(String trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        CommonHorizonView commonHorizonView = this.p;
        CommonHorizonView commonHorizonView2 = null;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("photosView");
            commonHorizonView = null;
        }
        if (commonHorizonView.isLooping()) {
            CommonHorizonView commonHorizonView3 = this.p;
            if (commonHorizonView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photosView");
            } else {
                commonHorizonView2 = commonHorizonView3;
            }
            if (commonHorizonView2.isSingleLooping()) {
                return false;
            }
        }
        if (!Intrinsics.areEqual(trigger, "mute_view") && !Intrinsics.areEqual(trigger, "pinch_mute_view")) {
            if (LJJJJIZL().d != null) {
                if (Intrinsics.areEqual(LJJJJIZL().d, Boolean.TRUE)) {
                    LJJJJLL();
                    return true;
                }
                LJJJJZI();
                return false;
            }
            if (!LJJIJL().getEnablePhotoAutoPlay()) {
                LJJJJZI();
                return false;
            }
            if (!LJJIJL().getStopByDrag()) {
                LJJJJLL();
                return true;
            }
            LJJJJZI();
            return false;
        }
        LJJJJLL();
        LJJJJIZL().d = Boolean.TRUE;
        return true;
    }
}
