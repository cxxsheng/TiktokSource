package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioMetaData;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioStreamSource {
    BAudioKitAudioMetaData getInputFormat();

    int read(String str, BAudioKitAudioFrame bAudioKitAudioFrame);

    int startStream();

    int stopStream();
}
