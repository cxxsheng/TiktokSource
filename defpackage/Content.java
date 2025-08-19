package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Content implements Serializable {

    @SerializedName("solid")
    public final Solid solid;

    private Object[] getObjects() {
        return new Object[]{this.solid};
    }

    public final Content copy(Solid solid) {
        Intrinsics.checkNotNullParameter(solid, "solid");
        return new Content(solid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Content) {
            return CheckNpe.checkEqual(((Content) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Content:%s", getObjects());
    }

    public final Solid getSolid() {
        return this.solid;
    }

    public Content(Solid solid) {
        Intrinsics.checkNotNullParameter(solid, "solid");
        this.solid = solid;
    }
}
