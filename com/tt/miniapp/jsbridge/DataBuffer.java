package com.tt.miniapp.jsbridge;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DataBuffer {
    public final ByteBuffer cache;
    public final JSONObject data;
    public final String event;
    public final ByteBuffer serializedData;

    public final DataBuffer copy(String event, JSONObject data, ByteBuffer serializedData, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serializedData, "serializedData");
        return new DataBuffer(event, data, serializedData, byteBuffer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataBuffer)) {
            return false;
        }
        DataBuffer dataBuffer = (DataBuffer) obj;
        return Intrinsics.areEqual(this.event, dataBuffer.event) && Intrinsics.areEqual(this.data, dataBuffer.data) && Intrinsics.areEqual(this.serializedData, dataBuffer.serializedData) && Intrinsics.areEqual(this.cache, dataBuffer.cache);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.data.hashCode()) * 31) + this.serializedData.hashCode()) * 31;
        ByteBuffer byteBuffer = this.cache;
        return iHashCode + (byteBuffer == null ? 0 : byteBuffer.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataBuffer(event=");
        sb.append(this.event);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", serializedData=");
        sb.append(this.serializedData);
        sb.append(", cache=");
        sb.append(this.cache);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ByteBuffer getCache() {
        return this.cache;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getEvent() {
        return this.event;
    }

    public final ByteBuffer getSerializedData() {
        return this.serializedData;
    }

    public DataBuffer(String event, JSONObject data, ByteBuffer serializedData, ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(serializedData, "serializedData");
        this.event = event;
        this.data = data;
        this.serializedData = serializedData;
        this.cache = byteBuffer;
    }
}
