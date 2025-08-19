package com.bytedance.helios.sdk.detector;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ActionParam {
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(21));
    public final transient Object LIZ;
    public final transient Object LIZIZ;
    public final transient Object[] LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionParam)) {
            return false;
        }
        ActionParam actionParam = (ActionParam) obj;
        return Intrinsics.areEqual(this.LIZ, actionParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, actionParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, actionParam.LIZJ) && this.LIZLLL == actionParam.LIZLLL && this.LJ == actionParam.LJ && this.LJFF == actionParam.LJFF && Intrinsics.areEqual(this.LJI, actionParam.LJI) && Intrinsics.areEqual(this.LJII, actionParam.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, actionParam.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, actionParam.LJIIIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        boolean z = this.LJFF;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        String str = this.LJI;
        int iHashCode4 = (i3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.LJIIIZ;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionParam{, id=");
        sb.append(this.LIZLLL);
        sb.append(", calledTime=");
        sb.append(this.LJ);
        sb.append(", reflection=");
        sb.append(this.LJFF);
        sb.append(", returnType=");
        String str = this.LJI;
        if (str == null) {
            str = "";
        }
        sb.append((Object) str);
        sb.append(", eventUuid=");
        sb.append(this.LJII);
        sb.append(", className=");
        sb.append(this.LJIIIIZZ);
        sb.append(", memberName=");
        sb.append(this.LJIIIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0257, code lost:
    
        if (r9 == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0259, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01c9, code lost:
    
        if (r12.length != 0) goto L104;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.helios.api.consumer.PrivacyEventLegacy LIZ() {
        /*
            Method dump skipped, instructions count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.helios.sdk.detector.ActionParam.LIZ():com.bytedance.helios.api.consumer.PrivacyEventLegacy");
    }

    public /* synthetic */ ActionParam(Object obj, Object obj2, Object[] objArr, int i, long j, boolean z, String str, String str2, String str3) {
        this(obj, obj2, objArr, i, j, z, str, null, str2, str3);
    }

    public ActionParam(Object obj, Object obj2, Object[] objArr, int i, long j, boolean z, String str, String str2, String str3, String str4) {
        this.LIZ = obj;
        this.LIZIZ = obj2;
        this.LIZJ = objArr;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
    }
}
