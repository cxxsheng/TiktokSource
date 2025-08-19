package org.eclipse.mat.snapshot.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import org.eclipse.mat.snapshot.ISnapshot;

/* loaded from: classes49.dex */
public class ObjectReference implements Serializable {
    public static final long serialVersionUID = 1;
    public long address;
    public transient ISnapshot snapshot;

    public long getObjectAddress() {
        return this.address;
    }

    public IObject getObject() {
        return this.snapshot.getObject(getObjectId());
    }

    public int getObjectId() {
        return this.snapshot.mapAddressToId(this.address);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0x");
        sb.append(Long.toHexString(this.address));
        return StringBuilderCache.release(sb);
    }

    public ObjectReference(ISnapshot iSnapshot, long j) {
        this.snapshot = iSnapshot;
        this.address = j;
    }
}
