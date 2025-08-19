package com.huawei.hms.common.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.common.internal.Preconditions;

/* loaded from: classes42.dex */
public class SingleRefDBInnerIter<T> extends DBInnerIter<T> {
    @Override // com.huawei.hms.common.data.DBInnerIter, java.util.Iterator
    public T next() {
        if (!hasNext()) {
            return null;
        }
        int i = this.index + 1;
        this.index = i;
        if (i == 0) {
            boolean z = this.dataBuffer.get(0) instanceof DataBufferRef;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DataBuffer reference of type ");
            sb.append(this.dataBuffer.get(0).getClass());
            sb.append(" is not movable");
            Preconditions.checkState(z, StringBuilderCache.release(sb));
            ((DataBufferRef) this.dataBuffer.get(0)).getWindowIndex(this.index);
        }
        return (T) this.dataBuffer.get(0);
    }

    public SingleRefDBInnerIter(DataBuffer<T> dataBuffer) {
        super(dataBuffer);
    }
}
