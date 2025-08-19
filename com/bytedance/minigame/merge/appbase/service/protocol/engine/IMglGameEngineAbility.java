package com.bytedance.minigame.merge.appbase.service.protocol.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.jsbridge.JsRuntime;

/* loaded from: classes4.dex */
public interface IMglGameEngineAbility {
    long addFrameSurface(Surface surface, Integer num, Integer num2, Integer num3, Integer num4);

    void addView(SurfaceView surfaceView);

    void addViewWithSize(SurfaceView surfaceView, int i, int i2);

    void bindAppContext(BdpAppContext bdpAppContext);

    void cleanup();

    void closeDrawCallStatistics();

    void closeMonitor();

    void destroyEngineInstance();

    long enterFrameTimeMs();

    void flushRecord(long j, long j2);

    GameEngineType getEngineType();

    Object getGameEngineApp();

    Handler getHandler();

    String getLastDrawCallData();

    String getMonitorData();

    long getPresentationTime();

    void init(JsRuntime jsRuntime, OnInitListener onInitListener, MonitorListener monitorListener);

    void initView(SurfaceView surfaceView);

    void isLiveStream(boolean z);

    void openDrawCallStatistics();

    void openMonitor();

    void pause();

    void post(Runnable runnable);

    void releaseRecord();

    void removeFrameSurface();

    void resume();

    Bitmap screenshot(int i);

    void setHandler(Handler handler);

    void setMediaLoaderListener(MediaLoaderListener mediaLoaderListener);

    void setup(Context context, long j);

    void setupAudioSampler(MediaCodec mediaCodec);

    long startAudioCapture();

    long startVideoRecord(long j, Surface surface, int i, Bitmap bitmap, RectF rectF);

    void stopAudioCapture(long j);

    void stopVideoRecord(long j);

    String version();
}
