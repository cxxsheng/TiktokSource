package com.bytedance.forest.postprocessor;

import X.AbstractC1530570pp6;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public final class ProcessedData<T> extends AbstractC1530570pp6 {
    public final T data;
    public final int size;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheClear$forest_release() {
        return false;
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheProvided$forest_release() {
        return true;
    }

    @Override // X.AbstractC1530570pp6
    public boolean isCacheReady$forest_release() {
        return true;
    }

    @Override // X.AbstractC1530570pp6
    public byte[] provideBytes() {
        return null;
    }

    @Override // X.AbstractC1530570pp6
    public InputStream provideInputStream(Response response) {
        return null;
    }

    @Override // X.AbstractC1530570pp6
    public boolean supportReuse() {
        return true;
    }

    @Override // X.AbstractC1530570pp6
    public void tryLoadToMemory$forest_release(Response response) {
    }

    public final T getData() {
        return this.data;
    }

    public final int getSize() {
        return this.size;
    }

    @Override // X.AbstractC1530570pp6
    public int size() {
        return this.size;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("{data=");
        sb.append(this.data.getClass().getCanonicalName());
        sb.append(", size=");
        sb.append(this.size);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1530570pp6
    public void fulfillListener$forest_release(Function0<Unit> function0) {
        function0.invoke();
    }

    public ProcessedData(int i, T t2) {
        this.size = i;
        this.data = t2;
    }
}
