package com.bytedance.kmp.live.room.message.data;

import X.C372420Ec9;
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
/* loaded from: classes54.dex */
public final class TextPieceUser {
    public static final Companion Companion = new Companion();
    public final User LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextPieceUser)) {
            return false;
        }
        TextPieceUser textPieceUser = (TextPieceUser) obj;
        return Intrinsics.areEqual(this.LIZ, textPieceUser.LIZ) && this.LIZIZ == textPieceUser.LIZIZ && this.LIZJ == textPieceUser.LIZJ && Intrinsics.areEqual(this.LIZLLL, textPieceUser.LIZLLL) && Intrinsics.areEqual(this.LJ, textPieceUser.LJ);
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (((((user == null ? 0 : user.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPieceUser(user=");
        sb.append(this.LIZ);
        sb.append(", withColon=");
        sb.append(this.LIZIZ);
        sb.append(", selfShowRealName=");
        sb.append(this.LIZJ);
        sb.append(", prefixString=");
        sb.append(this.LIZLLL);
        sb.append(", postfixString=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<TextPieceUser> serializer() {
            return C372420Ec9.LIZ;
        }
    }

    public TextPieceUser() {
        this.LIZ = null;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public TextPieceUser(int i, @ProtoNumber(number = 1) User user, @ProtoNumber(number = 2) boolean z, @ProtoNumber(number = 3) boolean z2, @ProtoNumber(number = 5) String str, @ProtoNumber(number = 6) String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372420Ec9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = user;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = false;
        } else {
            this.LIZIZ = z;
        }
        if ((i & 4) == 0) {
            this.LIZJ = false;
        } else {
            this.LIZJ = z2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
