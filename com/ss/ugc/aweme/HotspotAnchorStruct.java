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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class HotspotAnchorStruct extends Message<HotspotAnchorStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("data_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String dataSource;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String extra;

    @SerializedName("hint")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String hint;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel icon;

    @SerializedName("log_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String logExtra;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String schema;

    @SerializedName("sentence")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String sentence;

    @SerializedName("sentence_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long sentenceId;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String text;
    public static final Parcelable.Creator<HotspotAnchorStruct> CREATOR = new C445510HSg(HotspotAnchorStruct.class);
    public static final ProtoAdapter<HotspotAnchorStruct> ADAPTER = new ProtoAdapter_HotspotAnchorStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.sentenceId);
        parcel.writeString(this.sentence);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.hint);
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.extra);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.dataSource);
    }

    public static final class ProtoAdapter_HotspotAnchorStruct extends ProtoAdapter<HotspotAnchorStruct> {
        public ProtoAdapter_HotspotAnchorStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, HotspotAnchorStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HotspotAnchorStruct hotspotAnchorStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(hotspotAnchorStruct.sentenceId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, hotspotAnchorStruct.sentence) + UrlModel.ADAPTER.encodedSizeWithTag(3, hotspotAnchorStruct.icon) + protoAdapter.encodedSizeWithTag(4, hotspotAnchorStruct.hint) + protoAdapter.encodedSizeWithTag(5, hotspotAnchorStruct.text) + protoAdapter.encodedSizeWithTag(6, hotspotAnchorStruct.schema) + protoAdapter.encodedSizeWithTag(7, hotspotAnchorStruct.extra) + protoAdapter.encodedSizeWithTag(8, hotspotAnchorStruct.logExtra) + protoAdapter.encodedSizeWithTag(9, hotspotAnchorStruct.dataSource) + hotspotAnchorStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HotspotAnchorStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.sentence_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.sentence(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.hint(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.log_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.data_source(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, HotspotAnchorStruct hotspotAnchorStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(hotspotAnchorStruct.sentenceId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, hotspotAnchorStruct.sentence);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, hotspotAnchorStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 4, hotspotAnchorStruct.hint);
            protoAdapter.encodeWithTag(protoWriter, 5, hotspotAnchorStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 6, hotspotAnchorStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 7, hotspotAnchorStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 8, hotspotAnchorStruct.logExtra);
            protoAdapter.encodeWithTag(protoWriter, 9, hotspotAnchorStruct.dataSource);
            protoWriter.writeBytes(hotspotAnchorStruct.unknownFields());
        }
    }

    public HotspotAnchorStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<HotspotAnchorStruct, Builder> {
        public String data_source;
        public String extra;
        public String hint;
        public UrlModel icon;
        public String log_extra;
        public String schema;
        public String sentence;
        public long sentence_id;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public HotspotAnchorStruct build() {
            return new HotspotAnchorStruct(Long.valueOf(this.sentence_id), this.sentence, this.icon, this.hint, this.text, this.schema, this.extra, this.log_extra, this.data_source, buildUnknownFields());
        }

        public Builder data_source(String str) {
            this.data_source = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder hint(String str) {
            this.hint = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder log_extra(String str) {
            this.log_extra = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder sentence(String str) {
            this.sentence = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder sentence_id(Long l) {
            if (l == null) {
                return this;
            }
            this.sentence_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.sentence_id = this.sentenceId;
        builder.sentence = this.sentence;
        builder.icon = this.icon;
        builder.hint = this.hint;
        builder.text = this.text;
        builder.schema = this.schema;
        builder.extra = this.extra;
        builder.log_extra = this.logExtra;
        builder.data_source = this.dataSource;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.sentenceId), this.sentence, this.icon, this.hint, this.text, this.schema, this.extra, this.logExtra, this.dataSource);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", sentence_id=");
        sb.append(this.sentenceId);
        if (this.sentence != null) {
            sb.append(", sentence=");
            sb.append(this.sentence);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.hint != null) {
            sb.append(", hint=");
            sb.append(this.hint);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.logExtra != null) {
            sb.append(", log_extra=");
            sb.append(this.logExtra);
        }
        if (this.dataSource != null) {
            sb.append(", data_source=");
            sb.append(this.dataSource);
        }
        sb.replace(0, 2, "HotspotAnchorStruct{");
        sb.append('}');
        return sb.toString();
    }

    public HotspotAnchorStruct(Parcel parcel) {
        super(parcel);
        this.sentenceId = parcel.readLong();
        this.sentence = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.hint = parcel.readString();
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.extra = parcel.readString();
        this.logExtra = parcel.readString();
        this.dataSource = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HotspotAnchorStruct)) {
            return false;
        }
        HotspotAnchorStruct hotspotAnchorStruct = (HotspotAnchorStruct) obj;
        if (unknownFields().equals(hotspotAnchorStruct.unknownFields()) && Internal.equals(Long.valueOf(this.sentenceId), Long.valueOf(hotspotAnchorStruct.sentenceId)) && Internal.equals(this.sentence, hotspotAnchorStruct.sentence) && Internal.equals(this.icon, hotspotAnchorStruct.icon) && Internal.equals(this.hint, hotspotAnchorStruct.hint) && Internal.equals(this.text, hotspotAnchorStruct.text) && Internal.equals(this.schema, hotspotAnchorStruct.schema) && Internal.equals(this.extra, hotspotAnchorStruct.extra) && Internal.equals(this.logExtra, hotspotAnchorStruct.logExtra) && Internal.equals(this.dataSource, hotspotAnchorStruct.dataSource)) {
            return true;
        }
        return false;
    }

    public HotspotAnchorStruct(Long l, String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7) {
        this(l, str, urlModel, str2, str3, str4, str5, str6, str7, ByteString.EMPTY);
    }

    public HotspotAnchorStruct(Long l, String str, UrlModel urlModel, String str2, String str3, String str4, String str5, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sentenceId = l.longValue();
        this.sentence = str;
        this.icon = urlModel;
        this.hint = str2;
        this.text = str3;
        this.schema = str4;
        this.extra = str5;
        this.logExtra = str6;
        this.dataSource = str7;
    }
}
