package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.OfficialChannelInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class OfficialChannelInfo extends FlexModelBase<IOfficialChannelInfo> implements IOfficialChannelInfo {

    @SerializedName("backup_room_id")
    public long backupRoomId;

    @SerializedName("host_can_accept_gift")
    public boolean canAcceptGift;

    @SerializedName("channel_intro")
    public String channelIntroduction;

    @SerializedName("channel_name")
    public String channelName;

    @SerializedName("channel_user")
    public User channelUser;

    @SerializedName("delay_enter_time")
    public Map<Long, Long> delayEnterTime;

    @SerializedName("end_timestamp")
    public long endTimeStamp;

    @SerializedName("forbidden_before_end")
    public long forbiddenBeforeEnd;

    @SerializedName("host_permission")
    public boolean hasHostPermission;

    @SerializedName("host_open_ids")
    public List<String> hostOpenIds;

    @SerializedName("host_uids")
    public List<Long> hostUids;

    @SerializedName("living_user")
    public User livingUser;

    @SerializedName("max_enter_time")
    public long maxEnterTime;

    @SerializedName("max_next_time")
    public long maxNextTime;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public long getBackupRoomId() {
        return this.backupRoomId;
    }

    public IBaseUser getBaseChannelUser() {
        return this.channelUser;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public String getChannelIntroduction() {
        return this.channelIntroduction;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public String getChannelName() {
        return this.channelName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public IBaseUser getChannelUser() {
        return this.channelUser;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public Map<Long, Long> getDelayEnterTime() {
        return this.delayEnterTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public long getEndTimeStamp() {
        return this.endTimeStamp;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public long getForbiddenBeforeEnd() {
        return this.forbiddenBeforeEnd;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public List<Long> getHostAwemeUids() {
        return this.hostUids;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public List<String> getHostOpenIds() {
        return this.hostOpenIds;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public IBaseUser getLivingUser() {
        return this.livingUser;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public long getMaxEnterTime() {
        return this.maxEnterTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public long getMaxNextTime() {
        return this.maxNextTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public boolean isCanAcceptGift() {
        return this.canAcceptGift;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo
    public boolean isHasHostPermission() {
        return this.hasHostPermission;
    }

    public OfficialChannelInfo() {
        super(IOfficialChannelInfo.class);
    }
}
