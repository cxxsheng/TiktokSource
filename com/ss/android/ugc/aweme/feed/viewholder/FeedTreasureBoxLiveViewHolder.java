package com.ss.android.ugc.aweme.feed.viewholder;

import X.AbstractC922680a0d;
import X.C0ZP4;
import X.C0ZT5;
import X.C1295704vQ;
import X.C14HE;
import X.C1743760vMx;
import X.C1EWD;
import X.C2354571GzU;
import X.C620150ODy;
import X.C903750ZQs;
import X.C909400ZfD;
import X.C920003bv;
import X.C921650Zyy;
import X.C923160a1P;
import X.C927960a99;
import X.C927980a9B;
import X.C928000a9D;
import X.C928010a9E;
import X.C928020a9F;
import X.InterfaceC19890912lM;
import Y.ACListenerS40S0100000_2;
import Y.AFunctionS455S0100000_22;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.GrowthTask;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.RollingCoinNumber;
import com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder;
import com.ss.android.ugc.aweme.feed.viewholder.StyleAB;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.LiveFeedType;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.common.alphavideo.AlphaVideoView;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntRange;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class FeedTreasureBoxLiveViewHolder extends BaseFeedViewHolder implements IFeedPlayerView {
    public final VideoViewHolderProducerParams h;
    public final ViewGroup i;
    public Aweme j;
    public Room k;
    public GrowthTask l;

    /* renamed from: m, reason: collision with root package name */
    public StyleAB f10122m;
    public LivePlatformPlayer n;
    public boolean o;
    public String p;
    public boolean q;
    public Animator r;
    public final CompositeDisposable s;

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getAwemeType() {
        return 70;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final int getContentType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final IFeedPlayerView getFeedPlayerView() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ InterfaceC19890912lM getInfoHudViewHolder() {
        return IFeedPlayerView.CC.$default$getInfoHudViewHolder(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ View getLivePlayerView() {
        return IFeedPlayerView.CC.$default$getLivePlayerView(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* bridge */ /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* bridge */ /* synthetic */ View getVideoView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Integer getVideoViewBackGroundColor() {
        return IFeedPlayerView.CC.$default$getVideoViewBackGroundColor(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final int getViewHolderType() {
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ Boolean isCopyRightLongVideoAndNeedShowBackground(Aweme aweme) {
        return Boolean.FALSE;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final boolean isTextureAvailable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void makeTexturePaused(boolean z) {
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IFeedPlayerView.CC.$default$onBuffering(this, z);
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
        IFeedPlayerView.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ void onFeedResumePlay() {
        IFeedPlayerView.CC.$default$onFeedResumePlay(this);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        IFeedPlayerView.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        IFeedPlayerView.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        IFeedPlayerView.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IFeedPlayerView.CC.$default$onPlayFailed(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IFeedPlayerView.CC.$default$onPlayProgressChange(this, f);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IFeedPlayerView.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IFeedPlayerView.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        IFeedPlayerView.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IFeedPlayerView.CC.$default$onRetryOnError(this, mediaError);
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

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final /* synthetic */ void setResumePlay(boolean z) {
        IFeedPlayerView.CC.$default$setResumePlay(this, true);
    }

    @Override // X.InterfaceC1654930t3g
    public final void doAdaptation() {
        LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Aweme getAweme() {
        return this.j;
    }

    public final AlphaVideoView LJIIZILJ() {
        return (AlphaVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.aku);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final Context getContext() {
        return this.h.LIZLLL.getContextP();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onPause() {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onPause");
        LJJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onResume() {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onResume");
        LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderUnSelected() {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onViewHolderUnSelected");
        LJJ();
    }

    public final void LJIILIIL() {
        int iLJFF;
        int i = C14HE.LJIIL;
        boolean z = !C920003bv.LIZ.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adaptFullscreen isFullScreen=");
        sb.append(z);
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.i;
        if (z) {
            iLJFF = C14HE.LJFF(getContext());
        } else {
            iLJFF = 0;
        }
        viewGroup.setPadding(0, 0, 0, iLJFF);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.facebook.drawee.view.DraweeView] */
    public final void LJJ() {
        DraweeController controller;
        Animatable animatable;
        C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "pausePreview");
        this.o = true;
        LivePlatformPlayer livePlatformPlayer = this.n;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LIZ(false);
        }
        C2354571GzU c2354571GzU = LJIIZILJ().a;
        if (c2354571GzU != null) {
            c2354571GzU.pause();
        }
        Animator animator = this.r;
        if (animator != null) {
            animator.pause();
        }
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.d42);
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != 0 && (controller = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.View, com.facebook.drawee.view.DraweeView] */
    public final void LJJIFFI() {
        DraweeController controller;
        Animatable animatable;
        C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "resumePreview");
        this.o = false;
        LivePlatformPlayer livePlatformPlayer = this.n;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LIZLLL();
        }
        C2354571GzU c2354571GzU = LJIIZILJ().a;
        if (c2354571GzU != null) {
            c2354571GzU.resume();
        }
        Animator animator = this.r;
        if (animator != null) {
            animator.resume();
        }
        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.d42);
        if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != 0 && (controller = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.start();
        }
    }

    public final DataSource LJIJJLI() {
        String str = this.p;
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/v");
        sb.append(this.f10122m.getStyle());
        sb.append("_android/output.mp4");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("/v");
        sb2.append(this.f10122m.getStyle());
        sb2.append("_android/config.json");
        String strRelease2 = StringBuilderCache.release(sb2);
        AlphaVideoView alphaVideoViewLJIIZILJ = LJIIZILJ();
        C1743760vMx c1743760vMx = new C1743760vMx(strRelease, strRelease2);
        alphaVideoViewLJIIZILJ.getClass();
        return AlphaVideoView.LIZ(c1743760vMx, false);
    }

    public final void LJIL() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LJJJI();
            C928020a9F c928020a9F = C928020a9F.LIZ;
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.o99);
            Intrinsics.checkNotNullExpressionValue(frameLayout, "<get-livePlayerView>(...)");
            LivePlatformPlayer livePlatformPlayerLIZIZ = c928020a9F.LIZIZ(frameLayout, this.h.LJIIIIZZ, "live_cover", 70);
            livePlatformPlayerLIZIZ.LJJIFFI = new C0ZT5(true, 5);
            livePlatformPlayerLIZIZ.LIZJ(this.k, new C903750ZQs(C0ZP4.LIZ, null, null, false, false, false, null, false, 2046), null, null, false);
            this.n = livePlatformPlayerLIZIZ;
            return;
        }
        C1EWD.LIZJ(6, "FeedTreasureBoxLiveViewHolder", "failed to create player");
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void unBind() {
        C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "unBind");
        C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "stopPreview");
        this.s.clear();
        LivePlatformPlayer livePlatformPlayer = this.n;
        if (livePlatformPlayer != null) {
            livePlatformPlayer.LIZ(false);
        }
        C2354571GzU c2354571GzU = LJIIZILJ().a;
        if (c2354571GzU != null) {
            c2354571GzU.stop();
        }
        Animator animator = this.r;
        if (animator != null) {
            animator.cancel();
        }
        this.r = null;
        if (this.f10122m == StyleAB.AB_2) {
            ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.d42)).setImageURI((String) null);
        }
        this.j = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.i);
        LivePlatformPlayer livePlatformPlayer2 = this.n;
        if (livePlatformPlayer2 != null) {
            livePlatformPlayer2.LJIIJ();
        }
        this.n = null;
        AlphaVideoView alphaVideoViewLJIIZILJ = LJIIZILJ();
        if (alphaVideoViewLJIIZILJ != null) {
            alphaVideoViewLJIIZILJ.LIZJ();
        }
        this.q = false;
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderPause(int i) {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onHolderPause");
        LJJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder, com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onHolderResume(int i) {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onHolderResume");
        LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView
    public final void resumeFeedPlay(Aweme aweme) {
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "resumeFeedPlay");
        LJJIFFI();
    }

    public FeedTreasureBoxLiveViewHolder(VideoViewHolderProducerParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params;
        View view = params.LIZ;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        this.i = (ViewGroup) view;
        this.f10122m = StyleAB.AB_1;
        this.s = new CompositeDisposable();
    }

    public final void LJIILJJIL(boolean z) {
        Aweme aweme;
        Context context = getContext();
        if (context == null || (aweme = this.j) == null) {
            return;
        }
        LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
        liveLogParamLJFF.LIZ = "homepage_hot";
        liveLogParamLJFF.LIZIZ = "live_cell";
        liveLogParamLJFF.LJ = "click";
        liveLogParamLJFF.LIZJ("icon_name", "gem_task");
        liveLogParamLJFF.LIZJ("icon_position", "feed_card");
        LiveOuterService.LLLLLLIL().LLIIIJ();
        C921650Zyy.LIZ.LIZIZ("livesdk_gem_icon_click", liveLogParamLJFF);
        C923160a1P c923160a1P = new C923160a1P(context, aweme);
        String str = this.h.LJIIIIZZ;
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = str;
        abstractC922680a0d.LJFF = "live_cover";
        c923160a1P.LIZ(EntranceTag.TAG_FEED_PREVIEW);
        c923160a1P.LJ = true;
        c923160a1P.LIZIZ.LJIILL = LiveFeedType.TYPE_RECOMMEND;
        Bundle bundle = new Bundle();
        List<String> list = C909400ZfD.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("auto_open_task_panel_source", "feed_card");
        C909400ZfD.LJFF(bundle, jSONObject);
        bundle.putBoolean("live.intent.extra.FROM_CLICK_BUTTON", z);
        Bundle bundle2 = new Bundle();
        bundle2.putString("is_mission_card", ProfileManager.VERSION);
        C909400ZfD.LIZ(bundle, bundle2);
        c923160a1P.LIZIZ.LJII = bundle;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void onViewHolderSelected(int i) {
        int maxCoins;
        C2354571GzU playerController;
        C1EWD.LIZJ(4, "FeedTreasureBoxLiveViewHolder", "onViewHolderSelected");
        LJIILIIL();
        if (!this.q) {
            this.q = true;
            C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "startPreview");
            final AlphaVideoView alphaVideoViewLJIIZILJ = LJIIZILJ();
            this.o = false;
            this.p = GeckoUtils.getLiveAnywhereChannelPath("live_feed_treasure");
            StyleAB styleAB = this.f10122m;
            StyleAB styleAB2 = StyleAB.AB_2;
            if (styleAB != styleAB2) {
                LivePlatformPlayer livePlatformPlayer = this.n;
                if (livePlatformPlayer != null) {
                    livePlatformPlayer.LIZLLL();
                }
                DataSource dataSourceLJIJJLI = LJIJJLI();
                if (dataSourceLJIJJLI != null && (playerController = alphaVideoViewLJIIZILJ.getPlayerController()) != null) {
                    Intrinsics.checkNotNull(alphaVideoViewLJIIZILJ);
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.akv);
                    Intrinsics.checkNotNullExpressionValue(imageView, "<get-alphaPlayerViewReplacement>(...)");
                    playerController.h = new C927980a9B(alphaVideoViewLJIIZILJ, imageView);
                    playerController.LJII(dataSourceLJIJJLI, true);
                }
            }
            StyleAB styleAB3 = this.f10122m;
            if (styleAB3 == StyleAB.AB_3) {
                RollingCoinNumber rollingCoinNumber = (RollingCoinNumber) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.we4);
                Random.Default r2 = Random.Default;
                GrowthTask growthTask = this.l;
                if (growthTask != null) {
                    maxCoins = growthTask.getMaxCoins();
                } else {
                    maxCoins = 9999;
                }
                rollingCoinNumber.setTo(RandomKt.nextInt(r2, new IntRange(0, maxCoins)));
                Disposable disposableSubscribe = Observable.interval(rollingCoinNumber.getRollingDuration() + 300, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS455S0100000_22(new ALambdaS486S0200000_13(this, rollingCoinNumber, 36), 8)).subscribe();
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C928000a9D.LIZ(disposableSubscribe, this.s);
            } else if (styleAB3 == styleAB2) {
                LivePlatformPlayer livePlatformPlayer2 = this.n;
                if (livePlatformPlayer2 != null) {
                    livePlatformPlayer2.LIZLLL();
                }
                final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.yj9);
                final ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.j8l), alphaVideoViewLJIIZILJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.dm), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.akv), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.yj__res_0x7f0aa066));
                Iterator it = arrayListArrayListOf.iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    view.setAlpha(0.0f);
                    view.setVisibility(0);
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(alphaVideoViewLJIIZILJ, "translationY", -200.0f, 0.0f);
                objectAnimatorOfFloat.setStartDelay(2000L);
                objectAnimatorOfFloat.setDuration(500L);
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0a98
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        C2354571GzU playerController2;
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        if (animator.isRunning()) {
                            textView.setVisibility(8);
                            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.c36);
                            if (Build.VERSION.SDK_INT >= 31) {
                                frameLayout.setRenderEffect(RenderEffect.createBlurEffect(10.0f, 10.0f, Shader.TileMode.CLAMP));
                            } else {
                                frameLayout.setVisibility(4);
                            }
                            Iterator it2 = arrayListArrayListOf.iterator();
                            while (it2.hasNext()) {
                                ObjectAnimator.ofFloat(it2.next(), "alpha", 0.0f, 1.0f).setDuration(500L).start();
                            }
                            DataSource dataSourceLJIJJLI2 = this.LJIJJLI();
                            if (dataSourceLJIJJLI2 != null && (playerController2 = alphaVideoViewLJIIZILJ.getPlayerController()) != null) {
                                FeedTreasureBoxLiveViewHolder feedTreasureBoxLiveViewHolder = this;
                                Intrinsics.checkNotNull(alphaVideoViewLJIIZILJ);
                                AlphaVideoView alphaVideoView = alphaVideoViewLJIIZILJ;
                                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.akv);
                                Intrinsics.checkNotNullExpressionValue(imageView2, "access$getAlphaPlayerViewReplacement(...)");
                                feedTreasureBoxLiveViewHolder.getClass();
                                playerController2.h = new C927980a9B(alphaVideoView, imageView2);
                                playerController2.LJII(dataSourceLJIJJLI2, true);
                            }
                        }
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0a9A
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        FeedTreasureBoxLiveViewHolder feedTreasureBoxLiveViewHolder = this.a;
                        String str = feedTreasureBoxLiveViewHolder.p;
                        if (str != null) {
                            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedTreasureBoxLiveViewHolder.i, R.id.d42);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(str);
                            sb.append("/numbers_android.webp");
                            FrescoHelper.LIZ(simpleDraweeView, StringBuilderCache.release(sb));
                        }
                        this.a.r = null;
                    }
                });
                this.r = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
            }
        } else {
            LJJIFFI();
        }
        Aweme aweme = this.j;
        if (aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = this.h.LJIIIIZZ;
            liveLogParamLJFF.LIZIZ = "live_cover";
            liveLogParamLJFF.LJ = "click";
            liveLogParamLJFF.LIZJ("is_mission_card", ProfileManager.VERSION);
            LiveOuterService.LLLLLLIL().LLIIIJ();
            C921650Zyy c921650Zyy = C921650Zyy.LIZ;
            c921650Zyy.LIZJ(liveLogParamLJFF);
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                LiveLogParam liveLogParamLJFF2 = LiveLogParamUtilKt.LJFF(aweme2);
                liveLogParamLJFF2.LIZ = "homepage_hot";
                liveLogParamLJFF2.LIZIZ = "live_cell";
                liveLogParamLJFF2.LJ = "click";
                liveLogParamLJFF2.LIZJ("icon_name", "gem_task");
                liveLogParamLJFF2.LIZJ("icon_position", "feed_card");
                LiveOuterService.LLLLLLIL().LLIIIJ();
                c921650Zyy.LIZIZ("livesdk_gem_icon_show", liveLogParamLJFF2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder
    public final void bind(Aweme aweme) {
        GrowthTask growthTask;
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1EWD.LIZJ(5, "FeedTreasureBoxLiveViewHolder", "bind");
        Context context = getContext();
        if (context == null) {
            C1EWD.LIZJ(6, "FeedTreasureBoxLiveViewHolder", "context is null");
            return;
        }
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ == null) {
            C1EWD.LIZJ(6, "FeedTreasureBoxLiveViewHolder", "not a live aweme");
            return;
        }
        PreviewExposeData previewExposeData = roomLIZ.exposeData;
        if (previewExposeData != null && (growthTask = previewExposeData.getGrowthTask()) != null) {
            StyleAB styleAB = C928000a9D.LIZ;
            if (styleAB == null) {
                C928010a9E c928010a9E = StyleAB.Companion;
                int style = growthTask.getStyle();
                c928010a9E.getClass();
                if (style != 1) {
                    if (style != 2) {
                        styleAB = StyleAB.AB_3;
                    } else {
                        styleAB = StyleAB.AB_2;
                    }
                } else {
                    styleAB = StyleAB.AB_1;
                }
            }
            this.f10122m = styleAB;
            this.k = roomLIZ;
            this.j = aweme;
            this.l = growthTask;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            StyleAB styleAB2 = this.f10122m;
            int[] iArr = C927960a99.LIZ;
            int i2 = iArr[styleAB2.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        i = R.layout.__res_0x7f0d2211;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = R.layout.__res_0x7f0d2210;
                }
            } else {
                i = R.layout.__res_0x7f0d220f;
            }
            this.i.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, this.i, false));
            if (AwemeAdRankUtilsKt.isLocalTest()) {
                RadioGroup radioGroup = new RadioGroup(getContext());
                radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0a9C
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                        StyleAB styleAB3;
                        if (i3 == Integer.MAX_VALUE) {
                            styleAB3 = null;
                        } else {
                            StyleAB.Companion.getClass();
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    styleAB3 = StyleAB.AB_3;
                                } else {
                                    styleAB3 = StyleAB.AB_2;
                                }
                            } else {
                                styleAB3 = StyleAB.AB_1;
                            }
                        }
                        C928000a9D.LIZ = styleAB3;
                    }
                });
                RadioButton radioButton = new RadioButton(getContext());
                radioButton.setId(StyleAB.AB_1.getStyle());
                SceneContextHookUtil.setViewInvokePoint(radioButton, "com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder.addStyleSwitcher()");
                radioButton.setText("style 1");
                radioGroup.addView(radioButton);
                RadioButton radioButton2 = new RadioButton(getContext());
                radioButton2.setId(StyleAB.AB_2.getStyle());
                SceneContextHookUtil.setViewInvokePoint(radioButton2, "com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder.addStyleSwitcher()");
                radioButton2.setText("style 2");
                radioGroup.addView(radioButton2);
                RadioButton radioButton3 = new RadioButton(getContext());
                radioButton3.setId(StyleAB.AB_3.getStyle());
                SceneContextHookUtil.setViewInvokePoint(radioButton3, "com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder.addStyleSwitcher()");
                radioButton3.setText("style 3");
                radioGroup.addView(radioButton3);
                RadioButton radioButton4 = new RadioButton(getContext());
                int style2 = UserPublishActiveness.INVALID_VALUE;
                radioButton4.setId(UserPublishActiveness.INVALID_VALUE);
                SceneContextHookUtil.setViewInvokePoint(radioButton4, "com.ss.android.ugc.aweme.feed.viewholder.FeedTreasureBoxLiveViewHolder.addStyleSwitcher()");
                radioButton4.setText("清除mock");
                radioGroup.addView(radioButton4);
                StyleAB styleAB3 = C928000a9D.LIZ;
                if (styleAB3 != null) {
                    style2 = styleAB3.getStyle();
                }
                radioGroup.check(style2);
                ViewGroup viewGroup = this.i;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = CameraPositionSearchWaitTime.DEFAULT;
                viewGroup.addView(radioGroup, layoutParams);
            }
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
            if (fragmentActivityLIZIZ == null) {
                C1EWD.LIZJ(6, "FeedTreasureBoxLiveViewHolder", "failed to get FragmentActivity");
            } else {
                AlphaVideoView alphaVideoViewLJIIZILJ = LJIIZILJ();
                alphaVideoViewLJIIZILJ.getClass();
                alphaVideoViewLJIIZILJ.LIZIZ(fragmentActivityLIZIZ, fragmentActivityLIZIZ);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.dm)).setText(growthTask.getMainText());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.uvg);
            if (textView != null) {
                textView.setText(growthTask.getSubText());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.qd6), new ACListenerS40S0100000_2(this, 2157));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS40S0100000_2(this, 2158));
            int i3 = iArr[this.f10122m.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.qd6)).setText("去直播间取金币");
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                LJIL();
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.qd6)).setText("开宝箱领金币");
                return;
            }
            LJIL();
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.dm)).setText(growthTask.getMainText());
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.uvg);
            if (textView2 != null) {
                textView2.setText("每个都有金币");
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.zdd);
            if (textView3 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("开宝箱最高+");
                sb.append(growthTask.getMaxCoins());
                textView3.setText(StringBuilderCache.release(sb));
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.i, R.id.qd6)).setText("去直播间开宝箱");
            return;
        }
        C1EWD.LIZJ(6, "FeedTreasureBoxLiveViewHolder", "growth task is null");
    }
}
