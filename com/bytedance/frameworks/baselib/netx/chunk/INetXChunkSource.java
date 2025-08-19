package com.bytedance.frameworks.baselib.netx.chunk;

import java.util.Map;

/* loaded from: classes21.dex */
public interface INetXChunkSource {
    void downgrade(String str);

    void enable();

    Map<String, Object> getExtra();

    <T extends NetXChunk> void subscribe(NetXChunkObserver<T> netXChunkObserver);
}
