package com.bytedance.kmp.live.room.message.data;

import X.C372380Ec5;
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
public final class TextPieceGift {
    public static final Companion Companion = new Companion();
    public final long LIZ;
    public final PatternRef LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPieceGift)) {
            return false;
        }
        TextPieceGift textPieceGift = (TextPieceGift) obj;
        return this.LIZ == textPieceGift.LIZ && Intrinsics.areEqual(this.LIZIZ, textPieceGift.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        PatternRef patternRef = this.LIZIZ;
        return i + (patternRef == null ? 0 : patternRef.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPieceGift(giftId=");
        sb.append(this.LIZ);
        sb.append(", nameRef=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextPieceGift> serializer() {
            return C372380Ec5.LIZ;
        }
    }

    public TextPieceGift() {
        this.LIZ = 0L;
        this.LIZIZ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextPieceGift(int i, @ProtoNumber(number = 1) long j, @ProtoNumber(number = 2) PatternRef patternRef) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372380Ec5.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = patternRef;
        }
    }
}
