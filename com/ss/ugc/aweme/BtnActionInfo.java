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
public final class BtnActionInfo extends Message<BtnActionInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("behavior_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int behaviorType;

    @SerializedName("btn_data_Keys")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> btnDataKeys;

    @SerializedName("click_action")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int clickAction;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;
    public static final Parcelable.Creator<BtnActionInfo> CREATOR = new C445510HSg(BtnActionInfo.class);
    public static final ProtoAdapter<BtnActionInfo> ADAPTER = new ProtoAdapter_BtnActionInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.clickAction);
        parcel.writeString(this.schema);
        parcel.writeStringList(this.btnDataKeys);
        parcel.writeInt(this.behaviorType);
    }

    public static final class ProtoAdapter_BtnActionInfo extends ProtoAdapter<BtnActionInfo> {
        public ProtoAdapter_BtnActionInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnActionInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnActionInfo btnActionInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(btnActionInfo.clickAction));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, btnActionInfo.schema) + protoAdapter2.asRepeated().encodedSizeWithTag(3, btnActionInfo.btnDataKeys) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(btnActionInfo.behaviorType)) + btnActionInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnActionInfo decode(ProtoReader protoReader) {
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
                                    builder.behavior_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.btn_data_Keys.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.click_action(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnActionInfo btnActionInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(btnActionInfo.clickAction));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, btnActionInfo.schema);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 3, btnActionInfo.btnDataKeys);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(btnActionInfo.behaviorType));
            protoWriter.writeBytes(btnActionInfo.unknownFields());
        }
    }

    public BtnActionInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnActionInfo, Builder> {
        public int behavior_type;
        public List<String> btn_data_Keys = Internal.newMutableList();
        public int click_action;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public BtnActionInfo build() {
            return new BtnActionInfo(Integer.valueOf(this.click_action), this.schema, this.btn_data_Keys, Integer.valueOf(this.behavior_type), buildUnknownFields());
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder btn_data_Keys(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.btn_data_Keys = list;
            return this;
        }

        public Builder behavior_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.behavior_type = num.intValue();
            return this;
        }

        public Builder click_action(Integer num) {
            if (num == null) {
                return this;
            }
            this.click_action = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.clickAction), this.schema, this.btnDataKeys, Integer.valueOf(this.behaviorType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.click_action = this.clickAction;
        builder.schema = this.schema;
        builder.btn_data_Keys = Internal.copyOf("btnDataKeys", this.btnDataKeys);
        builder.behavior_type = this.behaviorType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", click_action=");
        sb.append(this.clickAction);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        List<String> list = this.btnDataKeys;
        if (list != null && !list.isEmpty()) {
            sb.append(", btn_data_Keys=");
            sb.append(this.btnDataKeys);
        }
        sb.append(", behavior_type=");
        sb.append(this.behaviorType);
        sb.replace(0, 2, "BtnActionInfo{");
        sb.append('}');
        return sb.toString();
    }

    public BtnActionInfo(Parcel parcel) {
        super(parcel);
        this.clickAction = parcel.readInt();
        this.schema = parcel.readString();
        this.btnDataKeys = parcel.createStringArrayList();
        this.behaviorType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnActionInfo)) {
            return false;
        }
        BtnActionInfo btnActionInfo = (BtnActionInfo) obj;
        if (unknownFields().equals(btnActionInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.clickAction), Integer.valueOf(btnActionInfo.clickAction)) && Internal.equals(this.schema, btnActionInfo.schema) && Internal.equals(this.btnDataKeys, btnActionInfo.btnDataKeys) && Internal.equals(Integer.valueOf(this.behaviorType), Integer.valueOf(btnActionInfo.behaviorType))) {
            return true;
        }
        return false;
    }

    public BtnActionInfo(Integer num, String str, List<String> list, Integer num2) {
        this(num, str, list, num2, ByteString.EMPTY);
    }

    public BtnActionInfo(Integer num, String str, List<String> list, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.clickAction = num.intValue();
        this.schema = str;
        this.btnDataKeys = Internal.immutableCopyOf("btnDataKeys", list);
        this.behaviorType = num2.intValue();
    }
}
