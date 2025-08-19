package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQH;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubscribePopResponse extends BaseResponse {
    public static final Companion Companion = new Companion();
    public final SubscribePop LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribePopResponse) && Intrinsics.areEqual(this.LIZLLL, ((SubscribePopResponse) obj).LIZLLL);
    }

    public final int hashCode() {
        SubscribePop subscribePop = this.LIZLLL;
        if (subscribePop == null) {
            return 0;
        }
        return subscribePop.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribePopResponse(commonSubscribePops=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubscribePopResponse> serializer() {
            return C0EQH.LIZ;
        }
    }

    public SubscribePopResponse() {
        this.LIZLLL = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribePopResponse(int i, int i2, String str, ServerTimeExtra serverTimeExtra, SubscribePop subscribePop) {
        super(i, i2, str, serverTimeExtra);
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQH.LIZIZ);
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = subscribePop;
        }
    }
}
