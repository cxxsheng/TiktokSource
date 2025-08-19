package com.bytedance.timon.network.hook.ttnet;

import X.C1242550iKY;
import X.C1242600iKd;
import X.C1242820iKz;
import X.C461650Hwm;
import X.InterfaceC1248920iUp;
import X.InterfaceC1255900ig5;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.CallServerInterceptor;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.timon.network.api.v2.INetworkUpgradePanel;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timon.network.hook.ttnet.TTNetworkRequestHookImpl;
import com.bytedance.timon.network.hook.ttnet.v2.TTnetModifier;
import com.bytedance.timonbase.v2.kit.Stage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes21.dex */
public final class TTNetHookServiceImpl implements InterfaceC1248920iUp {
    @Override // X.InterfaceC1248930iUq
    public Object addInterceptor(Object obj, final InterfaceC1255900ig5 interfaceC1255900ig5) {
        if (obj instanceof Retrofit.Builder) {
            ((Retrofit.Builder) obj).addInterceptor(new Interceptor(interfaceC1255900ig5) { // from class: X.0ig1
                public final InterfaceC1255900ig5 a;

                {
                    this.a = interfaceC1255900ig5;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:46:0x013d  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0170 A[Catch: all -> 0x01a1, TryCatch #1 {all -> 0x01a1, blocks: (B:52:0x0152, B:57:0x015d, B:59:0x0163, B:60:0x0166, B:61:0x016a, B:63:0x0170, B:65:0x0178, B:68:0x0187, B:70:0x0191), top: B:94:0x0152 }] */
                /* JADX WARN: Removed duplicated region for block: B:83:0x01bd  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x01c6  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x01ee  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r4v1, types: [X.0Hwp] */
                /* JADX WARN: Type inference failed for: r6v1, types: [X.0Hwp] */
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r16) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 516
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1255860ig1.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
                }

                public final void LIZ(CostTimeline costTimeline, TTNetworkRequestHookImpl tTNetworkRequestHookImpl) {
                    Object objCreateFailure;
                    try {
                        costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                        this.a.LIZIZ(tTNetworkRequestHookImpl);
                        costTimeline.logCostTime("after_handleGuardPipelines", null, SystemClock.elapsedRealtimeNanos());
                        this.a.LJ(costTimeline);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.TMTTNetHookInterceptor", "startGuardPipeline", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        this.a.LIZLLL("TMTTNetHookInterceptor_intercept", thM1869exceptionOrNullimpl);
                    }
                }

                public final void LIZIZ(CostTimeline costTimeline, C461680Hwp c461680Hwp) {
                    Object objCreateFailure;
                    try {
                        costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                        this.a.LIZJ(c461680Hwp);
                        costTimeline.logCostTime("after_handleGuardTrafficPipelines", null, SystemClock.elapsedRealtimeNanos());
                        this.a.LJ(costTimeline);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.ttn.TMTTNetHookInterceptor", "startGuardTrafficPipeline", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        this.a.LIZLLL("TMTTNetHookInterceptor_intercept", thM1869exceptionOrNullimpl);
                    }
                }
            });
            return null;
        }
        return null;
    }

    private final void interceptByV2(Request request, Response response) {
        if (request == null) {
            return;
        }
        C461650Hwm c461650Hwm = new C461650Hwm(request, response);
        C1242600iKd c1242600iKd = C1242600iKd.LIZIZ;
        C1242550iKY c1242550iKYLIZIZ = c1242600iKd.LIZIZ(c461650Hwm);
        c1242600iKd.LIZ(Stage.NETWORK_NK_RESPONSE, c1242550iKYLIZIZ);
        c1242600iKd.LIZJ(c1242550iKYLIZIZ);
        TTnetModifier tTnetModifier = (TTnetModifier) c461650Hwm.LJIIIZ;
        if (tTnetModifier.LIZJ) {
            tTnetModifier.LJIIIZ(response);
        }
    }

    @Override // X.InterfaceC1248920iUp
    public Object handleResponse(Object obj, Object[] objArr, InterfaceC1255900ig5 interfaceC1255900ig5) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Request request;
        Object obj2;
        CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "ttnet_response_");
        if (!(obj instanceof CallServerInterceptor)) {
            obj = null;
        }
        CallServerInterceptor callServerInterceptor = (CallServerInterceptor) obj;
        if (callServerInterceptor != null) {
            request = callServerInterceptor.request();
        } else {
            request = null;
        }
        if (objArr != null) {
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                obj2 = objArr[i];
                if (obj2 instanceof Response) {
                    break;
                }
            }
            obj2 = null;
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Response)) {
            obj2 = null;
        }
        Response response = (Response) obj2;
        if (response != null) {
            costTimeline.logCostTime("after_read_response", null, SystemClock.elapsedRealtimeNanos());
            INetworkUpgradePanel iNetworkUpgradePanel = C1242820iKz.LIZ;
            if (C1242820iKz.LIZIZ) {
                interceptByV2(request, response);
            } else {
                TTNetworkResponseHookImpl tTNetworkResponseHookImpl = new TTNetworkResponseHookImpl(response, interfaceC1255900ig5, AbsNetworkHookApi.Stage.RESPONSE_FUSE);
                costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                interfaceC1255900ig5.LIZ(tTNetworkResponseHookImpl);
                costTimeline.logCostTime("after_fuse", null, SystemClock.elapsedRealtimeNanos());
                if (tTNetworkResponseHookImpl.isModify()) {
                    costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                    tTNetworkResponseHookImpl.modifyResponse();
                    costTimeline.logCostTime("after_modify_response", null, SystemClock.elapsedRealtimeNanos());
                }
                costTimeline.logCostTime("", null, SystemClock.elapsedRealtimeNanos());
                interfaceC1255900ig5.LIZIZ(tTNetworkResponseHookImpl);
                costTimeline.logCostTime("after_guard", null, SystemClock.elapsedRealtimeNanos());
                interfaceC1255900ig5.LJ(costTimeline);
                return null;
            }
        }
        return null;
    }
}
