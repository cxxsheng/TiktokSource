package com.bytedance.bdp.serviceapi.hostimpl.pay;

/* loaded from: classes35.dex */
public interface ClientPayListener {

    public static final class DefaultImpls {
        public static void onCancel(ClientPayListener clientPayListener) {
        }
    }

    void onCancel();

    void onFailed(String str);

    void onSuccess();
}
