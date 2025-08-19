package com.ss.android.ugc.aweme.services.composer;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public interface IFlowControlService {

    public interface AsyncResultCallback {
        void onResult(boolean z);
    }

    String getActionTag();

    FlowPage getFlowPage();

    boolean isAsync();

    boolean processFlow(Serializable serializable, IFlowResultCallback iFlowResultCallback);

    Function0<Unit> processFlowAsync(Serializable serializable, AsyncResultCallback asyncResultCallback);

    public static final class DefaultImpls {
        public static boolean isAsync(IFlowControlService iFlowControlService) {
            return false;
        }

        public static Function0<Unit> processFlowAsync(IFlowControlService iFlowControlService, Serializable serializable, AsyncResultCallback callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            return AFLambdaS314S0000000_16.get$arr$(432);
        }
    }
}
