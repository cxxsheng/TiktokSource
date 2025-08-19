package com.bytedance.ies.xelement.audiott;

import X.C2349571GrQ;
import X.C2349591GrS;
import X.InterfaceC2349531GrM;
import Y.ARunnableS387S0100000_51;
import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.audiott.bean.XAudioSrc;
import com.bytedance.ies.xelement.audiott.transform.ITransformer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.lynx.tasm.base.LLog;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioEnginePlayer implements VideoEngineListener, VideoEngineInfoListener {
    public final Context a;
    public final TransmitHandler b;
    public String c;
    public TTVideoEngine d;
    public InterfaceC2349531GrM e;
    public XAudioSrc f;
    public XAudioSrc g;
    public C2349571GrQ h;
    public final Lazy i;
    public ITransformer<XAudioSrc, C2349571GrQ> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, String> f7827m;
    public volatile int n;
    public int o;
    public int p;
    public boolean q;
    public final PthreadHandlerThreadV2 r;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
    }

    public final String LIZ() {
        String songId;
        XAudioSrc xAudioSrc = this.g;
        if (xAudioSrc == null || (songId = xAudioSrc.getSongId()) == null) {
            return "";
        }
        return songId;
    }

    public final String LIZIZ() {
        String songId;
        XAudioSrc xAudioSrc = this.f;
        if (xAudioSrc == null || (songId = xAudioSrc.getSongId()) == null) {
            return "";
        }
        return songId;
    }

    public final void LJ() {
        TTVideoEngine tTVideoEngine;
        this.n = 1;
        if (this.h != null && (tTVideoEngine = this.d) != null) {
            tTVideoEngine.play();
        }
    }

    public final void LIZLLL() {
        TTVideoEngine tTVideoEngine = this.d;
        if (tTVideoEngine != null && this.o == 1) {
            Intrinsics.checkNotNull(tTVideoEngine);
            long currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
            InterfaceC2349531GrM interfaceC2349531GrM = this.e;
            if (interfaceC2349531GrM != null) {
                interfaceC2349531GrM.onPlaybackTimeChanged(currentPlaybackTime);
            }
            this.b.postAtTime(new ARunnableS387S0100000_51(this, 5), this, SystemClock.uptimeMillis() + this.p);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        InterfaceC2349531GrM interfaceC2349531GrM = this.e;
        if (interfaceC2349531GrM != null) {
            interfaceC2349531GrM.onFinished(this.l);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        InterfaceC2349531GrM interfaceC2349531GrM;
        if (error != null && (interfaceC2349531GrM = this.e) != null) {
            int i = error.code;
            String str = error.description;
            if (str == null) {
                str = "";
            }
            interfaceC2349531GrM.onError("player", i, str);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        InterfaceC2349531GrM interfaceC2349531GrM = this.e;
        if (interfaceC2349531GrM != null) {
            interfaceC2349531GrM.onPlaybackStateChanged(4);
        }
        if (this.n != 5 && this.o != 1) {
            this.o = 1;
            LIZLLL();
            InterfaceC2349531GrM interfaceC2349531GrM2 = this.e;
            if (interfaceC2349531GrM2 != null) {
                interfaceC2349531GrM2.onPlaybackStateChanged(this.o);
            }
        }
    }

    public final void LIZJ(String str) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSrc: ");
        sb.append(str);
        LLog.i("AudioEnginePlayer", StringBuilderCache.release(sb));
        if (this.n == 4) {
            return;
        }
        if (this.d == null) {
            String str2 = this.c;
            if (!Intrinsics.areEqual(str2, "default") && Intrinsics.areEqual(str2, "light")) {
                i = 2;
            } else {
                i = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createTypedPlayer: ");
            sb2.append(str2);
            LLog.i("AudioEnginePlayer", StringBuilderCache.release(sb2));
            HashMap map = new HashMap();
            map.put("enable_looper", Boolean.valueOf(this.q));
            TTVideoEngine tTVideoEngine = new TTVideoEngine(this.a.getApplicationContext(), i, map);
            tTVideoEngine.setVideoEngineInfoListener(this);
            tTVideoEngine.setListener(this);
            tTVideoEngine.setTag("AudioEnginePlayer");
            tTVideoEngine.setLooping(this.l);
            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
            tTVideoEngine.setIntOption(480, 1);
            tTVideoEngine.setIntOption(402, 1);
            tTVideoEngine.setIntOption(27, 1);
            tTVideoEngine.setIntOption(416, 0);
            tTVideoEngine.setIntOption(314, 1);
            tTVideoEngine.setIntOption(28, 6);
            tTVideoEngine.setIntOption(18, 1);
            tTVideoEngine.setIntOption(415, 1);
            tTVideoEngine.setIntOption(0, 10);
            tTVideoEngine.setIntOption(480, 1);
            tTVideoEngine.setCacheControlEnabled(true);
            Map<String, String> map2 = this.f7827m;
            if (map2 != null) {
                Intrinsics.checkNotNull(map2);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    tTVideoEngine.setCustomHeader(entry.getKey(), entry.getValue());
                }
            }
            this.d = tTVideoEngine;
        }
        try {
            this.f = (XAudioSrc) GsonProtectorUtils.fromJson((Gson) this.i.getValue(), str, XAudioSrc.class);
            InterfaceC2349531GrM interfaceC2349531GrM = this.e;
            if (interfaceC2349531GrM != null) {
                interfaceC2349531GrM.onSrcLoadingStateChanged(0);
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.aud31.aud32", "inviengandsesr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            InterfaceC2349531GrM interfaceC2349531GrM2 = this.e;
            if (interfaceC2349531GrM2 != null) {
                interfaceC2349531GrM2.onError("resource-loader", -2, "src json format error");
            }
        }
        this.j.LIZ(this.f, new ALambdaS935S0100000_51(this, 145));
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        InterfaceC2349531GrM interfaceC2349531GrM = this.e;
        if (interfaceC2349531GrM != null) {
            interfaceC2349531GrM.onLoadingStateChanged(i);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (this.o != i) {
            this.o = i;
            LIZLLL();
            InterfaceC2349531GrM interfaceC2349531GrM = this.e;
            if (interfaceC2349531GrM != null) {
                interfaceC2349531GrM.onPlaybackStateChanged(this.o);
            }
        }
    }

    public AudioEnginePlayer(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AudioEnginePlayer_<init>_mainThreadHandler");
        this.b = transmitHandler;
        this.c = "default";
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(28));
        this.j = new C2349591GrS(context);
        this.p = LivePhotoEditExperiments.DEFAULT;
        this.q = true;
        if (z) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AudioEnginePlayerThread");
            this.r = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
    }
}
