package com.ss.android.ugc.aweme.setting.param;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class DiggControlParam implements Serializable {
    public final String descDialogClose;
    public final String descFriends;
    public final String descNone;
    public final Integer subtitleHeadId;
    public final String subtitleHeadString;
    public final String titleFriends;
    public final Integer titleHeadId;
    public final String titleHeadString;
    public final String titleNone;
    public final String titlePublic;

    public final DiggControlParam copy(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new DiggControlParam(num, str, num2, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DiggControlParam)) {
            return false;
        }
        DiggControlParam diggControlParam = (DiggControlParam) obj;
        return Intrinsics.areEqual(this.titleHeadId, diggControlParam.titleHeadId) && Intrinsics.areEqual(this.titleHeadString, diggControlParam.titleHeadString) && Intrinsics.areEqual(this.subtitleHeadId, diggControlParam.subtitleHeadId) && Intrinsics.areEqual(this.subtitleHeadString, diggControlParam.subtitleHeadString) && Intrinsics.areEqual(this.titlePublic, diggControlParam.titlePublic) && Intrinsics.areEqual(this.titleFriends, diggControlParam.titleFriends) && Intrinsics.areEqual(this.descFriends, diggControlParam.descFriends) && Intrinsics.areEqual(this.titleNone, diggControlParam.titleNone) && Intrinsics.areEqual(this.descNone, diggControlParam.descNone) && Intrinsics.areEqual(this.descDialogClose, diggControlParam.descDialogClose);
    }

    public int hashCode() {
        Integer num = this.titleHeadId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.titleHeadString;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.subtitleHeadId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.subtitleHeadString;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.titlePublic;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.titleFriends;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.descFriends;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.titleNone;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.descNone;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.descDialogClose;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggControlParam(titleHeadId=");
        sb.append(this.titleHeadId);
        sb.append(", titleHeadString=");
        sb.append(this.titleHeadString);
        sb.append(", subtitleHeadId=");
        sb.append(this.subtitleHeadId);
        sb.append(", subtitleHeadString=");
        sb.append(this.subtitleHeadString);
        sb.append(", titlePublic=");
        sb.append(this.titlePublic);
        sb.append(", titleFriends=");
        sb.append(this.titleFriends);
        sb.append(", descFriends=");
        sb.append(this.descFriends);
        sb.append(", titleNone=");
        sb.append(this.titleNone);
        sb.append(", descNone=");
        sb.append(this.descNone);
        sb.append(", descDialogClose=");
        sb.append(this.descDialogClose);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDescDialogClose() {
        return this.descDialogClose;
    }

    public final String getDescFriends() {
        return this.descFriends;
    }

    public final String getDescNone() {
        return this.descNone;
    }

    public final Integer getSubtitleHeadId() {
        return this.subtitleHeadId;
    }

    public final String getSubtitleHeadString() {
        return this.subtitleHeadString;
    }

    public final String getTitleFriends() {
        return this.titleFriends;
    }

    public final Integer getTitleHeadId() {
        return this.titleHeadId;
    }

    public final String getTitleHeadString() {
        return this.titleHeadString;
    }

    public final String getTitleNone() {
        return this.titleNone;
    }

    public final String getTitlePublic() {
        return this.titlePublic;
    }

    public DiggControlParam() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public DiggControlParam(Integer num, String str, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.titleHeadId = num;
        this.titleHeadString = str;
        this.subtitleHeadId = num2;
        this.subtitleHeadString = str2;
        this.titlePublic = str3;
        this.titleFriends = str4;
        this.descFriends = str5;
        this.titleNone = str6;
        this.descNone = str7;
        this.descDialogClose = str8;
    }
}
