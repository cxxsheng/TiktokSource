package com.ss.android.ecom.pigeon.base.init;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMChannelModel {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String[] LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMChannelModel(name=");
        sb.append(this.LIZ);
        sb.append(", pigeonBizType=");
        sb.append(this.LIZIZ);
        sb.append(", inboxType=");
        sb.append(this.LIZJ);
        sb.append(", communicationType=");
        sb.append(this.LIZLLL);
        sb.append(", careBizRole=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getInboxType() {
        return this.LIZJ;
    }

    public final String getName() {
        return this.LIZ;
    }

    public final String getPigeonBizType() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String[] strArr = this.LJ;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(IMChannelModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ecom.pigeon.base.init.IMChannelModel");
        IMChannelModel iMChannelModel = (IMChannelModel) obj;
        if (!Intrinsics.areEqual(this.LIZ, iMChannelModel.LIZ) || !Intrinsics.areEqual(this.LIZIZ, iMChannelModel.LIZIZ) || this.LIZJ != iMChannelModel.LIZJ || this.LIZLLL != iMChannelModel.LIZLLL) {
            return false;
        }
        String[] strArr = this.LJ;
        if (strArr != null) {
            String[] strArr2 = iMChannelModel.LJ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (iMChannelModel.LJ != null) {
            return false;
        }
        return true;
    }

    public IMChannelModel(String name, String pigeonBizType, int i, int i2, String[] strArr) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        this.LIZ = name;
        this.LIZIZ = pigeonBizType;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = strArr;
    }
}
