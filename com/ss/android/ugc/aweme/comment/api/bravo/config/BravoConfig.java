package com.ss.android.ugc.aweme.comment.api.bravo.config;

import X.InterfaceC1052840dOZ;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoConfig<T> {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final User LIZLLL;
    public final T LJ;
    public final InterfaceC1052840dOZ LJFF;
    public final Map<String, String> LJI;

    public BravoConfig() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BravoConfig)) {
            return false;
        }
        BravoConfig bravoConfig = (BravoConfig) obj;
        return Intrinsics.areEqual(this.LIZ, bravoConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, bravoConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, bravoConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bravoConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, bravoConfig.LJ) && Intrinsics.areEqual(this.LJFF, bravoConfig.LJFF) && Intrinsics.areEqual(this.LJI, bravoConfig.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        User user = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        T t2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (t2 == null ? 0 : t2.hashCode())) * 31;
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.LJFF;
        int iHashCode5 = (iHashCode4 + (interfaceC1052840dOZ == null ? 0 : interfaceC1052840dOZ.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BravoConfig(serviceID=");
        sb.append(this.LIZ);
        sb.append(", groupID=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", groupAuthor=");
        sb.append(this.LIZLLL);
        sb.append(", bravoGroupData=");
        sb.append(this.LJ);
        sb.append(", hostPlayerDelegate=");
        sb.append(this.LJFF);
        sb.append(", extraParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public BravoConfig(String serviceID, String groupID, String str, User user, Object obj, InterfaceC1052840dOZ interfaceC1052840dOZ, Map map, int i) {
        user = (i & 8) != 0 ? null : user;
        obj = (i & 16) != 0 ? (T) null : obj;
        interfaceC1052840dOZ = (i & 32) != 0 ? null : interfaceC1052840dOZ;
        map = (i & 64) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(serviceID, "serviceID");
        Intrinsics.checkNotNullParameter(groupID, "groupID");
        this.LIZ = serviceID;
        this.LIZIZ = groupID;
        this.LIZJ = str;
        this.LIZLLL = user;
        this.LJ = (T) obj;
        this.LJFF = interfaceC1052840dOZ;
        this.LJI = map;
    }
}
