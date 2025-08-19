package com.lynx.tasm.provider;

import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes26.dex */
public abstract class AbsTemplateProvider {

    public interface Callback {
        void onFailed(String str);

        void onSuccess(byte[] bArr);
    }

    public abstract void loadTemplate(String str, Callback callback);

    public void loadTemplate(String str, Callback callback, LynxContext lynxContext) {
        loadTemplate(str, callback);
    }
}
