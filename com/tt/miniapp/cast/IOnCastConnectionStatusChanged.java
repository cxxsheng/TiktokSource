package com.tt.miniapp.cast;

/* loaded from: classes43.dex */
public interface IOnCastConnectionStatusChanged {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    void onCastInfoUpdate(CastInfo castInfo);

    void onCastProgressChanged(long j, long j2);

    void onCompletion();

    void onConnectionStateChanged(int i);

    void onLoading();

    void onOtherCastConnectBuilt(CastInfo castInfo);

    void onPause();

    void onPlayStateChanged(boolean z);

    void onSeekComplete(long j, long j2);

    void onStart();

    void onStop();

    void onVolumeChanged(float f);
}
