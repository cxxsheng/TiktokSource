package com.ss.android.ugc.aweme.teen.speech.services;

import X.C2279331E3k;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.aweme.teen.speech.api.interfaces.AsrListener;
import com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SpeechServiceImpl implements ISpeechService {
    public static volatile SpeechServiceImpl LIZ;

    public static SpeechServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SpeechServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SpeechServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void finishTalking() {
        SpeechEngine speechEngine = C2279331E3k.LIZ;
        SpeechEngine speechEngine2 = C2279331E3k.LIZ;
        if (speechEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
            speechEngine2 = null;
        }
        speechEngine2.sendDirective(1100, "", TokenCert.Companion.with("bpea-teen_voice_search_finish_talking"));
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void removeListener() {
        SpeechEngine speechEngine = C2279331E3k.LIZ;
        SpeechEngine speechEngine2 = C2279331E3k.LIZ;
        if (speechEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
            speechEngine2 = null;
        }
        speechEngine2.setListener(null);
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void stopEngine() {
        SpeechEngine speechEngine = C2279331E3k.LIZ;
        SpeechEngine speechEngine2 = C2279331E3k.LIZ;
        if (speechEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
            speechEngine2 = null;
        }
        speechEngine2.sendDirective(1001, "", TokenCert.Companion.with("bpea-teen_voice_search_stop_record"));
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void startEngine() {
        if (!C2279331E3k.LIZIZ) {
            C2279331E3k.LIZ();
        }
        SpeechEngine speechEngine = C2279331E3k.LIZ;
        SpeechEngine speechEngine2 = null;
        if (speechEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
            speechEngine = null;
        }
        TokenCert.Companion companion = TokenCert.Companion;
        speechEngine.sendDirective(2001, "", companion.with("bpea-teen_voice_search_stop_record_before_start"));
        SpeechEngine speechEngine3 = C2279331E3k.LIZ;
        if (speechEngine3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
        } else {
            speechEngine2 = speechEngine3;
        }
        speechEngine2.sendDirective(1000, "", companion.with("bpea-teen_voice_search_start_record"));
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void setListener(final AsrListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SpeechEngine speechEngine = C2279331E3k.LIZ;
        SpeechEngine speechEngine2 = C2279331E3k.LIZ;
        if (speechEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
            speechEngine2 = null;
        }
        speechEngine2.setListener(new SpeechEngine.SpeechListener() { // from class: X.1Bam
            @Override // com.bytedance.speech.speechengine.SpeechEngine.SpeechListener
            public final void onSpeechMessage(int i, byte[] bArr, int i2) {
                listener.onSpeechMessage(i, bArr, i2);
            }
        });
    }
}
