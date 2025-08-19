package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* loaded from: classes8.dex */
public interface MessageHub {
    <T extends IMessage> T LJ(String str, String str2);

    void addMessageListener(int i, OnMessageListener onMessageListener);

    void addMessageListener(String str, OnMessageListener onMessageListener);

    void addWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener, boolean z);

    void removeMessageListener(int i, OnMessageListener onMessageListener);

    void removeMessageListener(String str, OnMessageListener onMessageListener);

    void removeWRDSListener(IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener);

    public static final class DefaultImpls {
        public static /* synthetic */ void addWRDSListener$default(MessageHub messageHub, IPreviewSyncDataType iPreviewSyncDataType, OnWRDSDataUpdateListener onWRDSDataUpdateListener, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                messageHub.addWRDSListener(iPreviewSyncDataType, onWRDSDataUpdateListener, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addWRDSListener");
        }
    }
}
