package com.ss.android.ugc.aweme.app;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class Condition implements Serializable {

    @SerializedName("firstLaunchComponentName")
    public final String firstLaunchComponentName;

    @SerializedName("is_cold_boot")
    public final Boolean isColdBoot;

    @SerializedName("launch_mode")
    public final String launchMode;

    @SerializedName("referrer")
    public final String refer;

    public final Condition copy(String str, String str2, Boolean bool, String str3) {
        return new Condition(str, str2, bool, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Condition)) {
            return false;
        }
        Condition condition = (Condition) obj;
        return Intrinsics.areEqual(this.launchMode, condition.launchMode) && Intrinsics.areEqual(this.refer, condition.refer) && Intrinsics.areEqual(this.isColdBoot, condition.isColdBoot) && Intrinsics.areEqual(this.firstLaunchComponentName, condition.firstLaunchComponentName);
    }

    public int hashCode() {
        String str = this.launchMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.refer;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isColdBoot;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.firstLaunchComponentName;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Condition(launchMode=");
        sb.append(this.launchMode);
        sb.append(", refer=");
        sb.append(this.refer);
        sb.append(", isColdBoot=");
        sb.append(this.isColdBoot);
        sb.append(", firstLaunchComponentName=");
        sb.append(this.firstLaunchComponentName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFirstLaunchComponentName() {
        return this.firstLaunchComponentName;
    }

    public final String getLaunchMode() {
        return this.launchMode;
    }

    public final String getRefer() {
        return this.refer;
    }

    public final Boolean isColdBoot() {
        return this.isColdBoot;
    }

    public Condition() {
        this(null, null, null, null);
    }

    public Condition(String str, String str2, Boolean bool, String str3) {
        this.launchMode = str;
        this.refer = str2;
        this.isColdBoot = bool;
        this.firstLaunchComponentName = str3;
    }
}
