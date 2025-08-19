package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.VrContextService")
/* loaded from: classes16.dex */
public interface IVrContextService extends IService {
    void dismissLandscapeControlDialog();

    void exitVrMode();

    void openVrSensor(boolean z);
}
