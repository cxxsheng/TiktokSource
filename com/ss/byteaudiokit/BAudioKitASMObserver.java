package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitMsgErrorWhat;
import com.ss.byteaudiokit.type.BAudioKitMsgInfoWhat;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamState;
import com.ss.byteaudiokit.type.stream.BAudioKitAudioStreamType;

/* loaded from: classes49.dex */
public class BAudioKitASMObserver {
    public IBAudioKitASMObserver observer;

    public void setASMObserver(IBAudioKitASMObserver iBAudioKitASMObserver) {
        this.observer = iBAudioKitASMObserver;
    }

    public BAudioKitASMObserver(IBAudioKitASMObserver iBAudioKitASMObserver) {
        this.observer = iBAudioKitASMObserver;
    }

    public void onError(String str, BAudioKitMsgErrorWhat bAudioKitMsgErrorWhat, int i, String str2) {
        IBAudioKitASMObserver iBAudioKitASMObserver = this.observer;
        if (iBAudioKitASMObserver != null) {
            iBAudioKitASMObserver.onError(str, bAudioKitMsgErrorWhat, i, str2);
        }
    }

    public void onInfo(String str, BAudioKitMsgInfoWhat bAudioKitMsgInfoWhat, int i, String str2) {
        IBAudioKitASMObserver iBAudioKitASMObserver = this.observer;
        if (iBAudioKitASMObserver != null) {
            iBAudioKitASMObserver.onInfo(str, bAudioKitMsgInfoWhat, i, str2);
        }
    }

    public void onStreamStateChanged(String str, BAudioKitAudioStreamType bAudioKitAudioStreamType, BAudioKitAudioStreamState bAudioKitAudioStreamState, String str2) {
        IBAudioKitASMObserver iBAudioKitASMObserver = this.observer;
        if (iBAudioKitASMObserver != null) {
            iBAudioKitASMObserver.onStreamStateChanged(str, bAudioKitAudioStreamType, bAudioKitAudioStreamState, str2);
        }
    }

    public void onVolumeChanged(String str, int i, boolean z, boolean z2, String str2) {
        IBAudioKitASMObserver iBAudioKitASMObserver = this.observer;
        if (iBAudioKitASMObserver != null) {
            iBAudioKitASMObserver.onVolumeChanged(str, i, z, z2, str2);
        }
    }
}
