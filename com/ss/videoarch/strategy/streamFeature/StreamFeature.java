package com.ss.videoarch.strategy.streamFeature;

import java.nio.ByteBuffer;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class StreamFeature {
    public StreamFeature mNext;

    public static native String nativeConvertAlgoSeiToJsonString(byte[] bArr);

    public StreamFeature getNext() {
        return this.mNext;
    }

    public static JSONArray ConvertAlgoSeiToJSONArray(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
        return new JSONArray(nativeConvertAlgoSeiToJsonString(bArr));
    }
}
