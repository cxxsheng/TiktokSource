package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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

/* loaded from: classes37.dex */
public final class SeriesUIConfig extends Message<SeriesUIConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("collection_button")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", tag = 4)
    public EntButtonInfo collectionButton;

    @SerializedName("detail_page_buy_button")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", tag = 1)
    public EntButtonInfo detailPageBuyButton;

    @SerializedName("paid_series_vip_entrance_config")
    @WireField(adapter = "com.ss.ugc.aweme.PaidSeriesVipEntranceConfig#ADAPTER", tag = 5)
    public PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig;

    @SerializedName("select_panel_buy_button")
    @WireField(adapter = "com.ss.ugc.aweme.EntButtonInfo#ADAPTER", tag = 2)
    public EntButtonInfo selectPanelBuyButton;

    @SerializedName("universal_cover_label")
    @WireField(adapter = "com.ss.ugc.aweme.SeriesUniversalCoverLabel#ADAPTER", tag = 3)
    public SeriesUniversalCoverLabel universalCoverLabel;
    public static final Parcelable.Creator<SeriesUIConfig> CREATOR = new C445510HSg(SeriesUIConfig.class);
    public static final ProtoAdapter<SeriesUIConfig> ADAPTER = new ProtoAdapter_SeriesUIConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.detailPageBuyButton, i);
        parcel.writeParcelable(this.selectPanelBuyButton, i);
        parcel.writeParcelable(this.universalCoverLabel, i);
        parcel.writeParcelable(this.collectionButton, i);
        parcel.writeParcelable(this.paidSeriesVipEntranceConfig, i);
    }

    public static final class ProtoAdapter_SeriesUIConfig extends ProtoAdapter<SeriesUIConfig> {
        public ProtoAdapter_SeriesUIConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesUIConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesUIConfig seriesUIConfig) {
            ProtoAdapter<EntButtonInfo> protoAdapter = EntButtonInfo.ADAPTER;
            return protoAdapter.encodedSizeWithTag(1, seriesUIConfig.detailPageBuyButton) + protoAdapter.encodedSizeWithTag(2, seriesUIConfig.selectPanelBuyButton) + SeriesUniversalCoverLabel.ADAPTER.encodedSizeWithTag(3, seriesUIConfig.universalCoverLabel) + protoAdapter.encodedSizeWithTag(4, seriesUIConfig.collectionButton) + PaidSeriesVipEntranceConfig.ADAPTER.encodedSizeWithTag(5, seriesUIConfig.paidSeriesVipEntranceConfig) + seriesUIConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesUIConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.paid_series_vip_entrance_config(PaidSeriesVipEntranceConfig.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.collection_button(EntButtonInfo.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.universal_cover_label(SeriesUniversalCoverLabel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.select_panel_buy_button(EntButtonInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.detail_page_buy_button(EntButtonInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesUIConfig seriesUIConfig) {
            ProtoAdapter<EntButtonInfo> protoAdapter = EntButtonInfo.ADAPTER;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesUIConfig.detailPageBuyButton);
            protoAdapter.encodeWithTag(protoWriter, 2, seriesUIConfig.selectPanelBuyButton);
            SeriesUniversalCoverLabel.ADAPTER.encodeWithTag(protoWriter, 3, seriesUIConfig.universalCoverLabel);
            protoAdapter.encodeWithTag(protoWriter, 4, seriesUIConfig.collectionButton);
            PaidSeriesVipEntranceConfig.ADAPTER.encodeWithTag(protoWriter, 5, seriesUIConfig.paidSeriesVipEntranceConfig);
            protoWriter.writeBytes(seriesUIConfig.unknownFields());
        }
    }

    public SeriesUIConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesUIConfig, Builder> {
        public EntButtonInfo collection_button;
        public EntButtonInfo detail_page_buy_button;
        public PaidSeriesVipEntranceConfig paid_series_vip_entrance_config;
        public EntButtonInfo select_panel_buy_button;
        public SeriesUniversalCoverLabel universal_cover_label;

        @Override // com.squareup.wire.Message.Builder
        public SeriesUIConfig build() {
            return new SeriesUIConfig(this.detail_page_buy_button, this.select_panel_buy_button, this.universal_cover_label, this.collection_button, this.paid_series_vip_entrance_config, buildUnknownFields());
        }

        public Builder collection_button(EntButtonInfo entButtonInfo) {
            this.collection_button = entButtonInfo;
            return this;
        }

        public Builder detail_page_buy_button(EntButtonInfo entButtonInfo) {
            this.detail_page_buy_button = entButtonInfo;
            return this;
        }

        public Builder paid_series_vip_entrance_config(PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig) {
            this.paid_series_vip_entrance_config = paidSeriesVipEntranceConfig;
            return this;
        }

        public Builder select_panel_buy_button(EntButtonInfo entButtonInfo) {
            this.select_panel_buy_button = entButtonInfo;
            return this;
        }

        public Builder universal_cover_label(SeriesUniversalCoverLabel seriesUniversalCoverLabel) {
            this.universal_cover_label = seriesUniversalCoverLabel;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.detailPageBuyButton, this.selectPanelBuyButton, this.universalCoverLabel, this.collectionButton, this.paidSeriesVipEntranceConfig);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.detail_page_buy_button = this.detailPageBuyButton;
        builder.select_panel_buy_button = this.selectPanelBuyButton;
        builder.universal_cover_label = this.universalCoverLabel;
        builder.collection_button = this.collectionButton;
        builder.paid_series_vip_entrance_config = this.paidSeriesVipEntranceConfig;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.detailPageBuyButton != null) {
            sb.append(", detail_page_buy_button=");
            sb.append(this.detailPageBuyButton);
        }
        if (this.selectPanelBuyButton != null) {
            sb.append(", select_panel_buy_button=");
            sb.append(this.selectPanelBuyButton);
        }
        if (this.universalCoverLabel != null) {
            sb.append(", universal_cover_label=");
            sb.append(this.universalCoverLabel);
        }
        if (this.collectionButton != null) {
            sb.append(", collection_button=");
            sb.append(this.collectionButton);
        }
        if (this.paidSeriesVipEntranceConfig != null) {
            sb.append(", paid_series_vip_entrance_config=");
            sb.append(this.paidSeriesVipEntranceConfig);
        }
        sb.replace(0, 2, "SeriesUIConfig{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesUIConfig(Parcel parcel) {
        super(parcel);
        this.detailPageBuyButton = (EntButtonInfo) parcel.readParcelable(EntButtonInfo.class.getClassLoader());
        this.selectPanelBuyButton = (EntButtonInfo) parcel.readParcelable(EntButtonInfo.class.getClassLoader());
        this.universalCoverLabel = (SeriesUniversalCoverLabel) parcel.readParcelable(SeriesUniversalCoverLabel.class.getClassLoader());
        this.collectionButton = (EntButtonInfo) parcel.readParcelable(EntButtonInfo.class.getClassLoader());
        this.paidSeriesVipEntranceConfig = (PaidSeriesVipEntranceConfig) parcel.readParcelable(PaidSeriesVipEntranceConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesUIConfig)) {
            return false;
        }
        SeriesUIConfig seriesUIConfig = (SeriesUIConfig) obj;
        if (unknownFields().equals(seriesUIConfig.unknownFields()) && Internal.equals(this.detailPageBuyButton, seriesUIConfig.detailPageBuyButton) && Internal.equals(this.selectPanelBuyButton, seriesUIConfig.selectPanelBuyButton) && Internal.equals(this.universalCoverLabel, seriesUIConfig.universalCoverLabel) && Internal.equals(this.collectionButton, seriesUIConfig.collectionButton) && Internal.equals(this.paidSeriesVipEntranceConfig, seriesUIConfig.paidSeriesVipEntranceConfig)) {
            return true;
        }
        return false;
    }

    public SeriesUIConfig(EntButtonInfo entButtonInfo, EntButtonInfo entButtonInfo2, SeriesUniversalCoverLabel seriesUniversalCoverLabel, EntButtonInfo entButtonInfo3, PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig) {
        this(entButtonInfo, entButtonInfo2, seriesUniversalCoverLabel, entButtonInfo3, paidSeriesVipEntranceConfig, ByteString.EMPTY);
    }

    public SeriesUIConfig(EntButtonInfo entButtonInfo, EntButtonInfo entButtonInfo2, SeriesUniversalCoverLabel seriesUniversalCoverLabel, EntButtonInfo entButtonInfo3, PaidSeriesVipEntranceConfig paidSeriesVipEntranceConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.detailPageBuyButton = entButtonInfo;
        this.selectPanelBuyButton = entButtonInfo2;
        this.universalCoverLabel = seriesUniversalCoverLabel;
        this.collectionButton = entButtonInfo3;
        this.paidSeriesVipEntranceConfig = paidSeriesVipEntranceConfig;
    }
}
