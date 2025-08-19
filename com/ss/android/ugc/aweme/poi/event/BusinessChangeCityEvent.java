package com.ss.android.ugc.aweme.poi.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BusinessChangeCityEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BusinessChangeCityEvent)) {
            return false;
        }
        BusinessChangeCityEvent businessChangeCityEvent = (BusinessChangeCityEvent) obj;
        return Intrinsics.areEqual(this.LIZ, businessChangeCityEvent.LIZ) && Intrinsics.areEqual(this.LIZIZ, businessChangeCityEvent.LIZIZ) && Intrinsics.areEqual(this.LIZJ, businessChangeCityEvent.LIZJ) && Intrinsics.areEqual(this.LIZLLL, businessChangeCityEvent.LIZLLL) && Intrinsics.areEqual(this.LJ, businessChangeCityEvent.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusinessChangeCityEvent(selectedName=");
        sb.append(this.LIZ);
        sb.append(", selectedCode=");
        sb.append(this.LIZIZ);
        sb.append(", l3SelectedName=");
        sb.append(this.LIZJ);
        sb.append(", l3SelectedCode=");
        sb.append(this.LIZLLL);
        sb.append(", l3SelectedType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getL3SelectedCode() {
        return this.LIZLLL;
    }

    public final String getL3SelectedName() {
        return this.LIZJ;
    }

    public final String getL3SelectedType() {
        return this.LJ;
    }

    public final String getSelectedCode() {
        return this.LIZIZ;
    }

    public final String getSelectedName() {
        return this.LIZ;
    }

    public BusinessChangeCityEvent(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
