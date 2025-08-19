package com.bytedance.android.xr.xrsdk_api.business.livecore;

import X.AbstractC1814050xCK;
import X.C1818070xIo;
import X.C1828450xZY;
import X.InterfaceC1814810xDY;
import X.InterfaceC1818390xJK;
import X.InterfaceC1818570xJc;
import X.InterfaceC1818900xK9;
import X.InterfaceC1823600xRj;
import X.InterfaceC1824010xSO;
import X.InterfaceC1824200xSh;
import android.view.View;
import com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect;
import com.bytedance.android.xferrari.livecore.api.v2.StreamOptType;
import com.bytedance.android.xferrari.livecore.config.NeptuneCoreSettings;
import com.bytedance.android.xr.xrsdk_api.business.IXrRTCMsgAbility;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes31.dex */
public interface IXRLiveCore extends IXQLiveCoreEffect, InterfaceC1818570xJc, InterfaceC1818390xJK, InterfaceC1818900xK9, InterfaceC1824010xSO {
    void blockDestroyRtc();

    /* synthetic */ void changeLiveCorePreview(boolean z);

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    /* synthetic */ void disableGenderDetect();

    /* synthetic */ void downGrade(boolean z, int i, Function0<Unit> function0);

    /* synthetic */ int enableAudioRender(boolean z);

    /* synthetic */ void enableAudioVolumeIndication(int i, int i2, boolean z);

    /* synthetic */ long getAudioLongAddress();

    /* synthetic */ StateFlow<List<AbstractC1814050xCK>> getAvailableDevices();

    /* synthetic */ int getCameraDevice();

    int getCurrentAudioState();

    /* synthetic */ StateFlow<AbstractC1814050xCK> getCurrentDevice();

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    /* synthetic */ void getEffectHandler(Function1<? super Long, Unit> function1);

    IXrRTCMsgAbility getMessageAbility();

    /* synthetic */ Float getRealCaptureFps();

    /* synthetic */ IXrtcHostFeedShareComponent.XrVoiceTraitListener getVoiceTrait();

    boolean init(String str, C1818070xIo c1818070xIo, boolean z);

    /* synthetic */ void initAudioDeviceModuleHelper();

    /* synthetic */ void initLocalPreview(C1828450xZY c1828450xZY, boolean z, Function0<Unit> function0);

    /* synthetic */ boolean isBluetoothHeadSetOn();

    /* synthetic */ boolean isFrontCamera();

    /* synthetic */ boolean isHeadSetOn();

    boolean isRtcEngineReady();

    /* synthetic */ boolean isSpeakerPhoneOn();

    /* synthetic */ boolean isUsingBluetooth();

    /* synthetic */ boolean isUsingWiredHeadset();

    /* synthetic */ boolean isVideoRatioMode();

    /* synthetic */ void leaveRoom();

    /* synthetic */ void muteAllRemoteStreamOpt(boolean z, StreamOptType streamOptType, Function1<? super Integer, Unit> function1);

    /* synthetic */ void muteLocalStreamOpt(boolean z, StreamOptType streamOptType, Function1<? super Integer, Unit> function1);

    /* synthetic */ void onBackground(boolean z);

    /* synthetic */ void onForeground();

    /* synthetic */ void onScreenOff();

    /* synthetic */ void onScreenOn();

    void preInitRtcEngine(String str, C1818070xIo c1818070xIo, String str2, Function1<? super IXRLiveCore, Unit> function1);

    /* synthetic */ void reJoinRoom();

    /* synthetic */ boolean registerBackgroundMusicVolumeListener(InterfaceC1824200xSh interfaceC1824200xSh);

    boolean registerLiveCoreListener(InterfaceC1823600xRj interfaceC1823600xRj);

    void release();

    /* synthetic */ void setAudioScenario(int i, boolean z);

    /* synthetic */ void setBackgroundMusicVolume(float f);

    /* synthetic */ void setCameraDevice(int i);

    /* synthetic */ void setEnableSpeakerphone(boolean z);

    @Override // com.bytedance.android.xferrari.livecore.IXQLiveCoreEffect
    /* synthetic */ void setExpressionDetectListener(InterfaceC1814810xDY interfaceC1814810xDY);

    void setGlobalGuardWrapper(IRTCEngineEventHandler iRTCEngineEventHandler, IRTCRoomEventHandler iRTCRoomEventHandler);

    /* synthetic */ void setRemoteAudioPlaybackVolume(String str, int i);

    /* synthetic */ void setRuntimeParameters(String str);

    /* synthetic */ void startAudioCapture();

    void startInteractOld(C1818070xIo c1818070xIo, String str, NeptuneCoreSettings neptuneCoreSettings, Function0<Unit> function0);

    /* synthetic */ void startVideoCapture(String str);

    /* synthetic */ void stopAudioCapture();

    void stopInteract();

    /* synthetic */ void stopVideoCapture(String str);

    void switchAllDisplayView(View view, boolean z, boolean z2, String str, DisplayViewSwitchType displayViewSwitchType);

    /* synthetic */ int switchCamera();

    void switchFeedShare(boolean z, String str);

    void switchFloatWindow(boolean z, String str);

    void switchMultiPlayer(boolean z, String str);

    /* synthetic */ void switchOutputDevice(AbstractC1814050xCK abstractC1814050xCK);

    void switchSmallScreen(boolean z, String str);

    void switchStreamSize(boolean z, String str);

    void toOnTheCall();

    /* synthetic */ boolean unregisterBackgroundMusicVolumeListener(InterfaceC1824200xSh interfaceC1824200xSh);

    boolean unregisterLiveCoreListener(InterfaceC1823600xRj interfaceC1823600xRj);

    /* synthetic */ void updateCaptureParams(Integer num, Integer num2, Integer num3);
}
