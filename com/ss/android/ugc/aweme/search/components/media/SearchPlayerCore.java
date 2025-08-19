package com.ss.android.ugc.aweme.search.components.media;

import X.C0LOC;
import X.C0XNL;
import X.C0Y11;
import X.C0Y31;
import X.C0Y9H;
import X.C0YVD;
import X.C0YWY;
import X.C1181120gjT;
import X.C13S7;
import X.C13U1;
import X.C490201on;
import X.C869620XxF;
import X.C872050Y2u;
import X.C878690YSi;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import X.InterfaceC872040Y2t;
import X.InterfaceC872110Y3a;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.bl.PlayStatusHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.player.ab.abs.FlowFeedPlayOptPreloadExperiment;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchPlayerCoreResumeNotPauseSettings;
import com.ss.android.ugc.aweme.search.components.absettings.SendFirstFrameCBExp;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.settings.productsearch.ECSearchJumpVideoDetailAB;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchPlayerCore extends KeepSurfaceTextureView implements InterfaceC872040Y2t, SearchPlayer {
    public final Lazy g;
    public String h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f12093m;
    public int n;
    public int o;
    public final Lazy p;
    public final Lazy q;
    public int r;
    public boolean s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchPlayerCore(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJIJI() {
    }

    @Override // X.C0Y3F
    public final void LJJLJLI(int i) {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.C0Y3F
    public final boolean S3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public OnUIPlayListener getWrapperedListener() {
        return null;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBufferedTimeMs(String str, long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onBuffering(boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onCompleteLoaded(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onDecoderBuffering(boolean z) {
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

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayFailed(MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onPlayProgressChange(float f) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreRenderSessionMissed(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderFirstFrameFromResume(String str) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRenderReady(PlayerEvent playerEvent) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    @Deprecated(message = "")
    public final void onRetryOnError(MediaError mediaError) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onVideoSizeChanged(String str, int i, int i2) {
    }

    @Override // X.InterfaceC872040Y2t
    public void setCurrentPosition(long j) {
    }

    @Override // X.InterfaceC872040Y2t
    public boolean We() {
        return this.s;
    }

    public final int getFitType() {
        return this.f12093m;
    }

    public int getInitialStartTime() {
        return this.r;
    }

    public final String getSourceId() {
        return this.h;
    }

    public final boolean getUseFitType() {
        return this.l;
    }

    private final InterfaceC872300Y3t getMContainerStatusProvider() {
        return getDataProvider().l;
    }

    private final boolean getMIsAttached() {
        return getDataProvider().c;
    }

    private final C0Y11 getMPlayVideoObserver() {
        return getDataProvider().k;
    }

    private final IPlayerManager getMPlayer() {
        return getDataProvider().r;
    }

    public final Aweme getMAweme() {
        return getDataProvider().d;
    }

    public final a0 getMScrollStateManager() {
        return getDataProvider().f12094m;
    }

    public final ScrollStateObserver getMScrollStateObserver() {
        return getDataProvider().n;
    }

    public final boolean getMute() {
        return getDataProvider().j;
    }

    @Override // android.view.View, X.C0YD3, android.view.ViewParent
    public InterfaceC873680Y9b getParent() {
        return getDataProvider().F;
    }

    public final boolean getRepeat() {
        return getDataProvider().i;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final boolean isMutePlayer() {
        return getMute();
    }

    private final boolean getFixPlayCannotPause() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    private final C0Y31 getMMuteInCurrentPageObserver() {
        return (C0Y31) this.q.getValue();
    }

    private final C0YWY getMPlayVideoHelper() {
        return (C0YWY) this.k.getValue();
    }

    private final InterfaceC20176913qO getVideoSurfaceLifecycleListener() {
        return (InterfaceC20176913qO) this.p.getValue();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        new ALambdaS852S0100000_21(this, 895).invoke();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        LJIIL(new ALambdaS852S0100000_21(this, 900));
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLI() {
        new ALambdaS852S0100000_21(this, 896).invoke();
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LJIILJJIL(new ALambdaS852S0100000_21(this, 901));
    }

    @Override // X.InterfaceC872040Y2t
    public long getCurrentPosition() {
        return getMPlayVideoHelper().LIZLLL();
    }

    @Override // X.InterfaceC872040Y2t
    public SearchVideoDataProvider getDataProvider() {
        return (SearchVideoDataProvider) this.i.getValue();
    }

    public final SearchVideoListenerDelegate getListenerDelegate() {
        return (SearchVideoListenerDelegate) getDataProvider().f12095t.getValue();
    }

    public final VideoSurfaceHolder getSurfaceHolder() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (VideoSurfaceHolder) value;
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        if (getDataProvider().b == null) {
            getDataProvider().LJFF(this);
        }
        return getDataProvider().b;
    }

    public final void LJII() {
        IPlayerManager iPlayerManager;
        p pVarLIZJ = getDataProvider().LIZJ();
        if (pVarLIZJ != null) {
            iPlayerManager = pVarLIZJ.LJI;
        } else {
            iPlayerManager = null;
        }
        if (iPlayerManager != null && ((Number) SearchPlayerCoreResumeNotPauseSettings.LIZ.getValue()).intValue() != 1) {
            getMPlayVideoHelper().LJIIIIZZ();
        }
        setVisibility(8);
        setVisibility(0);
        getListenerDelegate().LJJLI();
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        a0 mScrollStateManager;
        super.onAttachedToWindow();
        if (getDataProvider().q && (mScrollStateManager = getMScrollStateManager()) != null) {
            mScrollStateManager.LJIJI(getMScrollStateObserver());
        }
        SearchMediaCenter.LIZ.LJIILJJIL(this);
        setMIsAttached(true);
        getListenerDelegate().onViewAttachedToWindow(this);
        getListenerDelegate().LJJLJLI(4);
    }

    @Override // X.InterfaceC872040Y2t
    public final void wI() {
        Long lValueOf;
        IPlayerManager mPlayer;
        try {
            SearchVideoDataProvider dataProvider = getDataProvider();
            IPlayerManager iPlayerManager = getDataProvider().r;
            if (iPlayerManager != null) {
                lValueOf = Long.valueOf(iPlayerManager.getCurrentPosition());
            } else {
                lValueOf = null;
            }
            dataProvider.e = lValueOf;
            if (ECSearchJumpVideoDetailAB.LIZ() != 2 && (mPlayer = getMPlayer()) != null) {
                mPlayer.seek(0.0f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.sea244", "res6pla", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a0 mScrollStateManager = getMScrollStateManager();
        if (mScrollStateManager != null) {
            mScrollStateManager.LJIJJ(getMScrollStateObserver());
        }
        getListenerDelegate().onViewDetachedFromWindow(this);
        getListenerDelegate().LJJLJLI(3);
        if (getDataProvider().q) {
            setMIsAttached(false);
            IPlayerManager iPlayerManager = getDataProvider().r;
            if (iPlayerManager != null) {
                long currentPosition = iPlayerManager.getCurrentPosition();
                if (currentPosition > 0) {
                    getDataProvider().e = Long.valueOf(currentPosition);
                }
            }
            InterfaceC872110Y3a interfaceC872110Y3a = getDataProvider().o;
            if (interfaceC872110Y3a != null) {
                interfaceC872110Y3a.onDestroy();
            }
        }
        SearchMediaCenter.LIZ.LJIJ(this);
    }

    public final void LJIILLIIL() {
        boolean z;
        String aid;
        SimVideoUrlModel simVideoUrlModelLJJII;
        if (getMAweme() == null) {
            return;
        }
        String str = this.h;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String sourceId = null;
        if (z && ((PlayStatusHelper) getDataProvider().h.getValue()).LIZ == 4 && getFixPlayCannotPause()) {
            Aweme mAweme = getMAweme();
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
        } else {
            aid = this.h;
        }
        if (getMPlayer() != null) {
            IPlayerManager mPlayer = getMPlayer();
            Intrinsics.checkNotNull(mPlayer);
            if (mPlayer.LJJII() != null) {
                IPlayerManager mPlayer2 = getMPlayer();
                Intrinsics.checkNotNull(mPlayer2);
                if (!TextUtils.equals(aid, mPlayer2.LJJII().getSourceId())) {
                    return;
                }
            }
        }
        IPlayerManager iPlayerManager = getMPlayVideoHelper().LJI;
        if (iPlayerManager != null && (simVideoUrlModelLJJII = iPlayerManager.LJJII()) != null) {
            sourceId = simVideoUrlModelLJJII.getSourceId();
        }
        if (!TextUtils.equals(sourceId, aid) || ((PlayStatusHelper) getDataProvider().h.getValue()).LIZ == 3) {
            return;
        }
        getListenerDelegate().LJIIIZ();
        getMPlayVideoHelper().LJIIIIZZ();
        IPlayerManager mPlayer3 = getMPlayer();
        if (mPlayer3 != null) {
            mPlayer3.stopSamplePlayProgress();
        }
        if (!FlowFeedPlayOptPreloadExperiment.LIZ()) {
            C13U1.LIZ().cancelAll();
        }
    }

    @Override // X.C0Y3F, X.InterfaceC873680Y9b
    public final void releaseMedia() {
        String aid;
        long j;
        if (getMAweme() != null) {
            SearchVideoListenerDelegate listenerDelegate = getListenerDelegate();
            Aweme mAweme = getMAweme();
            String identifier = null;
            if (mAweme != null) {
                aid = mAweme.getAid();
            } else {
                aid = null;
            }
            listenerDelegate.onPausePlay(aid);
            LJIIIZ();
            getListenerDelegate().LJJLJLI(5);
            if (getMPlayer() != null && getMAweme() != null) {
                C13S7.LJ(getMAweme());
            }
            if (getMPlayer() != null) {
                int i = C0YVD.LIZJ;
                C0LOC.LIZ.LIZIZ(getMPlayer());
                getMPlayVideoHelper().LJIILJJIL(null);
                setMPlayer(null);
            }
            SearchVideoDataProvider dataProvider = getDataProvider();
            p pVarLIZJ = getDataProvider().LIZJ();
            if (pVarLIZJ != null) {
                j = pVarLIZJ.LIZLLL;
            } else {
                j = -1;
            }
            dataProvider.D = j;
            Aweme mAweme2 = getMAweme();
            if (mAweme2 != null) {
                q qVar = q.a.LIZ;
                InterfaceC872300Y3t mContainerStatusProvider = getMContainerStatusProvider();
                if (mContainerStatusProvider != null) {
                    identifier = mContainerStatusProvider.getIdentifier();
                }
                qVar.LJ(p.LIZ(identifier, mAweme2.getAid()));
            }
        }
        getListenerDelegate().releaseMedia();
        LJIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore.LJIIZILJ():void");
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final void mutePlayer(boolean z) {
        setMute(z);
    }

    @Override // X.InterfaceC872040Y2t
    public void setDisplayFitType(int i) {
        setFitType(i);
    }

    @Override // X.InterfaceC872040Y2t
    public void setInitialStartTime(int i) {
        this.r = i;
    }

    public final void setSourceId(String str) {
        this.h = str;
    }

    @Override // X.InterfaceC872040Y2t
    public void setUnSharePlayerManager(boolean z) {
        this.s = z;
    }

    public final void setUseFitType(boolean z) {
        this.l = z;
    }

    private final void setMIsAttached(boolean z) {
        getDataProvider().c = z;
    }

    private final void setMPlayVideoObserver(C0Y11 c0y11) {
        getDataProvider().k = c0y11;
    }

    private final void setMPlayer(IPlayerManager iPlayerManager) {
        getDataProvider().r = iPlayerManager;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchPlayer
    public final void muteInCurrentPage(boolean z) {
        getMMuteInCurrentPageObserver().LIZ(z);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        setInitialStartTime(0);
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void setMAweme(Aweme aweme) {
        getDataProvider().d = aweme;
    }

    public final void setMScrollStateManager(a0 a0Var) {
        getDataProvider().f12094m = a0Var;
    }

    public final void setMScrollStateObserver(ScrollStateObserver scrollStateObserver) {
        getDataProvider().n = scrollStateObserver;
    }

    public final void setMute(boolean z) {
        getDataProvider().LJII(z);
    }

    @Override // X.C0YD3
    public void setParent(InterfaceC873680Y9b interfaceC873680Y9b) {
        getDataProvider().F = interfaceC873680Y9b;
    }

    public final void setRepeat(boolean z) {
        getDataProvider().i = z;
    }

    public void LJIIL(Function0<? extends Object> realPause) {
        Intrinsics.checkNotNullParameter(realPause, "realPause");
        realPause.invoke();
    }

    public void LJIILJJIL(Function0<? extends Object> realPlay) {
        Intrinsics.checkNotNullParameter(realPlay, "realPlay");
        realPlay.invoke();
    }

    @Override // X.InterfaceC872040Y2t
    public final void bind(Aweme aweme) {
        LJIIJJI(aweme, new ALambdaS905S0100000_21(this, 176));
    }

    @Override // X.InterfaceC872040Y2t
    public final void hf(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        getMPlayVideoHelper().LJII = subTag;
    }

    public final void setFitType(int i) {
        if (i >= 0 && i <= 1) {
            this.f12093m = i;
            LJIJJLI(this.n, this.o);
        }
    }

    public final void LJFF(Aweme aweme) {
        setVisibility(0);
        getMPlayVideoHelper().LJIILIIL(aweme);
        setMAweme(aweme);
        getDataProvider().LJIIJJI(0);
    }

    @Override // X.InterfaceC872040Y2t
    public final void muteVideo(boolean z) {
        if (z) {
            getMPlayVideoHelper().LJII();
        } else {
            getMPlayVideoHelper().LJIILL();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        InterfaceC872110Y3a interfaceC872110Y3a;
        if (!getRepeat() && (interfaceC872110Y3a = getDataProvider().o) != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(String str) {
        getDataProvider().LJIIJJI(1);
        getListenerDelegate().LJJLJLI(2);
        this.h = str;
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        getDataProvider().LJIIJJI(3);
        getListenerDelegate().LJJLJLI(1);
        IPlayerManager iPlayerManager = getDataProvider().r;
        if (iPlayerManager != null) {
            iPlayerManager.stopSamplePlayProgress();
        }
        setKeepScreenOn(false);
        C0Y11 mPlayVideoObserver = getMPlayVideoObserver();
        if (mPlayVideoObserver != null) {
            mPlayVideoObserver.jb();
        }
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        getDataProvider().LJIIJJI(2);
        IPlayerManager iPlayerManager = getDataProvider().r;
        if (iPlayerManager != null) {
            iPlayerManager.startSamplePlayProgress();
        }
        getListenerDelegate().LJJLJLI(0);
        setKeepScreenOn(true);
        this.h = str;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.sea244", "com_ss_android_ugc_aweme_search_components_media_SearchPlayerCore_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayRelease(String str) {
        SearchAutoPlayScrollStateObserver searchAutoPlayScrollStateObserver;
        if (C490201on.LIZ()) {
            ScrollStateObserver mScrollStateObserver = getMScrollStateObserver();
            String simpleName = null;
            if (mScrollStateObserver instanceof C0Y9H) {
                searchAutoPlayScrollStateObserver = (SearchAutoPlayScrollStateObserver) mScrollStateObserver;
            } else {
                searchAutoPlayScrollStateObserver = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onPlayRelease] obs:");
            if (searchAutoPlayScrollStateObserver != null) {
                simpleName = C0Y9H.class.getSimpleName();
            }
            sb.append(simpleName);
            StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
            if (searchAutoPlayScrollStateObserver != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" obsOk disableAutoPlayStart:");
                sb3.append(searchAutoPlayScrollStateObserver.q);
                sb2.append(StringBuilderCache.release(sb3));
                if (searchAutoPlayScrollStateObserver.q) {
                    sb2.append(" releaseMedia");
                    releaseMedia();
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C1181120gjT.LIZ("SearchVideoPlayer", string);
        }
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(int i, int i2) {
        LJIJJLI(i, i2);
    }

    public void LJIIJJI(Aweme aweme, Function1<? super Aweme, ? extends Object> realBind) {
        Intrinsics.checkNotNullParameter(realBind, "realBind");
        realBind.invoke(aweme);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z) {
        int i;
        SearchVideoListenerDelegate listenerDelegate = getListenerDelegate();
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        listenerDelegate.LJJLJLI(i);
    }

    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        getDataProvider().LJIIJJI(2);
        Lazy lazy = SendFirstFrameCBExp.LIZ;
        if (((Boolean) SendFirstFrameCBExp.LIZ.getValue()).booleanValue()) {
            getListenerDelegate().LJJLJLI(0);
        }
        IPlayerManager iPlayerManager = getDataProvider().r;
        if (iPlayerManager != null) {
            iPlayerManager.startSamplePlayProgress();
        }
        setKeepScreenOn(true);
        IPlayerManager mPlayer = getMPlayer();
        if (mPlayer != null) {
            mPlayer.setSpeed(1.0f);
        }
    }

    @Override // X.C0Y3F, X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        LJIJJLI(i, i2);
        if (getDataProvider().isActive()) {
            a0 mScrollStateManager = getMScrollStateManager();
            if (mScrollStateManager != null) {
                mScrollStateManager.LJIJI(getMScrollStateObserver());
            }
            a0 mScrollStateManager2 = getMScrollStateManager();
            if (mScrollStateManager2 != null) {
                mScrollStateManager2.LJII();
            }
        }
    }

    private final void LJIJJLI(int i, int i2) {
        Video video;
        Video video2;
        Video video3;
        Video video4;
        float f;
        if (i > 0 && i2 > 0) {
            this.n = i;
            this.o = i2;
            float f2 = 1.0f;
            if (this.l) {
                int i3 = this.f12093m;
                Aweme mAweme = getMAweme();
                if (mAweme != null && (video3 = mAweme.getVideo()) != null) {
                    int width = video3.getWidth();
                    Aweme mAweme2 = getMAweme();
                    if (mAweme2 != null && (video4 = mAweme2.getVideo()) != null) {
                        int height = video4.getHeight();
                        if (width > 0 && height > 0) {
                            float f3 = height / width;
                            if (i3 == 0) {
                                C878690YSi.LIZIZ(f3, i, i2, this);
                                return;
                            }
                            float f4 = i2 / i;
                            if (f4 > f3) {
                                f = f3 / f4;
                            } else {
                                float f5 = f4 / f3;
                                f = 1.0f;
                                f2 = f5;
                            }
                            Matrix matrix = new Matrix();
                            matrix.setScale(f2, f, i / 2, i2 / 2);
                            setTransform(matrix);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Aweme mAweme3 = getMAweme();
            if (mAweme3 == null || (video = mAweme3.getVideo()) == null) {
                return;
            }
            int width2 = video.getWidth();
            Aweme mAweme4 = getMAweme();
            if (mAweme4 == null || (video2 = mAweme4.getVideo()) == null) {
                return;
            }
            int height2 = video2.getHeight();
            if (width2 <= 0 || height2 <= 0) {
                return;
            }
            Matrix matrix2 = new Matrix();
            matrix2.setScale(1.0f, (height2 / width2) / (i2 / i), i / 2, i2 / 2);
            setTransform(matrix2);
        }
    }

    @Override // X.InterfaceC872040Y2t, X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        C872050Y2u.onPlayerInternalEvent(this, str, i, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlayerCore(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(490));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 897));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 902));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 899));
        this.l = true;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 903));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 898));
        getDataProvider().LIZ(this, new C869620XxF(getDataProvider()));
        getDataProvider().g = getMPlayVideoHelper();
        getSurfaceHolder().LJ(getVideoSurfaceLifecycleListener());
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        LJIJJLI(i, i2);
    }
}
