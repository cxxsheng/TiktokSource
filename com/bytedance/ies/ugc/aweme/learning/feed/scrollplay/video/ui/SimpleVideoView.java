package com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.ui;

import X.AbstractC20184013rX;
import X.C0LOC;
import X.C0UX5;
import X.C0XNL;
import X.C0YVD;
import X.C0YWY;
import X.C105Y;
import X.C13S7;
import X.C1683800toF;
import X.C1AIS;
import X.C20184813rf;
import X.C878690YSi;
import X.InterfaceC20093313cu;
import X.InterfaceC20176413qJ;
import X.InterfaceC20176913qO;
import X.InterfaceC20182813rL;
import X.InterfaceC20182913rM;
import X.InterfaceC20184313ra;
import X.InterfaceC882380Ycj;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.learning.feed.scrollplay.video.VideoPlayUIListenerProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import defpackage.v2;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class SimpleVideoView extends KeepSurfaceTextureView implements InterfaceC20182913rM {
    public int g;
    public int h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public ScaleType l;

    /* renamed from: m, reason: collision with root package name */
    public String f7734m;
    public final Lazy n;

    public abstract C20184813rf LJFF();

    @Override // X.InterfaceC20176413qJ
    public final void LJJLJLI(int i) {
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final boolean S3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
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

    public /* synthetic */ void onPlayPrepare(String str) {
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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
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

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
    public final void yu() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes19.dex */
    public static final class ScaleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScaleType[] $VALUES;
        public static final ScaleType CENTER_CROP;
        public static final ScaleType FIT_CENTER;
        public final int type;

        public static EnumEntries<ScaleType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static ScaleType[] values() {
            return (ScaleType[]) $VALUES.clone();
        }

        static {
            ScaleType scaleType = new ScaleType("CENTER_CROP", 0, 0);
            CENTER_CROP = scaleType;
            ScaleType scaleType2 = new ScaleType("FIT_CENTER", 1, 1);
            FIT_CENTER = scaleType2;
            ScaleType[] scaleTypeArr = {scaleType, scaleType2};
            $VALUES = scaleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scaleTypeArr);
        }

        public static ScaleType valueOf(String str) {
            return (ScaleType) Enum.valueOf(ScaleType.class, str);
        }

        public ScaleType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final ScaleType getScaleType() {
        return this.l;
    }

    public final String getSourceId() {
        return this.f7734m;
    }

    private final InterfaceC882380Ycj getScrollPlayPage() {
        return getDataProvider().LIZ;
    }

    public final Aweme getAweme() {
        return getDataProvider().LIZLLL;
    }

    public final boolean getMute() {
        return getDataProvider().LJIIJJI;
    }

    public final IPlayerManager getPlayer() {
        return getDataProvider().LJIIL;
    }

    public final boolean getRepeat() {
        return getDataProvider().LJIIJ;
    }

    public final ScrollStateObserver getScrollStateObserver() {
        return getDataProvider().LJ;
    }

    private final InterfaceC20184313ra getScrollStateManager() {
        InterfaceC882380Ycj scrollPlayPage = getScrollPlayPage();
        if (scrollPlayPage != null) {
            return scrollPlayPage.de();
        }
        return null;
    }

    private final VideoSurfaceHolder getSurfaceHolder() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (VideoSurfaceHolder) value;
    }

    private final InterfaceC20176913qO getVideoSurfaceLifecycleListener() {
        return (InterfaceC20176913qO) this.j.getValue();
    }

    public long getCurrentProgress() {
        return getPlayVideoHelper().LIZLLL();
    }

    @Override // X.InterfaceC20183013rN
    public final AbstractC20184013rX getDataProvider() {
        return (AbstractC20184013rX) this.n.getValue();
    }

    public final VideoPlayUIListenerProxy getListenerProxy() {
        return (VideoPlayUIListenerProxy) getDataProvider().LJIILJJIL.getValue();
    }

    public final C0YWY getPlayVideoHelper() {
        return (C0YWY) this.k.getValue();
    }

    @Override // X.InterfaceC20184713re
    public final View LJJLIIIJLLLLLLLZ() {
        if (getDataProvider().LIZIZ == null) {
            getDataProvider().LIZIZ = this;
        }
        return getDataProvider().LIZIZ;
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIIZZ() {
        if (getDataProvider().LJI) {
            getDataProvider().LJI = false;
            getListenerProxy().yu();
        } else {
            LJIIIZ();
            getListenerProxy().LJIIIIZZ();
        }
    }

    public void LJII() {
        IPlayerManager player;
        InterfaceC20182813rL interfaceC20182813rLLJFF = getDataProvider().LJFF();
        if (interfaceC20182813rLLJFF != null) {
            player = interfaceC20182813rLLJFF.getPlayer();
        } else {
            player = null;
        }
        if (getPlayer() != null && player != null && !Intrinsics.areEqual(player, getPlayer())) {
            C105Y.LIZ(this, "playVideoInternal: current player is different from sharePlayer ");
            LJIIIZ();
            int i = C0YVD.LIZJ;
            C0LOC.LIZ.LIZIZ(getPlayer());
            getPlayVideoHelper().LJIILJJIL(null);
            setPlayer(null);
        }
        getDataProvider().LIZLLL();
        getPlayVideoHelper().LJIIJ();
        IPlayerManager player2 = getPlayer();
        if (player2 != null) {
            player2.startSamplePlayProgress();
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJJLIIIJLJLI() {
        if (!getListenerProxy().S3()) {
            return;
        }
        getListenerProxy().LJJLIIIJLJLI();
        getDataProvider().LJIIIIZZ(4);
        LJII();
        if (!C1683800toF.LIZ(getAweme()) && !getMute()) {
            getPlayVideoHelper().LJIILL();
        } else {
            getPlayVideoHelper().LJII();
        }
        InterfaceC882380Ycj scrollPlayPage = getScrollPlayPage();
        if (scrollPlayPage != null) {
            scrollPlayPage.Jy(getAweme());
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToWindow: {");
        sb.append(getDataProvider().LIZ());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        setAttached(true);
        InterfaceC20184313ra scrollStateManager = getScrollStateManager();
        if (scrollStateManager != null) {
            scrollStateManager.LIZLLL(getScrollStateObserver());
        }
        getListenerProxy().onViewAttachedToWindow(this);
        getListenerProxy().LJJLJLI(4);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow: {");
        sb.append(getDataProvider().LIZ());
        sb.append('}');
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        setAttached(false);
        InterfaceC20184313ra scrollStateManager = getScrollStateManager();
        if (scrollStateManager != null) {
            scrollStateManager.LIZIZ(getScrollStateObserver());
        }
        getListenerProxy().onViewDetachedFromWindow(this);
        getListenerProxy().LJJLJLI(3);
        C1AIS c1ais = getDataProvider().LJFF;
        if (c1ais != null) {
            c1ais.releaseMedia();
        }
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void releaseMedia() {
        long jLIZLLL;
        Aweme aweme = getAweme();
        if (aweme != null) {
            LJIIIZ();
            getListenerProxy().onPausePlay(aweme.getAid());
            getListenerProxy().LJJLJLI(5);
            if (getPlayer() != null) {
                C13S7.LJ(aweme);
                int i = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(getPlayer());
                getPlayVideoHelper().LJIILJJIL(null);
                setPlayer(null);
            }
            AbstractC20184013rX dataProvider = getDataProvider();
            InterfaceC20182813rL interfaceC20182813rLLJFF = dataProvider.LJFF();
            if (interfaceC20182813rLLJFF != null) {
                jLIZLLL = interfaceC20182813rLLJFF.LIZLLL();
            } else {
                jLIZLLL = -1;
            }
            dataProvider.LJIILIIL = jLIZLLL;
            String shareId = dataProvider.LJ();
            Intrinsics.checkNotNullParameter(shareId, "shareId");
            Map<String, InterfaceC20182813rL> map = C0UX5.LIZ;
            if (!map.isEmpty()) {
                map.remove(shareId);
            }
            dataProvider.LJII();
        }
        getListenerProxy().releaseMedia();
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
    public final void LJIIIZ() {
        String sourceId;
        SimVideoUrlModel simVideoUrlModelLJJII;
        SimVideoUrlModel simVideoUrlModelLJJII2;
        if (getAweme() != null && this.f7734m != null) {
            IPlayerManager player = getPlayer();
            String sourceId2 = null;
            if (player != null && (simVideoUrlModelLJJII2 = player.LJJII()) != null) {
                sourceId = simVideoUrlModelLJJII2.getSourceId();
            } else {
                sourceId = null;
            }
            IPlayerManager iPlayerManager = getPlayVideoHelper().LJI;
            if (iPlayerManager != null && (simVideoUrlModelLJJII = iPlayerManager.LJJII()) != null) {
                sourceId2 = simVideoUrlModelLJJII.getSourceId();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pauseMedia: {");
            sb.append(getDataProvider().LIZ());
            sb.append("} sourceId=");
            sb.append(this.f7734m);
            sb.append(", playerSrcId=");
            sb.append(sourceId);
            sb.append(", playVideoHelperSrcId=");
            sb.append(sourceId2);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            if ((sourceId != null && !TextUtils.equals(this.f7734m, sourceId)) || !TextUtils.equals(sourceId2, this.f7734m) || ((PlayStatusHelper) getDataProvider().LJIIIZ.getValue()).LIZ == 3) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pauseMedia: {");
            sb2.append(getDataProvider().LIZ());
            sb2.append("} doPause");
            C105Y.LIZ(this, StringBuilderCache.release(sb2));
            getListenerProxy().LJIIIZ();
            getPlayVideoHelper().LJIIIIZZ();
            IPlayerManager player2 = getPlayer();
            if (player2 != null) {
                player2.stopSamplePlayProgress();
            }
        }
    }

    public final void setSourceId(String str) {
        this.f7734m = str;
    }

    private final void setAttached(boolean z) {
        getDataProvider().LIZJ = z;
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void setAweme(Aweme aweme) {
        getDataProvider().LIZLLL = aweme;
    }

    public final void setMute(boolean z) {
        getDataProvider().LJIIJJI = z;
    }

    public final void setPlayer(IPlayerManager iPlayerManager) {
        getDataProvider().LJIIL = iPlayerManager;
    }

    public final void setRepeat(boolean z) {
        getDataProvider().LJIIJ = z;
    }

    public final void setScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().LJ = scrollStateObserver;
    }

    public final void setScaleType(ScaleType value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.l = value;
        LJIIJJI(this.g, this.h);
    }

    public final void muteVideo(boolean z) {
        if (z) {
            getPlayVideoHelper().LJII();
        } else {
            getPlayVideoHelper().LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        getDataProvider().LJIIIIZZ(3);
        getListenerProxy().LJJLJLI(1);
        IPlayerManager player = getPlayer();
        if (player != null) {
            player.stopSamplePlayProgress();
        }
        setKeepScreenOn(false);
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        C1AIS c1ais;
        if (!getRepeat() && (c1ais = getDataProvider().LJFF) != null) {
            c1ais.LJIIIZ();
        }
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        this.f7734m = str;
        getDataProvider().LJIIIIZZ(1);
        getListenerProxy().LJJLJLI(2);
    }

    @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        this.f7734m = str;
        getDataProvider().LJIIIIZZ(2);
        getListenerProxy().LJJLJLI(0);
        IPlayerManager player = getPlayer();
        if (player != null) {
            player.startSamplePlayProgress();
        }
        setKeepScreenOn(true);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.f.scrollplay.vi.ui.SimpleVideoView", "com_bytedance_ies_ugc_aweme_learning_feed_scrollplay_video_ui_SimpleVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        LJIIJJI(i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        int i;
        VideoPlayUIListenerProxy listenerProxy = getListenerProxy();
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        listenerProxy.LJJLJLI(i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        getDataProvider().LJIIIIZZ(2);
        IPlayerManager player = getPlayer();
        if (player != null) {
            player.startSamplePlayProgress();
            player.setSpeed(1.0f);
        }
        setKeepScreenOn(true);
    }

    public final void LJIIJJI(int i, int i2) {
        Video video;
        Video video2;
        if (i > 0 && i2 > 0) {
            this.g = i;
            this.h = i2;
            ScaleType scaleType = this.l;
            Aweme aweme = getAweme();
            if (aweme != null && (video = aweme.getVideo()) != null) {
                int width = video.getWidth();
                Aweme aweme2 = getAweme();
                if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
                    int height = video2.getHeight();
                    if (width > 0 && height > 0) {
                        float f = height / width;
                        if (scaleType == ScaleType.CENTER_CROP) {
                            C878690YSi.LIZIZ(f, i, i2, this);
                            return;
                        }
                        float f2 = i2 / i;
                        float f3 = 1.0f;
                        float f4 = f / f2;
                        if (f2 <= f) {
                            f3 = f4;
                            f4 = 1.0f;
                        }
                        Matrix matrix = new Matrix();
                        matrix.setScale(f3, f4, i / 2, i2 / 2);
                        setTransform(matrix);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        LJIIJJI(i, i2);
        InterfaceC882380Ycj interfaceC882380Ycj = getDataProvider().LIZ;
        if (interfaceC882380Ycj != null && interfaceC882380Ycj.isActive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceAvailable: {");
            sb.append(getDataProvider().LIZ());
            sb.append("} scrollStateManager=");
            sb.append(getScrollStateManager());
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            InterfaceC20184313ra scrollStateManager = getScrollStateManager();
            if (scrollStateManager != null) {
                scrollStateManager.LIZLLL(getScrollStateObserver());
            }
            InterfaceC20184313ra scrollStateManager2 = getScrollStateManager();
            if (scrollStateManager2 != null) {
                scrollStateManager2.LIZJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 49));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 50));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 48));
        this.l = ScaleType.CENTER_CROP;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS871S0100000_40(this, 47));
        AbstractC20184013rX dataProvider = getDataProvider();
        final AbstractC20184013rX dataProvider2 = getDataProvider();
        dataProvider.LIZIZ(this, new InterfaceC20176413qJ(dataProvider2) { // from class: X.0Yci
            public final AbstractC20184013rX a;

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC20184713re
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.InterfaceC20176413qJ
            public final void LJJLJLI(int i2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i2) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i2);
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
            public final /* synthetic */ void onFrameAboutToBeRendered(int i2, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i2, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i2) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i2);
            }

            @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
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
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i2, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i2, jSONObject);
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

            @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "use onPlayPrepare")
            public final void onPreparePlay(String str) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // X.InterfaceC20176413qJ, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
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
            public final /* synthetic */ void onSeekStart(String str, int i2, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i2, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i2, int i3) {
            }

            @Override // X.InterfaceC20176413qJ, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i2, int i3) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i2, i3);
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
            public final void releaseMedia() {
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
            public final void yu() {
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, X.InterfaceC20184713re
            public final void LJJLIIIJLJLI() {
                C0Y1L.LIZIZ().LJ = false;
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK
            public final boolean S3() {
                Context context2;
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    InterfaceC882380Ycj interfaceC882380Ycj = this.a.LIZ;
                    if (interfaceC882380Ycj != null) {
                        context2 = interfaceC882380Ycj.getContext();
                    } else {
                        context2 = null;
                    }
                    DmtToast.makeNeutralToast(context2, R.string.network_unavailable).show();
                    return false;
                }
                AbstractC20184013rX abstractC20184013rX = this.a;
                if (!abstractC20184013rX.LIZJ) {
                    C105Y.LIZ(this, "playMediaCheck: is detached, abort play");
                    return false;
                }
                InterfaceC882380Ycj interfaceC882380Ycj2 = abstractC20184013rX.LIZ;
                if (interfaceC882380Ycj2 != null && interfaceC882380Ycj2.isActive()) {
                    return true;
                }
                C105Y.LIZ(this, "playMediaCheck: container is paused, abort play");
                return false;
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.InterfaceViewOnAttachStateChangeListenerC20176513qK, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            {
                Intrinsics.checkNotNullParameter(dataProvider2, "dataProvider");
                this.a = dataProvider2;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                Aweme aweme;
                C20058113Tk.LIZJ();
                InterfaceC882380Ycj interfaceC882380Ycj = this.a.LIZ;
                if (interfaceC882380Ycj != null && interfaceC882380Ycj.isActive() && (aweme = this.a.LIZLLL) != null) {
                    interfaceC882380Ycj.dh(aweme);
                }
                C0Z1W.LIZ().setVideoId(str);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i2, int i3) {
                onSurfaceAvailable(i2, i3);
            }
        });
        getDataProvider().LJIIIIZZ = getPlayVideoHelper();
        getSurfaceHolder().LJ(getVideoSurfaceLifecycleListener());
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        LJIIJJI(i, i2);
    }
}
