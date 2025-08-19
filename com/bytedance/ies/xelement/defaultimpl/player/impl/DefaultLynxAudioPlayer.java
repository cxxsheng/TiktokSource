package com.bytedance.ies.xelement.defaultimpl.player.impl;

import X.C1GZA;
import X.C2200371AxM;
import X.C2349611GrU;
import X.C2349701Grd;
import X.C2349731Grg;
import X.C2349741Grh;
import X.C2350001Gs7;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200551Axe;
import X.InterfaceC2200631Axm;
import X.InterfaceC2349661GrZ;
import X.InterfaceC2349751Gri;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349911Gry;
import X.InterfaceC2350011Gs8;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.xelement.common.IPlayerConfig;
import com.bytedance.ies.xelement.common.LoopMode;
import com.bytedance.ies.xelement.common.LynxPlaybackState;
import com.bytedance.ies.xelement.common.PlayerType;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.SingleSongPlaylist;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.AudioPlayerServiceImpl;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.AudioFocusControllerPlugin;
import com.bytedance.ies.xelement.defaultimpl.player.impl.entity.XAudioList;
import com.bytedance.ies.xelement.defaultimpl.player.impl.entity.XAudioSrc;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.BackgroundPlayableController;
import com.bytedance.ies.xelement.defaultimpl.player.impl.plugin.mediasession.MediaSessionPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.behavior.LynxContext;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class DefaultLynxAudioPlayer implements InterfaceC2349661GrZ {
    public static final String LJIJ = DefaultLynxAudioPlayer.class.getSimpleName();
    public final Context LIZ;
    public InterfaceC2349751Gri LIZIZ;
    public AudioPlayerServiceImpl LIZJ;
    public MediaSessionPlugin LIZLLL;
    public AudioFocusControllerPlugin LJ;
    public List<String> LJFF;
    public PlayerType LJI;
    public final C1GZA LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public DefaultLynxAudioPlayerConfig LJIIJJI;
    public InterfaceC2349761Grj LJIIL;
    public InterfaceC2200501AxZ LJIILIIL;
    public PlayMode LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // X.InterfaceC2349661GrZ
    public final LynxPlaybackState LIZ() {
        PlaybackState playbackStateLIZ;
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            playbackStateLIZ = audioPlayerServiceImpl.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        return LJIILJJIL(playbackStateLIZ);
    }

    @Override // X.InterfaceC2349661GrZ
    public final long LIZJ() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            return audioPlayerServiceImpl.LJJIIJZLJL();
        }
        return 0L;
    }

    @Override // X.InterfaceC2349661GrZ
    public final long getCacheTime() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            return audioPlayerServiceImpl.LJJII();
        }
        return 0L;
    }

    @Override // X.InterfaceC2349661GrZ
    public final int getCurrentPlaybackTime() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            return (int) audioPlayerServiceImpl.getCurrentPlaybackTime();
        }
        return 0;
    }

    @Override // X.InterfaceC2349661GrZ
    public final int getDuration() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            return (int) audioPlayerServiceImpl.getDuration();
        }
        return 0;
    }

    @Override // X.InterfaceC2349661GrZ
    public final void pause() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            audioPlayerServiceImpl.LIZJ(null);
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void stop() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            audioPlayerServiceImpl.LIZIZ(null);
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final String LJFF() {
        InterfaceC2200501AxZ current;
        String id;
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl == null || (current = audioPlayerServiceImpl.getCurrent()) == null || (id = current.getId()) == null) {
            return "";
        }
        return id;
    }

    public final void LJIILLIIL() {
        boolean z = this.LJIIZILJ;
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl == null) {
            return;
        }
        AudioFocusControllerPlugin audioFocusControllerPlugin = this.LJ;
        if (audioFocusControllerPlugin == null) {
            Context applicationContext = this.LIZ.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "mContext.applicationContext");
            audioFocusControllerPlugin = new AudioFocusControllerPlugin(applicationContext);
            this.LJ = audioFocusControllerPlugin;
        }
        if (z) {
            audioPlayerServiceImpl.LJJIFFI(audioFocusControllerPlugin);
        } else {
            audioPlayerServiceImpl.LJJIIZI(audioFocusControllerPlugin);
        }
    }

    public final void LJIIZILJ() {
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        DefaultLynxAudioPlayerConfig defaultLynxAudioPlayerConfig = this.LJIIJJI;
        if (defaultLynxAudioPlayerConfig == null || (audioPlayerServiceImpl = this.LIZJ) == null) {
            return;
        }
        MediaSessionPlugin mediaSessionPlugin = this.LIZLLL;
        if (mediaSessionPlugin == null) {
            mediaSessionPlugin = new MediaSessionPlugin(this.LIZ, defaultLynxAudioPlayerConfig.getCoverLoader(), defaultLynxAudioPlayerConfig.getActivityMonitor(), defaultLynxAudioPlayerConfig.getNotificationSmallIconResId());
            this.LIZLLL = mediaSessionPlugin;
        }
        if (this.LJIILLIIL) {
            audioPlayerServiceImpl.LJJIFFI(mediaSessionPlugin);
        } else {
            audioPlayerServiceImpl.LJJIIZI(mediaSessionPlugin);
        }
    }

    public final void LJIJI() {
        DefaultLynxAudioPlayerConfig defaultLynxAudioPlayerConfig;
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl == null || (defaultLynxAudioPlayerConfig = this.LJIIJJI) == null) {
            return;
        }
        InterfaceC2200551Axe activityMonitor = defaultLynxAudioPlayerConfig.getActivityMonitor();
        if (activityMonitor != null) {
            audioPlayerServiceImpl.LJJIFFI(new BackgroundPlayableController(activityMonitor));
        }
        ITransformer<InterfaceC2200501AxZ, C2349611GrU> transformer = defaultLynxAudioPlayerConfig.getTransformer();
        if (transformer != null) {
            audioPlayerServiceImpl.LJJIJIL(transformer);
        }
        LJIIZILJ();
        LJIJ();
    }

    @Override // X.InterfaceC2349661GrZ
    public final void detach() {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            audioPlayerServiceImpl.LIZIZ(new C2200371AxM("STOP_FROM_PAGE_EXIT"));
            audioPlayerServiceImpl.LJJIJIIJIL(null);
            audioPlayerServiceImpl.LJJIIZ();
            C2349701Grd c2349701Grd = C2349701Grd.LIZ;
            String str = LJIJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" detached.");
            c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        }
        ((ArrayList) this.LJIIIZ.getValue()).clear();
        this.LJ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LIZIZ() {
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        AudioPlayerServiceImpl audioPlayerServiceImpl2;
        AudioPlayerServiceImpl audioPlayerServiceImpl3 = new AudioPlayerServiceImpl(this.LIZ, this.LJII);
        this.LIZJ = audioPlayerServiceImpl3;
        audioPlayerServiceImpl3.LJJI((C2349741Grh) this.LJIIIIZZ.getValue());
        audioPlayerServiceImpl3.LJJ((C2349741Grh) this.LJIIIIZZ.getValue());
        LJIILIIL(this.LJI);
        LJIJI();
        PlayMode playMode = this.LJIILJJIL;
        if (playMode != null && (audioPlayerServiceImpl2 = this.LIZJ) != null) {
            audioPlayerServiceImpl2.LJJIJ(playMode);
        }
        LJIILLIIL();
        InterfaceC2349761Grj interfaceC2349761Grj = this.LJIIL;
        if (interfaceC2349761Grj != null && (audioPlayerServiceImpl = this.LIZJ) != null) {
            audioPlayerServiceImpl.LJJIJIIJIL(interfaceC2349761Grj);
        }
        LJIJJ();
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = LJIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" attached.");
        c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
    }

    public final void LJIJ() {
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        DefaultLynxAudioPlayerConfig defaultLynxAudioPlayerConfig = this.LJIIJJI;
        if (defaultLynxAudioPlayerConfig == null || (audioPlayerServiceImpl = this.LIZJ) == null) {
            return;
        }
        List<String> list = this.LJFF;
        Iterator it = ((ArrayList) this.LJIIIZ.getValue()).iterator();
        while (it.hasNext()) {
            audioPlayerServiceImpl.LJJIIZI((InterfaceC2349911Gry) it.next());
        }
        ((ArrayList) this.LJIIIZ.getValue()).clear();
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                InterfaceC2200631Axm interfaceC2200631Axm = defaultLynxAudioPlayerConfig.getPluginFactories().get(it2.next());
                if (interfaceC2200631Axm != null) {
                    LynxMusicMetricsPlugin lynxMusicMetricsPluginCreate = interfaceC2200631Axm.create();
                    ((ArrayList) this.LJIIIZ.getValue()).add(lynxMusicMetricsPluginCreate);
                    audioPlayerServiceImpl.LJJIFFI(lynxMusicMetricsPluginCreate);
                }
            }
        }
    }

    public final void LJIJJ() {
        List<InterfaceC2200501AxZ> listLIZIZ;
        String id;
        InterfaceC2200501AxZ interfaceC2200501AxZ = this.LJIILIIL;
        InterfaceC2349761Grj interfaceC2349761Grj = this.LJIIL;
        if (interfaceC2349761Grj != null && (listLIZIZ = interfaceC2349761Grj.LIZIZ()) != null) {
            Iterator<InterfaceC2200501AxZ> it = listLIZIZ.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String id2 = it.next().getId();
                if (interfaceC2200501AxZ != null) {
                    id = interfaceC2200501AxZ.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id2, id)) {
                    if (i != -1) {
                        if (interfaceC2200501AxZ != null) {
                            AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
                            if (audioPlayerServiceImpl != null) {
                                audioPlayerServiceImpl.LJIILLIIL(interfaceC2200501AxZ, null);
                            }
                        } else {
                            interfaceC2200501AxZ = null;
                        }
                        this.LJIILIIL = interfaceC2200501AxZ;
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
        SingleSongPlaylist singleSongPlaylist = new SingleSongPlaylist(interfaceC2200501AxZ);
        this.LJIIL = singleSongPlaylist;
        AudioPlayerServiceImpl audioPlayerServiceImpl2 = this.LIZJ;
        if (audioPlayerServiceImpl2 == null) {
            return;
        }
        audioPlayerServiceImpl2.LJJIJIIJIL(singleSongPlaylist);
    }

    @Override // X.InterfaceC2349661GrZ
    public final void play() throws JSONException {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        String id = null;
        if (audioPlayerServiceImpl != null) {
            audioPlayerServiceImpl.LJFF(null);
        }
        if (this.LIZJ == null) {
            InterfaceC2200501AxZ interfaceC2200501AxZ = this.LJIILIIL;
            if (interfaceC2200501AxZ != null) {
                id = interfaceC2200501AxZ.getPlayUrl();
            } else {
                InterfaceC2349761Grj interfaceC2349761Grj = this.LJIIL;
                if (interfaceC2349761Grj != null) {
                    id = interfaceC2349761Grj.getId();
                }
            }
            this.LJII.LIZJ(this.LJIILL, -6, this.LJI.getDesc(), "player not attach or already be detached", -1, id);
        }
        if (this.LJIILIIL == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", "-4");
            jSONObject.put("playerType", this.LJI.getDesc());
            jSONObject.put("autoPlay", String.valueOf(this.LJIILL));
            jSONObject.put("message", "src is empty");
            jSONObject.put("src", "");
            jSONObject.put("playStatus", GeckoXAdapter.INVALID_BUCKET_ID);
            this.LJII.LIZIZ(jSONObject);
            C2349701Grd.LIZ.LIZJ("AUDIO_MONITOR_TAG", "eventName: x_audio_error, error msg :src is empty");
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LIZLLL(boolean z) {
        this.LJIILL = z;
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJII(boolean z) {
        this.LJIILLIIL = z;
        LJIIZILJ();
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIIJ(boolean z) {
        this.LJIIZILJ = z;
        LJIILLIIL();
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJI(String virtualAid) {
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
        C1GZA c1gza = this.LJII;
        c1gza.getClass();
        c1gza.LIZJ = virtualAid;
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIIJJI(int i) {
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            audioPlayerServiceImpl.LJI(i, null);
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJ(String pluginsJsonStr) {
        Intrinsics.checkNotNullParameter(pluginsJsonStr, "pluginsJsonStr");
        Type type = new TypeToken<List<? extends String>>() { // from class: X.01lb
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "object : TypeToken<List<String?>>() {}.type");
        this.LJFF = (List) LJIILL(pluginsJsonStr, type);
        LJIJ();
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIIIZ(IPlayerConfig config) {
        DefaultLynxAudioPlayerConfig defaultLynxAudioPlayerConfig;
        Intrinsics.checkNotNullParameter(config, "config");
        if ((config instanceof DefaultLynxAudioPlayerConfig) && (defaultLynxAudioPlayerConfig = (DefaultLynxAudioPlayerConfig) config) != null) {
            this.LJIIJJI = defaultLynxAudioPlayerConfig;
            LJIJI();
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void setSrc(String srcJsonStr) {
        Intrinsics.checkNotNullParameter(srcJsonStr, "srcJsonStr");
        this.LJIILIIL = (InterfaceC2200501AxZ) LJIILL(srcJsonStr, XAudioSrc.class);
        LJIJJ();
    }

    public static LynxPlaybackState LJIILJJIL(PlaybackState playbackState) {
        if (playbackState != null) {
            int i = C2349731Grg.LIZJ[playbackState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return LynxPlaybackState.PLAYBACK_STATE_ERROR;
                            }
                        } else {
                            return LynxPlaybackState.PLAYBACK_STATE_STOPPED;
                        }
                    } else {
                        return LynxPlaybackState.PLAYBACK_STATE_PAUSED;
                    }
                } else {
                    return LynxPlaybackState.PLAYBACK_STATE_PLAYING;
                }
            } else {
                return LynxPlaybackState.PLAYBACK_STATE_START;
            }
        }
        return LynxPlaybackState.PLAYBACK_STATE_STOPPED;
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIIIIZZ(LoopMode mode) {
        PlayMode playMode;
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C2349731Grg.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    playMode = PlayMode.LIST_LOOP;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                playMode = PlayMode.SEQUENCE;
            }
        } else {
            playMode = PlayMode.SINGLE_LOOP;
        }
        this.LJIILJJIL = playMode;
        if (playMode != null && (audioPlayerServiceImpl = this.LIZJ) != null) {
            audioPlayerServiceImpl.LJJIJ(playMode);
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIIL(String listJsonStr) {
        InterfaceC2349761Grj playlist;
        AudioPlayerServiceImpl audioPlayerServiceImpl;
        Intrinsics.checkNotNullParameter(listJsonStr, "listJsonStr");
        XAudioList xAudioList = (XAudioList) LJIILL(listJsonStr, XAudioList.class);
        if (xAudioList != null) {
            playlist = xAudioList.toPlaylist();
        } else {
            playlist = null;
        }
        this.LJIIL = playlist;
        if (playlist != null && (audioPlayerServiceImpl = this.LIZJ) != null) {
            audioPlayerServiceImpl.LJJIJIIJIL(playlist);
        }
    }

    @Override // X.InterfaceC2349661GrZ
    public final void LJIILIIL(PlayerType type) {
        InterfaceC2350011Gs8 c2350001Gs7;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJI = type;
        AudioPlayerServiceImpl audioPlayerServiceImpl = this.LIZJ;
        if (audioPlayerServiceImpl != null) {
            int i = C2349731Grg.LIZIZ[type.ordinal()];
            if (i != 1 && i != 2) {
                c2350001Gs7 = new C2350001Gs7();
            } else {
                c2350001Gs7 = new InterfaceC2350011Gs8() { // from class: X.1Gs6
                    @Override // X.InterfaceC2350011Gs8
                    public final InterfaceC2349961Gs3 LIZ(Context context, C2349931Gs0 listener) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        return new C2350091GsG(context, listener);
                    }
                };
            }
            audioPlayerServiceImpl.LJJIJIIJI(c2350001Gs7);
        }
    }

    public final <T> T LJIILL(String str, Type type) throws JSONException {
        try {
            return (T) ((Gson) this.LJIIJ.getValue()).fromJson(str, type);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.im.DefaultLynxAudioPlayer", "fjsaf", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJII.LIZJ(this.LJIILL, -7, this.LJI.getDesc(), "json format error", -1, str);
            return null;
        }
    }

    public DefaultLynxAudioPlayer(Context mContext, LynxContext lynxContext, int i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        this.LIZ = mContext;
        this.LJI = PlayerType.DEFAULT;
        this.LJII = new C1GZA(i, lynxContext);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 188));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(41));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(29));
        this.LJIILLIIL = true;
        this.LJIIZILJ = true;
    }
}
