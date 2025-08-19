package com.bytedance.kmp.live.room.message.data;

import X.C1F8P;
import androidx.core.view.MotionEventCompat;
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
public final class ChatMessage {
    public static final Companion Companion = new Companion();
    public final MessageCommon LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final MessageText LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) obj;
        return Intrinsics.areEqual(this.LIZ, chatMessage.LIZ) && Intrinsics.areEqual(this.LIZIZ, chatMessage.LIZIZ) && Intrinsics.areEqual(this.LIZJ, chatMessage.LIZJ) && this.LIZLLL == chatMessage.LIZLLL && Intrinsics.areEqual(this.LJ, chatMessage.LJ);
    }

    public final int hashCode() {
        MessageCommon messageCommon = this.LIZ;
        int iHashCode = (messageCommon == null ? 0 : messageCommon.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        MessageText messageText = this.LJ;
        return i + (messageText != null ? messageText.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatMessage(common=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", eventTime=");
        sb.append(this.LIZLLL);
        sb.append(", rtfContent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<ChatMessage> serializer() {
            return ChatMessage$$serializer.LIZ;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public ChatMessage(int i, @ProtoNumber(number = 1) MessageCommon messageCommon, @ProtoNumber(number = 2) User user, @ProtoNumber(number = 3) String str, @ProtoNumber(number = 15) long j, @ProtoNumber(number = MotionEventCompat.AXIS_GENERIC_10) MessageText messageText) {
        if (23 != (i & 23)) {
            PluginExceptionsKt.throwMissingFieldException(i, 23, ChatMessage$$serializer.LIZIZ);
        }
        this.LIZ = messageCommon;
        this.LIZIZ = user;
        this.LIZJ = str;
        if ((i & 8) == 0) {
            this.LIZLLL = C1F8P.LIZ().LIZIZ();
        } else {
            this.LIZLLL = j;
        }
        this.LJ = messageText;
    }
}
