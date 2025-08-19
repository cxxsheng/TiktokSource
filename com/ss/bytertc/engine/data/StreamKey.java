package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class StreamKey {
    public String roomId;
    public StreamIndex streamIndex;
    public String userId;

    public String getRoomId() {
        return this.roomId;
    }

    public StreamIndex getStreamIndex() {
        return this.streamIndex;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean hasNullProperty() {
        if (this.roomId != null && this.userId != null && this.streamIndex != null) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteStreamKey{roomId='");
        sb.append(this.roomId);
        sb.append('\'');
        sb.append(", userId='");
        sb.append(this.userId);
        sb.append('\'');
        sb.append(", streamIndex=");
        sb.append(this.streamIndex);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static StreamKey create(String str, String str2, StreamIndex streamIndex) {
        return new StreamKey(str, str2, streamIndex);
    }

    public StreamKey(String str, String str2, StreamIndex streamIndex) {
        this.roomId = str;
        this.userId = str2;
        this.streamIndex = streamIndex;
    }
}
