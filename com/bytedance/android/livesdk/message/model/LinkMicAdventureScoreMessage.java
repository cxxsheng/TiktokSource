package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePairInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicAdventureScoreMessage")
/* loaded from: classes51.dex */
public class LinkMicAdventureScoreMessage extends BaseLiveMessage {

    @SerializedName("pair_list")
    public List<AdventurePairInfo> pairList;

    public LinkMicAdventureScoreMessage() {
        this.type = MessageType.LINK_ADVENTURE_SCORE_MESSAGE;
    }
}
