package com.bytedance.ies.fluent2.net;

/* loaded from: classes42.dex */
public interface DataCallback<Data> extends BaseDataCallback<Data> {
    void onError(Throwable th, boolean z);

    public static final class DefaultImpls {
        public static /* synthetic */ void onError$default(DataCallback dataCallback, Throwable th, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = false;
                }
                dataCallback.onError(th, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onError");
        }
    }
}
