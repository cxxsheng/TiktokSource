package com.ss.android.ugc.aweme.teen.commonfeed.quick.player;

import X.C1238730iEO;
import X.C1305840jyd;
import X.C1308570k32;
import X.C1309370k4K;
import X.C1311530k7o;
import X.C1399070mP0;
import X.C20055213Sh;
import X.C20073313Zg;
import X.InterfaceC1308480k2t;
import X.InterfaceC1309030k3m;
import X.InterfaceC20091213cZ;
import X.InterfaceC20176913qO;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.player.TeenVideoPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenVideoPlayerManager implements InterfaceC1309030k3m, IPlayListener {
    public final InterfaceC1308480k2t a;
    public final C1305840jyd b;
    public int c;
    public final VideoSurfaceHolderImpl d;
    public final ArrayList<IPlayListener> e;
    public Aweme f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Unit> f12934m;
    public final Lazy n;

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        IPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        IPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        IPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        IPlayListener.CC.$default$onDecoderBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        IPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        IPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        IPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        IPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        IPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        IPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        IPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        IPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        IPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        IPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        IPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        IPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // X.InterfaceC1309030k3m
    public final InterfaceC1308480k2t LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC1309030k3m
    public final int LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC1309030k3m
    public final long getCurPosition() {
        return this.a.getCurPosition();
    }

    public final void LJIIIIZZ() {
        this.a.pause();
        this.a.stopSamplePlayProgress();
        this.c = 3;
    }

    @Override // X.InterfaceC1309030k3m
    public final void resume() {
        this.a.resume();
        this.a.LIZIZ(300);
        this.c = 2;
    }

    @Override // X.InterfaceC1309030k3m
    public final void LIZ() {
        ISimPlayer.IPlayState playState;
        ISimPlayer iSimPlayerLLIIJLIL = this.a.LLIIJLIL();
        if (iSimPlayerLLIIJLIL != null && (playState = iSimPlayerLLIIJLIL.getPlayState()) != null && playState.isPlaying()) {
            LJIIIIZZ();
        } else {
            resume();
        }
    }

    public final boolean LJII() {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl2;
        Surface surface;
        if (!this.j || (videoSurfaceHolderImpl = this.d) == null || videoSurfaceHolderImpl.getSurface() == null || (videoSurfaceHolderImpl2 = this.d) == null || (surface = videoSurfaceHolderImpl2.getSurface()) == null || !surface.isValid()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1309030k3m
    public final Observable<C1399070mP0> LJ(float f) {
        return this.a.LJ(f);
    }

    public final void LIZLLL(IPlayListener iPlayListener) {
        if (iPlayListener != null && !this.e.contains(iPlayListener)) {
            this.e.add(iPlayListener);
        }
    }

    @Override // X.InterfaceC1309030k3m
    public final void seek(float f) {
        this.a.seek(f);
        if (this.c < 2) {
            this.l = f;
        }
    }

    public static Video LJFF(Aweme aweme) {
        PlayTokenAuth drmTokenAuth;
        Video video = aweme.getVideo();
        if (aweme.teenItemSourceType == 2 && video != null && video.hasValidDash() && (drmTokenAuth = video.getDrmTokenAuth()) != null) {
            drmTokenAuth.setVid(null);
        }
        return video;
    }

    public final void LJIIJ(IPlayListener iPlayListener) {
        int iIndexOf;
        if (iPlayListener != null && (iIndexOf = this.e.indexOf(iPlayListener)) >= 0) {
            this.e.remove(iIndexOf);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompleted(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompletedFirstTime(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
    public final void onPreRenderReady(String str) {
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPreRenderReady(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPausePlay(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 3;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayPrepare(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 1;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayPrepare(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayStop(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 0;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlaying(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 2;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlaying(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onResumePlay(String str) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 2;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(str);
        }
    }

    public final void LJIIIZ(String str) {
        String desc;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Player -> msg(");
        sb.append(str);
        sb.append(") aweme(");
        Aweme aweme = this.f;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        sb.append(") status(");
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str2 = "NONE";
                        } else {
                            str2 = "failed";
                        }
                    } else {
                        str2 = "pause";
                    }
                } else {
                    str2 = "play";
                }
            } else {
                str2 = "prepare";
            }
        } else {
            str2 = "idle";
        }
        sb.append(str2);
        sb.append(')');
        StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(final Aweme aweme) {
        String aid;
        String str;
        String str2;
        Surface surface;
        boolean zIsNeedSetCookie;
        String str3;
        String str4;
        Video video;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        Surface surface2;
        if (aweme == null) {
            return;
        }
        if (this.h) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareNext fail! item ");
            sb.append(aweme.getAid());
            sb.append(" hasPrepared");
            LJIIIZ(StringBuilderCache.release(sb));
            return;
        }
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.f;
        View view = null;
        String aid3 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepareNext fail! item ");
            sb2.append(aweme.getAid());
            sb2.append(" mCurPlayData ");
            Aweme aweme3 = this.f;
            if (aweme3 != null) {
                aid3 = aweme3.getAid();
            }
            sb2.append(aid3);
            LJIIIZ(StringBuilderCache.release(sb2));
            return;
        }
        C1305840jyd c1305840jyd = this.b;
        if (c1305840jyd != null) {
            str = c1305840jyd.g;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "general_search")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("prepareNext fail! GENERAL_SEARCH not support ");
            sb3.append(aweme.getAid());
            LJIIIZ(StringBuilderCache.release(sb3));
            return;
        }
        if (this.g) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("prepareNext fail! isStartPlay ");
            sb4.append(aweme.getAid());
            LJIIIZ(StringBuilderCache.release(sb4));
            return;
        }
        boolean z = true;
        if (!C1308570k32.LIZIZ(aweme) && aweme.getVideo() != null) {
            if (aweme.getVideo() == null) {
                return;
            }
            if (!aweme.isLive() && !aweme.isExplainReplay()) {
                if (!NetworkStateManager.getInstance().LIZ()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("prepareNext fail!  isNetworkAvailable false ");
                    sb5.append(aweme.getAid());
                    LJIIIZ(StringBuilderCache.release(sb5));
                    return;
                }
                VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.d;
                if (videoSurfaceHolderImpl != null && (surface2 = videoSurfaceHolderImpl.getSurface()) != null && !surface2.isValid()) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("prepareNext fail! Surface.isValid false ");
                    sb6.append(aweme.getAid());
                    LJIIIZ(StringBuilderCache.release(sb6));
                    this.i = true;
                    return;
                }
                C1305840jyd c1305840jyd2 = this.b;
                if (c1305840jyd2 != null && (mutableLiveData = c1305840jyd2.e) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 1) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("prepareNext fail! SCROLL_STATE_DRAGGING ");
                    sb7.append(aweme.getAid());
                    LJIIIZ(StringBuilderCache.release(sb7));
                    return;
                }
                this.h = true;
                Video video2 = aweme.getVideo();
                if (video2 != null && video2.getProperPlayAddr() != null) {
                    video2.setRationAndSourceId(aweme.getAid());
                    if (aweme.teenItemSourceType == 2 && (video = aweme.getVideo()) != null && video.hasValidDash()) {
                        str2 = "teen_xigua_video_model";
                    } else {
                        str2 = "teen";
                    }
                    Video videoLJFF = LJFF(aweme);
                    C20073313Zg c20073313Zg = new C20073313Zg();
                    SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(videoLJFF);
                    PlayRequest playRequest = c20073313Zg.LIZ;
                    playRequest.LIZJ = simVideoLJIIIZ;
                    playRequest.LJIIIZ = true;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.d;
                    if (videoSurfaceHolderImpl2 != null) {
                        surface = videoSurfaceHolderImpl2.getSurface();
                    } else {
                        surface = null;
                    }
                    c20073313Zg.LIZ.LJIILIIL = surface;
                    if (videoLJFF != null) {
                        zIsNeedSetCookie = videoLJFF.isNeedSetCookie();
                    } else {
                        zIsNeedSetCookie = false;
                    }
                    c20073313Zg.LIZ.setNeedCookie(zIsNeedSetCookie);
                    c20073313Zg.LJFF(str2);
                    C1305840jyd c1305840jyd3 = this.b;
                    if (c1305840jyd3 != null && (str4 = c1305840jyd3.g) != null && str4.length() != 0) {
                        C1305840jyd c1305840jyd4 = this.b;
                        if (c1305840jyd4 != null) {
                            str3 = c1305840jyd4.g;
                        } else {
                            str3 = null;
                        }
                    } else {
                        str3 = "teen_video";
                    }
                    c20073313Zg.LJ(str3);
                    PrepareConfig normalConfig = PrepareConfig.getNormalConfig();
                    PlayRequest playRequest2 = c20073313Zg.LIZ;
                    playRequest2.LJIJJ = normalConfig;
                    playRequest2.LJJJIL = true;
                    playRequest2.LJJJJ = true;
                    c20073313Zg.LIZJ(aweme.getAid());
                    if (!aweme.isImage() && !aweme.isMultiImage() && !aweme.isDCardWithAudio()) {
                        z = false;
                    }
                    c20073313Zg.LIZ.LJJJJL = z;
                    c20073313Zg.LIZ.LJIIIIZZ = video2.isForceUseSoftwareDecode();
                    c20073313Zg.LIZ.setNeedCookie(video2.isNeedSetCookie());
                    c20073313Zg.LIZ.LJJJ = aweme.isAd();
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = this.d;
                    if (videoSurfaceHolderImpl3 != null) {
                        view = videoSurfaceHolderImpl3.getView();
                    }
                    c20073313Zg.LIZ.LJJLIIIIJ = view instanceof SurfaceView;
                    c20073313Zg.LIZ.LIZ = (C1311530k7o) this.n.getValue();
                    final PlayRequest playRequestLIZ = c20073313Zg.LIZ();
                    ArrayList<Runnable> arrayList = Cbof.LIZ;
                    Cbof.LIZIZ(C1238730iEO.LIZ(new Runnable() { // from class: X.0k3H
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TeenVideoPlayerManager teenVideoPlayerManager = this.a;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("prepareNext success ");
                            sb8.append(aweme.getAid());
                            teenVideoPlayerManager.LJIIIZ(StringBuilderCache.release(sb8));
                            this.a.a.prepareNext(playRequestLIZ);
                        }
                    }, "TASK_FEED_PRERENDER_ENABLE"));
                    return;
                }
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("prepareNext fail! aweme isLive or isExplainReplay ");
            sb8.append(aweme.getAid());
            LJIIIZ(StringBuilderCache.release(sb8));
            return;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("prepareNext fail!  checkVideoStatus false ");
        sb9.append(aweme.getAid());
        LJIIIZ(StringBuilderCache.release(sb9));
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onDecoderBuffering(String str, boolean z) {
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onDecoderBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekEnd(String str, boolean z) {
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onSeekEnd(str, z);
        }
    }

    public final void LJIIJJI(Aweme item, InterfaceC20091213cZ host) {
        VideoSurfaceHolderImpl videoSurfaceHolderImpl;
        Surface surface;
        Surface surface2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(host, "host");
        if (LJI(item, false) && (videoSurfaceHolderImpl = this.d) != null && (surface = videoSurfaceHolderImpl.getSurface()) != null && surface.isValid()) {
            InterfaceC1308480k2t interfaceC1308480k2t = this.a;
            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = this.d;
            if (videoSurfaceHolderImpl2 != null) {
                surface2 = videoSurfaceHolderImpl2.getSurface();
            } else {
                surface2 = null;
            }
            interfaceC1308480k2t.LIZJ(surface2, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBuffering(String str, boolean z) {
        if (this.k) {
            float f = this.l;
            if (f > 0.0f) {
                seek(f);
            }
            this.k = false;
            this.l = -1.0f;
        }
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onBuffering(str, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.c = 4;
        this.k = false;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayFailed(str, mediaError);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        if (!C1309370k4K.LIZJ(this.f, str)) {
            return;
        }
        this.a.LIZIZ(300);
        this.c = 2;
        this.k = false;
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame(str, playerFirstFrameEvent);
        }
    }

    public final boolean LJI(Aweme item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!C1308570k32.LIZIZ(item) && item.getVideo() != null) {
            if (z && !NetworkUtils.isNetworkAvailable(applicationContext)) {
                DmtToast.makeNeutralToast(applicationContext, applicationContext.getString(R.string.__res_0x7f11891f)).show();
            }
            this.f = item;
            this.g = true;
            this.k = false;
            this.l = -1.0f;
            this.a.LJIIJJI(this);
            return true;
        }
        DmtToast.makeNeutralToast(applicationContext, C1308570k32.LIZ(item)).show();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onBufferedPercent(String str, long j, int i) {
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onBufferedPercent(str, j, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onPlayProgressChange(str, j, j2);
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.api.IPlayListener
    public final void onSeekStart(String str, int i, float f) {
        if (this.c < 2) {
            this.k = true;
        }
        Iterator<IPlayListener> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().onSeekStart(str, i, f);
        }
    }

    public TeenVideoPlayerManager(ViewGroup rootView, InterfaceC1308480k2t player, boolean z, C1305840jyd c1305840jyd) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(player, "player");
        this.a = player;
        this.b = c1305840jyd;
        this.e = new ArrayList<>(2);
        this.l = -1.0f;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 751));
        VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(rootView, z);
        this.d = videoSurfaceHolderImplLJIIJ;
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0k2v
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
                throw null;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                throw null;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                TeenVideoPlayerManager teenVideoPlayerManager = this.a;
                teenVideoPlayerManager.j = false;
                teenVideoPlayerManager.g = false;
                teenVideoPlayerManager.c = 0;
                Iterator<IPlayListener> it = teenVideoPlayerManager.e.iterator();
                while (true) {
                    String aid = null;
                    if (it.hasNext()) {
                        IPlayListener next = it.next();
                        Aweme aweme = teenVideoPlayerManager.f;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        next.onPlayStop(aid);
                    } else {
                        this.a.f12934m = null;
                        return;
                    }
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                Surface surface;
                TeenVideoPlayerManager teenVideoPlayerManager = this.a;
                teenVideoPlayerManager.j = true;
                if (teenVideoPlayerManager.g) {
                    InterfaceC1308480k2t interfaceC1308480k2t = teenVideoPlayerManager.a;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = teenVideoPlayerManager.d;
                    if (videoSurfaceHolderImpl != null) {
                        surface = videoSurfaceHolderImpl.getSurface();
                    } else {
                        surface = null;
                    }
                    interfaceC1308480k2t.LIZJ(surface, true);
                } else if (teenVideoPlayerManager.i) {
                    teenVideoPlayerManager.i = false;
                    teenVideoPlayerManager.LJIILIIL(teenVideoPlayerManager.f);
                }
                Function0<Unit> function0 = this.a.f12934m;
                if (function0 != null) {
                    function0.invoke();
                }
                this.a.f12934m = null;
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
    }

    public final void LJIIL(Aweme item, boolean z, long j, boolean z2, String str) {
        String str2;
        Surface surface;
        boolean zIsNeedSetCookie;
        Video video;
        Intrinsics.checkNotNullParameter(item, "item");
        if (!LJI(item, true)) {
            return;
        }
        if (item.teenItemSourceType == 2 && (video = item.getVideo()) != null && video.hasValidDash()) {
            str2 = "teen_xigua_video_model";
        } else {
            str2 = "teen";
        }
        Video videoLJFF = LJFF(item);
        InterfaceC1308480k2t interfaceC1308480k2t = this.a;
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = this.d;
        if (videoSurfaceHolderImpl != null) {
            surface = videoSurfaceHolderImpl.getSurface();
        } else {
            surface = null;
        }
        interfaceC1308480k2t.LIZJ(surface, false);
        InterfaceC1308480k2t interfaceC1308480k2t2 = this.a;
        C20073313Zg c20073313Zg = new C20073313Zg();
        SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(videoLJFF);
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LIZJ = simVideoLJIIIZ;
        playRequest.setInitialStartTimeMs((int) j);
        c20073313Zg.LIZ.setLoop(z);
        c20073313Zg.LIZ.LJIIIZ = z2;
        Video video2 = item.getVideo();
        if (video2 != null) {
            zIsNeedSetCookie = video2.isNeedSetCookie();
        } else {
            zIsNeedSetCookie = false;
        }
        c20073313Zg.LIZ.setNeedCookie(zIsNeedSetCookie);
        c20073313Zg.LJFF(str2);
        if (str == null || str.length() == 0) {
            str = "teen_video";
        }
        c20073313Zg.LJ(str);
        interfaceC1308480k2t2.LJII(c20073313Zg.LIZ());
    }
}
