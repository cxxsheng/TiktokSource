package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubscribeManageDetailResponse extends BaseResponse {
    public static final Companion Companion = new Companion();
    public final ServiceAccount LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SubscribeManageDetailResponse) && Intrinsics.areEqual(this.LIZLLL, ((SubscribeManageDetailResponse) obj).LIZLLL);
    }

    public final int hashCode() {
        ServiceAccount serviceAccount = this.LIZLLL;
        if (serviceAccount == null) {
            return 0;
        }
        return serviceAccount.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeManageDetailResponse(serviceAccount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubscribeManageDetailResponse> serializer() {
            return C0EQF.LIZ;
        }
    }

    public SubscribeManageDetailResponse() {
        this.LIZLLL = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeManageDetailResponse(int i, int i2, String str, ServerTimeExtra serverTimeExtra, ServiceAccount serviceAccount) {
        super(i, i2, str, serverTimeExtra);
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQF.LIZIZ);
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = serviceAccount;
        }
    }
}
