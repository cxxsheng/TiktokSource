package com.bytedance.kmp.live.room.message.data;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes17.dex */
public final class RoomStatsMessage {
    public static final Companion Companion = new Companion();
    public final MessageCommon LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public static final class Companion {
        public final KSerializer<RoomStatsMessage> serializer() {
            return RoomStatsMessage$$serializer.LIZ;
        }
    }

    public RoomStatsMessage() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public RoomStatsMessage(int i, @ProtoNumber(number = 1) MessageCommon messageCommon, @ProtoNumber(number = 3) String str, @ProtoNumber(number = 4) String str2, @ProtoNumber(number = 5) long j, @ProtoNumber(number = 6) long j2, @ProtoNumber(number = 7) boolean z, @ProtoNumber(number = 8) boolean z2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, RoomStatsMessage$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = messageCommon;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0L;
        } else {
            this.LIZLLL = j;
        }
        if ((i & 16) == 0) {
            this.LJ = 0L;
        } else {
            this.LJ = j2;
        }
        if ((i & 32) == 0) {
            this.LJFF = false;
        } else {
            this.LJFF = z;
        }
        if ((i & 64) == 0) {
            this.LJI = false;
        } else {
            this.LJI = z2;
        }
    }
}
