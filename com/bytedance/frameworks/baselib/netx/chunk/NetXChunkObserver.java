package com.bytedance.frameworks.baselib.netx.chunk;

import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import java.io.InputStream;
import java.util.Map;

/* loaded from: classes21.dex */
public interface NetXChunkObserver<T extends NetXChunk> {
    T createChunk(int i, InputStream inputStream, String str, Map<String, Object> map);

    void onComplete();

    void onDowngrade(T t2);

    void onFailed(Throwable th);

    void onNext(T t2);
}
