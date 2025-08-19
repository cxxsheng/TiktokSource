package com.ss.android.ugc.aweme.creation;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UnsafeParamsData {
    public final String button;
    public final String deadline;
    public final String key;
    public final String notice;
    public final String rule;

    public final UnsafeParamsData copy(String str, String str2, String str3, String str4, String str5) {
        return new UnsafeParamsData(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnsafeParamsData)) {
            return false;
        }
        UnsafeParamsData unsafeParamsData = (UnsafeParamsData) obj;
        return Intrinsics.areEqual(this.key, unsafeParamsData.key) && Intrinsics.areEqual(this.rule, unsafeParamsData.rule) && Intrinsics.areEqual(this.notice, unsafeParamsData.notice) && Intrinsics.areEqual(this.button, unsafeParamsData.button) && Intrinsics.areEqual(this.deadline, unsafeParamsData.deadline);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.rule;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.notice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.button;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deadline;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnsafeParamsData(key=");
        sb.append(this.key);
        sb.append(", rule=");
        sb.append(this.rule);
        sb.append(", notice=");
        sb.append(this.notice);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", deadline=");
        sb.append(this.deadline);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButton() {
        return this.button;
    }

    public final String getDeadline() {
        return this.deadline;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getNotice() {
        return this.notice;
    }

    public final String getRule() {
        return this.rule;
    }

    public UnsafeParamsData(String str, String str2, String str3, String str4, String str5) {
        this.key = str;
        this.rule = str2;
        this.notice = str3;
        this.button = str4;
        this.deadline = str5;
    }
}
