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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class IMShortcutShareInfo extends Message<IMShortcutShareInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("rec_group_id_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public List<Long> recGroupIdList;

    @SerializedName("rec_group_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int recGroupType;
    public static final Parcelable.Creator<IMShortcutShareInfo> CREATOR = new C445510HSg(IMShortcutShareInfo.class);
    public static final ProtoAdapter<IMShortcutShareInfo> ADAPTER = new ProtoAdapter_IMShortcutShareInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.recGroupType);
        parcel.writeList(this.recGroupIdList);
    }

    public static final class ProtoAdapter_IMShortcutShareInfo extends ProtoAdapter<IMShortcutShareInfo> {
        public ProtoAdapter_IMShortcutShareInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, IMShortcutShareInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IMShortcutShareInfo iMShortcutShareInfo) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(iMShortcutShareInfo.recGroupType)) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, iMShortcutShareInfo.recGroupIdList) + iMShortcutShareInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IMShortcutShareInfo decode(ProtoReader protoReader) {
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
                            builder.rec_group_id_list.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.rec_group_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IMShortcutShareInfo iMShortcutShareInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(iMShortcutShareInfo.recGroupType));
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, iMShortcutShareInfo.recGroupIdList);
            protoWriter.writeBytes(iMShortcutShareInfo.unknownFields());
        }
    }

    public IMShortcutShareInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<IMShortcutShareInfo, Builder> {
        public List<Long> rec_group_id_list = Internal.newMutableList();
        public int rec_group_type;

        @Override // com.squareup.wire.Message.Builder
        public IMShortcutShareInfo build() {
            return new IMShortcutShareInfo(Integer.valueOf(this.rec_group_type), this.rec_group_id_list, buildUnknownFields());
        }

        public Builder rec_group_id_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.rec_group_id_list = list;
            return this;
        }

        public Builder rec_group_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.rec_group_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.rec_group_type = this.recGroupType;
        builder.rec_group_id_list = Internal.copyOf("recGroupIdList", this.recGroupIdList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.recGroupType), this.recGroupIdList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", rec_group_type=");
        sb.append(this.recGroupType);
        List<Long> list = this.recGroupIdList;
        if (list != null && !list.isEmpty()) {
            sb.append(", rec_group_id_list=");
            sb.append(this.recGroupIdList);
        }
        sb.replace(0, 2, "IMShortcutShareInfo{");
        sb.append('}');
        return sb.toString();
    }

    public IMShortcutShareInfo(Parcel parcel) {
        super(parcel);
        this.recGroupType = parcel.readInt();
        this.recGroupIdList = parcel.readArrayList(IMShortcutShareInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IMShortcutShareInfo)) {
            return false;
        }
        IMShortcutShareInfo iMShortcutShareInfo = (IMShortcutShareInfo) obj;
        if (unknownFields().equals(iMShortcutShareInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.recGroupType), Integer.valueOf(iMShortcutShareInfo.recGroupType)) && Internal.equals(this.recGroupIdList, iMShortcutShareInfo.recGroupIdList)) {
            return true;
        }
        return false;
    }

    public IMShortcutShareInfo(Integer num, List<Long> list) {
        this(num, list, ByteString.EMPTY);
    }

    public IMShortcutShareInfo(Integer num, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recGroupType = num.intValue();
        this.recGroupIdList = Internal.immutableCopyOf("recGroupIdList", list);
    }
}
