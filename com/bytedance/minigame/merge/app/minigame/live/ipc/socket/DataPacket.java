package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DataPacket {
    public static int sSerialId;
    public byte[] data;
    public long data_len;
    public int pid;
    public int serial_id;
    public byte type;
    public byte version = 1;

    public static class MethodData {
        public JSONObject method_params;
    }

    public DataPacket() {
        int i = sSerialId;
        this.serial_id = i;
        sSerialId = i + 1;
    }

    public static class VideoFrame {
        public int colorFormat;
        public byte[] data;
        public int height;
        public long timestamp;
        public int width;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{width: ");
            sb.append(this.width);
            sb.append(", height: ");
            sb.append(this.height);
            sb.append(", colorFormat: ");
            sb.append(this.colorFormat);
            sb.append(", timeStamp: ");
            sb.append(this.timestamp);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{version: ");
        sb.append((int) this.version);
        sb.append(", type: ");
        sb.append((int) this.type);
        sb.append(", serial_id: ");
        sb.append(this.serial_id);
        sb.append(", data_len");
        sb.append(this.data_len);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public static class AudioFrame {
        public int bitWidth;
        public int channel;
        public byte[] data;
        public int sampleCount;
        public int sampleHZ;
        public long timestamp;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{sampleHz: ");
            sb.append(this.sampleHZ);
            sb.append(", channel: ");
            sb.append(this.channel);
            sb.append(", bitWidth: ");
            sb.append(this.bitWidth);
            sb.append(", sampleCount: ");
            sb.append(this.sampleCount);
            sb.append(", timeStamp: ");
            sb.append(this.timestamp);
            sb.append(", dataLen: ");
            sb.append(this.data.length);
            sb.append("}");
            return StringBuilderCache.release(sb);
        }
    }
}
