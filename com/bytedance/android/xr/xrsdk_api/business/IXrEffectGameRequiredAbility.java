package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public interface IXrEffectGameRequiredAbility {
    void getEffectHandler(Function1<? super Long, Unit> function1);

    IXrAudioPlayerAbility getGameEffectAudioPlayer();

    IXrRTCMsgAbility getMessageAbility();

    void pauseIncomingRinging();

    void resumeIncomingRinging();

    void setRemoteAudioPlaybackVolume(int i);

    void switchScene(XrSceneEnum xrSceneEnum, XrSceneEnum xrSceneEnum2);

    void updateCaptureFps(int i);
}
