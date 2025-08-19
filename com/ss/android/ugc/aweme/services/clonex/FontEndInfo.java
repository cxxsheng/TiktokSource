package com.ss.android.ugc.aweme.services.clonex;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FontEndInfo {
    public final String buttonName;
    public final String enableMultipleSelection;
    public final String serverFriendsType;
    public final String tittleName;

    public final FontEndInfo copy(String str, String str2, String str3, String str4) {
        return new FontEndInfo(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FontEndInfo)) {
            return false;
        }
        FontEndInfo fontEndInfo = (FontEndInfo) obj;
        return Intrinsics.areEqual(this.tittleName, fontEndInfo.tittleName) && Intrinsics.areEqual(this.buttonName, fontEndInfo.buttonName) && Intrinsics.areEqual(this.enableMultipleSelection, fontEndInfo.enableMultipleSelection) && Intrinsics.areEqual(this.serverFriendsType, fontEndInfo.serverFriendsType);
    }

    public int hashCode() {
        String str = this.tittleName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.buttonName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enableMultipleSelection;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serverFriendsType;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontEndInfo(tittleName=");
        sb.append(this.tittleName);
        sb.append(", buttonName=");
        sb.append(this.buttonName);
        sb.append(", enableMultipleSelection=");
        sb.append(this.enableMultipleSelection);
        sb.append(", serverFriendsType=");
        sb.append(this.serverFriendsType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final String getEnableMultipleSelection() {
        return this.enableMultipleSelection;
    }

    public final String getServerFriendsType() {
        return this.serverFriendsType;
    }

    public final String getTittleName() {
        return this.tittleName;
    }

    public FontEndInfo() {
        this(null, null, null, null);
    }

    public FontEndInfo(String str, String str2, String str3, String str4) {
        this.tittleName = str;
        this.buttonName = str2;
        this.enableMultipleSelection = str3;
        this.serverFriendsType = str4;
    }
}
