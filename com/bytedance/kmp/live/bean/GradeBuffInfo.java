package com.bytedance.kmp.live.bean;

import com.bytedance.kmp.live.bean.base.ImageModel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.protobuf.ProtoNumber;

@Serializable
/* loaded from: classes54.dex */
public final class GradeBuffInfo {
    public static final Companion Companion = new Companion();
    public final ImageModel LIZ;

    public static final class Companion {
        public final KSerializer<GradeBuffInfo> serializer() {
            return GradeBuffInfo$$serializer.LIZ;
        }
    }

    public GradeBuffInfo() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public GradeBuffInfo(int i, @ProtoNumber(number = 5) ImageModel imageModel) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, GradeBuffInfo$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = imageModel;
        }
    }
}
