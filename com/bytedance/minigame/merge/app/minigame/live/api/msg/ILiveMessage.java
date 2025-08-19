package com.bytedance.minigame.merge.app.minigame.live.api.msg;

/* loaded from: classes35.dex */
public interface ILiveMessage {
    void destroy();

    ILiveMsgClickListener getMessageClickListener();

    void setMessageListener(ILiveMsgListener iLiveMsgListener);
}
