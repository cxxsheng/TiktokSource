package com.bytedance.android.livesdkapi.minigame;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public interface LiveStreamCallback {

    public static final class DefaultImpls {
        public static void onNetworkStatus(LiveStreamCallback liveStreamCallback, int i) {
        }
    }

    void onAudioCaptureChanged(ArrayList<Bundle> arrayList);

    void onFpsInfo(float f);

    void onInfo(float f);

    void onNetworkLow();

    void onNetworkStatus(int i);

    void onReconnect();

    void onReconnected();

    void onStreamEnd(int i, StreamErrorExtra streamErrorExtra);

    void onStreamStart();

    void onVideoCaptureChanged(ArrayList<Bundle> arrayList);
}
