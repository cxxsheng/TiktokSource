package com.bytedance.android.livesdkapi.depend.live;

import X.C1DGR;
import com.ss.ugc.live.sdk.message.compress.ZstdDepend;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.wrsc.IWRDSDecoder;

/* loaded from: classes25.dex */
public interface ILiveMessageBridge {
    C1DGR createLiveMessageDecoder();

    IWRDSDecoder createLiveWRDSDecoder();

    IInterceptor getDebugInterceptor();

    ZstdDepend getZstdDepend();
}
