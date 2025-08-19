package com.ss.android.ugc.aweme.miniluna.idl.media;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetMedia {

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final NetMediaType type;

    private Object[] getObjects() {
        return new Object[]{this.id, this.type};
    }

    public final NetMedia copy(String id, NetMediaType netMediaType) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new NetMedia(id, netMediaType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NetMedia) {
            return CheckNpe.checkEqual(((NetMedia) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NetMedia:%s,%s", getObjects());
    }

    public final String getId() {
        return this.id;
    }

    public final NetMediaType getType() {
        return this.type;
    }

    public NetMedia(String id, NetMediaType netMediaType) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.type = netMediaType;
    }
}
