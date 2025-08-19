package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PreDecodeConfig {

    @SerializedName("enable_pre_decode")
    public final boolean enable;

    @SerializedName("schema_list")
    public final List<String> schemas;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), this.schemas};
    }

    public final PreDecodeConfig copy(boolean z, List<String> schemas) {
        Intrinsics.checkNotNullParameter(schemas, "schemas");
        return new PreDecodeConfig(z, schemas);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreDecodeConfig) {
            return CheckNpe.checkEqual(((PreDecodeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreDecodeConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<String> getSchemas() {
        return this.schemas;
    }

    public PreDecodeConfig() {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public PreDecodeConfig(boolean z, List<String> schemas) {
        Intrinsics.checkNotNullParameter(schemas, "schemas");
        this.enable = z;
        this.schemas = schemas;
    }
}
