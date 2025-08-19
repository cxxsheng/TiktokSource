package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.cast.entity.play.OnCastPlayResultInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;

/* loaded from: classes45.dex */
public interface ICastSourceUIPlayerListener {

    public static final class DefaultImpls {
        public static void onCastPlayResult(ICastSourceUIPlayerListener iCastSourceUIPlayerListener, OnCastPlayResultInfo onCastPlayResultInfo) {
        }

        public static void onDeviceParamsUpdate(ICastSourceUIPlayerListener iCastSourceUIPlayerListener, String str) {
        }

        public static void onPlayCommandSuccess(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
        }

        public static void onReceiveMediaInfoChanged(ICastSourceUIPlayerListener iCastSourceUIPlayerListener, PlayMediaInfo playMediaInfo) {
        }

        public static void onSwitchDecodeTypeResult(ICastSourceUIPlayerListener iCastSourceUIPlayerListener, int i) {
        }

        public static void onVideoSwitched(ICastSourceUIPlayerListener iCastSourceUIPlayerListener, String str, String str2, boolean z, int i) {
        }
    }

    void onCastPlayResult(OnCastPlayResultInfo onCastPlayResultInfo);

    void onComplete();

    void onDeviceParamsUpdate(String str);

    void onLoading();

    void onPaused();

    void onPlay();

    void onPlayCommandSuccess();

    void onPlayError(int i, int i2, String str);

    void onPlayerDeviceChanged(ICastSourceUIDevice iCastSourceUIDevice);

    void onPositionUpdate(long j, long j2);

    void onReceiveMediaInfoChanged(PlayMediaInfo playMediaInfo);

    void onResolutionChanged(ResolutionInfo resolutionInfo);

    void onStopPlay();

    void onSwitchDecodeTypeResult(int i);

    void onVideoSwitched(String str, String str2, boolean z, int i);
}
