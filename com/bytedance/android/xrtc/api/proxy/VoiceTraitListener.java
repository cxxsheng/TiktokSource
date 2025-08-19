package com.bytedance.android.xrtc.api.proxy;

import X.C1ISD;
import X.C1ISF;

/* loaded from: classes49.dex */
public interface VoiceTraitListener {
    void audioClose();

    void audioFlush();

    int audioOpen(C1ISF c1isf);

    void audioPause();

    void audioResume();

    int audioWrite(C1ISD c1isd);

    int getLatency();
}
