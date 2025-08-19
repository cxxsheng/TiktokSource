package com.bytedance.kmp.live.room.message.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes17.dex */
public final class MessageCommon {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MessageCommon) {
            return CheckNpe.checkEqual(((MessageCommon) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageCommon:%s,%s,%s", LIZ());
    }

    public static final class Companion {
        public final KSerializer<MessageCommon> serializer() {
            return MessageCommon$$serializer.LIZ;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public MessageCommon(int i, @ProtoNumber(number = 1) String str, @ProtoNumber(number = 2) long j, @ProtoNumber(number = 11) long j2) {
        if (3 != (i & 3)) {
            PluginExceptionsKt.throwMissingFieldException(i, 3, MessageCommon$$serializer.LIZIZ);
        }
        this.LIZ = str;
        this.LIZIZ = j;
        if ((i & 4) == 0) {
            this.LIZJ = 0L;
        } else {
            this.LIZJ = j2;
        }
    }
}
