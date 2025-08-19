package com.ss.android.ugc.aweme.teen.speech.api.services;

import com.ss.android.ugc.aweme.teen.speech.api.interfaces.AsrListener;

/* loaded from: classes43.dex */
public interface ISpeechService {
    void finishTalking();

    void removeListener();

    void setListener(AsrListener asrListener);

    void startEngine();

    void stopEngine();
}
