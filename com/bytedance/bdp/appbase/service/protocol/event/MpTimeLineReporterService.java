package com.bytedance.bdp.appbase.service.protocol.event;

import X.C482180Ion;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MpTimeLineReporterService extends ContextService<BdpAppContext> {
    public static final C482180Ion Companion = new Object() { // from class: X.0Ion
    };

    public interface Callback<T> {
        void onError(String str);

        void onSuccess(T t2);
    }

    public abstract void addPageTimelinePoints(String str, JSONArray jSONArray);

    public abstract void addPoint(String str);

    public void addPoint(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public abstract void addPoint(String str, int i, long j, long j2, Callable<JSONObject> callable, boolean z);

    public void addPoint(String name, int i, Callable<JSONObject> callable) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public abstract void addPoint(String str, long j, long j2, Callable<JSONObject> callable);

    public void addPoint(String name, long j, long j2, Callable<JSONObject> callable, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public abstract void addPoint(String str, Callable<JSONObject> callable);

    public abstract void bindRenderViewIdAndRouteId(int i, String str);

    public abstract void collectJSCProfileData(JSONObject[] jSONObjectArr);

    public abstract void collectWebViewTraceData(JSONObject jSONObject);

    public abstract void collectWebViewTraceDataCompleted(JSONObject jSONObject);

    public abstract void flush(String str);

    public abstract int getTraceMode();

    public abstract boolean isJSCEnableProfile(int i);

    public abstract boolean isJsEnableTrace();

    public abstract boolean isWebViewEnableTrace(int i);

    public abstract void onActivityCreated();

    public abstract void onAppCreate();

    public abstract void onAppHide();

    public abstract void onAppInfoInited();

    public abstract void onAppShow();

    public abstract void onDomReady();

    public abstract void onFMP();

    public abstract void onReceiveWebViewMessage(JSONObject jSONObject, String str);

    public abstract void onStartActivity();

    public void reportTimelineGraph(Callback<String> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public abstract void sendJsEndCollectPoints();

    public abstract void sendPointsDirectly(String str);

    public abstract void setTracingRenderViewId(int i);

    public abstract void setWebViewStartTracing();

    public static final class ExtraBuilder {
        public final Map<String, Object> LIZ = new HashMap();

        public final JSONObject build() {
            return new JSONObject(this.LIZ);
        }

        public final ExtraBuilder kv(String key, Object obj) {
            Intrinsics.checkNotNullParameter(key, "key");
            ((HashMap) this.LIZ).put(key, obj);
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MpTimeLineReporterService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }
}
