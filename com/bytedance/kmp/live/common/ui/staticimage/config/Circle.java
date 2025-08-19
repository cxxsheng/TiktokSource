package com.bytedance.kmp.live.common.ui.staticimage.config;

import X.C0EQP;
import X.C385960Exz;
import X.C388910F6o;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Circle {
    public static final Companion Companion = new Companion();
    public final ParcelableSnapshotMutableState LIZ;
    public final String LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final int LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public final int LJFF;

    public static final class Companion {
        public final KSerializer<Circle> serializer() {
            return C0EQP.LIZ;
        }
    }

    public Circle() {
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LIZIZ = "FFED3495";
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(2, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(0, C385960Exz.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Circle(color=");
        sb.append(((Number) this.LIZ.getValue()).intValue());
        sb.append(", width=");
        sb.append(((Number) this.LIZJ.getValue()).intValue());
        sb.append(", marginToAvatar=");
        sb.append(((Number) this.LJ.getValue()).intValue());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Circle(int i, String str, int i2, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQP.LIZIZ);
        }
        C388910F6o.LJIILIIL();
        this.LIZ = C388910F6o.LJ(0, C385960Exz.LIZ);
        this.LIZIZ = (i & 1) == 0 ? "FFED3495" : str;
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(2, C385960Exz.LIZ);
        if ((i & 2) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(0, C385960Exz.LIZ);
        if ((i & 4) == 0) {
            this.LJFF = 0;
        } else {
            this.LJFF = i3;
        }
    }
}
