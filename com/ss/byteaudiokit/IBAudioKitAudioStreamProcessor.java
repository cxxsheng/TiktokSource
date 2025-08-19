package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamProcessorPositionType;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioStreamProcessor {
    BAudioKitAudioStreamProcessorPositionType getPositionType();

    int process(BAudioKitAudioFrame bAudioKitAudioFrame);
}
