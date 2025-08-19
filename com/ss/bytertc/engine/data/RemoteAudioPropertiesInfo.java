package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class RemoteAudioPropertiesInfo {
    public AudioPropertiesInfo audioPropertiesInfo;
    public RemoteStreamKey streamKey;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteAudioPropertiesInfo{user_id='");
        sb.append(this.streamKey.getUserId());
        sb.append('\'');
        sb.append("room_id='");
        sb.append(this.streamKey.getUserId());
        sb.append('\'');
        sb.append("stream_index='");
        sb.append(this.streamKey.getStreamIndex());
        sb.append('\'');
        sb.append("audioPropertiesInfo [");
        sb.append('\'');
        sb.append("linear_volume='");
        sb.append(this.audioPropertiesInfo.linearVolume);
        sb.append('\'');
        sb.append("nonlinear_volume='");
        sb.append(this.audioPropertiesInfo.nonlinearVolume);
        sb.append('\'');
        sb.append("]}");
        return StringBuilderCache.release(sb);
    }

    public RemoteAudioPropertiesInfo(RemoteStreamKey remoteStreamKey, AudioPropertiesInfo audioPropertiesInfo) {
        this.streamKey = remoteStreamKey;
        this.audioPropertiesInfo = audioPropertiesInfo;
    }

    public static RemoteAudioPropertiesInfo create(String str, String str2, int i, int i2, int i3, float[] fArr, int i4) {
        return new RemoteAudioPropertiesInfo(new RemoteStreamKey(str, str2, StreamIndex.fromId(i)), new AudioPropertiesInfo(i2, i3, fArr, i4));
    }
}
