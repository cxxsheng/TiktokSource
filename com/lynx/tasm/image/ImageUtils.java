package com.lynx.tasm.image;

import android.text.TextUtils;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableType;

/* loaded from: classes32.dex */
public class ImageUtils {

    public static class LocalCacheState {
        public boolean mAwaitLocalCache;
        public boolean mUseLocalCache;
    }

    public static LocalCacheState parseLocalCache(Dynamic dynamic) {
        LocalCacheState localCacheState = new LocalCacheState();
        if (dynamic == null) {
            localCacheState.mUseLocalCache = false;
        } else {
            ReadableType type = dynamic.getType();
            if (type == ReadableType.Boolean) {
                localCacheState.mUseLocalCache = dynamic.asBoolean();
                localCacheState.mAwaitLocalCache = false;
                return localCacheState;
            }
            if (type == ReadableType.String) {
                String strAsString = dynamic.asString();
                if (!TextUtils.isEmpty(strAsString) && !"none".equals(strAsString) && !"false".equals(strAsString)) {
                    if (!"default".equals(strAsString) && !"true".equals(strAsString)) {
                        if ("await".equals(strAsString)) {
                            localCacheState.mUseLocalCache = true;
                            localCacheState.mAwaitLocalCache = true;
                            return localCacheState;
                        }
                    } else {
                        localCacheState.mUseLocalCache = true;
                        localCacheState.mAwaitLocalCache = false;
                        return localCacheState;
                    }
                } else {
                    localCacheState.mUseLocalCache = false;
                    localCacheState.mAwaitLocalCache = false;
                    return localCacheState;
                }
            }
        }
        return localCacheState;
    }
}
