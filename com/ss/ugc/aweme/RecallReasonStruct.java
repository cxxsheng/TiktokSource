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
public final class RecallReasonStruct extends Message<RecallReasonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String bgColor;

    @SerializedName("dark_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String darkUrl;

    @SerializedName("play_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long playProgress;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String text;

    @SerializedName("text_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String textColor;

    @SerializedName("text_suffix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String textSuffix;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String type;

    @SerializedName("url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String url;
    public static final Parcelable.Creator<RecallReasonStruct> CREATOR = new C445510HSg(RecallReasonStruct.class);
    public static final ProtoAdapter<RecallReasonStruct> ADAPTER = new ProtoAdapter_RecallReasonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.text);
        parcel.writeString(this.url);
        parcel.writeString(this.bgColor);
        parcel.writeString(this.textColor);
        parcel.writeString(this.type);
        parcel.writeLong(this.playProgress);
        parcel.writeString(this.darkUrl);
        parcel.writeString(this.textSuffix);
    }

    public static final class ProtoAdapter_RecallReasonStruct extends ProtoAdapter<RecallReasonStruct> {
        public ProtoAdapter_RecallReasonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, RecallReasonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(RecallReasonStruct recallReasonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, recallReasonStruct.text) + protoAdapter.encodedSizeWithTag(2, recallReasonStruct.url) + protoAdapter.encodedSizeWithTag(3, recallReasonStruct.bgColor) + protoAdapter.encodedSizeWithTag(4, recallReasonStruct.textColor) + protoAdapter.encodedSizeWithTag(5, recallReasonStruct.type) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(recallReasonStruct.playProgress)) + protoAdapter.encodedSizeWithTag(7, recallReasonStruct.darkUrl) + protoAdapter.encodedSizeWithTag(8, recallReasonStruct.textSuffix) + recallReasonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public RecallReasonStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.text_color(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.play_progress(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.dark_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.text_suffix(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, RecallReasonStruct recallReasonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, recallReasonStruct.text);
            protoAdapter.encodeWithTag(protoWriter, 2, recallReasonStruct.url);
            protoAdapter.encodeWithTag(protoWriter, 3, recallReasonStruct.bgColor);
            protoAdapter.encodeWithTag(protoWriter, 4, recallReasonStruct.textColor);
            protoAdapter.encodeWithTag(protoWriter, 5, recallReasonStruct.type);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(recallReasonStruct.playProgress));
            protoAdapter.encodeWithTag(protoWriter, 7, recallReasonStruct.darkUrl);
            protoAdapter.encodeWithTag(protoWriter, 8, recallReasonStruct.textSuffix);
            protoWriter.writeBytes(recallReasonStruct.unknownFields());
        }
    }

    public RecallReasonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<RecallReasonStruct, Builder> {
        public String bg_color;
        public String dark_url;
        public long play_progress;
        public String text;
        public String text_color;
        public String text_suffix;
        public String type;
        public String url;

        @Override // com.squareup.wire.Message.Builder
        public RecallReasonStruct build() {
            return new RecallReasonStruct(this.text, this.url, this.bg_color, this.text_color, this.type, Long.valueOf(this.play_progress), this.dark_url, this.text_suffix, buildUnknownFields());
        }

        public Builder bg_color(String str) {
            this.bg_color = str;
            return this;
        }

        public Builder dark_url(String str) {
            this.dark_url = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder text_color(String str) {
            this.text_color = str;
            return this;
        }

        public Builder text_suffix(String str) {
            this.text_suffix = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder play_progress(Long l) {
            if (l == null) {
                return this;
            }
            this.play_progress = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.url = this.url;
        builder.bg_color = this.bgColor;
        builder.text_color = this.textColor;
        builder.type = this.type;
        builder.play_progress = this.playProgress;
        builder.dark_url = this.darkUrl;
        builder.text_suffix = this.textSuffix;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.url, this.bgColor, this.textColor, this.type, Long.valueOf(this.playProgress), this.darkUrl, this.textSuffix);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        if (this.bgColor != null) {
            sb.append(", bg_color=");
            sb.append(this.bgColor);
        }
        if (this.textColor != null) {
            sb.append(", text_color=");
            sb.append(this.textColor);
        }
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        sb.append(", play_progress=");
        sb.append(this.playProgress);
        if (this.darkUrl != null) {
            sb.append(", dark_url=");
            sb.append(this.darkUrl);
        }
        if (this.textSuffix != null) {
            sb.append(", text_suffix=");
            sb.append(this.textSuffix);
        }
        sb.replace(0, 2, "RecallReasonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public RecallReasonStruct(Parcel parcel) {
        super(parcel);
        this.text = parcel.readString();
        this.url = parcel.readString();
        this.bgColor = parcel.readString();
        this.textColor = parcel.readString();
        this.type = parcel.readString();
        this.playProgress = parcel.readLong();
        this.darkUrl = parcel.readString();
        this.textSuffix = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecallReasonStruct)) {
            return false;
        }
        RecallReasonStruct recallReasonStruct = (RecallReasonStruct) obj;
        if (unknownFields().equals(recallReasonStruct.unknownFields()) && Internal.equals(this.text, recallReasonStruct.text) && Internal.equals(this.url, recallReasonStruct.url) && Internal.equals(this.bgColor, recallReasonStruct.bgColor) && Internal.equals(this.textColor, recallReasonStruct.textColor) && Internal.equals(this.type, recallReasonStruct.type) && Internal.equals(Long.valueOf(this.playProgress), Long.valueOf(recallReasonStruct.playProgress)) && Internal.equals(this.darkUrl, recallReasonStruct.darkUrl) && Internal.equals(this.textSuffix, recallReasonStruct.textSuffix)) {
            return true;
        }
        return false;
    }

    public RecallReasonStruct(String str, String str2, String str3, String str4, String str5, Long l, String str6, String str7) {
        this(str, str2, str3, str4, str5, l, str6, str7, ByteString.EMPTY);
    }

    public RecallReasonStruct(String str, String str2, String str3, String str4, String str5, Long l, String str6, String str7, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.url = str2;
        this.bgColor = str3;
        this.textColor = str4;
        this.type = str5;
        this.playProgress = l.longValue();
        this.darkUrl = str6;
        this.textSuffix = str7;
    }
}
