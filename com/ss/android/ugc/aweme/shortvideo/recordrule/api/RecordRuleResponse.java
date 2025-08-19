package com.ss.android.ugc.aweme.shortvideo.recordrule.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RecordRuleResponse extends BaseResponse {

    @SerializedName("has_notify_punish")
    public final Boolean a;

    @SerializedName("has_notify_ban")
    public final Boolean b;

    @SerializedName("is_punished")
    public final Boolean c;

    @SerializedName("is_banned")
    public final Boolean d;

    @SerializedName("paperwork_type")
    public final Integer e;

    @SerializedName("punished_msg")
    public final String f;

    @SerializedName("banned_msg")
    public final String g;

    @SerializedName("punish_count")
    public final Integer h;

    @SerializedName("judge_count")
    public final Integer i;

    @SerializedName("last_punish_type")
    public final Integer j;

    @SerializedName("last_punish_code")
    public final Integer k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordRuleResponse)) {
            return false;
        }
        RecordRuleResponse recordRuleResponse = (RecordRuleResponse) obj;
        return Intrinsics.areEqual(this.a, recordRuleResponse.a) && Intrinsics.areEqual(this.b, recordRuleResponse.b) && Intrinsics.areEqual(this.c, recordRuleResponse.c) && Intrinsics.areEqual(this.d, recordRuleResponse.d) && Intrinsics.areEqual(this.e, recordRuleResponse.e) && Intrinsics.areEqual(this.f, recordRuleResponse.f) && Intrinsics.areEqual(this.g, recordRuleResponse.g) && Intrinsics.areEqual(this.h, recordRuleResponse.h) && Intrinsics.areEqual(this.i, recordRuleResponse.i) && Intrinsics.areEqual(this.j, recordRuleResponse.j) && Intrinsics.areEqual(this.k, recordRuleResponse.k);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.d;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.k;
        return iHashCode10 + (num5 != null ? num5.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        return "RecordRuleResponse(hasNotifyPunish=" + this.a + ", hasNotifyBan=" + this.b + ", isPunished=" + this.c + ", isBanned=" + this.d + ", paperworkType=" + this.e + ", punishedMsg=" + this.f + ", bannedMsg=" + this.g + ", punishCount=" + this.h + ", judgeCount=" + this.i + ", lastPunishType=" + this.j + ", lastPunishCode=" + this.k + ')';
    }

    public final String LJJLIIIJLJLI() {
        return this.g;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final Integer LJJLIIJ() {
        return this.k;
    }

    public final Integer LJJLJ() {
        return this.j;
    }

    public final Integer LJJLJLI() {
        return this.e;
    }

    public final String LJJLL() {
        return this.f;
    }

    public final Boolean LJJZ() {
        return this.d;
    }

    public final Boolean LJJZZI() {
        return this.c;
    }

    public RecordRuleResponse() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null, null, null, null, null);
    }

    public RecordRuleResponse(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Integer num, String str, String str2, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.a = bool;
        this.b = bool2;
        this.c = bool3;
        this.d = bool4;
        this.e = num;
        this.f = str;
        this.g = str2;
        this.h = num2;
        this.i = num3;
        this.j = num4;
        this.k = num5;
    }
}
