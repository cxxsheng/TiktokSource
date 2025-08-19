package com.ss.android.vesdk.audio;

import X.InterfaceC1763680vt5;

/* loaded from: classes30.dex */
public interface VEAudioCaptureListener extends InterfaceC1763680vt5 {
    @Override // X.InterfaceC1763680vt5
    /* synthetic */ void onError(int i, int i2, String str);

    @Override // X.InterfaceC1763680vt5
    /* synthetic */ void onInfo(int i, int i2, double d, Object obj);

    void onReceive(VEAudioSample vEAudioSample);
}
