package com.bytedance.android.livesdkapi.roomplayer;

import X.C0ZOY;
import X.C0ZP4;
import X.C0ZVB;
import X.C0ZVC;
import X.C0ZVP;
import X.C0ZYO;
import X.C0ZYR;
import X.C670380QBd;
import X.C776830USo;
import X.C902420ZLp;
import X.C905990ZZi;
import X.C906000ZZj;
import X.C906070ZZq;
import X.InterfaceC1152904We;
import X.InterfaceC902130ZKm;
import X.InterfaceC903120ZOh;
import X.InterfaceC903780ZQv;
import X.InterfaceC905580ZXt;
import android.content.Context;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.player.api.ILivePlayerControl;
import com.bytedance.android.live.player.api.ILivePlayerRender;
import com.bytedance.android.live.player.api.ILivePlayerStatus;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdkapi.model.VolumeBalanceParams;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ILivePlayerClient extends ILivePlayerRender, ILivePlayerStatus, ILivePlayerControl, ILivePlayerVRController, C0ZVB, C0ZVC, IVideoEffectControl, ILivePlayerMonitor {
    /* synthetic */ void addEventListener(InterfaceC905580ZXt interfaceC905580ZXt, boolean z);

    void addMixedAudioHandler(Function0<Boolean> function0);

    void addSharePlayerController(C0ZYO c0zyo);

    /* synthetic */ void applyVrEffect(C902420ZLp c902420ZLp, boolean z);

    InterfaceC1152904We businessManager();

    void changeRenderView(IRenderView iRenderView);

    @Deprecated(message = "To Refactor")
    void clearObservers();

    void closeWtnPlay();

    InterfaceC903780ZQv createExtraRenderView(Context context);

    void cropSurfaceOrSurfaceHolder(float f, float f2, float f3, float f4, int i);

    /* synthetic */ void disableVrRenderForStrategy();

    boolean enableEventHubLeakFix();

    ILivePlayerExtraRenderController extraRenderController();

    ILivePlayerExtraRenderController extraRenderController(Integer num);

    C0ZOY gameExtraRenderController();

    int getAutoResolutionState();

    C776830USo getDropFrameConfig();

    IRoomEventHub getEventHub();

    InterfaceC903780ZQv getExtraRenderView();

    LifecycleOwner getLifecycleOwner();

    Object getObjectOption(int i);

    int getPlayerBlurInitResult();

    IRenderView getRenderView();

    SurfaceControl getSurfaceControl();

    /* synthetic */ int getVRFov();

    Pair<Integer, Integer> getVideoSizeOnCreateRenderView();

    /* synthetic */ String getVrEffectContextId();

    /* synthetic */ C902420ZLp getVrEffectInfo();

    /* synthetic */ C902420ZLp getVrEffectManagerVrEffectInfoCopy();

    /* synthetic */ void gyroEnable(boolean z);

    boolean hasRealPlayer();

    void ignoreLossAudioFocus(boolean z);

    void injectAppLoggerParams(String str, HashMap<String, String> map);

    /* synthetic */ boolean isEffectUsed(int i);

    Boolean isPreloading();

    boolean isRtsStream();

    /* synthetic */ boolean isVrEffectPlusVersion();

    /* synthetic */ boolean isVrLive();

    IPlayerLogger logger();

    @Deprecated(message = "To Move")
    void markStart();

    InterfaceC903120ZOh multiRenderController();

    @Deprecated(message = "To Delete")
    void onBackground();

    @Deprecated(message = "To Delete")
    void onForeground();

    /* synthetic */ void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7);

    boolean onMixedAudioDetected();

    /* synthetic */ void onNetworkQualityChanged(int i, String str);

    void onRoomBackgroundV2();

    /* synthetic */ void onTouchEvent(MotionEvent motionEvent);

    boolean preCreateSurface(Context context);

    void preload(String str, C0ZVP c0zvp);

    /* synthetic */ void recenter(boolean z);

    /* synthetic */ void registerMuteAudioCheck(Function0<Pair<Integer, String>> function0);

    <T> void registerPlayerFeature(IPlayerFeature<T> iPlayerFeature);

    /* synthetic */ void removeEventListener(InterfaceC905580ZXt interfaceC905580ZXt);

    void removeMixedAudioHandler(Function0<Boolean> function0);

    void removeSharePlayerController(C0ZYO c0zyo);

    @Deprecated(message = "To Move")
    void resetMark();

    void resetSmoothDoubleRenderSurface();

    void setApplicationContext(Context context);

    void setAudioChannelExpand(C905990ZZi c905990ZZi);

    /* synthetic */ void setAudioProcessor(C0ZYR c0zyr, boolean z);

    void setAudioStereo(C906000ZZj c906000ZZj);

    void setAutoResolutionState(int i);

    void setDropFrame(int i, int i2, int i3);

    /* synthetic */ void setEnable(boolean z, int i);

    void setEnableSr(boolean z);

    void setFrameCallback(IFrameCallback iFrameCallback);

    void setPreplayShow(int i);

    void setSurfaceControl(SurfaceControl surfaceControl);

    @Deprecated(message = "To Delete")
    void setUseScene(C0ZP4 c0zp4);

    void setVolumeBalanceParams(VolumeBalanceParams volumeBalanceParams);

    void setVolumeGain(C906070ZZq c906070ZZq);

    /* synthetic */ void setVrDirectMode(int i);

    /* synthetic */ void setVrEffectLiteMode(int i);

    /* synthetic */ void setVrFovParsed(boolean z);

    InterfaceC902130ZKm sharedDataManager();

    @Deprecated(message = "use stop()")
    boolean stop(Context context);

    @Deprecated(message = "use release()")
    boolean stopAndRelease(Context context);

    void surfaceControlReparent(int i, int i2);

    /* synthetic */ void switchToCellularNetwork(int i, String str);

    /* synthetic */ void switchToDefaultNetwork(int i, String str);

    void switchToWtnPlay(C670380QBd c670380QBd, WtnPlayCallback wtnPlayCallback);

    /* synthetic */ void toggleVr(boolean z);

    /* synthetic */ void unRegisterMuteAudioCheck(Function0<Pair<Integer, String>> function0);

    /* synthetic */ void unbindAudioProcessor(C0ZYR c0zyr, boolean z);

    void updateBizDomain(String str);

    /* synthetic */ void updateContextPage(View view);

    void updatePicoInfo(JSONObject jSONObject);

    void updateVRBgImage(JSONObject jSONObject);

    /* synthetic */ void updateVrEffectContextId(String str);

    /* synthetic */ void updateVrEffectLayerStatus(List<Integer> list);

    /* synthetic */ void vrWatchMode(int i);
}
