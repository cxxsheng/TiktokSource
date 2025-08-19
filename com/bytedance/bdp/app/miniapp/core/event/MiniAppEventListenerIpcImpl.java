package com.bytedance.bdp.app.miniapp.core.event;

import X.C483380Iqj;
import X.C483390Iqk;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppEventListenerIpcImpl implements MiniAppEventListenerIpc {
    @Override // com.bytedance.bdp.app.miniapp.core.event.MiniAppEventListenerIpc
    public Bundle dispatchEvent(String appId, String event, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(event, "event");
        C483380Iqj c483380Iqj = C483390Iqk.LIZ.get(appId);
        if (c483380Iqj != null) {
            return c483380Iqj.LIZ(event, bundle);
        }
        return null;
    }
}
