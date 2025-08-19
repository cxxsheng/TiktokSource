package com.bytedance.im.core.client.callback;

/* loaded from: classes42.dex */
public interface RedPacketInterface {

    public static final class DefaultImpls {
    }

    void onError(String str, int i);

    void onProcess();

    void onSuccess(Long l, RedPacketOpenCallback redPacketOpenCallback, ImRedPacketOpenMobBuilder imRedPacketOpenMobBuilder);
}
