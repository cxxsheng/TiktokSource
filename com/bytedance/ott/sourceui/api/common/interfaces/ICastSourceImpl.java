package com.bytedance.ott.sourceui.api.common.interfaces;

import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayMediaInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.interfaces.ICastBridgeCallback;
import java.util.List;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface ICastSourceImpl {

    public static final class DefaultImpls {
        public static void liveGoRealTime(ICastSourceImpl iCastSourceImpl) {
        }

        public static void sendWebCastEvent(ICastSourceImpl iCastSourceImpl, JSONObject jSONObject) {
        }
    }

    void addPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener);

    void addSearchDeviceListener(ICastSourceUISearchListener iCastSourceUISearchListener);

    void addVolume(int i);

    void bindDeviceWithQrCodeInfo(String str, boolean z, Object obj);

    boolean canContinuousPlay();

    void changeMediaInfo(PlayMediaInfo playMediaInfo, int i);

    void changeVideoResolution(String str);

    void changeVideoSpeed(float f);

    @Deprecated(message = "请使用CastSourceService#getCacheDevices")
    List<ICastSourceUIDevice> getCacheDevices();

    JSONObject getDeviceInfoByQrCode(String str);

    PlayState getPlayState();

    long getVideoDuration();

    long getVideoPlayPosition();

    void init(CastSourceUIConfig castSourceUIConfig);

    void liveGoRealTime();

    List<PlayInfo> obtainPlayList();

    void pause();

    void play(PlayInfo playInfo, ICastSourceUIDevice iCastSourceUIDevice);

    void playPreload(ICastSourceUIDevice iCastSourceUIDevice, PlayInfo playInfo);

    void removePlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener);

    void removeSearchDeviceListener(ICastSourceUISearchListener iCastSourceUISearchListener);

    void resume();

    void scanDevices();

    void seekTo(long j, boolean z);

    void sendToast(ICastSourceUIDevice iCastSourceUIDevice, String str);

    void sendWebCastEvent(JSONObject jSONObject);

    void sendWebCastEventWithResult(JSONObject jSONObject, ICastBridgeCallback iCastBridgeCallback);

    void stopPlay();

    void stopSearchDevice();

    void subVolume(int i);

    void updateDanmakuSetting(DanmakuSetting danmakuSetting);

    void updatePlayList(List<PlayInfo> list, int i);
}
