package com.bytedance.android.xr.interaction;

import X.C1822560xQ3;
import X.InterfaceC1822720xQJ;
import X.RunnableC1822850xQW;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.utils.FrequencyController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.ALambdaS612S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XROpService {
    public static final ArrayList<InterfaceC1822720xQJ> LIZ = new ArrayList<>();
    public static final FrequencyController LIZIZ = new FrequencyController(AFLambdaS449S0000000_36.get$arr$(2));

    public static void LIZ(OperationRequest operationRequest, Function2 function2) {
        Intrinsics.checkNotNullParameter(operationRequest, "operationRequest");
        FrequencyController frequencyController = LIZIZ;
        ALambdaS612S0200000_36 aLambdaS612S0200000_36 = new ALambdaS612S0200000_36(operationRequest, (OperationRequest) function2, (Function2<? super Boolean, ? super OperationRequest, Unit>) 0);
        frequencyController.getClass();
        aLambdaS612S0200000_36.invoke(FrequencyController.SendState.STATE_PREPARE, null);
        if (frequencyController.LIZLLL == null) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logId: ");
            sb.append(operationRequest.getLogId());
            sb.append(" don't need wait and request immediately");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_frequency] FrequencyController", StringBuilderCache.release(sb), 1);
            frequencyController.LIZIZ.invoke(operationRequest, aLambdaS612S0200000_36);
            RunnableC1822850xQW runnableC1822850xQW = new RunnableC1822850xQW(frequencyController, aLambdaS612S0200000_36);
            XQContext.INSTANCE.getMainHandler().postDelayed(runnableC1822850xQW, frequencyController.LIZ);
            frequencyController.LIZLLL = runnableC1822850xQW;
            return;
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("seqId: ");
        sb2.append(operationRequest.getLogId());
        sb2.append(" need wait and in stack (size: ");
        sb2.append(((LinkedBlockingDeque) frequencyController.LIZJ).size());
        sb2.append(')');
        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_frequency] FrequencyController", StringBuilderCache.release(sb2), 1);
        ((LinkedBlockingDeque) frequencyController.LIZJ).push(operationRequest);
        aLambdaS612S0200000_36.invoke(FrequencyController.SendState.STATE_SEND, null);
    }
}
