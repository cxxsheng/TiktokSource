package com.minigame.merge.miniapp.business.media;

import X.AbstractC1795360wiB;
import X.C0JTV;
import X.C1783090wOO;
import X.C1793520wfD;
import X.C1793530wfE;
import X.C1793540wfF;
import X.C1793560wfH;
import X.C1793570wfI;
import X.C1795350wiA;
import X.C1795370wiC;
import X.C1795440wiJ;
import X.C1795480wiN;
import X.C1795490wiO;
import X.C1795510wiQ;
import X.C1795520wiR;
import X.C1795530wiS;
import X.InterfaceC1793510wfC;
import X.InterfaceC1795540wiT;
import X.InterfaceC484260Is9;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Size;
import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.entity.BdpAudioState;
import com.bytedance.minigame.merge.appbase.service.protocol.permission.PermissionService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AudioServiceImpl extends AudioService {
    public static final C1795520wiR Companion = new Object() { // from class: X.0wiR
    };
    public static final AtomicInteger c = new AtomicInteger(0);
    public static final String d = "audio_mix.mp4";
    public final C1795350wiA a;
    public final Lazy b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void onEnterForeground() {
        C1795350wiA c1795350wiA = this.a;
        synchronized (c1795350wiA) {
            AppBrandLogger.d("tmg_TTVideoAudio", "onEnterForeground");
            AbstractC1795360wiB.LIZJ = false;
            Iterator it = ((ArrayList) c1795350wiA.LJFF).iterator();
            while (it.hasNext()) {
                c1795350wiA.LJ(((Integer) it.next()).intValue(), null);
            }
            ((ArrayList) c1795350wiA.LJFF).clear();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void releaseAllPlayers() {
        TTVideoEngine tTVideoEngine;
        C1795350wiA c1795350wiA = this.a;
        for (int i = 0; i < c1795350wiA.LJ.size(); i++) {
            C1795440wiJ c1795440wiJValueAt = c1795350wiA.LJ.valueAt(i);
            if (c1795440wiJValueAt != null && (tTVideoEngine = c1795440wiJValueAt.LJIILIIL) != null) {
                tTVideoEngine.release();
                c1795440wiJValueAt.LJIILIIL = null;
                c1795350wiA.LIZ(c1795350wiA.LJ.keyAt(i), "ended", null);
            }
        }
        c1795350wiA.LJ.clear();
        c1795350wiA.LIZ.clear();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void onEnterBackground() {
        C1795350wiA c1795350wiA = this.a;
        synchronized (c1795350wiA) {
            AppBrandLogger.d("tmg_TTVideoAudio", "onEnterBackground");
            AbstractC1795360wiB.LIZJ = true;
            int size = c1795350wiA.LJ.size();
            ((ArrayList) c1795350wiA.LJFF).clear();
            for (int i = 0; i < size; i++) {
                try {
                    int iKeyAt = c1795350wiA.LJ.keyAt(i);
                    C1795370wiC c1795370wiCLIZJ = c1795350wiA.LIZJ(iKeyAt, null);
                    if (c1795370wiCLIZJ != null && !c1795370wiCLIZJ.LIZIZ) {
                        ((ArrayList) c1795350wiA.LJFF).add(Integer.valueOf(iKeyAt));
                        c1795350wiA.LIZLLL(iKeyAt, null);
                    }
                } catch (ArrayIndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.au.ttv3", "oenba", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void setGameAudioMute(boolean z) {
        ((InterfaceC484260Is9) this.b.getValue()).muteAudio(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C1795350wiA(context);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS536S0200000_11(this, context, 76));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void createAudioInstance(AudioService.ResultCallback<Integer> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onSucceed(Integer.valueOf(c.getAndIncrement()));
    }

    public final int transformFloat2Int(float f) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(2);
        return (int) (Float.valueOf(decimalFormat.format(f)).floatValue() * 100);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public BdpAudioState getAudioState(int i) {
        C1795370wiC c1795370wiCLIZJ = this.a.LIZJ(i, new C1795530wiS());
        if (c1795370wiCLIZJ != null) {
            return new BdpAudioState(c1795370wiCLIZJ.LIZ, 0L, c1795370wiCLIZJ.LIZIZ, c1795370wiCLIZJ.LIZJ, c1795370wiCLIZJ.LIZLLL, c1795370wiCLIZJ.LJ, c1795370wiCLIZJ.LJFF, c1795370wiCLIZJ.LJI, c1795370wiCLIZJ.LJII, c1795370wiCLIZJ.LJIIIIZZ);
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            onEnterForeground();
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            onEnterBackground();
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void destroyAudioInstance(int i, AudioService.ResultLessCallback resultLessCallback) {
        Intrinsics.checkNotNullParameter(resultLessCallback, "resultLessCallback");
        C1795350wiA c1795350wiA = this.a;
        C1795530wiS c1795530wiS = new C1795530wiS();
        c1795350wiA.getClass();
        AppBrandLogger.d("tmg_TTVideoAudio", "releaseAudio ", Integer.valueOf(i));
        C1795440wiJ c1795440wiJ = c1795350wiA.LJ.get(i);
        if (c1795440wiJ == null) {
            c1795530wiS.LIZ.append((Object) C1795350wiA.LIZIZ(i, "audio init fail"));
        } else {
            TTVideoEngine tTVideoEngine = c1795440wiJ.LJIILIIL;
            if (tTVideoEngine == null) {
                c1795530wiS.LIZ.append((Object) C1795350wiA.LIZIZ(i, "audio create fail"));
            } else {
                c1795350wiA.LIZ(i, "ended", null);
                try {
                    tTVideoEngine.release();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(c1795350wiA.LIZLLL, c1795440wiJ.LJIIIIZZ);
                    c1795350wiA.LJ.delete(i);
                    c1795350wiA.LIZ.remove(i);
                    resultLessCallback.onSucceed();
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.au.ttv3", "relau", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("tmg_TTVideoAudio", "releaseAudio", e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release fail, audioId == ");
                    sb.append(i);
                    c1795530wiS.LIZ.append((Object) StringBuilderCache.release(sb));
                }
            }
        }
        resultLessCallback.onFailed(AudioService.Companion.getCAUSE_INTERNAL_ERROR(), "Failed to destroy audio instance");
    }

    /* JADX WARN: Type inference failed for: r0v97, types: [X.0wiI] */
    /* JADX WARN: Type inference failed for: r6v3, types: [X.0wiP] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void setAudioState(String jsonParams, final AudioService.ResultLessCallback callback) {
        String strSyncExtractFile;
        AudioManager audioManager;
        BdpAppContext bdpAppContext;
        String appId;
        Intrinsics.checkNotNullParameter(jsonParams, "jsonParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpAppContext appContext = getAppContext();
        JSONObject jSONObject = new JSONObject(jsonParams);
        C1795480wiN c1795480wiN = new C1795480wiN();
        c1795480wiN.LJFF = jSONObject.optInt("audioId");
        c1795480wiN.LIZ = jSONObject.optString("src");
        c1795480wiN.LIZIZ = jSONObject.optString("encrypt_token");
        AppBrandLogger.d("tmg_AudioStateModule", "before ", c1795480wiN.LIZ);
        if (PathUtil.isLocalTTFileSchemePath(c1795480wiN.LIZ)) {
            strSyncExtractFile = ((PathService) appContext.getService(PathService.class)).toRealPath(c1795480wiN.LIZ);
        } else {
            strSyncExtractFile = ((PkgSources) appContext.getService(PkgSources.class)).syncExtractFile(c1795480wiN.LIZ);
        }
        c1795480wiN.LIZ = strSyncExtractFile;
        AppBrandLogger.d("tmg_AudioStateModule", "after ", strSyncExtractFile);
        jSONObject.optInt("startTime");
        jSONObject.optBoolean("paused");
        jSONObject.optLong("duration");
        c1795480wiN.LIZJ = jSONObject.optBoolean("obeyMuteSwitch");
        c1795480wiN.LIZLLL = jSONObject.optBoolean("autoplay");
        c1795480wiN.LJ = jSONObject.optBoolean("loop");
        c1795480wiN.LJI = (float) jSONObject.optDouble("volume");
        final C1795350wiA c1795350wiA = this.a;
        ?? r6 = new InterfaceC1795540wiT() { // from class: X.0wiP
            @Override // X.InterfaceC1795540wiT
            public final void onSuccess() {
                callback.onSucceed();
            }

            public final void LIZ(int i, String str) {
                AudioService.ResultLessCallback resultLessCallback = callback;
                if (str == null) {
                    str = "";
                }
                resultLessCallback.onFailed(i, str);
            }
        };
        c1795350wiA.getClass();
        int i = c1795480wiN.LJFF;
        C1795440wiJ c1795440wiJ = c1795350wiA.LJ.get(i);
        if (c1795440wiJ == null) {
            new C1795530wiS();
            TTVideoEngine.setHTTPDNSFirst(false);
            final C1795440wiJ c1795440wiJ2 = new C1795440wiJ();
            c1795440wiJ2.LIZ = 0;
            final int i2 = c1795480wiN.LJFF;
            c1795440wiJ2.LJIIIZ = i2;
            c1795440wiJ2.LJIIL = null;
            TTVideoEngine tTVideoEngine = new TTVideoEngine(HostAppInfoUtil.getHostApplication(), 0);
            tTVideoEngine.setListener(new VideoEngineListener(i2, c1795440wiJ2) { // from class: X.0wiG
                public final int a;
                public final C1795440wiJ b;

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine2) {
                    VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public void onLoadStateChanged(TTVideoEngine tTVideoEngine2, int i3) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine2) {
                    VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public void onRenderStart(TTVideoEngine tTVideoEngine2) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine2, VideoSurface videoSurface, Surface surface) {
                    return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine2, videoSurface, surface);
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onStreamChanged(TTVideoEngine tTVideoEngine2, int i3) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine2) {
                    VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine2, int i3, int i4) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onVideoStatusException(int i3) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onPrepare(TTVideoEngine tTVideoEngine2) {
                    C1795440wiJ c1795440wiJ3 = this.b;
                    c1795440wiJ3.LJIIJ = true;
                    c1795440wiJ3.LIZ = 6;
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onCompletion(TTVideoEngine tTVideoEngine2) {
                    C1795440wiJ c1795440wiJ3 = this.b;
                    if (c1795440wiJ3 == null) {
                        return;
                    }
                    if (c1795440wiJ3.LJ && !c1795440wiJ3.LJIILL) {
                        c1795440wiJ3.LJIILJJIL = false;
                        c1795440wiJ3.LJIILIIL.play();
                        this.c.LIZ(this.b.LJIIIZ, "play", null);
                    } else {
                        if (c1795440wiJ3.LJIILJJIL) {
                            this.c.LIZ(this.a, "pause", null);
                            return;
                        }
                        c1795440wiJ3.LJIILL = false;
                        c1795440wiJ3.LIZ = 3;
                        this.c.LIZ(this.a, "ended", null);
                    }
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onError(Error error) {
                    int i3 = error.code;
                    String str = error.description;
                    C1795440wiJ c1795440wiJ3 = this.b;
                    if (c1795440wiJ3 != null) {
                        c1795440wiJ3.LIZ = 7;
                    }
                    AppBrandLogger.e("tmg_TTVideoAudio", "audioId ", Integer.valueOf(this.a), " onError what ", Integer.valueOf(i3), " extra ", str);
                    HashMap map = new HashMap();
                    map.put("errCode", Integer.valueOf(i3));
                    map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
                    this.c.LIZ(this.a, "error", map);
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onPrepared(TTVideoEngine tTVideoEngine2) {
                    AppBrandLogger.d("tmg_TTVideoAudio", "onPrepared audioId ", Integer.valueOf(this.a));
                    C1795440wiJ c1795440wiJ3 = this.b;
                    if (c1795440wiJ3 == null) {
                        return;
                    }
                    String str = c1795440wiJ3.LIZIZ;
                    if (str != null && !str.startsWith("http")) {
                        this.b.LJI = 100;
                    }
                    C1795440wiJ c1795440wiJ4 = this.b;
                    c1795440wiJ4.LJIIJ = false;
                    if (c1795440wiJ4.LJIILIIL != null) {
                        c1795440wiJ4.LIZ = 1;
                        this.c.LIZ(this.a, "canplay", null);
                    }
                    if (AbstractC1795360wiB.LIZJ) {
                        return;
                    }
                    C1795440wiJ c1795440wiJ5 = this.b;
                    if (c1795440wiJ5.LIZLLL || c1795440wiJ5.LIZJ) {
                        c1795440wiJ5.LIZJ = false;
                        c1795440wiJ5.LIZ = 2;
                        this.c.LIZ(this.b.LJIIIZ, "play", null);
                    }
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public final void onBufferingUpdate(TTVideoEngine tTVideoEngine2, int i3) {
                    this.b.LJI = i3;
                }

                @Override // com.ss.ttvideoengine.VideoEngineListener
                public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine2, int i3) {
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    this.b.LIZ = 7;
                                    return;
                                }
                                return;
                            }
                            this.b.LIZ = 4;
                            return;
                        }
                        this.b.LIZ = 2;
                        return;
                    }
                    this.b.LIZ = 5;
                }

                {
                    this.a = i2;
                    this.b = c1795440wiJ2;
                }
            });
            tTVideoEngine.setIntOption(110, 1);
            VideoEventManager.instance.setListener(C1795510wiQ.LIZ);
            tTVideoEngine.setTag("miniapp");
            if (TextUtils.isEmpty(c1795440wiJ2.LJIIL)) {
                BdpAppContext bdpAppContext2 = c1795350wiA.LIZIZ;
                if (bdpAppContext2 == null) {
                    C0JTV.LIZJ("tmg_TTVideoAudio", "mAppContext == null when getCurrentMiniAppId");
                    appId = "";
                } else {
                    appId = bdpAppContext2.getAppInfo().getAppId();
                }
            } else {
                appId = c1795440wiJ2.LJIIL;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miniapp_appid:");
            sb.append(appId);
            tTVideoEngine.setSubTag(StringBuilderCache.release(sb));
            tTVideoEngine.setIntOption(415, 1);
            c1795440wiJ2.LJIILIIL = tTVideoEngine;
            if (C0JTV.LIZIZ()) {
                TTVideoEngineLog.turnOn(1, 1);
            }
            TTVideoEngine tTVideoEngine2 = c1795440wiJ2.LJIILIIL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("");
            tTVideoEngine2.setVideoID(StringBuilderCache.release(sb2));
            c1795440wiJ2.LJIILIIL.setDataSource(new DataSource() { // from class: X.0IO6
                @Override // com.ss.ttvideoengine.DataSource
                public final String apiForFetcher(Map<String, String> map, int i3) {
                    return null;
                }
            });
            c1795440wiJ2.LJIIIIZZ = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0wiI
                public AsyncContext _async_context;

                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i3) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (i3 != -3 && i3 != -2 && i3 != -1) {
                            if (i3 == 1) {
                                c1795350wiA.getClass();
                            }
                        } else {
                            C1795440wiJ c1795440wiJ3 = c1795440wiJ2;
                            if (c1795440wiJ3.LJIILIIL != null) {
                                c1795350wiA.LIZLLL(c1795440wiJ3.LJIIIZ, null);
                            }
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            c1795350wiA.LJ.put(i2, c1795440wiJ2);
            c1795440wiJ = c1795350wiA.LJ.get(i);
            if (c1795440wiJ == null) {
                AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState media == null");
                r6.LIZ(3, C1795350wiA.LIZIZ(i, "audio init fail"));
                return;
            }
        }
        TTVideoEngine tTVideoEngine3 = c1795440wiJ.LJIILIIL;
        if (tTVideoEngine3 == null) {
            AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState mediaPlayer == null");
            r6.LIZ(4, C1795350wiA.LIZIZ(i, "audio create fail"));
            return;
        }
        String str = c1795480wiN.LIZ;
        if (TextUtils.isEmpty(str)) {
            AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState src is empty");
            r6.LIZ(6, C1795350wiA.LIZIZ(i, "audio set fail, src is empty"));
            return;
        }
        if (str.startsWith("http") && (bdpAppContext = c1795350wiA.LIZIZ) != null && !((PermissionService) bdpAppContext.getService(PermissionService.class)).isSafeDomain("request", str)) {
            AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState src is not valid domain");
            HashMap map = new HashMap();
            map.put("errCode", 0);
            map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "not in valid domains");
            c1795350wiA.LIZ(i, "error", map);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("audio set fail, src is not valid domain, src == ");
            sb3.append(str);
            r6.LIZ(6, C1795350wiA.LIZIZ(i, StringBuilderCache.release(sb3)));
            return;
        }
        if (TextUtils.equals(c1795440wiJ.LIZIZ, str)) {
            AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState TextUtils.equals(media.src, playUrl) ", str);
        } else {
            AppBrandLogger.d("tmg_TTVideoAudio", "setAudioState src is ", str);
            try {
                if (!TextUtils.isEmpty(c1795480wiN.LIZIZ)) {
                    tTVideoEngine3.setDecryptionKey(c1795480wiN.LIZIZ);
                }
                if (!str.startsWith("file") && !str.startsWith("/") && !str.startsWith(".") && !str.startsWith("～")) {
                    tTVideoEngine3.setDirectURL(str);
                } else {
                    tTVideoEngine3.setLocalURL(str);
                }
                c1795440wiJ.LJIIJ = true;
                c1795440wiJ.LIZ = 6;
                if (c1795480wiN.LIZLLL && !c1795350wiA.LJFF(c1795440wiJ)) {
                    r6.LIZ(6, "audio set fail, auto play fail");
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.au.ttv3", "seausta1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("audio set fail, src is error, src == ");
                sb4.append(str);
                r6.LIZ(6, StringBuilderCache.release(sb4));
                return;
            }
        }
        c1795440wiJ.LIZIZ = str;
        c1795440wiJ.LIZLLL = c1795480wiN.LIZLLL;
        c1795440wiJ.LJ = c1795480wiN.LJ;
        c1795440wiJ.LJFF = c1795480wiN.LIZJ;
        float f = c1795480wiN.LJI;
        float f2 = 1.0f;
        if (f > 1.0f) {
            f = 1.0f;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        c1795440wiJ.LJII = f;
        TTVideoEngine tTVideoEngine4 = c1795440wiJ.LJIILIIL;
        if (tTVideoEngine4 != null && (audioManager = (AudioManager) HostAppInfoUtil.getHostApplication().getSystemService("audio")) != null) {
            AppBrandLogger.d("tmg_TTVideoAudio", "getMode ", Integer.valueOf(audioManager.getMode()));
            if (audioManager.getMode() != 0) {
                audioManager.setMode(0);
            }
            float f3 = c1795440wiJ.LJII;
            if (f3 <= 1.0f) {
                if (f3 < 0.0f) {
                    f2 = 0.0f;
                } else {
                    f2 = f3;
                }
            }
            if (c1795440wiJ.LJFF && audioManager.getRingerMode() != 2) {
                tTVideoEngine4.setVolume(0.0f, 0.0f);
            } else {
                tTVideoEngine4.setVolume(f2, f2);
            }
        }
        r6.onSuccess();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void addAudioTrack(String videoPath, JSONArray audioParams, final AudioService.MediaEditListener listener) throws IllegalArgumentException {
        String absolutePath;
        String strSyncExtractFile;
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(audioParams, "audioParams");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int length = audioParams.length();
        C1793570wfI[] c1793570wfIArr = new C1793570wfI[length];
        PathService pathService = (PathService) getAppContext().getService(PathService.class);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = audioParams.optJSONObject(i3);
            String audioPath = jSONObjectOptJSONObject.optString("audioPath");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("audioRange");
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("videoRange");
            if (!TextUtils.isEmpty(audioPath) && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2 && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() >= 2) {
                if (PathUtil.isLocalTTFileSchemePath(audioPath)) {
                    Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                    strSyncExtractFile = pathService.toRealPath(audioPath);
                } else {
                    PkgSources pkgSources = (PkgSources) getAppContext().getService(PkgSources.class);
                    Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
                    strSyncExtractFile = pkgSources.syncExtractFile(audioPath);
                }
                int iOptInt = jSONArrayOptJSONArray.optInt(0);
                int iOptInt2 = jSONArrayOptJSONArray.optInt(1);
                int iOptInt3 = jSONArrayOptJSONArray2.optInt(0);
                int iOptInt4 = jSONArrayOptJSONArray2.optInt(1);
                if (iOptInt < 0) {
                    iOptInt = 0;
                }
                if (iOptInt2 == -1) {
                    iOptInt2 = C1783090wOO.LIZIZ(strSyncExtractFile);
                }
                if (iOptInt2 != 0 && iOptInt < iOptInt2) {
                    if (iOptInt3 < 0) {
                        iOptInt3 = 0;
                    }
                    if (iOptInt4 == -1) {
                        iOptInt4 = C1783090wOO.LIZIZ(videoPath);
                    }
                    if (iOptInt4 != 0 && iOptInt3 < iOptInt4) {
                        int i4 = iOptInt2 - iOptInt;
                        int i5 = iOptInt4 - iOptInt3;
                        if (i4 < i5) {
                            iOptInt4 = i4 + iOptInt3;
                        } else if (i4 > i5) {
                            iOptInt2 = i5 + iOptInt;
                        }
                        c1793570wfIArr[i3] = new C1793570wfI(strSyncExtractFile, iOptInt, iOptInt2, iOptInt3, iOptInt4);
                        i2++;
                    }
                }
            }
        }
        if (i2 == 0) {
            listener.onFail("the count of audio track is 0");
        }
        String realPath = pathService.toRealPath(videoPath);
        File file = new File(realPath);
        String name = file.getName();
        String str = d;
        if (TextUtils.equals(name, str)) {
            File parentFile = file.getParentFile();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(name);
            File file2 = new File(parentFile, StringBuilderCache.release(sb));
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            if (file.renameTo(file2)) {
                realPath = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(realPath, "{\n            newSrcFile.absolutePath\n        }");
            }
        }
        File file3 = new File(realPath);
        String name2 = file3.getName();
        File parentFile2 = file3.getParentFile();
        if (!TextUtils.equals(name2, str)) {
            absolutePath = new File(parentFile2, str).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "dstFile.absolutePath");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(System.currentTimeMillis());
            sb2.append(".mp4");
            absolutePath = new File(parentFile2, StringBuilderCache.release(sb2)).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "dstFile.absolutePath");
        }
        InterfaceC1793510wfC interfaceC1793510wfC = new InterfaceC1793510wfC() { // from class: X.0wi1
            public int LIZ;

            @Override // X.InterfaceC1793510wfC
            public final void onProgress(float f) {
                int iTransformFloat2Int = this.transformFloat2Int(f);
                if (iTransformFloat2Int > this.LIZ) {
                    listener.onProgress(iTransformFloat2Int);
                    this.LIZ = iTransformFloat2Int;
                }
            }

            @Override // X.InterfaceC1793510wfC
            public final void onFail(int i6, String msgRaw) {
                String str2;
                Intrinsics.checkNotNullParameter(msgRaw, "msgRaw");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onFail: ");
                sb3.append(msgRaw);
                AppBrandLogger.d("AudioServiceImpl", StringBuilderCache.release(sb3));
                if (i6 != -1001) {
                    if (i6 != -1000) {
                        str2 = "editing fail";
                    } else {
                        str2 = "feature not support";
                    }
                } else {
                    str2 = "invalid params";
                }
                listener.onFail(str2);
            }

            @Override // X.InterfaceC1793510wfC
            public final void onSuccess(String outputPath, long j) {
                Intrinsics.checkNotNullParameter(outputPath, "outputPath");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onSuccess,time cost:");
                sb3.append(j / 1000);
                sb3.append("s,output path=");
                sb3.append(outputPath);
                AppBrandLogger.d("AudioServiceImpl", StringBuilderCache.release(sb3));
                listener.onSuccess(outputPath, j);
            }
        };
        if (TextUtils.isEmpty(realPath)) {
            interfaceC1793510wfC.onFail(-1001, "empty videoPath");
            return;
        }
        if (length <= 0) {
            interfaceC1793510wfC.onFail(-1001, "audioParams is invalid");
            return;
        }
        if (TextUtils.isEmpty(absolutePath)) {
            absolutePath = C1783090wOO.LIZ(realPath);
        }
        C1793530wfE c1793530wfE = new C1793530wfE();
        ((ArrayList) c1793530wfE.LIZJ).add(new C1793560wfH(realPath, 0, -1, 1.0f));
        c1793530wfE.LIZ = absolutePath;
        Size sizeLIZJ = C1783090wOO.LIZJ(realPath);
        if (sizeLIZJ != null) {
            c1793530wfE.LIZIZ = sizeLIZJ;
        }
        do {
            C1793570wfI c1793570wfI = c1793570wfIArr[i];
            if (c1793570wfI != null) {
                ((ArrayList) c1793530wfE.LIZLLL).add(c1793570wfI);
            }
            i++;
        } while (i < length);
        C1793520wfD.LIZ.LIZ(new C1793540wfF(c1793530wfE), interfaceC1793510wfC);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService
    public void operateAudio(int i, int i2, AudioService.ResultLessCallback callback, Object... args) {
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(args, "args");
        C1795490wiO c1795490wiO = new C1795490wiO(callback);
        AudioService.Companion companion = AudioService.Companion;
        if (i2 == companion.getCOMMAND_PLAY()) {
            this.a.LJ(i, c1795490wiO);
            return;
        }
        if (i2 == companion.getCOMMAND_PAUSE()) {
            this.a.LIZLLL(i, c1795490wiO);
            return;
        }
        if (i2 == companion.getCOMMAND_STOP()) {
            C1795350wiA c1795350wiA = this.a;
            C1795440wiJ c1795440wiJ = c1795350wiA.LJ.get(i);
            if (c1795440wiJ != null && (tTVideoEngine = c1795440wiJ.LJIILIIL) != null) {
                c1795440wiJ.LJIILJJIL = false;
                c1795440wiJ.LJIILL = false;
                c1795440wiJ.LJIIJJI = false;
                tTVideoEngine.stop();
                c1795440wiJ.LIZ = 5;
                c1795350wiA.LIZ(i, "stop", null);
                c1795490wiO.onSuccess();
                return;
            }
            c1795490wiO.onSuccess();
            return;
        }
        if (i2 == companion.getCOMMAND_SEEK()) {
            try {
                C1795350wiA c1795350wiA2 = this.a;
                Object obj = args[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                c1795350wiA2.LJI(i, ((Integer) obj).intValue(), c1795490wiO);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.med.aud51", "opeau", "java/lang/Exception", ProfileManager.VERSION);
                int cause_internal_error = AudioService.Companion.getCAUSE_INTERNAL_ERROR();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can't seek audio, with args: ");
                sb.append(args);
                callback.onFailed(cause_internal_error, StringBuilderCache.release(sb));
                return;
            }
        }
        callback.onFailed(companion.getCAUSE_UNKNOWN_COMMAND(), "Unknown command");
    }
}
