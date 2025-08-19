package com.tt.miniapp.jsworker;

import android.os.Process;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.ObjectSerializer;
import com.bytedance.unisus.unicorn.UniApp;
import com.bytedance.unisus.unicorn.Unicorn;
import com.bytedance.unisus.unicorn.V8Serializer;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.tt.miniapp.jsbridge.JsObjectSerializer;
import com.tt.miniapp.jsbridge.JsThreadCallback;
import com.tt.miniapp.jsbridge.V8Env;
import com.tt.miniapp.jsworker.JsWorker;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsWorker$jscCallback$1 implements JsThreadCallback, JsEngine.Observer {
    public final /* synthetic */ JsWorker this$0;

    @Override // com.he.jsbinding.JsEngine.Observer
    public void onEvent(int i, String str) {
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void cleanup() {
        this.this$0.logInfo("JsWorker", "#cleanup");
        UniApp uniApp = this.this$0.uniApp;
        Intrinsics.checkNotNull(uniApp);
        uniApp.destroy();
        JsWorker jsWorker = this.this$0;
        jsWorker.uniApp = null;
        jsWorker.mJsThread = null;
        jsWorker.mJsThreadHandler = null;
        JsEngine jsEngine = jsWorker.mJsEngine;
        if (jsEngine != null) {
            jsEngine.detachNAPIEnv(jsWorker.mJsEnv);
        }
    }

    public JsWorker$jscCallback$1(JsWorker jsWorker) {
        this.this$0 = jsWorker;
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void createJsEngineFailed(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.this$0.logError("JsWorker", "#createJsEngineFailed", e);
        this.this$0.mJscLoadValue.setValueIfAbsent(new ErrorCodeEvent(ErrorCode.JSCORE.TMA_JS_ENGINE_ERROR, "worker createJsEngineFailed", e, null));
    }

    @Override // com.tt.miniapp.jsbridge.JsThreadCallback
    public void setup(JsEngine engine) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.this$0.mJsCoreStartRt = SystemClock.elapsedRealtime();
        this.this$0.logInfo("JsWorker", "#setup worker");
        Process.setThreadPriority(-20);
        BdpHandler bdpHandler = new BdpHandler();
        QmiHandler.setName2(bdpHandler, "JsWorker$jscCallback$1_setup_handler");
        BdpHandler bdpHandler2 = bdpHandler;
        bdpHandler2.name = "JscHandler";
        JsWorker jsWorker = this.this$0;
        jsWorker.mJsThreadHandler = bdpHandler2;
        jsWorker.mJsEngine = engine;
        jsWorker.mJsEnv = engine.attachNAPIEnv();
        JsWorker jsWorker2 = this.this$0;
        jsWorker2.uniApp = Unicorn.NewAppContext(jsWorker2.jscLoader, jsWorker2.mJsEnv, jsWorker2.getBaseBundle());
        engine.setObserver(this);
        final JsWorker jsWorker3 = this.this$0;
        engine.run(new JsEngine.ScopeCallback() { // from class: com.tt.miniapp.jsworker.JsWorker$jscCallback$1$setup$1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) throws SecurityException {
                ErrorCodeEvent errorCodeEvent;
                JsObject jsObjectGlobal = jsScopedContext.global();
                Function1<ObjectSerializer, Unit> function1InitEnv = V8Env.INSTANCE.initEnv(jsWorker3.getBaseBundle(), true, null);
                try {
                    ByteBuffer byteBufferAlloc = BufferPool.alloc();
                    try {
                        V8Serializer v8Serializer = new V8Serializer(byteBufferAlloc, 1);
                        v8Serializer.value((Function1<? super ObjectSerializer, Unit>) function1InitEnv);
                        jsScopedContext.pushSerialized(v8Serializer.crop());
                        BufferPool.release(byteBufferAlloc);
                    } catch (Throwable th) {
                        BufferPool.release(byteBufferAlloc);
                        throw th;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.tt.m.jsw.JsWorker$jscCallback$1$setup$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    jsWorker3.logError("JsWorker", "worker initEnv error", th2);
                    new JsObjectSerializer(jsScopedContext).value((Function1<? super ObjectSerializer, Unit>) function1InitEnv);
                }
                jsObjectGlobal.set("Env");
                JsObject ttJSCore = jsScopedContext.createObject();
                JsWorker.Companion companion = JsWorker.Companion;
                Intrinsics.checkNotNullExpressionValue(ttJSCore, "ttJSCore");
                companion.registerFuntions2Js(jsScopedContext, ttJSCore, jsWorker3.getWorkerBridge());
                jsObjectGlobal.set("ttJSCore", ttJSCore);
                try {
                    jsWorker3.loadCoreJs(jsScopedContext);
                    errorCodeEvent = null;
                    jsWorker3.logInfo("JsWorker", "#setup (loadCoreJs success)");
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.tt.m.jsw.JsWorker$jscCallback$1$setup$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    errorCodeEvent = new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CORE_EXECUTE_ERROR, "loadCoreJs Failed", th3, null);
                    jsWorker3.logError("JsWorker", "##setup (loadCoreJs failed)", errorCodeEvent);
                }
                jsWorker3.mJsCoreEndRt = SystemClock.elapsedRealtime();
                jsWorker3.mJscLoadValue.setValueIfAbsent(errorCodeEvent);
            }
        });
    }
}
