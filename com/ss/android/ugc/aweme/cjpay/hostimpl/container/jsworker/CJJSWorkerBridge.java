package com.ss.android.ugc.aweme.cjpay.hostimpl.container.jsworker;

import O.O;
import X.C1510280pIN;
import X.InterfaceC1509860pHh;
import android.content.Context;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJJSWorkerBridge extends JSModule {
    public static final C1510280pIN Companion = new Object() { // from class: X.0pIN
    };
    public final InterfaceC1509860pHh bridgeList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJJSWorkerBridge(Context context, Object param) {
        InterfaceC1509860pHh interfaceC1509860pHh;
        super(context, param);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof InterfaceC1509860pHh) {
            interfaceC1509860pHh = (InterfaceC1509860pHh) param;
        } else {
            interfaceC1509860pHh = null;
        }
        this.bridgeList = interfaceC1509860pHh;
    }

    @JSMethod
    public final void call(String str, String str2, Callback callback) {
        Object objCreateFailure;
        try {
            realCall(str, str2, callback);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.jsw.CJJSWorkerBridge", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CJHelper.LIZJ().e("CJJSWorkerBridge", O.C("call: methodName: ", str, ", params: ", str2, ", error: ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    private final void realCall(final String str, final String str2, final Callback callback) {
        IJSBMethod iJSBMethodLIZ;
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call: methodName: ");
        sb.append(str);
        sb.append(", params: ");
        sb.append(str2);
        aLogServiceLIZJ.i("CJJSWorkerBridge", StringBuilderCache.release(sb));
        IJSBCallback iJSBCallback = new IJSBCallback() { // from class: X.0pIM
            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
            public final void onStart(IJSBMethod iJSBMethod) {
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
            public final void onSuccess(JSONObject result) {
                Intrinsics.checkNotNullParameter(result, "result");
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callback success: methodName: ");
                sb2.append(str);
                sb2.append(", params: ");
                sb2.append(str2);
                sb2.append(", result: ");
                sb2.append(result);
                aLogServiceLIZJ2.i("CJJSWorkerBridge", StringBuilderCache.release(sb2));
                Callback callback2 = callback;
                if (callback2 != null) {
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.put("code", 1);
                    javaOnlyMap.put("msg", "success");
                    javaOnlyMap.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result));
                    callback2.invoke(javaOnlyMap);
                }
            }

            @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
            public final void onFailed(String errorMsg, JSONObject result) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                Intrinsics.checkNotNullParameter(result, "result");
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("callback failed: methodName: ");
                sb2.append(str);
                sb2.append(", params: ");
                sb2.append(str2);
                sb2.append(", result: ");
                sb2.append(result);
                aLogServiceLIZJ2.i("CJJSWorkerBridge", StringBuilderCache.release(sb2));
                Callback callback2 = callback;
                if (callback2 != null) {
                    JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                    javaOnlyMap.put("code", 0);
                    javaOnlyMap.put("msg", errorMsg);
                    javaOnlyMap.put("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(result));
                    callback2.invoke(javaOnlyMap);
                }
            }
        };
        if (str != null && str.length() != 0) {
            InterfaceC1509860pHh interfaceC1509860pHh = this.bridgeList;
            if (interfaceC1509860pHh != null && (iJSBMethodLIZ = interfaceC1509860pHh.LIZ(str)) != null) {
                Context context = this.mContext;
                if (str2 == null) {
                    str2 = "{}";
                }
                iJSBMethodLIZ.handle(context, KtSafeMethodExtensionKt.safeCreate(str2), iJSBCallback);
                return;
            }
            iJSBCallback.onFailed("method not found", new JSONObject());
            return;
        }
        iJSBCallback.onFailed("methodName is empty", new JSONObject());
    }
}
