package com.bytedance.kmp.live.room.message.data;

import X.C372390Ec6;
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
public final class TextPiecePatternRef {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPiecePatternRef)) {
            return false;
        }
        TextPiecePatternRef textPiecePatternRef = (TextPiecePatternRef) obj;
        return Intrinsics.areEqual(this.LIZ, textPiecePatternRef.LIZ) && Intrinsics.areEqual(this.LIZIZ, textPiecePatternRef.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPiecePatternRef(key=");
        sb.append(this.LIZ);
        sb.append(", defaultPattern=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextPiecePatternRef> serializer() {
            return C372390Ec6.LIZ;
        }
    }

    public TextPiecePatternRef() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextPiecePatternRef(int i, @ProtoNumber(number = 1) String str, @ProtoNumber(number = 2) String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372390Ec6.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
    }
}
