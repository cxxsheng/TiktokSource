package com.tt.miniapp.jsbridge;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS199S0101000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS26S1210000_11;
import kotlin.jvm.internal.ALambdaS46S1101000_11;
import kotlin.jvm.internal.ALambdaS51S2200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class JsRuntimeService extends ContextService<BdpAppContext> {
    public final String TAG;
    public BaseBundleModel baseBundleModel;
    public boolean hasInit;
    public AbsentValue<JsRuntime> mJsRuntimeValue;

    public JsRuntime getJsRuntime() {
        return null;
    }

    public boolean isWorkerInjectReady() {
        return false;
    }

    public abstract Chain<JsRuntime> loadJsRuntime();

    public final BaseBundleModel getBaseBundle() {
        return this.baseBundleModel;
    }

    public final boolean getHasInit() {
        return this.hasInit;
    }

    public final AbsentValue<JsRuntime> getMJsRuntimeValue() {
        return this.mJsRuntimeValue;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        logInfo(this.TAG, "#JsRuntime destroy");
    }

    public final BaseBundleModel bindBaseBundle() {
        BaseBundleModel baseBundleModel = this.baseBundleModel;
        if (baseBundleModel != null) {
            return baseBundleModel;
        }
        synchronized (this) {
            BaseBundleModel baseBundleModel2 = this.baseBundleModel;
            if (baseBundleModel2 != null) {
                return baseBundleModel2;
            }
            BaseBundleModel baseBundleModelSelectBaseBundle = selectBaseBundle();
            this.baseBundleModel = baseBundleModelSelectBaseBundle;
            return baseBundleModelSelectBaseBundle;
        }
    }

    public final void flushCodeCache() {
        loadJsRuntime().join(AFLambdaS424S0000000_11.get$arr$(193)).start();
    }

    public final String getBaseBundleVerString() {
        IBaseBundleVersionInfo versionInfo;
        String updateVersionStr;
        BaseBundleModel baseBundle = getBaseBundle();
        if (baseBundle == null || (versionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) == null || (updateVersionStr = versionInfo.getUpdateVersionStr()) == null) {
            return "null";
        }
        return updateVersionStr;
    }

    public BaseBundleModel selectBaseBundle() {
        MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
        Application applicationContext = getAppContext().getApplicationContext();
        miniAppBaseBundleManager.getClass();
        return MiniAppBaseBundleManager.LIZJ(applicationContext, true);
    }

    public final boolean isSTCCoverageTest() {
        AbsentValue<JsRuntime>.Value<JsRuntime> value;
        JsRuntime v;
        if ((!DebugUtil.debug() && !DebugUtil.isLocalTest()) || (value = this.mJsRuntimeValue.getValue()) == null || (v = value.getV()) == null || !v.m1059isHelSDk()) {
            return false;
        }
        return true;
    }

    public final void setHasInit(boolean z) {
        this.hasInit = z;
    }

    public final void setMJsRuntimeValue(AbsentValue<JsRuntime> absentValue) {
        Intrinsics.checkNotNullParameter(absentValue, "<set-?>");
        this.mJsRuntimeValue = absentValue;
    }

    public final void postOnJsc(JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        postOnJsc("", callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsRuntimeService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "JsRuntimeService";
        this.mJsRuntimeValue = new AbsentValue<>();
    }

    public final synchronized void initJsRuntime(JsRuntime jsRuntime) {
        if (this.hasInit) {
            return;
        }
        if (jsRuntime != null) {
            this.mJsRuntimeValue.setValueIfAbsent(jsRuntime);
        }
        bindBaseBundle();
        this.hasInit = true;
    }

    public final boolean isJsFileExeSuc(String src) {
        JsRuntime v;
        Intrinsics.checkNotNullParameter(src, "src");
        AbsentValue<JsRuntime>.Value<JsRuntime> value = this.mJsRuntimeValue.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.isJsFileExeSuc(src);
        }
        return false;
    }

    public final boolean isJsFilePostSuc(String src) {
        JsRuntime v;
        Intrinsics.checkNotNullParameter(src, "src");
        AbsentValue<JsRuntime>.Value<JsRuntime> value = this.mJsRuntimeValue.getValue();
        if (value != null && (v = value.getV()) != null) {
            return v.isJsFilePostSuc(src);
        }
        return false;
    }

    public final void notifyWebViewReady(final int i) {
        loadJsRuntime().join(new Function2<Flow, JsRuntime, Chain<Event>>() { // from class: com.tt.miniapp.jsbridge.JsRuntimeService.notifyWebViewReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Event> invoke(Flow flow, JsRuntime jsRuntime) {
                Flow join = flow;
                JsRuntime runtime = jsRuntime;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(runtime, "runtime");
                return runtime.notifyWebViewReady(i);
            }
        }).map(new ALambdaS199S0101000_11(this, i, 3)).start();
    }

    public final void handleApiInvoke(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        loadJsRuntime().join(new ALambdaS587S0200000_11(this, apiInvokeInfo, 214)).map(new ALambdaS948S0100000_11(this, 536)).start();
    }

    public final void postOnJsc(String trace, final Function1<? super JsScopedContext, Unit> callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        postOnJsc(trace, new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsbridge.JsRuntimeService.postOnJsc.3
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext it) {
                Function1<JsScopedContext, Unit> function1 = callback;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                function1.invoke(it);
            }
        });
    }

    public final void sendMsgToJsCore(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        sendStringDataToJsCore$default(this, event, str, (Integer) null, (Long) null, 12, (Object) null).certain(new ALambdaS244S1100000_11(this, event, 4)).start();
    }

    public final void webviewEvent(int i, UniApp.WebViewEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        loadJsRuntime().map(new ALambdaS199S0101000_11(i, event, 4)).start();
    }

    public final Chain<Throwable> exeInJsc(String trace, JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return loadJsRuntime().join(new ALambdaS230S1100000_11(trace, callback, 96)).certain(AFLambdaS473S0000000_11.get$arr$(21));
    }

    public final void logInfo(String tag, String msg) {
        JsRuntime v;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        AbsentValue<JsRuntime>.Value<JsRuntime> value = this.mJsRuntimeValue.getValue();
        if (value != null && (v = value.getV()) != null) {
            v.logInfo(tag, msg);
        } else {
            getAppContext().getLog().i(tag, msg);
        }
    }

    public final Chain<Throwable> postJsFileIfNot(String src, Long l) {
        Intrinsics.checkNotNullParameter(src, "src");
        return loadJsRuntime().join(new ALambdaS230S1100000_11(src, l, 97)).certain(AFLambdaS473S0000000_11.get$arr$(23));
    }

    public final void postOnJsc(String trace, JsEngine.ScopeCallback callback) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Chain<N> map = loadJsRuntime().map(new ALambdaS230S1100000_11(trace, callback, 98));
        final ALambdaS230S1100000_11 aLambdaS230S1100000_11 = new ALambdaS230S1100000_11(this, trace, 99);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.jsbridge.JsRuntimeService$postOnJsc$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS230S1100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    public final Chain<Throwable> sendBufferDataToJsCore(DataBuffer data, Long l) {
        Intrinsics.checkNotNullParameter(data, "data");
        return loadJsRuntime().join(new ALambdaS587S0200000_11(data, l, 215)).certain(AFLambdaS473S0000000_11.get$arr$(24));
    }

    public final Chain<Throwable> sendJsonDataToJsCore(String event, JSONObject param) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        return loadJsRuntime().join(new ALambdaS230S1100000_11(event, param, 100)).certain(AFLambdaS473S0000000_11.get$arr$(25));
    }

    public final void notifyPageReady(final int i, final ByteBuffer stat, final long j) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        loadJsRuntime().join(new Function2<Flow, JsRuntime, Chain<Event>>() { // from class: com.tt.miniapp.jsbridge.JsRuntimeService.notifyPageReady.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Chain<Event> invoke(Flow flow, JsRuntime jsRuntime) {
                Flow join = flow;
                JsRuntime runtime = jsRuntime;
                Intrinsics.checkNotNullParameter(join, "$this$join");
                Intrinsics.checkNotNullParameter(runtime, "runtime");
                return runtime.notifyPageReady(i, stat, j);
            }
        }).map(new ALambdaS199S0101000_11(this, i, 2)).start();
    }

    public final void logError(String tag, String msg, Throwable tr) {
        JsRuntime v;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tr, "tr");
        AbsentValue<JsRuntime>.Value<JsRuntime> value = this.mJsRuntimeValue.getValue();
        if (value != null && (v = value.getV()) != null) {
            v.logError(tag, msg, tr);
        } else {
            getAppContext().getLog().e(tag, msg, tr);
        }
    }

    public final void sendMsgToJsCore(String event, String str, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        sendStringDataToJsCore(event, str, Integer.valueOf(i), (Long) null).certain(new ALambdaS46S1101000_11(this, event, i, 0)).start();
    }

    public final Chain<Throwable> sendJsonDataToJsCore(String event, JSONObject param, Function0<Unit> postSuccess) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(postSuccess, "postSuccess");
        return loadJsRuntime().join(new ALambdaS180S1200000_11(event, (String) param, (JSONObject) postSuccess, (Function0<Unit>) 38)).certain(AFLambdaS473S0000000_11.get$arr$(26));
    }

    public final Chain<Throwable> exeJsFileIfNot(String src, Long l, boolean z, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(src, "src");
        return loadJsRuntime().join(new ALambdaS26S1210000_11(src, (String) l, (Long) z, (boolean) function0, (Function0<Unit>) 1)).certain(AFLambdaS473S0000000_11.get$arr$(22));
    }

    public final Chain<Throwable> sendStringDataToJsCore(String event, String str, Long l, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadJsRuntime().join(new ALambdaS51S2200000_11(event, str, (String) l, (Long) function0, (Function0<Unit>) 11)).certain(AFLambdaS473S0000000_11.get$arr$(28));
    }

    public final Chain<Throwable> sendStringDataToJsCore(String event, String str, Integer num, Long l) {
        Intrinsics.checkNotNullParameter(event, "event");
        return loadJsRuntime().join(new ALambdaS51S2200000_11(event, str, num, l, 10)).certain(AFLambdaS473S0000000_11.get$arr$(27));
    }

    public static /* synthetic */ Chain sendBufferDataToJsCore$default(JsRuntimeService jsRuntimeService, DataBuffer dataBuffer, Long l, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                l = null;
            }
            return jsRuntimeService.sendBufferDataToJsCore(dataBuffer, l);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendBufferDataToJsCore");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chain exeJsFileIfNot$default(JsRuntimeService jsRuntimeService, String str, Long l, boolean z, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                l = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            return jsRuntimeService.exeJsFileIfNot(str, l, z, function0);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exeJsFileIfNot");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Chain sendStringDataToJsCore$default(JsRuntimeService jsRuntimeService, String str, String str2, Long l, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                function0 = null;
            }
            return jsRuntimeService.sendStringDataToJsCore(str, str2, l, (Function0<Unit>) function0);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendStringDataToJsCore");
    }

    public static /* synthetic */ Chain sendStringDataToJsCore$default(JsRuntimeService jsRuntimeService, String str, String str2, Integer num, Long l, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                num = null;
            }
            if ((i & 8) != 0) {
                l = null;
            }
            return jsRuntimeService.sendStringDataToJsCore(str, str2, num, l);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendStringDataToJsCore");
    }
}
