package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class RelatedFeedExtraStruct extends Message<RelatedFeedExtraStruct, Builder> {
    public static final ProtoAdapter<RelatedFeedExtraStruct> ADAPTER = new ProtoAdapter_RelatedFeedExtraStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("ab_conf")
    @WireField(adapter = "com.ss.ugc.aweme.DouyinSelectAbConf#ADAPTER", tag = 10)
    public DouyinSelectAbConf abConf;

    @SerializedName("client_monitor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String clientMonitor;

    @SerializedName("diversion_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String diversionTitle;

    @SerializedName("diversion_title_uninstall")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String diversionTitleUninstall;

    @SerializedName("douyin_select_extra")
    @WireField(adapter = "com.ss.ugc.aweme.DouyinSelectRelatedFeedExtra#ADAPTER", tag = 8)
    public DouyinSelectRelatedFeedExtra douyinSelectExtra;

    @SerializedName("filter_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String filterReason;

    @SerializedName("hotspot")
    @WireField(adapter = "com.ss.ugc.aweme.RelatedVideoHotspotInfo#ADAPTER", tag = 5)
    public RelatedVideoHotspotInfo hotspot;

    @SerializedName("placer")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String placer;

    @SerializedName("resp_from")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String respFrom;

    @SerializedName("sort_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String sortExtra;

    public static final class ProtoAdapter_RelatedFeedExtraStruct extends ProtoAdapter<RelatedFeedExtraStruct> {
        public ProtoAdapter_RelatedFeedExtraStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RelatedFeedExtraStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RelatedFeedExtraStruct relatedFeedExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, relatedFeedExtraStruct.respFrom) + protoAdapter.encodedSizeWithTag(2, relatedFeedExtraStruct.filterReason) + protoAdapter.encodedSizeWithTag(3, relatedFeedExtraStruct.placer) + protoAdapter.encodedSizeWithTag(4, relatedFeedExtraStruct.sortExtra) + RelatedVideoHotspotInfo.ADAPTER.encodedSizeWithTag(5, relatedFeedExtraStruct.hotspot) + protoAdapter.encodedSizeWithTag(6, relatedFeedExtraStruct.diversionTitle) + protoAdapter.encodedSizeWithTag(7, relatedFeedExtraStruct.diversionTitleUninstall) + DouyinSelectRelatedFeedExtra.ADAPTER.encodedSizeWithTag(8, relatedFeedExtraStruct.douyinSelectExtra) + protoAdapter.encodedSizeWithTag(9, relatedFeedExtraStruct.clientMonitor) + DouyinSelectAbConf.ADAPTER.encodedSizeWithTag(10, relatedFeedExtraStruct.abConf) + relatedFeedExtraStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RelatedFeedExtraStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.resp_from(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.filter_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.placer(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.sort_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.hotspot(RelatedVideoHotspotInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.diversion_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.diversion_title_uninstall(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.douyin_select_extra(DouyinSelectRelatedFeedExtra.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.client_monitor(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.ab_conf(DouyinSelectAbConf.ADAPTER.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, RelatedFeedExtraStruct relatedFeedExtraStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, relatedFeedExtraStruct.respFrom);
            protoAdapter.encodeWithTag(protoWriter, 2, relatedFeedExtraStruct.filterReason);
            protoAdapter.encodeWithTag(protoWriter, 3, relatedFeedExtraStruct.placer);
            protoAdapter.encodeWithTag(protoWriter, 4, relatedFeedExtraStruct.sortExtra);
            RelatedVideoHotspotInfo.ADAPTER.encodeWithTag(protoWriter, 5, relatedFeedExtraStruct.hotspot);
            protoAdapter.encodeWithTag(protoWriter, 6, relatedFeedExtraStruct.diversionTitle);
            protoAdapter.encodeWithTag(protoWriter, 7, relatedFeedExtraStruct.diversionTitleUninstall);
            DouyinSelectRelatedFeedExtra.ADAPTER.encodeWithTag(protoWriter, 8, relatedFeedExtraStruct.douyinSelectExtra);
            protoAdapter.encodeWithTag(protoWriter, 9, relatedFeedExtraStruct.clientMonitor);
            DouyinSelectAbConf.ADAPTER.encodeWithTag(protoWriter, 10, relatedFeedExtraStruct.abConf);
            protoWriter.writeBytes(relatedFeedExtraStruct.unknownFields());
        }
    }

    public RelatedFeedExtraStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RelatedFeedExtraStruct, Builder> {
        public DouyinSelectAbConf ab_conf;
        public String client_monitor;
        public String diversion_title;
        public String diversion_title_uninstall;
        public DouyinSelectRelatedFeedExtra douyin_select_extra;
        public String filter_reason;
        public RelatedVideoHotspotInfo hotspot;
        public String placer;
        public String resp_from;
        public String sort_extra;

        @Override // com.squareup.wire.Message.Builder
        public RelatedFeedExtraStruct build() {
            return new RelatedFeedExtraStruct(this.resp_from, this.filter_reason, this.placer, this.sort_extra, this.hotspot, this.diversion_title, this.diversion_title_uninstall, this.douyin_select_extra, this.client_monitor, this.ab_conf, buildUnknownFields());
        }

        public Builder ab_conf(DouyinSelectAbConf douyinSelectAbConf) {
            this.ab_conf = douyinSelectAbConf;
            return this;
        }

        public Builder client_monitor(String str) {
            this.client_monitor = str;
            return this;
        }

        public Builder diversion_title(String str) {
            this.diversion_title = str;
            return this;
        }

        public Builder diversion_title_uninstall(String str) {
            this.diversion_title_uninstall = str;
            return this;
        }

        public Builder douyin_select_extra(DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra) {
            this.douyin_select_extra = douyinSelectRelatedFeedExtra;
            return this;
        }

        public Builder filter_reason(String str) {
            this.filter_reason = str;
            return this;
        }

        public Builder hotspot(RelatedVideoHotspotInfo relatedVideoHotspotInfo) {
            this.hotspot = relatedVideoHotspotInfo;
            return this;
        }

        public Builder placer(String str) {
            this.placer = str;
            return this;
        }

        public Builder resp_from(String str) {
            this.resp_from = str;
            return this;
        }

        public Builder sort_extra(String str) {
            this.sort_extra = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.resp_from = this.respFrom;
        builder.filter_reason = this.filterReason;
        builder.placer = this.placer;
        builder.sort_extra = this.sortExtra;
        builder.hotspot = this.hotspot;
        builder.diversion_title = this.diversionTitle;
        builder.diversion_title_uninstall = this.diversionTitleUninstall;
        builder.douyin_select_extra = this.douyinSelectExtra;
        builder.client_monitor = this.clientMonitor;
        builder.ab_conf = this.abConf;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.respFrom, this.filterReason, this.placer, this.sortExtra, this.hotspot, this.diversionTitle, this.diversionTitleUninstall, this.douyinSelectExtra, this.clientMonitor, this.abConf);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.respFrom != null) {
            sb.append(", resp_from=");
            sb.append(this.respFrom);
        }
        if (this.filterReason != null) {
            sb.append(", filter_reason=");
            sb.append(this.filterReason);
        }
        if (this.placer != null) {
            sb.append(", placer=");
            sb.append(this.placer);
        }
        if (this.sortExtra != null) {
            sb.append(", sort_extra=");
            sb.append(this.sortExtra);
        }
        if (this.hotspot != null) {
            sb.append(", hotspot=");
            sb.append(this.hotspot);
        }
        if (this.diversionTitle != null) {
            sb.append(", diversion_title=");
            sb.append(this.diversionTitle);
        }
        if (this.diversionTitleUninstall != null) {
            sb.append(", diversion_title_uninstall=");
            sb.append(this.diversionTitleUninstall);
        }
        if (this.douyinSelectExtra != null) {
            sb.append(", douyin_select_extra=");
            sb.append(this.douyinSelectExtra);
        }
        if (this.clientMonitor != null) {
            sb.append(", client_monitor=");
            sb.append(this.clientMonitor);
        }
        if (this.abConf != null) {
            sb.append(", ab_conf=");
            sb.append(this.abConf);
        }
        sb.replace(0, 2, "RelatedFeedExtraStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RelatedFeedExtraStruct)) {
            return false;
        }
        RelatedFeedExtraStruct relatedFeedExtraStruct = (RelatedFeedExtraStruct) obj;
        if (unknownFields().equals(relatedFeedExtraStruct.unknownFields()) && Internal.equals(this.respFrom, relatedFeedExtraStruct.respFrom) && Internal.equals(this.filterReason, relatedFeedExtraStruct.filterReason) && Internal.equals(this.placer, relatedFeedExtraStruct.placer) && Internal.equals(this.sortExtra, relatedFeedExtraStruct.sortExtra) && Internal.equals(this.hotspot, relatedFeedExtraStruct.hotspot) && Internal.equals(this.diversionTitle, relatedFeedExtraStruct.diversionTitle) && Internal.equals(this.diversionTitleUninstall, relatedFeedExtraStruct.diversionTitleUninstall) && Internal.equals(this.douyinSelectExtra, relatedFeedExtraStruct.douyinSelectExtra) && Internal.equals(this.clientMonitor, relatedFeedExtraStruct.clientMonitor) && Internal.equals(this.abConf, relatedFeedExtraStruct.abConf)) {
            return true;
        }
        return false;
    }

    public RelatedFeedExtraStruct(String str, String str2, String str3, String str4, RelatedVideoHotspotInfo relatedVideoHotspotInfo, String str5, String str6, DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra, String str7, DouyinSelectAbConf douyinSelectAbConf) {
        this(str, str2, str3, str4, relatedVideoHotspotInfo, str5, str6, douyinSelectRelatedFeedExtra, str7, douyinSelectAbConf, ByteString.EMPTY);
    }

    public RelatedFeedExtraStruct(String str, String str2, String str3, String str4, RelatedVideoHotspotInfo relatedVideoHotspotInfo, String str5, String str6, DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra, String str7, DouyinSelectAbConf douyinSelectAbConf, ByteString byteString) {
        super(ADAPTER, byteString);
        this.respFrom = str;
        this.filterReason = str2;
        this.placer = str3;
        this.sortExtra = str4;
        this.hotspot = relatedVideoHotspotInfo;
        this.diversionTitle = str5;
        this.diversionTitleUninstall = str6;
        this.douyinSelectExtra = douyinSelectRelatedFeedExtra;
        this.clientMonitor = str7;
        this.abConf = douyinSelectAbConf;
    }
}
