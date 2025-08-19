package com.bytedance.kmp.live.room.message.data;

import com.bytedance.kmp.live.bean.User;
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
/* loaded from: classes17.dex */
public final class ScreenChatMessage {
    public static final Companion Companion = new Companion();
    public final MessageCommon LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final MessageText LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenChatMessage)) {
            return false;
        }
        ScreenChatMessage screenChatMessage = (ScreenChatMessage) obj;
        return Intrinsics.areEqual(this.LIZ, screenChatMessage.LIZ) && Intrinsics.areEqual(this.LIZIZ, screenChatMessage.LIZIZ) && Intrinsics.areEqual(this.LIZJ, screenChatMessage.LIZJ) && Intrinsics.areEqual(this.LIZLLL, screenChatMessage.LIZLLL);
    }

    public final int hashCode() {
        MessageCommon messageCommon = this.LIZ;
        int iHashCode = (messageCommon == null ? 0 : messageCommon.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        MessageText messageText = this.LIZLLL;
        return iHashCode3 + (messageText != null ? messageText.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScreenChatMessage(common=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", rtfContentV2=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<ScreenChatMessage> serializer() {
            return ScreenChatMessage$$serializer.LIZ;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public ScreenChatMessage(int i, @ProtoNumber(number = 1) MessageCommon messageCommon, @ProtoNumber(number = 2) User user, @ProtoNumber(number = 4) String str, @ProtoNumber(number = 32) MessageText messageText) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, ScreenChatMessage$$serializer.LIZIZ);
        }
        this.LIZ = messageCommon;
        this.LIZIZ = user;
        this.LIZJ = str;
        this.LIZLLL = messageText;
    }
}
