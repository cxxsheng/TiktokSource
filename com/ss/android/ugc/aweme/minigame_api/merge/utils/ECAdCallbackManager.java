package com.ss.android.ugc.aweme.minigame_api.merge.utils;

import com.ss.android.ugc.aweme.minigame_api.merge.listener.MiniGameECAdCallbackWrapper;
import java.lang.ref.SoftReference;

/* loaded from: classes30.dex */
public final class ECAdCallbackManager {
    public static final ECAdCallbackManager INSTANCE = new ECAdCallbackManager();
    public static SoftReference<MiniGameECAdCallbackWrapper> callbackRef;

    public final MiniGameECAdCallbackWrapper getCallback() {
        SoftReference<MiniGameECAdCallbackWrapper> softReference = callbackRef;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public final void setCallback(MiniGameECAdCallbackWrapper miniGameECAdCallbackWrapper) {
        SoftReference<MiniGameECAdCallbackWrapper> softReference;
        if (miniGameECAdCallbackWrapper != null) {
            softReference = new SoftReference<>(miniGameECAdCallbackWrapper);
        } else {
            softReference = null;
        }
        callbackRef = softReference;
    }
}
