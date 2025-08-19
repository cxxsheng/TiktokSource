package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SchemaSafeCheck {
    public final Boolean enabled;
    public final List<String> passShootWays;
    public final String title;
    public final List<UnsafeParamsData> unsafeParams;

    public final SchemaSafeCheck copy(Boolean bool, String str, List<UnsafeParamsData> list, List<String> list2) {
        return new SchemaSafeCheck(bool, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemaSafeCheck)) {
            return false;
        }
        SchemaSafeCheck schemaSafeCheck = (SchemaSafeCheck) obj;
        return Intrinsics.areEqual(this.enabled, schemaSafeCheck.enabled) && Intrinsics.areEqual(this.title, schemaSafeCheck.title) && Intrinsics.areEqual(this.unsafeParams, schemaSafeCheck.unsafeParams) && Intrinsics.areEqual(this.passShootWays, schemaSafeCheck.passShootWays);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<UnsafeParamsData> list = this.unsafeParams;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.passShootWays;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaSafeCheck(enabled=");
        sb.append(this.enabled);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", unsafeParams=");
        sb.append(this.unsafeParams);
        sb.append(", passShootWays=");
        sb.append(this.passShootWays);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final List<String> getPassShootWays() {
        return this.passShootWays;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<UnsafeParamsData> getUnsafeParams() {
        return this.unsafeParams;
    }

    public SchemaSafeCheck(Boolean bool, String str, List<UnsafeParamsData> list, List<String> list2) {
        this.enabled = bool;
        this.title = str;
        this.unsafeParams = list;
        this.passShootWays = list2;
    }
}
