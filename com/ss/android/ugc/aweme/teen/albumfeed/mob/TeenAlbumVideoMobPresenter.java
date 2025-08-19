package com.ss.android.ugc.aweme.teen.albumfeed.mob;

import X.AbstractC1304120jvr;
import X.C1298460jmj;
import X.C1305840jyd;
import X.C1306370jzU;
import X.C1309090k3s;
import X.C1311570k7s;
import X.InterfaceC1304110jvq;
import X.InterfaceC1308480k2t;
import Y.ACallableS123S0200000_28;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.albumfeed.mob.TeenAlbumVideoMobPresenter;
import com.ss.android.ugc.aweme.teen.albumfeed.viewmodel.TeenAlbumActivityVM;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class TeenAlbumVideoMobPresenter extends AbstractC1304120jvr {
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public InterfaceC1304110jvq LJ;
    public long LJFF;
    public long LJI;
    public final HashMap<String, Boolean> LJII;
    public final HashMap<String, Boolean> LJIIIIZZ;
    public long LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final C1311570k7s LJIILL;

    @Override // X.AbstractC1304120jvr
    public final long LIZIZ() {
        return SystemClock.elapsedRealtime() - this.LJFF;
    }

    public final String LJ() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.LIZJ.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.j) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 2) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.AbstractC1304120jvr
    public final void LIZJ() {
        TeenAlbumInfo value;
        String str;
        InterfaceC1308480k2t interfaceC1308480k2t;
        MutableLiveData<TeenAlbumInfo> mutableLiveData;
        TeenAlbumActivityVM teenAlbumActivityVM = (TeenAlbumActivityVM) this.LIZJ.getValue();
        if (teenAlbumActivityVM != null && (mutableLiveData = teenAlbumActivityVM.b) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        TeenAlbumActivityVM teenAlbumActivityVM2 = (TeenAlbumActivityVM) this.LIZJ.getValue();
        if (teenAlbumActivityVM2 != null) {
            str = teenAlbumActivityVM2.a;
        } else {
            str = null;
        }
        long j = this.LJI;
        if (value != null && (!TextUtils.isEmpty(value.getAlbumId()))) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_page", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("album_id", value.getAlbumId());
            eventMapBuilderNewBuilder.appendParam("album_title", value.getTitle());
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("album_cover_type", C1306370jzU.LIZ(value));
            eventMapBuilderNewBuilder.appendParam("album_label_type", C1306370jzU.LIZIZ(value));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_album_play_time", mapBuilder);
        }
        if (!this.LJIILIIL) {
            LJFF(this.LJIIJ);
        }
        this.LJ = null;
        this.LJII.clear();
        this.LJIIIIZZ.clear();
        C1305840jyd c1305840jyd = (C1305840jyd) this.LIZIZ.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIL(this.LJIILL);
        }
    }

    @Override // X.AbstractC1304120jvr
    public final void LIZ(InterfaceC1304110jvq mobPlayedSource) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(mobPlayedSource, "mobPlayedSource");
        this.LJ = mobPlayedSource;
        C1305840jyd c1305840jyd = (C1305840jyd) this.LIZIZ.getValue();
        if (c1305840jyd != null && (interfaceC1308480k2t = c1305840jyd.a) != null) {
            interfaceC1308480k2t.LJIIJ(this.LJIILL);
        }
    }

    public final void LIZLLL(Aweme aweme) {
        if (this.LJFF == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJFF;
        this.LJIIIZ += jElapsedRealtime;
        this.LJFF = 0L;
        C1309090k3s.LJII(aweme, this.LIZ, jElapsedRealtime, LJ(), ProfileManager.VERSION, null, 32);
        this.LJI += jElapsedRealtime;
    }

    public final void LJFF(String str) {
        InterfaceC1304110jvq interfaceC1304110jvq;
        Aweme awemeLJLLI;
        if (str != null) {
            Boolean bool = this.LJII.get(str);
            this.LJII.put(str, Boolean.FALSE);
            this.LJII.remove(str);
            this.LJIIIIZZ.remove(str);
            if (bool != null && bool.booleanValue() && (interfaceC1304110jvq = this.LJ) != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                LIZLLL(awemeLJLLI);
                Task.call(new ACallableS123S0200000_28(awemeLJLLI, this, 13), MobClickHelper.getExecutorService());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0k7s] */
    public TeenAlbumVideoMobPresenter(TeenAmeBaseFragment fragment) {
        super(0);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 657));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(fragment, 656));
        this.LIZLLL = UiExtKt.LJJI(new ALambdaS835S0100000_4(fragment, 659));
        this.LJII = new HashMap<>();
        this.LJIIIIZZ = new HashMap<>();
        this.LJIILL = new OnUIPlayListener() { // from class: X.0k7s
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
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
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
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
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                Aweme awemeLJLLI;
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                teenAlbumVideoMobPresenter.LJIILIIL = true;
                if (str != null) {
                    teenAlbumVideoMobPresenter.LJIIIIZZ.remove(str);
                }
                InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJ;
                if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                    this.a.LIZLLL(awemeLJLLI);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                Aweme awemeLJLLI;
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                teenAlbumVideoMobPresenter.LJIIL = true;
                InterfaceC1304110jvq interfaceC1304110jvq = teenAlbumVideoMobPresenter.LJ;
                if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                    Task.call(new ACallableS123S0200000_28(awemeLJLLI, this.a, 10), MobClickHelper.getExecutorService());
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                if (!teenAlbumVideoMobPresenter.LJIIL) {
                    teenAlbumVideoMobPresenter.LJFF(teenAlbumVideoMobPresenter.LJIIJJI);
                }
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter2 = this.a;
                teenAlbumVideoMobPresenter2.LJIIL = false;
                teenAlbumVideoMobPresenter2.LJIILJJIL = false;
                teenAlbumVideoMobPresenter2.LJIIJ = str;
                if (str != null) {
                    teenAlbumVideoMobPresenter2.LJII.put(str, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                if (teenAlbumVideoMobPresenter.LJIILJJIL) {
                    teenAlbumVideoMobPresenter.LJIIJJI = teenAlbumVideoMobPresenter.LJIIJ;
                }
                teenAlbumVideoMobPresenter.LJIIIZ = 0L;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                Aweme awemeLJLLI;
                InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJ;
                if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                    Task.call(new ACallableS123S0200000_28(awemeLJLLI, this.a, 12), MobClickHelper.getExecutorService());
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                InterfaceC1304110jvq interfaceC1304110jvq;
                Aweme awemeLJLLI;
                if (str != null) {
                    TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                    Boolean bool = teenAlbumVideoMobPresenter.LJIIIIZZ.get(str);
                    teenAlbumVideoMobPresenter.LJIIIIZZ.put(str, Boolean.FALSE);
                    if (bool != null && bool.booleanValue() && (interfaceC1304110jvq = this.a.LJ) != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                        TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter2 = this.a;
                        teenAlbumVideoMobPresenter2.LIZLLL(awemeLJLLI);
                        Task.call(new ACallableS123S0200000_28(awemeLJLLI, teenAlbumVideoMobPresenter2, 9), MobClickHelper.getExecutorService());
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                if (str != null && !Intrinsics.areEqual(this.a.LJII.get(str), Boolean.TRUE)) {
                    onPlayPrepare(str);
                }
                TeenAlbumVideoMobPresenter teenAlbumVideoMobPresenter = this.a;
                teenAlbumVideoMobPresenter.LJIILJJIL = true;
                teenAlbumVideoMobPresenter.LJIILIIL = false;
                if (str != null) {
                    if (teenAlbumVideoMobPresenter.LJFF == 0) {
                        teenAlbumVideoMobPresenter.LJFF = SystemClock.elapsedRealtime();
                    }
                    teenAlbumVideoMobPresenter.LJIIIIZZ.put(str, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                Aweme awemeLJLLI;
                InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJ;
                if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                    this.a.LIZLLL(awemeLJLLI);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                Aweme awemeLJLLI;
                InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJ;
                if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                    Task.call(new ACallableS123S0200000_28(awemeLJLLI, this.a, 11), MobClickHelper.getExecutorService());
                }
            }
        };
    }
}
