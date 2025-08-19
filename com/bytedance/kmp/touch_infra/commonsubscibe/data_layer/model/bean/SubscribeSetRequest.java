package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9Q;
import X.C0F9R;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubscribeSetRequest {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(C0F9Q.LIZ)};
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final List<SubcategorySubscribeInfo> LIZLLL;

    public SubscribeSetRequest() {
        this((Integer) null, (Integer) null, (String) null, (List) null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeSetRequest)) {
            return false;
        }
        SubscribeSetRequest subscribeSetRequest = (SubscribeSetRequest) obj;
        return Intrinsics.areEqual(this.LIZ, subscribeSetRequest.LIZ) && Intrinsics.areEqual(this.LIZIZ, subscribeSetRequest.LIZIZ) && Intrinsics.areEqual(this.LIZJ, subscribeSetRequest.LIZJ) && Intrinsics.areEqual(this.LIZLLL, subscribeSetRequest.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<SubcategorySubscribeInfo> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeSetRequest(serviceAccountId=");
        sb.append(this.LIZ);
        sb.append(", serviceAccountSubStatus=");
        sb.append(this.LIZIZ);
        sb.append(", disturbStatus=");
        sb.append(this.LIZJ);
        sb.append(", subcategorySubscribeInfos=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubscribeSetRequest> serializer() {
            return C0F9R.LIZ;
        }
    }

    public SubscribeSetRequest(Integer num, Integer num2, String str, List list, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        list = (i & 8) != 0 ? null : list;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = list;
    }

    public SubscribeSetRequest(int i, Integer num, Integer num2, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9R.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
