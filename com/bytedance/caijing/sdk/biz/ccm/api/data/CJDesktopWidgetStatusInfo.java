package com.bytedance.caijing.sdk.biz.ccm.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CJDesktopWidgetStatusInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final HashMap<String, String> LJ;
    public final String enterFrom;
    public final String eventType;
    public final String guideMidType;
    public final String installName;
    public final String sceneName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CJDesktopWidgetStatusInfo)) {
            return false;
        }
        CJDesktopWidgetStatusInfo cJDesktopWidgetStatusInfo = (CJDesktopWidgetStatusInfo) obj;
        return Intrinsics.areEqual(this.LIZ, cJDesktopWidgetStatusInfo.LIZ) && Intrinsics.areEqual(this.installName, cJDesktopWidgetStatusInfo.installName) && Intrinsics.areEqual(this.eventType, cJDesktopWidgetStatusInfo.eventType) && Intrinsics.areEqual(this.LIZIZ, cJDesktopWidgetStatusInfo.LIZIZ) && this.LIZJ == cJDesktopWidgetStatusInfo.LIZJ && Intrinsics.areEqual(this.LIZLLL, cJDesktopWidgetStatusInfo.LIZLLL) && Intrinsics.areEqual(this.guideMidType, cJDesktopWidgetStatusInfo.guideMidType) && Intrinsics.areEqual(this.sceneName, cJDesktopWidgetStatusInfo.sceneName) && Intrinsics.areEqual(this.enterFrom, cJDesktopWidgetStatusInfo.enterFrom) && Intrinsics.areEqual(this.LJ, cJDesktopWidgetStatusInfo.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.installName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.guideMidType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sceneName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.enterFrom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, String> map = this.LJ;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJDesktopWidgetStatusInfo(installType=");
        sb.append(this.LIZ);
        sb.append(", installName=");
        sb.append(this.installName);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", triggerType=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZJ);
        sb.append(", popType=");
        sb.append(this.LIZLLL);
        sb.append(", guideMidType=");
        sb.append(this.guideMidType);
        sb.append(", sceneName=");
        sb.append(this.sceneName);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", extraParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final String getGuideMidType() {
        return this.guideMidType;
    }

    public final String getInstallName() {
        return this.installName;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final String toStr() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("installType=");
        sb.append(this.LIZ);
        sb.append(", installName=");
        sb.append(this.installName);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", triggerType=");
        sb.append(this.LIZIZ);
        sb.append(", updateTime=");
        sb.append(this.LIZJ);
        sb.append(", popType=");
        sb.append(this.LIZLLL);
        sb.append(", guideMidType=");
        sb.append(this.guideMidType);
        sb.append(", sceneName=");
        sb.append(this.sceneName);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", extraParams=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ CJDesktopWidgetStatusInfo(String str, String str2, String str3, String str4, String str5, String str6, HashMap map) {
        this(str, str2, "", "", 0L, str3, str4, str5, str6, map);
    }

    public CJDesktopWidgetStatusInfo(String installType, String installName, String eventType, String triggerType, long j, String str, String str2, String str3, String str4, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = installType;
        this.installName = installName;
        this.eventType = eventType;
        this.LIZIZ = triggerType;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.guideMidType = str2;
        this.sceneName = str3;
        this.enterFrom = str4;
        this.LJ = map;
    }
}
