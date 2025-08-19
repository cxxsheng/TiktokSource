package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0EQG;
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
public final class SubscribeManageResponse extends BaseResponse {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF;
    public final List<ServiceAccount> LIZLLL;
    public final List<ServiceAccount> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeManageResponse)) {
            return false;
        }
        SubscribeManageResponse subscribeManageResponse = (SubscribeManageResponse) obj;
        return Intrinsics.areEqual(this.LIZLLL, subscribeManageResponse.LIZLLL) && Intrinsics.areEqual(this.LJ, subscribeManageResponse.LJ);
    }

    public final int hashCode() {
        List<ServiceAccount> list = this.LIZLLL;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<ServiceAccount> list2 = this.LJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeManageResponse(serviceAccountList=");
        sb.append(this.LIZLLL);
        sb.append(", serviceAccountListThirdParty=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubscribeManageResponse> serializer() {
            return C0EQG.LIZ;
        }
    }

    public SubscribeManageResponse() {
        this.LIZLLL = null;
        this.LJ = null;
    }

    static {
        C0F9B c0f9b = C0F9B.LIZ;
        LJFF = new KSerializer[]{null, null, null, new ArrayListSerializer(c0f9b), new ArrayListSerializer(c0f9b)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeManageResponse(int i, int i2, String str, ServerTimeExtra serverTimeExtra, List list, List list2) {
        super(i, i2, str, serverTimeExtra);
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQG.LIZIZ);
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list2;
        }
    }
}
