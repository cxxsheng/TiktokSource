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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FromNearbyBarStruct extends Message<FromNearbyBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public String extra;

    @SerializedName("frequency_limit")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int frequencyLimit;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("report_values")
    @WireField(adapter = "com.ss.ugc.aweme.NameValuePair#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public List<NameValuePair> reportValues;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String schema;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String text;
    public static final Parcelable.Creator<FromNearbyBarStruct> CREATOR = new C445510HSg(FromNearbyBarStruct.class);
    public static final ProtoAdapter<FromNearbyBarStruct> ADAPTER = new ProtoAdapter_FromNearbyBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.text);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.schema);
        parcel.writeInt(this.frequencyLimit);
        parcel.writeTypedList(this.reportValues);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_FromNearbyBarStruct extends ProtoAdapter<FromNearbyBarStruct> {
        public ProtoAdapter_FromNearbyBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FromNearbyBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FromNearbyBarStruct fromNearbyBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, fromNearbyBarStruct.id) + protoAdapter.encodedSizeWithTag(2, fromNearbyBarStruct.text) + UrlModel.ADAPTER.encodedSizeWithTag(3, fromNearbyBarStruct.icon) + protoAdapter.encodedSizeWithTag(4, fromNearbyBarStruct.schema) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(fromNearbyBarStruct.frequencyLimit)) + NameValuePair.ADAPTER.asRepeated().encodedSizeWithTag(6, fromNearbyBarStruct.reportValues) + protoAdapter.encodedSizeWithTag(100, fromNearbyBarStruct.extra) + fromNearbyBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FromNearbyBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 100) {
                        switch (iNextTag) {
                            case 1:
                                builder.id(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 2:
                                builder.text(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 3:
                                builder.icon(UrlModel.ADAPTER.decode(protoReader));
                                break;
                            case 4:
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                                break;
                            case 5:
                                builder.frequency_limit(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 6:
                                builder.report_values.add(NameValuePair.ADAPTER.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FromNearbyBarStruct fromNearbyBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, fromNearbyBarStruct.id);
            protoAdapter.encodeWithTag(protoWriter, 2, fromNearbyBarStruct.text);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, fromNearbyBarStruct.icon);
            protoAdapter.encodeWithTag(protoWriter, 4, fromNearbyBarStruct.schema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(fromNearbyBarStruct.frequencyLimit));
            NameValuePair.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, fromNearbyBarStruct.reportValues);
            protoAdapter.encodeWithTag(protoWriter, 100, fromNearbyBarStruct.extra);
            protoWriter.writeBytes(fromNearbyBarStruct.unknownFields());
        }
    }

    public FromNearbyBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FromNearbyBarStruct, Builder> {
        public String extra;
        public int frequency_limit;
        public UrlModel icon;
        public String id;
        public List<NameValuePair> report_values = Internal.newMutableList();
        public String schema;
        public String text;

        @Override // com.squareup.wire.Message.Builder
        public FromNearbyBarStruct build() {
            return new FromNearbyBarStruct(this.id, this.text, this.icon, this.schema, Integer.valueOf(this.frequency_limit), this.report_values, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder report_values(List<NameValuePair> list) {
            Internal.checkElementsNotNull(list);
            this.report_values = list;
            return this;
        }

        public Builder frequency_limit(Integer num) {
            if (num == null) {
                return this;
            }
            this.frequency_limit = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.text, this.icon, this.schema, Integer.valueOf(this.frequencyLimit), this.reportValues, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.text = this.text;
        builder.icon = this.icon;
        builder.schema = this.schema;
        builder.frequency_limit = this.frequencyLimit;
        builder.report_values = Internal.copyOf("reportValues", this.reportValues);
        builder.extra = this.extra;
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
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.append(", frequency_limit=");
        sb.append(this.frequencyLimit);
        List<NameValuePair> list = this.reportValues;
        if (list != null && !list.isEmpty()) {
            sb.append(", report_values=");
            sb.append(this.reportValues);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "FromNearbyBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FromNearbyBarStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.text = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.schema = parcel.readString();
        this.frequencyLimit = parcel.readInt();
        this.reportValues = parcel.createTypedArrayList(NameValuePair.CREATOR);
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FromNearbyBarStruct)) {
            return false;
        }
        FromNearbyBarStruct fromNearbyBarStruct = (FromNearbyBarStruct) obj;
        if (unknownFields().equals(fromNearbyBarStruct.unknownFields()) && Internal.equals(this.id, fromNearbyBarStruct.id) && Internal.equals(this.text, fromNearbyBarStruct.text) && Internal.equals(this.icon, fromNearbyBarStruct.icon) && Internal.equals(this.schema, fromNearbyBarStruct.schema) && Internal.equals(Integer.valueOf(this.frequencyLimit), Integer.valueOf(fromNearbyBarStruct.frequencyLimit)) && Internal.equals(this.reportValues, fromNearbyBarStruct.reportValues) && Internal.equals(this.extra, fromNearbyBarStruct.extra)) {
            return true;
        }
        return false;
    }

    public FromNearbyBarStruct(String str, String str2, UrlModel urlModel, String str3, Integer num, List<NameValuePair> list, String str4) {
        this(str, str2, urlModel, str3, num, list, str4, ByteString.EMPTY);
    }

    public FromNearbyBarStruct(String str, String str2, UrlModel urlModel, String str3, Integer num, List<NameValuePair> list, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.text = str2;
        this.icon = urlModel;
        this.schema = str3;
        this.frequencyLimit = num.intValue();
        this.reportValues = Internal.immutableCopyOf("reportValues", list);
        this.extra = str4;
    }
}
