package com.relax.embedding.module.gen;

import X.C412570Fzo;
import com.relax.embedding.module.NativeModuleCallback;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class RequestCallbackAndroid {
    public NativeModuleCallback mCallback;

    public RequestCallbackAndroid(NativeModuleCallback nativeModuleCallback) {
        this.mCallback = nativeModuleCallback;
    }

    public void onSucceeded(C412570Fzo c412570Fzo) {
        new HashMap();
        throw null;
    }

    public void onFailed(int i, String str) {
        this.mCallback.onFailed(i, str);
    }
}
