package com.bytedance.lynx.service.network;

import X.RunnableC2295321Em7;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.network.HttpRequest;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.service.ILynxHttpService;
import com.lynx.tasm.service.LynxHttpRequestCallback;

/* loaded from: classes46.dex */
public class LynxHttpService implements ILynxHttpService {
    public static volatile LynxHttpService mInstance;

    @Override // com.lynx.tasm.service.ILynxHttpService, com.lynx.tasm.service.IServiceProvider
    public final /* synthetic */ Class getServiceClass() {
        return ILynxHttpService.CC.$default$getServiceClass(this);
    }

    public static LynxHttpService getInstance() {
        if (mInstance == null) {
            synchronized (LynxHttpService.class) {
                if (mInstance == null) {
                    mInstance = new LynxHttpService();
                }
            }
        }
        return mInstance;
    }

    @Override // com.lynx.tasm.service.ILynxHttpService
    public void request(HttpRequest httpRequest, LynxHttpRequestCallback lynxHttpRequestCallback) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call http request with url: ");
        sb.append(httpRequest.LIZIZ);
        LLog.i("NetworkModule", StringBuilderCache.release(sb));
        TraceEvent.beginSection("NetworkModule.call");
        new RunnableC2295321Em7(httpRequest, lynxHttpRequestCallback).run();
        TraceEvent.endSection("NetworkModule.call");
    }
}
