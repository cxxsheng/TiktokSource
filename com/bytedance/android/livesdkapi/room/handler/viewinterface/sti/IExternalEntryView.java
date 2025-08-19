package com.bytedance.android.livesdkapi.room.handler.viewinterface.sti;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IExternalEntryView {
    public final View LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IExternalEntryView) {
            return CheckNpe.checkEqual(((IExternalEntryView) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IExternalEntryView:%s,%s", LIZ());
    }

    public /* synthetic */ IExternalEntryView(View view) {
        this(view, 1000L);
    }

    public IExternalEntryView(View view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = j;
    }
}
