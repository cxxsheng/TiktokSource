package com.bytedance.kmp.live.bean.follow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class FollowInfo {
    public static final Companion Companion = new Companion();
    public long LIZ;

    public static final class Companion {
        public final KSerializer<FollowInfo> serializer() {
            return FollowInfo$$serializer.LIZ;
        }
    }

    public FollowInfo() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public FollowInfo(int i, @ProtoNumber(number = 3) long j) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, FollowInfo$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0L;
        } else {
            this.LIZ = j;
        }
    }
}
