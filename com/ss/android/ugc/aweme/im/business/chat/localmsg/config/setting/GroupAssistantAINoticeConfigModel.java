package com.ss.android.ugc.aweme.im.business.chat.localmsg.config.setting;

import X.C817760Vvn;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class GroupAssistantAINoticeConfigModel implements Serializable {

    @SerializedName("public_group_send")
    public GroupAssistantAINoticeData publicSend;

    @SerializedName("public_group_unread")
    public GroupAssistantAINoticeData publicUnread;

    @SerializedName("social_group_send")
    public GroupAssistantAINoticeData socialSend;

    public final GroupAssistantAINoticeData getPublicSend() {
        return this.publicSend;
    }

    public final GroupAssistantAINoticeData getPublicUnread() {
        return this.publicUnread;
    }

    public final GroupAssistantAINoticeData getSocialSend() {
        return this.socialSend;
    }

    public GroupAssistantAINoticeConfigModel() {
        GroupAssistantAINoticeData groupAssistantAINoticeData = new GroupAssistantAINoticeData();
        groupAssistantAINoticeData.setCount(5);
        groupAssistantAINoticeData.setContent(C817760Vvn.LJFF(R.string.__res_0x7f114090));
        groupAssistantAINoticeData.setHighLight(C817760Vvn.LJFF(R.string.__res_0x7f114075));
        groupAssistantAINoticeData.setSchema("aweme://im/group_ai_assistant_setting?cid=CONVERSATION_ID&enter_from=ENTER_FORM&enter_method=ENTER_METHOD&guideable=1");
        this.publicUnread = groupAssistantAINoticeData;
        GroupAssistantAINoticeData groupAssistantAINoticeData2 = new GroupAssistantAINoticeData();
        groupAssistantAINoticeData2.setCount(1);
        groupAssistantAINoticeData2.setContent(C817760Vvn.LJFF(R.string.__res_0x7f11408f));
        groupAssistantAINoticeData2.setHighLight(C817760Vvn.LJFF(R.string.__res_0x7f114075));
        groupAssistantAINoticeData2.setSchema("aweme://im/group_ai_assistant_setting?cid=CONVERSATION_ID&enter_from=ENTER_FORM&enter_method=ENTER_METHOD&guideable=1");
        this.publicSend = groupAssistantAINoticeData2;
        GroupAssistantAINoticeData groupAssistantAINoticeData3 = new GroupAssistantAINoticeData();
        groupAssistantAINoticeData3.setCount(1);
        groupAssistantAINoticeData3.setContent(C817760Vvn.LJFF(R.string.__res_0x7f114091));
        groupAssistantAINoticeData3.setHighLight(C817760Vvn.LJFF(R.string.__res_0x7f114075));
        groupAssistantAINoticeData3.setSchema("aweme://im/group_ai_assistant_setting?cid=CONVERSATION_ID&enter_from=ENTER_FORM&enter_method=ENTER_METHOD&guideable=1");
        this.socialSend = groupAssistantAINoticeData3;
    }

    public final void setPublicSend(GroupAssistantAINoticeData groupAssistantAINoticeData) {
        this.publicSend = groupAssistantAINoticeData;
    }

    public final void setPublicUnread(GroupAssistantAINoticeData groupAssistantAINoticeData) {
        this.publicUnread = groupAssistantAINoticeData;
    }

    public final void setSocialSend(GroupAssistantAINoticeData groupAssistantAINoticeData) {
        this.socialSend = groupAssistantAINoticeData;
    }
}
