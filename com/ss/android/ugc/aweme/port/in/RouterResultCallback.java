package com.ss.android.ugc.aweme.port.in;

/* loaded from: classes44.dex */
public interface RouterResultCallback {
    void onActionResult(Object obj);

    void onFail(String str, String str2);

    void onIntercept(String str);

    void onMatched(String str);

    void onMissed(String str);

    void onSuccess();
}
