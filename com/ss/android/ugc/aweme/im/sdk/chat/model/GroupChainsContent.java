package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C581720Mkx;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChainsContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("chains_additional_info")
    public String chainsAdditionInfo;

    @SerializedName("chains_description")
    public String chainsDescription;

    @SerializedName("chains_entry_list")
    public List<GroupChainsItem> chainsEntryList;

    @SerializedName("chains_example")
    public String chainsExample;

    @SerializedName("chains_id")
    public String chainsId;

    @SerializedName("entry_action")
    public EntryAction entryAction;

    @SerializedName("is_start_chains")
    public int isStartChains;

    @SerializedName("push_detail")
    public String refHintText;

    @SerializedName("source")
    public int source;

    @SerializedName("source_conversation_id")
    public String sourceConvID;

    @SerializedName("start_chains_sec_user_id")
    public String startChainsSecUid;

    @SerializedName("start_chains_user_id")
    public String startChainsUid;

    public final GroupChainsContent copy(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, List<GroupChainsItem> list, EntryAction entryAction, String str8) {
        return new GroupChainsContent(i, str, str2, str3, str4, str5, i2, str6, str7, list, entryAction, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupChainsContent)) {
            return false;
        }
        GroupChainsContent groupChainsContent = (GroupChainsContent) obj;
        return this.isStartChains == groupChainsContent.isStartChains && Intrinsics.areEqual(this.startChainsUid, groupChainsContent.startChainsUid) && Intrinsics.areEqual(this.startChainsSecUid, groupChainsContent.startChainsSecUid) && Intrinsics.areEqual(this.chainsId, groupChainsContent.chainsId) && Intrinsics.areEqual(this.chainsDescription, groupChainsContent.chainsDescription) && Intrinsics.areEqual(this.chainsExample, groupChainsContent.chainsExample) && this.source == groupChainsContent.source && Intrinsics.areEqual(this.sourceConvID, groupChainsContent.sourceConvID) && Intrinsics.areEqual(this.chainsAdditionInfo, groupChainsContent.chainsAdditionInfo) && Intrinsics.areEqual(this.chainsEntryList, groupChainsContent.chainsEntryList) && Intrinsics.areEqual(this.entryAction, groupChainsContent.entryAction) && Intrinsics.areEqual(this.refHintText, groupChainsContent.refHintText);
    }

    public int hashCode() {
        int i = this.isStartChains * 31;
        String str = this.startChainsUid;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.startChainsSecUid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chainsId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.chainsDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.chainsExample;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.source) * 31;
        String str6 = this.sourceConvID;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.chainsAdditionInfo;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<GroupChainsItem> list = this.chainsEntryList;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        EntryAction entryAction = this.entryAction;
        int iHashCode9 = (iHashCode8 + (entryAction == null ? 0 : entryAction.hashCode())) * 31;
        String str8 = this.refHintText;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        return "GroupChainsContent(isStartChains=" + this.isStartChains + ", startChainsUid=" + this.startChainsUid + ", startChainsSecUid=" + this.startChainsSecUid + ", chainsId=" + this.chainsId + ", chainsDescription=" + this.chainsDescription + ", chainsExample=" + this.chainsExample + ", source=" + this.source + ", sourceConvID=" + this.sourceConvID + ", chainsAdditionInfo=" + this.chainsAdditionInfo + ", chainsEntryList=" + this.chainsEntryList + ", entryAction=" + this.entryAction + ", refHintText=" + this.refHintText + ')';
    }

    public final String getChainsAdditionInfo() {
        return this.chainsAdditionInfo;
    }

    public final String getChainsDescription() {
        return this.chainsDescription;
    }

    public final List<GroupChainsItem> getChainsEntryList() {
        return this.chainsEntryList;
    }

    public final String getChainsExample() {
        return this.chainsExample;
    }

    public final String getChainsId() {
        return this.chainsId;
    }

    public final EntryAction getEntryAction() {
        return this.entryAction;
    }

    public final String getRefHintText() {
        return this.refHintText;
    }

    public final int getSource() {
        return this.source;
    }

    public final String getSourceConvID() {
        return this.sourceConvID;
    }

    public final String getStartChainsSecUid() {
        return this.startChainsSecUid;
    }

    public final String getStartChainsUid() {
        return this.startChainsUid;
    }

    public final int isStartChains() {
        return this.isStartChains;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("group_chains");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return C581720Mkx.LJFF(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        this.msgHint = this.refHintText;
    }

    public GroupChainsContent() {
        this(0, null, null, null, null, null, 0, null, null, null, null, null);
    }

    public final void setChainsAdditionInfo(String str) {
        this.chainsAdditionInfo = str;
    }

    public final void setChainsDescription(String str) {
        this.chainsDescription = str;
    }

    public final void setChainsEntryList(List<GroupChainsItem> list) {
        this.chainsEntryList = list;
    }

    public final void setChainsExample(String str) {
        this.chainsExample = str;
    }

    public final void setChainsId(String str) {
        this.chainsId = str;
    }

    public final void setEntryAction(EntryAction entryAction) {
        this.entryAction = entryAction;
    }

    public final void setRefHintText(String str) {
        this.refHintText = str;
    }

    public final void setSource(int i) {
        this.source = i;
    }

    public final void setSourceConvID(String str) {
        this.sourceConvID = str;
    }

    public final void setStartChains(int i) {
        this.isStartChains = i;
    }

    public final void setStartChainsSecUid(String str) {
        this.startChainsSecUid = str;
    }

    public final void setStartChainsUid(String str) {
        this.startChainsUid = str;
    }

    public static final class Companion {
        public final GroupChainsContent genForwardContent(GroupChainsContent srcContent, Message message) {
            Intrinsics.checkNotNullParameter(srcContent, "srcContent");
            Intrinsics.checkNotNullParameter(message, "message");
            GroupChainsContent groupChainsContentCopy = srcContent.copy(srcContent.isStartChains, srcContent.startChainsUid, srcContent.startChainsSecUid, srcContent.chainsId, srcContent.chainsDescription, srcContent.chainsExample, srcContent.source, srcContent.sourceConvID, srcContent.chainsAdditionInfo, srcContent.chainsEntryList, srcContent.entryAction, srcContent.refHintText);
            groupChainsContentCopy.setType(srcContent.type);
            if (groupChainsContentCopy.getSource() == 0) {
                groupChainsContentCopy.setSourceConvID(message.getConversationId());
            }
            groupChainsContentCopy.setSource(1);
            return groupChainsContentCopy;
        }
    }

    public GroupChainsContent(int i, String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, List<GroupChainsItem> list, EntryAction entryAction, String str8) {
        this.isStartChains = i;
        this.startChainsUid = str;
        this.startChainsSecUid = str2;
        this.chainsId = str3;
        this.chainsDescription = str4;
        this.chainsExample = str5;
        this.source = i2;
        this.sourceConvID = str6;
        this.chainsAdditionInfo = str7;
        this.chainsEntryList = list;
        this.entryAction = entryAction;
        this.refHintText = str8;
    }
}
