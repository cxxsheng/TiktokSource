package com.bytedance.forest.postprocessor;

import X.AbstractC1528690pm4;
import X.C1529640pnb;
import X.C1530850ppY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;

/* loaded from: classes26.dex */
public final class ResourceProcessChain {
    public final Queue<ForestPostProcessor<?>> LIZ;
    public final Request LIZIZ;
    public final C1530850ppY LIZJ;

    public final void LIZIZ(Response response, Function1<? super Response, Unit> function1) {
        this.LIZJ.LIZIZ(null, new String[]{"post_processor_execute_start"});
        LIZ(response, new ALambdaS504S0200000_31(this, function1, 20));
    }

    public ResourceProcessChain(Request request, C1530850ppY c1530850ppY) {
        Request request2;
        boolean z;
        this.LIZIZ = request;
        this.LIZJ = c1530850ppY;
        LinkedList linkedList = new LinkedList();
        if (request.getLoadToMemory()) {
            if (request.isASync() && !request.getAllowIOOnMainThread()) {
                z = false;
            } else {
                z = true;
            }
            linkedList.add(new LoadToMemoryProcessor(z));
        }
        if (!(request instanceof PostProcessRequest)) {
            request2 = null;
        } else {
            request2 = request;
        }
        PostProcessRequest postProcessRequest = (PostProcessRequest) request2;
        if (postProcessRequest != null) {
            linkedList.add(postProcessRequest.getPostProcessor$forest_release());
        }
        if (request.getEnableMemoryCache()) {
            linkedList.add(new UpdateToMemoryCacheProcessor());
        }
        this.LIZ = linkedList;
    }

    public final void LIZ(Response response, Function1<? super Response, Unit> function1) {
        Response c1529640pnb;
        if (!response.isSucceed()) {
            if (!(response instanceof C1529640pnb) && (this.LIZIZ instanceof PostProcessRequest)) {
                Request request = this.LIZIZ;
                if (request != null) {
                    c1529640pnb = new C1529640pnb(response, (PostProcessRequest) request);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.forest.postprocessor.PostProcessRequest<kotlin.Any>");
                }
            } else {
                c1529640pnb = response;
            }
            function1.invoke(c1529640pnb);
            return;
        }
        ForestPostProcessor forestPostProcessor = (ForestPostProcessor) ((LinkedList) this.LIZ).poll();
        if (forestPostProcessor == null) {
            function1.invoke(response);
            return;
        }
        forestPostProcessor.setContext$forest_release(this.LIZJ);
        if (forestPostProcessor instanceof AbstractC1528690pm4) {
            try {
                ((AbstractC1528690pm4) forestPostProcessor).process$forest_release(response, new ALambdaS504S0200000_31(this, function1, 19));
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.postprocessor.ResourceProcessChain", "performProcessor", "java/lang/Throwable", ProfileManager.VERSION);
                ErrorInfo errorInfo = response.getErrorInfo();
                ErrorInfo.Type type = ErrorInfo.Type.Pipeline;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error occurs in ");
                sb.append(forestPostProcessor.getClass());
                sb.append(" cause by ");
                sb.append(th.getMessage());
                errorInfo.LIZJ(type, 3, StringBuilderCache.release(sb));
                response.LJIILL(false);
                LIZ(response, function1);
                return;
            }
        }
        try {
            forestPostProcessor.process$forest_release(response, new ALambdaS254S0300000_31(this, response, function1, 5));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.for2.postprocessor.ResourceProcessChain", "performProcessor", "java/lang/Throwable", ProfileManager.VERSION);
            C1529640pnb c1529640pnb2 = (C1529640pnb) response;
            c1529640pnb2.LJIJI(null);
            ErrorInfo errorInfo2 = c1529640pnb2.getErrorInfo();
            ErrorInfo.Type type2 = ErrorInfo.Type.PostProcess;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error occurs in executing ");
            sb2.append(this.LIZ);
            sb2.append(", cause by ");
            sb2.append(th2.getMessage());
            errorInfo2.LIZJ(type2, 1, StringBuilderCache.release(sb2));
            LIZ(c1529640pnb2, function1);
        }
    }
}
