package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin;

import X.AbstractC2200471AxW;
import X.C2200371AxM;
import X.C2200421AxR;
import X.C2200481AxX;
import X.C2349611GrU;
import X.C2349701Grd;
import X.InterfaceC2200441AxT;
import X.InterfaceC2349971Gs4;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.AudioFocusControllerPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AudioFocusControllerPlugin extends AbstractC2200471AxW implements InterfaceC2349971Gs4 {
    public static final String g = AudioFocusControllerPlugin.class.getSimpleName();
    public final Context b;
    public final Lazy c;
    public final Lazy d;
    public C2200421AxR e;
    public long f;

    @Override // X.InterfaceC2349971Gs4
    public final C2349611GrU LJIIIZ(C2349611GrU c2349611GrU) {
        return c2349611GrU;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean seek() {
        return false;
    }

    public final boolean LJIJ() {
        C2200421AxR c2200421AxR = this.e;
        if (c2200421AxR != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus((AudioManager) this.d.getValue(), c2200421AxR, 3, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2349911Gry
    public final void onDetach() {
        InterfaceC2200441AxT interfaceC2200441AxT;
        LJIIZILJ();
        C2200481AxX c2200481AxX = this.a;
        if (c2200481AxX != null && (interfaceC2200441AxT = c2200481AxX.LIZLLL) != null) {
            interfaceC2200441AxT.LJ(this);
        }
        this.e = null;
    }

    public final void LJIIZILJ() {
        try {
            C2200421AxR c2200421AxR = this.e;
            if (c2200421AxR != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus((AudioManager) this.d.getValue(), c2200421AxR);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.plu.AudioFocusControllerPlugin", "abafoc", "java/lang/Throwable", ProfileManager.VERSION);
            C2349701Grd.LIZ.LIZIZ(g, th.getMessage());
        }
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349911Gry
    public final void LJIILLIIL(C2200481AxX attachInfo) {
        Intrinsics.checkNotNullParameter(attachInfo, "attachInfo");
        this.a = attachInfo;
        InterfaceC2200441AxT interfaceC2200441AxT = attachInfo.LIZLLL;
        if (interfaceC2200441AxT != null) {
            interfaceC2200441AxT.LJIIJJI(this);
        }
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZJ(C2200371AxM c2200371AxM) {
        String str;
        if (c2200371AxM != null) {
            str = c2200371AxM.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "PAUSE_FROM_LOSS_FOCUS")) {
            C2349701Grd.LIZ.LIZJ(g, "Pause reason is loss focus, we needn't release audio focus for help us can retrieve focus again.");
            return false;
        }
        LJIIZILJ();
        return false;
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZLLL(C2200371AxM c2200371AxM) {
        if (LJIJ()) {
            return false;
        }
        C2349701Grd.LIZ.LIZJ(g, "Request audio focus failed, we intercept this resume operation.");
        return true;
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void LJ(ErrorCode errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        LJIIZILJ();
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        String str = g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("abandon focus because of onError: ");
        sb.append(errorCode);
        c2349701Grd.LIZIZ(str, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LJFF(C2200371AxM c2200371AxM) {
        if (LJIJ()) {
            return false;
        }
        C2349701Grd.LIZ.LIZLLL(g, "Request audio focus failed, we intercept this play operation.");
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1AxR] */
    public AudioFocusControllerPlugin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.b = applicationContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 137));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 136));
        final WeakReference weakReference = new WeakReference(this);
        this.e = new AudioManager.OnAudioFocusChangeListener(weakReference) { // from class: X.1AxR
            public AsyncContext _async_context;
            public final WeakReference<AudioFocusControllerPlugin> a;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "weakRef");
                this.a = weakReference;
            }

            public final void LIZ(int i) {
                InterfaceC2200331AxI interfaceC2200331AxI;
                String str;
                AudioFocusControllerPlugin audioFocusControllerPlugin = this.a.get();
                if (audioFocusControllerPlugin == null) {
                    return;
                }
                boolean z = true;
                if (i != -2 && i != -1) {
                    if (i == 1) {
                        C2349701Grd.LIZ.LIZJ(AudioFocusControllerPlugin.g, "AUDIOFOCUS_GAIN, and resume the play");
                        C2200481AxX c2200481AxX = audioFocusControllerPlugin.a;
                        if (c2200481AxX != null && (interfaceC2200331AxI = c2200481AxX.LJ) != null) {
                            if (interfaceC2200331AxI.LIZ() != PlaybackState.PLAYBACK_STATE_PAUSED) {
                                z = false;
                            }
                            C2200371AxM c2200371AxMLJIIJ = interfaceC2200331AxI.LJIIJ();
                            if (c2200371AxMLJIIJ != null) {
                                str = c2200371AxMLJIIJ.LIZ;
                            } else {
                                str = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(str, "PAUSE_FROM_LOSS_FOCUS");
                            if (z && zAreEqual) {
                                interfaceC2200331AxI.LIZLLL(null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (System.currentTimeMillis() > audioFocusControllerPlugin.f) {
                    ((Handler) audioFocusControllerPlugin.c.getValue()).sendEmptyMessageDelayed(1, 1000L);
                } else {
                    C2349701Grd.LIZ(AudioFocusControllerPlugin.g);
                    audioFocusControllerPlugin.LJIJ();
                }
            }
        };
    }

    @Override // X.InterfaceC2349971Gs4
    public final boolean LIZIZ(C2200371AxM c2200371AxM) {
        if (QmiHandler.hasMessages2((Handler) this.c.getValue(), 1)) {
            QmiHandler.removeMessages2((Handler) this.c.getValue(), 1);
            C2349701Grd.LIZ.LIZJ(g, "Found pending execute pause task when stop invoked, remove this task immediate.");
        }
        this.f = System.currentTimeMillis() + 1000;
        LJIIZILJ();
        return false;
    }

    @Override // X.AbstractC2200471AxW, X.InterfaceC2349921Grz
    public final void LJIIJJI(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (currentState == PlaybackState.PLAYBACK_STATE_ERROR || currentState == PlaybackState.PLAYBACK_STATE_STOPPED) {
            LJIIZILJ();
            C2349701Grd c2349701Grd = C2349701Grd.LIZ;
            String str = g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("abandon focus because of: ");
            sb.append(currentState);
            c2349701Grd.LIZJ(str, StringBuilderCache.release(sb));
        }
    }
}
