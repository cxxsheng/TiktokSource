package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes54.dex */
public final class GroupMemberLiveSubscriptionModel extends BaseMemberTagModel {

    @SerializedName("labels")
    public List<GroupMemberLabelStruct> labels;

    public final List<GroupMemberLabelStruct> getLabels() {
        return this.labels;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        List<GroupMemberLabelStruct> list = this.labels;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final void setLabels(List<GroupMemberLabelStruct> list) {
        this.labels = list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.BaseMemberTagModel
    public boolean equals(Object obj) {
        int size;
        int size2;
        GroupMemberLabelStruct groupMemberLabelStruct;
        GroupMemberLabelStruct groupMemberLabelStruct2;
        if (!(obj instanceof GroupMemberLiveSubscriptionModel) || !super.equals(obj)) {
            return false;
        }
        List<GroupMemberLabelStruct> list = this.labels;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        GroupMemberLiveSubscriptionModel groupMemberLiveSubscriptionModel = (GroupMemberLiveSubscriptionModel) obj;
        List<GroupMemberLabelStruct> list2 = groupMemberLiveSubscriptionModel.labels;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size == size2) {
            for (int i = 0; i < size; i++) {
                List<GroupMemberLabelStruct> list3 = this.labels;
                if (list3 != null && (groupMemberLabelStruct = list3.get(i)) != null) {
                    List<GroupMemberLabelStruct> list4 = groupMemberLiveSubscriptionModel.labels;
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
