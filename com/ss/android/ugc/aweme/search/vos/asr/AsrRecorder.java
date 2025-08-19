package com.ss.android.ugc.aweme.search.vos.asr;

import X.C1173580gXJ;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.ss.android.ugc.aweme.search.vos.component.VosComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AsrRecorder {
    public final VosComponent LIZ;
    public final String LIZIZ;
    public final TokenCert LIZJ;
    public final TokenCert LIZLLL;
    public final TokenCert LJ;
    public final int LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public AudioRecord LJIIIZ;
    public Boolean LJIIJ;
    public final byte[] LJIIJJI;
    public PthreadHandlerThreadV2 LJIIL;
    public TransmitHandler LJIILIIL;
    public volatile boolean LJIILJJIL;
    public volatile boolean LJIILL;
    public volatile boolean LJIILLIIL;
    public volatile boolean LJIIZILJ;

    public final AudioManager LIZ() {
        return (AudioManager) this.LJIIIIZZ.getValue();
    }

    public final void LIZIZ() {
        AudioManager audioManagerLIZ;
        AudioRecord audioRecord = this.LJIIIZ;
        if (audioRecord == null || audioRecord.getState() == 0) {
            this.LJIIIZ = new AudioRecord(7, 16000, 16, 2, this.LJFF);
        }
        AudioManager audioManagerLIZ2 = LIZ();
        if (audioManagerLIZ2 != null) {
            this.LJIIJ = Boolean.valueOf(audioManagerLIZ2.isSpeakerphoneOn());
            audioManagerLIZ2.setSpeakerphoneOn(true);
        }
        if (LIZ() != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.LJII.getValue();
                if (audioFocusRequest != null && (audioManagerLIZ = LIZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManagerLIZ, audioFocusRequest);
                }
            } else {
                AudioManager audioManagerLIZ3 = LIZ();
                if (audioManagerLIZ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManagerLIZ3, (AudioManager.OnAudioFocusChangeListener) this.LJI.getValue(), 3, 2);
                }
            }
        }
        AudioRecord audioRecord2 = this.LJIIIZ;
        if (audioRecord2 != null) {
            AudioRecordEntry.Companion.startRecording(audioRecord2, this.LIZJ);
        }
        C1173580gXJ.LIZ(this.LIZ.LJII.n, Boolean.TRUE);
    }

    public final void LIZJ() {
        AudioManager audioManagerLIZ;
        boolean zBooleanValue;
        AudioRecord audioRecord = this.LJIIIZ;
        if (audioRecord != null) {
            AudioRecordEntry.Companion.stop(audioRecord, this.LIZLLL);
        }
        AudioManager audioManagerLIZ2 = LIZ();
        if (audioManagerLIZ2 != null) {
            Boolean bool = this.LJIIJ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            audioManagerLIZ2.setSpeakerphoneOn(zBooleanValue);
        }
        if (LIZ() != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.LJII.getValue();
                if (audioFocusRequest != null && (audioManagerLIZ = LIZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManagerLIZ, audioFocusRequest);
                }
            } else {
                AudioManager audioManagerLIZ3 = LIZ();
                if (audioManagerLIZ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManagerLIZ3, (AudioManager.OnAudioFocusChangeListener) this.LJI.getValue());
                }
            }
        }
        C1173580gXJ.LIZ(this.LIZ.LJII.n, Boolean.FALSE);
    }

    public AsrRecorder(VosComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = "AsrRecorder";
        TokenCert.Companion companion = TokenCert.Companion;
        this.LIZJ = companion.with("bpea-voice_search_start_record");
        this.LIZLLL = companion.with("bpea-voice_search_stop_record");
        this.LJ = companion.with("bpea-voice_search_release_record");
        this.LJFF = 1600;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(967));
        this.LJII = LazyKt__LazyJVMKt.lazy(new Function0<AudioFocusRequest>() { // from class: com.ss.android.ugc.aweme.search.vos.asr.AsrRecorder$audioFocusRequest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AudioFocusRequest invoke() {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest.Builder willPauseWhenDucked = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setWillPauseWhenDucked(false);
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) this.this$0.LJI.getValue();
                    if (onAudioFocusChangeListener != null) {
                        CallbackContextCarrier.captureAndSet(onAudioFocusChangeListener);
                    }
                    return willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener).build();
                }
                return null;
            }
        });
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(968));
        this.LJIIJJI = new byte[1600];
    }
}
