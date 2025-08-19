package com.tt.frontendapiinterface;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class PriorityDispatchBackPressedHandler implements Comparable<PriorityDispatchBackPressedHandler> {
    public final int priority;

    public abstract boolean dispatchBackPressed();

    public final int getPriority() {
        return this.priority;
    }

    public PriorityDispatchBackPressedHandler(int i) {
        this.priority = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(PriorityDispatchBackPressedHandler other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.priority - other.priority;
    }
}
