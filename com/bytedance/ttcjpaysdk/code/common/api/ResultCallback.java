package com.bytedance.ttcjpaysdk.code.common.api;

/* loaded from: classes35.dex */
public interface ResultCallback {
    void onFail(String str, String str2);

    void onSuccess();

    public static final class DefaultImpls {
        public static /* synthetic */ void onFail$default(ResultCallback resultCallback, String str, String str2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "";
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                resultCallback.onFail(str, str2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFail");
        }
    }
}
