package com.bytedance.ttcjpaysdk.code.common.nfc;

/* loaded from: classes35.dex */
public interface INfcBizProcessor {

    public interface Callback {

        public static final class DefaultImpls {
        }

        void onFail(String str, String str2);

        void onSuccess();
    }

    String getBizId();

    void process(NfcBizParam nfcBizParam, Callback callback);
}
