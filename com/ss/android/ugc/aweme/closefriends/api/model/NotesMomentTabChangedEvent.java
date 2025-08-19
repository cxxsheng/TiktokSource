package com.ss.android.ugc.aweme.closefriends.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NotesMomentTabChangedEvent {
    public final NotesMomentTab LIZ;
    public final NotesMomentTab LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NotesMomentTabChangedEvent) {
            return CheckNpe.checkEqual(((NotesMomentTabChangedEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotesMomentTabChangedEvent:%s,%s,%s", LIZ());
    }

    public final NotesMomentTab getCurTab() {
        return this.LIZIZ;
    }

    public final boolean isInitial() {
        return this.LIZJ;
    }

    public NotesMomentTabChangedEvent(NotesMomentTab preTab, NotesMomentTab curTab, boolean z) {
        Intrinsics.checkNotNullParameter(preTab, "preTab");
        Intrinsics.checkNotNullParameter(curTab, "curTab");
        this.LIZ = preTab;
        this.LIZIZ = curTab;
        this.LIZJ = z;
    }
}
