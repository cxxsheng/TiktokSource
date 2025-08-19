package com.bytedance.minigame.merge.app.miniapp.core.event;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameEventDispatcher {
    public final String appId;
    public final Map<String, BdpAppInstanceEventListener> eventListeners;

    public final String getAppId() {
        return this.appId;
    }

    public final void removeEventListener(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.eventListeners.remove(event);
    }

    public MiniGameEventDispatcher(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        this.eventListeners = new LinkedHashMap();
    }

    public final void addEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eventListeners.put(event, listener);
    }

    public final Bundle dispatch(String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(event, "event");
        BdpAppInstanceEventListener bdpAppInstanceEventListener = this.eventListeners.get(event);
        if (bdpAppInstanceEventListener != null) {
            return bdpAppInstanceEventListener.onEvent(event, bundle);
        }
        return null;
    }
}
