package com.bytedance.unisus.uniservice.slardar;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.slardar.SlardarRequest;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes4.dex */
public abstract class UnisusSlardarService {
    private final native void initSlardarNative();

    public abstract void monitorEvent(String str, Map<String, Double> map, Map<String, String> map2, Map<String, String> map3);

    public UnisusSlardarService() {
        initSlardarNative();
    }

    private final void monitorEvent(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        SlardarRequest slardarRequest = new SlardarRequest("", MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer = deserializer.getBuffer();
        int iLimit = buffer.limit();
        int iPosition = buffer.position();
        while (iPosition < iLimit) {
            int id = deserializer.readId();
            int iPosition2 = buffer.position();
            int i = id & 7;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            iPosition = iPosition2 + 4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        int varLen = deserializer.readVarLen();
                        iPosition = buffer.position() + varLen;
                        byteBufferSlice = buffer.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        slardarRequest._parse(id, byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            slardarRequest._parse(id, byteBufferSlice);
            buffer.position(iPosition);
        }
        monitorEvent(slardarRequest.name, slardarRequest.metric, slardarRequest.category, slardarRequest.extra);
    }
}
