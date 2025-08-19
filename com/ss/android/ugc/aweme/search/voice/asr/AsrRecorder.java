package com.ss.android.ugc.aweme.search.voice.asr;

import X.C1170050gRc;
import X.C1172920gWF;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.voice.component.AbsVosComponent;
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
    public final AbsVosComponent LIZ;
    public final TokenCert LIZIZ;
    public final TokenCert LIZJ;
    public final TokenCert LIZLLL;
    public final int LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public AudioRecord LJIIIIZZ;
    public Boolean LJIIIZ;
    public final byte[] LJIIJ;
    public PthreadHandlerThreadV2 LJIIJJI;
    public TransmitHandler LJIIL;
    public volatile boolean LJIILIIL;
    public volatile boolean LJIILJJIL;
    public volatile boolean LJIILL;
    public volatile boolean LJIILLIIL;

    public final void LIZ() {
        AudioRecord audioRecord = this.LJIIIIZZ;
        if (audioRecord == null || audioRecord.getState() == 0) {
            this.LJIIIIZZ = new AudioRecord(7, 16000, 16, 2, this.LJ);
        }
        C1170050gRc.LIZ("AsrRecord start running");
        AudioManager audioManager = (AudioManager) this.LJII.getValue();
        if (audioManager != null) {
            this.LJIIIZ = Boolean.valueOf(audioManager.isSpeakerphoneOn());
            audioManager.setSpeakerphoneOn(true);
        }
        AudioManager audioManager2 = (AudioManager) this.LJII.getValue();
        if (audioManager2 != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.LJI.getValue();
                if (audioFocusRequest != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, audioFocusRequest);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, (AudioManager.OnAudioFocusChangeListener) this.LJFF.getValue(), 3, 2);
            }
        }
        AudioRecord audioRecord2 = this.LJIIIIZZ;
        if (audioRecord2 != null) {
            AudioRecordEntry.Companion.startRecording(audioRecord2, this.LIZIZ);
        }
        C1172920gWF.LIZ(this.LIZ.LJIIIZ().B, Boolean.TRUE);
    }

    public final void LIZIZ() {
        boolean zBooleanValue;
        AudioRecord audioRecord = this.LJIIIIZZ;
        if (audioRecord != null) {
            AudioRecordEntry.Companion.stop(audioRecord, this.LIZJ);
        }
        AudioManager audioManager = (AudioManager) this.LJII.getValue();
        if (audioManager != null) {
            Boolean bool = this.LJIIIZ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            audioManager.setSpeakerphoneOn(zBooleanValue);
        }
        AudioManager audioManager2 = (AudioManager) this.LJII.getValue();
        if (audioManager2 != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = (AudioFocusRequest) this.LJI.getValue();
                if (audioFocusRequest != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager2, audioFocusRequest);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, (AudioManager.OnAudioFocusChangeListener) this.LJFF.getValue());
            }
        }
        C1170050gRc.LIZ("AsrRecord stop running");
        C1172920gWF.LIZ(this.LIZ.LJIIIZ().B, Boolean.FALSE);
    }

    public AsrRecorder(AbsVosComponent component) {
        int minBufferSize;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        TokenCert.Companion companion = TokenCert.Companion;
        this.LIZIZ = companion.with("bpea-voice_search_start_record");
        this.LIZJ = companion.with("bpea-voice_search_stop_record");
        this.LIZLLL = companion.with("bpea-voice_search_release_record");
        VoiceSearchExperiment.Config configZk1 = component.LJIIIZ().Zk1();
        if (configZk1 != null && (numValueOf = Integer.valueOf(configZk1.getAudioCacheDuration())) != null && numValueOf.intValue() > 0) {
            minBufferSize = numValueOf.intValue() * 40;
        } else {
            minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        }
        this.LJ = minBufferSize;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(964));
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<AudioFocusRequest>() { // from class: com.ss.android.ugc.aweme.search.voice.asr.AsrRecorder$audioFocusRequest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AudioFocusRequest invoke() {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest.Builder willPauseWhenDucked = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setWillPauseWhenDucked(false);
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) this.this$0.LJFF.getValue();
                    if (onAudioFocusChangeListener != null) {
                        CallbackContextCarrier.captureAndSet(onAudioFocusChangeListener);
                    }
                    return willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener).build();
                }
                return null;
            }
        });
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(965));
        this.LJIIJ = new byte[minBufferSize];
    }
}
