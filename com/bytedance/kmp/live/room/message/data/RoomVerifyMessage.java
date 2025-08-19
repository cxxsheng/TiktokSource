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
public final class RoomVerifyMessage {
    public static final Companion Companion = new Companion();
    public final MessageCommon LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<RoomVerifyMessage> serializer() {
            return RoomVerifyMessage$$serializer.LIZ;
        }
    }

    public RoomVerifyMessage() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public RoomVerifyMessage(int i, @ProtoNumber(number = 1) MessageCommon messageCommon, @ProtoNumber(number = 2) int i2, @ProtoNumber(number = 3) String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, RoomVerifyMessage$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = messageCommon;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = 0;
        } else {
            this.LIZIZ = i2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str;
        }
    }
}
