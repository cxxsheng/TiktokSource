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
public final class FamiliarActivityStruct extends Message<FamiliarActivityStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("activity_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String activityId;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long endTime;

    @SerializedName("follow_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String followText;

    @SerializedName("followed_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String followedText;

    @SerializedName("followed_toast")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String followedToast;

    @SerializedName("schema_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schemaUrl;

    @SerializedName("show_activity_btn")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean showActivityBtn;
    public static final Parcelable.Creator<FamiliarActivityStruct> CREATOR = new C445510HSg(FamiliarActivityStruct.class);
    public static final ProtoAdapter<FamiliarActivityStruct> ADAPTER = new ProtoAdapter_FamiliarActivityStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.activityId);
        parcel.writeByte(this.showActivityBtn ? (byte) 1 : (byte) 0);
        parcel.writeString(this.schemaUrl);
        parcel.writeString(this.followText);
        parcel.writeString(this.followedText);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.followedToast);
    }

    public static final class ProtoAdapter_FamiliarActivityStruct extends ProtoAdapter<FamiliarActivityStruct> {
        public ProtoAdapter_FamiliarActivityStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FamiliarActivityStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FamiliarActivityStruct familiarActivityStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, familiarActivityStruct.activityId) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(familiarActivityStruct.showActivityBtn)) + protoAdapter.encodedSizeWithTag(3, familiarActivityStruct.schemaUrl) + protoAdapter.encodedSizeWithTag(4, familiarActivityStruct.followText) + protoAdapter.encodedSizeWithTag(5, familiarActivityStruct.followedText) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(familiarActivityStruct.endTime)) + protoAdapter.encodedSizeWithTag(7, familiarActivityStruct.followedToast) + familiarActivityStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FamiliarActivityStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.activity_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.show_activity_btn(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.schema_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.follow_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.followed_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.followed_toast(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FamiliarActivityStruct familiarActivityStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, familiarActivityStruct.activityId);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(familiarActivityStruct.showActivityBtn));
            protoAdapter.encodeWithTag(protoWriter, 3, familiarActivityStruct.schemaUrl);
            protoAdapter.encodeWithTag(protoWriter, 4, familiarActivityStruct.followText);
            protoAdapter.encodeWithTag(protoWriter, 5, familiarActivityStruct.followedText);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(familiarActivityStruct.endTime));
            protoAdapter.encodeWithTag(protoWriter, 7, familiarActivityStruct.followedToast);
            protoWriter.writeBytes(familiarActivityStruct.unknownFields());
        }
    }

    public FamiliarActivityStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FamiliarActivityStruct, Builder> {
        public String activity_id;
        public long end_time;
        public String follow_text;
        public String followed_text;
        public String followed_toast;
        public String schema_url;
        public boolean show_activity_btn;

        @Override // com.squareup.wire.Message.Builder
        public FamiliarActivityStruct build() {
            return new FamiliarActivityStruct(this.activity_id, Boolean.valueOf(this.show_activity_btn), this.schema_url, this.follow_text, this.followed_text, Long.valueOf(this.end_time), this.followed_toast, buildUnknownFields());
        }

        public Builder activity_id(String str) {
            this.activity_id = str;
            return this;
        }

        public Builder follow_text(String str) {
            this.follow_text = str;
            return this;
        }

        public Builder followed_text(String str) {
            this.followed_text = str;
            return this;
        }

        public Builder followed_toast(String str) {
            this.followed_toast = str;
            return this;
        }

        public Builder schema_url(String str) {
            this.schema_url = str;
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder show_activity_btn(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_activity_btn = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.activity_id = this.activityId;
        builder.show_activity_btn = this.showActivityBtn;
        builder.schema_url = this.schemaUrl;
        builder.follow_text = this.followText;
        builder.followed_text = this.followedText;
        builder.end_time = this.endTime;
        builder.followed_toast = this.followedToast;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.activityId, Boolean.valueOf(this.showActivityBtn), this.schemaUrl, this.followText, this.followedText, Long.valueOf(this.endTime), this.followedToast);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.activityId != null) {
            sb.append(", activity_id=");
            sb.append(this.activityId);
        }
        sb.append(", show_activity_btn=");
        sb.append(this.showActivityBtn);
        if (this.schemaUrl != null) {
            sb.append(", schema_url=");
            sb.append(this.schemaUrl);
        }
        if (this.followText != null) {
            sb.append(", follow_text=");
            sb.append(this.followText);
        }
        if (this.followedText != null) {
            sb.append(", followed_text=");
            sb.append(this.followedText);
        }
        sb.append(", end_time=");
        sb.append(this.endTime);
        if (this.followedToast != null) {
            sb.append(", followed_toast=");
            sb.append(this.followedToast);
        }
        sb.replace(0, 2, "FamiliarActivityStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FamiliarActivityStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.activityId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showActivityBtn = z;
        this.schemaUrl = parcel.readString();
        this.followText = parcel.readString();
        this.followedText = parcel.readString();
        this.endTime = parcel.readLong();
        this.followedToast = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FamiliarActivityStruct)) {
            return false;
        }
        FamiliarActivityStruct familiarActivityStruct = (FamiliarActivityStruct) obj;
        if (unknownFields().equals(familiarActivityStruct.unknownFields()) && Internal.equals(this.activityId, familiarActivityStruct.activityId) && Internal.equals(Boolean.valueOf(this.showActivityBtn), Boolean.valueOf(familiarActivityStruct.showActivityBtn)) && Internal.equals(this.schemaUrl, familiarActivityStruct.schemaUrl) && Internal.equals(this.followText, familiarActivityStruct.followText) && Internal.equals(this.followedText, familiarActivityStruct.followedText) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(familiarActivityStruct.endTime)) && Internal.equals(this.followedToast, familiarActivityStruct.followedToast)) {
            return true;
        }
        return false;
    }

    public FamiliarActivityStruct(String str, Boolean bool, String str2, String str3, String str4, Long l, String str5) {
        this(str, bool, str2, str3, str4, l, str5, ByteString.EMPTY);
    }

    public FamiliarActivityStruct(String str, Boolean bool, String str2, String str3, String str4, Long l, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.activityId = str;
        this.showActivityBtn = bool.booleanValue();
        this.schemaUrl = str2;
        this.followText = str3;
        this.followedText = str4;
        this.endTime = l.longValue();
        this.followedToast = str5;
    }
}
