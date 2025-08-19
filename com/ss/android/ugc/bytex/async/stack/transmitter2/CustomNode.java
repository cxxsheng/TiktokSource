package com.ss.android.ugc.bytex.async.stack.transmitter2;

import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.Serializable;

/* loaded from: classes21.dex */
public final class CustomNode extends AsyncContext {
    public final Serializable value;

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public int compressTailCount() {
        return -1;
    }

    public final Serializable getValue() {
        return this.value;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContext copy() {
        return new CustomNode(getKey(), this.value);
    }

    public CustomNode(String str, Serializable serializable) {
        super(str);
        this.value = serializable;
    }
}
