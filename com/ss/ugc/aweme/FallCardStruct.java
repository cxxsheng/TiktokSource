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
public final class FallCardStruct extends Message<FallCardStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_extend_play")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean canExtendPlay;

    @SerializedName("can_switch_to_fall")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean canSwitchToFall;

    @SerializedName("cover_bg_color")
    @WireField(adapter = "com.ss.ugc.aweme.FallCardCoverBgColor#ADAPTER", tag = 3)
    public FallCardCoverBgColor coverBgColor;

    @SerializedName("fall_label")
    @WireField(adapter = "com.ss.ugc.aweme.FallLabelStruct#ADAPTER", tag = 4)
    public FallLabelStruct fallLabel;

    @SerializedName("high_value_area")
    @WireField(adapter = "com.ss.ugc.aweme.HighValueArea#ADAPTER", tag = 2)
    public HighValueArea highValueArea;

    @SerializedName("is_tidy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean isTidy;

    @SerializedName("recommend_reason")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String recommendReason;

    @SerializedName("recommend_reason_v2")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String recommendReasonV2;
    public static final Parcelable.Creator<FallCardStruct> CREATOR = new C445510HSg(FallCardStruct.class);
    public static final ProtoAdapter<FallCardStruct> ADAPTER = new ProtoAdapter_FallCardStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.recommendReason);
        parcel.writeParcelable(this.highValueArea, i);
        parcel.writeParcelable(this.coverBgColor, i);
        parcel.writeParcelable(this.fallLabel, i);
        parcel.writeString(this.recommendReasonV2);
        parcel.writeByte(this.canExtendPlay ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canSwitchToFall ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isTidy ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_FallCardStruct extends ProtoAdapter<FallCardStruct> {
        public ProtoAdapter_FallCardStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FallCardStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FallCardStruct fallCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, fallCardStruct.recommendReason) + HighValueArea.ADAPTER.encodedSizeWithTag(2, fallCardStruct.highValueArea) + FallCardCoverBgColor.ADAPTER.encodedSizeWithTag(3, fallCardStruct.coverBgColor) + FallLabelStruct.ADAPTER.encodedSizeWithTag(4, fallCardStruct.fallLabel) + protoAdapter.encodedSizeWithTag(5, fallCardStruct.recommendReasonV2);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, Boolean.valueOf(fallCardStruct.canExtendPlay)) + protoAdapter2.encodedSizeWithTag(7, Boolean.valueOf(fallCardStruct.canSwitchToFall)) + protoAdapter2.encodedSizeWithTag(8, Boolean.valueOf(fallCardStruct.isTidy)) + fallCardStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FallCardStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.recommend_reason(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.high_value_area(HighValueArea.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.cover_bg_color(FallCardCoverBgColor.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.fall_label(FallLabelStruct.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.recommend_reason_v2(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.can_extend_play(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.can_switch_to_fall(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 8:
                            builder.is_tidy(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FallCardStruct fallCardStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, fallCardStruct.recommendReason);
            HighValueArea.ADAPTER.encodeWithTag(protoWriter, 2, fallCardStruct.highValueArea);
            FallCardCoverBgColor.ADAPTER.encodeWithTag(protoWriter, 3, fallCardStruct.coverBgColor);
            FallLabelStruct.ADAPTER.encodeWithTag(protoWriter, 4, fallCardStruct.fallLabel);
            protoAdapter.encodeWithTag(protoWriter, 5, fallCardStruct.recommendReasonV2);
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 6, Boolean.valueOf(fallCardStruct.canExtendPlay));
            protoAdapter2.encodeWithTag(protoWriter, 7, Boolean.valueOf(fallCardStruct.canSwitchToFall));
            protoAdapter2.encodeWithTag(protoWriter, 8, Boolean.valueOf(fallCardStruct.isTidy));
            protoWriter.writeBytes(fallCardStruct.unknownFields());
        }
    }

    public FallCardStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FallCardStruct, Builder> {
        public boolean can_extend_play;
        public boolean can_switch_to_fall;
        public FallCardCoverBgColor cover_bg_color;
        public FallLabelStruct fall_label;
        public HighValueArea high_value_area;
        public boolean is_tidy;
        public String recommend_reason;
        public String recommend_reason_v2;

        @Override // com.squareup.wire.Message.Builder
        public FallCardStruct build() {
            return new FallCardStruct(this.recommend_reason, this.high_value_area, this.cover_bg_color, this.fall_label, this.recommend_reason_v2, Boolean.valueOf(this.can_extend_play), Boolean.valueOf(this.can_switch_to_fall), Boolean.valueOf(this.is_tidy), buildUnknownFields());
        }

        public Builder cover_bg_color(FallCardCoverBgColor fallCardCoverBgColor) {
            this.cover_bg_color = fallCardCoverBgColor;
            return this;
        }

        public Builder fall_label(FallLabelStruct fallLabelStruct) {
            this.fall_label = fallLabelStruct;
            return this;
        }

        public Builder high_value_area(HighValueArea highValueArea) {
            this.high_value_area = highValueArea;
            return this;
        }

        public Builder recommend_reason(String str) {
            this.recommend_reason = str;
            return this;
        }

        public Builder recommend_reason_v2(String str) {
            this.recommend_reason_v2 = str;
            return this;
        }

        public Builder can_extend_play(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_extend_play = bool.booleanValue();
            return this;
        }

        public Builder can_switch_to_fall(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_switch_to_fall = bool.booleanValue();
            return this;
        }

        public Builder is_tidy(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_tidy = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.recommend_reason = this.recommendReason;
        builder.high_value_area = this.highValueArea;
        builder.cover_bg_color = this.coverBgColor;
        builder.fall_label = this.fallLabel;
        builder.recommend_reason_v2 = this.recommendReasonV2;
        builder.can_extend_play = this.canExtendPlay;
        builder.can_switch_to_fall = this.canSwitchToFall;
        builder.is_tidy = this.isTidy;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.recommendReason, this.highValueArea, this.coverBgColor, this.fallLabel, this.recommendReasonV2, Boolean.valueOf(this.canExtendPlay), Boolean.valueOf(this.canSwitchToFall), Boolean.valueOf(this.isTidy));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.recommendReason != null) {
            sb.append(", recommend_reason=");
            sb.append(this.recommendReason);
        }
        if (this.highValueArea != null) {
            sb.append(", high_value_area=");
            sb.append(this.highValueArea);
        }
        if (this.coverBgColor != null) {
            sb.append(", cover_bg_color=");
            sb.append(this.coverBgColor);
        }
        if (this.fallLabel != null) {
            sb.append(", fall_label=");
            sb.append(this.fallLabel);
        }
        if (this.recommendReasonV2 != null) {
            sb.append(", recommend_reason_v2=");
            sb.append(this.recommendReasonV2);
        }
        sb.append(", can_extend_play=");
        sb.append(this.canExtendPlay);
        sb.append(", can_switch_to_fall=");
        sb.append(this.canSwitchToFall);
        sb.append(", is_tidy=");
        sb.append(this.isTidy);
        sb.replace(0, 2, "FallCardStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FallCardStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.recommendReason = parcel.readString();
        this.highValueArea = (HighValueArea) parcel.readParcelable(HighValueArea.class.getClassLoader());
        this.coverBgColor = (FallCardCoverBgColor) parcel.readParcelable(FallCardCoverBgColor.class.getClassLoader());
        this.fallLabel = (FallLabelStruct) parcel.readParcelable(FallLabelStruct.class.getClassLoader());
        this.recommendReasonV2 = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canExtendPlay = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.canSwitchToFall = z2;
        this.isTidy = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FallCardStruct)) {
            return false;
        }
        FallCardStruct fallCardStruct = (FallCardStruct) obj;
        if (unknownFields().equals(fallCardStruct.unknownFields()) && Internal.equals(this.recommendReason, fallCardStruct.recommendReason) && Internal.equals(this.highValueArea, fallCardStruct.highValueArea) && Internal.equals(this.coverBgColor, fallCardStruct.coverBgColor) && Internal.equals(this.fallLabel, fallCardStruct.fallLabel) && Internal.equals(this.recommendReasonV2, fallCardStruct.recommendReasonV2) && Internal.equals(Boolean.valueOf(this.canExtendPlay), Boolean.valueOf(fallCardStruct.canExtendPlay)) && Internal.equals(Boolean.valueOf(this.canSwitchToFall), Boolean.valueOf(fallCardStruct.canSwitchToFall)) && Internal.equals(Boolean.valueOf(this.isTidy), Boolean.valueOf(fallCardStruct.isTidy))) {
            return true;
        }
        return false;
    }

    public FallCardStruct(String str, HighValueArea highValueArea, FallCardCoverBgColor fallCardCoverBgColor, FallLabelStruct fallLabelStruct, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        this(str, highValueArea, fallCardCoverBgColor, fallLabelStruct, str2, bool, bool2, bool3, ByteString.EMPTY);
    }

    public FallCardStruct(String str, HighValueArea highValueArea, FallCardCoverBgColor fallCardCoverBgColor, FallLabelStruct fallLabelStruct, String str2, Boolean bool, Boolean bool2, Boolean bool3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recommendReason = str;
        this.highValueArea = highValueArea;
        this.coverBgColor = fallCardCoverBgColor;
        this.fallLabel = fallLabelStruct;
        this.recommendReasonV2 = str2;
        this.canExtendPlay = bool.booleanValue();
        this.canSwitchToFall = bool2.booleanValue();
        this.isTidy = bool3.booleanValue();
    }
}
