package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import X.C1730320v1H;
import X.C1730350v1K;
import X.C1865790yXm;
import X.C398930Fdo;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberClubTagModel extends BaseMemberTagModel {

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("level")
    public Integer level;

    @SerializedName("light_up")
    public Integer lightUp;

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Integer getLevel() {
        return this.level;
    }

    public final Integer getLightUp() {
        return this.lightUp;
    }

    public final boolean clubInfoValid() {
        long jLongValue;
        long jLongValue2;
        Long lLIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long updateTime = getUpdateTime();
        if (updateTime != null) {
            jLongValue = updateTime.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis - jLongValue;
        C1730350v1K c1730350v1KLIZIZ = C1730320v1H.LIZIZ();
        if (c1730350v1KLIZIZ != null && (lLIZIZ = c1730350v1KLIZIZ.LIZIZ()) != null) {
            jLongValue2 = lLIZIZ.longValue();
        } else {
            jLongValue2 = 3600000;
        }
        if (j <= jLongValue2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public int hashCode() {
        int iIntValue;
        int iIntValue2;
        int iHashCode = super.hashCode() * 31;
        Integer num = this.level;
        int iHashCode2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = (iHashCode + iIntValue) * 31;
        Integer num2 = this.lightUp;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i2 = (i + iIntValue2) * 31;
        Boolean bool = this.enable;
        if (bool != null) {
            iHashCode2 = bool.hashCode();
        }
        return i2 + iHashCode2;
    }

    public final String getIconUrl() {
        List<C398930Fdo> listLIZ;
        Object next;
        C1730350v1K c1730350v1KLIZIZ = C1730320v1H.LIZIZ();
        if (c1730350v1KLIZIZ == null || (listLIZ = c1730350v1KLIZIZ.LIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C398930Fdo) next).LIZLLL(), this.level)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C398930Fdo c398930Fdo = (C398930Fdo) next;
        if (c398930Fdo == null) {
            return null;
        }
        Integer num = this.lightUp;
        if (num != null && num.intValue() == 1) {
            if (C1865790yXm.LJIILJJIL()) {
                return c398930Fdo.LIZIZ();
            }
            return c398930Fdo.LJ();
        }
        if (C1865790yXm.LJIILJJIL()) {
            return c398930Fdo.LIZ();
        }
        return c398930Fdo.LIZJ();
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setLevel(Integer num) {
        this.level = num;
    }

    public final void setLightUp(Integer num) {
        this.lightUp = num;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public boolean equals(Object obj) {
        if (!(obj instanceof GroupMemberClubTagModel) || !super.equals(obj)) {
            return false;
        }
        GroupMemberClubTagModel groupMemberClubTagModel = (GroupMemberClubTagModel) obj;
        if (!Intrinsics.areEqual(this.level, groupMemberClubTagModel.level) || !Intrinsics.areEqual(this.lightUp, groupMemberClubTagModel.lightUp) || !Intrinsics.areEqual(this.enable, groupMemberClubTagModel.enable)) {
            return false;
        }
        return true;
    }
}
