package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZP4;
import X.C1573505z8;
import X.C902970ZNs;
import X.C906210Za4;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IRoomEventHub {
    MutableLiveData<Integer> getAbrSwitch();

    MutableLiveData<String> getAfterCdnDisasterToleranceStreamDataString();

    MutableLiveData<Boolean> getAllSurfaceReadyFirstFrameRender();

    MutableLiveData<Integer> getAudioRenderStall();

    MutableLiveData<Long> getAudioRenderStallNew();

    MutableLiveData<Boolean> getBackgroundHandlerRunning();

    MutableLiveData<Boolean> getBackgroundStopIn4G();

    MutableLiveData<ByteBuffer> getBinarySeiUpdate();

    MutableLiveData<IRenderView> getBindRenderView();

    MutableLiveData<Boolean> getClientMobileTrafficUsedExceed();

    MutableLiveData<Set<String>> getDisableResolutionList();

    MutableLiveData<Boolean> getExtraSurfaceReadyFirstFrameRender();

    MutableLiveData<Boolean> getFirstFrame();

    MutableLiveData<C1573505z8> getJsonObjectSeiUpdate();

    MutableLiveData<String> getLastKeyFrameSei();

    MutableLiveData<LayoutEvent> getLayoutEvent();

    MutableLiveData<Boolean> getLiveEnd();

    MutableLiveData<Boolean> getMainSurfaceReadyFirstFrameRender();

    MutableLiveData<Pair<Integer, String>> getOnNetworkQualityChanged();

    MutableLiveData<Boolean> getPlayComplete();

    MutableLiveData<JSONObject> getPlayMonitorLog();

    MutableLiveData<Boolean> getPlayPrepared();

    MutableLiveData<Boolean> getPlayResume();

    MutableLiveData<Boolean> getPlayerBlur();

    MutableLiveData<String> getPlayerMediaError();

    MutableLiveData<Boolean> getPlayerMute();

    MutableLiveData<Boolean> getPlaying();

    MutableLiveData<Boolean> getPlayingHandlerRunning();

    MutableLiveData<Long> getPtsUpdate();

    MutableLiveData<Boolean> getReleased();

    MutableLiveData<Boolean> getReset();

    MutableLiveData<Boolean> getResetSurface();

    MutableLiveData<String> getResolutionDegrade();

    boolean getResolutionRemoved();

    MutableLiveData<Boolean> getRoomFinish();

    MutableLiveData<C0ZP4> getSceneChange();

    MutableLiveData<String> getSeiUpdate();

    MutableLiveData<Integer> getSmoothSwitchResolutionError();

    MutableLiveData<Boolean> getStallEnd();

    MutableLiveData<Boolean> getStallStart();

    MutableLiveData<Boolean> getStartPullStream();

    MutableLiveData<Boolean> getStopped();

    MutableLiveData<Boolean> getSurfaceControlChange();

    MutableLiveData<Boolean> getSurfaceReady();

    MutableLiveData<Boolean> getSurfaceReadyFirstFrameRender();

    MutableLiveData<SwitchResolutionResult> getSwitchResolutionResult();

    MutableLiveData<Integer> getVideoRenderStall();

    MutableLiveData<Long> getVideoRenderStallNew();

    MutableLiveData<Pair<Integer, Integer>> getVideoSizeChanged();

    /* synthetic */ MutableLiveData<C902970ZNs> getVrBgLogUpdateOrSend();

    MutableLiveData<String> getVrEffectEvent();

    /* synthetic */ MutableLiveData<Boolean> getVrLive();

    MutableLiveData<Boolean> getVrStreamEnable();

    /* synthetic */ MutableLiveData<List<Float>> getVrViewAngleChange();

    MutableLiveData<C906210Za4> getWtnPlayEvent();

    MutableLiveData<Boolean> isSeiCropping();

    /* synthetic */ void observeException(LifecycleOwner lifecycleOwner, Observer<Map<String, String>> observer);

    void setClientMobileTrafficUsedExceed(MutableLiveData<Boolean> mutableLiveData);

    void setResolutionRemoved(boolean z);
}
