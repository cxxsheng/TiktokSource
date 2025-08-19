package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RedPacketConfig implements Serializable {

    @SerializedName("redpacket_cdn_prefix")
    public final String cdn;

    @SerializedName("action_list")
    public final List<RedPacketCoverConfig> coverConfigList;

    @SerializedName("redpacket_more_help_page_schema")
    public final String detailPageMoreSchema;

    @SerializedName("redpacket_detail_type_pitaya")
    public final boolean detailUsePitayaType;

    @SerializedName("mango_send_redpacket_lynx_schema")
    public final String mangoSendRedPacketLynxSchema;

    @SerializedName("redpacket_amount_max")
    public final RedPacketMaxAmount maxAmount;

    @SerializedName("redpacket_record_url")
    public final String recordUrl;

    @SerializedName("redpacket_lynx_schema")
    public final String schema;

    @SerializedName("send_redpacket_lynx_schema_pitaya")
    public final String sendPitayaSchema;

    @SerializedName("send_redpacket_lynx_schema")
    public final String sendRedPacketLynxSchema;

    @SerializedName("split_bill_detail_lynx_schema")
    public final String splitBillDetailSchema;

    @SerializedName("split_bill_send_lynx_schema")
    public final String splitBillSendSchema;

    @SerializedName("video_redpacket_receive_lynx_schema")
    public final String videoReceiveRedPacketLynxSchema;

    @SerializedName("video_redpacket_limit")
    public final VideoRedPacketConfig videoRedPacketConfig;

    public final RedPacketConfig copy(RedPacketMaxAmount redPacketMaxAmount, List<RedPacketCoverConfig> list, String str, String str2, String str3, VideoRedPacketConfig videoRedPacketConfig, String str4, String sendRedPacketLynxSchema, String str5, boolean z, String str6, String splitBillDetailSchema, String splitBillSendSchema, String mangoSendRedPacketLynxSchema) {
        Intrinsics.checkNotNullParameter(sendRedPacketLynxSchema, "sendRedPacketLynxSchema");
        Intrinsics.checkNotNullParameter(splitBillDetailSchema, "splitBillDetailSchema");
        Intrinsics.checkNotNullParameter(splitBillSendSchema, "splitBillSendSchema");
        Intrinsics.checkNotNullParameter(mangoSendRedPacketLynxSchema, "mangoSendRedPacketLynxSchema");
        return new RedPacketConfig(redPacketMaxAmount, list, str, str2, str3, videoRedPacketConfig, str4, sendRedPacketLynxSchema, str5, z, str6, splitBillDetailSchema, splitBillSendSchema, mangoSendRedPacketLynxSchema);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketConfig)) {
            return false;
        }
        RedPacketConfig redPacketConfig = (RedPacketConfig) obj;
        return Intrinsics.areEqual(this.maxAmount, redPacketConfig.maxAmount) && Intrinsics.areEqual(this.coverConfigList, redPacketConfig.coverConfigList) && Intrinsics.areEqual(this.schema, redPacketConfig.schema) && Intrinsics.areEqual(this.cdn, redPacketConfig.cdn) && Intrinsics.areEqual(this.recordUrl, redPacketConfig.recordUrl) && Intrinsics.areEqual(this.videoRedPacketConfig, redPacketConfig.videoRedPacketConfig) && Intrinsics.areEqual(this.sendPitayaSchema, redPacketConfig.sendPitayaSchema) && Intrinsics.areEqual(this.sendRedPacketLynxSchema, redPacketConfig.sendRedPacketLynxSchema) && Intrinsics.areEqual(this.videoReceiveRedPacketLynxSchema, redPacketConfig.videoReceiveRedPacketLynxSchema) && this.detailUsePitayaType == redPacketConfig.detailUsePitayaType && Intrinsics.areEqual(this.detailPageMoreSchema, redPacketConfig.detailPageMoreSchema) && Intrinsics.areEqual(this.splitBillDetailSchema, redPacketConfig.splitBillDetailSchema) && Intrinsics.areEqual(this.splitBillSendSchema, redPacketConfig.splitBillSendSchema) && Intrinsics.areEqual(this.mangoSendRedPacketLynxSchema, redPacketConfig.mangoSendRedPacketLynxSchema);
    }

    public int hashCode() {
        RedPacketMaxAmount redPacketMaxAmount = this.maxAmount;
        int iHashCode = (redPacketMaxAmount == null ? 0 : redPacketMaxAmount.hashCode()) * 31;
        List<RedPacketCoverConfig> list = this.coverConfigList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.schema;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cdn;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recordUrl;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        VideoRedPacketConfig videoRedPacketConfig = this.videoRedPacketConfig;
        int iHashCode6 = (iHashCode5 + (videoRedPacketConfig == null ? 0 : videoRedPacketConfig.hashCode())) * 31;
        String str4 = this.sendPitayaSchema;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.sendRedPacketLynxSchema.hashCode()) * 31;
        String str5 = this.videoReceiveRedPacketLynxSchema;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.detailUsePitayaType ? 1231 : 1237)) * 31;
        String str6 = this.detailPageMoreSchema;
        return ((((((iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.splitBillDetailSchema.hashCode()) * 31) + this.splitBillSendSchema.hashCode()) * 31) + this.mangoSendRedPacketLynxSchema.hashCode();
    }

    public String toString() {
        return "RedPacketConfig(maxAmount=" + this.maxAmount + ", coverConfigList=" + this.coverConfigList + ", schema=" + this.schema + ", cdn=" + this.cdn + ", recordUrl=" + this.recordUrl + ", videoRedPacketConfig=" + this.videoRedPacketConfig + ", sendPitayaSchema=" + this.sendPitayaSchema + ", sendRedPacketLynxSchema=" + this.sendRedPacketLynxSchema + ", videoReceiveRedPacketLynxSchema=" + this.videoReceiveRedPacketLynxSchema + ", detailUsePitayaType=" + this.detailUsePitayaType + ", detailPageMoreSchema=" + this.detailPageMoreSchema + ", splitBillDetailSchema=" + this.splitBillDetailSchema + ", splitBillSendSchema=" + this.splitBillSendSchema + ", mangoSendRedPacketLynxSchema=" + this.mangoSendRedPacketLynxSchema + ')';
    }

    public final String getCdn() {
        return this.cdn;
    }

    public final List<RedPacketCoverConfig> getCoverConfigList() {
        return this.coverConfigList;
    }

    public final String getDetailPageMoreSchema() {
        return this.detailPageMoreSchema;
    }

    public final boolean getDetailUsePitayaType() {
        return this.detailUsePitayaType;
    }

    public final String getMangoSendRedPacketLynxSchema() {
        return this.mangoSendRedPacketLynxSchema;
    }

    public final RedPacketMaxAmount getMaxAmount() {
        return this.maxAmount;
    }

    public final String getRecordUrl() {
        return this.recordUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSendPitayaSchema() {
        return this.sendPitayaSchema;
    }

    public final String getSendRedPacketLynxSchema() {
        return this.sendRedPacketLynxSchema;
    }

    public final String getSplitBillDetailSchema() {
        return this.splitBillDetailSchema;
    }

    public final String getSplitBillSendSchema() {
        return this.splitBillSendSchema;
    }

    public final String getVideoReceiveRedPacketLynxSchema() {
        return this.videoReceiveRedPacketLynxSchema;
    }

    public final VideoRedPacketConfig getVideoRedPacketConfig() {
        return this.videoRedPacketConfig;
    }

    public RedPacketConfig() {
        this(null, null, null, null, null, null, null, "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&block_back_press=1&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsend-page%2Ftemplate.js&status_font_mode=light", null, true, null, "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&status_font_mode=dark&block_back_press=0&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsplit-bill-payment%2Ftemplate.js", "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&status_font_mode=dark&block_back_press=0&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsplit-bill-create%2Ftemplate.js", "aweme://lynxview_popup/?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket_prior%2Fspring-send-page-mango%2Ftemplate.js&height_percent=100&width_percent=100&gravity=bottom&block_back_press=0&mask_bg_color=00000033&enable_prefetch=1&im_block_inner_push=1&user_domain_storage_keys=lynx_red_packet_mango_select_cover&ab_params=redpacket_lynx_config&loader_name=forest&hide_status_bar=1&thread_strategy=2&enable_code_cache=1&group=-1");
    }

    public final RedPacketCoverConfig getCoverConfigById(String configId) {
        Intrinsics.checkNotNullParameter(configId, "configId");
        List<RedPacketCoverConfig> list = this.coverConfigList;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(configId, ((RedPacketCoverConfig) obj).getConfigId())) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return (RedPacketCoverConfig) arrayList.get(0);
    }

    public RedPacketConfig(RedPacketMaxAmount redPacketMaxAmount, List<RedPacketCoverConfig> list, String str, String str2, String str3, VideoRedPacketConfig videoRedPacketConfig, String str4, String sendRedPacketLynxSchema, String str5, boolean z, String str6, String splitBillDetailSchema, String splitBillSendSchema, String mangoSendRedPacketLynxSchema) {
        Intrinsics.checkNotNullParameter(sendRedPacketLynxSchema, "sendRedPacketLynxSchema");
        Intrinsics.checkNotNullParameter(splitBillDetailSchema, "splitBillDetailSchema");
        Intrinsics.checkNotNullParameter(splitBillSendSchema, "splitBillSendSchema");
        Intrinsics.checkNotNullParameter(mangoSendRedPacketLynxSchema, "mangoSendRedPacketLynxSchema");
        this.maxAmount = redPacketMaxAmount;
        this.coverConfigList = list;
        this.schema = str;
        this.cdn = str2;
        this.recordUrl = str3;
        this.videoRedPacketConfig = videoRedPacketConfig;
        this.sendPitayaSchema = str4;
        this.sendRedPacketLynxSchema = sendRedPacketLynxSchema;
        this.videoReceiveRedPacketLynxSchema = str5;
        this.detailUsePitayaType = z;
        this.detailPageMoreSchema = str6;
        this.splitBillDetailSchema = splitBillDetailSchema;
        this.splitBillSendSchema = splitBillSendSchema;
        this.mangoSendRedPacketLynxSchema = mangoSendRedPacketLynxSchema;
    }
}
