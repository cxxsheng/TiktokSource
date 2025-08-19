package defpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EffectResource {

    @SerializedName("resource_id")
    public final String resource_id;

    @SerializedName("source")
    public final int source;

    @SerializedName("type")
    public final String type;

    private Object[] getObjects() {
        return new Object[]{this.resource_id, Integer.valueOf(this.source), this.type};
    }

    public final EffectResource copy(String resource_id, int i, String type) {
        Intrinsics.checkNotNullParameter(resource_id, "resource_id");
        Intrinsics.checkNotNullParameter(type, "type");
        return new EffectResource(resource_id, i, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EffectResource) {
            return CheckNpe.checkEqual(((EffectResource) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EffectResource:%s,%s,%s", getObjects());
    }

    public final String getResource_id() {
        return this.resource_id;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getType() {
        return this.type;
    }

    public EffectResource(String resource_id, int i, String type) {
        Intrinsics.checkNotNullParameter(resource_id, "resource_id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.resource_id = resource_id;
        this.source = i;
        this.type = type;
    }
}
