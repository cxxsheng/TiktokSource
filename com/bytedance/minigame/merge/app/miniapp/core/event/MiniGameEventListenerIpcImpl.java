package com.bytedance.minigame.merge.app.miniapp.core.event;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameEventListenerIpcImpl implements MiniGameEventListenerIpc {
    @Override // com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventListenerIpc
    public Bundle dispatchEvent(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        return MiniGameEventDispatcherManager.INSTANCE.dispatch(appId, event, bundle);
    }
}
