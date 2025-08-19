package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import X.C1730320v1H;
import X.C1748690vUu;
import X.C375730EhU;
import X.C398860Fdh;
import X.C398870Fdi;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberActiveTagModel extends BaseMemberTagModel {
    public static final C398870Fdi Companion = new Object() { // from class: X.0Fdi
    };
    public static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @SerializedName("active_days")
    public Integer activeDays;

    @SerializedName("inactive_time")
    public Long inactiveTime;

    public final Integer getActiveDays() {
        return this.activeDays;
    }

    public final Long getInactiveTime() {
        return this.inactiveTime;
    }

    public final boolean activeInfoValid() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long updateTime = getUpdateTime();
        if (updateTime != null) {
            jLongValue = updateTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis - jLongValue <= 86400000) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public int hashCode() {
        int iHashCode;
        Long l = this.inactiveTime;
        int iIntValue = 0;
        if (l != null) {
            iHashCode = l.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Integer num = this.activeDays;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i + iIntValue;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMemberActiveTagModel(inactiveTime=");
        sb.append(this.inactiveTime);
        sb.append(", activeDays=");
        sb.append(this.activeDays);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setActiveDays(Integer num) {
        this.activeDays = num;
    }

    public final void setInactiveTime(Long l) {
        this.inactiveTime = l;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public boolean equals(Object obj) {
        if (!(obj instanceof GroupMemberActiveTagModel) || !super.equals(obj)) {
            return false;
        }
        GroupMemberActiveTagModel groupMemberActiveTagModel = (GroupMemberActiveTagModel) obj;
        if (!Intrinsics.areEqual(this.inactiveTime, groupMemberActiveTagModel.inactiveTime) || !Intrinsics.areEqual(this.activeDays, groupMemberActiveTagModel.activeDays)) {
            return false;
        }
        return true;
    }

    public final String getActiveTag(boolean z) {
        int iIntValue;
        int iIntValue2;
        List<C398860Fdh> listLIZ;
        List<C398860Fdh> listLIZ2 = null;
        if (z) {
            C375730EhU c375730EhULIZ = C1730320v1H.LIZ();
            if (c375730EhULIZ != null && (listLIZ = c375730EhULIZ.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    C398860Fdh c398860Fdh = (C398860Fdh) it.next();
                    if (Intrinsics.areEqual(c398860Fdh.LIZJ(), getTagId())) {
                        String strLIZIZ = c398860Fdh.LIZIZ();
                        if (strLIZIZ != null) {
                            return strLIZIZ;
                        }
                    }
                }
            }
            return "";
        }
        Integer num = this.activeDays;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C375730EhU c375730EhULIZ2 = C1730320v1H.LIZ();
        if (c375730EhULIZ2 != null) {
            listLIZ2 = c375730EhULIZ2.LIZ();
        }
        if (C1748690vUu.LIZIZ(listLIZ2)) {
            Intrinsics.checkNotNull(listLIZ2);
            for (C398860Fdh c398860Fdh2 : listLIZ2) {
                Integer numLIZ = c398860Fdh2.LIZ();
                if (numLIZ != null) {
                    iIntValue2 = numLIZ.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue < iIntValue2) {
                    String strLIZIZ2 = c398860Fdh2.LIZIZ();
                    if (strLIZIZ2 == null) {
                        return "";
                    }
                    return strLIZIZ2;
                }
            }
            String strLIZIZ3 = ((C398860Fdh) CollectionsKt___CollectionsKt.last((List) listLIZ2)).LIZIZ();
            if (strLIZIZ3 != null) {
                return strLIZIZ3;
            }
        }
        return "";
    }
}
