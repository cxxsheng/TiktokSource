package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitProcessorDescriptor;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioMetaData;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioProcessor {
    BAudioKitProcessorDescriptor getDescriptor();

    BAudioKitAudioMetaData getInputFormat();

    int process(BAudioKitAudioFrame bAudioKitAudioFrame);

    int start();

    int stop();
}
