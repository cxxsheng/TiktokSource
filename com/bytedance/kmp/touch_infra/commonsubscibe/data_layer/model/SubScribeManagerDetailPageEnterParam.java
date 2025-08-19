package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model;

import X.C1F8P;
import X.C389530F8y;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubScribeManagerDetailPageEnterParam {
    public static final Companion Companion = new Companion();
    public final ServiceAccount LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final int LJI;

    public SubScribeManagerDetailPageEnterParam() {
        this(null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubScribeManagerDetailPageEnterParam)) {
            return false;
        }
        SubScribeManagerDetailPageEnterParam subScribeManagerDetailPageEnterParam = (SubScribeManagerDetailPageEnterParam) obj;
        return Intrinsics.areEqual(this.LIZ, subScribeManagerDetailPageEnterParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, subScribeManagerDetailPageEnterParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, subScribeManagerDetailPageEnterParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, subScribeManagerDetailPageEnterParam.LIZLLL) && this.LJ == subScribeManagerDetailPageEnterParam.LJ && this.LJFF == subScribeManagerDetailPageEnterParam.LJFF && this.LJI == subScribeManagerDetailPageEnterParam.LJI;
    }

    public final int hashCode() {
        ServiceAccount serviceAccount = this.LIZ;
        int iHashCode = (serviceAccount == null ? 0 : serviceAccount.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LJ;
        return ((((iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubScribeManagerDetailPageEnterParam(serviceAccount=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", serviceAccountId=");
        sb.append(this.LIZJ);
        sb.append(", serviceAccountName=");
        sb.append(this.LIZLLL);
        sb.append(", triggerTime=");
        sb.append(this.LJ);
        sb.append(", avoidTopHeightVp=");
        sb.append(this.LJFF);
        sb.append(", avoidBottomHeightVp=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final KSerializer<SubScribeManagerDetailPageEnterParam> serializer() {
            return C389530F8y.LIZ;
        }
    }

    public SubScribeManagerDetailPageEnterParam(ServiceAccount serviceAccount, String str, String str2, String str3, int i) {
        long jLIZIZ;
        serviceAccount = (i & 1) != 0 ? null : serviceAccount;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        if ((i & 16) != 0) {
            jLIZIZ = C1F8P.LIZ().LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        this.LIZ = serviceAccount;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = jLIZIZ;
        this.LJFF = 0;
        this.LJI = 0;
    }

    public SubScribeManagerDetailPageEnterParam(int i, ServiceAccount serviceAccount, String str, String str2, String str3, long j, int i2, int i3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C389530F8y.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = serviceAccount;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = C1F8P.LIZ().LIZIZ();
        } else {
            this.LJ = j;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0;
        } else {
            this.LJFF = i2;
        }
        if ((i & 64) == 0) {
            this.LJI = 0;
        } else {
            this.LJI = i3;
        }
    }
}
