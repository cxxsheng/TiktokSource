package com.bytedance.kmp.live.room.message.data;

import X.C372360Ec3;
import X.C372410Ec8;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class MessageText {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(C372410Ec8.LIZ), new LinkedHashMapSerializer(StringSerializer.INSTANCE, C372360Ec3.LIZ)};
    public final String LIZ;
    public final TextFormat LIZIZ;
    public final List<TextPiece> LIZJ;
    public final Map<String, SchemaInfo> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageText)) {
            return false;
        }
        MessageText messageText = (MessageText) obj;
        return Intrinsics.areEqual(this.LIZ, messageText.LIZ) && Intrinsics.areEqual(this.LIZIZ, messageText.LIZIZ) && Intrinsics.areEqual(this.LIZJ, messageText.LIZJ) && Intrinsics.areEqual(this.LIZLLL, messageText.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        TextFormat textFormat = this.LIZIZ;
        int iHashCode2 = (iHashCode + (textFormat == null ? 0 : textFormat.hashCode())) * 31;
        List<TextPiece> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, SchemaInfo> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageText(defaultPattern=");
        sb.append(this.LIZ);
        sb.append(", defaultFormat=");
        sb.append(this.LIZIZ);
        sb.append(", textPieces=");
        sb.append(this.LIZJ);
        sb.append(", schemaInfos=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<MessageText> serializer() {
            return MessageText$$serializer.LIZ;
        }
    }

    public MessageText() {
        this.LIZ = "";
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public MessageText(int i, @ProtoNumber(number = 2) String str, @ProtoNumber(number = 3) TextFormat textFormat, @ProtoNumber(number = 4) List list, @ProtoNumber(number = 20) Map map) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, MessageText$$serializer.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? "" : str;
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = textFormat;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = map;
        }
    }
}
