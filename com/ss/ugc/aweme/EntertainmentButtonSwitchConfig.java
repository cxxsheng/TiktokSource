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

/* loaded from: classes49.dex */
public final class EntertainmentButtonSwitchConfig extends Message<EntertainmentButtonSwitchConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("need_countdown_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean needCountdownText;

    @SerializedName("rich_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String richText;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String schema;

    @SerializedName("show_end_action")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int showEndAction;

    @SerializedName("switch_second")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int switchSecond;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String text;

    @SerializedName("time_count_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int timeCountType;
    public static final Parcelable.Creator<EntertainmentButtonSwitchConfig> CREATOR = new C445510HSg(EntertainmentButtonSwitchConfig.class);
    public static final ProtoAdapter<EntertainmentButtonSwitchConfig> ADAPTER = new ProtoAdapter_EntertainmentButtonSwitchConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.switchSecond);
        parcel.writeInt(this.timeCountType);
        parcel.writeString(this.text);
        parcel.writeString(this.schema);
        parcel.writeString(this.richText);
        parcel.writeByte(this.needCountdownText ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.showEndAction);
    }

    public static final class ProtoAdapter_EntertainmentButtonSwitchConfig extends ProtoAdapter<EntertainmentButtonSwitchConfig> {
        public ProtoAdapter_EntertainmentButtonSwitchConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentButtonSwitchConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(entertainmentButtonSwitchConfig.switchSecond)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(entertainmentButtonSwitchConfig.timeCountType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, entertainmentButtonSwitchConfig.text) + protoAdapter2.encodedSizeWithTag(4, entertainmentButtonSwitchConfig.schema) + protoAdapter2.encodedSizeWithTag(5, entertainmentButtonSwitchConfig.richText) + ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(entertainmentButtonSwitchConfig.needCountdownText)) + protoAdapter.encodedSizeWithTag(7, Integer.valueOf(entertainmentButtonSwitchConfig.showEndAction)) + entertainmentButtonSwitchConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentButtonSwitchConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.switch_second(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.time_count_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.rich_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.need_countdown_text(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.show_end_action(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(entertainmentButtonSwitchConfig.switchSecond));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentButtonSwitchConfig.timeCountType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, entertainmentButtonSwitchConfig.text);
            protoAdapter2.encodeWithTag(protoWriter, 4, entertainmentButtonSwitchConfig.schema);
            protoAdapter2.encodeWithTag(protoWriter, 5, entertainmentButtonSwitchConfig.richText);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(entertainmentButtonSwitchConfig.needCountdownText));
            protoAdapter.encodeWithTag(protoWriter, 7, Integer.valueOf(entertainmentButtonSwitchConfig.showEndAction));
            protoWriter.writeBytes(entertainmentButtonSwitchConfig.unknownFields());
        }
    }

    public EntertainmentButtonSwitchConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentButtonSwitchConfig, Builder> {
        public boolean need_countdown_text;
        public String rich_text;
        public String schema;
        public int show_end_action;
        public int switch_second;
        public String text;
        public int time_count_type;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentButtonSwitchConfig build() {
            return new EntertainmentButtonSwitchConfig(Integer.valueOf(this.switch_second), Integer.valueOf(this.time_count_type), this.text, this.schema, this.rich_text, Boolean.valueOf(this.need_countdown_text), Integer.valueOf(this.show_end_action), buildUnknownFields());
        }

        public Builder rich_text(String str) {
            this.rich_text = str;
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

        public Builder need_countdown_text(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_countdown_text = bool.booleanValue();
            return this;
        }

        public Builder show_end_action(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_end_action = num.intValue();
            return this;
        }

        public Builder switch_second(Integer num) {
            if (num == null) {
                return this;
            }
            this.switch_second = num.intValue();
            return this;
        }

        public Builder time_count_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.time_count_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.switch_second = this.switchSecond;
        builder.time_count_type = this.timeCountType;
        builder.text = this.text;
        builder.schema = this.schema;
        builder.rich_text = this.richText;
        builder.need_countdown_text = this.needCountdownText;
        builder.show_end_action = this.showEndAction;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.switchSecond), Integer.valueOf(this.timeCountType), this.text, this.schema, this.richText, Boolean.valueOf(this.needCountdownText), Integer.valueOf(this.showEndAction));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", switch_second=");
        sb.append(this.switchSecond);
        sb.append(", time_count_type=");
        sb.append(this.timeCountType);
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.richText != null) {
            sb.append(", rich_text=");
            sb.append(this.richText);
        }
        sb.append(", need_countdown_text=");
        sb.append(this.needCountdownText);
        sb.append(", show_end_action=");
        sb.append(this.showEndAction);
        sb.replace(0, 2, "EntertainmentButtonSwitchConfig{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentButtonSwitchConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        this.switchSecond = parcel.readInt();
        this.timeCountType = parcel.readInt();
        this.text = parcel.readString();
        this.schema = parcel.readString();
        this.richText = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needCountdownText = z;
        this.showEndAction = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentButtonSwitchConfig)) {
            return false;
        }
        EntertainmentButtonSwitchConfig entertainmentButtonSwitchConfig = (EntertainmentButtonSwitchConfig) obj;
        if (unknownFields().equals(entertainmentButtonSwitchConfig.unknownFields()) && Internal.equals(Integer.valueOf(this.switchSecond), Integer.valueOf(entertainmentButtonSwitchConfig.switchSecond)) && Internal.equals(Integer.valueOf(this.timeCountType), Integer.valueOf(entertainmentButtonSwitchConfig.timeCountType)) && Internal.equals(this.text, entertainmentButtonSwitchConfig.text) && Internal.equals(this.schema, entertainmentButtonSwitchConfig.schema) && Internal.equals(this.richText, entertainmentButtonSwitchConfig.richText) && Internal.equals(Boolean.valueOf(this.needCountdownText), Boolean.valueOf(entertainmentButtonSwitchConfig.needCountdownText)) && Internal.equals(Integer.valueOf(this.showEndAction), Integer.valueOf(entertainmentButtonSwitchConfig.showEndAction))) {
            return true;
        }
        return false;
    }

    public EntertainmentButtonSwitchConfig(Integer num, Integer num2, String str, String str2, String str3, Boolean bool, Integer num3) {
        this(num, num2, str, str2, str3, bool, num3, ByteString.EMPTY);
    }

    public EntertainmentButtonSwitchConfig(Integer num, Integer num2, String str, String str2, String str3, Boolean bool, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.switchSecond = num.intValue();
        this.timeCountType = num2.intValue();
        this.text = str;
        this.schema = str2;
        this.richText = str3;
        this.needCountdownText = bool.booleanValue();
        this.showEndAction = num3.intValue();
    }
}
