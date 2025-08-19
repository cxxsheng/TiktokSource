package com.ss.android.ugc.aweme.plugin.xground.player.api;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.cloudplay.common.api.IDebugDelegate;
import com.bytedance.cloudplay.common.model.CloudGameState;
import com.bytedance.cloudplay.common.model.MediaTypeEnhancementConfig;
import com.bytedance.cloudplay.common.render.ProcessorType;
import com.bytedance.cloudplay.common.render.RenderState;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public interface XplayViewInterface {
    void attachContext(Context context);

    void detectDelay();

    void disableGestureRecognizer(boolean z);

    void enableAudio(boolean z);

    void enableAudioCapture(boolean z);

    void enableVideo(boolean z);

    void enableVideoFrame(Boolean bool);

    CloudGameState getCloudGameState();

    int getCodeForQueueFull();

    @Deprecated(message = "")
    int getCodeForStop();

    IResolutionInfo getCurrentResolutionInfo();

    String getDebugInfo();

    IResolutionInfo getDefaultResolutionInfo();

    int getGameMouseState();

    RenderState getRenderState();

    Bitmap getScreenshot();

    List<IResolutionInfo> getSupportResolutionInfos();

    View getView();

    void hideKeyboard();

    void init(XplayStartParams xplayStartParams, PlayerListener playerListener);

    void initCore(PlayerListener playerListener);

    void initRequest(XplayStartParams xplayStartParams, PlayerListener playerListener);

    void initWithQueue(IQueueToken iQueueToken, PlayerListener playerListener);

    void initWithSkipQueue(PlayerListener playerListener);

    void initWithSwitchQueueByWatchAd(IQueueToken iQueueToken, PlayerListener playerListener);

    boolean isEnableAudio();

    boolean isEnableVideo();

    boolean isPlaying();

    IQueueToken joinQueue();

    void lockScreenOrientation();

    void notifyContainerState(long j, boolean z);

    void pausePlay();

    void play();

    void pureDetect(Function2<? super Integer, ? super Integer, Unit> function2);

    void quitQueue(IQueueToken iQueueToken);

    void resumePlay();

    void sendCustomMessage(String str, ITransfer$SendListener iTransfer$SendListener);

    void sendCustomMsg2Middleware(String str);

    void sendFrequentCustomMessage(String str);

    void sendGamePadKeyEvent(int i, int i2, int i3);

    void sendKeyBoardEvent(int i, int i2);

    @Deprecated(message = "")
    void sendKeyBoardEvent(int i, int i2, int i3);

    boolean sendKeyEvent(int i);

    void sendMouseEvent(int i, int i2, int i3, int i4, float f, float f2, float f3, float f4, float f5, float f6, float f7);

    void sendStreamingParameter(int i, int i2, int i3, int i4, int i5);

    int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig);

    void setDebugDelegate(IDebugDelegate iDebugDelegate);

    void setPureDetectCallback(Function2<? super Integer, ? super Integer, Unit> function2);

    void setQueueStateListener(IQueueStateListener iQueueStateListener);

    void setVideoProcessor(ProcessorType processorType);

    void showKeyboard(boolean z);

    int startNetworkDetection();

    void stop();

    void stop(boolean z);

    void stopNetworkDetection();

    int switchRemoteSimulcastStreamType(int i);

    void switchResolution(int i);

    void updateDisplaySize();

    void updateEnableAudioFrame(boolean z);

    void updateRenderToView(boolean z);

    void updateScreenOrientation();
}
