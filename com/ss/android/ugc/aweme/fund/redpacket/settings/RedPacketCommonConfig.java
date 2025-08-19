package com.ss.android.ugc.aweme.fund.redpacket.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSpecialCoverConfig;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class RedPacketCommonConfig implements Serializable {

    @SerializedName("open_detail_delay_time")
    public final int delayTime;

    @SerializedName("feel_good_limit_time")
    public final int feelGoodLimitTime;

    @SerializedName("forbid_red_packet_recreate")
    public final boolean forbidRPRecreate;

    @SerializedName("open_promotion_delay")
    public final int openPromotionDelayTime;

    @SerializedName("show_transfer_notify")
    public final boolean showTransferRemind;

    @SerializedName("video_redpacket_show")
    public final boolean showVideoRedPacket;

    @SerializedName("special_config_array")
    public final List<RedPacketSpecialCoverConfig> specialConfig;

    @SerializedName("send_transfer_notify_time")
    public final int transferRemindTime;

    @SerializedName("video_cover_downgrade")
    public final String videoCoverDowngrade;

    public final RedPacketCommonConfig copy(int i, int i2, boolean z, boolean z2, boolean z3, int i3, List<RedPacketSpecialCoverConfig> list, String videoCoverDowngrade, int i4) {
        Intrinsics.checkNotNullParameter(videoCoverDowngrade, "videoCoverDowngrade");
        return new RedPacketCommonConfig(i, i2, z, z2, z3, i3, list, videoCoverDowngrade, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketCommonConfig)) {
            return false;
        }
        RedPacketCommonConfig redPacketCommonConfig = (RedPacketCommonConfig) obj;
        return this.delayTime == redPacketCommonConfig.delayTime && this.transferRemindTime == redPacketCommonConfig.transferRemindTime && this.showTransferRemind == redPacketCommonConfig.showTransferRemind && this.forbidRPRecreate == redPacketCommonConfig.forbidRPRecreate && this.showVideoRedPacket == redPacketCommonConfig.showVideoRedPacket && this.feelGoodLimitTime == redPacketCommonConfig.feelGoodLimitTime && Intrinsics.areEqual(this.specialConfig, redPacketCommonConfig.specialConfig) && Intrinsics.areEqual(this.videoCoverDowngrade, redPacketCommonConfig.videoCoverDowngrade) && this.openPromotionDelayTime == redPacketCommonConfig.openPromotionDelayTime;
    }

    public int hashCode() {
        int i = ((((((((((this.delayTime * 31) + this.transferRemindTime) * 31) + (this.showTransferRemind ? 1231 : 1237)) * 31) + (this.forbidRPRecreate ? 1231 : 1237)) * 31) + (this.showVideoRedPacket ? 1231 : 1237)) * 31) + this.feelGoodLimitTime) * 31;
        List<RedPacketSpecialCoverConfig> list = this.specialConfig;
        return ((((i + (list == null ? 0 : list.hashCode())) * 31) + this.videoCoverDowngrade.hashCode()) * 31) + this.openPromotionDelayTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketCommonConfig(delayTime=");
        sb.append(this.delayTime);
        sb.append(", transferRemindTime=");
        sb.append(this.transferRemindTime);
        sb.append(", showTransferRemind=");
        sb.append(this.showTransferRemind);
        sb.append(", forbidRPRecreate=");
        sb.append(this.forbidRPRecreate);
        sb.append(", showVideoRedPacket=");
        sb.append(this.showVideoRedPacket);
        sb.append(", feelGoodLimitTime=");
        sb.append(this.feelGoodLimitTime);
        sb.append(", specialConfig=");
        sb.append(this.specialConfig);
        sb.append(", videoCoverDowngrade=");
        sb.append(this.videoCoverDowngrade);
        sb.append(", openPromotionDelayTime=");
        sb.append(this.openPromotionDelayTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDelayTime() {
        return this.delayTime;
    }

    public final int getFeelGoodLimitTime() {
        return this.feelGoodLimitTime;
    }

    public final boolean getForbidRPRecreate() {
        return this.forbidRPRecreate;
    }

    public final int getOpenPromotionDelayTime() {
        return this.openPromotionDelayTime;
    }

    public final boolean getShowTransferRemind() {
        return this.showTransferRemind;
    }

    public final boolean getShowVideoRedPacket() {
        return this.showVideoRedPacket;
    }

    public final List<RedPacketSpecialCoverConfig> getSpecialConfig() {
        return this.specialConfig;
    }

    public final int getTransferRemindTime() {
        return this.transferRemindTime;
    }

    public final String getVideoCoverDowngrade() {
        return this.videoCoverDowngrade;
    }

    public final boolean isVideoCoverDowngrade() {
        return Intrinsics.areEqual(this.videoCoverDowngrade, ProfileManager.VERSION);
    }

    public RedPacketCommonConfig() {
        this(400, 10, true, false, false, 700, null, "0", 1000);
    }

    public RedPacketCommonConfig(int i, int i2, boolean z, boolean z2, boolean z3, int i3, List<RedPacketSpecialCoverConfig> list, String videoCoverDowngrade, int i4) {
        Intrinsics.checkNotNullParameter(videoCoverDowngrade, "videoCoverDowngrade");
        this.delayTime = i;
        this.transferRemindTime = i2;
        this.showTransferRemind = z;
        this.forbidRPRecreate = z2;
        this.showVideoRedPacket = z3;
        this.feelGoodLimitTime = i3;
        this.specialConfig = list;
        this.videoCoverDowngrade = videoCoverDowngrade;
        this.openPromotionDelayTime = i4;
    }
}
