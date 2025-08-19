package com.bytedance.bdp.appbase.strategy;

import java.util.Map;

/* loaded from: classes4.dex */
public interface BdpHostImageXUploadListener {
    void onResult(boolean z, String str, String str2, Map<String, ? extends Object> map);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onResult$default(BdpHostImageXUploadListener bdpHostImageXUploadListener, boolean z, String str, String str2, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    map = null;
                }
                bdpHostImageXUploadListener.onResult(z, str, str2, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onResult");
        }
    }
}
