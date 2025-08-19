package com.bytedance.android.livesdkapi.eventbus;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CheckAnchorStickerStatusEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final CheckAnchorStickerStatusCallback LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CheckAnchorStickerStatusEvent) {
            return CheckNpe.checkEqual(((CheckAnchorStickerStatusEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckAnchorStickerStatusEvent:%s,%s,%s", LIZ());
    }

    public final CheckAnchorStickerStatusCallback getCallback() {
        return this.LIZJ;
    }

    public final String getEffectID() {
        return this.LIZ;
    }

    public final String getPanel() {
        return this.LIZIZ;
    }

    public CheckAnchorStickerStatusEvent(String effectID, String panel, CheckAnchorStickerStatusCallback callback) {
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = effectID;
        this.LIZIZ = panel;
        this.LIZJ = callback;
    }
}
