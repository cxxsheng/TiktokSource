package com.ss.android.ugc.aweme.services.bean;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class QuitRecordPageParams {
    public String enterFrom;
    public String exitMethod;
    public String shootEnterFrom;
    public String shootWay;

    public final QuitRecordPageParams copy(String str, String str2, String str3, String str4) {
        return new QuitRecordPageParams(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuitRecordPageParams)) {
            return false;
        }
        QuitRecordPageParams quitRecordPageParams = (QuitRecordPageParams) obj;
        return Intrinsics.areEqual(this.enterFrom, quitRecordPageParams.enterFrom) && Intrinsics.areEqual(this.exitMethod, quitRecordPageParams.exitMethod) && Intrinsics.areEqual(this.shootEnterFrom, quitRecordPageParams.shootEnterFrom) && Intrinsics.areEqual(this.shootWay, quitRecordPageParams.shootWay);
    }

    public int hashCode() {
        String str = this.enterFrom;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.exitMethod;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shootEnterFrom;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shootWay;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuitRecordPageParams(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", exitMethod=");
        sb.append(this.exitMethod);
        sb.append(", shootEnterFrom=");
        sb.append(this.shootEnterFrom);
        sb.append(", shootWay=");
        sb.append(this.shootWay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getExitMethod() {
        return this.exitMethod;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setExitMethod(String str) {
        this.exitMethod = str;
    }

    public final void setShootEnterFrom(String str) {
        this.shootEnterFrom = str;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public QuitRecordPageParams(String str, String str2, String str3, String str4) {
        this.enterFrom = str;
        this.exitMethod = str2;
        this.shootEnterFrom = str3;
        this.shootWay = str4;
    }
}
