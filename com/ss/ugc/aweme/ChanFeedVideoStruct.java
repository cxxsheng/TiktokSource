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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class ChanFeedVideoStruct extends Message<ChanFeedVideoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("big_card_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel bigCardUrl;

    @SerializedName("cover_bg_color")
    @WireField(adapter = "com.ss.ugc.aweme.FallCardCoverBgColor#ADAPTER", tag = 7)
    public FallCardCoverBgColor coverBgColor;

    @SerializedName("cover_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String coverInfo;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String desc;

    @SerializedName("desc_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String descSource;

    @SerializedName("guide_forbidden")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean guideForbidden;

    @SerializedName("is_expanded_content_anchor_diversion")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public boolean isExpandedContentAnchorDiversion;

    @SerializedName("recall_reason")
    @WireField(adapter = "com.ss.ugc.aweme.RecallReasonStruct#ADAPTER", tag = 2)
    public RecallReasonStruct recallReason;

    @SerializedName("small_card_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel smallCardUrl;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String source;

    @SerializedName("trace_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 255)
    public String traceInfo;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String type;

    @SerializedName("yumme_boost_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String yummeBoostId;
    public static final Parcelable.Creator<ChanFeedVideoStruct> CREATOR = new C445510HSg(ChanFeedVideoStruct.class);
    public static final ProtoAdapter<ChanFeedVideoStruct> ADAPTER = new ProtoAdapter_ChanFeedVideoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.recallReason, i);
        parcel.writeParcelable(this.bigCardUrl, i);
        parcel.writeParcelable(this.smallCardUrl, i);
        parcel.writeString(this.type);
        parcel.writeString(this.source);
        parcel.writeParcelable(this.coverBgColor, i);
        parcel.writeByte(this.guideForbidden ? (byte) 1 : (byte) 0);
        parcel.writeString(this.yummeBoostId);
        parcel.writeString(this.descSource);
        parcel.writeString(this.coverInfo);
        parcel.writeByte(this.isExpandedContentAnchorDiversion ? (byte) 1 : (byte) 0);
        parcel.writeString(this.traceInfo);
    }

    public static final class ProtoAdapter_ChanFeedVideoStruct extends ProtoAdapter<ChanFeedVideoStruct> {
        public ProtoAdapter_ChanFeedVideoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ChanFeedVideoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChanFeedVideoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 255) {
                        switch (iNextTag) {
                            case 1:
                                builder.desc(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 2:
                                builder.recall_reason(RecallReasonStruct.ADAPTER.decode(protoReader));
                                break;
                            case 3:
                                builder.big_card_url(UrlModel.ADAPTER.decode(protoReader));
                                break;
                            case 4:
                                builder.small_card_url(UrlModel.ADAPTER.decode(protoReader));
                                break;
                            case 5:
                                builder.type(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 6:
                                builder.source(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 7:
                                builder.cover_bg_color(FallCardCoverBgColor.ADAPTER.decode(protoReader));
                                break;
                            case 8:
                                builder.guide_forbidden(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            case 9:
                                builder.yumme_boost_id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 10:
                                builder.desc_source(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 11:
                                builder.cover_info(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 12:
                                builder.is_expanded_content_anchor_diversion(ProtoAdapter.BOOL.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.trace_info(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChanFeedVideoStruct chanFeedVideoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, chanFeedVideoStruct.desc) + RecallReasonStruct.ADAPTER.encodedSizeWithTag(2, chanFeedVideoStruct.recallReason);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, chanFeedVideoStruct.bigCardUrl) + protoAdapter2.encodedSizeWithTag(4, chanFeedVideoStruct.smallCardUrl) + protoAdapter.encodedSizeWithTag(5, chanFeedVideoStruct.type) + protoAdapter.encodedSizeWithTag(6, chanFeedVideoStruct.source) + FallCardCoverBgColor.ADAPTER.encodedSizeWithTag(7, chanFeedVideoStruct.coverBgColor);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(8, Boolean.valueOf(chanFeedVideoStruct.guideForbidden)) + protoAdapter.encodedSizeWithTag(9, chanFeedVideoStruct.yummeBoostId) + protoAdapter.encodedSizeWithTag(10, chanFeedVideoStruct.descSource) + protoAdapter.encodedSizeWithTag(11, chanFeedVideoStruct.coverInfo) + protoAdapter3.encodedSizeWithTag(12, Boolean.valueOf(chanFeedVideoStruct.isExpandedContentAnchorDiversion)) + protoAdapter.encodedSizeWithTag(255, chanFeedVideoStruct.traceInfo) + chanFeedVideoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChanFeedVideoStruct chanFeedVideoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, chanFeedVideoStruct.desc);
            RecallReasonStruct.ADAPTER.encodeWithTag(protoWriter, 2, chanFeedVideoStruct.recallReason);
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 3, chanFeedVideoStruct.bigCardUrl);
            protoAdapter2.encodeWithTag(protoWriter, 4, chanFeedVideoStruct.smallCardUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, chanFeedVideoStruct.type);
            protoAdapter.encodeWithTag(protoWriter, 6, chanFeedVideoStruct.source);
            FallCardCoverBgColor.ADAPTER.encodeWithTag(protoWriter, 7, chanFeedVideoStruct.coverBgColor);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 8, Boolean.valueOf(chanFeedVideoStruct.guideForbidden));
            protoAdapter.encodeWithTag(protoWriter, 9, chanFeedVideoStruct.yummeBoostId);
            protoAdapter.encodeWithTag(protoWriter, 10, chanFeedVideoStruct.descSource);
            protoAdapter.encodeWithTag(protoWriter, 11, chanFeedVideoStruct.coverInfo);
            protoAdapter3.encodeWithTag(protoWriter, 12, Boolean.valueOf(chanFeedVideoStruct.isExpandedContentAnchorDiversion));
            protoAdapter.encodeWithTag(protoWriter, 255, chanFeedVideoStruct.traceInfo);
            protoWriter.writeBytes(chanFeedVideoStruct.unknownFields());
        }
    }

    public ChanFeedVideoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ChanFeedVideoStruct, Builder> {
        public UrlModel big_card_url;
        public FallCardCoverBgColor cover_bg_color;
        public String cover_info;
        public String desc;
        public String desc_source;
        public boolean guide_forbidden;
        public boolean is_expanded_content_anchor_diversion;
        public RecallReasonStruct recall_reason;
        public UrlModel small_card_url;
        public String source;
        public String trace_info;
        public String type;
        public String yumme_boost_id;

        @Override // com.squareup.wire.Message.Builder
        public ChanFeedVideoStruct build() {
            return new ChanFeedVideoStruct(this.desc, this.recall_reason, this.big_card_url, this.small_card_url, this.type, this.source, this.cover_bg_color, Boolean.valueOf(this.guide_forbidden), this.yumme_boost_id, this.desc_source, this.cover_info, Boolean.valueOf(this.is_expanded_content_anchor_diversion), this.trace_info, buildUnknownFields());
        }

        public Builder big_card_url(UrlModel urlModel) {
            this.big_card_url = urlModel;
            return this;
        }

        public Builder cover_bg_color(FallCardCoverBgColor fallCardCoverBgColor) {
            this.cover_bg_color = fallCardCoverBgColor;
            return this;
        }

        public Builder cover_info(String str) {
            this.cover_info = str;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder desc_source(String str) {
            this.desc_source = str;
            return this;
        }

        public Builder recall_reason(RecallReasonStruct recallReasonStruct) {
            this.recall_reason = recallReasonStruct;
            return this;
        }

        public Builder small_card_url(UrlModel urlModel) {
            this.small_card_url = urlModel;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        public Builder trace_info(String str) {
            this.trace_info = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder yumme_boost_id(String str) {
            this.yumme_boost_id = str;
            return this;
        }

        public Builder guide_forbidden(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.guide_forbidden = bool.booleanValue();
            return this;
        }

        public Builder is_expanded_content_anchor_diversion(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_expanded_content_anchor_diversion = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.desc, this.recallReason, this.bigCardUrl, this.smallCardUrl, this.type, this.source, this.coverBgColor, Boolean.valueOf(this.guideForbidden), this.yummeBoostId, this.descSource, this.coverInfo, Boolean.valueOf(this.isExpandedContentAnchorDiversion), this.traceInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc = this.desc;
        builder.recall_reason = this.recallReason;
        builder.big_card_url = this.bigCardUrl;
        builder.small_card_url = this.smallCardUrl;
        builder.type = this.type;
        builder.source = this.source;
        builder.cover_bg_color = this.coverBgColor;
        builder.guide_forbidden = this.guideForbidden;
        builder.yumme_boost_id = this.yummeBoostId;
        builder.desc_source = this.descSource;
        builder.cover_info = this.coverInfo;
        builder.is_expanded_content_anchor_diversion = this.isExpandedContentAnchorDiversion;
        builder.trace_info = this.traceInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.recallReason != null) {
            sb.append(", recall_reason=");
            sb.append(this.recallReason);
        }
        if (this.bigCardUrl != null) {
            sb.append(", big_card_url=");
            sb.append(this.bigCardUrl);
        }
        if (this.smallCardUrl != null) {
            sb.append(", small_card_url=");
            sb.append(this.smallCardUrl);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.coverBgColor != null) {
            sb.append(", cover_bg_color=");
            sb.append(this.coverBgColor);
        }
        sb.append(", guide_forbidden=");
        sb.append(this.guideForbidden);
        if (this.yummeBoostId != null) {
            sb.append(", yumme_boost_id=");
            sb.append(this.yummeBoostId);
        }
        if (this.descSource != null) {
            sb.append(", desc_source=");
            sb.append(this.descSource);
        }
        if (this.coverInfo != null) {
            sb.append(", cover_info=");
            sb.append(this.coverInfo);
        }
        sb.append(", is_expanded_content_anchor_diversion=");
        sb.append(this.isExpandedContentAnchorDiversion);
        if (this.traceInfo != null) {
            sb.append(", trace_info=");
            sb.append(this.traceInfo);
        }
        sb.replace(0, 2, "ChanFeedVideoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ChanFeedVideoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.desc = parcel.readString();
        this.recallReason = (RecallReasonStruct) parcel.readParcelable(RecallReasonStruct.class.getClassLoader());
        this.bigCardUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.smallCardUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.type = parcel.readString();
        this.source = parcel.readString();
        this.coverBgColor = (FallCardCoverBgColor) parcel.readParcelable(FallCardCoverBgColor.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.guideForbidden = z;
        this.yummeBoostId = parcel.readString();
        this.descSource = parcel.readString();
        this.coverInfo = parcel.readString();
        this.isExpandedContentAnchorDiversion = parcel.readByte() != 0;
        this.traceInfo = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChanFeedVideoStruct)) {
            return false;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = (ChanFeedVideoStruct) obj;
        if (unknownFields().equals(chanFeedVideoStruct.unknownFields()) && Internal.equals(this.desc, chanFeedVideoStruct.desc) && Internal.equals(this.recallReason, chanFeedVideoStruct.recallReason) && Internal.equals(this.bigCardUrl, chanFeedVideoStruct.bigCardUrl) && Internal.equals(this.smallCardUrl, chanFeedVideoStruct.smallCardUrl) && Internal.equals(this.type, chanFeedVideoStruct.type) && Internal.equals(this.source, chanFeedVideoStruct.source) && Internal.equals(this.coverBgColor, chanFeedVideoStruct.coverBgColor) && Internal.equals(Boolean.valueOf(this.guideForbidden), Boolean.valueOf(chanFeedVideoStruct.guideForbidden)) && Internal.equals(this.yummeBoostId, chanFeedVideoStruct.yummeBoostId) && Internal.equals(this.descSource, chanFeedVideoStruct.descSource) && Internal.equals(this.coverInfo, chanFeedVideoStruct.coverInfo) && Internal.equals(Boolean.valueOf(this.isExpandedContentAnchorDiversion), Boolean.valueOf(chanFeedVideoStruct.isExpandedContentAnchorDiversion)) && Internal.equals(this.traceInfo, chanFeedVideoStruct.traceInfo)) {
            return true;
        }
        return false;
    }

    public ChanFeedVideoStruct(String str, RecallReasonStruct recallReasonStruct, UrlModel urlModel, UrlModel urlModel2, String str2, String str3, FallCardCoverBgColor fallCardCoverBgColor, Boolean bool, String str4, String str5, String str6, Boolean bool2, String str7) {
        this(str, recallReasonStruct, urlModel, urlModel2, str2, str3, fallCardCoverBgColor, bool, str4, str5, str6, bool2, str7, ByteString.EMPTY);
    }

    public ChanFeedVideoStruct(String str, RecallReasonStruct recallReasonStruct, UrlModel urlModel, UrlModel urlModel2, String str2, String str3, FallCardCoverBgColor fallCardCoverBgColor, Boolean bool, String str4, String str5, String str6, Boolean bool2, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.desc = str;
        this.recallReason = recallReasonStruct;
        this.bigCardUrl = urlModel;
        this.smallCardUrl = urlModel2;
        this.type = str2;
        this.source = str3;
        this.coverBgColor = fallCardCoverBgColor;
        this.guideForbidden = bool.booleanValue();
        this.yummeBoostId = str4;
        this.descSource = str5;
        this.coverInfo = str6;
        this.isExpandedContentAnchorDiversion = bool2.booleanValue();
        this.traceInfo = str7;
    }
}
