package com.ss.android.ugc.aweme.miniluna.viprefactor.db;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FreeVipCalendarDate {

    @SerializedName("date")
    public final String appliedDates;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("status")
    public final Integer status;

    public final FreeVipCalendarDate copy(String str, Integer num, String str2) {
        return new FreeVipCalendarDate(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreeVipCalendarDate)) {
            return false;
        }
        FreeVipCalendarDate freeVipCalendarDate = (FreeVipCalendarDate) obj;
        return Intrinsics.areEqual(this.appliedDates, freeVipCalendarDate.appliedDates) && Intrinsics.areEqual(this.status, freeVipCalendarDate.status) && Intrinsics.areEqual(this.content, freeVipCalendarDate.content);
    }

    public int hashCode() {
        String str = this.appliedDates;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.content;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FreeVipCalendarDate(appliedDates=");
        sb.append(this.appliedDates);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppliedDates() {
        return this.appliedDates;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public FreeVipCalendarDate() {
        this(null, null, null);
    }

    public FreeVipCalendarDate(String str, Integer num, String str2) {
        this.appliedDates = str;
        this.status = num;
        this.content = str2;
    }
}
