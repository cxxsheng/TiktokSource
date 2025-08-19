package com.ss.android.ugc.aweme.benchmark;

import X.C1784050wPw;
import X.C1787420wVN;
import X.C2267911Dj0;
import X.C2268111DjK;
import X.InterfaceC1778310wGg;
import X.InterfaceC2267871Diw;
import Y.ACallableS435S0100000_49;
import android.os.Bundle;
import android.os.RemoteException;
import com.benchmark.collection.ByteBenchV2;
import com.benchmark.port.BTCFeature;
import com.benchmark.tools.DefaultSharedpreference;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BenchmarkServiceImpl implements IBenchmarkService {
    public InterfaceC2267871Diw collection;

    @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
    public float getByteBenchDeviceScore() {
        InterfaceC1778310wGg interfaceC1778310wGgLIZIZ = C1787420wVN.LIZJ().LIZIZ(1128);
        Intrinsics.checkNotNullExpressionValue(interfaceC1778310wGgLIZIZ, "getByteBenchStrategy(...)");
        BTCFeature bTCFeature = BTCFeature.LIZJ;
        Bundle bundle = new Bundle();
        interfaceC1778310wGgLIZIZ.LJIIZILJ(new BTCFeature[]{bTCFeature}, bundle);
        return bundle.getFloat(bTCFeature.LIZ, -1.0f);
    }

    @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
    public float getByteBenchVideoRecordScore() {
        InterfaceC1778310wGg interfaceC1778310wGgLIZIZ = C1787420wVN.LIZJ().LIZIZ(1128);
        Intrinsics.checkNotNullExpressionValue(interfaceC1778310wGgLIZIZ, "getByteBenchStrategy(...)");
        BTCFeature bTCFeature = BTCFeature.LJIIJ;
        Bundle bundle = new Bundle();
        interfaceC1778310wGgLIZIZ.LJIIZILJ(new BTCFeature[]{bTCFeature}, bundle);
        return bundle.getFloat(bTCFeature.LIZ, -1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
    public void stopBenchmark() {
        T tValueOf;
        int i;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_benchmark_task", 31744, true)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.collection == null) {
                this.collection = C2267911Dj0.LIZJ.LIZ();
            }
            InterfaceC2267871Diw interfaceC2267871Diw = this.collection;
            if (interfaceC2267871Diw != null) {
                ByteBenchV2 byteBenchV2 = (ByteBenchV2) interfaceC2267871Diw;
                if (byteBenchV2.LIZLLL != ByteBenchV2.STATUS.RUN) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stopByteBench: invaild status: ");
                    sb.append(byteBenchV2.LIZLLL);
                    StringBuilderCache.release(sb);
                    C1784050wPw.LIZIZ("BytebenchV2");
                    i = -4;
                } else {
                    byteBenchV2.LIZLLL = ByteBenchV2.STATUS.STOPPING;
                    C2268111DjK.LIZ(new ACallableS435S0100000_49(byteBenchV2, 0), C2268111DjK.LJ);
                    i = 0;
                }
                tValueOf = Integer.valueOf(i);
            } else {
                tValueOf = 0;
            }
            callResult.value = tValueOf;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService
    public void startBenchmark(final int i) {
        T tValueOf;
        int i2;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_benchmark_task", 31744, true)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.collection == null) {
                this.collection = C2267911Dj0.LIZJ.LIZ();
            }
            InterfaceC2267871Diw interfaceC2267871Diw = this.collection;
            if (interfaceC2267871Diw != null) {
                final ByteBenchV2 byteBenchV2 = (ByteBenchV2) interfaceC2267871Diw;
                if (byteBenchV2.LIZLLL != ByteBenchV2.STATUS.LOAD && byteBenchV2.LIZLLL != ByteBenchV2.STATUS.STOP) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startByteBench: invaild status: ");
                    sb.append(byteBenchV2.LIZLLL);
                    StringBuilderCache.release(sb);
                    C1784050wPw.LIZIZ("BytebenchV2");
                    i2 = -4;
                } else {
                    byteBenchV2.LIZLLL = ByteBenchV2.STATUS.START;
                    if (i == -1) {
                        i2 = -1;
                    } else {
                        C2268111DjK.LIZ(new Callable<Void>() { // from class: X.1Dit
                            @Override // java.util.concurrent.Callable
                            public final Void call() {
                                String string = DefaultSharedpreference.getInstance().getString(C2268001Dj9.LJIJI.LIZ, "benchmark");
                                if (string != null && string.length() > 0) {
                                    try {
                                        byteBenchV2.LIZIZ.LIZ(i, C2267911Dj0.LIZJ.LIZIZ.LIZJ, string);
                                        return null;
                                    } catch (RemoteException e) {
                                        if (byteBenchV2.LIZ != null) {
                                            C2267761Dil.LIZ(e);
                                            byteBenchV2.LIZ.LIZ(101, -1, "Start Task failed because of RemoteException");
                                            return null;
                                        }
                                        return null;
                                    }
                                }
                                C1784050wPw.LIZIZ("BytebenchV2");
                                return null;
                            }
                        }, C2268111DjK.LJ);
                        i2 = 0;
                    }
                }
                tValueOf = Integer.valueOf(i2);
            } else {
                tValueOf = 0;
            }
            callResult.value = tValueOf;
        }
        callScope.getCallResult();
    }
}
