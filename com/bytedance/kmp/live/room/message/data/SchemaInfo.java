package com.bytedance.kmp.live.room.message.data;

import X.C372360Ec3;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class SchemaInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaInfo)) {
            return false;
        }
        SchemaInfo schemaInfo = (SchemaInfo) obj;
        return Intrinsics.areEqual(this.LIZ, schemaInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, schemaInfo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaInfo(schemaUrl=");
        sb.append(this.LIZ);
        sb.append(", schemaKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SchemaInfo> serializer() {
            return C372360Ec3.LIZ;
        }
    }

    public SchemaInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public SchemaInfo(int i, @ProtoNumber(number = 1) String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372360Ec3.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        this.LIZIZ = null;
    }
}
