package com.bytedance.android.livesdkapi.service;

import X.C17NH;
import X.InterfaceC935240aKt;
import X.InterfaceC935650aLY;
import android.os.Bundle;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.performance.IPerformanceCacheData;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdkapi.service.IPerformanceManager")
/* loaded from: classes25.dex */
public interface IPerformanceManager extends IService, IMiddleWarePerformanceManager {
    void addNetworkObserver(InterfaceC935240aKt interfaceC935240aKt);

    IPerformanceCacheData createPerformanceCacheData();

    void forceStopLoadStallMonitor(long j);

    int getBatteryChange();

    double getBatteryCurrent();

    int getBatteryLevel();

    double getCpuRate();

    double getCpuSpeed();

    int getCurrentMusicVolume();

    long getDeviceAvailable();

    long getDeviceThreshold();

    long getDeviceTotal();

    double getEffectProcessTextureTime();

    double getEffectPureAlgorithmTime();

    double getEffectPureRenderTime();

    double getEffectWaitAlgorithmTime();

    float getFps();

    float getFpsInMin();

    float getFrameIntervalMillis();

    double getGpuUsed();

    long getGraphics();

    long getJavaHeapFree();

    long getJavaHeapLeave();

    long getJavaHeapSum();

    long getJavaHeapTotal();

    int getMaxMusicVolume();

    String getModule();

    Set<String> getModulesInfo();

    long getNativeHeapLeave();

    long getNativeHeapSum();

    int getNetQuality();

    long getPoorNet();

    long getPssDalvik();

    long getPssTotal();

    String getScene();

    double getStreamRealFps();

    double getStreamRenderFps();

    float getTemperature();

    float getUIStallDuration();

    float getUIStallRate();

    double getVideoCaptureFps();

    /* synthetic */ boolean hasDegrade();

    boolean isDeviceMemLow();

    void monitorPerformance(String str);

    void onAudioStall(Long l);

    void onCommerceLoaded(long j, String str);

    void onContinueShowStart(long j, String str);

    void onDirectShowStart(long j, String str);

    void onEffectiveConnectionTypeChanged(int i);

    void onEnterFullScreenClean();

    void onEnterPlay();

    void onEnterRoom(Bundle bundle);

    void onExitPlay();

    void onExitRoom();

    void onFastGiftLoaded(long j, String str);

    void onFirstFrameReady(long j, String str);

    void onGiftLoaded(long j, String str);

    void onInitRoomStart(long j, String str);

    void onLeaveFullScreenClean();

    void onModuleStart(String str, Map<String, String> map);

    void onModuleStop(String str);

    void onMultiModuleStart(String str, int i);

    void onMultiModuleStart(String str, String str2);

    void onMultiModuleStart(String str, JSONArray jSONArray);

    void onMultiModuleStart(String str, JSONObject jSONObject);

    void onMultiModuleStop(String str);

    void onOtherWidgetLoadStart(long j, String str);

    void onP0WidgetLoadStart(long j, String str);

    void onP0WidgetLoaded(long j, String str);

    void onP1WidgetLoadStart(long j, String str);

    void onP1WidgetLoaded(long j, String str);

    void onP2WidgetLoadStart(long j, String str);

    void onP2WidgetLoaded(long j, String str);

    void onPacketLossComputed(int i, double d, double d2, double d3, double d4);

    void onPartShowStart(long j, String str);

    void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3);

    void onRoomFragmentCreated(long j, String str);

    void onStreamNetStall(Long l);

    void onStreamNetStallEnd();

    void onStreamNetStallStart();

    void onTTNetDetectResult(String str);

    void onVideoRenderStall(Long l);

    void onWidgetLoaded(long j, String str);

    void release(int i);

    void releaseFpsMonitor(String str);

    void releaseVideoPlayer();

    void removeNetworkObserver(InterfaceC935240aKt interfaceC935240aKt);

    void reportMemoryWhenEnterLivePage(Fragment fragment, boolean z);

    void sendLog(long j, String str);

    void setEffectInfo(double d, double d2, double d3, double d4, String str);

    void setIsAnchor(boolean z);

    void setIsLive(boolean z);

    void setIsMultiProcess(int i);

    void setIsRestartBroadcast(boolean z);

    void setPushStreamInfo(double d, double d2, double d3);

    void setStreamType(int i);

    void setStreamType(C17NH c17nh);

    void startLoadStallMonitor(long j);

    void startMkStallMonitor(long j);

    void startMkStallMonitorForAnchor(long j, boolean z);

    void startMonitorFps(String str);

    void startMonitorFps(String str, Window window);

    void startOpenLiveMonitor(String str);

    void startPushStreamMonitor(String str);

    void startTimerMonitor(int i);

    void stopMkStallMonitor(long j, String str, String str2, boolean z, Function0<Unit> function0);

    void stopMkStallMonitorAnchor(long j, String str, String str2, String str3);

    void stopMonitorFps(String str, InterfaceC935650aLY interfaceC935650aLY);

    void stopTimerMonitor(int i);
}
