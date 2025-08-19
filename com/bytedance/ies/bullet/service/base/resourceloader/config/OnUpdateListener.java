package com.bytedance.ies.bullet.service.base.resourceloader.config;

import java.util.List;

/* loaded from: classes26.dex */
public interface OnUpdateListener {
    void onUpdateFailed(List<String> list, Throwable th);

    void onUpdateSuccess(List<String> list, String str);

    public static final class DefaultImpls {
        public static /* synthetic */ void onUpdateFailed$default(OnUpdateListener onUpdateListener, List list, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    th = null;
                }
                onUpdateListener.onUpdateFailed(list, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onUpdateFailed");
        }
    }
}
