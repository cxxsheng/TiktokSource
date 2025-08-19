package com.bytedance.im.core.internal.task_manage.delay_task.param;

import com.bytedance.im.core.proto.MessageBody;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvSubInfoTaskParam {
    public static final Companion LIZJ = new Companion();
    public final int LIZ;
    public final MessageBody LIZIZ;

    public static final class Companion {
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GetConvSubInfoTaskParam) {
            return CheckNpe.checkEqual(((GetConvSubInfoTaskParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetConvSubInfoTaskParam:%s,%s", LIZ());
    }

    public static final class Builder {
        public int LIZ;
        public MessageBody LIZIZ;

        public final GetConvSubInfoTaskParam LIZ() {
            if (this.LIZIZ != null) {
                int i = this.LIZ;
                MessageBody messageBody = this.LIZIZ;
                Intrinsics.checkNotNull(messageBody);
                return new GetConvSubInfoTaskParam(i, messageBody);
            }
            "MessageBody cannot be null".toString();
            throw new IllegalArgumentException("MessageBody cannot be null");
        }
    }

    public GetConvSubInfoTaskParam(int i, MessageBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = i;
        this.LIZIZ = body;
    }
}
