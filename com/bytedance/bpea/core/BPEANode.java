package com.bytedance.bpea.core;

import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes21.dex */
public final class BPEANode extends AsyncContext {
    public final Cert cert;

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public int compressTailCount() {
        return -1;
    }

    public final Cert getCert() {
        return this.cert;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContext copy() {
        return new BPEANode(this.cert);
    }

    public BPEANode(Cert cert) {
        super("bpea_cert");
        this.cert = cert;
    }
}
