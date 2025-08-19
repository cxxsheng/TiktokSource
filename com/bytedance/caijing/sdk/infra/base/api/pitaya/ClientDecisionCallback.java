package com.bytedance.caijing.sdk.infra.base.api.pitaya;

/* loaded from: classes32.dex */
public interface ClientDecisionCallback {
    String getABTestValAndExposure(String str);

    String storeStringRead(String str, String str2);

    void storeStringWrite(String str, String str2);
}
