package com.bytedance.ott.sourceui.api.interfaces;

/* loaded from: classes45.dex */
public interface ICastSourcePlayControlListener {
    void onAdjustVolumeFromHost(boolean z);

    void onChangeControlBtnStatus(boolean z);

    void onChangeEpisodeClickFromHost();

    void onPauseClickFromHost();

    void onPlayClickFromHost();

    void onSeekFromHost(long j);

    public static final class DefaultImpls {
        public static void onChangeControlBtnStatus(ICastSourcePlayControlListener iCastSourcePlayControlListener, boolean z) {
        }

        public static /* synthetic */ void onAdjustVolumeFromHost$default(ICastSourcePlayControlListener iCastSourcePlayControlListener, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = false;
                }
                iCastSourcePlayControlListener.onAdjustVolumeFromHost(z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAdjustVolumeFromHost");
        }
    }
}
