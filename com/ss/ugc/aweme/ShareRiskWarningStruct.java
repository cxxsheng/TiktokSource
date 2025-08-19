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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ShareRiskWarningStruct extends Message<ShareRiskWarningStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("params")
    @WireField(adapter = "com.ss.ugc.aweme.ShareRiskWarningParamStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<ShareRiskWarningParamStruct> params;

    @SerializedName("remind_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String remindType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String title;
    public static final Parcelable.Creator<ShareRiskWarningStruct> CREATOR = new C445510HSg(ShareRiskWarningStruct.class);
    public static final ProtoAdapter<ShareRiskWarningStruct> ADAPTER = new ProtoAdapter_ShareRiskWarningStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.remindType);
        parcel.writeTypedList(this.params);
    }

    public static final class ProtoAdapter_ShareRiskWarningStruct extends ProtoAdapter<ShareRiskWarningStruct> {
        public ProtoAdapter_ShareRiskWarningStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ShareRiskWarningStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ShareRiskWarningStruct shareRiskWarningStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, shareRiskWarningStruct.title) + protoAdapter.encodedSizeWithTag(2, shareRiskWarningStruct.remindType) + ShareRiskWarningParamStruct.ADAPTER.asRepeated().encodedSizeWithTag(3, shareRiskWarningStruct.params) + shareRiskWarningStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ShareRiskWarningStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.params.add(ShareRiskWarningParamStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.remind_type(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ShareRiskWarningStruct shareRiskWarningStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, shareRiskWarningStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 2, shareRiskWarningStruct.remindType);
            ShareRiskWarningParamStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, shareRiskWarningStruct.params);
            protoWriter.writeBytes(shareRiskWarningStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ShareRiskWarningStruct, Builder> {
        public List<ShareRiskWarningParamStruct> params = Internal.newMutableList();
        public String remind_type;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public ShareRiskWarningStruct build() {
            return new ShareRiskWarningStruct(this.title, this.remind_type, this.params, buildUnknownFields());
        }

        public Builder remind_type(String str) {
            this.remind_type = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder params(List<ShareRiskWarningParamStruct> list) {
            Internal.checkElementsNotNull(list);
            this.params = list;
            return this;
        }
    }

    public ShareRiskWarningStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.remind_type = this.remindType;
        builder.params = Internal.copyOf("params", this.params);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.remindType, this.params);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.remindType != null) {
            sb.append(", remind_type=");
            sb.append(this.remindType);
        }
        List<ShareRiskWarningParamStruct> list = this.params;
        if (list != null && !list.isEmpty()) {
            sb.append(", params=");
            sb.append(this.params);
        }
        sb.replace(0, 2, "ShareRiskWarningStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ShareRiskWarningStruct(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.remindType = parcel.readString();
        this.params = parcel.createTypedArrayList(ShareRiskWarningParamStruct.CREATOR);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ShareRiskWarningStruct)) {
            return false;
        }
        ShareRiskWarningStruct shareRiskWarningStruct = (ShareRiskWarningStruct) obj;
        if (unknownFields().equals(shareRiskWarningStruct.unknownFields()) && Internal.equals(this.title, shareRiskWarningStruct.title) && Internal.equals(this.remindType, shareRiskWarningStruct.remindType) && Internal.equals(this.params, shareRiskWarningStruct.params)) {
            return true;
        }
        return false;
    }

    public ShareRiskWarningStruct(String str, String str2, List<ShareRiskWarningParamStruct> list) {
        this(str, str2, list, ByteString.EMPTY);
    }

    public ShareRiskWarningStruct(String str, String str2, List<ShareRiskWarningParamStruct> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.remindType = str2;
        this.params = Internal.immutableCopyOf("params", list);
    }
}
