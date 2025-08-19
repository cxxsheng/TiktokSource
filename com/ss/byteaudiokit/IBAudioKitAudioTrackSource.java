package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitAudioFrame;
import com.ss.byteaudiokit.type.BAudioKitReadOptions;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioTrackSource {
    int read(BAudioKitAudioFrame bAudioKitAudioFrame, BAudioKitReadOptions bAudioKitReadOptions);

    int seekTo(int i);

    int start();

    int stop();
}
