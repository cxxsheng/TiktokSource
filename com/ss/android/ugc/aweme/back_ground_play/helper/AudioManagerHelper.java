package com.ss.android.ugc.aweme.back_ground_play.helper;

import X.C20141013kb;
import X.InterfaceC20207113vG;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AudioManagerHelper implements AudioManager.OnAudioFocusChangeListener {
    public AsyncContext _async_context;
    public final Context a;
    public AudioManager b;
    public boolean c;
    public InterfaceC20207113vG d;
    public final Lazy e;

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ() {
        try {
            ALog.i("AudioManagerHelper", "abandon audio focus");
            AudioManager audioManager = this.b;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.h.aud49", "abandonAudioFoucs", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AudioManagerHelper", "abandon audio focus failed", e);
        }
    }

    public final void LIZJ() {
        try {
            ALog.i("AudioManagerHelper", "request audio focus");
            AudioManager audioManager = this.b;
            if (audioManager != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, this, 3, 1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.h.aud49", "reaufoc", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("AudioManagerHelper", "request audio focus failed", e);
        }
    }

    public AudioManagerHelper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.e = LazyKt__LazyJVMKt.lazy(new Function0<C20141013kb>() { // from class: com.ss.android.ugc.aweme.back_ground_play.helper.AudioManagerHelper$audioPlaybackCallback$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.13kb] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C20141013kb invoke() {
                final AudioManagerHelper audioManagerHelper = this.this$0;
                return new AudioManager.AudioPlaybackCallback() { // from class: X.13kb
                    @Override // android.media.AudioManager.AudioPlaybackCallback
                    public final void onPlaybackConfigChanged(List<AudioPlaybackConfiguration> list) {
                        AudioManager audioManager;
                        try {
                            super.onPlaybackConfigChanged(list);
                            AudioManager.AudioPlaybackCallback audioPlaybackCallback = (AudioManager.AudioPlaybackCallback) audioManagerHelper.e.getValue();
                            if (audioPlaybackCallback != null && (audioManager = audioManagerHelper.b) != null) {
                                audioManager.unregisterAudioPlaybackCallback(audioPlaybackCallback);
                            }
                            if (list != null) {
                                for (AudioPlaybackConfiguration audioPlaybackConfiguration : list) {
                                    ALog.i("AudioManagerHelper", "其他播放 usage=" + audioPlaybackConfiguration.getAudioAttributes().getUsage() + ", type=" + audioPlaybackConfiguration.getAudioAttributes().getContentType());
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac7.h.AudioManagerHelper$audioPlaybackCallback$2$1", "onPlaybackConfigChanged", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                };
            }
        });
    }

    public final void LIZIZ(int i) {
        InterfaceC20207113vG interfaceC20207113vG;
        if (!this.c) {
            return;
        }
        if (i != -3 && i != -2 && i != -1) {
            if (i != 1 && i != 2 && i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("未知的音频焦点case ");
                sb.append(i);
                ALog.e("AudioManagerHelper", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("已获取音频焦点 ");
            sb2.append(i);
            ALog.i("AudioManagerHelper", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("已丢失音频焦点 ");
        sb3.append(i);
        ALog.i("AudioManagerHelper", StringBuilderCache.release(sb3));
        InterfaceC20207113vG interfaceC20207113vG2 = this.d;
        if (interfaceC20207113vG2 == null || !interfaceC20207113vG2.isPlaying() || (interfaceC20207113vG = this.d) == null) {
            return;
        }
        interfaceC20207113vG.tryPause();
    }
}
