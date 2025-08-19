package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFansValueTagInterval;
import java.util.List;

/* loaded from: classes54.dex */
public final class GroupMemberFansValueTagModel extends BaseMemberTagModel {

    @SerializedName("labels")
    public List<GroupMemberLabelStruct> fansTagsList;

    public final List<GroupMemberLabelStruct> getFansTagsList() {
        return this.fansTagsList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        List<GroupMemberLabelStruct> list = this.fansTagsList;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean fansValueInfoValid() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long updateTime = getUpdateTime();
        if (updateTime != null) {
            jLongValue = updateTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis - jLongValue <= ((Number) ImFansValueTagInterval.LIZ.getValue()).longValue()) {
            return true;
        }
        return false;
    }

    public final void setFansTagsList(List<GroupMemberLabelStruct> list) {
        this.fansTagsList = list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public boolean equals(Object obj) {
        int size;
        int size2;
        GroupMemberLabelStruct groupMemberLabelStruct;
        GroupMemberLabelStruct groupMemberLabelStruct2;
        if (!(obj instanceof GroupMemberFansValueTagModel) || !super.equals(obj)) {
            return false;
        }
        List<GroupMemberLabelStruct> list = this.fansTagsList;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        GroupMemberFansValueTagModel groupMemberFansValueTagModel = (GroupMemberFansValueTagModel) obj;
        List<GroupMemberLabelStruct> list2 = groupMemberFansValueTagModel.fansTagsList;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size == size2) {
            for (int i = 0; i < size; i++) {
                List<GroupMemberLabelStruct> list3 = this.fansTagsList;
                if (list3 != null && (groupMemberLabelStruct = list3.get(i)) != null) {
                    List<GroupMemberLabelStruct> list4 = groupMemberFansValueTagModel.fansTagsList;
                    if (list4 != null) {
                        groupMemberLabelStruct2 = list4.get(i);
                    } else {
                        groupMemberLabelStruct2 = null;
                    }
                    if (!groupMemberLabelStruct.equals(groupMemberLabelStruct2)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
