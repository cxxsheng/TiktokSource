package com.bytedance.im.core.internal.task_manage.delay_task.param;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvInfoTaskParam {
    public static final Companion LJ = new Companion();
    public final int LIZ;
    public final MessageBody LIZIZ;
    public final IRequestListener<Conversation> LIZJ;
    public final boolean LIZLLL;

    public static final class Companion {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetConvInfoTaskParam)) {
            return false;
        }
        GetConvInfoTaskParam getConvInfoTaskParam = (GetConvInfoTaskParam) obj;
        return this.LIZ == getConvInfoTaskParam.LIZ && Intrinsics.areEqual(this.LIZIZ, getConvInfoTaskParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, getConvInfoTaskParam.LIZJ) && this.LIZLLL == getConvInfoTaskParam.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        IRequestListener<Conversation> iRequestListener = this.LIZJ;
        return ((iHashCode + (iRequestListener == null ? 0 : iRequestListener.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConvInfoTaskParam(inbox=");
        sb.append(this.LIZ);
        sb.append(", body=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(", fromInit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Builder {
        public int LIZ;
        public MessageBody LIZIZ;
        public IRequestListener<Conversation> LIZJ;
        public boolean LIZLLL;

        public final GetConvInfoTaskParam LIZ() {
            if (this.LIZIZ != null) {
                int i = this.LIZ;
                MessageBody messageBody = this.LIZIZ;
                Intrinsics.checkNotNull(messageBody);
                return new GetConvInfoTaskParam(i, messageBody, this.LIZJ, this.LIZLLL);
            }
            "MessageBody cannot be null".toString();
            throw new IllegalArgumentException("MessageBody cannot be null");
        }
    }

    public GetConvInfoTaskParam(int i, MessageBody body, IRequestListener<Conversation> iRequestListener, boolean z) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = i;
        this.LIZIZ = body;
        this.LIZJ = iRequestListener;
        this.LIZLLL = z;
    }
}
