package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.stream.IStreamMessageManager;

/* loaded from: classes16.dex */
public interface IPreviewMessageManager extends IStreamMessageManager {
    void LIZ();

    void LIZIZ();

    void addMessageListener(int i, OnMessageListener onMessageListener);

    void addMessageListener(String str, OnMessageListener onMessageListener);

    void addWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener, boolean z);

    IMessageManager getInnerMessageManager();

    void removeMessageListener(int i, OnMessageListener onMessageListener);

    void removeMessageListener(String str, OnMessageListener onMessageListener);

    void removeWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener);

    void startMessage();
}
