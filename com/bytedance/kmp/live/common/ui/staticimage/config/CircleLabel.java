package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C0EHR;
import X.C385960Exz;
import X.C388910F6o;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class CircleLabel {
    public static final Companion Companion = new Companion();
    public final ParcelableSnapshotMutableState LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;

    public static final class Companion {
        public final KSerializer<CircleLabel> serializer() {
            return C0EHR.LIZ;
        }
    }

    public CircleLabel() {
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(1, C385960Exz.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CircleLabel(url='");
        sb.append((String) this.LIZ.getValue());
        sb.append("', type=");
        sb.append(((Number) this.LIZIZ.getValue()).intValue());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public CircleLabel(int i) {
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ("", C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(1, C385960Exz.LIZ);
    }
}
