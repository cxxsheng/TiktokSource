package com.ss.android.ugc.aweme.dependence.download.persistence.task;

import X.InterfaceC2311251FSe;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class UUIDTaskIDGenerator implements InterfaceC2311251FSe {
    @Override // X.InterfaceC2311251FSe
    public String nextTaskID() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
