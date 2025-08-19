package com.bytedance.kmp.shopping.live.api.pop_card.model;

import X.C367840ENn;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ECUrlModel {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null};
    public final String LIZ;
    public final List<String> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final String LJI;

    public static final class Companion {
        public final KSerializer<ECUrlModel> serializer() {
            return C367840ENn.LIZ;
        }
    }

    public ECUrlModel() {
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        String str2 = this.LJ;
        int iHashCode2 = 0;
        if (str2 != null && str2.length() != 0) {
            str = this.LJ;
        } else {
            str = this.LIZ;
        }
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<String> list = this.LIZIZ;
        if (list != null) {
            iHashCode2 = list.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECUrlModel)) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!Intrinsics.areEqual(str, ((ECUrlModel) obj).LIZ)) {
                return false;
            }
        } else if (((ECUrlModel) obj).LIZ != null) {
            return false;
        }
        String str2 = this.LJ;
        if (str2 != null) {
            if (!Intrinsics.areEqual(str2, ((ECUrlModel) obj).LJ)) {
                return false;
            }
        } else if (((ECUrlModel) obj).LJ != null) {
            return false;
        }
        List<String> list = this.LIZIZ;
        List<String> list2 = ((ECUrlModel) obj).LIZIZ;
        if (list != null) {
            return Intrinsics.areEqual(list, list2);
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }

    public ECUrlModel(int i, String str, List list, int i2, int i3, String str2, long j, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367840ENn.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = 0;
        } else {
            this.LIZJ = i2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
    }
}
