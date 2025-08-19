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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class SicilyCarouselBarInfoStruct extends Message<SicilyCarouselBarInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String extra;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.ugc.aweme.HeadIconStruct#ADAPTER", tag = 10)
    public HeadIconStruct icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("main_content")
    @WireField(adapter = "com.ss.ugc.aweme.MainContentStruct#ADAPTER", tag = 5)
    public MainContentStruct mainContent;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;

    @SerializedName("tracer_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String tracerInfo;
    public static final Parcelable.Creator<SicilyCarouselBarInfoStruct> CREATOR = new C445510HSg(SicilyCarouselBarInfoStruct.class);
    public static final ProtoAdapter<SicilyCarouselBarInfoStruct> ADAPTER = new ProtoAdapter_SicilyCarouselBarInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.mainContent, i);
        parcel.writeString(this.extra);
        parcel.writeString(this.tracerInfo);
        parcel.writeParcelable(this.icon, i);
    }

    public static final class ProtoAdapter_SicilyCarouselBarInfoStruct extends ProtoAdapter<SicilyCarouselBarInfoStruct> {
        public ProtoAdapter_SicilyCarouselBarInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SicilyCarouselBarInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, sicilyCarouselBarInfoStruct.id) + protoAdapter.encodedSizeWithTag(2, sicilyCarouselBarInfoStruct.schema) + MainContentStruct.ADAPTER.encodedSizeWithTag(5, sicilyCarouselBarInfoStruct.mainContent) + protoAdapter.encodedSizeWithTag(8, sicilyCarouselBarInfoStruct.extra) + protoAdapter.encodedSizeWithTag(9, sicilyCarouselBarInfoStruct.tracerInfo) + HeadIconStruct.ADAPTER.encodedSizeWithTag(10, sicilyCarouselBarInfoStruct.icon) + sicilyCarouselBarInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SicilyCarouselBarInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 5) {
                                switch (iNextTag) {
                                    case 8:
                                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 9:
                                        builder.tracer_info(ProtoAdapter.STRING.decode(protoReader));
                                        break;
                                    case 10:
                                        builder.icon(HeadIconStruct.ADAPTER.decode(protoReader));
                                        break;
                                    default:
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        break;
                                }
                            } else {
                                builder.main_content(MainContentStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, sicilyCarouselBarInfoStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, sicilyCarouselBarInfoStruct.schema);
            MainContentStruct.ADAPTER.encodeWithTag(protoWriter, 5, sicilyCarouselBarInfoStruct.mainContent);
            protoAdapter.encodeWithTag(protoWriter, 8, sicilyCarouselBarInfoStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 9, sicilyCarouselBarInfoStruct.tracerInfo);
            HeadIconStruct.ADAPTER.encodeWithTag(protoWriter, 10, sicilyCarouselBarInfoStruct.icon);
            protoWriter.writeBytes(sicilyCarouselBarInfoStruct.unknownFields());
        }
    }

    public SicilyCarouselBarInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SicilyCarouselBarInfoStruct, Builder> {
        public String extra;
        public HeadIconStruct icon;
        public String id;
        public MainContentStruct main_content;
        public String schema;
        public String tracer_info;

        @Override // com.squareup.wire.Message.Builder
        public SicilyCarouselBarInfoStruct build() {
            return new SicilyCarouselBarInfoStruct(this.id, this.schema, this.main_content, this.extra, this.tracer_info, this.icon, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon(HeadIconStruct headIconStruct) {
            this.icon = headIconStruct;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder main_content(MainContentStruct mainContentStruct) {
            this.main_content = mainContentStruct;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder tracer_info(String str) {
            this.tracer_info = str;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.schema, this.mainContent, this.extra, this.tracerInfo, this.icon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.schema = this.schema;
        builder.main_content = this.mainContent;
        builder.extra = this.extra;
        builder.tracer_info = this.tracerInfo;
        builder.icon = this.icon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.mainContent != null) {
            sb.append(", main_content=");
            sb.append(this.mainContent);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.tracerInfo != null) {
            sb.append(", tracer_info=");
            sb.append(this.tracerInfo);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.replace(0, 2, "SicilyCarouselBarInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SicilyCarouselBarInfoStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.schema = parcel.readString();
        this.mainContent = (MainContentStruct) parcel.readParcelable(MainContentStruct.class.getClassLoader());
        this.extra = parcel.readString();
        this.tracerInfo = parcel.readString();
        this.icon = (HeadIconStruct) parcel.readParcelable(HeadIconStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SicilyCarouselBarInfoStruct)) {
            return false;
        }
        SicilyCarouselBarInfoStruct sicilyCarouselBarInfoStruct = (SicilyCarouselBarInfoStruct) obj;
        if (unknownFields().equals(sicilyCarouselBarInfoStruct.unknownFields()) && Internal.equals(this.id, sicilyCarouselBarInfoStruct.id) && Internal.equals(this.schema, sicilyCarouselBarInfoStruct.schema) && Internal.equals(this.mainContent, sicilyCarouselBarInfoStruct.mainContent) && Internal.equals(this.extra, sicilyCarouselBarInfoStruct.extra) && Internal.equals(this.tracerInfo, sicilyCarouselBarInfoStruct.tracerInfo) && Internal.equals(this.icon, sicilyCarouselBarInfoStruct.icon)) {
            return true;
        }
        return false;
    }

    public SicilyCarouselBarInfoStruct(String str, String str2, MainContentStruct mainContentStruct, String str3, String str4, HeadIconStruct headIconStruct) {
        this(str, str2, mainContentStruct, str3, str4, headIconStruct, ByteString.EMPTY);
    }

    public SicilyCarouselBarInfoStruct(String str, String str2, MainContentStruct mainContentStruct, String str3, String str4, HeadIconStruct headIconStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.schema = str2;
        this.mainContent = mainContentStruct;
        this.extra = str3;
        this.tracerInfo = str4;
        this.icon = headIconStruct;
    }
}
