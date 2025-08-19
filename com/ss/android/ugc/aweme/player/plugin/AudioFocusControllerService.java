package com.ss.android.ugc.aweme.player.plugin;

import X.C0G0D;
import X.C18RH;
import X.C21712719rW;
import X.C2194581Ao1;
import X.C2194691AoC;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C2198021AtZ;
import X.C2198431AuE;
import X.InterfaceC2192601Akp;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2195751Apu;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199991Awk;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class AudioFocusControllerService extends C2195731Aps implements InterfaceC2192601Akp, InterfaceC2199991Awk, InterfaceC2199061AvF {
    public static final String i = AudioFocusControllerService.class.getSimpleName();
    public final boolean a;
    public final Context b;
    public final Lazy c;
    public final Lazy d;
    public C2198021AtZ e;
    public long f;
    public long g;
    public C18RH h;

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i2, int i3) {
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean seek() {
        return false;
    }

    @Override // X.InterfaceC2192601Akp
    public final void LJJJJ() {
        this.f = 1L;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        LJJJLIIL();
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJZ(this);
            interfaceC2194661Ao9.LJJ(this);
        }
        this.e = null;
    }

    public final boolean LJJJLL() {
        Float fValueOf;
        if (!MuteModeService.LIZIZ.LIZIZ()) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao9 != null) {
                fValueOf = Float.valueOf(interfaceC2194661Ao9.getVolume());
            } else {
                fValueOf = null;
            }
            if (C0G0D.LJFF(fValueOf) > 0.0f) {
                C2198021AtZ c2198021AtZ = this.e;
                if (c2198021AtZ != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus((AudioManager) this.d.getValue(), c2198021AtZ, 3, 1) == 1) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final void LJJJLIIL() {
        Object objCreateFailure;
        String str = i;
        try {
            C2198021AtZ c2198021AtZ = this.e;
            if (c2198021AtZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus((AudioManager) this.d.getValue(), c2198021AtZ);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.plu.aud11", "abafoc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C21712719rW c21712719rW = new C21712719rW(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dsp.");
            sb.append(str);
            c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
        }
    }

    @Override // X.InterfaceC2192601Akp
    public final void LJJJ(long j) {
        this.g = j;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.InterfaceC2199991Awk
    public final C2194581Ao1 processPlayable(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        return playable;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) throws JSONException {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        LJJJLIIL();
        String str = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abandon focus because of onError: ");
        sb.append(errorCode);
        C2198431AuE.LIZ(str, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean pause(C18RH c18rh) throws JSONException {
        String str;
        if (c18rh != null) {
            str = c18rh.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "PAUSE_FROM_LOSS_FOCUS")) {
            C2198431AuE.LIZ(i, "Pause reason is loss focus, we needn't release audio focus for help us can retrieve focus again.");
            return false;
        }
        LJJJLIIL();
        return false;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) throws JSONException {
        C18RH c18rhLJIIJ;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_ERROR || currentState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            LJJJLIIL();
            String str = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abandon focus because of: ");
            sb.append(currentState);
            C2198431AuE.LIZ(str, StringBuilderCache.release(sb));
        }
        InterfaceC2195751Apu interfaceC2195751Apu = (InterfaceC2195751Apu) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2195751Apu != null) {
            c18rhLJIIJ = interfaceC2195751Apu.LJIIJ();
        } else {
            c18rhLJIIJ = null;
        }
        this.h = c18rhLJIIJ;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onRegister(String namespcae) {
        Intrinsics.checkNotNullParameter(namespcae, "namespcae");
        super.onRegister(namespcae);
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.LJJJJI(this);
            interfaceC2194661Ao9.LJJJIL(this);
        }
        this.e = new C2198021AtZ(new WeakReference(this));
        if (!this.a) {
            LJJJLL();
        }
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean play(C18RH c18rh) throws JSONException {
        boolean zLJJJLL = LJJJLL();
        String str = i;
        if (zLJJJLL) {
            try {
                C2194691AoC.LIZIZ("audiofocus_request_granted");
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.plu.aud11", "pl", "java/lang/Exception", ProfileManager.VERSION);
                C2198431AuE.LIZ(str, "Logging audio focus result failed.");
                return false;
            }
        }
        try {
            C2194691AoC.LIZIZ("audiofocus_request_failed");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.plu.aud11", "pl", "java/lang/Exception", ProfileManager.VERSION);
            C2198431AuE.LIZ(str, "Logging audio focus result failed.");
        }
        C2198431AuE.LIZ(str, "Request audio focus failed, we intercept this play operation.");
        return true;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean resume(C18RH c18rh) throws JSONException {
        boolean zLJJJLL = LJJJLL();
        String str = i;
        if (zLJJJLL) {
            try {
                C2194691AoC.LIZIZ("audiofocus_request_granted");
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.plu.aud11", "res3", "java/lang/Exception", ProfileManager.VERSION);
                C2198431AuE.LIZ(str, "Logging audio focus result failed.");
                return false;
            }
        }
        try {
            C2194691AoC.LIZIZ("audiofocus_request_failed");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.plu.aud11", "res3", "java/lang/Exception", ProfileManager.VERSION);
            C2198431AuE.LIZ(str, "Logging audio focus result failed.");
        }
        C2198431AuE.LIZ(str, "Request audio focus failed, we intercept this resume operation.");
        return true;
    }

    @Override // X.InterfaceC2199991Awk
    public final boolean stop(C18RH c18rh) throws JSONException {
        if (QmiHandler.hasMessages2((Handler) this.c.getValue(), 1)) {
            QmiHandler.removeMessages2((Handler) this.c.getValue(), 1);
            C2198431AuE.LIZ(i, "Found pending execute pause task when stop invoked, remove this task immediate.");
        }
        this.g = System.currentTimeMillis() + 1000;
        LJJJLIIL();
        return false;
    }

    public AudioFocusControllerService(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.b = applicationContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 955));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 954));
        this.e = new C2198021AtZ(new WeakReference(this));
    }
}
