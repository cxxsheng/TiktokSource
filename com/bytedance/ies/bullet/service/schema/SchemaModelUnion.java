package com.bytedance.ies.bullet.service.schema;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SchemaModelUnion {
    public final ISchemaData LIZ;
    public ISchemaModel LIZIZ;
    public ISchemaModel LIZJ;
    public ISchemaModel LIZLLL;

    public final ISchemaModel getKitModel() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemaModelUnion:%s", this.LIZ);
    }

    public SchemaModelUnion(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = schemaData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaModelUnion)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((SchemaModelUnion) obj).LIZ}, new Object[]{this.LIZ});
    }
}
