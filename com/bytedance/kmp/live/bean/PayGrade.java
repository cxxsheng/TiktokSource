package com.bytedance.kmp.live.bean;

import androidx.core.view.MotionEventCompat;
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
public final class PayGrade {
    public static final Companion Companion = new Companion();
    public final ImageModel LIZ;
    public final ImageModel LIZIZ;
    public final GradeBuffInfo LIZJ;

    public static final class Companion {
        public final KSerializer<PayGrade> serializer() {
            return PayGrade$$serializer.LIZ;
        }
    }

    public PayGrade() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public PayGrade(int i, @ProtoNumber(number = MotionEventCompat.AXIS_LTRIGGER) ImageModel imageModel, @ProtoNumber(number = 19) ImageModel imageModel2, @ProtoNumber(number = 26) GradeBuffInfo gradeBuffInfo) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, PayGrade$$serializer.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = imageModel;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = imageModel2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = gradeBuffInfo;
        }
    }
}
