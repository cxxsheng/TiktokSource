package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.device.BAudioKitAudioDeviceProcessorPostionType;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioDeviceProcessor {
    BAudioKitAudioDeviceProcessorPostionType getPostionType();

    int process(BAudioKitAudioFrame bAudioKitAudioFrame);

    int start();

    int stop();
}
