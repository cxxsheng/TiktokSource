package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class StreamSycnInfoConfig {
    public int repeatCount;
    public StreamIndex streamIndex;
    public SyncInfoStreamType streamType;

    public enum SyncInfoStreamType {
        SYNC_INFO_STREAM_TYPE_AUDIO
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreamSycnInfoConfig{ streamIndex='");
        sb.append(this.streamIndex.toString());
        sb.append('\'');
        sb.append("repeatCount='");
        sb.append(this.repeatCount);
        sb.append('\'');
        sb.append("streamType=Audio }");
        return StringBuilderCache.release(sb);
    }

    public StreamSycnInfoConfig(StreamIndex streamIndex, int i, SyncInfoStreamType syncInfoStreamType) {
        this.streamIndex = streamIndex;
        this.repeatCount = i;
        this.streamType = syncInfoStreamType;
    }
}
