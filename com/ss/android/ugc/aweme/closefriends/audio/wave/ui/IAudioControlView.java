package com.ss.android.ugc.aweme.closefriends.audio.wave.ui;

/* loaded from: classes24.dex */
public interface IAudioControlView {

    public static final class DefaultImpls {
        public static void onBufferingState(IAudioControlView iAudioControlView) {
        }

        public static void onErrorState(IAudioControlView iAudioControlView) {
        }

        public static void onNonPlayingState(IAudioControlView iAudioControlView) {
        }

        public static void onPlayingState(IAudioControlView iAudioControlView) {
        }

        public static void onRenderFirstFrame(IAudioControlView iAudioControlView) {
        }
    }

    void onBufferingState();

    void onErrorState();

    void onNonPlayingState();

    void onPlayingState();

    void onRenderFirstFrame();
}
