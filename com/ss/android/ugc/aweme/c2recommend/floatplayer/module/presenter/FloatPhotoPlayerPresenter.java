package com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter;

import X.C09DR;
import X.C1656820t6j;
import X.C1682630tmM;
import X.C1682640tmN;
import X.C1684210tou;
import X.C1685790trS;
import X.C20106213ez;
import X.C21629519e6;
import X.C507890JpA;
import X.InterfaceC1684230tow;
import X.InterfaceC1685040tqF;
import X.InterfaceC1689750txq;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.FloatPhotoPlayerPresenter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.C2FloatWindowUtil;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FloatPhotoPlayerPresenter extends AbsFloatWindowPresenter {
    public boolean e;
    public CommonHorizonView f;
    public CommonHorizonConfig g;
    public InterfaceC1684230tow i;
    public C20106213ez j;
    public boolean l;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 144));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 171));

    public final void Y() {
        getQuery().find(R.id.cw__res_0x7f0a1738).gone();
        getQuery().find(R.id.s___res_0x7f0a7f29).visible();
    }

    public final void showCover() {
        getQuery().find(R.id.cw__res_0x7f0a1738).visible();
        getQuery().find(R.id.s___res_0x7f0a7f29).gone();
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void W() {
        super.W();
        U().c.observe(getQContext().lifecycleOwner(), new C507890JpA(new ALambdaS917S0100000_33(this, 162)));
        U().b.observe(getQContext().lifecycleOwner(), new C507890JpA(new ALambdaS917S0100000_33(this, 163)));
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void V() {
        FragmentActivity activity;
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        commonHorizonParams.setFragment(getQContext().getUiManager().getFragment());
        commonHorizonParams.setLifecycleOwner(commonHorizonParams.getFragment());
        Fragment fragment = commonHorizonParams.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        commonHorizonParams.LIZIZ = activity;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.autoPlay(false);
        builder.enableLoopPlay(false);
        builder.dragEnabled(false);
        builder.outDragEnabled(false);
        builder.scaleType(HorizonScaleType.AUTO_MODE);
        builder.showInnerProgressBar(false);
        builder.disableTouch(true);
        builder.enterFrom(HorizonEnterFrom.C2_FEED_PIP);
        builder.muteVideo(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(64));
        this.g = commonHorizonConfigBuild;
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        CommonHorizonView commonHorizonView = new CommonHorizonView((ViewGroup) this.h.getValue(), commonHorizonParams);
        commonHorizonView.setIsSelected(true);
        this.f = commonHorizonView;
        commonHorizonView.r = new C1656820t6j() { // from class: X.0t6k
        };
        commonHorizonView.addProgressCallback(new C1682630tmM() { // from class: X.0tmL
            @Override // com.bytedance.android.horizon.progress.IProgressCallback
            public final void onPlayCompleted(int i) {
                int size;
                List<ImageUrlStruct> list;
                Aweme aweme = this.a.b;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i >= size - 1) {
                    FloatPhotoPlayerPresenter floatPhotoPlayerPresenter = this.a;
                    C1682640tmN c1682640tmN = floatPhotoPlayerPresenter.a;
                    if (c1682640tmN != null) {
                        c1682640tmN.LIZIZ = true;
                    }
                    floatPhotoPlayerPresenter.U().b.setValue(new C1682660tmP(false, this.a.b, "reason_play_completed"));
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String nickname;
        C09DR player;
        User author;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.b;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" stop loop");
        StringBuilderCache.release(sb);
        CommonHorizonView commonHorizonView = this.f;
        if (commonHorizonView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView = null;
        }
        commonHorizonView.stopLoop();
        InterfaceC1684230tow interfaceC1684230tow = this.i;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.pause();
        }
        this.e = false;
        CommonHorizonView commonHorizonView2 = this.f;
        if (commonHorizonView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView2 = null;
        }
        commonHorizonView2.bind(new CommonHorizonModel(null, null, 6));
        CommonHorizonView commonHorizonView3 = this.f;
        if (commonHorizonView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView3 = null;
        }
        commonHorizonView3.unbind();
        InterfaceC1684230tow interfaceC1684230tow2 = this.i;
        if (interfaceC1684230tow2 != null) {
            if (this.l) {
                C09DR player2 = interfaceC1684230tow2.getPlayer();
                if (player2 != null) {
                    player2.execCommand(new C1685790trS(true));
                }
                this.l = false;
            }
            InterfaceC1684230tow interfaceC1684230tow3 = this.i;
            Intrinsics.checkNotNull(interfaceC1684230tow3);
            interfaceC1684230tow3.release();
            this.i = null;
            this.j = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.c2recommend.floatplayer.module.presenter.AbsFloatWindowPresenter
    public final void X(C1682640tmN awemeInfo) {
        C09DR player;
        Integer num;
        Intrinsics.checkNotNullParameter(awemeInfo, "awemeInfo");
        if (awemeInfo.LIZIZ) {
            showCover();
            return;
        }
        CommonHorizonConfig commonHorizonConfig = this.g;
        CommonHorizonView commonHorizonView = null;
        if (commonHorizonConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonConfig");
            commonHorizonConfig = null;
        }
        commonHorizonConfig.LJII = false;
        commonHorizonConfig.LJIILLIIL = awemeInfo.LJ;
        commonHorizonConfig.LJIILL = awemeInfo.LIZLLL;
        CommonHorizonView commonHorizonView2 = this.f;
        if (commonHorizonView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView2 = null;
        }
        CommonHorizonConfig commonHorizonConfig2 = this.g;
        if (commonHorizonConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonConfig");
            commonHorizonConfig2 = null;
        }
        commonHorizonView2.setConfig(commonHorizonConfig2);
        CommonHorizonView commonHorizonView3 = this.f;
        if (commonHorizonView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView3 = null;
        }
        commonHorizonView3.setVideoMute(awemeInfo.LIZJ);
        CommonHorizonView commonHorizonView4 = this.f;
        if (commonHorizonView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
            commonHorizonView4 = null;
        }
        commonHorizonView4.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tLJ
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                IFeedViewHolder iFeedViewHolderHK;
                IFeedSlidesPhotosVM feedSlidesPhotosVM;
                C1657820t8L c1657820t8LBh0;
                ICommonHorizonView iCommonHorizonView;
                InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.a.k.getValue();
                if (interfaceC1682730tmW != null && (iFeedViewHolderHK = interfaceC1682730tmW.HK()) != null && (feedSlidesPhotosVM = iFeedViewHolderHK.getFeedSlidesPhotosVM()) != null && (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) != null && (iCommonHorizonView = (ICommonHorizonView) c1657820t8LBh0.getValue()) != null) {
                    iCommonHorizonView.setCurrentPosition(i, false, 0L);
                }
            }
        });
        CommonHorizonView commonHorizonView5 = this.f;
        if (commonHorizonView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commonHorizonView");
        } else {
            commonHorizonView = commonHorizonView5;
        }
        commonHorizonView.bind(new CommonHorizonModel(this.b, AFLambdaS391S0000000_33.get$arr$(65), 4));
        Lazy lazy = C2FloatWindowUtil.LIZ;
        Aweme aweme = awemeInfo.LIZ;
        if ((aweme == null || !C21629519e6.LJJJIL(aweme) || (aweme.getMusic() != null && ((num = aweme.noSelectedMusic) == null || num.intValue() != 1))) && !awemeInfo.LIZIZ && !awemeInfo.LIZJ) {
            DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.C2FEED);
            builderDSL.LJFF(new ALambdaS917S0100000_33(this, 164));
            this.i = C1684210tou.LIZLLL(builderDSL.LIZJ());
            this.j = InterfaceC1685040tqF.LIZIZ.LIZIZ(awemeInfo.LIZ, AFLambdaS391S0000000_33.get$arr$(66));
            InterfaceC1684230tow interfaceC1684230tow = this.i;
            if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y5M
                    @Override // X.InterfaceC1689750txq
                    public final void LJIILL() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LJIJ() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LJJZZIII(boolean z) {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LJLLJ(float f) {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LJLLLLLL(float f, int i) {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void O0(BarrageMaskData barrageMaskData) {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void X0() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void j1() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void jr(int i, long j) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(boolean z) {
                        OnUIPlayListener.CC.$default$onBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(boolean z) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPause() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompleted(String str, int i) {
                        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPause(String str) {
                        OnUIPlayListener.CC.$default$onPlayPause(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepare(String str) {
                        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepared(String str) {
                        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(float f) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayRelease(String str) {
                        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPlayStop() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, boolean z) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPreRenderReady(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPrepared() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPreparing() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onRenderFirstFrame() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onReplay() {
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onResume() {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSpeedChanged(String str, float f) {
                        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void onPlayCompleted() {
                        Aweme aweme2 = this.a.b;
                        C2Scene c2Scene = C2Scene.HOMEPAGE_SQUARE;
                        String aid = null;
                        C1693360u3f.LJIIJ(c2Scene.getValue(), aweme2, null, 0L);
                        String value = c2Scene.getValue();
                        Aweme aweme3 = this.a.b;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        }
                        C1693360u3f.LJIIIIZZ(value, aid);
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void Ya(DPlayerState newState) {
                        Intrinsics.checkNotNullParameter(newState, "newState");
                    }

                    @Override // X.InterfaceC1689750txq
                    public final void LLILZ(long j, long j2) {
                        Aweme aweme2 = this.a.b;
                        C2Scene c2Scene = C2Scene.HOMEPAGE_SQUARE;
                        String aid = null;
                        C1693360u3f.LJIIJ(c2Scene.getValue(), aweme2, null, j);
                        String value = c2Scene.getValue();
                        Aweme aweme3 = this.a.b;
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        }
                        C1693360u3f.LJIIIIZZ(value, aid);
                    }
                });
            }
        }
        Y();
    }
}
