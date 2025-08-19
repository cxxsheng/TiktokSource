package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@ProtoMessage("webcast.im.LinkmicTeamfightFinishContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicTeamFightFinishContent extends FlexModelBase<ILinkMicTeamFightFinishContent> implements ILinkMicTeamFightFinishContent {

    @SerializedName("finish_open_id")
    public String finishOpenId;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public int finishReason;

    @SerializedName("finish_room_id")
    public long finishRoomId;

    @SerializedName("finish_toast")
    public String finishToast;

    @SerializedName("finish_user_id")
    public long finishUserId;

    @SerializedName("guest_finish_toast")
    public String guestFinishToast;
    public transient boolean needToast;

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public int getFinishReason() {
        return this.finishReason;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public long getFinishRoomId() {
        return this.finishRoomId;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public String getFinishToast() {
        return this.finishToast;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public String getGuestFinishToast() {
        return this.guestFinishToast;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public boolean getNeedToast() {
        return this.needToast;
    }

    public LinkMicTeamFightFinishContent() {
        super(ILinkMicTeamFightFinishContent.class);
        this.needToast = true;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public String getFinishUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.finishUserId), this.finishOpenId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FinishContent{finish_user_id='");
        sb.append(getFinishUserIdString());
        sb.append('\'');
        sb.append("toast='");
        sb.append(this.finishToast);
        sb.append('\'');
        sb.append(", guestToast='");
        sb.append(this.guestFinishToast);
        sb.append('\'');
        sb.append(", reason=");
        sb.append(this.finishReason);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public void setFinishReason(int i) {
        this.finishReason = i;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public void setFinishToast(String str) {
        this.finishToast = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent
    public void setNeedToast(boolean z) {
        this.needToast = z;
    }
}
