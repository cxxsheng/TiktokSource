package com.bytedance.minigame.merge.app.minigame.live.ipc.socket;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.minigame.merge.app.minigame.live.ipc.socket.DataPacket;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class IPCUtils {
    public static int decodeInt(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        do {
            i2 = (i2 << 8) | (bArr[i] & 255);
            i++;
        } while (i < 4);
        return i2;
    }

    public static JSONObject decodeMethodFrame(byte[] bArr) {
        return new SandboxJsonObject(new String(bArr)).toJson();
    }

    public static String decodeMethodName(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.optString("method_name");
    }

    public static Object decodeMethodParams(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.opt("method_params");
    }

    public static byte[] encodeMethodFrame(DataPacket.MethodData methodData) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(methodData.method_params).getBytes();
    }

    public static ArrayList<byte[]> decodeAudioData(DataPacket.AudioFrame audioFrame) {
        int i = ((audioFrame.sampleHZ * audioFrame.channel) * audioFrame.bitWidth) / 800;
        ArrayList<byte[]> arrayList = new ArrayList<>();
        int i2 = 0;
        do {
            byte[] bArr = new byte[i];
            System.arraycopy(audioFrame.data, i2 * i, bArr, 0, i);
            arrayList.add(bArr);
            i2++;
        } while (i2 < 100);
        return arrayList;
    }

    public static DataPacket.AudioFrame decodeAudioFrame(byte[] bArr) {
        DataPacket.AudioFrame audioFrame = new DataPacket.AudioFrame();
        audioFrame.sampleHZ = decodeInt(bArr, 0);
        audioFrame.channel = decodeInt(bArr, 4);
        audioFrame.bitWidth = decodeInt(bArr, 8);
        audioFrame.sampleCount = decodeInt(bArr, 12);
        audioFrame.timestamp = decodeLong(bArr, 16);
        byte[] bArr2 = new byte[bArr.length - 24];
        audioFrame.data = bArr2;
        System.arraycopy(bArr, 24, bArr2, 0, bArr2.length);
        return audioFrame;
    }

    public static DataPacket.VideoFrame decodeVideoFrame(byte[] bArr) {
        DataPacket.VideoFrame videoFrame = new DataPacket.VideoFrame();
        videoFrame.width = decodeInt(bArr, 0);
        videoFrame.height = decodeInt(bArr, 4);
        videoFrame.colorFormat = decodeInt(bArr, 8);
        videoFrame.timestamp = decodeLong(bArr, 12);
        videoFrame.data = Arrays.copyOfRange(bArr, 20, bArr.length);
        return videoFrame;
    }

    public static byte[] encodeInt(int i) {
        byte[] bArr = new byte[4];
        int i2 = 0;
        do {
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((i >> (32 - (i3 * 8))) & 255);
            i2 = i3;
        } while (i2 < 4);
        return bArr;
    }

    public static DataPacket decodeHeader(byte[] bArr) {
        DataPacket dataPacket = new DataPacket();
        int i = 0;
        dataPacket.version = bArr[0];
        dataPacket.type = bArr[1];
        int i2 = 0;
        int i3 = 0;
        do {
            i3 = (i3 << 8) | (bArr[i2 + 2] & 255);
            i2++;
        } while (i2 < 4);
        dataPacket.serial_id = i3;
        long j = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            j = (j << 8) | (bArr[i4 + 6] & 255);
        }
        dataPacket.data_len = j;
        int i5 = 0;
        do {
            i5 = (i5 << 8) | (bArr[i + 14] & 255);
            i++;
        } while (i < 4);
        dataPacket.pid = i5;
        return dataPacket;
    }

    public static byte[] encodeHeader(DataPacket dataPacket) {
        byte[] bArr = new byte[18];
        int i = 0;
        bArr[0] = dataPacket.version;
        bArr[1] = dataPacket.type;
        dataPacket.data_len = dataPacket.data.length;
        if (dataPacket.pid <= 0) {
            dataPacket.pid = Process.myPid();
        }
        int i2 = 0;
        do {
            int i3 = i2 + 1;
            bArr[i2 + 2] = (byte) ((dataPacket.serial_id >> (32 - (i3 * 8))) & 255);
            i2 = i3;
        } while (i2 < 4);
        int i4 = 0;
        do {
            bArr[i4 + 6] = (byte) ((dataPacket.data_len >> (64 - (r8 * 8))) & 255);
            i4++;
        } while (i4 < 8);
        do {
            int i5 = i + 1;
            bArr[i + 14] = (byte) ((dataPacket.pid >> (32 - (i5 * 8))) & 255);
            i = i5;
        } while (i < 4);
        return bArr;
    }

    public static int decodeInt(byte[] bArr, int i) {
        int i2 = 0;
        int i3 = 0;
        do {
            i3 = (i3 << 8) | (bArr[i2 + i] & 255);
            i2++;
        } while (i2 < 4);
        return i3;
    }

    public static long decodeLong(byte[] bArr, int i) {
        long j = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j = (j << 8) | (bArr[i2 + i] & 255);
        }
        return j;
    }

    public static <T> T decodeMethodParamsAs(JSONObject jSONObject, Class<T> cls) {
        if (jSONObject == null) {
            return null;
        }
        Object objOpt = jSONObject.opt("method_params");
        if (!cls.isInstance(objOpt)) {
            return null;
        }
        return cls.cast(objOpt);
    }

    public static DataPacket buildMethodPacket(String str, Object obj) {
        DataPacket.MethodData methodData = new DataPacket.MethodData();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("method_name", str);
        if (obj != null) {
            sandboxJsonObject.put("method_params", obj);
        }
        methodData.method_params = sandboxJsonObject.toJson();
        DataPacket dataPacket = new DataPacket();
        dataPacket.type = (byte) 3;
        dataPacket.data = encodeMethodFrame(methodData);
        dataPacket.pid = Process.myPid();
        return dataPacket;
    }

    public static void encodeInt(int i, byte[] bArr, int i2) {
        int i3 = 0;
        do {
            int i4 = i3 + 1;
            bArr[i3 + i2] = (byte) ((i >> (32 - (i4 * 8))) & 255);
            i3 = i4;
        } while (i3 < 4);
    }

    public static void encodeLong(long j, byte[] bArr, int i) {
        int i2 = 0;
        do {
            bArr[i2 + i] = (byte) ((j >> (64 - (r4 * 8))) & 255);
            i2++;
        } while (i2 < 8);
    }
}
