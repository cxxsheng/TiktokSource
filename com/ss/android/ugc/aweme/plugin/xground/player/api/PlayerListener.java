package com.ss.android.ugc.aweme.plugin.xground.player.api;

import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.VideoFrame;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes4.dex */
public interface PlayerListener {
    void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3);

    void onCloudPlayerList(List<? extends CloudPlayer> list);

    void onError(String str, String str2);

    void onInitFail(int i, String str);

    void onInitReqSuccess();

    void onInitSuccess();

    void onPlayEvent(PlayerEvent playerEvent);

    void onPlayFail(int i, String str);

    void onPlaySuccess();

    void onSwitchResolution(Integer num, String str);

    void onVideoFrame(VideoFrame videoFrame);
}
