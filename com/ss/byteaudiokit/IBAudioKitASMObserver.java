package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitMsgErrorWhat;
import com.ss.byteaudiokit.type.BAudioKitMsgInfoWhat;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamState;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamType;

/* loaded from: classes49.dex */
public interface IBAudioKitASMObserver {
    void onError(String str, BAudioKitMsgErrorWhat bAudioKitMsgErrorWhat, int i, String str2);

    void onInfo(String str, BAudioKitMsgInfoWhat bAudioKitMsgInfoWhat, int i, String str2);

    void onStreamStateChanged(String str, BAudioKitAudioStreamType bAudioKitAudioStreamType, BAudioKitAudioStreamState bAudioKitAudioStreamState, String str2);

    void onVolumeChanged(String str, int i, boolean z, boolean z2, String str2);
}
