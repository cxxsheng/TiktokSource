package com.bytedance.ies.bullet.service.base;

/* loaded from: classes26.dex */
public interface IPreRenderCallback {
    void onFailed(PoolResult poolResult, String str);

    void onSuccess(String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void onFailed$default(IPreRenderCallback iPreRenderCallback, PoolResult poolResult, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str = null;
                }
                iPreRenderCallback.onFailed(poolResult, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFailed");
        }
    }
}
