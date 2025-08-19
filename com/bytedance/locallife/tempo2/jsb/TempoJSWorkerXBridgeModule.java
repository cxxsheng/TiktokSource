package com.bytedance.locallife.tempo2.jsb;

import X.C1511640pKZ;
import X.C1520800pZL;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.locallife.tempo2.debug.api.IModulesCollectorService;
import com.bytedance.locallife.tempo2.debug.module.method.Type;
import com.bytedance.locallife.tempo2.jsb.TempoJSWorkerXBridgeModule;
import com.bytedance.locallife.tempo2.vmruntime.impl.bridge.TempoBaseModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.utils.WorkerUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class TempoJSWorkerXBridgeModule extends TempoBaseModule {
    public final C1520800pZL jsWorkerBridge;

    /* JADX WARN: Illegal instructions before constructor call */
    public TempoJSWorkerXBridgeModule(Context context, Object params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1511640pKZ c1511640pKZ = (C1511640pKZ) params;
        super(c1511640pKZ.LIZIZ, context);
        this.jsWorkerBridge = c1511640pKZ.LIZ;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0pIQ, com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall] */
    @JSMethod
    public final void call(final String functionName, final ReadableMap readableMap, final Callback callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            final String url = this.jsWorkerBridge.LJIILIIL.getUrl();
            if (url == null) {
                url = "";
            }
            final ?? r2 = new BaseBridgeCall<ReadableMap>(functionName, readableMap, url) { // from class: X.0pIQ
                public final PlatformType LJJIJL;
                public final ReadableMap LJJIJLIJ;
                public final String LJJIL;

                @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                public final PlatformType LIZJ() {
                    return this.LJJIJL;
                }

                @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                public final String LIZLLL() {
                    return this.LJJIL;
                }

                @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                public final ReadableMap getParams() {
                    return this.LJJIJLIJ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
                public final JSONObject LIZ() {
                    JavaOnlyMap javaOnlyMap;
                    JSONObject jSONObject;
                    ReadableMap readableMap2 = this.LJJIJLIJ;
                    if (!(readableMap2 instanceof JavaOnlyMap) || (javaOnlyMap = (JavaOnlyMap) readableMap2) == null || (jSONObject = javaOnlyMap.toJSONObject()) == null) {
                        return new JSONObject();
                    }
                    return jSONObject;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(functionName);
                    Intrinsics.checkNotNullParameter(functionName, "methodName");
                    Intrinsics.checkNotNullParameter(url, "pageUrl");
                    this.LJJIJL = PlatformType.WORKER;
                    if (readableMap != null) {
                        try {
                            if (readableMap.hasKey("namespace")) {
                                String string = readableMap.getString("namespace");
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                LJ(string);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.js.TempoBridgeCall", "unwra1p", "java/lang/Exception", ProfileManager.VERSION);
                            readableMap = new JavaOnlyMap();
                        }
                    }
                    if (readableMap != null) {
                        if (readableMap.hasKey("data")) {
                            readableMap = readableMap.getMap("data");
                            if (readableMap == null) {
                                readableMap = new JavaOnlyMap();
                            }
                        }
                    } else {
                        readableMap = new JavaOnlyMap();
                    }
                    this.LJJIJLIJ = readableMap;
                    this.LJJIL = url;
                }
            };
            this.jsWorkerBridge.handleCall(r2, new BridgeResultCallback<ReadableMap>(r2, callback, this, functionName, jCurrentTimeMillis, readableMap) { // from class: X.0pKY
                public final /* synthetic */ Callback LIZJ;
                public final /* synthetic */ TempoJSWorkerXBridgeModule LIZLLL;
                public final /* synthetic */ String LJ;
                public final /* synthetic */ long LJFF;
                public final /* synthetic */ ReadableMap LJI;

                @Override // com.bytedance.sdk.xbridge.cn.protocol.BridgeResultCallback
                public final void dispatchPlatformInvoke(ReadableMap readableMap2) {
                    IModulesCollectorService iModulesCollectorServiceLIZ;
                    JsonObject jsonObjectLIZLLL;
                    ReadableMap data = readableMap2;
                    Intrinsics.checkNotNullParameter(data, "data");
                    try {
                        Callback callback2 = this.LIZJ;
                        if (callback2 != null) {
                            callback2.invoke(data);
                        }
                        C1869250ydM devToolHelper = this.LIZLLL.getDevToolHelper();
                        if (devToolHelper != null && (iModulesCollectorServiceLIZ = devToolHelper.LIZ()) != null) {
                            Type type = Type.Call;
                            String str = this.LJ;
                            long j = this.LJFF;
                            String strValueOf = String.valueOf(System.currentTimeMillis() - this.LJFF);
                            ReadableMap readableMap3 = this.LJI;
                            if (readableMap3 != null) {
                                jsonObjectLIZLLL = WorkerUtils.LIZLLL(readableMap3);
                            } else {
                                jsonObjectLIZLLL = null;
                            }
                            String strValueOf2 = String.valueOf(jsonObjectLIZLLL);
                            String string = WorkerUtils.LIZLLL(data).toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            iModulesCollectorServiceLIZ.LIZ(new C1511690pKe(type, str, j, strValueOf, strValueOf2, string));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.js.TempoJSWorkerXBridgeModule$call$1$1", "dispatchPlatformInvoke", "java/lang/Exception", ProfileManager.VERSION);
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dispatchPlatformInvoke  ");
                        sb.append(this.LJ);
                        sb.append(" exception:. ");
                        sb.append(e);
                        hybridLogger.e("TempoJSWorkerXBridgeModule", StringBuilderCache.release(sb), null, null);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(r2);
                    this.LIZJ = callback;
                    this.LIZLLL = this;
                    this.LJ = functionName;
                    this.LJFF = jCurrentTimeMillis;
                    this.LJI = readableMap;
                    Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<com.bytedance.vmsdk.jsbridge.utils.ReadableMap>");
                }
            });
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.js.TempoJSWorkerXBridgeModule", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle ");
            sb.append(functionName);
            sb.append(" exception:. ");
            sb.append(thM1869exceptionOrNullimpl);
            hybridLogger.e("TempoJSWorkerXBridgeModule", StringBuilderCache.release(sb), null, null);
        }
    }
}
