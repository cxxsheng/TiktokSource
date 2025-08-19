package com.bytedance.ies.bullet.base.utils.logger;

import X.C1500990p3O;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LoggerContext {
    public final List<C1500990p3O> LIZ = new ArrayList();

    public final void pushStage(String name, String sessionId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ((ArrayList) this.LIZ).add(new C1500990p3O(name, sessionId));
    }
}
