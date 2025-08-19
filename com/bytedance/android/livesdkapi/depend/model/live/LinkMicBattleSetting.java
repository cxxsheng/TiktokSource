package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.LinkMic.LinkMicBattleSetting")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkMicBattleSetting extends FlexModelBase<ILinkMicBattleSetting> implements ILinkMicBattleSetting {
    public static long ActivityMode_Empty = 0;
    public static long ActivityMode_FlexActivity = 1;
    public static long ActivityMode_PkSeason = 2;
    public static long BattlePlayMode_Breakthrough = 102;
    public static long BattlePlayMode_Compete = 201;
    public static long BattlePlayMode_PK = 0;
    public static long BattlePlayMode_Season = 501;
    public static long BattlePlayMode_SelfPK = 10;
    public static long BattlePlayMode_SpecifyGift = 300;
    public static long BattlePlayMode_Vote = 101;
    public static long TeamMode_Person = 0;
    public static long TeamMode_Team = 1;

    @SerializedName("activity_mode")
    public long activityMode;

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("duration")
    public int duration;

    @SerializedName("finished")
    public long finished;

    @SerializedName("match_type")
    public long matchType;

    @SerializedName("play_mode")
    public long playMode;

    @SerializedName("start_time_ms")
    public long startTimeMs;

    @SerializedName("team_mode")
    public long teamMode;

    @SerializedName("theme")
    public String theme;

    public LinkMicBattleSetting() {
        super(ILinkMicBattleSetting.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicBattleSetting{finished=");
        sb.append(this.finished);
        sb.append(", channelId=");
        sb.append(this.channelId);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", startTimeMs=");
        sb.append(this.startTimeMs);
        sb.append(", theme='");
        sb.append(this.theme);
        sb.append('\'');
        sb.append(", battleId=");
        sb.append(this.battleId);
        sb.append(", matchType=");
        sb.append(this.matchType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
