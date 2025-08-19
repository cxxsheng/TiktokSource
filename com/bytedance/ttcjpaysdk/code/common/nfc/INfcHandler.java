package com.bytedance.ttcjpaysdk.code.common.nfc;

/* loaded from: classes35.dex */
public interface INfcHandler {
    boolean canHandle(NfcLaunchData nfcLaunchData);

    void handle(INfcRootAbility iNfcRootAbility);
}
