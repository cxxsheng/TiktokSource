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
public final class DislikeDynamicReasonList extends Message<DislikeDynamicReasonList, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String extra;

    @SerializedName("reason_list")
    @WireField(adapter = "com.ss.ugc.aweme.DislikeDynamicReasonInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public List<DislikeDynamicReasonInfo> reasonList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String title;
    public static final Parcelable.Creator<DislikeDynamicReasonList> CREATOR = new C445510HSg(DislikeDynamicReasonList.class);
    public static final ProtoAdapter<DislikeDynamicReasonList> ADAPTER = new ProtoAdapter_DislikeDynamicReasonList();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeTypedList(this.reasonList);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_DislikeDynamicReasonList extends ProtoAdapter<DislikeDynamicReasonList> {
        public ProtoAdapter_DislikeDynamicReasonList() {
            super(FieldEncoding.LENGTH_DELIMITED, DislikeDynamicReasonList.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DislikeDynamicReasonList dislikeDynamicReasonList) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, dislikeDynamicReasonList.title) + DislikeDynamicReasonInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, dislikeDynamicReasonList.reasonList) + protoAdapter.encodedSizeWithTag(3, dislikeDynamicReasonList.extra) + dislikeDynamicReasonList.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DislikeDynamicReasonList decode(ProtoReader protoReader) {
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
                                builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.reason_list.add(DislikeDynamicReasonInfo.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, DislikeDynamicReasonList dislikeDynamicReasonList) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, dislikeDynamicReasonList.title);
            DislikeDynamicReasonInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, dislikeDynamicReasonList.reasonList);
            protoAdapter.encodeWithTag(protoWriter, 3, dislikeDynamicReasonList.extra);
            protoWriter.writeBytes(dislikeDynamicReasonList.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DislikeDynamicReasonList, Builder> {
        public String extra;
        public List<DislikeDynamicReasonInfo> reason_list = Internal.newMutableList();
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public DislikeDynamicReasonList build() {
            return new DislikeDynamicReasonList(this.title, this.reason_list, this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder reason_list(List<DislikeDynamicReasonInfo> list) {
            Internal.checkElementsNotNull(list);
            this.reason_list = list;
            return this;
        }
    }

    public DislikeDynamicReasonList() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.reason_list = Internal.copyOf("reasonList", this.reasonList);
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.reasonList, this.extra);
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
        List<DislikeDynamicReasonInfo> list = this.reasonList;
        if (list != null && !list.isEmpty()) {
            sb.append(", reason_list=");
            sb.append(this.reasonList);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "DislikeDynamicReasonList{");
        sb.append('}');
        return sb.toString();
    }

    public DislikeDynamicReasonList(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.reasonList = parcel.createTypedArrayList(DislikeDynamicReasonInfo.CREATOR);
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DislikeDynamicReasonList)) {
            return false;
        }
        DislikeDynamicReasonList dislikeDynamicReasonList = (DislikeDynamicReasonList) obj;
        if (unknownFields().equals(dislikeDynamicReasonList.unknownFields()) && Internal.equals(this.title, dislikeDynamicReasonList.title) && Internal.equals(this.reasonList, dislikeDynamicReasonList.reasonList) && Internal.equals(this.extra, dislikeDynamicReasonList.extra)) {
            return true;
        }
        return false;
    }

    public DislikeDynamicReasonList(String str, List<DislikeDynamicReasonInfo> list, String str2) {
        this(str, list, str2, ByteString.EMPTY);
    }

    public DislikeDynamicReasonList(String str, List<DislikeDynamicReasonInfo> list, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.reasonList = Internal.immutableCopyOf("reasonList", list);
        this.extra = str2;
    }
}
