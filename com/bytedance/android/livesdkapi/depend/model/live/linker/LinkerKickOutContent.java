package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkerKickOutContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerKickOutContent extends FlexModelBase<ILinkerKickOutContent> implements ILinkerKickOutContent {

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("from_open_id")
    public String fromUserOpenId;

    @SerializedName("kick_out_source")
    public int kickOutSource;

    @SerializedName("link_duration")
    public int link_duration;

    @SerializedName("paid_count")
    public int paid_count;

    @SerializedName("switch_to_silence")
    public Boolean switchToSilence;

    public enum KickOutSource {
        Unknown,
        FromOrganizer,
        General,
        RTCLeave,
        RTCUnLink
    }

    public enum LinkmicActionSource {
        ActionSourceUndefined,
        ActionSourceOrigin,
        ActionSourceGamePannel,
        ActionSourceRoomBattleUnselected,
        ActionSourceSmallWindowToPKKicked
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent
    public int getKickOutSource() {
        return this.kickOutSource;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent
    public int getLink_duration() {
        return this.link_duration;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent
    public int getPaid_count() {
        return this.paid_count;
    }

    public LinkerKickOutContent() {
        super(ILinkerKickOutContent.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent
    public String getFromUserIdString() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUserId), this.fromUserOpenId);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkerKickOutContent{fromUserId=");
        sb.append(this.fromUserId);
        sb.append(", paid_count=");
        sb.append(this.paid_count);
        sb.append(", link_duration=");
        sb.append(this.link_duration);
        sb.append(", kickOutSource=");
        sb.append(this.kickOutSource);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
