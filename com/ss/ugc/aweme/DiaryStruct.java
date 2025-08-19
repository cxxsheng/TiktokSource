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

/* loaded from: classes37.dex */
public final class DiaryStruct extends Message<DiaryStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String desc;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel icon;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int id;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String name;
    public static final Parcelable.Creator<DiaryStruct> CREATOR = new C445510HSg(DiaryStruct.class);
    public static final ProtoAdapter<DiaryStruct> ADAPTER = new ProtoAdapter_DiaryStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.desc);
        parcel.writeParcelable(this.icon, i);
    }

    public static final class ProtoAdapter_DiaryStruct extends ProtoAdapter<DiaryStruct> {
        public ProtoAdapter_DiaryStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, DiaryStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DiaryStruct diaryStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(diaryStruct.id));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, diaryStruct.name) + protoAdapter.encodedSizeWithTag(3, diaryStruct.desc) + UrlModel.ADAPTER.encodedSizeWithTag(4, diaryStruct.icon) + diaryStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DiaryStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.icon(UrlModel.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DiaryStruct diaryStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(diaryStruct.id));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, diaryStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 3, diaryStruct.desc);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, diaryStruct.icon);
            protoWriter.writeBytes(diaryStruct.unknownFields());
        }
    }

    public DiaryStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DiaryStruct, Builder> {
        public String desc;
        public UrlModel icon;
        public int id;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public DiaryStruct build() {
            return new DiaryStruct(Integer.valueOf(this.id), this.name, this.desc, this.icon, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder icon(UrlModel urlModel) {
            this.icon = urlModel;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder id(Integer num) {
            if (num == null) {
                return this;
            }
            this.id = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.name = this.name;
        builder.desc = this.desc;
        builder.icon = this.icon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.id), this.name, this.desc, this.icon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=");
        sb.append(this.id);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.replace(0, 2, "DiaryStruct{");
        sb.append('}');
        return sb.toString();
    }

    public DiaryStruct(Parcel parcel) {
        super(parcel);
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.desc = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiaryStruct)) {
            return false;
        }
        DiaryStruct diaryStruct = (DiaryStruct) obj;
        if (unknownFields().equals(diaryStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.id), Integer.valueOf(diaryStruct.id)) && Internal.equals(this.name, diaryStruct.name) && Internal.equals(this.desc, diaryStruct.desc) && Internal.equals(this.icon, diaryStruct.icon)) {
            return true;
        }
        return false;
    }

    public DiaryStruct(Integer num, String str, String str2, UrlModel urlModel) {
        this(num, str, str2, urlModel, ByteString.EMPTY);
    }

    public DiaryStruct(Integer num, String str, String str2, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = num.intValue();
        this.name = str;
        this.desc = str2;
        this.icon = urlModel;
    }
}
