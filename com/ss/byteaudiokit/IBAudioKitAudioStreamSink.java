package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioMetaData;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamSinkPositionType;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioStreamSink {
    BAudioKitAudioMetaData getOutputFormat();

    BAudioKitAudioStreamSinkPositionType getPostionType();

    int write(String str, BAudioKitAudioFrame bAudioKitAudioFrame);

    int writeEncodedFrame(String str, BAudioKitAudioFrame bAudioKitAudioFrame);
}
