package com.ss.android.ugc.aweme.search.asr.ability;

import X.InterfaceC1201170hFo;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AsrRecorder {
    public final InterfaceC1201170hFo LIZ;
    public final TokenCert LIZIZ;
    public final TokenCert LIZJ;
    public final int LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public AudioRecord LJI;
    public AudioManager LJII;
    public final byte[] LJIIIIZZ;
    public TransmitHandler LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public volatile boolean LJIIL;

    public final void LIZ() {
        this.LJI = new AudioRecord(7, 16000, 16, 2, this.LIZLLL);
        this.LJII = (AudioManager) ContextCompat.getSystemService(AppContextManager.INSTANCE.getApplicationContext(), AudioManager.class);
    }

    public AsrRecorder(InterfaceC1201170hFo asrContext) {
        Intrinsics.checkNotNullParameter(asrContext, "asrContext");
        this.LIZ = asrContext;
        TokenCert.Companion companion = TokenCert.Companion;
        this.LIZIZ = companion.with("bpea-voice_search_start_record");
        this.LIZJ = companion.with("bpea-voice_search_stop_record");
        companion.with("bpea-voice_search_release_record");
        asrContext.LJII();
        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
        this.LIZLLL = minBufferSize;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(642));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new Function0<AudioFocusRequest>() { // from class: com.ss.android.ugc.aweme.search.asr.ability.AsrRecorder$audioFocusRequest$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AudioFocusRequest invoke() {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest.Builder willPauseWhenDucked = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setWillPauseWhenDucked(false);
                    AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = (AudioManager.OnAudioFocusChangeListener) this.this$0.LJ.getValue();
                    if (onAudioFocusChangeListener != null) {
                        CallbackContextCarrier.captureAndSet(onAudioFocusChangeListener);
                    }
                    return willPauseWhenDucked.setOnAudioFocusChangeListener(onAudioFocusChangeListener).build();
                }
                return null;
            }
        });
        this.LJIIIIZZ = new byte[minBufferSize];
    }
}
