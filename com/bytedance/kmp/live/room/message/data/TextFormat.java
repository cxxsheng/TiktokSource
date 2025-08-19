package com.bytedance.kmp.live.room.message.data;

import X.C372400Ec7;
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
public final class TextFormat {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextFormat)) {
            return false;
        }
        TextFormat textFormat = (TextFormat) obj;
        return Intrinsics.areEqual(this.LIZ, textFormat.LIZ) && this.LIZIZ == textFormat.LIZIZ && this.LIZJ == textFormat.LIZJ && this.LIZLLL == textFormat.LIZLLL && this.LJ == textFormat.LJ && this.LJFF == textFormat.LJFF && this.LJI == textFormat.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextFormat(color=");
        sb.append(this.LIZ);
        sb.append(", italic=");
        sb.append(this.LIZIZ);
        sb.append(", weight=");
        sb.append(this.LIZJ);
        sb.append(", fontSize=");
        sb.append(this.LIZLLL);
        sb.append(", useHighLight=");
        sb.append(this.LJ);
        sb.append(", useRemoteColor=");
        sb.append(this.LJFF);
        sb.append(", ignoreColorMapping=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextFormat> serializer() {
            return C372400Ec7.LIZ;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextFormat(int i, @ProtoNumber(number = 1) String str, @ProtoNumber(number = 3) boolean z, @ProtoNumber(number = 4) int i2, @ProtoNumber(number = 6) int i3, @ProtoNumber(number = 7) boolean z2, @ProtoNumber(number = 8) boolean z3, @ProtoNumber(number = 9) boolean z4) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, C372400Ec7.LIZIZ);
        }
        this.LIZ = str;
        if ((i & 2) == 0) {
            this.LIZIZ = false;
        } else {
            this.LIZIZ = z;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i3;
        }
        if ((i & 16) == 0) {
            this.LJ = false;
        } else {
            this.LJ = z2;
        }
        if ((i & 32) == 0) {
            this.LJFF = false;
        } else {
            this.LJFF = z3;
        }
        if ((i & 64) == 0) {
            this.LJI = false;
        } else {
            this.LJI = z4;
        }
    }
}
