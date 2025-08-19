package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.xrsdk_api.model.XrSceneEnum;

/* loaded from: classes31.dex */
public interface IXrAudioScenarioTransfer {
    void handleHeadsetStatusChange(boolean z);

    void onCallEnd();

    void onCallJoinChannel(XrSceneEnum xrSceneEnum);

    void onMediaTypeChanged();

    void switchOnTheCall(XrSceneEnum xrSceneEnum);

    void switchScene(XrSceneEnum xrSceneEnum);
}
