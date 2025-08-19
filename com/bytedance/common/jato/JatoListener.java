package com.bytedance.common.jato;

/* loaded from: classes37.dex */
public interface JatoListener {
    void onDebugInfo(String str);

    void onErrorInfo(String str, Throwable th);
}
