package com.ss.android.ugc.aweme.teen.homepage.api.services;

import com.ss.android.ugc.aweme.teen.speech.api.interfaces.AsrListener;
import com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SpeechServiceEmptyImpl implements ISpeechService {
    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void finishTalking() {
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void removeListener() {
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void setListener(AsrListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void startEngine() {
    }

    @Override // com.ss.android.ugc.aweme.teen.speech.api.services.ISpeechService
    public final void stopEngine() {
    }
}
