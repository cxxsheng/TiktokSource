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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class VisualSearchStructV3 extends Message<VisualSearchStructV3, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String extra;

    @SerializedName("is_ecom_img")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public boolean isEcomImg;

    @SerializedName("is_high_accuracy_ecom")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean isHighAccuracyEcom;

    @SerializedName("is_high_recall_ecom")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public boolean isHighRecallEcom;

    @SerializedName("is_show_entrance")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isShowEntrance;

    @SerializedName("is_show_img_entrance")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean isShowImgEntrance;

    @SerializedName("visual_search_longpress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int visualSearchLongpress;
    public static final Parcelable.Creator<VisualSearchStructV3> CREATOR = new C445510HSg(VisualSearchStructV3.class);
    public static final ProtoAdapter<VisualSearchStructV3> ADAPTER = new ProtoAdapter_VisualSearchStructV3();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isShowEntrance ? (byte) 1 : (byte) 0);
        parcel.writeString(this.extra);
        parcel.writeInt(this.visualSearchLongpress);
        parcel.writeByte(this.isShowImgEntrance ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEcomImg ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHighAccuracyEcom ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHighRecallEcom ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_VisualSearchStructV3 extends ProtoAdapter<VisualSearchStructV3> {
        public ProtoAdapter_VisualSearchStructV3() {
            super(FieldEncoding.LENGTH_DELIMITED, VisualSearchStructV3.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VisualSearchStructV3 visualSearchStructV3) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(visualSearchStructV3.isShowEntrance)) + ProtoAdapter.STRING.encodedSizeWithTag(2, visualSearchStructV3.extra) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(visualSearchStructV3.visualSearchLongpress)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(visualSearchStructV3.isShowImgEntrance)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(visualSearchStructV3.isEcomImg)) + protoAdapter.encodedSizeWithTag(6, Boolean.valueOf(visualSearchStructV3.isHighAccuracyEcom)) + protoAdapter.encodedSizeWithTag(7, Boolean.valueOf(visualSearchStructV3.isHighRecallEcom)) + visualSearchStructV3.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VisualSearchStructV3 decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_show_entrance(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.visual_search_longpress(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.is_show_img_entrance(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.is_ecom_img(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.is_high_accuracy_ecom(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.is_high_recall_ecom(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, VisualSearchStructV3 visualSearchStructV3) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(visualSearchStructV3.isShowEntrance));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, visualSearchStructV3.extra);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(visualSearchStructV3.visualSearchLongpress));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(visualSearchStructV3.isShowImgEntrance));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(visualSearchStructV3.isEcomImg));
            protoAdapter.encodeWithTag(protoWriter, 6, Boolean.valueOf(visualSearchStructV3.isHighAccuracyEcom));
            protoAdapter.encodeWithTag(protoWriter, 7, Boolean.valueOf(visualSearchStructV3.isHighRecallEcom));
            protoWriter.writeBytes(visualSearchStructV3.unknownFields());
        }
    }

    public VisualSearchStructV3() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VisualSearchStructV3, Builder> {
        public String extra;
        public boolean is_ecom_img;
        public boolean is_high_accuracy_ecom;
        public boolean is_high_recall_ecom;
        public boolean is_show_entrance;
        public boolean is_show_img_entrance;
        public int visual_search_longpress;

        @Override // com.squareup.wire.Message.Builder
        public VisualSearchStructV3 build() {
            return new VisualSearchStructV3(Boolean.valueOf(this.is_show_entrance), this.extra, Integer.valueOf(this.visual_search_longpress), Boolean.valueOf(this.is_show_img_entrance), Boolean.valueOf(this.is_ecom_img), Boolean.valueOf(this.is_high_accuracy_ecom), Boolean.valueOf(this.is_high_recall_ecom), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder is_ecom_img(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_ecom_img = bool.booleanValue();
            return this;
        }

        public Builder is_high_accuracy_ecom(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_high_accuracy_ecom = bool.booleanValue();
            return this;
        }

        public Builder is_high_recall_ecom(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_high_recall_ecom = bool.booleanValue();
            return this;
        }

        public Builder is_show_entrance(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_show_entrance = bool.booleanValue();
            return this;
        }

        public Builder is_show_img_entrance(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_show_img_entrance = bool.booleanValue();
            return this;
        }

        public Builder visual_search_longpress(Integer num) {
            if (num == null) {
                return this;
            }
            this.visual_search_longpress = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_show_entrance = this.isShowEntrance;
        builder.extra = this.extra;
        builder.visual_search_longpress = this.visualSearchLongpress;
        builder.is_show_img_entrance = this.isShowImgEntrance;
        builder.is_ecom_img = this.isEcomImg;
        builder.is_high_accuracy_ecom = this.isHighAccuracyEcom;
        builder.is_high_recall_ecom = this.isHighRecallEcom;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isShowEntrance), this.extra, Integer.valueOf(this.visualSearchLongpress), Boolean.valueOf(this.isShowImgEntrance), Boolean.valueOf(this.isEcomImg), Boolean.valueOf(this.isHighAccuracyEcom), Boolean.valueOf(this.isHighRecallEcom));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_show_entrance=");
        sb.append(this.isShowEntrance);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", visual_search_longpress=");
        sb.append(this.visualSearchLongpress);
        sb.append(", is_show_img_entrance=");
        sb.append(this.isShowImgEntrance);
        sb.append(", is_ecom_img=");
        sb.append(this.isEcomImg);
        sb.append(", is_high_accuracy_ecom=");
        sb.append(this.isHighAccuracyEcom);
        sb.append(", is_high_recall_ecom=");
        sb.append(this.isHighRecallEcom);
        sb.replace(0, 2, "VisualSearchStructV3{");
        sb.append('}');
        return sb.toString();
    }

    public VisualSearchStructV3(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isShowEntrance = z;
        this.extra = parcel.readString();
        this.visualSearchLongpress = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isShowImgEntrance = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isEcomImg = z3;
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isHighAccuracyEcom = z4;
        this.isHighRecallEcom = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VisualSearchStructV3)) {
            return false;
        }
        VisualSearchStructV3 visualSearchStructV3 = (VisualSearchStructV3) obj;
        if (unknownFields().equals(visualSearchStructV3.unknownFields()) && Internal.equals(Boolean.valueOf(this.isShowEntrance), Boolean.valueOf(visualSearchStructV3.isShowEntrance)) && Internal.equals(this.extra, visualSearchStructV3.extra) && Internal.equals(Integer.valueOf(this.visualSearchLongpress), Integer.valueOf(visualSearchStructV3.visualSearchLongpress)) && Internal.equals(Boolean.valueOf(this.isShowImgEntrance), Boolean.valueOf(visualSearchStructV3.isShowImgEntrance)) && Internal.equals(Boolean.valueOf(this.isEcomImg), Boolean.valueOf(visualSearchStructV3.isEcomImg)) && Internal.equals(Boolean.valueOf(this.isHighAccuracyEcom), Boolean.valueOf(visualSearchStructV3.isHighAccuracyEcom)) && Internal.equals(Boolean.valueOf(this.isHighRecallEcom), Boolean.valueOf(visualSearchStructV3.isHighRecallEcom))) {
            return true;
        }
        return false;
    }

    public VisualSearchStructV3(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5) {
        this(bool, str, num, bool2, bool3, bool4, bool5, ByteString.EMPTY);
    }

    public VisualSearchStructV3(Boolean bool, String str, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isShowEntrance = bool.booleanValue();
        this.extra = str;
        this.visualSearchLongpress = num.intValue();
        this.isShowImgEntrance = bool2.booleanValue();
        this.isEcomImg = bool3.booleanValue();
        this.isHighAccuracyEcom = bool4.booleanValue();
        this.isHighRecallEcom = bool5.booleanValue();
    }
}
