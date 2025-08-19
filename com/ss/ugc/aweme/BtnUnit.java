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
public final class BtnUnit extends Message<BtnUnit, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("btn_data_keys")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 20)
    public List<String> btnDataKeys;

    @SerializedName("click_action")
    @WireField(adapter = "com.ss.ugc.aweme.BtnActionInfo#ADAPTER", tag = 4)
    public BtnActionInfo clickAction;

    @SerializedName("container_style")
    @WireField(adapter = "com.ss.ugc.aweme.BtnContainerStyle#ADAPTER", tag = 5)
    public BtnContainerStyle containerStyle;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.ss.ugc.aweme.BtnTextInfo#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public BtnTextInfo content;

    @SerializedName("exit_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int exitType;

    @SerializedName("icon")
    @WireField(adapter = "com.ss.ugc.aweme.BtnIconInfo#ADAPTER", tag = 2)
    public BtnIconInfo icon;

    @SerializedName("position")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int position;
    public static final Parcelable.Creator<BtnUnit> CREATOR = new C445510HSg(BtnUnit.class);
    public static final ProtoAdapter<BtnUnit> ADAPTER = new ProtoAdapter_BtnUnit();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.content, i);
        parcel.writeParcelable(this.icon, i);
        parcel.writeInt(this.position);
        parcel.writeParcelable(this.clickAction, i);
        parcel.writeParcelable(this.containerStyle, i);
        parcel.writeInt(this.exitType);
        parcel.writeStringList(this.btnDataKeys);
    }

    public static final class ProtoAdapter_BtnUnit extends ProtoAdapter<BtnUnit> {
        public ProtoAdapter_BtnUnit() {
            super(FieldEncoding.LENGTH_DELIMITED, BtnUnit.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BtnUnit btnUnit) {
            int iEncodedSizeWithTag = BtnTextInfo.ADAPTER.encodedSizeWithTag(1, btnUnit.content) + BtnIconInfo.ADAPTER.encodedSizeWithTag(2, btnUnit.icon);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(btnUnit.position)) + BtnActionInfo.ADAPTER.encodedSizeWithTag(4, btnUnit.clickAction) + BtnContainerStyle.ADAPTER.encodedSizeWithTag(5, btnUnit.containerStyle) + protoAdapter.encodedSizeWithTag(6, Integer.valueOf(btnUnit.exitType)) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(20, btnUnit.btnDataKeys) + btnUnit.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BtnUnit decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 20) {
                        switch (iNextTag) {
                            case 1:
                                builder.content(BtnTextInfo.ADAPTER.decode(protoReader));
                                break;
                            case 2:
                                builder.icon(BtnIconInfo.ADAPTER.decode(protoReader));
                                break;
                            case 3:
                                builder.position(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            case 4:
                                builder.click_action(BtnActionInfo.ADAPTER.decode(protoReader));
                                break;
                            case 5:
                                builder.container_style(BtnContainerStyle.ADAPTER.decode(protoReader));
                                break;
                            case 6:
                                builder.exit_type(ProtoAdapter.INT32.decode(protoReader));
                                break;
                            default:
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                break;
                        }
                    } else {
                        builder.btn_data_keys.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BtnUnit btnUnit) {
            BtnTextInfo.ADAPTER.encodeWithTag(protoWriter, 1, btnUnit.content);
            BtnIconInfo.ADAPTER.encodeWithTag(protoWriter, 2, btnUnit.icon);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(btnUnit.position));
            BtnActionInfo.ADAPTER.encodeWithTag(protoWriter, 4, btnUnit.clickAction);
            BtnContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, btnUnit.containerStyle);
            protoAdapter.encodeWithTag(protoWriter, 6, Integer.valueOf(btnUnit.exitType));
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 20, btnUnit.btnDataKeys);
            protoWriter.writeBytes(btnUnit.unknownFields());
        }
    }

    public BtnUnit() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BtnUnit, Builder> {
        public List<String> btn_data_keys = Internal.newMutableList();
        public BtnActionInfo click_action;
        public BtnContainerStyle container_style;
        public BtnTextInfo content;
        public int exit_type;
        public BtnIconInfo icon;
        public int position;

        @Override // com.squareup.wire.Message.Builder
        public BtnUnit build() {
            return new BtnUnit(this.content, this.icon, Integer.valueOf(this.position), this.click_action, this.container_style, Integer.valueOf(this.exit_type), this.btn_data_keys, buildUnknownFields());
        }

        public Builder click_action(BtnActionInfo btnActionInfo) {
            this.click_action = btnActionInfo;
            return this;
        }

        public Builder container_style(BtnContainerStyle btnContainerStyle) {
            this.container_style = btnContainerStyle;
            return this;
        }

        public Builder content(BtnTextInfo btnTextInfo) {
            this.content = btnTextInfo;
            return this;
        }

        public Builder icon(BtnIconInfo btnIconInfo) {
            this.icon = btnIconInfo;
            return this;
        }

        public Builder btn_data_keys(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.btn_data_keys = list;
            return this;
        }

        public Builder exit_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.exit_type = num.intValue();
            return this;
        }

        public Builder position(Integer num) {
            if (num == null) {
                return this;
            }
            this.position = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.icon = this.icon;
        builder.position = this.position;
        builder.click_action = this.clickAction;
        builder.container_style = this.containerStyle;
        builder.exit_type = this.exitType;
        builder.btn_data_keys = Internal.copyOf("btnDataKeys", this.btnDataKeys);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content, this.icon, Integer.valueOf(this.position), this.clickAction, this.containerStyle, Integer.valueOf(this.exitType), this.btnDataKeys);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        sb.append(", position=");
        sb.append(this.position);
        if (this.clickAction != null) {
            sb.append(", click_action=");
            sb.append(this.clickAction);
        }
        if (this.containerStyle != null) {
            sb.append(", container_style=");
            sb.append(this.containerStyle);
        }
        sb.append(", exit_type=");
        sb.append(this.exitType);
        List<String> list = this.btnDataKeys;
        if (list != null && !list.isEmpty()) {
            sb.append(", btn_data_keys=");
            sb.append(this.btnDataKeys);
        }
        sb.replace(0, 2, "BtnUnit{");
        sb.append('}');
        return sb.toString();
    }

    public BtnUnit(Parcel parcel) {
        super(parcel);
        this.content = (BtnTextInfo) parcel.readParcelable(BtnTextInfo.class.getClassLoader());
        this.icon = (BtnIconInfo) parcel.readParcelable(BtnIconInfo.class.getClassLoader());
        this.position = parcel.readInt();
        this.clickAction = (BtnActionInfo) parcel.readParcelable(BtnActionInfo.class.getClassLoader());
        this.containerStyle = (BtnContainerStyle) parcel.readParcelable(BtnContainerStyle.class.getClassLoader());
        this.exitType = parcel.readInt();
        this.btnDataKeys = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BtnUnit)) {
            return false;
        }
        BtnUnit btnUnit = (BtnUnit) obj;
        if (unknownFields().equals(btnUnit.unknownFields()) && Internal.equals(this.content, btnUnit.content) && Internal.equals(this.icon, btnUnit.icon) && Internal.equals(Integer.valueOf(this.position), Integer.valueOf(btnUnit.position)) && Internal.equals(this.clickAction, btnUnit.clickAction) && Internal.equals(this.containerStyle, btnUnit.containerStyle) && Internal.equals(Integer.valueOf(this.exitType), Integer.valueOf(btnUnit.exitType)) && Internal.equals(this.btnDataKeys, btnUnit.btnDataKeys)) {
            return true;
        }
        return false;
    }

    public BtnUnit(BtnTextInfo btnTextInfo, BtnIconInfo btnIconInfo, Integer num, BtnActionInfo btnActionInfo, BtnContainerStyle btnContainerStyle, Integer num2, List<String> list) {
        this(btnTextInfo, btnIconInfo, num, btnActionInfo, btnContainerStyle, num2, list, ByteString.EMPTY);
    }

    public BtnUnit(BtnTextInfo btnTextInfo, BtnIconInfo btnIconInfo, Integer num, BtnActionInfo btnActionInfo, BtnContainerStyle btnContainerStyle, Integer num2, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = btnTextInfo;
        this.icon = btnIconInfo;
        this.position = num.intValue();
        this.clickAction = btnActionInfo;
        this.containerStyle = btnContainerStyle;
        this.exitType = num2.intValue();
        this.btnDataKeys = Internal.immutableCopyOf("btnDataKeys", list);
    }
}
