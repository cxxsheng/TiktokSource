package com.lynx.devtoolwrapper;

import com.lynx.tasm.provider.LynxResourceCallback;

/* loaded from: classes46.dex */
public interface LynxBaseInspectorOwnerNG extends LynxBaseInspectorOwner {
    void LIZ();

    void downloadResource(String str, LynxResourceCallback<byte[]> lynxResourceCallback);

    void sendMessage(CustomizedMessage customizedMessage);

    void subscribeMessage(String str, MessageHandler messageHandler);

    void unsubscribeMessage(String str);
}
