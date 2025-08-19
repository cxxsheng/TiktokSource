package com.ss.android.ugc.aweme.player.player.ttvideoengine;

import X.C029M;
import X.C21063517Oc;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2198431AuE;
import X.C2199101AvJ;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199111AvK;
import X.InterfaceC2199161AvP;
import X.InterfaceC2199981Awj;
import android.content.Context;
import android.view.Surface;
import android.widget.Toast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.ScaleType;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.queue.MediaType;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class TTMediaPlayer implements InterfaceC2199981Awj, InterfaceC2199111AvK {
    public final Context a;
    public final InterfaceC2199061AvF b;
    public final Lazy c;
    public volatile C2194581Ao1 d;
    public volatile int e;
    public volatile boolean f;
    public volatile Disposable g;

    public final boolean LJJ() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2199981Awj
    public final boolean LJIIJJI() {
        if (LJJ()) {
            return LJJIFFI().e;
        }
        return false;
    }

    @Override // X.InterfaceC2199981Awj
    public final float LJIILJJIL() {
        if (LJJ()) {
            return this.e / 100.0f;
        }
        return 0.0f;
    }

    public final C2199101AvJ LJJIFFI() {
        return (C2199101AvJ) this.c.getValue();
    }

    @Override // X.InterfaceC2199981Awj
    public final float getVolume() {
        return LJJIFFI().LIZIZ().getVolume();
    }

    @Override // X.InterfaceC2199981Awj
    public final int LIZJ() {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            if (c2199101AvJLJJIFFI.c) {
                return (int) (c2199101AvJLJJIFFI.LIZIZ().getLongOption(60) / 1000);
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC2199981Awj
    public final long getCurrentPlaybackTime() {
        if (!LJJ()) {
            return 0L;
        }
        if (!LJJIFFI().c) {
            return 0L;
        }
        return r3.LIZIZ().getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2199981Awj
    public final long getDuration() {
        if (!LJJ()) {
            return 0L;
        }
        if (!LJJIFFI().c) {
            return 0L;
        }
        return r3.LIZIZ().getDuration();
    }

    @Override // X.InterfaceC2199981Awj
    public final int getVideoHeight() {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            if (c2199101AvJLJJIFFI.c) {
                return c2199101AvJLJJIFFI.LIZIZ().getVideoHeight();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC2199981Awj
    public final int getVideoWidth() {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            if (c2199101AvJLJJIFFI.c) {
                return c2199101AvJLJJIFFI.LIZIZ().getVideoWidth();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC2199981Awj
    public final PlaybackState LIZ() {
        if (LJJ()) {
            int playbackState = LJJIFFI().LIZIZ().getPlaybackState();
            if (playbackState != 0) {
                if (playbackState != 1) {
                    if (playbackState != 2) {
                        if (playbackState != 3) {
                            return PlaybackState.PLAYBACK_STATE_STOPPED;
                        }
                        return PlaybackState.PLAYBACK_STATE_ERROR;
                    }
                    return PlaybackState.PLAYBACK_STATE_PAUSED;
                }
                return PlaybackState.PLAYBACK_STATE_PLAYING;
            }
            return PlaybackState.PLAYBACK_STATE_STOPPED;
        }
        return PlaybackState.PLAYBACK_STATE_STOPPED;
    }

    @Override // X.InterfaceC2199981Awj
    public final void pause() throws JSONException {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            c2199101AvJLJJIFFI.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2199101AvJLJJIFFI);
            sb.append("  -> pause");
            C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
            c2199101AvJLJJIFFI.LIZIZ().pause();
        }
    }

    @Override // X.InterfaceC2199981Awj
    public final void resume() throws JSONException {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            c2199101AvJLJJIFFI.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2199101AvJLJJIFFI);
            sb.append("  -> resume");
            C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
            c2199101AvJLJJIFFI.LJFF();
        }
    }

    @Override // X.InterfaceC2199981Awj
    public final void stop() throws JSONException {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            c2199101AvJLJJIFFI.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2199101AvJLJJIFFI);
            sb.append("  -> stop");
            C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
            c2199101AvJLJJIFFI.LIZIZ().stop();
        }
    }

    @Override // X.InterfaceC2199971Awi
    public final void release() throws JSONException {
        if (LJJ()) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            c2199101AvJLJJIFFI.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2199101AvJLJJIFFI);
            sb.append("  -> release");
            C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
            c2199101AvJLJJIFFI.LJI();
            if (c2199101AvJLJJIFFI.c) {
                c2199101AvJLJJIFFI.LIZIZ().setVideoEngineCallback(null);
                c2199101AvJLJJIFFI.LIZIZ().release();
            } else {
                C2198431AuE.LIZJ("TTAudioEngineWrapper", "TTVideoEngine is not instantiate, ignore release.");
            }
        }
        this.d = null;
    }

    @Override // X.InterfaceC2199981Awj
    public final void LJII(long j) throws JSONException {
        LJJIFFI().LJIIIIZZ(j);
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIJI(C2199101AvJ engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJ(C2199101AvJ engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onPrepare();
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIIIIZZ(C2199101AvJ engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onRenderStart();
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIILL(C2199101AvJ engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onCompletion();
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIIZILJ(C2199101AvJ engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onPrepared();
    }

    @Override // X.InterfaceC2199981Awj
    public final void setRadioMode(boolean z) {
        LJJIFFI().LIZIZ().setIntOption(480, z ? 1 : 0);
    }

    @Override // X.InterfaceC2199111AvK
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        if (videoEngineInfos != null && videoEngineInfos.getKey().equals("mdlhitcachesize")) {
            videoEngineInfos.getUsingMDLPlayTaskKey();
            videoEngineInfos.getUsingMDLHitCacheSize();
        }
    }

    @Override // X.InterfaceC2199981Awj
    public final void LJFF(ScaleType type) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
        c2199101AvJLJJIFFI.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2199101AvJLJJIFFI);
        sb.append("  -> setScaleType: -> ");
        sb.append(type);
        C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
        TTVideoEngine tTVideoEngineLIZIZ = c2199101AvJLJJIFFI.LIZIZ();
        int i = C21063517Oc.LIZ[type.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        tTVideoEngineLIZIZ.setIntOption(4, i2);
    }

    @Override // X.InterfaceC2199981Awj
    public final void setSurface(Surface surface) throws JSONException {
        if (!Intrinsics.areEqual((Object) null, surface)) {
            C2199101AvJ c2199101AvJLJJIFFI = LJJIFFI();
            c2199101AvJLJJIFFI.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2199101AvJLJJIFFI);
            sb.append("  -> setSurface: -> ");
            sb.append(surface);
            C2198431AuE.LIZ("TTAudioEngineWrapper", StringBuilderCache.release(sb));
            c2199101AvJLJJIFFI.LIZIZ().setSurface(surface);
        }
    }

    @Override // X.InterfaceC2199111AvK
    public final void onError(C2195581Apd errorCode) throws JSONException {
        String id;
        String playUri;
        String strLIZ;
        String songName;
        List<String> playUrl;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Playable(id: ");
        C2194581Ao1 c2194581Ao1 = this.d;
        MediaType mediaType = null;
        if (c2194581Ao1 != null) {
            id = c2194581Ao1.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(", uri:");
        C2194581Ao1 c2194581Ao12 = this.d;
        if (c2194581Ao12 != null) {
            playUri = c2194581Ao12.getPlayUri();
        } else {
            playUri = null;
        }
        sb.append(playUri);
        sb.append(", url:");
        C2194581Ao1 c2194581Ao13 = this.d;
        if (c2194581Ao13 != null && (playUrl = c2194581Ao13.getPlayUrl()) != null) {
            strLIZ = C029M.LIZ(playUrl);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(", songName:");
        C2194581Ao1 c2194581Ao14 = this.d;
        if (c2194581Ao14 != null) {
            songName = c2194581Ao14.getSongName();
        } else {
            songName = null;
        }
        sb.append(songName);
        sb.append(", mediaType:");
        C2194581Ao1 c2194581Ao15 = this.d;
        if (c2194581Ao15 != null) {
            mediaType = c2194581Ao15.getMediaType();
        }
        sb.append(mediaType);
        sb.append("), occurred an error：");
        sb.append(errorCode);
        C2198431AuE.LIZLLL("Dsp.TTMediaPlayer", StringBuilderCache.release(sb));
        this.b.onError(errorCode);
    }

    @Override // X.InterfaceC2199981Awj
    public final void play(boolean z) throws JSONException {
        String id;
        String playUri;
        String strLIZ;
        String songName;
        List<String> playUrl;
        if (LJJ()) {
            if (!this.f) {
                this.f = true;
                if (!z) {
                    this.b.onPlaybackStateChanged(PlaybackState.PLAYBACK_STATE_START);
                }
            }
            LJJIFFI().LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Playable(id: ");
            C2194581Ao1 c2194581Ao1 = this.d;
            MediaType mediaType = null;
            if (c2194581Ao1 != null) {
                id = c2194581Ao1.getId();
            } else {
                id = null;
            }
            sb.append(id);
            sb.append(", uri:");
            C2194581Ao1 c2194581Ao12 = this.d;
            if (c2194581Ao12 != null) {
                playUri = c2194581Ao12.getPlayUri();
            } else {
                playUri = null;
            }
            sb.append(playUri);
            sb.append(", url:");
            C2194581Ao1 c2194581Ao13 = this.d;
            if (c2194581Ao13 != null && (playUrl = c2194581Ao13.getPlayUrl()) != null) {
                strLIZ = C029M.LIZ(playUrl);
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            sb.append(", songName:");
            C2194581Ao1 c2194581Ao14 = this.d;
            if (c2194581Ao14 != null) {
                songName = c2194581Ao14.getSongName();
            } else {
                songName = null;
            }
            sb.append(songName);
            sb.append(", mediaType:");
            C2194581Ao1 c2194581Ao15 = this.d;
            if (c2194581Ao15 != null) {
                mediaType = c2194581Ao15.getMediaType();
            }
            sb.append(mediaType);
            sb.append(") do play()");
            C2198431AuE.LIZJ("Dsp.TTMediaPlayer", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIILLIIL(C2199101AvJ engine, long j) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onPlaybackTimeChanged(j);
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIJ(C2199101AvJ engine, LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        this.b.onLoadStateChanged(loadingState);
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIJJLI(C2199101AvJ engine, long j) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onPlaybackTimeChangedFast(j);
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIJJ(C2199101AvJ engine, int i) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.e = i;
        if (this.e >= 97) {
            this.e = 100;
        }
        this.b.onBufferingUpdate(this.e / 100.0f);
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIIJ(C2199101AvJ engine, PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        if (playbackState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            this.e = 0;
            this.f = false;
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.g = null;
        }
        this.b.onPlaybackStateChanged(playbackState);
    }

    public TTMediaPlayer(Context mContext, InterfaceC2199061AvF mListener) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.a = mContext;
        this.b = mListener;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 953));
        HashMap map = new HashMap();
        map.put("original", Resolution.ExtremelyHigh);
        map.put("highest", Resolution.SuperHigh);
        map.put("higher", Resolution.High);
        map.put("medium", Resolution.Undefine);
        map.put("lower", Resolution.FourK_60F);
    }

    @Override // X.InterfaceC2199981Awj
    public final void LIZIZ(long j, final InterfaceC2199161AvP interfaceC2199161AvP) throws JSONException {
        PlaybackState playbackState;
        if (LJJ()) {
            int playbackState2 = LJJIFFI().LIZIZ().getPlaybackState();
            if (playbackState2 != 0) {
                if (playbackState2 != 1) {
                    if (playbackState2 != 2) {
                        if (playbackState2 != 3) {
                            playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
                        } else {
                            playbackState = PlaybackState.PLAYBACK_STATE_ERROR;
                        }
                    } else {
                        playbackState = PlaybackState.PLAYBACK_STATE_PAUSED;
                    }
                } else {
                    playbackState = PlaybackState.PLAYBACK_STATE_PLAYING;
                }
            } else {
                playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
            }
            if (playbackState != PlaybackState.PLAYBACK_STATE_STOPPED) {
                this.b.onSeekStateChanged(SeekState.SEEKING);
                LJJIFFI().LJII(j, new InterfaceC2199161AvP() { // from class: X.1AvG
                    @Override // X.InterfaceC2199161AvP
                    public final void LIZ(long j2, boolean z) {
                        SeekState seekState;
                        InterfaceC2199161AvP interfaceC2199161AvP2 = interfaceC2199161AvP;
                        if (interfaceC2199161AvP2 != null) {
                            interfaceC2199161AvP2.LIZ(j2, z);
                        }
                        InterfaceC2199061AvF interfaceC2199061AvF = this.b;
                        if (z) {
                            seekState = SeekState.SEEK_SUCCESS;
                        } else {
                            seekState = SeekState.SEEK_FAILED;
                        }
                        interfaceC2199061AvF.onSeekStateChanged(seekState);
                    }
                });
            } else {
                LJJIFFI().LJIIIIZZ(j);
            }
        }
    }

    public final void LJJIIJZLJL(String str, boolean z) {
        String id;
        Object objCreateFailure;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Pair<String, String> vidAndUrlPlayerInfoDelegate;
        String first;
        C2194581Ao1 c2194581Ao1 = this.d;
        String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (c2194581Ao1 == null || (id = c2194581Ao1.getId()) == null) {
            id = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("失败_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        C2194581Ao1 c2194581Ao12 = this.d;
        Object obj = null;
        if ((c2194581Ao12 instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194581Ao12) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && (vidAndUrlPlayerInfoDelegate = lunaOriginData.getVidAndUrlPlayerInfoDelegate()) != null && (first = vidAndUrlPlayerInfoDelegate.getFirst()) != null) {
            str2 = first;
        }
        LJJIII(id, strRelease, str2, ProfileManager.VERSION, ProfileManager.VERSION);
        this.b.onError(C2195581Apd.LJII);
        if (!z) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            try {
                objCreateFailure = applicationContext.getResources().getString(R.string.__res_0x7f115c03);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pl.tt.ttm4", "nolunplaiinv4", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                DuxToast.showText(applicationContext, str3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x014b  */
    @Override // X.InterfaceC2199981Awj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(X.C2194581Ao1 r11, boolean r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer.LJJJJIZL(X.1Ao1, boolean):void");
    }

    @Override // X.InterfaceC2199111AvK
    public final void LJIL(C2199101AvJ engine, int i, int i2) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.b.onVideoSizeChanged(i, i2);
    }

    public static void LJJIII(String str, String str2, String str3, String str4, String str5) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_play_model", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("id", str), TuplesKt.to("play_model_type", str2), TuplesKt.to("media_id", str3), TuplesKt.to("video_model_expired", str4), TuplesKt.to("response_error", str5)), "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer", "com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer", "logLunaPlayModel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
