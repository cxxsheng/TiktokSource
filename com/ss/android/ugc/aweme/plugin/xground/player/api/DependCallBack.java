package com.ss.android.ugc.aweme.plugin.xground.player.api;

import java.util.Map;

/* loaded from: classes31.dex */
public interface DependCallBack {
    void onResult(int i, String str, Map<String, String> map);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void onResult$default(DependCallBack dependCallBack, int i, String str, Map map, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    str = null;
                }
                if ((i2 & 4) != 0) {
                    map = null;
                }
                dependCallBack.onResult(i, str, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onResult");
        }
    }
}
