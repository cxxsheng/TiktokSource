package kotlin.jvm.internal;

import X.AbstractC1523690pe0;
import X.C1524210peq;
import X.C1524950pg2;
import X.C1525000pg7;
import X.C1529820pnt;
import X.C1529860pnx;
import X.C1530540pp3;
import X.C1530850ppY;
import X.RunnableC1530740ppN;
import android.content.SharedPreferences;
import android.os.Handler;
import android.webkit.WebResourceResponse;
import com.bytedance.forest.Forest;
import com.bytedance.forest.InternalReporter;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.ies.argus.strategy.provider.client.WebMainFrameScriptInjectStrategyProvider;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.TimeInterval;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ALambdaS11S1500000_31 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S1500000_31 aLambdaS11S1500000_31, Object obj) {
        WebResourceResponse webResourceResponseLIZJ = ((WebMainFrameScriptInjectStrategyProvider) aLambdaS11S1500000_31.l5).LIZJ((WebResourceResponse) aLambdaS11S1500000_31.l2, (List) aLambdaS11S1500000_31.l3, TuplesKt.to(((Map.Entry) aLambdaS11S1500000_31.l1).getKey(), aLambdaS11S1500000_31.s0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inject script success with handle csp, new csp value: ");
        sb.append(aLambdaS11S1500000_31.s0);
        C1524950pg2.LIZJ("WebMainFrameScriptInjectStrategyProvider", StringBuilderCache.release(sb));
        ((C1524210peq) ((AbstractC1523690pe0) aLambdaS11S1500000_31.l4)).LIZIZ = webResourceResponseLIZJ;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S1500000_31 aLambdaS11S1500000_31, Object obj) {
        Response response;
        C1530540pp3 c1530540pp3 = (C1530540pp3) obj;
        if (c1530540pp3 != null) {
            response = c1530540pp3.LIZ;
        } else {
            response = null;
        }
        if (((Forest) aLambdaS11S1500000_31.l5).checkRequestReuseValid(response, (RequestParams) aLambdaS11S1500000_31.l4, (C1530850ppY) aLambdaS11S1500000_31.l2)) {
            Forest forest = (Forest) aLambdaS11S1500000_31.l5;
            if (response == null) {
                Intrinsics.throwNpe();
            }
            Response responseReuseResponse = forest.reuseResponse(response, c1530540pp3.LIZIZ, (RequestParams) aLambdaS11S1500000_31.l4, (C1530850ppY) aLambdaS11S1500000_31.l2);
            ((C1530850ppY) aLambdaS11S1500000_31.l2).LJI.LIZIZ(4, "preload", true, null, "res_load_internal_finish", new ALambdaS862S0100000_31(responseReuseResponse, 95));
            ((C1530850ppY) aLambdaS11S1500000_31.l2).LJI.LIZIZ(4, "preload", true, null, "res_load_internal_finish", new ALambdaS862S0100000_31(response, 96));
            ((C1530850ppY) aLambdaS11S1500000_31.l2).LIZIZ(null, new String[]{"res_load_internal_finish"});
            ((Forest) aLambdaS11S1500000_31.l5).triggerCallback((C1530850ppY) aLambdaS11S1500000_31.l2, (Function1) aLambdaS11S1500000_31.l1, responseReuseResponse);
            GlobalInterceptor globalInterceptor = GlobalInterceptor.INSTANCE;
            C1530850ppY c1530850ppY = (C1530850ppY) aLambdaS11S1500000_31.l2;
            globalInterceptor.getClass();
            GlobalInterceptor.LIZ(responseReuseResponse, c1530850ppY);
            InternalReporter internalReporter = ((C1530850ppY) aLambdaS11S1500000_31.l2).LIZ;
            internalReporter.getClass();
            ((Handler) ThreadUtils.LIZJ.getValue()).post(new RunnableC1530740ppN(internalReporter, responseReuseResponse));
        } else {
            ((C1530850ppY) aLambdaS11S1500000_31.l2).LJI.LIZIZ(4, "preload", true, null, "preload_request_reused_failed", new ALambdaS556S0200000_31(aLambdaS11S1500000_31, response, 5));
            ((RequestOperation) aLambdaS11S1500000_31.l3).LIZLLL = ((Forest) aLambdaS11S1500000_31.l5).fetchAsyncInner(aLambdaS11S1500000_31.s0, (RequestParams) aLambdaS11S1500000_31.l4, (C1530850ppY) aLambdaS11S1500000_31.l2, new ALambdaS915S0100000_31(aLambdaS11S1500000_31, 59)).LIZLLL;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S1500000_31 aLambdaS11S1500000_31, Object obj) throws JSONException {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HybridLogger.INSTANCE.e("XResourceLoader", "sync fetch failed", MapsKt__MapsKt.mapOf(TuplesKt.to("url", aLambdaS11S1500000_31.s0), TuplesKt.to("ppl", ((ResourceInfo) aLambdaS11S1500000_31.l4).getPipelineStatus().toString()), TuplesKt.to("taskConfig", ((TaskConfig) aLambdaS11S1500000_31.l3).toString()), TuplesKt.to("error", it.getMessage())), (LoggerContext) aLambdaS11S1500000_31.l2);
        JSONObject metrics = ((ResourceInfo) aLambdaS11S1500000_31.l4).getPerformanceInfo().getMetrics();
        if (metrics != null) {
            metrics.put("total", ((TimeInterval) aLambdaS11S1500000_31.l1).getTotalTime());
        }
        SharedPreferences sharedPreferences = C1529860pnx.LIZ;
        ResourceLoaderConfig resourceConfig = ((ResourceLoaderService) aLambdaS11S1500000_31.l5).getResourceConfig();
        ResourceInfo resourceInfo = (ResourceInfo) aLambdaS11S1500000_31.l4;
        TaskConfig taskConfig = (TaskConfig) aLambdaS11S1500000_31.l3;
        String message = it.getMessage();
        if (message == null) {
            message = "";
        }
        C1529860pnx.LIZIZ(resourceInfo, resourceConfig, taskConfig, message);
        C1529860pnx.LIZLLL((ResourceInfo) aLambdaS11S1500000_31.l4, ((ResourceLoaderService) aLambdaS11S1500000_31.l5).getResourceConfig(), (TaskConfig) aLambdaS11S1500000_31.l3, "fail");
        C1529820pnt c1529820pnt = C1529820pnt.LIZ;
        ResourceInfo resourceInfo2 = (ResourceInfo) aLambdaS11S1500000_31.l4;
        TaskConfig taskConfig2 = (TaskConfig) aLambdaS11S1500000_31.l3;
        c1529820pnt.getClass();
        C1529820pnt.LIZIZ(resourceInfo2, taskConfig2, it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1500000_31(Forest forest, RequestParams requestParams, C1530850ppY c1530850ppY, Function1 function1, String str, RequestOperation requestOperation, int i) {
        super(1);
        this.$t = i;
        this.l5 = forest;
        this.l4 = requestParams;
        this.l2 = c1530850ppY;
        this.l1 = function1;
        this.s0 = str;
        this.l3 = requestOperation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S1500000_31(String str, ResourceInfo resourceInfo, TaskConfig taskConfig, LoggerContext loggerContext, TimeInterval timeInterval, ResourceLoaderService resourceLoaderService, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l4 = resourceInfo;
        this.l3 = taskConfig;
        this.l2 = loggerContext;
        this.l1 = timeInterval;
        this.l5 = resourceLoaderService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS11S1500000_31(WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider, WebMainFrameScriptInjectStrategyProvider webMainFrameScriptInjectStrategyProvider2, WebResourceResponse webResourceResponse, List<C1525000pg7> list, Map.Entry<String, String> entry, String str, AbstractC1523690pe0 abstractC1523690pe0) {
        super(1);
        this.$t = abstractC1523690pe0;
        this.l5 = webMainFrameScriptInjectStrategyProvider;
        this.l2 = webMainFrameScriptInjectStrategyProvider2;
        this.l3 = webResourceResponse;
        this.l1 = list;
        this.s0 = entry;
        this.l4 = str;
    }
}
