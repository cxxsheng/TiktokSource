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
public final class PrivilegeScreenChatMessage {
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
        if (!(obj instanceof PrivilegeScreenChatMessage)) {
            return false;
        }
        PrivilegeScreenChatMessage privilegeScreenChatMessage = (PrivilegeScreenChatMessage) obj;
        return Intrinsics.areEqual(this.LIZ, privilegeScreenChatMessage.LIZ) && Intrinsics.areEqual(this.LIZIZ, privilegeScreenChatMessage.LIZIZ) && Intrinsics.areEqual(this.LIZJ, privilegeScreenChatMessage.LIZJ) && this.LIZLLL == privilegeScreenChatMessage.LIZLLL && Intrinsics.areEqual(this.LJ, privilegeScreenChatMessage.LJ);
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
        sb.append("PrivilegeScreenChatMessage(common=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(", rtfContent=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<PrivilegeScreenChatMessage> serializer() {
            return PrivilegeScreenChatMessage$$serializer.LIZ;
        }
    }

    public PrivilegeScreenChatMessage() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = 0L;
        this.LJ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public PrivilegeScreenChatMessage(int i, @ProtoNumber(number = 1) MessageCommon messageCommon, @ProtoNumber(number = 2) User user, @ProtoNumber(number = 3) String str, @ProtoNumber(number = 5) long j, @ProtoNumber(number = 8) MessageText messageText) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, PrivilegeScreenChatMessage$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = messageCommon;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = user;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0L;
        } else {
            this.LIZLLL = j;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = messageText;
        }
    }
}
