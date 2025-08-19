package com.tencent.wcdb.chaincall;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.winq.Statement;

/* loaded from: classes37.dex */
public class ChainCall<T extends Statement> {
    public boolean autoInvalidateHandle;
    public int changes;
    public Handle handle;
    public boolean needChanges;
    public T statement;

    public int getChanges() {
        return this.changes;
    }

    public T getStatement() {
        return this.statement;
    }

    public void invalidateHandle() {
        if (this.autoInvalidateHandle) {
            this.handle.invalidate();
        }
    }

    public void updateChanges() {
        if (this.needChanges) {
            this.changes = this.handle.getChanges();
        }
    }

    public ChainCall(Handle handle, boolean z, boolean z2) {
        this.handle = handle;
        this.needChanges = z;
        this.autoInvalidateHandle = z2;
    }
}
