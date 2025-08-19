package com.bytedance.im.core.model;

/* loaded from: classes37.dex */
public interface IP2PMessageObserver {
    void onGetP2PMessage(int i, int i2, Message message);

    int supportP2PMsgType();
}
