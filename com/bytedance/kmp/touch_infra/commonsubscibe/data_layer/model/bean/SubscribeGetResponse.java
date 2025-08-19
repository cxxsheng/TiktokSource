package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQE;
import X.C0F9B;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubscribeGetResponse extends BaseResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(C0F9B.LIZ)};
    public final List<ServiceAccount> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribeGetResponse) && Intrinsics.areEqual(this.LIZLLL, ((SubscribeGetResponse) obj).LIZLLL);
    }

    public final int hashCode() {
        List<ServiceAccount> list = this.LIZLLL;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeGetResponse(serviceAccountList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubscribeGetResponse> serializer() {
            return C0EQE.LIZ;
        }
    }

    public SubscribeGetResponse() {
        this.LIZLLL = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeGetResponse(int i, int i2, String str, ServerTimeExtra serverTimeExtra, List list) {
        super(i, i2, str, serverTimeExtra);
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQE.LIZIZ);
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
