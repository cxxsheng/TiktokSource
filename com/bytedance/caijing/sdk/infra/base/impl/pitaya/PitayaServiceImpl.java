package com.bytedance.caijing.sdk.infra.base.impl.pitaya;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.ClientDecisionCallback;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaCallBack;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.RetainDecisionModuleExecFunction;
import com.bytedance.caijing.sdk.infra.base.api.pitaya.TaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYSettingsCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.jsbridge.utils.JavaScriptObject;
import com.bytedance.vmsdk.registry.JavaScriptModule;
import com.bytedance.vmsdk.worker.InitParams;
import com.bytedance.vmsdk.worker.JsWorker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PitayaServiceImpl implements PitayaService {
    public JsWorker a;

    @JavaScriptObject(name = "dataHandlerModule")
    /* loaded from: classes44.dex */
    public interface DataHandlerModule extends JavaScriptModule {
        void onTrackEvent(String str, String str2);
    }

    @JavaScriptObject(name = "retainDecisionModule")
    /* loaded from: classes44.dex */
    public interface RetainDecisionModule extends JavaScriptModule {
        String decideAvailableWndType(String str);

        String decideWndType(String str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void evaluateJavaScript(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        JsWorker jsWorker = this.a;
        if (jsWorker != null) {
            jsWorker.evaluateJavaScript(code);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final byte[] compress(Object obj) throws IOException {
        Bitmap bitmap;
        if ((obj instanceof PTYCvMat) && (bitmap = ((PTYCvMat) obj).getBitmap()) != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArray;
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public void onSubmitEvent(final String eventName, final Map<String, ? extends Object> evtParams) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(evtParams, "evtParams");
        JsWorker jsWorker = this.a;
        if (jsWorker != null) {
            jsWorker.postOnJSRunner(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.onSubmitEvent.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DataHandlerModule dataHandlerModule;
                    boolean z;
                    JsWorker jsWorker2 = PitayaServiceImpl.this.a;
                    if (jsWorker2 != null && (dataHandlerModule = (DataHandlerModule) jsWorker2.getJavaScriptModule(DataHandlerModule.class)) != null) {
                        String str = eventName;
                        PitayaServiceImpl pitayaServiceImpl = PitayaServiceImpl.this;
                        Map<String, Object> map = evtParams;
                        pitayaServiceImpl.getClass();
                        if (map != null && !map.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        String str2 = "{}";
                        if (!z) {
                            try {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
                                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.pit5", "matjstr", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        dataHandlerModule.onTrackEvent(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void starRunVmJSWorker(Context context, ClientDecisionCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CJPiModule.Companion.getClass();
        CJPiModule.callback = callback;
        JSModuleManager jSModuleManager = new JSModuleManager(context);
        jSModuleManager.registerModule("CJPayIntelligenceJsModule", CJPiModule.class, null);
        InitParams.Builder builder = new InitParams.Builder();
        builder.withBizName("caijing_pay_intelligence");
        builder.withEngineType(JsWorker.EngineType.QUICKJS);
        builder.withCodeCachePath(null);
        builder.withEnableInspector(false);
        builder.withJSModuleManager(jSModuleManager);
        this.a = new JsWorker(builder.build());
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final Pair<Boolean, String> decideWndTypeViaJs(final String params, long j, final RetainDecisionModuleExecFunction functionName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "{}";
        JsWorker jsWorker = this.a;
        if (jsWorker != null) {
            jsWorker.postOnJSRunner(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.decideWndTypeViaJs.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        try {
                            RetainDecisionModuleExecFunction retainDecisionModuleExecFunction = functionName;
                            String str = "{}";
                            if (retainDecisionModuleExecFunction == RetainDecisionModuleExecFunction.DECIDE_AVAILABLE_WND_TYPE) {
                                Ref.ObjectRef<String> objectRef2 = objectRef;
                                JsWorker jsWorker2 = this.a;
                                T t2 = str;
                                if (jsWorker2 != null) {
                                    RetainDecisionModule retainDecisionModule = (RetainDecisionModule) jsWorker2.getJavaScriptModule(RetainDecisionModule.class);
                                    t2 = str;
                                    if (retainDecisionModule != null) {
                                        String strDecideAvailableWndType = retainDecisionModule.decideAvailableWndType(params);
                                        t2 = str;
                                        if (strDecideAvailableWndType != null) {
                                            t2 = strDecideAvailableWndType;
                                        }
                                    }
                                }
                                objectRef2.element = t2;
                            } else if (retainDecisionModuleExecFunction == RetainDecisionModuleExecFunction.DECIDE_WND_TYPE) {
                                Ref.ObjectRef<String> objectRef3 = objectRef;
                                JsWorker jsWorker3 = this.a;
                                T t3 = str;
                                if (jsWorker3 != null) {
                                    RetainDecisionModule retainDecisionModule2 = (RetainDecisionModule) jsWorker3.getJavaScriptModule(RetainDecisionModule.class);
                                    t3 = str;
                                    if (retainDecisionModule2 != null) {
                                        String strDecideWndType = retainDecisionModule2.decideWndType(params);
                                        t3 = str;
                                        if (strDecideWndType != null) {
                                            t3 = strDecideWndType;
                                        }
                                    }
                                }
                                objectRef3.element = t3;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.PitayaServiceImpl$decideWndTypeViaJs$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
        }
        return new Pair<>(Boolean.valueOf(countDownLatch.await(j, TimeUnit.MILLISECONDS)), objectRef.element);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void registerApplogRunEventCallback(Context context, String aid, String business, final TaskResultCallback taskResultCallback) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(business, "business");
        PitayaCoreFactory.getCore(aid).registerApplogRunEventCallback(business, new PTYTaskResultCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.registerApplogRunEventCallback.1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String string;
                JSONObject params;
                TaskResultCallback taskResultCallback2 = taskResultCallback;
                if (taskResultCallback2 != null) {
                    String string2 = null;
                    if (pTYError != null) {
                        string = pTYError.toString();
                    } else {
                        string = null;
                    }
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    if (pTYPackageInfo != null) {
                        string2 = pTYPackageInfo.toString();
                    }
                    taskResultCallback2.onResult(z, string, params, string2);
                }
            }
        });
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void init(final Context context, final JSONObject jSONObject, final String aid, final PitayaCallBack pitayaCallBack) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (context == null || jSONObject == null || PitayaCoreFactory.getCore(aid).isReady()) {
            return;
        }
        HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
        if (hostSetupWatcher.isHostSetup()) {
            LIZ(context, jSONObject, aid, pitayaCallBack);
        } else {
            hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.init.1
                @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                public void onHostSetup(boolean z) {
                    if (z) {
                        PitayaServiceImpl pitayaServiceImpl = PitayaServiceImpl.this;
                        Context context2 = context;
                        JSONObject jSONObject2 = jSONObject;
                        String str = aid;
                        PitayaCallBack pitayaCallBack2 = pitayaCallBack;
                        pitayaServiceImpl.getClass();
                        PitayaServiceImpl.LIZ(context2, jSONObject2, str, pitayaCallBack2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void runTask(final String aid, final String business, JSONObject params, final TaskResultCallback taskResultCallback) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(params, "params");
        IPitayaCore.DefaultImpls.runTask$default(PitayaCoreFactory.getCore(aid), business, new PTYTaskData(params), null, new PTYTaskResultCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.runTask.3
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String string;
                String string2;
                String string3 = null;
                if (z && pTYTaskData != null && pTYTaskData.getParams() != null) {
                    TaskResultCallback taskResultCallback2 = taskResultCallback;
                    if (taskResultCallback2 != null) {
                        if (pTYError != null) {
                            string2 = pTYError.toString();
                        } else {
                            string2 = null;
                        }
                        JSONObject params2 = pTYTaskData.getParams();
                        if (pTYPackageInfo != null) {
                            string3 = pTYPackageInfo.toString();
                        }
                        taskResultCallback2.onResult(true, string2, params2, string3);
                        return;
                    }
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (pTYError != null) {
                    String str = aid;
                    String str2 = business;
                    KtSafeMethodExtensionKt.safePut(jSONObject, "error_code", Integer.valueOf(pTYError.getCode()));
                    KtSafeMethodExtensionKt.safePut(jSONObject, PushMessageHelper.ERROR_MESSAGE, pTYError.getSummary());
                    KtSafeMethodExtensionKt.safePut(jSONObject, "aid", str);
                    KtSafeMethodExtensionKt.safePut(jSONObject, "business", str2);
                }
                TaskResultCallback taskResultCallback3 = taskResultCallback;
                if (taskResultCallback3 == null) {
                    return;
                }
                if (pTYError != null) {
                    string = pTYError.toString();
                } else {
                    string = null;
                }
                if (pTYPackageInfo != null) {
                    string3 = pTYPackageInfo.toString();
                }
                taskResultCallback3.onResult(false, string, jSONObject, string3);
            }
        }, 4, null);
    }

    public static void LIZ(Context context, final JSONObject jSONObject, String str, final PitayaCallBack pitayaCallBack) {
        try {
            PTYSetupInfo.Builder builder = new PTYSetupInfo.Builder();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            builder.LIZ = str;
            String strOptString = jSONObject.optString("appVersion");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            builder.LIZIZ = strOptString;
            String strOptString2 = jSONObject.optString("channel");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            builder.LIZJ = strOptString2;
            builder.LIZLLL = new PTYDIDCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl$setUpPitaya$builder$1$1
                @Override // com.bytedance.pitaya.api.PTYDIDCallback
                public String getDid() {
                    String strOptString3 = jSONObject.optString("did");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    return strOptString3;
                }
            };
            builder.LJ = new PTYUIDCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl$setUpPitaya$builder$1$2
                @Override // com.bytedance.pitaya.api.PTYUIDCallback
                public String getUid() {
                    String strOptString3 = jSONObject.optString("uid");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    return strOptString3;
                }
            };
            builder.LJFF = null;
            builder.LJI = new PTYSettingsCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl$setUpPitaya$builder$1$3
                @Override // com.bytedance.pitaya.api.PTYSettingsCallback
                public JSONObject getSettings(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    PitayaCallBack pitayaCallBack2 = pitayaCallBack;
                    if (pitayaCallBack2 != null) {
                        return pitayaCallBack2.getSettings(key);
                    }
                    return null;
                }
            };
            builder.LJII = 2;
            builder.LJIIIIZZ = true;
            builder.LJIIIZ = null;
            builder.LJIIJ = 2;
            builder.LJIIJJI = null;
            builder.LJIIL = false;
            builder.LJIILIIL = false;
            builder.LJIILJJIL = null;
            PitayaCoreFactory.getCore(str).setup(context, builder.build(), new PTYSetupCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl$setUpPitaya$1
                @Override // com.bytedance.pitaya.api.PTYSetupCallback
                public void onResult(boolean z, PTYError pTYError) {
                    String string;
                    PitayaCallBack pitayaCallBack2 = pitayaCallBack;
                    if (pitayaCallBack2 != null) {
                        if (pTYError != null) {
                            string = pTYError.toString();
                        } else {
                            string = null;
                        }
                        pitayaCallBack2.onResult(z, string);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.pit.pit5", "seuppi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, org.json.JSONObject] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final Pair<Boolean, JSONObject> runTask(final String aid, final String business, JSONObject params, long j) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(params, "params");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IPitayaCore.DefaultImpls.runTask$default(PitayaCoreFactory.getCore(aid), business, new PTYTaskData(params), null, new PTYTaskResultCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.runTask.4
            /* JADX WARN: Type inference failed for: r0v7, types: [T, org.json.JSONObject] */
            /* JADX WARN: Type inference failed for: r2v0, types: [T, org.json.JSONObject] */
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                if (z && pTYTaskData != null && pTYTaskData.getParams() != null) {
                    objectRef.element = pTYTaskData.getParams();
                    booleanRef.element = true;
                } else if (pTYError != null) {
                    Ref.ObjectRef<JSONObject> objectRef2 = objectRef;
                    String str = aid;
                    String str2 = business;
                    ?? jSONObject = new JSONObject();
                    KtSafeMethodExtensionKt.safePut(jSONObject, "err_code", Integer.valueOf(pTYError.getCode()));
                    KtSafeMethodExtensionKt.safePut(jSONObject, "err_msg", pTYError.getSummary());
                    KtSafeMethodExtensionKt.safePut(jSONObject, "aid", str);
                    KtSafeMethodExtensionKt.safePut(jSONObject, "business", str2);
                    objectRef2.element = jSONObject;
                }
                countDownLatch.countDown();
            }
        }, 4, null);
        if (!countDownLatch.await(j, TimeUnit.MILLISECONDS)) {
            ?? jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "err_code", "-4");
            KtSafeMethodExtensionKt.safePut(jSONObject, "err_msg", "pitaya算法超时");
            objectRef.element = jSONObject;
        }
        return new Pair<>(Boolean.valueOf(booleanRef.element), objectRef.element);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.pitaya.PitayaService
    public final void runTask(String aid, int i, String business, Bitmap bitmap, final TaskResultCallback taskResultCallback) throws JSONException {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        IPitayaCore core = PitayaCoreFactory.getCore(aid);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("image", new PTYCvMat(bitmap, null));
        jSONObject.put("type", i);
        IPitayaCore.DefaultImpls.runTask$default(core, business, new PTYTaskData(jSONObject), null, new PTYTaskResultCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.pitaya.PitayaServiceImpl.runTask.2
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                String string;
                JSONObject params;
                TaskResultCallback taskResultCallback2 = taskResultCallback;
                if (taskResultCallback2 != null) {
                    String string2 = null;
                    if (pTYError != null) {
                        string = pTYError.toString();
                    } else {
                        string = null;
                    }
                    if (pTYTaskData != null) {
                        params = pTYTaskData.getParams();
                    } else {
                        params = null;
                    }
                    if (pTYPackageInfo != null) {
                        string2 = pTYPackageInfo.toString();
                    }
                    taskResultCallback2.onResult(z, string, params, string2);
                }
            }
        }, 4, null);
    }
}
