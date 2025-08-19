package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Root implements Serializable {

    @SerializedName("duration")
    public final int duration;

    @SerializedName("name")
    public final String name;

    @SerializedName("preview_time")
    public final double previewTime;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.duration), this.name, Double.valueOf(this.previewTime)};
    }

    public final Root copy(int i, String name, double d) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Root(i, name, d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Root) {
            return CheckNpe.checkEqual(((Root) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Root:%s,%s,%s", getObjects());
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getName() {
        return this.name;
    }

    public final double getPreviewTime() {
        return this.previewTime;
    }

    public Root() {
        this(3, "rootWidget", 1.5d);
    }

    public Root(int i, String name, double d) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.duration = i;
        this.name = name;
        this.previewTime = d;
    }
}
