package com.bytedance.timon.douyin.transmit;

import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes21.dex */
public final class JSBNode extends AsyncContext {
    public final JSBInfoData jsbInfo;

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public int compressTailCount() {
        return 1;
    }

    public final JSBInfoData getJsbInfo() {
        return this.jsbInfo;
    }

    @Override // com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext
    public AsyncContext copy() {
        return new JSBNode(this.jsbInfo);
    }

    public JSBNode(JSBInfoData jSBInfoData) {
        super("transmit_jsb");
        this.jsbInfo = jSBInfoData;
    }
}
