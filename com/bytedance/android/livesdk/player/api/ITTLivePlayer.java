package com.bytedance.android.livesdk.player.api;

import X.C0ZPO;
import X.C0ZVP;
import X.C0ZXX;
import X.C0ZYN;
import X.C436960Gy3;
import X.C904920ZVf;
import X.C905330ZWu;
import X.C905900ZYz;
import X.C905990ZZi;
import X.C906000ZZj;
import X.C906070ZZq;
import X.C906110ZZu;
import X.C906120ZZv;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.ss.texturerender.VideoSurface;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ITTLivePlayer {

    public @interface Headers {
        public static final C0ZXX Companion = C0ZXX.LIZ;
    }

    boolean C();

    void D();

    void E();

    void F(C904920ZVf c904920ZVf);

    void G(boolean z);

    void H(String str);

    void I(String str, Map<String, String> map, LiveStreamType liveStreamType);

    void J(C0ZYN c0zyn);

    void K(float f);

    boolean L();

    void M(String str, String str2, String str3);

    void N();

    void O(boolean z);

    void P(String str, String str2);

    void Q(boolean z);

    void R(boolean z);

    void S(int i);

    void T();

    void U();

    void V(Function1<? super ITTLivePlayer, Boolean> function1);

    ISetSurfaceInterceptor W();

    int X();

    void Y(boolean z);

    void Z(JSONObject jSONObject);

    void a0(int i);

    void appendComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult);

    C0ZPO b0(int i);

    void c0();

    void cropSurfaceOrSurfaceHolder(float f, float f2, float f3, float f4, int i);

    int d0();

    void e0(float f);

    void enableRTMPauseUseStop(boolean z);

    void executeCommand(C906110ZZu c906110ZZu);

    void f0();

    void forceDrawOnceWhenSwitchSurface(boolean z);

    void g0(C906120ZZv c906120ZZv);

    Surface getActualPlayerSurface();

    Bitmap getBitmap();

    String[] getComposerNodePaths();

    String getCurrentResolution();

    Surface getCurrentSurface();

    String getEffectTrackData(int i);

    JSONObject getFirstFrameBlockInfo();

    String getLivePlayerState();

    Map<String, String> getLiveStreamBaseInfo();

    JSONObject getLiveStreamInfoForSlardarReport();

    Boolean getMute();

    Object getObjectOption(int i);

    String getPlayerState();

    float getPlayerVolume();

    JSONObject getStaticLog();

    String getStreamFormat();

    SurfaceControl getSurfaceControl();

    Point getVideoSize();

    int getVoiceDB();

    void gyroEnable(boolean z);

    void h0(int i);

    void i0(C905900ZYz c905900ZYz, boolean z);

    boolean isEffectInited();

    boolean isOSPlayer();

    boolean isPlaying();

    boolean isPrePrepare();

    Boolean isPreloading();

    boolean isSharpenUsed();

    boolean isSrUsed();

    boolean isSupportResolutionSwitch(String str);

    boolean isTextureRender();

    void j0(boolean z);

    VideoLiveManager k0();

    void l0(boolean z);

    boolean m0(String str, String str2);

    void n0(C905330ZWu c905330ZWu);

    void o0(SurfaceHolder surfaceHolder, boolean z);

    void onTouchEvent(MotionEvent motionEvent);

    void p0(int i);

    void pause();

    void prePlaySwitchRes();

    void prePrepare(String str, String str2);

    void preload(String str, C0ZVP c0zvp);

    void prepareAsync();

    void q0(C436960Gy3 c436960Gy3);

    void r0(int i);

    void recenter(boolean z);

    void release();

    void releaseAsync();

    void releaseEffect();

    void removeComposerNodes(String[] strArr, ComposerResult composerResult);

    void removeExtraSurface(Surface surface, int i);

    void resetLastSwitchResolutionOperation();

    void resetSurface(Object obj);

    void s0(boolean z);

    void saveBytebuffer(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback);

    void saveFrame(Function1<? super Bitmap, Unit> function1);

    void seekBy(int i);

    void sendMessage(int i, int i2, int i3, String str);

    void setAudioChannelExpand(C905990ZZi c905990ZZi);

    void setAudioStereo(C906000ZZj c906000ZZj);

    void setAutoResolutionState(int i);

    void setComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult);

    void setDropFrame(int i, int i2, int i3);

    void setEnable(boolean z, int i);

    void setEnableSr(boolean z);

    void setExtraSurface(Surface surface, int i);

    void setImageLayout(int i);

    void setIsPrePlay(boolean z);

    void setLiveRoomState(boolean z);

    void setMute(boolean z);

    void setPlayerVolume(float f);

    void setPreplayShow(int i);

    void setPreviewFlag(boolean z);

    void setProcessAudioAddr(long j);

    void setPullControlMessageInfo(String str, Function1<? super Boolean, Unit> function1);

    void setRenderCacheStringValue(String str, String str2);

    void setSetSurfaceInterceptor(ISetSurfaceInterceptor iSetSurfaceInterceptor);

    void setSurfaceControl(SurfaceControl surfaceControl);

    void setSurfaceDisplay(Surface surface);

    void setVolumeGain(C906070ZZq c906070ZZq);

    void setVrDirectMode(int i);

    void setupWithConfig(VideoEffectInitConfig videoEffectInitConfig);

    void smoothSwitchResolution(String str, int i);

    void start();

    void startMuteIssueMonitoring(int i);

    void stop();

    void stopMuteIssueMonitoring();

    void surfaceControlReparent(int i, int i2);

    void switchResolution(String str);

    void switchToCellularNetwork(int i, String str);

    void switchToDefaultNetwork(int i, String str);

    void toggleVr(boolean z);

    void unbindAudioProcessor();

    void updatePicoInfo(JSONObject jSONObject);

    void updateVideoStreamTransmissionStateIfPossible(boolean z);
}
