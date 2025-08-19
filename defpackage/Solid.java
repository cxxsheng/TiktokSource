package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Solid implements Serializable {

    @SerializedName("color")
    public final List<Double> color;

    private Object[] getObjects() {
        return new Object[]{this.color};
    }

    public final Solid copy(List<Double> color) {
        Intrinsics.checkNotNullParameter(color, "color");
        return new Solid(color);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Solid) {
            return CheckNpe.checkEqual(((Solid) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Solid:%s", getObjects());
    }

    public final List<Double> getColor() {
        return this.color;
    }

    public Solid(List<Double> color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.color = color;
    }
}
