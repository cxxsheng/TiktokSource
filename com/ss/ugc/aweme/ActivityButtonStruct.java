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
public final class ActivityButtonStruct extends Message<ActivityButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String color;

    @SerializedName("label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String label;
    public static final Parcelable.Creator<ActivityButtonStruct> CREATOR = new C445510HSg(ActivityButtonStruct.class);
    public static final ProtoAdapter<ActivityButtonStruct> ADAPTER = new ProtoAdapter_ActivityButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.label);
        parcel.writeString(this.color);
    }

    public static final class ProtoAdapter_ActivityButtonStruct extends ProtoAdapter<ActivityButtonStruct> {
        public ProtoAdapter_ActivityButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ActivityButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ActivityButtonStruct activityButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, activityButtonStruct.label) + protoAdapter.encodedSizeWithTag(2, activityButtonStruct.color) + activityButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ActivityButtonStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.color(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.label(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ActivityButtonStruct activityButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, activityButtonStruct.label);
            protoAdapter.encodeWithTag(protoWriter, 2, activityButtonStruct.color);
            protoWriter.writeBytes(activityButtonStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ActivityButtonStruct, Builder> {
        public String color;
        public String label;

        @Override // com.squareup.wire.Message.Builder
        public ActivityButtonStruct build() {
            return new ActivityButtonStruct(this.label, this.color, buildUnknownFields());
        }

        public Builder color(String str) {
            this.color = str;
            return this;
        }

        public Builder label(String str) {
            this.label = str;
            return this;
        }
    }

    public ActivityButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.label = this.label;
        builder.color = this.color;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.label, this.color);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.label != null) {
            sb.append(", label=");
            sb.append(this.label);
        }
        if (this.color != null) {
            sb.append(", color=");
            sb.append(this.color);
        }
        sb.replace(0, 2, "ActivityButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ActivityButtonStruct(Parcel parcel) {
        super(parcel);
        this.label = parcel.readString();
        this.color = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActivityButtonStruct)) {
            return false;
        }
        ActivityButtonStruct activityButtonStruct = (ActivityButtonStruct) obj;
        if (unknownFields().equals(activityButtonStruct.unknownFields()) && Internal.equals(this.label, activityButtonStruct.label) && Internal.equals(this.color, activityButtonStruct.color)) {
            return true;
        }
        return false;
    }

    public ActivityButtonStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public ActivityButtonStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = str;
        this.color = str2;
    }
}
