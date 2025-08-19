package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9Q;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubcategorySubscribeInfo {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubcategorySubscribeInfo)) {
            return false;
        }
        SubcategorySubscribeInfo subcategorySubscribeInfo = (SubcategorySubscribeInfo) obj;
        return Intrinsics.areEqual(this.LIZ, subcategorySubscribeInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, subcategorySubscribeInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, subcategorySubscribeInfo.LIZJ) && this.LIZLLL == subcategorySubscribeInfo.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubcategorySubscribeInfo(subcategoryId=");
        sb.append(this.LIZ);
        sb.append(", subcategoryName=");
        sb.append(this.LIZIZ);
        sb.append(", subChannel=");
        sb.append(this.LIZJ);
        sb.append(", subStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubcategorySubscribeInfo> serializer() {
            return C0F9Q.LIZ;
        }
    }

    public SubcategorySubscribeInfo() {
        this(null, null, null, 0);
    }

    public SubcategorySubscribeInfo(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }

    public SubcategorySubscribeInfo(int i, int i2, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9Q.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
    }
}
