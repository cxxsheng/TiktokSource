package com.ss.android.ugc.aweme.services.composer;

/* loaded from: classes2.dex */
public interface IFlowResultCallback {
    String getCallbackTag();

    void onResult(String str, FlowPage flowPage, String str2, boolean z, int i, IFlowResult iFlowResult, String str3);

    public static final class DefaultImpls {
        public static /* synthetic */ void onResult$default(IFlowResultCallback iFlowResultCallback, String str, FlowPage flowPage, String str2, boolean z, int i, IFlowResult iFlowResult, String str3, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 64) != 0) {
                    str3 = "";
                }
                iFlowResultCallback.onResult(str, flowPage, str2, z, i, iFlowResult, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onResult");
        }
    }
}
